package com.taobao.android.abilitykit;

/* JADX INFO: loaded from: classes6.dex */
public class AKAbilityExecuteResult<T> {
    private final T result;

    public boolean hasError() {
        return false;
    }

    public boolean isInterrupt() {
        return false;
    }

    public AKAbilityExecuteResult(T t) {
        this.result = t;
    }

    public T getResult() {
        return this.result;
    }
}
