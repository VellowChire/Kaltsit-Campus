package com.taobao.rxm.consume;

/* JADX INFO: loaded from: classes6.dex */
public class ConsumeType {
    public final int mConsumeType;

    public ConsumeType(int i) {
        this.mConsumeType = i;
    }

    public boolean activeOn(int i) {
        return (i & this.mConsumeType) > 0;
    }
}
