from pathlib import Path
from statistics import median
import argparse
import re


def samples(folder, key, size, count):
    log = (folder / 'Server.log').read_text('utf8', errors='replace')
    rows = re.findall(r'\b' + re.escape(key) + r' ([\d. ]+)', log)
    values = [list(map(float, row.split())) for row in rows]
    if len(values) != count or any(len(row) != size for row in values):
        raise ValueError(f'{key} 기록 누락 {folder}')
    if count == 5 and [row[0] for row in values] != list(range(5)):
        raise ValueError(f'{key} 도착지 중복 {folder}')
    return values


def route(folder, mode):
    data = samples(folder, 'JOURNEY ' + mode, 8, 5)
    menu = samples(folder, 'MENU ' + mode, 3, 5)
    wild, = samples(folder, 'WILD ' + mode, 7, 1)
    for row, entry in zip(data, menu):
        if row[3] > row[4] or abs(entry[1] + row[3] - entry[2]) > 1:
            raise ValueError(f'{mode} 이동 기록 오류 {row}')
    return [
        f'{wild[0]:.1f} m / {int(wild[1])}청크',
        f'{wild[3]:.2f} / {wild[4]:.2f} ms',
        f'{wild[5]:.2f} ms / {int(wild[6])}회',
        f'{median(row[2] for row in data):.2f} ms',
        f'{median(row[3] for row in data)/1000:.2f}초',
        f'{median(row[2] for row in menu)/1000:.2f}초',
        f'{median(row[4] for row in data)/1000:.2f}초',
        f'{median(row[5] for row in data):.2f} ms',
        f'{max(row[6] for row in data):.2f} ms',
        f'{sum(int(row[7]) for row in data)} / {sum(int(row[1]) for row in data)}틱'
    ]


def combat(folder):
    log = (folder / 'Server.log').read_text('utf8', errors='replace')
    burst = re.findall(r'BURST (\d) (\w+) peak=(\d+) p50=([\d.]+) p95=([\d.]+) max=([\d.]+) over50=(\d+)',log)
    if [r[1] for r in burst] != ['entities', 'batch', 'batch', 'entities'] or 'TRAVEL_CANCEL_OK' not in log:
        raise ValueError('전투 부하 또는 이동 취소 시험 누락')
    print('| 구간 | 방식 | 서버 효과 최대 표본 | 중앙값 | p95 | 최대 | 50 ms 초과 |')
    print('| --- | --- | --- | --- | --- | --- | --- |')
    for index, key, peak, mid, tail, maximum, slow in burst:
        kind = '묶음 전송' if key == 'batch' else '기존 엔티티'
        print(f'| {int(index)+1} | {kind} | {peak} | {mid} ms | {tail} ms | {maximum} ms | {slow} |')


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('before', type=Path)
    parser.add_argument('after', type=Path)
    parser.add_argument('dojo', type=Path)
    args = parser.parse_args()
    labels = ['야생 이동 거리 / 로드 수', '야생 틱 p95 / p99', '야생 최장 틱 / 50 ms 초과',
              '이동 명령 처리 중앙값', '거점 선택부터 도착까지 중앙값', '목록 열기부터 도착까지 중앙값',
              '거점 선택부터 주변 준비 및 안정화까지 중앙값', '목적지별 틱 p95의 중앙값', '이동 구간 최장 틱', '이동 중 50 ms 초과 / 전체']
    print('| 측정 항목 | 1.1.2 | 1.1.3 |')
    print('| --- | --- | --- |')
    for label, old, new in zip(labels, route(args.before,'before'), route(args.after,'after'), strict=True):
        print(f'| {label} | {old} | {new} |')
    print()
    combat(args.dojo)
