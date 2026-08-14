package com.kwad.components.p890ad.p916g;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.app.AppPackageInfo;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15546aa;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15632t;
import com.vivo.push.PushClientConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.g.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13161a {
    /* JADX INFO: renamed from: a */
    public static AppPackageInfo m60079a(@NonNull PackageInfo packageInfo, @Nullable PackageManager packageManager) {
        AppPackageInfo appPackageInfo = new AppPackageInfo();
        appPackageInfo.packageName = packageInfo.packageName;
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo != null) {
            appPackageInfo.isSystemApp = m60082a(applicationInfo) || m60083b(packageInfo.applicationInfo);
        }
        appPackageInfo.versionName = packageInfo.versionName;
        appPackageInfo.firstInstallTime = packageInfo.firstInstallTime;
        appPackageInfo.lastUpdateTime = packageInfo.lastUpdateTime;
        if (packageManager != null && packageInfo.applicationInfo != null && C15566au.m71035aw(ServiceProvider.getContext(), packageInfo.packageName)) {
            try {
                appPackageInfo.appName = packageInfo.applicationInfo.loadLabel(packageManager).toString();
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
        return appPackageInfo;
    }

    /* JADX INFO: renamed from: a */
    public static void m60081a(final Context context, final InterfaceC15341a<JSONArray> interfaceC15341a) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.g.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                interfaceC15341a.accept(C13161a.m60086c(C13161a.m60078P(context)));
            }
        });
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static JSONArray[] m60084b(Context context, List<String> list) {
        JSONArray[] jSONArrayArr = new JSONArray[2];
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (context == null || list == null || list.isEmpty() || interfaceC15530h == null || !C15632t.m71425UK()) {
            return jSONArrayArr;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (String str : list) {
            try {
                PackageManager packageManager = context.getPackageManager();
                PackageInfo packageInfo = C15546aa.getPackageInfo(context, str, 0);
                if (packageInfo != null) {
                    AppPackageInfo appPackageInfoM60079a = m60079a(packageInfo, packageManager);
                    map.put(appPackageInfoM60079a.packageName, appPackageInfoM60079a);
                } else {
                    AppPackageInfo appPackageInfo = new AppPackageInfo();
                    appPackageInfo.packageName = str;
                    map2.put(str, appPackageInfo);
                }
            } catch (Exception unused) {
                AppPackageInfo appPackageInfo2 = new AppPackageInfo();
                appPackageInfo2.packageName = str;
                map2.put(str, appPackageInfo2);
            }
        }
        jSONArrayArr[0] = m60086c(map);
        jSONArrayArr[1] = m60086c(map2);
        return jSONArrayArr;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    private static Map<String, AppPackageInfo> m60085c(Context context, List<String> list) {
        HashMap map = new HashMap();
        if (context != null && list != null) {
            for (String str : list) {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    PackageInfo packageInfo = C15546aa.getPackageInfo(context, str, 0);
                    if (packageInfo != null) {
                        AppPackageInfo appPackageInfoM60079a = m60079a(packageInfo, packageManager);
                        map.put(appPackageInfoM60079a.packageName, appPackageInfoM60079a);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return map;
    }

    @NonNull
    /* JADX INFO: renamed from: P */
    public static Map<String, AppPackageInfo> m60078P(Context context) {
        ActivityInfo activityInfo;
        HashMap map = new HashMap();
        if (context == null) {
            return map;
        }
        PackageManager packageManager = context.getPackageManager();
        if (C15579be.readInstalledPackagesDisable()) {
            try {
                List<String> devInstalledPackages = C15579be.getDevInstalledPackages();
                if (devInstalledPackages != null && !devInstalledPackages.isEmpty()) {
                    Iterator it = new ArrayList(devInstalledPackages).iterator();
                    while (it.hasNext()) {
                        try {
                            PackageInfo packageInfo = C15546aa.getPackageInfo(context, (String) it.next(), 0);
                            if (packageInfo != null) {
                                AppPackageInfo appPackageInfoM60079a = m60079a(packageInfo, packageManager);
                                appPackageInfoM60079a.reportMethod = 3;
                                map.put(appPackageInfoM60079a.packageName, appPackageInfoM60079a);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Exception unused2) {
            }
            return map;
        }
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (interfaceC15530h != null && C15632t.m71425UK()) {
            try {
                List<String> listM71250eD = C15594bt.m71250eD(context);
                Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                intent.addCategory("android.intent.category.LAUNCHER");
                for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 32)) {
                    if (resolveInfo != null && (activityInfo = resolveInfo.activityInfo) != null && !TextUtils.isEmpty(activityInfo.packageName)) {
                        String str = resolveInfo.activityInfo.packageName;
                        if (listM71250eD != null && !listM71250eD.isEmpty()) {
                            listM71250eD.remove(str);
                        }
                        PackageInfo packageInfo2 = C15546aa.getPackageInfo(context, str, 0);
                        if (packageInfo2 != null) {
                            AppPackageInfo appPackageInfoM60079a2 = m60079a(packageInfo2, packageManager);
                            appPackageInfoM60079a2.reportMethod = 1;
                            map.put(appPackageInfoM60079a2.packageName, appPackageInfoM60079a2);
                        }
                    }
                }
                if (listM71250eD != null && !listM71250eD.isEmpty()) {
                    Iterator<String> it2 = listM71250eD.iterator();
                    while (it2.hasNext()) {
                        try {
                            PackageInfo packageInfo3 = C15546aa.getPackageInfo(context, it2.next(), 0);
                            if (packageInfo3 != null) {
                                AppPackageInfo appPackageInfoM60079a3 = m60079a(packageInfo3, packageManager);
                                appPackageInfoM60079a3.reportMethod = 2;
                                map.put(appPackageInfoM60079a3.packageName, appPackageInfoM60079a3);
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                }
            } catch (Exception unused4) {
            }
            map.putAll(m60085c(context, interfaceC15530h.mo70133FL()));
        }
        return map;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static JSONArray m60086c(@NonNull Map<String, AppPackageInfo> map) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                AppPackageInfo appPackageInfo = map.get(it.next());
                if (appPackageInfo != null && !TextUtils.isEmpty(appPackageInfo.packageName)) {
                    C15548ac.m70814a(jSONArray, m60080a(appPackageInfo));
                }
            }
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m60080a(AppPackageInfo appPackageInfo) {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, PushClientConstants.TAG_PKG_NAME, appPackageInfo.packageName);
        C15548ac.putValue(jSONObject, "system_app", appPackageInfo.isSystemApp ? 1 : 0);
        C15548ac.putValue(jSONObject, "appVersion", appPackageInfo.versionName);
        C15548ac.putValue(jSONObject, "firstInstallTime", appPackageInfo.firstInstallTime);
        C15548ac.putValue(jSONObject, "lastUpdateTime", appPackageInfo.lastUpdateTime);
        C15548ac.putValue(jSONObject, "reportMethod", appPackageInfo.reportMethod);
        C15548ac.putValue(jSONObject, "appName", appPackageInfo.appName);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m60082a(ApplicationInfo applicationInfo) {
        return (applicationInfo.flags & 1) != 0;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m60083b(ApplicationInfo applicationInfo) {
        return (applicationInfo.flags & 128) != 0;
    }
}
