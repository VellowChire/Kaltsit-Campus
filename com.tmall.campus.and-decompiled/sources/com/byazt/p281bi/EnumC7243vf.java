package com.byazt.p281bi;

/* JADX INFO: renamed from: com.byazt.bi.vf */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7243vf {
    USE_KWS(0),
    USE_ALOG(1),
    USE_PITAYA(2),
    USE_OTHER(3);


    /* JADX INFO: renamed from: i */
    public long f30366i;

    /* JADX INFO: renamed from: w */
    public long f30367w;

    EnumC7243vf(int i) {
        if (i < 0 || i > 63) {
            throw new IllegalArgumentException("bit argument illegal exception,range [0,63]");
        }
        this.f30366i = 1 << i;
        this.f30367w = i;
    }

    /* JADX INFO: renamed from: vf */
    public long m29916vf() {
        return this.f30366i;
    }
}
