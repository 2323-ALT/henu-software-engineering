# -*- coding: utf-8 -*-
# 实验7 任务2：把 StudentInfo.csv 的信息以字典形式存到列表里
import csv

CSV_FILE = "StudentInfo.csv"

student_list = []
with open(CSV_FILE, "r", encoding="utf-8-sig", newline="") as f:
    reader = csv.DictReader(f)          # 字典方式读取，键为表头
    for row in reader:
        student_list.append(dict(row))  # 每行一个字典

print("共读取到 %d 条学生记录：" % len(student_list))
for i, stu in enumerate(student_list, 1):
    print("%d. %s" % (i, stu))

print("列表的数据类型：%s" % type(student_list))
print("每个元素的数据类型：%s" % type(student_list[0]))
print("第 1 条记录的姓名：%s" % student_list[0]["姓名"])