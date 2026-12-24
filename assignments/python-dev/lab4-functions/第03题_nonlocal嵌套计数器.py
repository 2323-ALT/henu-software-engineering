# 第 3 题：nonlocal 基本用法——嵌套函数累加器

def make_counter():
    count = 0

    def counter():
        nonlocal count
        count += 1
        return count

    return counter


if __name__ == "__main__":
    c = make_counter()
    print("第一次调用：", c())
    print("第二次调用：", c())
    print("第三次调用：", c())
    c2 = make_counter()
    print("重新创建的计数器：", c2())
