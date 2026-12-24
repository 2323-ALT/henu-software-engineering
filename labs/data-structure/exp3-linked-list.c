/* 实验3 单链表的实现及应用
   带头结点的单链表，教材第二章定义的线性表基本操作，
   提示语只出现在 main（输出函数除外），非法情况均给出提示。 */
#include <stdio.h>
#include <stdlib.h>

#define OK 1
#define ERROR 0
#define NO_EXIST 2        /* 元素不存在 */
#define NO_PRIOR 3        /* 无前驱/后继 */
#define TRUE 1
#define FALSE 0

typedef int ElemType;

/* 单链表结点结构 */
typedef struct LNode {
    ElemType data;        /* 数据域 */
    struct LNode *next;   /* 指针域 */
} LNode, *LinkList;

/* 1.初始化（或重置）：建立头结点 */
int InitList(LinkList *L) {
    *L = (LinkList)malloc(sizeof(LNode));
    if (!(*L)) return ERROR;
    (*L)->next = NULL;
    return OK;
}

/* 2.销毁：从头开始循环释放每个结点，最后 L 置空 */
int DestroyList(LinkList *L) {
    LinkList p, q;
    p = *L;
    while (p) {
        q = p->next;
        free(p);
        p = q;
    }
    *L = NULL;
    return OK;
}

/* 3.清空：保留头结点，释放其余所有结点 */
int ClearList(LinkList *L) {
    LinkList p, q;
    p = (*L)->next;
    while (p) {
        q = p->next;
        free(p);
        p = q;
    }
    (*L)->next = NULL;
    return OK;
}

/* 4.求长度：遍历计数 */
int ListLength(LinkList L) {
    int n = 0;
    LinkList p = L->next;
    while (p) { n++; p = p->next; }
    return n;
}

/* 5.取第i个元素（i从1开始） */
int GetElem(LinkList L, int i, ElemType *e) {
    LinkList p = L->next;
    int j = 1;
    while (p && j < i) { p = p->next; j++; }
    if (!p) return ERROR;          /* 位置越界 */
    *e = p->data;
    return OK;
}

/* 6.定位：返回元素e的位序，不存在返回0 */
int LocateElem(LinkList L, ElemType e) {
    LinkList p = L->next;
    int j = 1;
    while (p && p->data != e) { p = p->next; j++; }
    if (!p) return 0;
    return j;
}

/* 7.求前驱：返回OK/NO_EXIST/NO_PRIOR */
int PriorElem(LinkList L, ElemType e, ElemType *pre) {
    LinkList p = L->next, q;
    if (!p) return NO_EXIST;                 /* 空表 */
    if (p->data == e) return NO_PRIOR;       /* 第一个元素无前驱 */
    q = p;
    p = p->next;
    while (p && p->data != e) { q = p; p = p->next; }
    if (!p) return NO_EXIST;                 /* 元素不存在 */
    *pre = q->data;
    return OK;
}

/* 8.求后继：返回OK/NO_EXIST/NO_PRIOR */
int NextElem(LinkList L, ElemType e, ElemType *next) {
    LinkList p = L->next;
    if (!p) return NO_EXIST;
    while (p && p->data != e) p = p->next;
    if (!p) return NO_EXIST;
    if (!p->next) return NO_PRIOR;           /* 最后一个元素无后继 */
    *next = p->next->data;
    return OK;
}

/* 9.插入：先找到第i-1个结点，再"先连后断"接入新结点 */
int ListInsert(LinkList *L, int i, ElemType e) {
    LinkList p = *L, s;
    int j = 0;
    while (p && j < i - 1) { p = p->next; j++; }
    if (!p || j > i - 1) return ERROR;       /* 位置不合法 */
    s = (LinkList)malloc(sizeof(LNode));
    if (!s) return ERROR;
    s->data = e;
    s->next = p->next;                       /* 先连：新结点指向后继 */
    p->next = s;                             /* 后断：前驱指向新结点 */
    return OK;
}

/* 10.删除：找到第i-1个结点，改指针跳过并释放被删结点 */
int ListDelete(LinkList *L, int i, ElemType *e) {
    LinkList p = *L, q;
    int j = 0;
    while (p->next && j < i - 1) { p = p->next; j++; }
    if (!p->next || j > i - 1) return ERROR; /* 位置不合法 */
    q = p->next;
    *e = q->data;
    p->next = q->next;
    free(q);
    return OK;
}

/* 11.输出链表（输出函数，允许提示） */
void ListTraverse(LinkList L) {
    LinkList p = L->next;
    if (!p) { printf("链表为空\n"); return; }
    while (p) { printf("%d ", p->data); p = p->next; }
    printf("\n");
}

/* 12.逆序：原地反转，1,2,...,n 变为 n,...,2,1 */
int ReverseList(LinkList *L) {
    LinkList pre, cur, nxt;
    pre = NULL;
    cur = (*L)->next;
    while (cur) {
        nxt = cur->next;      /* 保存后继 */
        cur->next = pre;      /* 反转指针方向 */
        pre = cur;
        cur = nxt;
    }
    (*L)->next = pre;         /* 头结点指向新的第一个结点 */
    return OK;
}

