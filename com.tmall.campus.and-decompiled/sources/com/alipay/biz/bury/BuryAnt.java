package com.alipay.biz.bury;

/* JADX INFO: loaded from: classes2.dex */
public class BuryAnt {
    public long signature = System.currentTimeMillis();

    public void forceToDeath() {
        this.signature = -1L;
    }
}
