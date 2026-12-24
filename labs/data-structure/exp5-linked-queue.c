/* 实验5 链队列
   用链式存储结构实现教材定义的队列基本操作，
   自定义函数中不允许出现提示语和输出语句（输出函数除外）。 */
#include <stdio.h>
#include <stdlib.h>

#define OK 1
#define ERROR 0
#define TRUE 1
#define FALSE 0

typedef int ElemType;

/* 队列结点结构 */
typedef struct QNode {
    ElemType data;
    struct QNode *next;
} QNode, *QueuePtr;

/* 链队列结构：队头指针和队尾指针 */
typedef struct {
    QueuePtr front;   /* 队头指针，指向头结点 */
    QueuePtr rear;    /* 队尾指针，指向最后一个元素结点 */
} LinkQueue;

/* 1.初始化队列：建立头结点，front 和 rear 都指向它 */
int InitQueue(LinkQueue *Q) {
    Q->front = Q->rear = (QueuePtr)malloc(sizeof(QNode));
    if (!Q->front) return ERROR;
    Q->front->next = NULL;
    return OK;
}

/* 2.销毁队列：从队头开始循环释放每个结点，队列置空 */
int DestroyQueue(LinkQueue *Q) {
    QueuePtr p, q;
    p = Q->front;
    while (p) {
        q = p->next;
        free(p);
        p = q;
    }
    Q->front = Q->rear = NULL;
    return OK;
}

/* 3.清空队列：保留头结点，释放其余结点 */
int ClearQueue(LinkQueue *Q) {
    QueuePtr p, q;
    p = Q->front->next;
    while (p) {
        q = p->next;
        free(p);
        p = q;
    }
    Q->rear = Q->front;      /* 队尾回到头结点 */
    Q->front->next = NULL;
    return OK;
}

/* 4.判空：队头队尾相等即空 */
int QueueEmpty(LinkQueue Q) {
    return Q.front == Q.rear ? TRUE : FALSE;
}

/* 5.求队列长度：从头结点后继开始计数 */
int QueueLength(LinkQueue Q) {
    int n = 0;
    QueuePtr p = Q.front->next;
    while (p) { n++; p = p->next; }
    return n;
}

/* 6.取队头元素（不改变队列） */
int GetHead(LinkQueue Q, ElemType *e) {
    if (Q.front == Q.rear) return ERROR;   /* 空队列 */
    *e = Q.front->next->data;
    return OK;
}

/* 7.插入一个元素：新结点连到队尾，rear 后移 */
int EnQueue(LinkQueue *Q, ElemType e) {
    QueuePtr s = (QueuePtr)malloc(sizeof(QNode));
    if (!s) return ERROR;
    s->data = e;
    s->next = NULL;
    Q->rear->next = s;     /* 新结点接到队尾 */
    Q->rear = s;           /* 队尾指针后移 */
    return OK;
}

/* 8.删除一个元素：从队头取出并释放
   注意特殊情况：若队列只剩一个元素，删除后 rear 要重新指向头结点 */
int DeQueue(LinkQueue *Q, ElemType *e) {
    QueuePtr p;
    if (Q->front == Q->rear) return ERROR;   /* 空队列 */
    p = Q->front->next;
    *e = p->data;
    Q->front->next = p->next;                /* 头结点指向第二个元素 */
    if (Q->rear == p) Q->rear = Q->front;    /* 特殊情况两行：删的是最后一个元素 */
    free(p);
    return OK;
}

/* 9.输出所有元素（输出函数，允许输出） */
void QueueTraverse(LinkQueue Q) {
    QueuePtr p = Q.front->next;
    if (!p) { printf("队列为空\n"); return; }
    while (p) { printf("%d ", p->data); p = p->next; }
    printf("\n");
}

/* 10.重新排队：把队列A中的偶数（女生）放入B，奇数（男生）放入C，
      保持原相对顺序，A 变为空 */
int QueueDivide(LinkQueue *A, LinkQueue *B, LinkQueue *C) {
    ElemType e;
    while (!QueueEmpty(*A)) {
        DeQueue(A, &e);        /* 从A的队头依次取出 */
        if (e % 2 == 0) EnQueue(B, e);   /* 偶数进B */
        else EnQueue(C, e);              /* 奇数进C */
    }
    return OK;
}

int main() {
    LinkQueue Q, B, C;
    ElemType e;
    int choice;

    Q.front = Q.rear = NULL;   /* 初始状态：未初始化 */
    B.front = B.rear = NULL;
    C.front = C.rear = NULL;

    while (1) {
        printf("--------------- 链队列菜单 ---------------\n");
        printf(" 1.初始化  2.销毁  3.清空  4.判空  5.长度\n");
        printf(" 6.取队头  7.入队   8.出队  9.输出  10.重新排队\n");
        printf("输入负数退出程序\n");
        printf("请选择：");
        scanf("%d", &choice);
        if (choice < 0) { printf("已退出程序\n"); break; }

        if (choice != 1 && choice != 10 && Q.front == NULL) {
            printf("队列尚未初始化，请先选择1初始化！\n");
            continue;
        }
        if (choice == 1 && Q.front != NULL) {
            printf("已存在队列，请先销毁再初始化\n");
            continue;
        }

        switch (choice) {
        case 1:
            if (InitQueue(&Q) == OK) printf("队列初始化成功\n");
            else printf("初始化失败\n");
            break;
        case 2:
            DestroyQueue(&Q);
            printf("队列已销毁\n");
            break;
        case 3:
            ClearQueue(&Q);
            printf("队列已清空\n");
            break;
        case 4:
            if (QueueEmpty(Q)) printf("队列为空\n");
            else printf("队列非空\n");
            break;
        case 5:
            printf("队列长度为：%d\n", QueueLength(Q));
            break;
        case 6:
            if (GetHead(Q, &e) == OK) printf("队头元素是：%d\n", e);
            else printf("队列为空，无法取队头\n");
            break;
        case 7:
            printf("请输入要插入的元素值：");
            scanf("%d", &e);
            if (EnQueue(&Q, e) == OK) printf("元素%d入队成功\n", e);
            else printf("入队失败\n");
            break;
        case 8:
            if (DeQueue(&Q, &e) == OK) printf("出队元素是：%d\n", e);
            else printf("队列为空，无法出队\n");
            break;
        case 9:
            QueueTraverse(Q);
            break;
        case 10:
            InitQueue(&B);
            InitQueue(&C);
            QueueDivide(&Q, &B, &C);
            printf("重新排队完成\n");
            printf("队列A（原队列）：");
            QueueTraverse(Q);
            printf("队列B（女生/偶数）：");
            QueueTraverse(B);
            printf("队列C（男生/奇数）：");
            QueueTraverse(C);
            DestroyQueue(&B);
            DestroyQueue(&C);
            break;
        default:
            printf("无效选项，请重新输入\n");
        }
    }
    return 0;
}
//（注：内容由AI生成）
