package com.taobao.android.virtual_thread.adapter.trans;

/* JADX INFO: loaded from: classes6.dex */
public interface Transfer<SOURCE, TARGET> {
    TARGET load(SOURCE source);

    void store(TARGET target, SOURCE source);
}
