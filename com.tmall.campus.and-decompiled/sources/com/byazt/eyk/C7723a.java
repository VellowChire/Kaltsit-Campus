package com.byazt.eyk;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.byazt.eyk.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1577, 63})
public class C7723a {

    /* JADX INFO: renamed from: a */
    public static int f32959a = 4;

    /* JADX INFO: renamed from: t */
    public static String f32960t = "";

    /* JADX INFO: renamed from: vf */
    public static boolean f32961vf = false;

    /* JADX INFO: renamed from: vf */
    public static void m33729vf(int i) {
        f32959a = i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m33728vf() {
        f32961vf = true;
        m33729vf(3);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33723a() {
        return f32961vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m33730vf(String str) {
        if (f32961vf) {
            m33731vf("Logger", str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m33731vf(String str, String str2) {
        if (f32961vf && str2 != null && f32959a <= 4) {
            C8826qa.m41136vf(m33724t(str), str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m33732vf(String str, String str2, Throwable th) {
        if (f32961vf) {
            if (!(str2 == null && th == null) && f32959a <= 4) {
                C8826qa.m41137vf(m33724t(str), str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m33733vf(String str, Object... objArr) {
        if (f32961vf && objArr != null && f32959a <= 4) {
            m33724t(str);
            m33727vf(objArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33720a(String str, String str2) {
        if (f32961vf && str2 != null && f32959a <= 5) {
            C8826qa.m41121a(m33724t(str), str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33721a(String str, String str2, Throwable th) {
        if (f32961vf) {
            if (!(str2 == null && th == null) && f32959a <= 5) {
                C8826qa.m41122a(m33724t(str), str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33722a(String str, Object... objArr) {
        if (f32961vf && objArr != null && f32959a <= 5) {
            m33724t(str);
            m33727vf(objArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33719a(String str) {
        if (f32961vf) {
            m33725t("Logger", str);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m33725t(String str, String str2) {
        if (f32961vf && str2 != null && f32959a <= 6) {
            C8826qa.m41125dt(m33724t(str), str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m33726t(String str, String str2, Throwable th) {
        if (f32961vf) {
            if (!(str2 == null && th == null) && f32959a <= 6) {
                C8826qa.m41128t(m33724t(str), str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m33727vf(Object... objArr) {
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

    /* JADX INFO: renamed from: t */
    private static String m33724t(String str) {
        if (TextUtils.isEmpty(f32960t)) {
            return str;
        }
        return m33727vf("[" + f32960t + "]-[" + str + "]");
    }
}
