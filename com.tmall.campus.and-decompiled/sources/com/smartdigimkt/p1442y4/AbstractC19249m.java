package com.smartdigimkt.p1442y4;

import com.smartdigimkt.sdk.api.SDMAdConst;

/* JADX INFO: renamed from: com.smartdigimkt.y4.m */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19249m {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f71011a;

    static {
        int[] iArr = new int[SDMAdConst.CURRENCY.values().length];
        f71011a = iArr;
        try {
            iArr[SDMAdConst.CURRENCY.RMB.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f71011a[SDMAdConst.CURRENCY.RMB_CENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f71011a[SDMAdConst.CURRENCY.USD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