/* 13.排序：链表冒泡排序（交换数据域），非递减 */
int SortList(LinkList *L) {
    LinkList p, q;
    ElemType t;
    int n, i, j;
    n = ListLength(*L);
    for (i = 0; i < n - 1; i++) {
        p = (*L)->next;
        for (j = 0; j < n - 1 - i; j++) {
            q = p->next;
            if (p->data > q->data) {
                t = p->data; p->data = q->data; q->data = t;
            }
            p = p->next;
        }
    }
    return OK;
}

/* 14.输入建表：先输入元素个数和元素，再按头插(1)/尾插(2)方式插入 */
int CreateList(LinkList *L, int mode) {
    int n, i;
    ElemType e;
    LinkList tail;
    printf("请输入元素个数：");
    scanf("%d", &n);
    printf("请输入%d个元素：", n);
    if (mode == 2) {           /* 尾插：先找表尾 */
        tail = *L;
        while (tail->next) tail = tail->next;
    }
    for (i = 0; i < n; i++) {
        scanf("%d", &e);
        if (mode == 1) {       /* 头插：插到头结点之后 */
            ListInsert(L, 1, e);
        } else {               /* 尾插：插到表尾之后 */
            ListInsert(L, ListLength(*L) + 1, e);
        }
    }
    return OK;
}

int main() {
    LinkList L = NULL;         /* 初始状态：未初始化 */
    ElemType e, pre, next;
    int choice, i, t, mode;

    while (1) {
        printf("--------------- 单链表菜单 ---------------\n");
        printf(" 1.初始化  2.销毁  3.清空  4.长度  5.取元素\n");
        printf(" 6.定位    7.前驱  8.后继  9.插入  10.删除\n");
        printf("11.输出   12.输入建表 13.逆序 14.排序\n");
        printf("输入负数退出程序\n");
        printf("请选择：");
        scanf("%d", &choice);
        if (choice < 0) { printf("已退出程序\n"); break; }

        if (choice != 1 && choice != 12 && L == NULL) {
            printf("链表尚未初始化，请先选择1初始化！\n");
            continue;
        }
        if (choice == 1 && L != NULL) {
            printf("已存在链表，请先销毁再初始化\n");
            continue;
        }
        if (choice >= 5 && choice <= 8 && ListLength(L) == 0) {
            printf("链表为空，无法进行该操作！\n");
            continue;
        }

        switch (choice) {
        case 1:
            if (InitList(&L) == OK) printf("链表初始化成功\n");
            else printf("初始化失败\n");
            break;
        case 2:
            DestroyList(&L);
            printf("链表已销毁\n");
            break;
        case 3:
            ClearList(&L);
            printf("链表已清空\n");
            break;
        case 4:
            printf("链表长度为：%d\n", ListLength(L));
            break;
        case 5:
            printf("请输入要获取元素的位置：");
            scanf("%d", &i);
            if (GetElem(L, i, &e) == OK) printf("第%d个元素是：%d\n", i, e);
            else printf("位置不合法（应在1~%d）\n", ListLength(L));
            break;
        case 6:
            printf("请输入要定位的元素值：");
            scanf("%d", &e);
            i = LocateElem(L, e);
            if (i == 0) printf("元素%d不存在\n", e);
            else printf("元素%d的位置是：%d\n", e, i);
            break;
        case 7:
            printf("请输入要求前驱的元素值：");
            scanf("%d", &e);
            t = PriorElem(L, e, &pre);
            if (t == OK) printf("元素%d的直接前驱是：%d\n", e, pre);
            else if (t == NO_EXIST) printf("元素%d不存在\n", e);
            else printf("第一个元素没有前驱\n");
            break;
        case 8:
            printf("请输入要求后继的元素值：");
            scanf("%d", &e);
            t = NextElem(L, e, &next);
            if (t == OK) printf("元素%d的直接后继是：%d\n", e, next);
            else if (t == NO_EXIST) printf("元素%d不存在\n", e);
            else printf("最后一个元素没有后继\n");
            break;
        case 9:
            printf("请输入插入位置和元素值（i,e）：");
            scanf("%d,%d", &i, &e);
            if (ListInsert(&L, i, e) == OK) printf("插入成功\n");
            else printf("插入失败：位置不合法（应在1~%d）\n", ListLength(L) + 1);
            break;
        case 10:
            printf("请输入要删除的位置：");
            scanf("%d", &i);
            if (ListDelete(&L, i, &e) == OK) printf("已删除元素%d\n", e);
            else printf("删除失败：位置不合法（应在1~%d）\n", ListLength(L));
            break;
        case 11:
            ListTraverse(L);
            break;
        case 12:
            printf("请选择插入方式（1-头插，2-尾插）：");
            scanf("%d", &mode);
            CreateList(&L, mode);
            printf("建表完成\n");
            ListTraverse(L);
            break;
        case 13:
            ReverseList(&L);
            printf("逆序完成：");
            ListTraverse(L);
            break;
        case 14:
            SortList(&L);
            printf("排序完成：");
            ListTraverse(L);
            break;
        default:
            printf("无效选项，请重新输入\n");
        }
    }
    return 0;
}
//（注：内容由AI生成）
