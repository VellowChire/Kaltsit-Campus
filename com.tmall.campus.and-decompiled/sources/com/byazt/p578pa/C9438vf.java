package com.byazt.p578pa;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.pa.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 574, 16})
public class C9438vf {
    /* JADX INFO: renamed from: a */
    public static boolean m45087a(char c) {
        if (c < 'A' || c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m45088dt(char c) {
        return '+' == c || '-' == c || '*' == c || '/' == c || '%' == c || '=' == c || '>' == c || '<' == c || '!' == c || '&' == c || '|' == c || '?' == c || ':' == c;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m45089t(char c) {
        return c >= '0' && c <= '9';
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45090vf(char c) {
        return c == ' ';
    }
}
