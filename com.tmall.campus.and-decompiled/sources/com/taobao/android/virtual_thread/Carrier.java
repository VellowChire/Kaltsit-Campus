package com.taobao.android.virtual_thread;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
class Carrier extends Thread {
    public Carrier(Runnable runnable, String str) {
        super(runnable, str);
    }
}
