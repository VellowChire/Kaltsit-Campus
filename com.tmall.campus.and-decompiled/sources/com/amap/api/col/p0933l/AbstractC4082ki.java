package com.amap.api.col.p0933l;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: renamed from: com.amap.api.col.3l.ki */
/* JADX INFO: compiled from: AmapCell.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4082ki implements Serializable {

    /* JADX INFO: renamed from: a */
    public String f7586a;

    /* JADX INFO: renamed from: b */
    public String f7587b;

    /* JADX INFO: renamed from: c */
    public int f7588c;

    /* JADX INFO: renamed from: d */
    public int f7589d;

    /* JADX INFO: renamed from: e */
    public long f7590e;

    /* JADX INFO: renamed from: f */
    public long f7591f;

    /* JADX INFO: renamed from: g */
    public int f7592g;

    /* JADX INFO: renamed from: h */
    public boolean f7593h;

    /* JADX INFO: renamed from: i */
    public boolean f7594i;

    @Override // 
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC4082ki clone();

    public AbstractC4082ki() {
        this.f7586a = "";
        this.f7587b = "";
        this.f7588c = 99;
        this.f7589d = Integer.MAX_VALUE;
        this.f7590e = 0L;
        this.f7591f = 0L;
        this.f7592g = 0;
        this.f7594i = true;
    }

    public AbstractC4082ki(boolean z, boolean z2) {
        this.f7586a = "";
        this.f7587b = "";
        this.f7588c = 99;
        this.f7589d = Integer.MAX_VALUE;
        this.f7590e = 0L;
        this.f7591f = 0L;
        this.f7592g = 0;
        this.f7593h = z;
        this.f7594i = z2;
    }

    /* JADX INFO: renamed from: b */
    public final int m5372b() {
        return m5369a(this.f7586a);
    }

    /* JADX INFO: renamed from: c */
    public final int m5373c() {
        return m5369a(this.f7587b);
    }

    /* JADX INFO: renamed from: a */
    private static int m5369a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            C4092ks.m5427a(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5371a(AbstractC4082ki abstractC4082ki) {
        this.f7586a = abstractC4082ki.f7586a;
        this.f7587b = abstractC4082ki.f7587b;
        this.f7588c = abstractC4082ki.f7588c;
        this.f7589d = abstractC4082ki.f7589d;
        this.f7590e = abstractC4082ki.f7590e;
        this.f7591f = abstractC4082ki.f7591f;
        this.f7592g = abstractC4082ki.f7592g;
        this.f7593h = abstractC4082ki.f7593h;
        this.f7594i = abstractC4082ki.f7594i;
    }

    public String toString() {
        return "AmapCell{mcc=" + this.f7586a + ", mnc=" + this.f7587b + ", signalStrength=" + this.f7588c + ", asulevel=" + this.f7589d + ", lastUpdateSystemMills=" + this.f7590e + ", lastUpdateUtcMills=" + this.f7591f + ", age=" + this.f7592g + ", main=" + this.f7593h + ", newapi=" + this.f7594i + DinamicTokenizer.TokenRBR;
    }
}
