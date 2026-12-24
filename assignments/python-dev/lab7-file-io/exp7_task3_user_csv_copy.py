# -*- coding: utf-8 -*-
# 实验7 任务3：以字典格式读取 user.csv，并把内容写成 usercopy.csv
import csv

SRC = "user.csv"                    # 源文件
DST = "usercopy.csv"                # 复制出来的文件
FIELDS = ["name", "username", "email"]

# 1) 以字典格式读取 user.csv，打印每个人的名字和电子邮件地址
rows = []
with open(SRC, "r", encoding="utf-8-sig", newline="") as f:
    reader = csv.DictReader(f)
    for row in reader:
        rows.append(row)

print("user.csv 中共有 %d 条记录：" % len(rows))
for row in rows:
    print("  %s  ->  %s" % (row["name"], row["email"]))

# 2) 新建 usercopy.csv，按照 csv 写入方式把内容写进去
with open(DST, "w", encoding="utf-8-sig", newline="") as f:
    writer = csv.DictWriter(f, fieldnames=FIELDS)
    writer.writeheader()            # 先写表头
    writer.writerows(rows)          # 再写每一条记录

# 3) 重新读取 usercopy.csv，验证复制结果
print("已生成 usercopy.csv，重新读取验证：")
with open(DST, "r", encoding="utf-8-sig", newline="") as f:
    for row in csv.DictReader(f):
        print("  ", dict(row))