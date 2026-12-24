# 第 6 题：map 函数应用（3 个小题）

# 1）自然数字符串的各位数字之和
s = input("请输入一个自然数字符串：")
print("各位数字之和：", sum(map(int, s)))

# 2）整数列表转换为字符串列表
nums = list(map(int, input("请输入若干整数（空格分隔）：").split()))
strs = list(map(str, nums))
print("转换后的字符串列表：", strs)

# 3）两个等长列表的内积
a = list(map(int, input("请输入向量 a（空格分隔）：").split()))
b = list(map(int, input("请输入向量 b（空格分隔）：").split()))
print("两个向量的内积：", sum(map(lambda x, y: x * y, a, b)))
