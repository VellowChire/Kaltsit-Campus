package com.fluid.afm.func;

/* JADX INFO: loaded from: classes4.dex */
public interface Callback<T> {
    void onFail();

    void onSuccess(T t);
}
