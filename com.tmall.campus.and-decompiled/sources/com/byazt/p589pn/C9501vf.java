package com.byazt.p589pn;

import com.baidu.mobads.sdk.internal.C5735bn;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.pn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1306, 16})
public class C9501vf {

    /* JADX INFO: renamed from: a */
    public int f42498a;

    /* JADX INFO: renamed from: vf */
    public int f42499vf;

    /* JADX INFO: renamed from: vf */
    public int m45439vf() {
        return this.f42499vf;
    }

    /* JADX INFO: renamed from: a */
    public int m45438a() {
        return this.f42498a;
    }

    public C9501vf(int i, int i2, long j) {
        if (i2 < i) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.f42499vf = i;
        this.f42498a = i2;
    }

    /* JADX INFO: renamed from: vf */
    public static C9501vf m45436vf(int i, int i2) {
        return new C9501vf(i, i2, C5735bn.f21294e);
    }

    /* JADX INFO: renamed from: vf */
    public static C9501vf m45437vf(int i, int i2, long j) {
        return new C9501vf(i, i2, j);
    }

    /* JADX INFO: renamed from: t */
    public static C9501vf m45435t() {
        return new C9501vf(1, 100, C5735bn.f21294e);
    }
}
