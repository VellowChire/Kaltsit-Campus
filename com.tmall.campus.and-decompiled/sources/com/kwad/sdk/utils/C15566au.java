package com.kwad.sdk.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.byazt.p439il.AdBaseConstants;
import com.kwad.sdk.api.core.fragment.FileProvider;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: com.kwad.sdk.utils.au */
/* JADX INFO: loaded from: classes5.dex */
public final class C15566au {

    /* JADX INFO: renamed from: com.kwad.sdk.utils.au$a */
    public interface a {
        /* JADX INFO: renamed from: d */
        void mo63325d(Throwable th);

        /* JADX INFO: renamed from: qD */
        void mo63326qD();
    }

    /* JADX INFO: renamed from: aw */
    public static boolean m71035aw(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = C15546aa.getPackageInfo(context, str, 0);
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                if (applicationInfo.enabled) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ax */
    public static boolean m71036ax(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfoNoCache = C15546aa.getPackageInfoNoCache(context, str, 0);
            if (packageInfoNoCache != null && (applicationInfo = packageInfoNoCache.applicationInfo) != null) {
                if (applicationInfo.enabled) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: dG */
    public static boolean m71039dG(Context context) {
        return m71036ax(context, "com.smile.gifmaker");
    }

    /* JADX INFO: renamed from: dH */
    public static boolean m71040dH(Context context) {
        return m71036ax(context, "com.kuaishou.nebula");
    }

    /* JADX INFO: renamed from: dI */
    public static int m71041dI(Context context) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfoNoCache = C15546aa.getPackageInfoNoCache(context, "com.smile.gifmaker", 0);
            if (packageInfoNoCache != null && (applicationInfo = packageInfoNoCache.applicationInfo) != null && applicationInfo.enabled) {
                return C15600bz.m71285aE(packageInfoNoCache.versionName, "13.10.10") ? 2 : 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: dJ */
    public static int m71042dJ(Context context) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfoNoCache = C15546aa.getPackageInfoNoCache(context, "com.kuaishou.nebula", 0);
            if (packageInfoNoCache != null && (applicationInfo = packageInfoNoCache.applicationInfo) != null && applicationInfo.enabled) {
                return C15600bz.m71285aE(packageInfoNoCache.versionName, "13.10.10") ? 2 : 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: ay */
    public static int m71037ay(@Nullable Context context, String str) {
        if (context == null || str == null || C15615d.m71333cM(context)) {
            return -1;
        }
        try {
            if (context.getApplicationInfo().targetSdkVersion >= 33 && Build.VERSION.SDK_INT >= 33) {
                return -1;
            }
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                return -1;
            }
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + str);
            return (file.exists() && file.isDirectory()) ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: az */
    public static boolean m71038az(@Nullable Context context, @Nullable String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                return false;
            }
            C14994c.m68247d("PackageUtil", "openApp context: " + context);
            launchIntentForPackage.setFlags(337641472);
            context.startActivity(launchIntentForPackage);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: hV */
    public static boolean m71043hV(@Nullable String str) {
        return m71032a(str, null);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71032a(@Nullable String str, a aVar) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            C15565at.m71011VN().m71025VP();
            Context context = ServiceProvider.getContext();
            File file = new File(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.addFlags(3);
            Uri uriForFile = getUriForFile(context, context.getPackageName() + ".adFileProvider", file);
            intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
            Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
            while (it.hasNext()) {
                context.grantUriPermission(it.next().activityInfo.packageName, uriForFile, 3);
            }
            context.startActivity(intent);
            C14962b.m68046LW();
            C15565at.m71011VN().m71027s(C14962b.getCurrentActivity());
            if (aVar == null) {
                return true;
            }
            aVar.mo63326qD();
            return true;
        } catch (Throwable th) {
            if (aVar != null) {
                aVar.mo63325d(th);
            }
            return false;
        }
    }

    private static Uri getUriForFile(@NonNull Context context, @NonNull String str, @NonNull File file) throws Throwable {
        FileOutputStream fileOutputStream;
        try {
            return FileProvider.getUriForFile(context, str, file);
        } catch (IllegalArgumentException unused) {
            C14994c.m68256w("PackageUtil", "ANR Risk -- Copying the file the location cache to avoid Huawei 'external-files-path' bug for N+ devices");
            File file2 = new File(context.getCacheDir(), "ksadsdk");
            C15637y.m71452W(file2);
            file2.mkdirs();
            File file3 = new File(file2, file.getName());
            try {
                file3.createNewFile();
            } catch (Exception unused2) {
            }
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file3);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = fileInputStream2.read(bArr);
                            if (i != -1) {
                                fileOutputStream.write(bArr, 0, i);
                            } else {
                                C14994c.m68254i("PackageUtil", "Completed Android N+ Huawei file copy. Attempting to return the cached file");
                                Uri uriForFile = FileProvider.getUriForFile(context, str, file3);
                                C15320b.closeQuietly(fileInputStream2);
                                C15320b.closeQuietly(fileOutputStream);
                                return uriForFile;
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        try {
                            C14994c.m68250e("PackageUtil", "Failed to copy the Huawei file. Re-throwing exception", e);
                            throw new IllegalArgumentException("Huawei devices are unsupported for Android N", e);
                        } catch (Throwable th) {
                            th = th;
                            C15320b.closeQuietly(fileInputStream);
                            C15320b.closeQuietly(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        C15320b.closeQuietly(fileInputStream);
                        C15320b.closeQuietly(fileOutputStream);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } catch (IOException e3) {
                e = e3;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }
    }

    /* JADX INFO: renamed from: aA */
    public static void m71033aA(String str, String str2) {
        C14994c.m68256w("PackageUtil", "saveDownloadFile " + str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C14994c.m68256w("PackageUtil", "cannot save package, has no download apk info.");
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            C14994c.m68256w("PackageUtil", "cannot save package, download apk is not exists.");
            return;
        }
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return;
        }
        C15554ai.m70946f(context, str2, file.length());
        try {
            C15554ai.m70948g(context, str2, C15537a.getFileMD5(file));
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: renamed from: hW */
    public static String m71044hW(String str) {
        PackageInfo packageArchiveInfo;
        if (!new File(str).exists()) {
            C14994c.m68256w("PackageUtil", "cannot save package, download apk is not exists.");
            return null;
        }
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 1)) == null) {
            return null;
        }
        return packageArchiveInfo.applicationInfo.packageName;
    }

    /* JADX INFO: renamed from: aB */
    public static int m71034aB(String str, String str2) {
        ApplicationInfo applicationInfo;
        C14994c.m68256w("PackageUtil", "isPackageChanged " + str + " packageName " + str2);
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return 0;
        }
        long jM70898ac = C15554ai.m70898ac(context, str);
        String strM70899ad = C15554ai.m70899ad(context, str);
        if (TextUtils.isEmpty(strM70899ad) || jM70898ac <= 0) {
            C14994c.m68256w("PackageUtil", "cannot judge package, has no download apk info.");
            return 0;
        }
        PackageInfo packageInfoNoCache = C15546aa.getPackageInfoNoCache(context, str2, 0);
        if (packageInfoNoCache == null) {
            return 0;
        }
        if (TextUtils.isEmpty(str2) || (applicationInfo = packageInfoNoCache.applicationInfo) == null || TextUtils.isEmpty(applicationInfo.publicSourceDir)) {
            C14994c.m68256w("PackageUtil", "cannot judge package, cannot get installed apk info.");
            return 0;
        }
        File file = new File(packageInfoNoCache.applicationInfo.publicSourceDir);
        if (!file.exists()) {
            C14994c.m68256w("PackageUtil", "cannot judge package, insgtalled apk is not exists.");
            return 0;
        }
        if (jM70898ac != file.length()) {
            return 1;
        }
        if (TextUtils.isEmpty(strM70899ad)) {
            C14994c.m68256w("PackageUtil", "cannot judge package, cannot calculate md5 of download file.");
            return 0;
        }
        String fileMD5 = C15537a.getFileMD5(file);
        if (!TextUtils.isEmpty(fileMD5)) {
            return strM70899ad.equalsIgnoreCase(fileMD5) ? 2 : 1;
        }
        C14994c.m68256w("PackageUtil", "cannot judge package, cannot calculate md5 of installed file.");
        return 0;
    }
}
