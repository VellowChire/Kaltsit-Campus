package com.beizi.fusion;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.beizi.fusion.d7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6135d7 {

    /* JADX INFO: renamed from: a */
    private b f23512a;

    /* JADX INFO: renamed from: com.beizi.fusion.d7$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f23513a;

        public a(Context context) {
            this.f23513a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f23513a == null) {
                return;
            }
            try {
                if ("ASUS".equals(C6135d7.this.m20666a().toUpperCase())) {
                    new C6674w0(this.f23513a).m25127a(C6135d7.this.f23512a);
                    return;
                }
                if (C6135d7.m20672c()) {
                    new C5996a9(this.f23513a).m19476a(C6135d7.this.f23512a);
                    return;
                }
                if (C6135d7.m20673d()) {
                    new C6582sk(this.f23513a).m24500a(C6135d7.this.f23512a);
                    return;
                }
                if ("ONEPLUS".equals(C6135d7.this.m20666a().toUpperCase())) {
                    new C6443nk(this.f23513a).m23371a(C6135d7.this.f23512a);
                    return;
                }
                if ("ZTE".equals(C6135d7.this.m20666a().toUpperCase())) {
                    new C6616tq(this.f23513a).m24682a(C6135d7.this.f23512a);
                    return;
                }
                if (!"FERRMEOS".equals(C6135d7.this.m20666a().toUpperCase()) && !C6135d7.this.m20675b()) {
                    if (!"SSUI".equals(C6135d7.this.m20666a().toUpperCase()) && !C6135d7.this.m20676e()) {
                        if ("SAMSUNG".equals(C6135d7.this.m20666a().toUpperCase())) {
                            new C6640um(this.f23513a).m24780a(C6135d7.this.f23512a);
                            return;
                        }
                        return;
                    }
                    new C6616tq(this.f23513a).m24682a(C6135d7.this.f23512a);
                    return;
                }
                new C6616tq(this.f23513a).m24682a(C6135d7.this.f23512a);
            } catch (Throwable unused) {
                AbstractC6396mh.m23009b("BeiZis", "getIDFromNewThead exception");
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo20677a(String str);
    }

    public C6135d7(b bVar) {
        this.f23512a = bVar;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m20672c() {
        if (Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("HUAWEI") || str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m20673d() {
        if (Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("OPPO") || str.equalsIgnoreCase("REALME") || !TextUtils.isEmpty(m20669a("ro.build.version.opporom", ""));
    }

    /* JADX INFO: renamed from: e */
    public boolean m20676e() {
        String strM20668a = m20668a("ro.ssui.product");
        return (TextUtils.isEmpty(strM20668a) || strM20668a.equalsIgnoreCase("unknown")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m20666a() {
        return Build.MANUFACTURER.toUpperCase();
    }

    /* JADX INFO: renamed from: b */
    public void m20674b(Context context) {
        String strM23549a;
        b bVar;
        try {
            AbstractC6396mh.m23009b("BeiZis", "init oaid " + m20666a());
            if ("ASUS".equals(m20666a().toUpperCase()) || m20672c()) {
                m20670a(context);
            } else if ("LENOVO".equals(m20666a().toUpperCase()) || "MOTOLORA".equals(m20666a().toUpperCase())) {
                new C6791yg(context).m26161a(this.f23512a);
            } else {
                if (!"MEIZU".equals(m20666a().toUpperCase())) {
                    if ("NUBIA".equals(m20666a().toUpperCase())) {
                        strM23549a = new C6498pj(context).m23796a();
                    } else if (m20673d() || "SAMSUNG".equals(m20666a().toUpperCase())) {
                        m20670a(context);
                    } else if ("VIVO".equals(m20666a().toUpperCase())) {
                        strM23549a = new C6210fq(context).m21251a();
                    } else if ("XIAOMI".equals(m20666a().toUpperCase()) || "BLACKSHARK".equals(m20666a().toUpperCase())) {
                        strM23549a = new C6477oq(context).m23549a();
                    } else if ("ONEPLUS".equals(m20666a().toUpperCase()) || "ZTE".equals(m20666a().toUpperCase()) || "FERRMEOS".equals(m20666a().toUpperCase()) || m20675b() || "SSUI".equals(m20666a().toUpperCase()) || m20676e()) {
                        m20670a(context);
                    }
                    bVar = this.f23512a;
                    if (bVar != null || strM23549a == null) {
                    }
                    bVar.mo20677a(strM23549a);
                    return;
                }
                new C6764xh(context).m25726a(this.f23512a);
            }
            strM23549a = null;
            bVar = this.f23512a;
            if (bVar != null) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m20669a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            AbstractC6396mh.m23009b("BeiZis", "System property invoke error: " + e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: a */
    private String m20668a(String str) {
        if (str == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20670a(Context context) {
        new Thread(new a(context)).start();
    }

    /* JADX INFO: renamed from: b */
    public boolean m20675b() {
        String strM20668a = m20668a("ro.build.freeme.label");
        return !TextUtils.isEmpty(strM20668a) && strM20668a.equalsIgnoreCase("FREEMEOS");
    }
}
