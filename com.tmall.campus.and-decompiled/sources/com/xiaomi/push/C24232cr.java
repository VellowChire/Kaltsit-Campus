package com.xiaomi.push;

import java.net.InetSocketAddress;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.cr */
/* JADX INFO: loaded from: classes8.dex */
public final class C24232cr {

    /* JADX INFO: renamed from: a */
    public int f76247a;

    /* JADX INFO: renamed from: a */
    public String f76248a;

    public C24232cr(String str, int i) {
        this.f76248a = str;
        this.f76247a = i;
    }

    /* JADX INFO: renamed from: a */
    public static C24232cr m84340a(String str, int i) {
        int iLastIndexOf = str.lastIndexOf(SymbolExpUtil.SYMBOL_COLON);
        if (iLastIndexOf != -1) {
            String strSubstring = str.substring(0, iLastIndexOf);
            try {
                int i2 = Integer.parseInt(str.substring(iLastIndexOf + 1));
                if (i2 > 0) {
                    i = i2;
                }
            } catch (NumberFormatException unused) {
            }
            str = strSubstring;
        }
        return new C24232cr(str, i);
    }

    /* JADX INFO: renamed from: a */
    public static InetSocketAddress m84341a(String str, int i) {
        C24232cr c24232crM84340a = m84340a(str, i);
        return new InetSocketAddress(c24232crM84340a.m84343a(), c24232crM84340a.m84342a());
    }

    /* JADX INFO: renamed from: a */
    public int m84342a() {
        return this.f76247a;
    }

    /* JADX INFO: renamed from: a */
    public String m84343a() {
        return this.f76248a;
    }

    public String toString() {
        if (this.f76247a <= 0) {
            return this.f76248a;
        }
        return this.f76248a + SymbolExpUtil.SYMBOL_COLON + this.f76247a;
    }
}
