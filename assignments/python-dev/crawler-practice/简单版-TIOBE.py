# 最简版 TIOBE 排名：一个文件，十几行
import csv

import requests
from bs4 import BeautifulSoup

headers = {
    "User-Agent": "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 "
                  "(KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36"
}

response = requests.get("https://www.tiobe.com/tiobe-index/", headers=headers, timeout=20)
response.encoding = "utf-8"
soup = BeautifulSoup(response.text, "html.parser")

table = soup.find("table", id="top20")

f = open("result.csv", "w", encoding="utf-8-sig", newline="")
writer = csv.writer(f)
writer.writerow(["排名", "编程语言", "评级"])

for row in table.find_all("tr")[1:]:
    cells = [td.get_text(strip=True) for td in row.find_all("td")]
    if len(cells) == 7:
        writer.writerow([cells[0], cells[4], cells[5]])

f.close()
print("完成，数据在 result.csv")