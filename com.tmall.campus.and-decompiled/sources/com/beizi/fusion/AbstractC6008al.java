package com.beizi.fusion;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.al */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6008al {
    /* JADX INFO: renamed from: a */
    public static String m19537a(Context context, String str) {
        int i;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return "";
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            return (packageInfo == null || (i = packageInfo.versionCode) == 0) ? "" : String.valueOf(i);
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m19539b(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                if (packageInfo != null) {
                    String str2 = packageInfo.versionName;
                    if (str2 != null) {
                        return str2;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public static String m19542d(Context context) {
        return m19543e(context);
    }

    /* JADX INFO: renamed from: e */
    public static String m19543e(Context context) {
        PackageInfo packageInfoM19545a = a.m19544a().m19545a(context);
        return packageInfoM19545a != null ? packageInfoM19545a.versionName : "";
    }

    /* JADX INFO: renamed from: c */
    public static String m19540c(Context context) {
        PackageManager packageManager;
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return "";
        }
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0)).toString();
        } catch (PackageManager.NameNotFoundException e) {
            AbstractC6556rm.m24193a(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.al$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {

        /* JADX INFO: renamed from: b */
        private static volatile a f22791b;

        /* JADX INFO: renamed from: a */
        private volatile PackageInfo f22792a;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public static a m19544a() {
            if (f22791b == null) {
                synchronized (a.class) {
                    try {
                        if (f22791b == null) {
                            f22791b = new a();
                        }
                    } finally {
                    }
                }
            }
            return f22791b;
        }

        /* JADX INFO: renamed from: a */
        public PackageInfo m19545a(Context context) {
            if (this.f22792a == null) {
                synchronized (a.class) {
                    if (this.f22792a == null) {
                        try {
                            this.f22792a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                        } catch (PackageManager.NameNotFoundException unused) {
                            this.f22792a = null;
                        }
                    }
                }
            }
            return this.f22792a;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19541c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    if (packageManager.getPackageInfo(str, 0) != null) {
                        return true;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static long m19538b(Context context) {
        PackageInfo packageInfoM19545a = a.m19544a().m19545a(context);
        if (packageInfoM19545a != null) {
            return packageInfoM19545a.lastUpdateTime;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public static long m19536a(Context context) {
        PackageInfo packageInfoM19545a = a.m19544a().m19545a(context);
        if (packageInfoM19545a != null) {
            return packageInfoM19545a.firstInstallTime;
        }
        return 0L;
    }
}
