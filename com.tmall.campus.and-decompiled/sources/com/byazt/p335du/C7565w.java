package com.byazt.p335du;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.byazt.du.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 978, 80})
public class C7565w {

    /* JADX INFO: renamed from: a */
    public static int f32116a = 4;

    /* JADX INFO: renamed from: vf */
    public static boolean f32117vf = false;

    /* JADX INFO: renamed from: a */
    public static void m32350a(String str, String str2) {
    }

    /* JADX INFO: renamed from: a */
    public static void m32351a(String str, String str2, Throwable th) {
    }

    /* JADX INFO: renamed from: vf */
    public static void m32363vf(String str, String str2) {
    }

    /* JADX INFO: renamed from: vf */
    public static void m32364vf(String str, String str2, Throwable th) {
    }

    /* JADX INFO: renamed from: vf */
    public static void m32361vf(int i) {
        f32116a = i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m32360vf() {
        f32117vf = true;
        m32361vf(3);
    }

    /* JADX INFO: renamed from: vf */
    public static void m32365vf(String str, Object... objArr) {
        if (f32117vf && objArr != null && f32116a <= 3) {
            m32359vf(objArr);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m32362vf(String str) {
        if (f32117vf) {
            m32357t("TTLogger", str);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m32357t(String str, String str2) {
        if (f32117vf && str2 != null && f32116a <= 4) {
            C8826qa.m41136vf(str, str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m32358t(String str, String str2, Throwable th) {
        if (f32117vf) {
            if (!(str2 == null && th == null) && f32116a <= 4) {
                C8826qa.m41137vf(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m32353dt(String str, String str2) {
        if (f32117vf && str2 != null && f32116a <= 5) {
            C8826qa.m41121a(str, str2);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m32354dt(String str, String str2, Throwable th) {
        if (f32117vf) {
            if (!(str2 == null && th == null) && f32116a <= 5) {
                C8826qa.m41122a(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m32352a(String str, Object... objArr) {
        if (f32117vf && objArr != null && f32116a <= 5) {
            m32359vf(objArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m32349a(String str) {
        if (f32117vf) {
            m32355i("TTLogger", str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m32355i(String str, String str2) {
        if (f32117vf && str2 != null && f32116a <= 6) {
            C8826qa.m41125dt(str, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m32356i(String str, String str2, Throwable th) {
        if (f32117vf) {
            if (!(str2 == null && th == null) && f32116a <= 6) {
                C8826qa.m41128t(str, str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m32366vf(Throwable th) {
        m32354dt("TTLogger", "", th);
    }

    /* JADX INFO: renamed from: vf */
    private static String m32359vf(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb.append(obj.toString());
            } else {
                sb.append(" null ");
            }
            sb.append(TextNode.PADDING_TEXT);
        }
        return sb.toString();
    }
}
