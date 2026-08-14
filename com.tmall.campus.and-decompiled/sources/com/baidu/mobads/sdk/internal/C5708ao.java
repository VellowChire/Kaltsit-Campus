package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.baidu.mobads.sdk.internal.C5707an;
import com.baidu.mobads.sdk.internal.C5748c;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ao */
/* JADX INFO: loaded from: classes2.dex */
public class C5708ao {

    /* JADX INFO: renamed from: a */
    private static final String f21080a = "PluginLoader";

    /* JADX INFO: renamed from: b */
    private static ClassLoader f21081b;

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ao$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo18019a();
    }

    /* JADX INFO: renamed from: a */
    public static void m18000a(double d, C5707an.b bVar, a aVar) {
        InterfaceC5810u interfaceC5810u = (InterfaceC5810u) C5748c.m18329a().m18330a(C5748c.a.f21378a).m18032a();
        if (interfaceC5810u != null) {
            interfaceC5810u.startLoadRemotePhp(d, bVar);
        } else if (aVar != null) {
            aVar.mo18019a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18009a() {
        return C5763co.f21455d.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static ClassLoader m17999a(String str, String str2, String str3, ClassLoader classLoader) {
        InterfaceC5810u interfaceC5810u;
        if (!m18009a()) {
            return classLoader;
        }
        if (f21081b == null && (interfaceC5810u = (InterfaceC5810u) C5748c.m18329a().m18330a(C5748c.a.f21378a).m18032a()) != null) {
            f21081b = interfaceC5810u.getClassLoaderFromJar(str, str2, str3, classLoader);
        }
        return f21081b;
    }

    /* JADX INFO: renamed from: a */
    public static void m18005a(Context context, String str, String str2) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18613a(context, str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18006a(InterfaceC5812w interfaceC5812w) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18614a(interfaceC5812w);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18001a(int i) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18609a(i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18011b(int i) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18618b(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18003a(int i, boolean z) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18611a(i, z);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18010b() {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18617b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static View m17998a(Context context) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            return interfaceC5811v.m18607a(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m18004a(Context context, String str) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18612a(context, str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Activity m18013c() {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            return interfaceC5811v.m18620c();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m18014d() {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            return interfaceC5811v.m18621d();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m18015e() {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            return interfaceC5811v.m18622e();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m18016f() {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            return interfaceC5811v.m18623f();
        }
        C5719az.m18091c().mo18142e("未能初始化小说sdk，请检查小说包和广告sdk是否匹配");
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static void m18017g() {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18624g();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18007a(boolean z) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18615a(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18002a(int i, int i2) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18619b(i, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18012b(int i, int i2) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18610a(i, i2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m18018h() {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18608a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18008a(boolean z, int i, int i2, int i3) {
        InterfaceC5811v interfaceC5811v = (InterfaceC5811v) C5748c.m18329a().m18330a(C5748c.a.f21379b).m18032a();
        if (interfaceC5811v != null) {
            interfaceC5811v.m18616a(z, i, i2, i3);
        }
    }
}
