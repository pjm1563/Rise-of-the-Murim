import hashlib,json,os,subprocess,shutil
from pathlib import Path

def renderers(root):
    mods=root/'mods'
    mods.mkdir()
    for project,version in [('AANobbMI','u1OEbNKx'),('YL57xq9U','zsoi0dso')]:
        def fetch(url):
            return subprocess.check_output(['curl','-fLsS','--retry','3','--max-time','90','-A','RiseOfTheMurim/field-check',url])
        meta=json.loads(fetch('https://api.modrinth.com/v2/version/'+version))
        assert meta['project_id']==project and meta['id']==version
        item=next(x for x in meta['files'] if x['primary'])
        assert item['url'].startswith('https://cdn.modrinth.com/data/'+project+'/versions/'+version+'/')
        data=fetch(item['url'])
        assert hashlib.sha512(data).hexdigest()==item['hashes']['sha512']
        (mods/(version+'.jar')).write_bytes(data)
        print('RENDERER',item['filename'],item['hashes']['sha512'])
def client(folder,root):
    shutil.copytree(root/'mods',folder/'mods')
    shaders=folder/'shaderpacks'/'MurimTest'/'shaders'
    shaders.mkdir(parents=True)
    (shaders/'final.vsh').write_text("""#version 120
varying vec2 uv;
void main(){
    gl_Position=ftransform();
    uv=gl_MultiTexCoord0.xy;
}
""")
    (shaders/'final.fsh').write_text("""#version 120
varying vec2 uv;
uniform sampler2D colortex0;
void main(){
    gl_FragColor=vec4(texture2D(colortex0,uv).rgb,1.0);
}
""")
    (folder/'config').mkdir()
    (folder/'config'/'iris.properties').write_text('enableShaders=true\nshaderPack=MurimTest\n')
def server(folder,distance):
    if os.getenv('MURIM_TEST_EULA')!='accepted':raise RuntimeError('Test server requires Minecraft EULA consent')
    folder.mkdir()
    (folder/'eula.txt').write_text('eula=true\n')
    (folder/'server.properties').write_text(f"""server-ip=127.0.0.1
server-port=25586
online-mode=false
enforce-secure-profile=false
enable-rcon=false
enable-query=false
max-players=2
spawn-protection=0
allow-flight=true
level-seed=20790401
view-distance={distance}
simulation-distance=3
sync-chunk-writes=true
""")
