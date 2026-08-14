package com.byazt.p620r;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.byazt.p356et.C7697fo;
import com.byazt.p356et.C7703w;
import com.byazt.p360f.C7734i;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p453j.C8487a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p577p.C9431i;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.C10091vf;
import com.byazt.p669t.InterfaceC10081dt;
import com.byazt.p669t.InterfaceC10082fo;
import com.byazt.p669t.InterfaceC10085i;
import com.byazt.p669t.InterfaceC10089mj;
import com.byazt.p669t.InterfaceC10094z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.DownloadStatus;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.luck.picture.lib.config.FileSizeUnit;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.varbto.utils.api.UtilConst;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.r.t */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 15})
public class C9696t {

    /* JADX INFO: renamed from: a */
    public static NotificationChannel f43562a;

    /* JADX INFO: renamed from: vf */
    public static int f43563vf;

    /* JADX INFO: renamed from: vf */
    private static String m46473vf(long j, long j2, String str, boolean z) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        if (z || "GB".equals(str) || "TB".equals(str)) {
            return new DecimalFormat("#.##").format(d) + TextNode.PADDING_TEXT + str;
        }
        return new DecimalFormat("#").format(d) + TextNode.PADDING_TEXT + str;
    }

    /* JADX INFO: renamed from: vf */
    public static String m46472vf(long j) {
        return m46474vf(j, true);
    }

    /* JADX INFO: renamed from: vf */
    public static String m46474vf(long j, boolean z) {
        long[] jArr = {1099511627776L, FileSizeUnit.f59738GB, 1048576, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", UtilConst.CRASH_CAT_B};
        if (j < 1) {
            return "0 " + strArr[4];
        }
        for (int i = 0; i < 5; i++) {
            long j2 = jArr[i];
            if (j >= j2) {
                return m46473vf(j, j2, strArr[i], z);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static int m46465vf(final Context context, final int i, final boolean z) {
        InterfaceC10094z interfaceC10094zM46330y = C9693dt.m46296z().m46330y();
        if (interfaceC10094zM46330y == null) {
            return m46456dt(context, i, z);
        }
        DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
        f43563vf = 1;
        interfaceC10094zM46330y.mo49101vf(downloadInfo, new InterfaceC10082fo() { // from class: com.byazt.r.t.1
            @Override // com.byazt.p669t.InterfaceC10082fo
            /* JADX INFO: renamed from: vf */
            public void mo46489vf() {
                int unused = C9696t.f43563vf = C9696t.m46456dt(context, i, z);
            }
        });
        return f43563vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static int m46456dt(Context context, int i, boolean z) {
        if (C8187vf.m37102vf(i).m37110a("notification_opt_2") == 1) {
            C8487a.m38822vf().m38832w(i);
        }
        m46478vf((Activity) C9695mj.m46441vf().m46443a());
        if (C8187vf.m37102vf(i).m37116vf("install_queue_enable", 0) == 1) {
            return C9695mj.m46441vf().m46444vf(context, i, z);
        }
        return m46450a(context, i, z);
    }

    /* JADX INFO: renamed from: a */
    public static int m46450a(final Context context, final int i, final boolean z) {
        final DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
        if (downloadInfo != null && AdBaseConstants.MIME_APK.equals(downloadInfo.getMimeType()) && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            final File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
            if (file.exists()) {
                C9018t.m42213a(new Runnable() { // from class: com.byazt.r.t.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C9693dt.m46296z().m46307l();
                        int iM46466vf = C9696t.m46466vf(context, i, z, downloadInfo, file);
                        if (iM46466vf == 1 && C9693dt.m46296z().m46300cz() != null) {
                            C9693dt.m46296z().m46300cz().mo37802vf(downloadInfo, null);
                        }
                        C9696t.m46453a(downloadInfo, z, iM46466vf);
                    }
                });
                return 1;
            }
        }
        m46453a(downloadInfo, z, 2);
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m46453a(DownloadInfo downloadInfo, boolean z, int i) {
        if (downloadInfo == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("by_user", z ? 1 : 2);
            jSONObject.put("view_result", i);
            jSONObject.put("real_package_name", downloadInfo.getFilePackageName());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C9018t.m42247oi().mo42306vf(downloadInfo.getId(), "install_view_result", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m46466vf(Context context, int i, boolean z, DownloadInfo downloadInfo, File file) {
        Process processExec;
        PackageInfo packageInfoM46470vf;
        Intent intentM46468vf;
        if (file.getPath().startsWith(Environment.getDataDirectory().getAbsolutePath())) {
            try {
                processExec = Runtime.getRuntime().exec("chmod 555 " + file.getAbsolutePath());
                try {
                    processExec.waitFor();
                } catch (Throwable th) {
                    th = th;
                    try {
                        C8826qa.m41139vf(th);
                        packageInfoM46470vf = m46470vf(downloadInfo, file);
                        if (packageInfoM46470vf == null) {
                        }
                        if (C9693dt.m46296z().m46301dt() != null) {
                        }
                        if (!m46483vf(context, downloadInfo, packageInfoM46470vf)) {
                        }
                    } finally {
                        if (processExec != null) {
                            processExec.destroy();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                processExec = null;
            }
        }
        try {
            packageInfoM46470vf = m46470vf(downloadInfo, file);
            if (packageInfoM46470vf == null) {
                try {
                    downloadInfo.setFilePackageName(packageInfoM46470vf.packageName);
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                th = null;
            }
        } catch (Throwable th4) {
            th = th4;
            packageInfoM46470vf = null;
        }
        if (C9693dt.m46296z().m46301dt() != null) {
            if (packageInfoM46470vf == null) {
                BaseException baseException = new BaseException(2001, th);
                C9693dt.m46296z().m46301dt().mo30834vf(downloadInfo, baseException, baseException.getErrorCode());
            } else {
                C9693dt.m46296z().m46301dt().mo30834vf(downloadInfo, null, 11);
            }
        }
        if (!m46483vf(context, downloadInfo, packageInfoM46470vf)) {
            return 2;
        }
        if (packageInfoM46470vf != null && C8187vf.m37102vf(downloadInfo.getId()).m37119vf("install_callback_error")) {
            downloadInfo.getTempCacheData().put("extra_apk_package_name", packageInfoM46470vf.packageName);
            downloadInfo.getTempCacheData().put("extra_apk_version_code", Integer.valueOf(packageInfoM46470vf.versionCode));
        }
        int[] iArr = new int[1];
        if (m46454a(context, downloadInfo, packageInfoM46470vf)) {
            intentM46468vf = context.getPackageManager().getLaunchIntentForPackage(packageInfoM46470vf.packageName);
        } else {
            if (!z && m46481vf(context, i, file)) {
                downloadInfo.getTempCacheData().put("extra_silent_install_succeed", Boolean.TRUE);
                return 1;
            }
            intentM46468vf = m46468vf(context, downloadInfo, file, z, iArr);
        }
        if (intentM46468vf == null) {
            return iArr[0] == 1 ? 2 : 0;
        }
        intentM46468vf.addFlags(268435456);
        if (downloadInfo.getLinkMode() > 0 && C8187vf.m37102vf(downloadInfo.getId()).m37116vf("app_install_return_result", 0) == 1) {
            intentM46468vf.putExtra("android.intent.extra.RETURN_RESULT", true);
        }
        if (iArr[0] == 0 && C9692a.m46275vf(context, downloadInfo, intentM46468vf, z)) {
            return 1;
        }
        return m46467vf(context, intentM46468vf);
    }

    /* JADX INFO: renamed from: vf */
    public static int m46467vf(Context context, Intent intent) {
        try {
            if (C9693dt.m46296z().m46310qa() != null) {
                if (C9693dt.m46296z().m46310qa().mo42545vf(intent)) {
                    return 1;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            context.startActivity(intent);
            return 1;
        } catch (Throwable unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46483vf(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo) {
        if (packageInfo == null || packageInfo.packageName.equals(downloadInfo.getPackageName())) {
            return false;
        }
        InterfaceC10085i interfaceC10085iM46311t = C9693dt.m46296z().m46311t();
        if (interfaceC10085iM46311t != null) {
            interfaceC10085iM46311t.mo47805vf(downloadInfo.getId(), 8, downloadInfo.getPackageName(), packageInfo.packageName, "");
            if (interfaceC10085iM46311t.mo47808vf()) {
                return true;
            }
        }
        InterfaceC9074ww downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
        if (downloadNotificationEventListener == null) {
            return false;
        }
        downloadNotificationEventListener.mo33454vf(8, downloadInfo, packageInfo.packageName, "");
        InterfaceC10081dt interfaceC10081dtM46297a = C9693dt.m46296z().m46297a();
        return (interfaceC10081dtM46297a instanceof C10091vf) && ((C10091vf) interfaceC10081dtM46297a).m49098a();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46481vf(Context context, int i, File file) {
        if (C8187vf.m37102vf(i).m37116vf("back_miui_silent_install", 1) == 1) {
            return false;
        }
        if ((C7734i.m33788ju() || C7734i.m33785h()) && C7697fo.m33342vf(context, "com.miui.securitycore", "com.miui.enterprise.service.EntInstallService")) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.miui.securitycore", "com.miui.enterprise.service.EntInstallService"));
            Bundle bundle = new Bundle();
            bundle.putInt("userId", 0);
            bundle.putInt(AgooConstants.MESSAGE_FLAG, 256);
            bundle.putString("apkPath", file.getPath());
            bundle.putString("installerPkg", "com.miui.securitycore");
            intent.putExtras(bundle);
            try {
                context.startService(intent);
                return true;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static int m46462vf() {
        return C9693dt.m46296z().m46309mj() ? 16384 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m46471vf(int i, IDownloadFileUriProvider iDownloadFileUriProvider, Context context, String str, File file) {
        Uri uriFromFile;
        if (iDownloadFileUriProvider != null) {
            uriFromFile = iDownloadFileUriProvider.getUriForFile(str, file.getAbsolutePath());
        } else {
            InterfaceC10089mj interfaceC10089mjM46329w = C9693dt.m46296z().m46329w();
            if (interfaceC10089mjM46329w != null) {
                uriFromFile = interfaceC10089mjM46329w.mo46888vf(i, str, file.getAbsolutePath());
            }
            uriFromFile = null;
            if (uriFromFile == null) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        uriFromFile = FileProvider.getUriForFile(context, str, file);
                    } else {
                        uriFromFile = Uri.fromFile(file);
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
            return uriFromFile;
        }
        if (uriFromFile == null) {
        }
        return uriFromFile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX INFO: renamed from: vf */
    private static Intent m46468vf(Context context, DownloadInfo downloadInfo, @NonNull File file, boolean z, int[] iArr) {
        Uri uriM46471vf = m46471vf(downloadInfo.getId(), Downloader.getInstance(context).getDownloadFileUriProvider(downloadInfo.getId()), context, C9693dt.m46296z().m46305i(), file);
        if (uriM46471vf == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(1);
        intent.setDataAndType(uriM46471vf, AdBaseConstants.MIME_APK);
        InterfaceC10085i interfaceC10085iM46311t = C9693dt.m46296z().m46311t();
        boolean zMo47809vf = interfaceC10085iM46311t != null ? interfaceC10085iM46311t.mo47809vf(downloadInfo.getId(), z) : false;
        InterfaceC9074ww downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
        ?? Mo33455vf = zMo47809vf;
        if (downloadNotificationEventListener != null) {
            Mo33455vf = downloadNotificationEventListener.mo33455vf(z);
        }
        iArr[0] = Mo33455vf;
        if (Mo33455vf != 0) {
            return null;
        }
        return intent;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46487vf(DownloadInfo downloadInfo, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(downloadInfo.getPackageName()) || !str.equals(downloadInfo.getPackageName())) {
            return !TextUtils.isEmpty(downloadInfo.getName()) && m46485vf(C9018t.m42238k(), downloadInfo, str);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46485vf(Context context, DownloadInfo downloadInfo, String str) {
        if (context == null) {
            return false;
        }
        try {
            File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
            PackageInfo packageInfo = null;
            if (file.exists()) {
                C8826qa.m41125dt("AppDownloadUtils", "isPackageNameEqualsWithApk fileName:" + downloadInfo.getName() + " apkFileSize：" + file.length() + " fileUrl：" + downloadInfo.getUrl());
                PackageInfo packageInfoM46470vf = m46470vf(downloadInfo, file);
                if (packageInfoM46470vf == null || !packageInfoM46470vf.packageName.equals(str)) {
                    return false;
                }
                int i = packageInfoM46470vf.versionCode;
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(str, m46462vf());
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (packageInfo == null || i != packageInfo.versionCode) {
                    return false;
                }
            } else {
                if (!C8187vf.m37102vf(downloadInfo.getId()).m37119vf("install_callback_error")) {
                    return false;
                }
                String strM33525vf = C7703w.m33525vf(downloadInfo.getTempCacheData().get("extra_apk_package_name"), (String) null);
                int iM33519vf = C7703w.m33519vf(downloadInfo.getTempCacheData().get("extra_apk_version_code"), 0);
                if (strM33525vf == null || TextUtils.isEmpty(strM33525vf) || !strM33525vf.equals(str)) {
                    return false;
                }
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(str, m46462vf());
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (packageInfo == null || iM33519vf != packageInfo.versionCode) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m46454a(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo) {
        return m46484vf(context, downloadInfo, packageInfo, false);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46484vf(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        if (packageInfo == null) {
            return false;
        }
        String str = packageInfo.packageName;
        int i = packageInfo.versionCode;
        if (downloadInfo != null) {
            downloadInfo.setAppVersionCode(i);
        }
        try {
            packageInfo2 = context.getPackageManager().getPackageInfo(str, m46462vf());
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo2 = null;
        }
        if (packageInfo2 == null) {
            return false;
        }
        int i2 = packageInfo2.versionCode;
        return z ? i < i2 : (downloadInfo == null || C8187vf.m37102vf(downloadInfo.getId()).m37116vf("install_with_same_version_code", 0) != 1) ? i <= i2 : i < i2;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46482vf(Context context, DownloadInfo downloadInfo) {
        return m46486vf(context, downloadInfo, true);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46486vf(Context context, DownloadInfo downloadInfo, boolean z) {
        PackageInfo packageInfo;
        if (downloadInfo == null) {
            return false;
        }
        String packageName = downloadInfo.getPackageName();
        int appVersionCode = downloadInfo.getAppVersionCode();
        if (appVersionCode > 0 || !z) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(packageName, m46462vf());
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return C8187vf.m37102vf(downloadInfo.getId()).m37116vf("install_with_same_version_code", 0) == 1 ? appVersionCode < packageInfo.versionCode : appVersionCode <= packageInfo.versionCode;
        }
        return m46460t(context, downloadInfo);
    }

    /* JADX INFO: renamed from: a */
    public static int m46451a(Context context, DownloadInfo downloadInfo) {
        if (context != null && downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            int appVersionCode = downloadInfo.getAppVersionCode();
            if (appVersionCode > 0) {
                return appVersionCode;
            }
            try {
                PackageInfo packageInfoM46469vf = m46469vf(context, downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
                if (packageInfoM46469vf != null) {
                    int i = packageInfoM46469vf.versionCode;
                    downloadInfo.setAppVersionCode(i);
                    return i;
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m46460t(Context context, DownloadInfo downloadInfo) {
        if (context == null || downloadInfo == null || TextUtils.isEmpty(downloadInfo.getSavePath()) || TextUtils.isEmpty(downloadInfo.getName())) {
            return false;
        }
        return m46454a(context, downloadInfo, m46469vf(context, downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName()));
    }

    /* JADX INFO: renamed from: vf */
    public static PackageInfo m46469vf(Context context, DownloadInfo downloadInfo, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        File file = new File(str, str2);
        if (!file.exists()) {
            return null;
        }
        C8826qa.m41125dt("AppDownloadUtils", "isApkInstalled apkFileSize：fileName:" + file.getPath() + " apkFileSize" + file.length());
        return m46470vf(downloadInfo, file);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m46477vf(String str, String str2, String str3, boolean z) {
        String lastPathSegment = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Uri uri = Uri.parse(str);
        if (z) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(uri.getLastPathSegment()) || uri.getLastPathSegment().contains("..")) {
                    str2 = "default.apk";
                } else {
                    str2 = uri.getLastPathSegment();
                }
            }
        } else {
            if (!TextUtils.isEmpty(uri.getLastPathSegment()) && !uri.getLastPathSegment().contains("..")) {
                lastPathSegment = uri.getLastPathSegment();
            }
            if (!TextUtils.isEmpty(lastPathSegment)) {
                str2 = lastPathSegment;
            } else if (TextUtils.isEmpty(str2)) {
            }
        }
        if (!m46461t(str3) || str2.endsWith(".apk")) {
            return str2;
        }
        return str2 + ".apk";
    }

    /* JADX INFO: renamed from: a */
    public static String m46452a() {
        return C7703w.m33496i();
    }

    /* JADX INFO: renamed from: vf */
    public static String m46476vf(String str, C8187vf c8187vf) {
        JSONObject jSONObjectM37112dt;
        if (c8187vf != null && (jSONObjectM37112dt = c8187vf.m37112dt("download_dir")) != null) {
            String strOptString = jSONObjectM37112dt.optString("dir_name");
            if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("/")) {
                strOptString = strOptString.substring(1);
            }
            if (TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
            if (!strOptString.contains("%s")) {
                strOptString = strOptString + str;
            } else {
                try {
                    strOptString = String.format(strOptString, str);
                } catch (Throwable unused) {
                }
            }
            return strOptString.length() > 255 ? strOptString.substring(strOptString.length() - 255) : strOptString;
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46488vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return new JSONObject(str).optBoolean("bind_app", false);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m46455a(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (!jSONObject.optBoolean("bind_app", false)) {
            if (jSONObject.optBoolean("auto_install_with_notification", true)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static int m46463vf(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == -2) {
            return 2;
        }
        if (i == 1) {
            return 4;
        }
        if (DownloadStatus.isDownloading(i) || i == 11) {
            return 1;
        }
        return DownloadStatus.isDownloadOver(i) ? 3 : 0;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m46461t(String str) {
        return !TextUtils.isEmpty(str) && str.equals(AdBaseConstants.MIME_APK);
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: vf */
    public static String m46475vf(@NonNull Context context) {
        try {
            if (f43562a == null) {
                NotificationChannel notificationChannel = new NotificationChannel("111111", "channel_appdownloader", 3);
                f43562a = notificationChannel;
                notificationChannel.setSound(null, null);
                f43562a.setShowBadge(false);
                ((NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)).createNotificationChannel(f43562a);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return "111111";
    }

    /* JADX INFO: renamed from: t */
    public static List<String> m46459t() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(AdBaseConstants.MIME_APK);
        arrayList.add("application/ttpatch");
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static void m46480vf(DownloadInfo downloadInfo, boolean z, boolean z2) {
        C9693dt.m46296z().m46312vf(new C9694i(C9018t.m42238k(), downloadInfo.getUrl()).m46411vf(downloadInfo.getTitle()).m46334a(downloadInfo.getName()).m46398t(downloadInfo.getSavePath()).m46414vf(downloadInfo.isShowNotification()).m46336a(downloadInfo.isAutoInstallWithoutNotification()).m46399t(downloadInfo.isOnlyWifi() || z2).m46365i(downloadInfo.getExtra()).m46418w(downloadInfo.getMimeType()).m46412vf(downloadInfo.getExtraHeaders()).m46366i(true).m46333a(downloadInfo.getRetryCount()).m46397t(downloadInfo.getBackUpUrlRetryCount()).m46335a(downloadInfo.getBackUpUrls()).m46347dt(downloadInfo.getMinProgressTimeMsInterval()).m46364i(downloadInfo.getMaxProgressCount()).m46419w(z).m46349dt(downloadInfo.isNeedHttpsToHttpRetry()).m46381mj(downloadInfo.getPackageName()).m46424y(downloadInfo.getMd5()).m46405vf(downloadInfo.getExpectFileLength()).m46360g(downloadInfo.isNeedDefaultHttpServiceBackUp()).m46357fo(downloadInfo.isNeedReuseFirstConnection()).m46374l(downloadInfo.isNeedIndependentProcess()).m46410vf(downloadInfo.getEnqueueType()).m46363h(downloadInfo.isForce()).m46371ju(downloadInfo.isHeadConnectionAvailable()).m46382mj(downloadInfo.isNeedRetryDelay()).m46359g(downloadInfo.getRetryDelayTimeArray()).m46413vf(m46457dt(downloadInfo.getDownloadSettingString())).m46429z(downloadInfo.getIconUrl()).m46417w(downloadInfo.getExecutorGroup()).m46393qa(downloadInfo.isAutoInstall()));
    }

    /* JADX INFO: renamed from: dt */
    private static JSONObject m46457dt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46478vf(Activity activity) {
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                activity.finish();
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static PackageInfo m46470vf(DownloadInfo downloadInfo, File file) {
        if (downloadInfo == null) {
            return C9431i.m45050vf(C9018t.m42238k(), file, m46462vf());
        }
        PackageInfo packageInfo = downloadInfo.getPackageInfo();
        if (packageInfo != null) {
            return packageInfo;
        }
        PackageInfo packageInfoM45050vf = C9431i.m45050vf(C9018t.m42238k(), file, m46462vf());
        downloadInfo.setPackageInfo(packageInfoM45050vf);
        return packageInfoM45050vf;
    }

    /* JADX INFO: renamed from: vf */
    public static int m46464vf(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
