package com.byazt.p620r;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p495l.C8763vf;
import com.byazt.p532mx.C9018t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.r.w */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 80})
public final class C9698w {
    /* JADX INFO: renamed from: vf */
    public static int m46496vf(String str) {
        if (m46495t(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = C9018t.m42238k().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            C8763vf.m40737i("AppUtils", "getAppVersionCode:" + e.getMessage());
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static vf m46494a(String str) {
        try {
            PackageManager packageManager = C9018t.m42238k().getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return m46497vf(packageManager, packageManager.getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            C8763vf.m40737i("AppUtils", "getAppInfo:" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static vf m46497vf(PackageManager packageManager, PackageInfo packageInfo) {
        String string;
        Drawable drawableLoadIcon = null;
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        String str = packageInfo.packageName;
        if (applicationInfo != null && applicationInfo.loadLabel(packageManager) != null) {
            string = applicationInfo.loadLabel(packageManager).toString();
        } else {
            string = "";
        }
        String str2 = string;
        try {
            drawableLoadIcon = applicationInfo.loadIcon(packageManager);
        } catch (Exception unused) {
        }
        return new vf(str, str2, drawableLoadIcon, applicationInfo.sourceDir, packageInfo.versionName, packageInfo.versionCode, (applicationInfo.flags & 1) != 0);
    }

    /* JADX INFO: renamed from: com.byazt.r.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 474, 480})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f43577a;

        /* JADX INFO: renamed from: dt */
        public String f43578dt;

        /* JADX INFO: renamed from: i */
        public String f43579i;

        /* JADX INFO: renamed from: mj */
        public boolean f43580mj;

        /* JADX INFO: renamed from: t */
        public Drawable f43581t;

        /* JADX INFO: renamed from: vf */
        public String f43582vf;

        /* JADX INFO: renamed from: w */
        public int f43583w;

        /* JADX INFO: renamed from: vf */
        public Drawable m46506vf() {
            return this.f43581t;
        }

        /* JADX INFO: renamed from: vf */
        public void m46508vf(Drawable drawable) {
            this.f43581t = drawable;
        }

        /* JADX INFO: renamed from: a */
        public boolean m46499a() {
            return this.f43580mj;
        }

        /* JADX INFO: renamed from: vf */
        public void m46510vf(boolean z) {
            this.f43580mj = z;
        }

        /* JADX INFO: renamed from: t */
        public String m46504t() {
            return this.f43582vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m46509vf(String str) {
            this.f43582vf = str;
        }

        /* JADX INFO: renamed from: dt */
        public String m46500dt() {
            return this.f43577a;
        }

        /* JADX INFO: renamed from: a */
        public void m46498a(String str) {
            this.f43577a = str;
        }

        /* JADX INFO: renamed from: i */
        public String m46502i() {
            return this.f43578dt;
        }

        /* JADX INFO: renamed from: t */
        public void m46505t(String str) {
            this.f43578dt = str;
        }

        /* JADX INFO: renamed from: w */
        public int m46511w() {
            return this.f43583w;
        }

        /* JADX INFO: renamed from: vf */
        public void m46507vf(int i) {
            this.f43583w = i;
        }

        /* JADX INFO: renamed from: mj */
        public String m46503mj() {
            return this.f43579i;
        }

        /* JADX INFO: renamed from: dt */
        public void m46501dt(String str) {
            this.f43579i = str;
        }

        public vf(String str, String str2, Drawable drawable, String str3, String str4, int i, boolean z) {
            m46498a(str2);
            m46508vf(drawable);
            m46509vf(str);
            m46505t(str3);
            m46501dt(str4);
            m46507vf(i);
            m46510vf(z);
        }

        public String toString() {
            return "{\n  pkg name: " + m46504t() + "\n  app icon: " + m46506vf() + "\n  app name: " + m46500dt() + "\n  app path: " + m46502i() + "\n  app v name: " + m46503mj() + "\n  app v code: " + m46511w() + "\n  is system: " + m46499a() + C3781i.f5608d;
        }
    }

    /* JADX INFO: renamed from: t */
    private static boolean m46495t(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
