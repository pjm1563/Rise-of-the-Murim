const fs=require('node:fs'), path=require('node:path'),http=require('node:http'),{spawn}=require('node:child_process'),crypto=require('node:crypto');
const dir=path.resolve(__dirname,'../out/bb-qa'),root=path.resolve(dir,'../../release/Wuxia-Blockbench-1.21.1/assets/wuxia_rpg');
const chrome=process.env.CHROME_PATH||'C:/Program Files/Google/Chrome/Application/chrome.exe';
const files=fs.readdirSync(path.join(root,'models/item')).filter(f=>f.endsWith('.json'));
const items=files.map(f=>{
 const data=JSON.parse(fs.readFileSync(path.join(root,'models/item',f),'utf8'));
 const image=fs.readFileSync(path.join(root,'textures',data.textures[0].split(':')[1]+'.png'));
 return {key:path.basename(f,'.json'),data,src:'data:image/png;base64,'+image.toString('base64')};
});
const rigDir=path.resolve(__dirname,'../studio/swordsmanship');
const rigs=['sword','greatsword','dual'].map(key=>{
 const data=JSON.parse(fs.readFileSync(path.join(rigDir,key+'.geo.json'),'utf8'));
 const motion=JSON.parse(fs.readFileSync(path.join(rigDir,'animation.json'),'utf8'));
 if(key!=='sword')for(const name of Object.keys(motion.animations))if(!name.includes(key==='greatsword'?'.heavy.':'.dual.'))delete motion.animations[name];
 return {key,data,motion};
});
let html=fs.readFileSync(path.join(dir,'index.html'),'utf8').replace(/<script type="module" src="https:.*?<\/script>/g,'').replace('</body>','<script type="module" src="./check.js"></script></body>');
const secret=crypto.randomBytes(16).toString('hex');
const filesByName=new Set(['dist/bundle.js','check.js', ...fs.readdirSync(path.join(dir,'css')).map(f=>'css/'+f)]);
let got=false,proc;
const server=http.createServer((req,res)=>{
 const key=req.url.split('?')[0].slice(1);
 const send=(v,type)=>{res.setHeader('Content-Type',type);res.end(v)};
 if(req.headers.host!=='127.0.0.1:'+server.address().port){res.writeHead(403);return res.end()}
 if(key===''){
  res.setHeader('Content-Security-Policy',"default-src 'self' data: blob:; connect-src 'self' blob: data:; script-src 'self' 'unsafe-eval' 'unsafe-inline' blob:; style-src 'self' 'unsafe-inline'; frame-src 'none'; worker-src 'self' blob:; form-action 'none'");
  return send(html,'text/html; charset=utf-8');
 }
 if(key===secret+'-rigs')return send(JSON.stringify(rigs),'application/json');
 if(key===secret+'-items')return send(JSON.stringify(items),'application/json');
 if(key===secret+'-result'&&req.method==='POST'){
  let body='';req.setEncoding('utf8');req.on('data',c=>{body+=c;if(body.length>14e6)req.destroy()});
  req.on('end',()=>{fs.writeFileSync(path.join(dir,'result.json'),body);const r=JSON.parse(body);console.log('Rig',r.rigs);got=r.tested===items.length&&!r.failure&&!r.errors.length;console.log('Blockbench',r.version,r.tested,r.cubes,r.failure||'');res.end('ok');proc.kill()});return
 }
 if(filesByName.has(key)){
  let data=fs.readFileSync(key==='check.js'?path.join(__dirname,'blockbench_check.js'):path.join(dir,key));
  if(key==='check.js')data=data.toString().replaceAll('__key__',secret);
  return send(data,key.endsWith('.css')?'text/css':'text/javascript');
 }
 res.writeHead(404);res.end();
});
server.listen(0,'127.0.0.1',()=>{
 proc=spawn(chrome,['--headless','--no-first-run','--no-default-browser-check','--disable-background-networking','--disable-extensions','--disable-sync','--disable-component-update','--disable-default-apps','--window-size=1240,800','--user-data-dir='+path.join(dir,'profile'), 'http://127.0.0.1:'+server.address().port+'/'],{windowsHide:true});
 const timeout=setTimeout(()=>proc.kill(),90000);
 let out='',err='';proc.stdout.on('data',d=>out+=d);proc.stderr.on('data',d=>err+=d);
 proc.on('exit',code=>{clearTimeout(timeout);if(!got)console.log('No response',out.match(/id="loading_error_detail"[^>]*>([^<]+)/)?.[1],err.slice(-480));server.close();process.exitCode=got?0:1;});
});
