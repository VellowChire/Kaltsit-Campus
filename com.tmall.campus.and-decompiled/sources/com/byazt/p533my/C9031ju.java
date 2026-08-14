package com.byazt.p533my;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.byazt.p295cb.C7321l;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p356et.C7703w;
import com.byazt.p493kx.C8757t;
import com.byazt.p495l.C8763vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p528ms.C8991a;
import com.byazt.p532mx.Downloader;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10575qa;
import com.luck.picture.lib.config.FileSizeUnit;
import java.io.File;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.my.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 3})
public class C9031ju {

    /* JADX INFO: renamed from: a */
    public static Object[] f40149a = new Object[0];

    /* JADX INFO: renamed from: t */
    public static Object[] f40151t = new Object[73];

    /* JADX INFO: renamed from: vf */
    public static final char[] f40152vf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: dt */
    public static String f40150dt = null;

    /* JADX INFO: renamed from: vf */
    public static boolean m42424vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42394a(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    /* JADX INFO: renamed from: vf */
    public static long m42407vf(JSONObject jSONObject, String str) {
        return C8991a.m42079vf(jSONObject, str);
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m42416vf(JSONObject jSONObject, JSONObject jSONObject2) {
        return C8991a.m42082vf(jSONObject, jSONObject2);
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static JSONObject m42415vf(JSONObject jSONObject) {
        return C8991a.m42081vf(jSONObject);
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static JSONObject m42417vf(JSONObject... jSONObjectArr) {
        return C8991a.m42083vf(jSONObjectArr);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42421vf(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null) {
                if (!listQueryIntentActivities.isEmpty()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static String m42412vf(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        if (j >= FileSizeUnit.f59738GB) {
            return (j / FileSizeUnit.f59738GB) + "G";
        }
        if (j >= 1048576) {
            return (j / 1048576) + "M";
        }
        return decimalFormat.format(j / 1048576.0f) + "M";
    }

    /* JADX INFO: renamed from: vf */
    public static PackageInfo m42408vf(C8782a c8782a) {
        DownloadInfo downloadInfo;
        if (c8782a == null || (downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(c8782a.mo40693tn())) == null) {
            return null;
        }
        try {
            return C9696t.m46469vf(C7321l.getContext(), downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Drawable m42409vf(Context context, String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (context != null && !TextUtils.isEmpty(str) && (packageArchiveInfo = (packageManager = context.getPackageManager()).getPackageArchiveInfo(str, 0)) != null) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            try {
                return applicationInfo.loadIcon(packageManager);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static int m42388a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return -1;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m42400t(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
                if (packageInfo != null) {
                    return packageInfo.versionName;
                }
                return "";
            } catch (PackageManager.NameNotFoundException unused) {
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: dt */
    public static Drawable m42395dt(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                return packageManager.getApplicationInfo(str, 0).loadIcon(packageManager);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m42398i(Context context, String str) {
        if (context == null) {
            context = C7321l.getContext();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C8757t m42410vf(String str, int i, String str2) {
        C8757t c8757t = new C8757t();
        if (TextUtils.isEmpty(str)) {
            return c8757t;
        }
        try {
            PackageInfo packageInfo = C7321l.getContext().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                c8757t.m40701a(packageInfo.versionCode);
                c8757t.m40702vf(C8757t.f38857a);
                InterfaceC10575qa interfaceC10575qaM30808mj = C7321l.m30808mj();
                if (interfaceC10575qaM30808mj != null && interfaceC10575qaM30808mj.m51625vf() && !m42420vf(packageInfo.versionCode, i, packageInfo.versionName, str2)) {
                    c8757t.m40702vf(C8757t.f38858t);
                }
            }
        } catch (Exception e) {
            C8763vf.m40737i("ToolUtils", "getInstalledAppInfo:" + e.getMessage());
        }
        return c8757t;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m42420vf(int i, int i2, String str, String str2) {
        if (i2 == 0 && TextUtils.isEmpty(str2)) {
            return true;
        }
        return (i2 > 0 && i >= i2) || m42404vf(str, str2) >= 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42393a(C8782a c8782a) {
        if (c8782a == null) {
            return false;
        }
        return m42410vf(c8782a.mo40682i(), c8782a.m40801fj(), c8782a.m40842po()).m40703vf();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42423vf(DownloadModel downloadModel) {
        if (downloadModel == null) {
            return false;
        }
        return m42410vf(downloadModel.getPackageName(), downloadModel.getVersionCode(), downloadModel.getVersionName()).m40703vf();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42392a(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        if (context == null) {
            context = C7321l.getContext();
        }
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        return listQueryIntentActivities != null && listQueryIntentActivities.size() > 0;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42422vf(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null || !packageArchiveInfo.packageName.equals(str2)) {
                return false;
            }
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i == packageInfo.versionCode;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: w */
    public static boolean m42426w(Context context, String str) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null) {
                return false;
            }
            String str2 = packageArchiveInfo.packageName;
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i <= packageInfo.versionCode;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: mj */
    public static Intent m42399mj(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    /* JADX INFO: renamed from: y */
    public static Signature[] m42427y(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo != null) {
                return packageInfo.signatures;
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static Signature[] m42397g(Context context, String str) {
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 64);
            if (packageArchiveInfo != null) {
                return packageArchiveInfo.signatures;
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42425vf(Signature[] signatureArr, Signature[] signatureArr2) {
        if (signatureArr == signatureArr2) {
            return true;
        }
        if (signatureArr == null || signatureArr2 == null || signatureArr.length != signatureArr2.length) {
            return false;
        }
        for (int i = 0; i < signatureArr.length; i++) {
            Signature signature = signatureArr[i];
            if ((signature == null && signatureArr2[i] != null) || (signature != null && !signature.equals(signatureArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    @WorkerThread
    /* JADX INFO: renamed from: t */
    public static boolean m42402t(String str) {
        File file;
        Context context = C7321l.getContext();
        if (TextUtils.isEmpty(str) || !m42398i(context, str)) {
            return false;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        if (C7321l.m30801g().optInt("get_ext_dir_mode") == 0 && Build.VERSION.SDK_INT >= 29 && ((i == 29 && !Environment.isExternalStorageLegacy()) || i > 29)) {
            return true;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29 && context.getApplicationInfo().targetSdkVersion >= 29 && C7321l.m30801g().optInt("get_ext_dir_mode") == 1) {
                file = m42396fo(context, str);
            } else {
                file = new File(Environment.getExternalStorageDirectory().getPath(), "android/data/".concat(String.valueOf(str)));
            }
            if (!file.exists()) {
                return false;
            }
            long jM42432vf = C9033mj.m42432vf(file);
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                if (packageInfo.lastUpdateTime < jM42432vf) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return true;
        }
    }

    /* JADX INFO: renamed from: fo */
    public static File m42396fo(Context context, String str) {
        File parentFile = context.getExternalFilesDir(null).getParentFile();
        File file = new File((parentFile != null ? parentFile.getParent() : null) + File.separator + str);
        StringBuilder sb = new StringBuilder("getExtDir: file.toString()-->");
        sb.append(file.toString());
        C8763vf.m40734a("ToolUtils", sb.toString());
        return file;
    }

    /* JADX INFO: renamed from: vf */
    public static int m42403vf(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: vf */
    public static String m42413vf(String str, int i) {
        if (i == 0) {
            return "";
        }
        return (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    /* JADX INFO: renamed from: vf */
    public static int m42404vf(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str.equals(str2)) {
                    return 0;
                }
                String[] strArrSplit = str.split("\\.");
                String[] strArrSplit2 = str2.split("\\.");
                int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
                int i = 0;
                int i2 = 0;
                while (i < iMin) {
                    i2 = Integer.parseInt(strArrSplit[i]) - Integer.parseInt(strArrSplit2[i]);
                    if (i2 != 0) {
                        break;
                    }
                    i++;
                }
                if (i2 != 0) {
                    return i2 > 0 ? 1 : -1;
                }
                for (int i3 = i; i3 < strArrSplit.length; i3++) {
                    if (Integer.parseInt(strArrSplit[i3]) > 0) {
                        return 1;
                    }
                }
                while (i < strArrSplit2.length) {
                    if (Integer.parseInt(strArrSplit2[i]) > 0) {
                        return -1;
                    }
                    i++;
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return -2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m42414vf(String... strArr) {
        return C8991a.m42080vf(strArr);
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static <T> T m42411vf(T... tArr) {
        if (tArr == null) {
            throw new IllegalArgumentException("args is null");
        }
        for (T t : tArr) {
            if (t != null) {
                return t;
            }
        }
        throw new IllegalArgumentException("args is null");
    }

    /* JADX INFO: renamed from: a */
    public static long m42389a(long j) {
        try {
            return m42406vf(Environment.getExternalStorageDirectory(), j);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return j;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42419vf() {
        try {
            if (C7321l.getContext().getPackageManager().getPackageInfo(C7321l.getContext().getPackageName(), 0).applicationInfo.targetSdkVersion >= 33) {
                if (Build.VERSION.SDK_INT >= 33) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m42406vf(File file, long j) {
        if (file == null) {
            return j;
        }
        try {
            return C7703w.m33480dt(file.getAbsolutePath());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return j;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m42405vf(File file) {
        if (file == null) {
            return -1L;
        }
        try {
            return new StatFs(file.getAbsolutePath()).getTotalBytes();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42391a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: vf */
    public static void m42418vf(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.putOpt(str, obj);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: t */
    public static void m42401t() {
        try {
            if (C7321l.m30803i().mo39041vf(C7321l.getContext(), "android.permission.REORDER_TASKS")) {
                ActivityManager activityManager = (ActivityManager) C7321l.getContext().getSystemService("activity");
                for (ActivityManager.RunningTaskInfo runningTaskInfo : activityManager.getRunningTasks(20)) {
                    if (C7321l.getContext().getPackageName().equals(runningTaskInfo.topActivity.getPackageName())) {
                        activityManager.moveTaskToFront(runningTaskInfo.id, 1);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m42390a(JSONObject jSONObject) {
        HashMap<String, String> map = new HashMap<>();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
                return map;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return map;
    }
}
