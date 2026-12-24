# -*- coding: utf-8 -*-
"""
实验10 任务1：爬取豆瓣电影 Top250 的电影名称、链接、评分等信息
网址：https://movie.douban.com/top250
结果保存到 films.csv
依赖：requests、beautifulsoup4（pip install requests beautifulsoup4）
"""
import csv
import time

import requests
from bs4 import BeautifulSoup

BASE_URL = "https://movie.douban.com/top250"
HEADERS = {
    # 不加 User-Agent 豆瓣会返回 418 / 403
    "User-Agent": ("Mozilla/5.0 (Windows NT 10.0; Win64; x64) "
                   "AppleWebKit/537.36 (KHTML, like Gecko) "
                   "Chrome/120.0.0.0 Safari/537.36")
}


def parse_page(html):
    """解析一页（25 部电影），返回字典列表"""
    soup = BeautifulSoup(html, "html.parser")
    films = []
    for item in soup.select("div.item"):
        # 排名：<div class="pic"><em>1</em>
        rank = item.select_one("div.pic em").get_text(strip=True)

        # 片名与链接：<div class="hd"><a href="...">
        hd_a = item.select_one("div.hd a")
        link = hd_a["href"]
        titles = item.select("div.hd span.title")
        name = titles[0].get_text(strip=True)          # 中文名
        en_name = ""
        if len(titles) > 1:                             # 第二个 span.title 是外文名
            en_name = titles[1].get_text(strip=True).lstrip("/ ").strip()

        # 评分
        rating = item.select_one("span.rating_num").get_text(strip=True)

        # 评价人数，如 "3371842人评价"
        num_box = item.select_one("div.bd div")
        comment_num = ""
        for span in num_box.find_all("span"):
            text = span.get_text(strip=True)
            if "人评价" in text:
                comment_num = text.replace("人评价", "")
                break

        # 一句话短评
        quote_tag = item.select_one("p.quote span")
        quote = quote_tag.get_text(strip=True) if quote_tag else ""

        films.append({
            "排名": rank,
            "电影名称": name,
            "外文名": en_name,
            "评分": rating,
            "评价人数": comment_num,
            "一句话短评": quote,
            "详情链接": link,
        })
    return films


def main():
    all_films = []
    for start in range(0, 250, 25):                     # 共 10 页
        url = "%s?start=%d&filter=" % (BASE_URL, start)
        print("正在抓取：%s" % url)
        resp = requests.get(url, headers=HEADERS, timeout=20)
        resp.raise_for_status()
        resp.encoding = resp.apparent_encoding or "utf-8"
        page_films = parse_page(resp.text)
        print("  本页抓到 %d 部电影" % len(page_films))
        all_films.extend(page_films)
        time.sleep(1)                                   # 放慢速度，避免被封

    with open("films.csv", "w", encoding="utf-8-sig", newline="") as f:
        writer = csv.DictWriter(f, fieldnames=[
            "排名", "电影名称", "外文名", "评分", "评价人数",
            "一句话短评", "详情链接"])
        writer.writeheader()
        writer.writerows(all_films)

    print("抓取完成，共 %d 部电影，已保存到 films.csv" % len(all_films))
    for film in all_films[:5]:
        print(film["排名"], film["电影名称"], film["评分"])


if __name__ == "__main__":
    main()