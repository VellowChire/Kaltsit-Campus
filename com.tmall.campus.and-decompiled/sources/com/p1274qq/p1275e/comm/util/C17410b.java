package com.p1274qq.p1275e.comm.util;

import android.os.SystemClock;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qq.e.comm.util.b */
/* JADX INFO: loaded from: classes6.dex */
public class C17410b {

    /* JADX INFO: renamed from: a */
    public long f64866a;

    /* JADX INFO: renamed from: b */
    public final StringBuilder f64867b = new StringBuilder();

    /* JADX INFO: renamed from: c */
    public long f64868c;

    /* JADX INFO: renamed from: a */
    public void m76291a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f64866a;
        this.f64868c += jElapsedRealtime;
        StringBuilder sb = this.f64867b;
        sb.append(jElapsedRealtime);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
    }

    /* JADX INFO: renamed from: b */
    public void m76292b() {
        m76291a();
        m76293c();
    }

    /* JADX INFO: renamed from: c */
    public void m76293c() {
        this.f64866a = SystemClock.elapsedRealtime();
    }

    public String toString() {
        int length = this.f64867b.length();
        if (length <= 0) {
            return "";
        }
        StringBuilder sbDeleteCharAt = this.f64867b.deleteCharAt(length - 1);
        sbDeleteCharAt.append(SymbolExpUtil.SYMBOL_COLON);
        sbDeleteCharAt.append(this.f64868c);
        return sbDeleteCharAt.toString();
    }
}
