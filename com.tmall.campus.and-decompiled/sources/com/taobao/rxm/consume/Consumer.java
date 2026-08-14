package com.taobao.rxm.consume;

/* JADX INFO: loaded from: classes6.dex */
public interface Consumer<OUT, CONTEXT> {
    CONTEXT getContext();

    void onCancellation();

    void onFailure(Throwable th);

    void onNewResult(OUT out, boolean z);

    void onProgressUpdate(float f);
}
