package com.byazt.xft;

import android.content.Context;
import com.byazt.p575oy.C9406n;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ukq.InterfaceC10229vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xft.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1919, 15})
public class C10709t {

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10229vf f49013vf;

    /* JADX INFO: renamed from: dt */
    private static InterfaceC10229vf m52525dt() {
        if (f49013vf == null) {
            f49013vf = C9406n.m44688vf().m44692i();
        }
        return f49013vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m52532vf(C10706a c10706a) {
        if (m52525dt() == null) {
            return;
        }
        C10710vf.m52545vf(c10706a);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52529vf() {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.destroy();
    }

    /* JADX INFO: renamed from: vf */
    public static void m52530vf(int i) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.changeLogLevel(i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52534vf(String str, String str2) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.mo49925d(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m52523a(String str, String str2) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.mo49929i(str, str2);
    }

    /* JADX INFO: renamed from: t */
    public static void m52528t(String str, String str2) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.mo49931w(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52535vf(String str, String str2, Throwable th) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.mo49932w(str, str2, th);
    }

    /* JADX INFO: renamed from: dt */
    public static void m52526dt(String str, String str2) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.mo49926e(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m52524a(String str, String str2, Throwable th) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.mo49927e(str, str2, th);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52536vf(String str, Throwable th) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.mo49928e(str, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m52522a() {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.fetchCommand();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52537vf(Context context, JSONObject jSONObject) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return false;
        }
        interfaceC10229vfM52525dt.initCLog(context, jSONObject);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m52531vf(Context context, String str, String str2) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.initCloudMessageManager(context, str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52533vf(String str) {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.setUploadHost(str);
    }

    /* JADX INFO: renamed from: t */
    public static void m52527t() {
        InterfaceC10229vf interfaceC10229vfM52525dt = m52525dt();
        if (interfaceC10229vfM52525dt == null) {
            return;
        }
        interfaceC10229vfM52525dt.execCloudManagerSafely();
    }
}
