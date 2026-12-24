# 第 1 题：函数式编程（10 个小题）

# (1) 取出列表/元组中奇数位索引（1、3、5…）对应的元素
def get_odd_index_items(obj):
    return obj[1::2]


# (2) 判断字符串、元组或列表的长度是否大于 6
def is_longer_than6(obj):
    return len(obj) > 6


# (3) 列表长度大于 2 时，返回前两项
def get_first_two(lst):
    return lst[:2] if len(lst) > 2 else lst


# (4) 统计字符串中数字、字母、空格和其他字符的个数
def count_str(s):
    digit = alpha = space = other = 0
    for c in s:
        if c.isdigit():
            digit += 1
        elif c.isalpha():
            alpha += 1
        elif c.isspace():
            space += 1
        else:
            other += 1
    return digit, alpha, space, other


# (5) 返回两个数字中较大的一个
def get_big(a, b):
    return a if a > b else b


# (6) 接收多个数字并求和
def sum_many(*args):
    total = 0
    for n in args:
        total += n
    return total


# (7) 返回字符串中最长的回文子串（中心扩展法）
def longest_palindrome(s):
    res = ""
    for i in range(len(s)):
        # 分别处理奇数长度和偶数长度的回文
        for l, r in ((i, i), (i, i + 1)):
            while l >= 0 and r < len(s) and s[l] == s[r]:
                if r - l + 1 > len(res):
                    res = s[l:r + 1]
                l -= 1
                r += 1
    return res


# (8) 不定长参数中，只把整型参数相加
def sum_int_only(*args):
    return sum(x for x in args if isinstance(x, int))


# (9) 把多个可迭代对象的元素依次放入动态参数 args
def expand_iter(*args):
    res = ()
    for item in args:
        res += tuple(item)
    return res


# (10) 把多个字典的元素依次放入动态参数 kwargs
def merge_dict(**kwargs):
    return kwargs


# ==================== 测试代码 ====================
if __name__ == "__main__":
    print("1.奇数索引：", get_odd_index_items([10, 20, 30, 40, 50]))
    print("2.长度>6？", is_longer_than6("abcdefg"))
    print("3.列表前两项：", get_first_two([1, 2, 3, 4]))
    print("4.字符串统计：", count_str("hello 123!"))
    print("5.较大值：", get_big(9, 15))
    print("6.多数字求和：", sum_many(1, 2, 3, 4))
    print("7.最长回文：", longest_palindrome("babad"))
    print("8.只加int：", sum_int_only(1, "2", 3, 4.5, 5))
    print("9.展开可迭代：", expand_iter([1, 2, 3], (10, 20)))
    print("10.合并字典：", merge_dict(**{"one": 1}, **{"two": 2}))
