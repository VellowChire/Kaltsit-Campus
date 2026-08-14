package com.taobao.android.dxcommon.expression;

import java.util.EmptyStackException;

/* JADX INFO: loaded from: classes6.dex */
public class DXExprStack<E> {
    private static int MAX_SIZE = 512;
    Object[] elementData;
    private int maxSize;
    int size;

    public DXExprStack() {
        this(MAX_SIZE);
    }

    public DXExprStack(int i) {
        this.size = 0;
        this.maxSize = i;
        this.elementData = new Object[i];
    }

    public E pop() {
        E ePeek = peek();
        Object[] objArr = this.elementData;
        int i = this.size - 1;
        this.size = i;
        objArr[i] = null;
        return ePeek;
    }

    public E peek() {
        int i = this.size;
        if (i == 0) {
            throw new EmptyStackException();
        }
        return (E) this.elementData[i - 1];
    }

    public E push(E e) {
        int i = this.size;
        if (i == this.maxSize) {
            throw new RuntimeException("DXExprStack stack overflow ");
        }
        this.elementData[i] = e;
        this.size = i + 1;
        return e;
    }

    public int size() {
        return this.size;
    }
}
