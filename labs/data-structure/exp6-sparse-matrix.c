/* 实验6 压缩矩阵的转置
   用三元组表压缩存储矩阵，实现创建、显示、转置和快速转置。
   创建时校验非零元个数、下标重复、下标递增，输入错误只重输当前项。 */
#include <stdio.h>
#include <stdlib.h>

#define OK 1
#define ERROR 0
#define MAXSIZE 100      /* 三元组表最大容量 */
#define MAXRC 20         /* 最大行/列数 */

typedef int ElemType;

/* 三元组结构 */
typedef struct {
    int i, j;            /* 行号、列号 */
    ElemType e;          /* 元素值 */
} Triple;

/* 三元组表结构 */
typedef struct {
    Triple data[MAXSIZE + 1];   /* data[0] 未用，下标从1开始 */
    int mu, nu, tu;             /* 行数、列数、非零元个数 */
} TSMatrix;

/* 1.创建矩阵：带三种校验，输入错误只重输当前项 */
int CreateMatrix(TSMatrix *M) {
    int m, n, t, k, i, j, p;
    ElemType e;
    int flag;

    printf("请输入行数：");
    scanf("%d", &m);
    printf("请输入列数：");
    scanf("%d", &n);
    while (1) {
        printf("请输入非零元素个数：");
        scanf("%d", &t);
        if (t <= m * n) break;
        printf("输入错误，非零元素个数要小于等于行数乘列数，请重新输入！\n");
    }
    M->mu = m; M->nu = n; M->tu = t;

    for (k = 1; k <= t; ) {
        printf("请输入第%d个非零元素（行,列,值）：", k);
        scanf("%d,%d,%d", &i, &j, &e);

        /* 校验1：下标是否越界 */
        if (i < 1 || i > m || j < 1 || j > n) {
            printf("输入错误，下标越界，请重新输入！\n");
            continue;
        }
        /* 校验2：是否与已有元素下标重复 */
        flag = 0;
        for (p = 1; p < k; p++)
            if (M->data[p].i == i && M->data[p].j == j) { flag = 1; break; }
        if (flag) {
            printf("输入错误，输入的下标重复，请重新输入！\n");
            continue;
        }
        /* 校验3：是否按行序递增输入 */
        if (k > 1) {
            if (i < M->data[k - 1].i ||
                (i == M->data[k - 1].i && j <= M->data[k - 1].j)) {
                printf("输入错误，下标输入时要递增输入，请重新输入！\n");
                continue;
            }
        }
        M->data[k].i = i;
        M->data[k].j = j;
        M->data[k].e = e;
        k++;
    }
    printf("矩阵创建成功\n");
    return OK;
}

/* 2.销毁矩阵：把行、列、个数全部置0 */
int DestroyMatrix(TSMatrix *M) {
    M->mu = 0;
    M->nu = 0;
    M->tu = 0;
    return OK;
}

/* 3.输出矩阵：按行输出完整矩阵 */
int PrintMatrix(TSMatrix M) {
    int i, j, p = 1;
    if (M.tu == 0) { printf("矩阵为空\n"); return ERROR; }
    for (i = 1; i <= M.mu; i++) {
        for (j = 1; j <= M.nu; j++) {
            if (p <= M.tu && M.data[p].i == i && M.data[p].j == j) {
                printf("%3d", M.data[p].e);
                p++;
            } else {
                printf("%3d", 0);
            }
        }
        printf("\n");
    }
    return OK;
}

/* 4.转置：普通算法，按原矩阵的列依次扫描三元组表 */
int TransposeSMatrix(TSMatrix M, TSMatrix *T) {
    int col, p, q;
    T->mu = M.nu;   /* 转置后行列互换 */
    T->nu = M.mu;
    T->tu = M.tu;
    if (T->tu) {
        q = 1;
        for (col = 1; col <= M.nu; col++)        /* 按列号从小到大 */
            for (p = 1; p <= M.tu; p++)          /* 扫描整个三元组表 */
                if (M.data[p].j == col) {        /* 属于该列的放入转置表 */
                    T->data[q].i = M.data[p].j;
                    T->data[q].j = M.data[p].i;
                    T->data[q].e = M.data[p].e;
                    q++;
                }
    }
    return OK;
}

/* 5.快速转置：用 num[] 统计每列元素个数，cpot[] 记录每列第一个元素的位置 */
int FastTransposeSMatrix(TSMatrix M, TSMatrix *T) {
    int num[MAXRC + 1], cpot[MAXRC + 1];
    int col, p, q, t;
    T->mu = M.nu;
    T->nu = M.mu;
    T->tu = M.tu;
    if (T->tu) {
        for (col = 1; col <= M.nu; col++) num[col] = 0;
        for (t = 1; t <= M.tu; t++) num[M.data[t].j]++;      /* 统计每列个数 */
        cpot[1] = 1;
        for (col = 2; col <= M.nu; col++)
            cpot[col] = cpot[col - 1] + num[col - 1];        /* 求每列起始位置 */
        for (p = 1; p <= M.tu; p++) {                        /* 一次扫描完成转置 */
            col = M.data[p].j;
            q = cpot[col];
            T->data[q].i = M.data[p].j;
            T->data[q].j = M.data[p].i;
            T->data[q].e = M.data[p].e;
            cpot[col]++;                                     /* 该列位置后移 */
        }
    }
    return OK;
}

int main() {
    TSMatrix M, T;
    int choice;
    M.mu = M.nu = M.tu = 0;   /* 初始状态：未创建 */

    while (1) {
        printf("--------------- 三元组矩阵菜单 ---------------\n");
        printf(" 1.创建矩阵  2.销毁矩阵  3.输出矩阵\n");
        printf(" 4.转置矩阵  5.快速转置矩阵\n");
        printf("输入负数退出程序\n");
        printf("请选择：");
        scanf("%d", &choice);
        if (choice < 0) { printf("已退出程序\n"); break; }

        if (choice != 1 && M.tu == 0 && M.mu == 0) {
            printf("矩阵尚未创建，请先选择1创建矩阵！\n");
            continue;
        }
        if (choice == 1 && M.tu != 0) {
            printf("已存在矩阵，请先销毁再创建\n");
            continue;
        }

        switch (choice) {
        case 1:
            CreateMatrix(&M);
            break;
        case 2:
            DestroyMatrix(&M);
            printf("矩阵已销毁\n");
            break;
        case 3:
            PrintMatrix(M);
            break;
        case 4:
            TransposeSMatrix(M, &T);
            printf("转置后的矩阵为：\n");
            PrintMatrix(T);
            break;
        case 5:
            FastTransposeSMatrix(M, &T);
            printf("快速转置后的矩阵为：\n");
            PrintMatrix(T);
            break;
        default:
            printf("无效选项，请重新输入\n");
        }
    }
    return 0;
}
//（注：内容由AI生成）
