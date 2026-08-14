package com.vivo.push.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.p545nl.PluginConstants;
import com.kuaishou.weapon.p887p0.C12995g;
import com.meishu.sdk.core.view.DownloadView;
import com.vivo.push.C24058p;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.vivo.push.util.z */
/* JADX INFO: compiled from: Utility.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24088z {

    /* JADX INFO: renamed from: c */
    private static Boolean f75856c;

    /* JADX INFO: renamed from: a */
    private static String[] f75854a = {"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};

    /* JADX INFO: renamed from: b */
    private static String[] f75855b = {C12995g.f54640a, "android.permission.READ_PHONE_STATE", C12995g.f54641b, "android.permission.WRITE_SETTINGS", "android.permission.VIBRATE", "android.permission.WRITE_EXTERNAL_STORAGE", C12995g.f54643d, "android.permission.WAKE_LOCK", C12995g.f54645f, "com.bbk.account.permission.READ_ACCOUNTINFO", "android.permission.AUTHENTICATE_ACCOUNTS", "android.permission.MOUNT_UNMOUNT_FILESYSTEMS", C12995g.f54644e};

    /* JADX INFO: renamed from: d */
    private static String[] f75857d = {"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};

    /* JADX INFO: renamed from: e */
    private static String[] f75858e = {"com.vivo.push.sdk.RegistrationReceiver"};

    /* JADX INFO: renamed from: f */
    private static String[] f75859f = new String[0];

    /* JADX INFO: renamed from: g */
    private static Map<String, Bundle> f75860g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static boolean m83683a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Boolean bool = f75856c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            C24077o.m83645d("Utility", "isPushProcess context is null");
            return false;
        }
        String strM83657b = C24081s.m83657b(context);
        if (context.getPackageName() != null && context.getPackageName().equals(strM83657b)) {
            f75856c = Boolean.TRUE;
            return true;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str = null;
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && runningAppProcesses.size() != 0) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    str = next.processName;
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zContains = str.contains(":pushservice");
        f75856c = Boolean.valueOf(zContains);
        return zContains;
    }

    /* JADX INFO: renamed from: b */
    public static long m83685b(Context context) {
        String strM83657b = C24081s.m83657b(context);
        if (TextUtils.isEmpty(strM83657b)) {
            C24077o.m83632a("Utility", "systemPushPkgName is null");
            return -1L;
        }
        return m83677a(context, strM83657b);
    }

    /* JADX INFO: renamed from: a */
    public static long m83677a(Context context, String str) {
        Object objM83686b = m83686b(context, str, "com.vivo.push.sdk_version");
        if (objM83686b == null) {
            objM83686b = m83686b(context, str, PluginConstants.KEY_SDK_VERSION);
        }
        if (objM83686b == null) {
            C24077o.m83632a("Utility", "getSdkVersionCode sdk version is null");
            return -1L;
        }
        try {
            return Long.parseLong(objM83686b.toString());
        } catch (Exception e) {
            e.printStackTrace();
            C24077o.m83633a("Utility", "getSdkVersionCode error ", e);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m83687b(Context context, String str) {
        Object objM83686b = m83686b(context, str, "com.vivo.push.app_id");
        if (objM83686b != null) {
            return objM83686b.toString();
        }
        Object objM83686b2 = m83686b(context, str, "app_id");
        if (objM83686b2 != null) {
            return objM83686b2.toString();
        }
        return "";
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: b */
    private static Object m83686b(Context context, String str, String str2) {
        Bundle bundle;
        Object obj;
        Bundle bundle2;
        Object obj2 = null;
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Map<String, Bundle> map = f75860g;
            Object obj3 = (map == null || map.size() <= 0 || (bundle2 = f75860g.get(str)) == null) ? null : bundle2.get(str2);
            if (obj3 != null) {
                return obj3;
            }
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
                bundle = applicationInfo != null ? applicationInfo.metaData : null;
                obj = bundle != null ? bundle.get(str2) : obj3;
            } catch (Exception e) {
                e = e;
                obj2 = obj3;
            }
            try {
                if (f75860g.size() > 300) {
                    return obj;
                }
                f75860g.put(str, bundle);
                return obj;
            } catch (Exception e2) {
                obj2 = obj;
                e = e2;
                C24077o.m83632a("Utility", "getMetaValue::".concat(String.valueOf(e)));
                return obj2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m83678a(String str, String str2) throws Exception {
        Class<?> cls = Class.forName(str);
        return cls.getField(str2).get(cls);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        r12 = r12 + 1;
        r8 = 0;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m83689c(Context context) throws VivoPushException {
        String string;
        C24077o.m83645d("Utility", "check PushService AndroidManifest declearation !");
        String strM83657b = C24081s.m83657b(context);
        boolean zM83661d = C24081s.m83661d(context, context.getPackageName());
        boolean zM83663e = C24081s.m83663e(context, context.getPackageName());
        boolean zM83659c = C24081s.m83659c(context, context.getPackageName());
        int i = 0;
        if (zM83663e) {
            f75854a = new String[]{"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};
            f75855b = new String[]{C12995g.f54640a, "android.permission.READ_PHONE_STATE", C12995g.f54641b, "android.permission.WRITE_SETTINGS", "android.permission.VIBRATE", "android.permission.WRITE_EXTERNAL_STORAGE", C12995g.f54643d, "android.permission.WAKE_LOCK", C12995g.f54645f, "com.bbk.account.permission.READ_ACCOUNTINFO", "android.permission.AUTHENTICATE_ACCOUNTS", "android.permission.MOUNT_UNMOUNT_FILESYSTEMS", C12995g.f54644e};
            f75857d = new String[]{"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};
            f75858e = new String[]{"com.vivo.push.sdk.RegistrationReceiver"};
        } else {
            if (!zM83659c && !zM83661d) {
                throw new VivoPushException("AndroidManifest.xml中receiver配置项错误，详见接入文档");
            }
            if (zM83659c) {
                f75857d = new String[]{"com.vivo.push.sdk.service.CommandClientService"};
            } else {
                f75857d = new String[]{"com.vivo.push.sdk.service.CommandService"};
            }
            f75858e = new String[0];
            f75854a = new String[0];
            if (zM83661d) {
                f75855b = new String[]{C12995g.f54640a, "android.permission.WRITE_SETTINGS"};
            } else {
                f75855b = new String[]{C12995g.f54640a};
            }
        }
        if (zM83661d || zM83663e) {
            long jM83677a = m83677a(context, context.getPackageName());
            long j = context.getPackageName().equals(strM83657b) ? 1800L : 800L;
            if (jM83677a == -1) {
                throw new VivoPushException("AndroidManifest.xml中未配置sdk_version");
            }
            if (jM83677a != j) {
                throw new VivoPushException("AndroidManifest.xml中sdk_version配置项错误，请配置当前sdk_version版本为:".concat(String.valueOf(j)));
            }
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            String[] strArr = packageManager.getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr == null) {
                throw new VivoPushException("Permissions is null!");
            }
            String[] strArr2 = f75855b;
            int length = strArr2.length;
            int i2 = 0;
            while (i2 < length) {
                String str = strArr2[i2];
                int length2 = strArr.length;
                for (int i3 = i; i3 < length2; i3++) {
                    if (!str.equals(strArr[i3])) {
                    }
                }
                throw new VivoPushException("permission : " + str + "  check fail : " + Arrays.toString(strArr));
            }
            m83693e(context, strM83657b);
            m83690c(context, strM83657b);
            m83692d(context, strM83657b);
            String packageName = context.getPackageName();
            Object objM83686b = m83686b(context, packageName, "com.vivo.push.api_key");
            if (objM83686b != null) {
                string = objM83686b.toString();
            } else {
                Object objM83686b2 = m83686b(context, packageName, "api_key");
                if (objM83686b2 != null) {
                    string = objM83686b2.toString();
                } else {
                    string = "";
                }
            }
            if (TextUtils.isEmpty(string)) {
                throw new VivoPushException("com.vivo.push.api_key is null");
            }
            if (TextUtils.isEmpty(m83687b(context, context.getPackageName()))) {
                throw new VivoPushException("com.vivo.push.app_id is null");
            }
            if ((zM83661d || zM83663e) && m83677a(context, context.getPackageName()) == -1) {
                throw new VivoPushException("sdkversion is null");
            }
            if (zM83663e) {
                m83680a(context, "com.vivo.pushservice.action.METHOD", "com.vivo.push.sdk.RegistrationReceiver", true);
                m83680a(context, "com.vivo.pushservice.action.PUSH_SERVICE", "com.vivo.push.sdk.service.PushService", false);
            }
        } catch (Exception e) {
            throw new VivoPushException(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m83690c(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ServiceInfo[] serviceInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4).services;
            if (serviceInfoArr == null) {
                throw new VivoPushException("serviceInfos is null");
            }
            for (String str2 : f75857d) {
                m83682a(str2, serviceInfoArr, str);
            }
        } catch (Exception e) {
            throw new VivoPushException("error " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m83692d(Context context, String str) throws VivoPushException {
        if (f75859f.length <= 0) {
            return;
        }
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities;
            if (activityInfoArr == null) {
                throw new VivoPushException("activityInfos is null");
            }
            for (String str2 : f75859f) {
                m83682a(str2, activityInfoArr, str);
            }
        } catch (Exception e) {
            throw new VivoPushException("error " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m83682a(String str, ComponentInfo[] componentInfoArr, String str2) throws VivoPushException {
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (str.equals(componentInfo.name)) {
                if (!componentInfo.enabled) {
                    throw new VivoPushException(componentInfo.name + " module Push-SDK need is illegitmacy !");
                }
                m83681a(componentInfo, str2);
                return;
            }
        }
        throw new VivoPushException(str + " module Push-SDK need is not exist");
    }

    /* JADX INFO: renamed from: a */
    private static void m83681a(ComponentInfo componentInfo, String str) throws VivoPushException {
        if (componentInfo.applicationInfo.packageName.equals(str)) {
            return;
        }
        for (String str2 : f75854a) {
            if (str2.equals(componentInfo.name) && !componentInfo.processName.contains(":pushservice")) {
                throw new VivoPushException("module : " + componentInfo.name + " process :" + componentInfo.processName + "  check process fail");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m83693e(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 2).receivers;
            if (activityInfoArr == null) {
                throw new VivoPushException("receivers is null");
            }
            for (String str2 : f75858e) {
                m83682a(str2, activityInfoArr, str);
            }
        } catch (Exception e) {
            throw new VivoPushException(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m83680a(Context context, String str, String str2, boolean z) throws VivoPushException {
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            if (z) {
                List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 576);
                if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                    throw new VivoPushException("checkModule " + intent + " has no receivers");
                }
                Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                while (it.hasNext()) {
                    if (str2.equals(it.next().activityInfo.name)) {
                        return;
                    }
                }
                throw new VivoPushException(str2 + " is missing");
            }
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 576);
            if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                throw new VivoPushException("checkModule " + intent + " has no services");
            }
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (str2.equals(resolveInfo.serviceInfo.name)) {
                    if (resolveInfo.serviceInfo.exported) {
                        return;
                    }
                    throw new VivoPushException(resolveInfo.serviceInfo.name + " exported is false");
                }
            }
            throw new VivoPushException(str2 + " is missing");
        } catch (Exception e) {
            C24077o.m83632a("Utility", "error  " + e.getMessage());
            throw new VivoPushException("checkModule error" + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m83688b(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            e.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* JADX INFO: renamed from: d */
    public static PublicKey m83691d(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(C24058p.f75775a, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        while (cursorQuery.moveToNext()) {
            try {
                try {
                    if ("pushkey".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                        C24077o.m83645d("Utility", "result key : ".concat(String.valueOf(string)));
                        return C24082t.m83666a(string);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                try {
                    cursorQuery.close();
                } catch (Exception unused) {
                }
            }
        }
        try {
            cursorQuery.close();
        } catch (Exception unused2) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m83679a(Context context, Intent intent) {
        String strM83657b = C24081s.m83657b(context);
        String stringExtra = intent.getStringExtra("client_pkgname");
        if (TextUtils.isEmpty(strM83657b)) {
            C24077o.m83632a("Utility", "illegality abe adapter : push pkg is null");
            return;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            C24077o.m83632a("Utility", "illegality abe adapter : src pkg is null");
            return;
        }
        if (strM83657b.equals(context.getPackageName())) {
            C24077o.m83632a("Utility", "illegality abe adapter : abe is not pushservice");
            return;
        }
        if (!strM83657b.equals(stringExtra)) {
            C24077o.m83645d("Utility", "proxy to core : intent pkg : " + intent.getPackage() + " ; src pkg : " + stringExtra + " ; push pkg : " + strM83657b);
            intent.setPackage(strM83657b);
            intent.setClassName(strM83657b, "com.vivo.push.sdk.service.PushService");
            context.startService(intent);
            return;
        }
        C24077o.m83632a("Utility", "illegality abe adapter : pushPkg = " + strM83657b + " ; srcPkg = " + stringExtra);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m83694e(Context context) {
        Cursor cursor = null;
        try {
            try {
                try {
                } catch (Exception e) {
                    C24077o.m83633a("Utility", "close", e);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        cursor.close();
                    } catch (Exception e2) {
                        C24077o.m83633a("Utility", "close", e2);
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            C24077o.m83633a("Utility", "isSupport", e3);
            if (0 != 0) {
                cursor.close();
            }
        }
        if (context == null) {
            C24077o.m83632a("Utility", "context is null");
            return false;
        }
        String packageName = context.getPackageName();
        Cursor cursorQuery = context.getContentResolver().query(C24058p.f75776b, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"800", packageName, String.valueOf(context.getPackageManager().getPackageInfo(packageName, 0).versionCode)}, null);
        if (cursorQuery == null) {
            C24077o.m83632a("Utility", "cursor is null");
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e4) {
                    C24077o.m83633a("Utility", "close", e4);
                }
            }
            return false;
        }
        if (!cursorQuery.moveToFirst() || (cursorQuery.getInt(cursorQuery.getColumnIndex(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION)) & 1) == 0) {
            cursorQuery.close();
            return false;
        }
        try {
            cursorQuery.close();
        } catch (Exception e5) {
            C24077o.m83633a("Utility", "close", e5);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83684a(Context context, String str, String str2) {
        Cursor cursor = null;
        try {
            try {
                try {
                } catch (Exception e) {
                    C24077o.m83633a("Utility", "isOverdue", e);
                    if (0 != 0) {
                        cursor.close();
                    }
                }
            } catch (Exception e2) {
                C24077o.m83633a("Utility", "close", e2);
            }
            if (context == null) {
                C24077o.m83632a("Utility", "context is null");
                return false;
            }
            Cursor cursorQuery = context.getContentResolver().query(C24058p.f75777c, null, "appPkgName = ? and regId = ? sdkVersion = ? ", new String[]{str, str2, "800"}, null);
            if (cursorQuery == null) {
                C24077o.m83632a("Utility", "cursor is null");
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception e3) {
                        C24077o.m83633a("Utility", "close", e3);
                    }
                }
                return false;
            }
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return false;
            }
            boolean z = Boolean.parseBoolean(cursorQuery.getString(cursorQuery.getColumnIndex("clientState")));
            try {
                cursorQuery.close();
            } catch (Exception e4) {
                C24077o.m83633a("Utility", "close", e4);
            }
            return z;
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception e5) {
                    C24077o.m83633a("Utility", "close", e5);
                }
            }
            throw th;
        }
    }
}
