package com.taobao.tcommon.core;

/* JADX INFO: loaded from: classes6.dex */
public interface BytesPool {
    void clear();

    byte[] offer(int i);

    void release(byte[] bArr);

    void resize(int i);
}
