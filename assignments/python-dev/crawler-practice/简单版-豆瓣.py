# 最简版豆瓣 TOP250：没有函数，从上往下一行行执行
import csv
import time

import requests
from bs4 import BeautifulSoup

headers = {
    "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
                  "(KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36"
}

# 1. 打开文件，写好表头
f = open("films.csv", "w", encoding="utf-8-sig", newline="")
writer = csv.writer(f)
writer.writerow(["排名", "电影名称", "链接", "评分"])

# 2. 十页，边抓边写
for start in range(0, 250, 25):
    url = "https://movie.douban.com/top250?start=" + str(start)
    response = requests.get(url, headers=headers, timeout=20)
    response.encoding = "utf-8"
    soup = BeautifulSoup(response.text, "html.parser")

    for item in soup.select("div.item"):
        rank = item.select_one("div.pic em").get_text(strip=True)
        title = item.select_one("div.hd span.title").get_text(strip=True)
        link = item.select_one("div.hd a")["href"]
        rating = item.select_one("span.rating_num").get_text(strip=True)
        writer.writerow([rank, title, link, rating])

    print("第", start // 25 + 1, "页完成，累计", start + 25, "条")
    time.sleep(1)

# 3. 关文件
f.close()
print("全部完成，数据在 films.csv")