package p007cj.mobile.p013jt.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.byazt.p439il.AdBaseConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2317h {

    /* JADX INFO: renamed from: a */
    public static volatile ArrayList f3269a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public static String f3270b = "";

    /* JADX INFO: renamed from: c */
    public static String f3271c;

    /* JADX INFO: renamed from: a */
    public static Context m1491a(Context context) {
        return context == null ? JuTuiAdSdk.getAppContext() : context.getApplicationContext() != null ? context.getApplicationContext() : context;
    }

    /* JADX INFO: renamed from: b */
    public static String m1496b(Context context, String str) {
        try {
            PackageInfo packageInfo = null;
            if (!C2310e1.m1476a(str)) {
                try {
                    Context contextM1491a = m1491a(context);
                    if (contextM1491a != null) {
                        packageInfo = contextM1491a.getPackageManager().getPackageInfo(str, 0);
                    }
                } catch (Exception unused) {
                }
            }
            return packageInfo != null ? String.valueOf(packageInfo.versionName) : "";
        } catch (Exception unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m1498c(Context context, String str) {
        Uri uriFromFile;
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            if (C2313f1.m1481a() >= 24) {
                intent.addFlags(1);
                uriFromFile = FileProvider.getUriForFile(context, context.getPackageName() + ".JuTuiFileProvider", new File(str));
            } else {
                uriFromFile = Uri.fromFile(new File(str));
            }
            intent.setDataAndType(uriFromFile, AdBaseConstants.MIME_APK);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m1499d(Context context) {
        if (!C2310e1.m1476a(f3270b)) {
            return f3270b;
        }
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            f3270b = str;
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "Unknown";
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m1500e(Context context) {
        String packageName = context.getPackageName();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(packageName) && runningAppProcessInfo.importance == 100) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1494a(Context context, String str) {
        boolean z = false;
        if (!C2310e1.m1476a(str.trim()) && str.trim().contains("://")) {
            if (context != null && !C2310e1.m1476a(str)) {
                try {
                    Intent intentM1492a = m1492a(str);
                    if (intentM1492a == null) {
                        C2168a.m1344f("Failed to create intent for scheme: ".concat(str));
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentM1492a, 0);
                        if (listQueryIntentActivities.isEmpty()) {
                            listQueryIntentActivities = packageManager.queryIntentActivities(intentM1492a, 131072);
                        }
                        if (listQueryIntentActivities.isEmpty()) {
                            C2168a.m1335a("No apps can handle scheme: ".concat(str));
                        } else {
                            z = true;
                        }
                    }
                } catch (Exception e) {
                    C2168a.m1338b("Error in hasDeepLinkEnhanced: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                C2168a.m1344f("Context or scheme is null/empty");
            }
            if (z) {
                C2168a.m1335a("app had installed: ".concat(str));
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static String m1495b(Context context) {
        if (!C2310e1.m1476a(f3271c)) {
            return f3271c;
        }
        if (context != null) {
            try {
                CharSequence charSequence = context.getApplicationInfo().nonLocalizedLabel;
                if (charSequence != null) {
                    f3271c = charSequence.toString();
                }
                if (C2310e1.m1476a(f3271c)) {
                    PackageManager packageManager = context.getPackageManager();
                    f3271c = packageManager.getApplicationInfo(context.getPackageName(), 128).loadLabel(packageManager).toString();
                }
            } catch (Exception unused) {
            }
        }
        if (f3271c == null) {
            f3271c = "";
        }
        return f3271c;
    }

    /* JADX INFO: renamed from: c */
    public static String m1497c(Context context) {
        try {
            return context.getApplicationInfo().packageName;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static Intent m1492a(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return null;
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setFlags(805339136);
            intent.setData(uri);
            return intent;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1493a(String[] strArr, long j) {
        synchronized (C2317h.class) {
            try {
                Context appContext = JuTuiAdSdk.getAppContext();
                if (appContext != null && strArr.length != 0) {
                    if (j == 0) {
                        j = appContext.getSharedPreferences("jutui_sp", 0).getLong("install_chk_inr", 0L);
                    }
                    if (System.currentTimeMillis() - appContext.getSharedPreferences("jutui_sp", 0).getLong("install_chk_inr_last_time", 0L) < j) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sb = new StringBuilder();
                    for (String str : strArr) {
                        if (!str.isEmpty() && m1494a(JuTuiAdSdk.getAppContext(), str)) {
                            sb.append(str);
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            arrayList.add(str);
                        }
                    }
                    C2168a.m1335a("---checkSchemeListWhenInit =>" + ((Object) sb));
                    String string = sb.toString();
                    SharedPreferences.Editor editorEdit = appContext.getSharedPreferences("jutui_sp", 0).edit();
                    editorEdit.putString("install_scheme_list", string);
                    editorEdit.commit();
                    f3269a = arrayList;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SharedPreferences.Editor editorEdit2 = appContext.getSharedPreferences("jutui_sp", 0).edit();
                    editorEdit2.putLong("install_chk_inr_last_time", jCurrentTimeMillis);
                    editorEdit2.commit();
                }
            } finally {
            }
        }
    }
}
