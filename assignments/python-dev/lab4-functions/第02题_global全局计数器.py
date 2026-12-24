# 第 2 题：global 基本用法——全局计数器

count = 0


def increment():
    global count
    count += 1


if __name__ == "__main__":
    for i in range(5):
        increment()
    print("调用5次后count =", count)
