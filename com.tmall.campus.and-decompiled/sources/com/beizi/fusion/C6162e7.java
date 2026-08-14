package com.beizi.fusion;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.beizi.fusion.e7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6162e7 {

    /* JADX INFO: renamed from: a */
    private a f23814a;

    /* JADX INFO: renamed from: com.beizi.fusion.e7$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo21002a(String str);
    }

    public C6162e7(a aVar) {
        this.f23814a = aVar;
    }

    /* JADX INFO: renamed from: a */
    private String m20993a() {
        return Build.MANUFACTURER.toUpperCase();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m20997c() {
        if (Build.MANUFACTURER.equalsIgnoreCase("HUAWEI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("HUAWEI") || str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m20998d() {
        if (Build.MANUFACTURER.equalsIgnoreCase("OPPO")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("OPPO") || str.equalsIgnoreCase("REALME") || !TextUtils.isEmpty(m20995a("ro.build.version.opporom", ""));
    }

    /* JADX INFO: renamed from: b */
    public void m20999b(Context context) {
        String strM23813a;
        a aVar;
        try {
            AbstractC6556rm.m24192a("DevicesIDsHelper", "init oaid " + m20993a());
            if ("ASUS".equalsIgnoreCase(m20993a()) || m20997c()) {
                m20996a(context);
            } else if ("LENOVO".equalsIgnoreCase(m20993a()) || "MOTOLORA".equalsIgnoreCase(m20993a())) {
                new C6763xg(context).m25724a(this.f23814a);
            } else {
                if (!"MEIZU".equalsIgnoreCase(m20993a())) {
                    if ("NUBIA".equalsIgnoreCase(m20993a())) {
                        strM23813a = new C6526qj(context).m24015a();
                    } else if (m20998d() || "SAMSUNG".equalsIgnoreCase(m20993a())) {
                        m20996a(context);
                    } else if ("VIVO".equalsIgnoreCase(m20993a())) {
                        strM23813a = new C6238gq(context).m21588a();
                    } else if ("XIAOMI".equalsIgnoreCase(m20993a()) || "BLACKSHARK".equalsIgnoreCase(m20993a())) {
                        strM23813a = new C6505pq(context).m23813a();
                    } else if ("ONEPLUS".equalsIgnoreCase(m20993a()) || "ZTE".equalsIgnoreCase(m20993a()) || "FERRMEOS".equalsIgnoreCase(m20993a()) || m21000b() || "SSUI".equalsIgnoreCase(m20993a()) || m21001e()) {
                        m20996a(context);
                    }
                    aVar = this.f23814a;
                    if (aVar != null || strM23813a == null) {
                    }
                    aVar.mo21002a(strM23813a);
                    return;
                }
                new C6792yh(context).m26163a(this.f23814a);
            }
            strM23813a = null;
            aVar = this.f23814a;
            if (aVar != null) {
            }
        } catch (Throwable th) {
            AbstractC6556rm.m24193a(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m21001e() {
        String strM20994a = m20994a("ro.ssui.product");
        return (TextUtils.isEmpty(strM20994a) || strM20994a.equalsIgnoreCase("unknown")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static String m20995a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            AbstractC6556rm.m24195b("DevicesIDsHelper", "System property invoke error: " + e);
            AbstractC6556rm.m24193a(e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: a */
    private String m20994a(String str) {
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
    private void m20996a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if ("ASUS".equalsIgnoreCase(m20993a())) {
                new C6646v0(context).m24860a(this.f23814a);
                return;
            }
            if (m20997c()) {
                new C6811z8(context).m26301a(this.f23814a);
                return;
            }
            if (m20998d()) {
                new C6554rk(context).m24185a(this.f23814a);
                return;
            }
            if ("ONEPLUS".equalsIgnoreCase(m20993a())) {
                new C6399mk(context).m23029a(this.f23814a);
                return;
            }
            if ("ZTE".equalsIgnoreCase(m20993a())) {
                new C6588sq(context).m24542a(this.f23814a);
                return;
            }
            if (!"FERRMEOS".equalsIgnoreCase(m20993a()) && !m21000b()) {
                if (!"SSUI".equalsIgnoreCase(m20993a()) && !m21001e()) {
                    if ("SAMSUNG".equalsIgnoreCase(m20993a())) {
                        new C6612tm(context).m24668a(this.f23814a);
                        return;
                    }
                    return;
                }
                new C6588sq(context).m24542a(this.f23814a);
                return;
            }
            new C6588sq(context).m24542a(this.f23814a);
        } catch (Throwable th) {
            AbstractC6556rm.m24195b("DevicesIDsHelper", "getIDFromNewThead exception");
            AbstractC6556rm.m24193a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m21000b() {
        String strM20994a = m20994a("ro.build.freeme.label");
        return !TextUtils.isEmpty(strM20994a) && strM20994a.equalsIgnoreCase("FREEMEOS");
    }
}
