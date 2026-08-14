package com.octopus.p1218ad.internal;

import com.octopus.p1218ad.RewardItem;

/* JADX INFO: renamed from: com.octopus.ad.internal.v */
/* JADX INFO: compiled from: RewardItemImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17321v implements RewardItem {

    /* JADX INFO: renamed from: a */
    private String f64297a;

    /* JADX INFO: renamed from: b */
    private int f64298b;

    public C17321v(String str, int i) {
        this.f64297a = str;
        this.f64298b = i;
    }

    @Override // com.octopus.p1218ad.RewardItem
    public int getAmount() {
        return this.f64298b;
    }

    @Override // com.octopus.p1218ad.RewardItem
    public String getType() {
        return this.f64297a;
    }
}
