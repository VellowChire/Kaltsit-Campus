package com.byazt.nqo;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.nqo.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, 88})
public final class C9200fo {
    /* JADX INFO: renamed from: vf */
    public static boolean m43326vf() {
        return C9207w.m43421vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m43325vf(String str) {
        C8826qa.m41121a("BtTabF", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m43316a() {
        m43325vf("bottomBar not found");
    }

    /* JADX INFO: renamed from: vf */
    public static void m43322vf(int i) {
        m43325vf("selected by history index=" + i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m43323vf(int i, int i2, String str) {
        m43325vf("selected by score index=" + i + " confidence=" + i2 + " reason=" + m43321vf((Object) str));
    }

    /* JADX INFO: renamed from: vf */
    public static void m43324vf(int i, String str) {
        m43325vf("install success tabs=" + i + " selectedLabel{" + m43315a(str) + C3781i.f5608d);
    }

    /* JADX INFO: renamed from: t */
    public static void m43320t() {
        m43325vf("install warning: tabs empty");
    }

    /* JADX INFO: renamed from: dt */
    public static void m43318dt() {
        m43325vf("redetectSelectedTab start");
    }

    /* JADX INFO: renamed from: i */
    public static void m43319i() {
        m43325vf("redetect cache invalid -> clear cached tabs");
    }

    /* JADX INFO: renamed from: a */
    public static void m43317a(int i, int i2, String str) {
        m43325vf("redetect result index=" + i + " confidence=" + i2 + " reason=" + m43321vf((Object) str));
    }

    /* JADX INFO: renamed from: a */
    public static String m43315a(String str) {
        if (str == null) {
            return "";
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return "";
        }
        return "len=" + strTrim.length() + ",hash=" + strTrim.hashCode();
    }

    /* JADX INFO: renamed from: vf */
    private static String m43321vf(Object obj) {
        return obj == null ? "" : String.valueOf(obj);
    }
}
