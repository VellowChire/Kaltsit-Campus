package com.alipay.sdk.p048m.p054c0;

import com.alipay.sdk.p048m.p092z.C3799a;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.alipay.sdk.m.c0.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3666a {

    /* JADX INFO: renamed from: a */
    public String f4948a;

    /* JADX INFO: renamed from: b */
    public String f4949b;

    /* JADX INFO: renamed from: c */
    public String f4950c;

    /* JADX INFO: renamed from: d */
    public String f4951d;

    /* JADX INFO: renamed from: e */
    public String f4952e;

    /* JADX INFO: renamed from: f */
    public String f4953f;

    /* JADX INFO: renamed from: g */
    public String f4954g;

    public C3666a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f4948a = str;
        this.f4949b = str2;
        this.f4950c = str3;
        this.f4951d = str4;
        this.f4952e = str5;
        this.f4953f = str6;
        this.f4954g = str7;
    }

    public final String toString() {
        StringBuilder sb;
        String strSubstring;
        StringBuilder sb2;
        String strSubstring2;
        StringBuilder sb3;
        String strSubstring3;
        StringBuffer stringBuffer = new StringBuffer(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Calendar.getInstance().getTime()));
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA + this.f4948a);
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA + this.f4949b);
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA + this.f4950c);
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA + this.f4951d);
        if (C3799a.m3146a(this.f4952e) || this.f4952e.length() < 20) {
            sb = new StringBuilder(SymbolExpUtil.SYMBOL_COMMA);
            strSubstring = this.f4952e;
        } else {
            sb = new StringBuilder(SymbolExpUtil.SYMBOL_COMMA);
            strSubstring = this.f4952e.substring(0, 20);
        }
        sb.append(strSubstring);
        stringBuffer.append(sb.toString());
        if (C3799a.m3146a(this.f4953f) || this.f4953f.length() < 20) {
            sb2 = new StringBuilder(SymbolExpUtil.SYMBOL_COMMA);
            strSubstring2 = this.f4953f;
        } else {
            sb2 = new StringBuilder(SymbolExpUtil.SYMBOL_COMMA);
            strSubstring2 = this.f4953f.substring(0, 20);
        }
        sb2.append(strSubstring2);
        stringBuffer.append(sb2.toString());
        if (C3799a.m3146a(this.f4954g) || this.f4954g.length() < 20) {
            sb3 = new StringBuilder(SymbolExpUtil.SYMBOL_COMMA);
            strSubstring3 = this.f4954g;
        } else {
            sb3 = new StringBuilder(SymbolExpUtil.SYMBOL_COMMA);
            strSubstring3 = this.f4954g.substring(0, 20);
        }
        sb3.append(strSubstring3);
        stringBuffer.append(sb3.toString());
        return stringBuffer.toString();
    }
}
