/* 实验8 哈夫曼树
   给定 a-z 及空格共27个字符的出现频率，构建哈夫曼树并输出编码；
   模拟发送端：输入字符串（以%结束）输出编码；
   模拟接收端：输入01串，译码输出原文。 */
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define N 27                    /* 叶子结点数：a-z + 空格 */
#define M 2 * N - 1             /* 哈夫曼树总结点数 53 */

/* 哈夫曼树结点结构（顺序存储） */
typedef struct {
    int weight;                 /* 权值 */
    int parent, lchild, rchild; /* 双亲、左孩子、右孩子下标 */
} HTNode, HuffmanTree[M + 1];   /* 下标从1开始 */

/* 27个字符的出现频率（顺序：a~z，最后是空格） */
int freq[27] = {64, 13, 22, 32, 103, 21, 15, 47, 57, 1, 5, 32, 20,
                57, 63, 15, 1, 48, 51, 80, 23, 8, 18, 1, 16, 1, 168};

typedef char **HuffmanCode;     /* 存放各字符编码的指针数组 */

/* 1.构建哈夫曼树（教材算法6.12） */
void CreateHuffmanTree(HuffmanTree HT) {
    int i, k, s1, s2;
    /* 初始化：前N个结点放叶子权值，其余置0 */
    for (i = 1; i <= M; i++) {
        HT[i].weight = 0;
        HT[i].parent = 0;
        HT[i].lchild = 0;
        HT[i].rchild = 0;
    }
    for (i = 1; i <= N; i++)
        HT[i].weight = freq[i - 1];

    /* 构造：每次选两个权值最小且无双亲的结点合并 */
    for (i = N + 1; i <= M; i++) {
        /* 选择最小的 s1 */
        s1 = 0; s2 = 0;
        for (k = 1; k < i; k++) {
            if (HT[k].parent == 0) {
                if (s1 == 0 || HT[k].weight < HT[s1].weight) {
                    s2 = s1;
                    s1 = k;
                } else if (s2 == 0 || HT[k].weight < HT[s2].weight) {
                    s2 = k;
                }
            }
        }
        /* 合并 s1、s2 为新结点 i */
        HT[s1].parent = i;
        HT[s2].parent = i;
        HT[i].lchild = s1;
        HT[i].rchild = s2;
        HT[i].weight = HT[s1].weight + HT[s2].weight;
    }
}

/* 2.根据哈夫曼树求每个字符的哈夫曼编码（教材算法6.13） */
void HuffmanCoding(HuffmanTree HT, HuffmanCode *HC) {
    char cd[N];          /* 临时存放编码的字符数组 */
    int start, c, f, i;
    *HC = (HuffmanCode)malloc((N + 1) * sizeof(char *));
    for (i = 1; i <= N; i++) {
        memset(cd, 0, sizeof(cd));   /* 清零，保证strcpy在正确位置截断 */
        start = N - 1;
        c = i;
        f = HT[i].parent;
        while (f != 0) {                 /* 从叶子结点向根结点逆向求编码 */
            if (HT[f].lchild == c) cd[--start] = '0';
            else cd[--start] = '1';
            c = f;
            f = HT[f].parent;
        }
        (*HC)[i] = (char *)malloc((N - start) * sizeof(char));
        strcpy((*HC)[i], &cd[start]);    /* 复制编码串 */
    }
}

/* 3.输出编码表 */
void PrintCode(HuffmanCode HC) {
    int i;
    for (i = 1; i <= N; i++) {
        if (i <= 26) printf("%c : %s\n", 'a' + i - 1, HC[i]);
        else printf("空格: %s\n", HC[i]);
    }
}

/* 4.发送端编码：输入字符串（以%结束），输出01编码串 */
void Encode(HuffmanCode HC) {
    char ch;
    int idx;
    printf("请输入要编码的字符串（以%%结束）：");
    while (1) {
        ch = getchar();
        if (ch == '%') break;
        if (ch == '\n') continue;
        if (ch >= 'A' && ch <= 'Z') ch = ch - 'A' + 'a';   /* 大写转小写 */
        if (ch == ' ') idx = 27;                            /* 空格 */
        else idx = ch - 'a' + 1;                            /* a~z */
        if (idx < 1 || idx > 27) continue;                  /* 非法字符跳过 */
        printf("%s", HC[idx]);
    }
    printf("\n");
}

/* 5.接收端译码：输入01串，从根沿路径走到叶子输出字符 */
void Decode(HuffmanTree HT) {
    char ch;
    int p = M;              /* 从根结点（下标M）开始 */
    printf("请输入01编码串：");
    while (1) {
        ch = getchar();
        if (ch != '0' && ch != '1') break;   /* 非0/1字符（换行等）结束 */
        if (ch == '0') p = HT[p].lchild;
        else p = HT[p].rchild;
        if (HT[p].lchild == 0 && HT[p].rchild == 0) {   /* 到达叶子 */
            if (p <= 26) printf("%c", 'a' + p - 1);
            else printf(" ");
            p = M;          /* 回到根，继续译下一个字符 */
        }
    }
    printf("\n");
}

int main() {
    HuffmanTree HT;
    HuffmanCode HC;
    int choice;
    int built = 0;          /* 是否已构建 */

    while (1) {
        printf("--------------- 哈夫曼树菜单 ---------------\n");
        printf(" 1.构建哈夫曼树并输出编码表\n");
        printf(" 2.发送端编码（输入字符串以%%结束）\n");
        printf(" 3.接收端译码（输入01串）\n");
        printf(" 4.退出\n");
        printf("请选择：");
        scanf("%d", &choice);
        if (choice == 4) { printf("已退出程序\n"); break; }
        if (choice < 1 || choice > 4) { printf("无效选项，请重新输入\n"); continue; }
        if (choice != 1 && !built) {
            printf("尚未构建哈夫曼树，请先选择1构建！\n");
            continue;
        }
        switch (choice) {
        case 1:
            CreateHuffmanTree(HT);
            HuffmanCoding(HT, &HC);
            built = 1;
            printf("哈夫曼树构建成功，各字符编码如下：\n");
            PrintCode(HC);
            break;
        case 2:
            while (getchar() != '\n');     /* 清空缓冲区 */
            Encode(HC);
            break;
        case 3:
            while (getchar() != '\n');
            Decode(HT);
            break;
        }
    }
    return 0;
}
//（注：内容由AI生成）
