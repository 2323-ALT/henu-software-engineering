#include <stdio.h>
#include <stdlib.h>

#define TRUE 1
#define FALSE 0
#define OK 1
#define ERROR 0
#define NO_EXIST 2          /* 元素不存在 */
#define NO_PRIOR 3          /* 无前驱/后继 */
#define OVERFLOW -1
#define LIST_INIT_SIZE 100  /* 初始容量 */
#define LISTINCREMENT 10    /* 扩容增量 */

typedef int ElemType;       /* 类型重定义：方便修改数据元素类型 */

/* 顺序表结构体 */
typedef struct {
    ElemType *elem;     /* 存储空间基址 */
    int length;         /* 当前长度（有效元素个数） */
    int listsize;       /* 当前分配的容量 */
} SqList;

/* 1.初始化顺序表：分配存储空间，长度为0 */
int InitList(SqList *L) {
    L->elem = (ElemType *)malloc(LIST_INIT_SIZE * sizeof(ElemType));
    if (!L->elem) return OVERFLOW;   /* 分配失败 */
    L->length = 0;
    L->listsize = LIST_INIT_SIZE;
    return OK;
}

/* 2.销毁顺序表：释放空间，指针置空 */
int DestroyList(SqList *L) {
    free(L->elem);
    L->elem = NULL;
    L->length = 0;
    L->listsize = 0;
    return OK;
}

/* 3.清空顺序表：只把长度置0，不释放空间 */
int ClearList(SqList *L) {
    L->length = 0;
    return OK;
}

/* 4.判空：长度是否为0 */
int ListEmpty(SqList L) {
    return L.length == 0 ? TRUE : FALSE;
}

/* 5.求长度：返回有效元素个数 */
int ListLength(SqList L) {
    return L.length;
}

/* 6.获取第i个位置的元素，通过参数e返回 */
int GetElem(SqList L, int i, ElemType *e) {
    if (i < 1 || i > L.length) return ERROR;  /* 位置不合法 */
    *e = L.elem[i - 1];
    return OK;
}

/* 7.定位：查找元素e，返回其位序；不存在返回0 */
int LocateElem(SqList L, ElemType e) {
    int i;
    for (i = 0; i < L.length; i++)
        if (L.elem[i] == e) return i + 1;
    return 0;
}

/* 8.求直接前驱：返回OK成功；NO_EXIST元素不存在；NO_PRIOR无前驱 */
int PriorElem(SqList L, ElemType e, ElemType *pre) {
    int pos = LocateElem(L, e);
    if (pos == 0) return NO_EXIST;      /* 元素不在表中 */
    if (pos == 1) return NO_PRIOR;      /* 第一个元素没有前驱 */
    *pre = L.elem[pos - 2];
    return OK;
}

/* 9.求直接后继：返回OK成功；NO_EXIST元素不存在；NO_PRIOR无后继 */
int NextElem(SqList L, ElemType e, ElemType *next) {
    int pos = LocateElem(L, e);
    if (pos == 0) return NO_EXIST;
    if (pos == L.length) return NO_PRIOR;  /* 最后一个元素没有后继 */
    *next = L.elem[pos];
    return OK;
}

/* 10.插入：在第i个位置插入元素e，后面的元素依次后移 */
int ListInsert(SqList *L, int i, ElemType e) {
    int j;
    ElemType *newbase;
    if (i < 1 || i > L->length + 1) return ERROR;  /* 位置不合法 */
    if (L->length >= L->listsize) {                /* 空间不够则扩容 */
        newbase = (ElemType *)realloc(L->elem, (L->listsize + LISTINCREMENT) * sizeof(ElemType));
        if (!newbase) return OVERFLOW;
        L->elem = newbase;
        L->listsize += LISTINCREMENT;
    }
    for (j = L->length; j >= i; j--)   /* 从后往前依次后移 */
        L->elem[j] = L->elem[j - 1];
    L->elem[i - 1] = e;
    L->length++;
    return OK;
}

