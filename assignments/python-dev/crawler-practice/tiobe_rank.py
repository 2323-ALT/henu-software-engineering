# -*- coding: utf-8 -*-
"""
实验二：用 requests + BeautifulSoup 爬取 TIOBE 编程语言排行榜
-------------------------------------------------------------
目标网址：https://www.tiobe.com/tiobe-index/
保存文件：result.csv（排名、编程语言、评级、变化）

和前一个实验相比，这个页面简单得多：数据整整齐齐放在一张
<table id="top20"> 表格里，只要按行按列取文字就行。

运行方法：
  1) 先装库：pip install requests beautifulsoup4
  2) 再运行：python tiobe_rank.py
"""

import csv
import sys

import requests
from bs4 import BeautifulSoup

if hasattr(sys.stdout, "reconfigure"):
    sys.stdout.reconfigure(encoding="utf-8", errors="replace")

URL = "https://www.tiobe.com/tiobe-index/"
OUTPUT_FILE = "result.csv"

HEADERS = {
    "User-Agent": (
        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
        "(KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36"
    )
}


def fetch_page():
    """第 1 步：下载整个排行榜页面。"""
    response = requests.get(URL, headers=HEADERS, timeout=20)
    response.raise_for_status()
    response.encoding = "utf-8"
    return response.text


def parse_table(html):
    """第 2 步 + 第 3 步：找到表格，一行一行把数据取出来。"""
    soup = BeautifulSoup(html, "html.parser")

    # 页面上有好几张表，排行榜这张的 id 是 top20。
    # 按 id 找最准：find("table", id="top20")
    table = soup.find("table", id="top20")
    if table is None:
        raise RuntimeError("没找到表格，可能网站改版了，先保存 HTML 看看结构")

    rows = table.find_all("tr")       # 每一行是一个 <tr>
    data = []

    # 第 0 行是表头（"Nov 2026 / Programming Language / Ratings"），
    # 从第 1 行开始才是数据，所以用 rows[1:]
    for row in rows[1:]:
        cells = [cell.get_text(strip=True) for cell in row.find_all("td")]

        # 关键坑：表头有 6 列，但每一行数据有 7 个 <td>。
        # 原因是“Programming Language”这一列表头合并了两列
        # （文字 + 语言图标），所以数据行多出第 4 格（图标）。
        #   0:排名  1:去年同期排名  2:变化  3:图标  4:语言名  5:评级  6:变化
        if len(cells) != 7:
            continue

        rank = cells[0]
        language = cells[4]
        rating = cells[5]
        change = cells[6]
        data.append([rank, language, rating, change])

    return data


def save_csv(data, filename=OUTPUT_FILE):
    with open(filename, "w", encoding="utf-8-sig", newline="") as f:
        writer = csv.writer(f)
        writer.writerow(["排名", "编程语言", "评级", "变化"])
        writer.writerows(data)


def main():
    html = fetch_page()
    data = parse_table(html)
    save_csv(data)

    print(f"抓取完成：共 {len(data)} 种编程语言，已保存到 {OUTPUT_FILE}")
    print("-" * 40)
    # 用 " | " 连起来打印，比手写空格对齐更省事（中文字符宽度不统一，
    # 用空格补位经常对不齐）
    print("排名 | 语言 | 评级 | 变化")
    for row in data:
        print(" | ".join(row))


if __name__ == "__main__":
    main()