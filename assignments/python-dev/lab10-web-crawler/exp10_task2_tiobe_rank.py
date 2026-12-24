# -*- coding: utf-8 -*-
"""
实验10 任务2：爬取 TIOBE 编程语言排行榜的排名、语言名称、评级
网址：https://www.tiobe.com/tiobe-index/
结果保存到 result.csv
依赖：requests、beautifulsoup4
"""
import csv

import requests
from bs4 import BeautifulSoup

URL = "https://www.tiobe.com/tiobe-index/"
HEADERS = {
    "User-Agent": ("Mozilla/5.0 (Windows NT 10.0; Win64; x64) "
                   "AppleWebKit/537.36 (KHTML, like Gecko) "
                   "Chrome/120.0.0.0 Safari/537.36")
}


def parse_rank_table(soup):
    """解析 #top20 表：列顺序为 本月排名 / 去年同期排名 / 变化 /
    语言名称 / 评级 / 评级变化"""
    result = []
    table = soup.find("table", id="top20")
    if table is None:                                    # 页面改版时的兜底
        table = soup.find("table")

    for tr in table.find_all("tr"):
        tds = tr.find_all("td")
        if len(tds) < 6:                                 # 跳过表头行
            continue
        cells = [td.get_text(" ", strip=True) for td in tds]
        result.append({
            "排名": cells[0],
            "去年同期排名": cells[1],
            "排名变化": cells[2],
            "编程语言": cells[4],
            "评级": cells[5],
            "评级变化": cells[6] if len(cells) > 6 else "",
        })
    return result


def parse_other_table(soup):
    """解析 #otherPL 表：21~50 名，列为 排名 / 语言 / 评级"""
    result = []
    table = soup.find("table", id="otherPL")
    if table is None:
        return result
    for tr in table.find_all("tr"):
        tds = tr.find_all("td")
        if len(tds) < 3:
            continue
        cells = [td.get_text(" ", strip=True) for td in tds]
        if not cells[0].isdigit():                        # 跳过表头
            continue
        result.append({
            "排名": cells[0],
            "去年同期排名": "",
            "排名变化": "",
            "编程语言": cells[1],
            "评级": cells[2],
            "评级变化": "",
        })
    return result


def main():
    resp = requests.get(URL, headers=HEADERS, timeout=30)
    resp.raise_for_status()
    resp.encoding = resp.apparent_encoding or "utf-8"
    soup = BeautifulSoup(resp.text, "html.parser")

    rows = parse_rank_table(soup)          # Top20
    others = parse_other_table(soup)       # 21~50 名
    all_rows = rows + others

    with open("result.csv", "w", encoding="utf-8-sig", newline="") as f:
        writer = csv.DictWriter(f, fieldnames=[
            "排名", "编程语言", "评级", "去年同期排名", "排名变化", "评级变化"])
        writer.writeheader()
        writer.writerows(all_rows)

    print("共抓取 %d 条（Top20：%d 条，21~50 名：%d 条）"
          % (len(all_rows), len(rows), len(others)))
    print("已保存到 result.csv\n")
    print("%-6s%-22s%s" % ("排名", "编程语言", "评级"))
    for row in all_rows[:10]:
        print("%-6s%-22s%s" % (row["排名"], row["编程语言"], row["评级"]))


if __name__ == "__main__":
    main()