/* 11-1.按位置删除：删除第i个元素，通过e返回被删元素 */
int ListDelete(SqList *L, int i, ElemType *e) {
    int j;
    if (i < 1 || i > L->length) return ERROR;  /* 位置不合法 */
    *e = L->elem[i - 1];
    for (j = i; j < L->length; j++)    /* 从前往后依次前移 */
        L->elem[j - 1] = L->elem[j];
    L->length--;
    return OK;
}

/* 11-2.按值删除：找到元素e并删除；不存在返回NO_EXIST */
int DeleteElem(SqList *L, ElemType e) {
    int pos = LocateElem(*L, e);
    ElemType tmp;
    if (pos == 0) return NO_EXIST;
    ListDelete(L, pos, &tmp);
    return OK;
}

/* 12.显示：输出表中所有元素 */
int ListTraverse(SqList L) {
    int i;
    if (L.length == 0) return ERROR;   /* 空表 */
    for (i = 0; i < L.length; i++)
        printf("%d ", L.elem[i]);
    printf("\n");
    return OK;
}

/* 13.排序：冒泡排序，使表中元素非递减有序 */
void SortList(SqList *L) {
    int i, j;
    ElemType t;
    for (i = 0; i < L->length - 1; i++)            /* 外层：n-1趟 */
        for (j = 0; j < L->length - 1 - i; j++)    /* 内层：比较相邻元素 */
            if (L->elem[j] > L->elem[j + 1]) {     /* 逆序则交换 */
                t = L->elem[j];
                L->elem[j] = L->elem[j + 1];
                L->elem[j + 1] = t;
            }
}

/* 14.合并两个非递减有序表（重复元素只保留一个） */
int MergeList(SqList La, SqList Lb, SqList *Lc) {
    int i = 0, j = 0;
    if (!La.elem || !Lb.elem) return ERROR;  /* 表未初始化 */
    if (InitList(Lc) != OK) return OVERFLOW;
    while (i < La.length && j < Lb.length) { /* 两表都还有元素 */
        if (La.elem[i] < Lb.elem[j]) {
            if (Lc->length == 0 || Lc->elem[Lc->length - 1] != La.elem[i])
                ListInsert(Lc, Lc->length + 1, La.elem[i]);  /* 去重后加入 */
            i++;
        } else if (La.elem[i] > Lb.elem[j]) {
            if (Lc->length == 0 || Lc->elem[Lc->length - 1] != Lb.elem[j])
                ListInsert(Lc, Lc->length + 1, Lb.elem[j]);
            j++;
        } else {                          /* 相等：只保留一个 */
            if (Lc->length == 0 || Lc->elem[Lc->length - 1] != La.elem[i])
                ListInsert(Lc, Lc->length + 1, La.elem[i]);
            i++;
            j++;
        }
    }
    while (i < La.length) {               /* 剩余部分 */
        if (Lc->length == 0 || Lc->elem[Lc->length - 1] != La.elem[i])
            ListInsert(Lc, Lc->length + 1, La.elem[i]);
        i++;
    }
    while (j < Lb.length) {
        if (Lc->length == 0 || Lc->elem[Lc->length - 1] != Lb.elem[j])
            ListInsert(Lc, Lc->length + 1, Lb.elem[j]);
        j++;
    }
    return OK;
}

