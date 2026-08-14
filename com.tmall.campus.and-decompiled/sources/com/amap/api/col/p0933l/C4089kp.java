package com.amap.api.col.p0933l;

import com.p1574uc.webview.base.cyclone.BSError;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.kp */
/* JADX INFO: compiled from: AmapWifi.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4089kp {

    /* JADX INFO: renamed from: a */
    public long f7627a;

    /* JADX INFO: renamed from: b */
    public String f7628b;

    /* JADX INFO: renamed from: d */
    public int f7630d;

    /* JADX INFO: renamed from: e */
    public long f7631e;

    /* JADX INFO: renamed from: g */
    public short f7633g;

    /* JADX INFO: renamed from: h */
    public boolean f7634h;

    /* JADX INFO: renamed from: c */
    public int f7629c = BSError.BSDIFF_OLD_FILE_SIZE_MISMATCA;

    /* JADX INFO: renamed from: f */
    public long f7632f = 0;

    public C4089kp(boolean z) {
        this.f7634h = z;
    }

    /* JADX INFO: renamed from: a */
    public final String m5377a() {
        return this.f7634h + "#" + this.f7627a;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C4089kp clone() {
        C4089kp c4089kp = new C4089kp(this.f7634h);
        c4089kp.f7627a = this.f7627a;
        c4089kp.f7628b = this.f7628b;
        c4089kp.f7629c = this.f7629c;
        c4089kp.f7630d = this.f7630d;
        c4089kp.f7631e = this.f7631e;
        c4089kp.f7632f = this.f7632f;
        c4089kp.f7633g = this.f7633g;
        c4089kp.f7634h = this.f7634h;
        return c4089kp;
    }

    public final String toString() {
        return "AmapWifi{mac=" + this.f7627a + ", ssid='" + this.f7628b + DinamicTokenizer.TokenSQ + ", rssi=" + this.f7629c + ", frequency=" + this.f7630d + ", timestamp=" + this.f7631e + ", lastUpdateUtcMills=" + this.f7632f + ", freshness=" + ((int) this.f7633g) + ", connected=" + this.f7634h + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: a */
    public static String m5376a(long j) {
        if (j < 0 || j > 281474976710655L) {
            return null;
        }
        return C4097kx.m5435a(C4097kx.m5436a(j), SymbolExpUtil.SYMBOL_COLON);
    }

    /* JADX INFO: renamed from: a */
    public static long m5375a(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        int i = 0;
        long j = 0;
        for (int length = str.length() - 1; length >= 0; length--) {
            long jCharAt = str.charAt(length);
            long j2 = 48;
            if (jCharAt < 48 || jCharAt > 57) {
                if (jCharAt >= 97 && jCharAt <= 102) {
                    j2 = 87;
                } else if (jCharAt >= 65 && jCharAt <= 70) {
                    j2 = 55;
                } else if (jCharAt != 58 && jCharAt != 124) {
                    return 0L;
                }
                j += (jCharAt - j2) << i;
                i += 4;
            } else {
                j += (jCharAt - j2) << i;
                i += 4;
            }
        }
        if (i != 48) {
            return 0L;
        }
        return j;
    }
}
