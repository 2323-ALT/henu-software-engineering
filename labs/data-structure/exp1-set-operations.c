#include <stdio.h>
#define MAX 100

/* 输入一个集合，边输入边去重 */
void inputSet(int s[], int len) {
    int i, j, x, repeat;
    for (i = 0; i < len; i++) {
        printf("请输入第%d个元素：", i + 1);
        scanf("%d", &x);
        repeat = 0;                          /* 先假设不重复 */
        for (j = 0; j < i; j++) {            /* 与前面已存元素比较 */
            if (s[j] == x) { repeat = 1; break; }
        }
        if (repeat) {                        /* 重复则重输 */
            printf("元素重复，请重新输入！\n");
            i--;                             /* 这一轮作废 */
        } else {
            s[i] = x;                        /* 不重复才存入 */
        }
    }
}

/* 交集：A的元素在B里也存在，则输出 */
void intersection(int a[], int lenA, int b[], int lenB) {
    int i, j, first = 1;
    printf("A∩B = {");
    for (i = 0; i < lenA; i++) {
        for (j = 0; j < lenB; j++) {
            if (a[i] == b[j]) {
                if (!first) printf(", ");
                printf("%d", a[i]);
                first = 0;
                break;
            }
        }
    }
    printf("}\n");
}

/* 并集：先输出A全部，再补上B中不在A里的 */
void unionSet(int a[], int lenA, int b[], int lenB) {
    int i, j, first = 1, inA;
    printf("A∪B = {");
    for (i = 0; i < lenA; i++) {             /* 第一步：A全部输出 */
        if (!first) printf(", ");
        printf("%d", a[i]);
        first = 0;
    }
    for (j = 0; j < lenB; j++) {             /* 第二步：处理B */
        inA = 0;
        for (i = 0; i < lenA; i++) {
            if (b[j] == a[i]) { inA = 1; break; }
        }
        if (!inA) {                          /* B的元素A里没有，才补上 */
            if (!first) printf(", ");
            printf("%d", b[j]);
            first = 0;
        }
    }
    printf("}\n");
}

/* 差集：A中不在B里的元素 */
void difference(int a[], int lenA, int b[], int lenB) {
    int i, j, first = 1, inB;
    printf("A-B = {");
    for (i = 0; i < lenA; i++) {
        inB = 0;
        for (j = 0; j < lenB; j++) {
            if (a[i] == b[j]) { inB = 1; break; }
        }
        if (!inB) {                          /* 在B里找不到，才输出 */
            if (!first) printf(", ");
            printf("%d", a[i]);
            first = 0;
        }
    }
    printf("}\n");
}

/* 判断A是否是B的子集：返回1表示是，0表示否 */
int isSubset(int a[], int lenA, int b[], int lenB) {
    int i, j, inB;
    for (i = 0; i < lenA; i++) {
        inB = 0;
        for (j = 0; j < lenB; j++) {
            if (a[i] == b[j]) { inB = 1; break; }
        }
        if (!inB) return 0;                  /* 有一个不在B里就不是 */
    }
    return 1;
}

int main() {
    int a[MAX], b[MAX];          /* 两个数组存集合A、B */
    int lenA = 0, lenB = 0;      /* 记录实际元素个数 */
    int choice;                  /* 菜单选项 */
    while (1) {
        printf("-----------------------------\n");
        printf("1. 输入集合A和B\n");
        printf("2. 求A交B\n");
        printf("3. 求A并B\n");
        printf("4. 求A-B\n");
        printf("5. 判断A是否是B的子集\n");
        printf("输入负数退出程序\n");
        printf("请选择：");
        scanf("%d", &choice);
        if (choice < 0) {                    /* 负数退出 */
            printf("已退出程序\n");
            break;
        }
        switch (choice) {
            case 1:
                printf("请输入集合A的元素个数：");
                scanf("%d", &lenA);
                inputSet(a, lenA);
                printf("请输入集合B的元素个数：");
                scanf("%d", &lenB);
                inputSet(b, lenB);
                break;
            case 2: intersection(a, lenA, b, lenB); break;
            case 3: unionSet(a, lenA, b, lenB); break;
            case 4: difference(a, lenA, b, lenB); break;
            case 5:
                if (isSubset(a, lenA, b, lenB))
                    printf("A是B的子集\n");
                else
                    printf("A不是B的子集\n");
                break;
            default:
                printf("无效选项，请重新输入\n");
        }
    }
    return 0;
}
//（注：内容由AI生成）
