package com.byazt.p505ln;

import android.text.TextUtils;
import android.util.Log;
import com.byazt.p253ac.InterfaceC6960vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.byazt.ln.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 50})
public final class C8826qa {

    /* JADX INFO: renamed from: a */
    public static int f39195a = 4;

    /* JADX INFO: renamed from: dt */
    public static String f39196dt = "";

    /* JADX INFO: renamed from: t */
    public static InterfaceC6960vf f39197t = null;

    /* JADX INFO: renamed from: vf */
    public static boolean f39198vf = false;

    /* JADX INFO: renamed from: vf */
    public static void m41134vf(InterfaceC6960vf interfaceC6960vf) {
        f39197t = interfaceC6960vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41132vf(int i) {
        f39195a = i;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m41140vf() {
        return f39195a <= 3;
    }

    /* JADX INFO: renamed from: a */
    public static void m41119a() {
        f39198vf = true;
        m41132vf(3);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m41130t() {
        return f39198vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41135vf(String str) {
        if (f39198vf) {
            m41136vf("Logger", str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41136vf(String str, String str2) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26517vf(m41124dt(str), str2);
        }
        if (f39198vf && str2 != null && f39195a <= 4) {
            Log.i(m41124dt(str), str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41137vf(String str, String str2, Throwable th) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26517vf(m41124dt(str), str2 + Log.getStackTraceString(th));
        }
        if (f39198vf) {
            if (!(str2 == null && th == null) && f39195a <= 4) {
                Log.i(m41124dt(str), str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41138vf(String str, Object... objArr) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26517vf(m41124dt(str), m41131vf(objArr));
        }
        if (f39198vf && objArr != null && f39195a <= 4) {
            Log.i(m41124dt(str), m41131vf(objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41120a(String str) {
        if (f39198vf) {
            m41121a("Logger", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41121a(String str, String str2) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26514a(m41124dt(str), str2);
        }
        if (f39198vf && str2 != null && f39195a <= 5) {
            Log.w(m41124dt(str), str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41122a(String str, String str2, Throwable th) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26518vf(m41124dt(str), str2, th);
        }
        if (f39198vf) {
            if (!(str2 == null && th == null) && f39195a <= 5) {
                Log.w(m41124dt(str), str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41123a(String str, Object... objArr) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26514a(m41124dt(str), m41131vf(objArr));
        }
        if (f39198vf && objArr != null && f39195a <= 5) {
            Log.w(m41124dt(str), m41131vf(objArr));
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m41127t(String str, String str2) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26517vf(m41124dt(str), str2);
        }
        if (str2 == null) {
            return;
        }
        if (str == null) {
            str = "Logger";
        }
        Log.i(m41124dt(str), str2);
    }

    /* JADX INFO: renamed from: t */
    public static void m41126t(String str) {
        if (f39198vf) {
            m41125dt("Logger", str);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m41125dt(String str, String str2) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26516t(m41124dt(str), str2);
        }
        if (f39198vf && str2 != null && f39195a <= 6) {
            Log.e(m41124dt(str), str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m41128t(String str, String str2, Throwable th) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26515a(m41124dt(str), str2, th);
        }
        if (f39198vf) {
            if (!(str2 == null && th == null) && f39195a <= 6) {
                Log.e(m41124dt(str), str2, th);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m41129t(String str, Object... objArr) {
        InterfaceC6960vf interfaceC6960vf = f39197t;
        if (interfaceC6960vf != null) {
            interfaceC6960vf.mo26516t(m41124dt(str), m41131vf(objArr));
        }
        if (f39198vf && objArr != null && f39195a <= 6) {
            Log.e(m41124dt(str), m41131vf(objArr));
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m41131vf(Object... objArr) {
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

    /* JADX INFO: renamed from: dt */
    public static String m41124dt(String str) {
        if (TextUtils.isEmpty(f39196dt)) {
            return str;
        }
        return m41131vf("[" + f39196dt + "]-[" + str + "]");
    }

    /* JADX INFO: renamed from: vf */
    public static void m41139vf(Throwable th) {
        m41122a(f39196dt, "", th);
    }

    /* JADX INFO: renamed from: vf */
    public static void m41133vf(int i, String str, String str2) {
        m41136vf(str, str2);
    }
}
