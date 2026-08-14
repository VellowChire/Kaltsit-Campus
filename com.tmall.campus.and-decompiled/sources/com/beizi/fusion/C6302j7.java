package com.beizi.fusion;

import android.content.Context;
import com.ali.user.open.core.Site;

/* JADX INFO: renamed from: com.beizi.fusion.j7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6302j7 {

    /* JADX INFO: renamed from: com.beizi.fusion.j7$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6302j7 f24777a = new C6302j7();
    }

    /* JADX INFO: renamed from: b */
    private int m22394b() {
        String strM22393a = m22393a("ro.product.board");
        if (strM22393a == null) {
            return 0;
        }
        String lowerCase = strM22393a.toLowerCase();
        return (lowerCase.contains("android") || lowerCase.contains("goldfish")) ? 1 : 2;
    }

    /* JADX INFO: renamed from: c */
    private int m22396c() {
        String strM22393a = m22393a("ro.build.flavor");
        if (strM22393a == null) {
            return 0;
        }
        String lowerCase = strM22393a.toLowerCase();
        return (lowerCase.contains("vbox") || lowerCase.contains("sdk_gphone")) ? 1 : 2;
    }

    /* JADX INFO: renamed from: d */
    private int m22398d() {
        String strM22393a = m22393a("ro.hardware");
        if (strM22393a == null) {
            return 0;
        }
        String lowerCase = strM22393a.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "cancro":
            case "vbox86":
            case "nox":
            case "ttvm":
            case "vbox":
            case "intel":
            case "android_x86":
                return 1;
            default:
                return 2;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m22400e() {
        String strM22393a = m22393a("ro.product.manufacturer");
        if (strM22393a == null) {
            return 0;
        }
        String lowerCase = strM22393a.toLowerCase();
        return (lowerCase.contains("genymotion") || lowerCase.contains(Site.NETEASE)) ? 1 : 2;
    }

    /* JADX INFO: renamed from: f */
    private int m22401f() {
        String strM22393a = m22393a("ro.product.model");
        if (strM22393a == null) {
            return 0;
        }
        String lowerCase = strM22393a.toLowerCase();
        return (lowerCase.contains("google_sdk") || lowerCase.contains("emulator") || lowerCase.contains("android sdk built for x86")) ? 1 : 2;
    }

    /* JADX INFO: renamed from: g */
    private int m22402g() {
        String strM22393a = m22393a("ro.board.platform");
        if (strM22393a == null) {
            return 0;
        }
        return strM22393a.toLowerCase().contains("android") ? 1 : 2;
    }

    /* JADX INFO: renamed from: h */
    public static final C6302j7 m22403h() {
        return b.f24777a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22404a(Context context) {
        int i;
        if (context == null) {
            return true;
        }
        int iM22398d = m22398d();
        if (iM22398d == 0) {
            i = 1;
        } else {
            if (iM22398d == 1) {
                return true;
            }
            i = 0;
        }
        int iM22396c = m22396c();
        if (iM22396c == 0) {
            i++;
        } else if (iM22396c == 1) {
            return true;
        }
        int iM22401f = m22401f();
        if (iM22401f == 0) {
            i++;
        } else if (iM22401f == 1) {
            return true;
        }
        int iM22400e = m22400e();
        if (iM22400e == 0) {
            i++;
        } else if (iM22400e == 1) {
            return true;
        }
        int iM22394b = m22394b();
        if (iM22394b == 0) {
            i++;
        } else if (iM22394b == 1) {
            return true;
        }
        int iM22402g = m22402g();
        if (iM22402g == 0) {
            i++;
        } else if (iM22402g == 1) {
            return true;
        }
        int iM22392a = m22392a();
        if (iM22392a == 0) {
            i += 2;
        } else if (iM22392a == 1) {
            return true;
        }
        if (!m22399d(context)) {
            i++;
        }
        if (!m22397c(context)) {
            i++;
        }
        if (!m22395b(context)) {
            i++;
        }
        return i > 3;
    }

    private C6302j7() {
    }

    /* JADX INFO: renamed from: d */
    private boolean m22399d(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m22395b(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.bluetooth");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m22397c(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.camera");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m22393a(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private int m22392a() {
        String strM22393a = m22393a("gsm.version.baseband");
        if (strM22393a == null) {
            return 0;
        }
        return strM22393a.contains(AbstractC6243h3.m21597a("MS4wLjAuMA==")) ? 1 : 2;
    }
}
