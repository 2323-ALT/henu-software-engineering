# -*- coding: utf-8 -*-
"""
实验一：用 requests + BeautifulSoup 爬取豆瓣电影 Top250
--------------------------------------------------------
目标网址：https://movie.douban.com/top250
保存文件：films.csv（排名、电影名称、链接、评分、评价人数）

爬虫三步走（记住这三步，所有网页爬虫都是这个套路）：
  第 1 步  requests.get()       -> 把网页的 HTML 源码“下载”下来
  第 2 步  BeautifulSoup(...)   -> 把 HTML 变成一棵可以查找的“树”
  第 3 步  找标签 + 写 CSV      -> 从树里把想要的数据抠出来，存成表格

运行方法：
  1) 先装库：pip install requests beautifulsoup4
  2) 再运行：python douban_top250.py
"""

import csv
import re
import sys
import time

import requests
from bs4 import BeautifulSoup

# ---------------------------------------------------------------- #
# Windows 的 cmd 默认用 GBK 编码，直接 print 某些特殊字符会报
# UnicodeEncodeError。这两行把输出改成 utf-8，遇到显示不了的字符
# 用 ? 代替，而不是让程序崩溃。（第一次运行报编码错误就是这里的事）
# ---------------------------------------------------------------- #
if hasattr(sys.stdout, "reconfigure"):
    sys.stdout.reconfigure(encoding="utf-8", errors="replace")

BASE_URL = "https://movie.douban.com/top250"
OUTPUT_FILE = "films.csv"

# 豆瓣会检查“你是不是浏览器”。不写 User-Agent 大概率被拒（403）或者
# 拿到一个空页面。所以复制一份真实浏览器的身份信息带在请求里。
HEADERS = {
    "User-Agent": (
        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
        "(KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36"
    )
}


def fetch_page(start):
    """第 1 步：把某一页的 HTML 文本取回来。

    start 是这一页第一条电影在总榜里的序号：
        第 1 页 start=0，第 2 页 start=25，……，第 10 页 start=225
    """
    params = {"start": start, "filter": ""}       # 拼在网址后面的查询参数
    response = requests.get(BASE_URL, params=params, headers=HEADERS, timeout=20)

    # 请求成功时状态码是 200；403/404/500 都算失败，让它直接报错，
    # 免得后面拿到一堆乱码还继续跑
    response.raise_for_status()

    # requests 有时会把编码猜成 ISO-8859-1，中文就变成乱码。
    # 豆瓣页面确定是 utf-8，这里手动指定一下。
    response.encoding = "utf-8"
    return response.text


def parse_page(html):
    """第 2 步：把一页 HTML 解析成 25 条电影数据。"""
    soup = BeautifulSoup(html, "html.parser")

    # 每部电影都包在一个 <div class="item"> ... </div> 里
    items = soup.select("div.item")
    films = []

    for item in items:
        # 排名：<div class="pic"><em>1</em>
        rank = item.select_one("div.pic em").get_text(strip=True)

        # 片名：<div class="hd"><a><span class="title">肖申克的救赎</span>
        # 注意页面里有两个 class="title"（中文名 + 英文名），
        # select_one 只取第一个，正好是中文名
        title = item.select_one("div.hd span.title").get_text(strip=True)

        # 链接：<div class="hd"><a href="https://movie.douban.com/subject/1292052/">
        # 标签对象可以像字典一样用 ["href"] 取属性
        link = item.select_one("div.hd a")["href"]

        # 评分：<span class="rating_num" ...>9.7</span>
        rating = item.select_one("span.rating_num").get_text(strip=True)

        # 评价人数：页面上写的是“3367961人评价”，夹在一段文字里，
        # 用正则表达式把数字抠出来
        bd_text = item.select_one("div.bd").get_text(" ", strip=True)
        match = re.search(r"(\d+)人评价", bd_text)
        votes = match.group(1) if match else ""

        films.append([rank, title, link, rating, votes])

    return films


def save_csv(films, filename=OUTPUT_FILE):
    """第 3 步：把列表写进 CSV 文件。

    encoding="utf-8-sig" 里的 sig 会在文件开头加一个看不见的标记，
    这样用 Excel 双击打开时中文才不会乱码（用 utf-8 就会乱码）。
    newline="" 是 csv 模块的固定写法，防止 Windows 上每行之间多一个空行。
    """
    with open(filename, "w", encoding="utf-8-sig", newline="") as f:
        writer = csv.writer(f)
        writer.writerow(["排名", "电影名称", "链接", "评分", "评价人数"])
        writer.writerows(films)


def main():
    all_films = []

    # 一共 250 部，每页 25 部，所以 start 依次是 0, 25, 50, ..., 225
    for start in range(0, 250, 25):
        page = start // 25 + 1
        html = fetch_page(start)
        films = parse_page(html)
        all_films.extend(films)
        print(f"第 {page:>2} 页：拿到 {len(films)} 条，累计 {len(all_films)} 条")

        # 停 1 秒再爬下一页。爬太快很容易被网站当成恶意程序封掉 IP，
        # 这个礼貌的停顿叫“限速”，是爬虫的基本素养。
        time.sleep(1)

    save_csv(all_films)

    print("-" * 50)
    print(f"爬取完成：共 {len(all_films)} 部电影，已保存到 {OUTPUT_FILE}")
    print("前 3 条数据预览：")
    for film in all_films[:3]:
        print("  ", film)


# 这是 Python 的固定写法：只有“直接运行这个文件”时才执行 main()，
# 被别的文件 import 时不会自动跑。
if __name__ == "__main__":
    main()