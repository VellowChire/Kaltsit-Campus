package com.smartdigimkt.p1316e1;

import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.e1.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17788f {

    /* JADX INFO: renamed from: a */
    public final int f65875a;

    /* JADX INFO: renamed from: b */
    public final int f65876b;

    /* JADX INFO: renamed from: c */
    public final List f65877c;

    /* JADX INFO: renamed from: d */
    public final long f65878d;

    /* JADX INFO: renamed from: e */
    public final long f65879e;

    public C17788f(AbstractC18075d abstractC18075d) {
        this.f65876b = 0;
        this.f65879e = 0L;
        this.f65875a = abstractC18075d.f66839O1;
        this.f65876b = abstractC18075d.f66848R1;
        this.f65877c = abstractC18075d.f66845Q1;
        this.f65878d = abstractC18075d.f66842P1;
        long j = abstractC18075d.f66831M;
        this.f65879e = j <= 0 ? 5000L : j;
    }

    public final String toString() {
        return "ShakeSensorSetting{shakeWay=" + this.f65875a + ", shakeStrength=" + this.f65876b + ", shakeStrengthList=" + this.f65877c + ", shakeDetectDurationTime=" + this.f65878d + ", shakeTimeMs=" + this.f65879e + DinamicTokenizer.TokenRBR;
    }
}
