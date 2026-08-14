package com.taobao.android.sopatch.transfer;

/* JADX INFO: loaded from: classes6.dex */
public interface Transfer<A, B> {
    A antiTransfer(B b);

    B transfer(A a);
}