int main() {
    SqList L;                /* 顺序表 */
    SqList Lb, Lc;           /* 合并用的第二表和结果表 */
    ElemType e, pre, next;
    int choice, i, n, t;
    L.elem = NULL;           /* 初始状态：未初始化 */
    L.length = 0;
    L.listsize = 0;

    while (1) {
        printf("--------------- 顺序表菜单 ---------------\n");
        printf(" 1.初始化  2.销毁  3.清空  4.判空  5.长度\n");
        printf(" 6.取元素  7.定位  8.前驱  9.后继 10.插入\n");
        printf("11.删除  12.显示 13.排序 14.合并\n");
        printf("输入负数退出程序\n");
        printf("请选择：");
        scanf("%d", &choice);
        if (choice < 0) { printf("已退出程序\n"); break; }

        if (choice != 1 && L.elem == NULL) {   /* 未初始化拦截 */
            if (choice == 13) {
                printf("请先初始化顺序表！\n");
            } else {
                printf("顺序表尚未初始化，请先选择1初始化！\n");
            }
            continue;
        }
        /* 空表时，除插入(10)、显示(12)、合并(13)外的操作给出友好提示 */
        if ((choice >= 6 && choice <= 9) || choice == 11) {
            if (L.length == 0) {
                printf("顺序表为空，无法进行该操作！\n");
                continue;
            }
        }

        switch (choice) {
            case 1:
                if (InitList(&L) == OK) printf("初始化成功！\n");
                else printf("初始化失败！\n");
                break;
            case 2:
                DestroyList(&L);
                printf("顺序表已销毁！\n");
                break;
            case 3:
                ClearList(&L);
                printf("顺序表已清空！\n");
                break;
            case 4:
                if (ListEmpty(L)) printf("顺序表为空\n");
                else printf("顺序表非空\n");
                break;
            case 5:
                printf("顺序表长度为：%d\n", ListLength(L));
                break;
            case 6:
                printf("请输入要获取元素的位置：");
                scanf("%d", &i);
                if (GetElem(L, i, &e) == OK) printf("第%d个元素是：%d\n", i, e);
                else printf("位置不合法，请重新输入！\n");
                break;
            case 7:
                printf("请输入要定位的元素值：");
                scanf("%d", &e);
                i = LocateElem(L, e);
                if (i == 0) printf("该元素不存在\n");
                else printf("元素%d的位置是：%d\n", e, i);
                break;
            case 8:
                printf("请输入要求前驱的元素值：");
                scanf("%d", &e);
                t = PriorElem(L, e, &pre);
                if (t == OK) printf("元素%d的直接前驱是：%d\n", e, pre);
                else if (t == NO_EXIST) printf("该元素不存在\n");
                else printf("第一个元素没有前驱\n");
                break;
            case 9:
                printf("请输入要求后继的元素值：");
                scanf("%d", &e);
                t = NextElem(L, e, &next);
                if (t == OK) printf("元素%d的直接后继是：%d\n", e, next);
                else if (t == NO_EXIST) printf("该元素不存在\n");
                else printf("最后一个元素没有后继\n");
                break;
            case 10:
                printf("请输入插入位置：");
                scanf("%d", &i);
                printf("请输入要插入的元素值：");
                scanf("%d", &e);
                if (ListInsert(&L, i, e) == OK) printf("插入成功！\n");
                else printf("插入位置不合法！\n");
                break;
            case 11:
                printf("删除方式：1-按位置删除，2-按值删除：");
                scanf("%d", &t);
                if (t == 1) {
                    printf("请输入要删除的位置：");
                    scanf("%d", &i);
                    if (ListDelete(&L, i, &e) == OK) printf("已删除元素%d\n", e);
                    else printf("删除位置不合法！\n");
                } else if (t == 2) {
                    printf("请输入要删除的元素值：");
                    scanf("%d", &e);
                    if (DeleteElem(&L, e) == OK) printf("已删除元素%d\n", e);
                    else printf("该元素不存在，无法删除！\n");
                }
                break;
            case 12:
                if (ListTraverse(L) == ERROR) printf("顺序表为空！\n");
                break;
            case 13:
                SortList(&L);
                printf("排序完成，结果为：");
                ListTraverse(L);
                break;
            case 14:
                printf("请输入第二个非递减有序表的元素个数：");
                scanf("%d", &n);
                InitList(&Lb);
                printf("请依次输入%d个元素（非递减）：\n", n);
                for (i = 0; i < n; i++) {
                    scanf("%d", &e);
                    ListInsert(&Lb, Lb.length + 1, e);
                }
                if (MergeList(L, Lb, &Lc) == OK) {
                    printf("合并后的有序表为：");
                    ListTraverse(Lc);
                } else {
                    printf("合并失败！\n");
                }
                DestroyList(&Lb);
                DestroyList(&Lc);
                break;
        }
    }
    return 0;
}
//（注：内容由AI生成）
