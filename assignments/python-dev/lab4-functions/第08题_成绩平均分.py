# 第 8 题：闭包实现学生成绩平均统计

def score_recorder():
    scores = []

    def add_score(score):
        scores.append(score)
        return round(sum(scores) / len(scores), 2)

    return add_score


if __name__ == "__main__":
    avg = score_recorder()
    for s in (90, 85, 78, 92):
        print(f"录入成绩 {s}，当前平均分：{avg(s)}")
