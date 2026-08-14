package com.taobao.android.dxcommon.expression.mega;

/* JADX INFO: loaded from: classes6.dex */
public class DXCallMegaNodeResult<T> {
    private static final DXCallMegaNodeResult VOID_RESULT = new DXCallMegaNodeResult(null, true);
    boolean isVoid;
    T result;

    public DXCallMegaNodeResult(T t) {
        this.result = t;
    }

    private DXCallMegaNodeResult(T t, boolean z) {
        this.result = t;
        this.isVoid = z;
    }

    public static DXCallMegaNodeResult ofVoidResult() {
        return VOID_RESULT;
    }

    public boolean isVoid() {
        return this.isVoid;
    }

    public T getResult() {
        return this.result;
    }
}
