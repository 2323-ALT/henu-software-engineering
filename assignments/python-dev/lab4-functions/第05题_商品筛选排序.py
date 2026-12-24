# 第 5 题：filter() + sorted() + lambda——商品筛选与排序

products = [
    {"name": "耳机", "price": 199, "sales": 500},
    {"name": "键盘", "price": 299, "sales": 800},
    {"name": "鼠标", "price": 99, "sales": 1200},
    {"name": "显示器", "price": 899, "sales": 300},
    {"name": "U盘", "price": 49, "sales": 2000},
    {"name": "摄像头", "price": 159, "sales": 600},
    {"name": "音箱", "price": 129, "sales": 80},
]

# 筛选：价格在 50~200 元之间，且销量大于 100
selected = list(filter(
    lambda p: 50 <= p["price"] <= 200 and p["sales"] > 100,
    products))

# 按性价比（销量 / 价格）从高到低排序
selected = sorted(
    selected, key=lambda p: p["sales"] / p["price"], reverse=True)

print("符合条件的商品（按性价比降序）：")
for p in selected:
    ratio = p["sales"] / p["price"]
    print(f"{p['name']}：价格 {p['price']} 元，"
          f"销量 {p['sales']}，性价比 {ratio:.2f}")
