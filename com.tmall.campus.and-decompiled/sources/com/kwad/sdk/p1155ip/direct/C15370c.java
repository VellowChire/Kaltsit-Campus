package com.kwad.sdk.p1155ip.direct;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.sdk.ip.direct.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15370c implements Comparable<C15370c> {

    /* JADX INFO: renamed from: ip */
    private String f59684ip;
    private boolean success;
    private int weight;
    private float bhp = -1.0f;
    private int bhv = 20;
    private int bhu = 3;
    private StringBuffer bhw = new StringBuffer();

    public C15370c(String str) {
        this.f59684ip = str;
    }

    public final String toString() {
        return "PingNetEntity{ip='" + this.f59684ip + DinamicTokenizer.TokenSQ + ", pingCount=" + this.bhu + ", pingWaitTime=" + this.bhv + ", pingTime='" + this.bhp + " ms', success=" + this.success + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: Rz */
    public final int m70089Rz() {
        return this.bhu;
    }

    public final String getIp() {
        return this.f59684ip;
    }

    public final boolean isSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: cb */
    public final void m70090cb(boolean z) {
        this.success = z;
    }

    /* JADX INFO: renamed from: RA */
    public final float m70088RA() {
        return this.bhp;
    }

    /* JADX INFO: renamed from: r */
    public final void m70092r(float f) {
        this.bhp = f;
    }

    public final int getWeight() {
        return this.weight;
    }

    /* JADX INFO: renamed from: fb */
    public final void m70091fb(int i) {
        this.weight = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C15370c c15370c) {
        return (int) (this.bhp - c15370c.bhp);
    }
}
