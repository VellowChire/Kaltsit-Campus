package com.vivo.push.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.text.TextUtils;
import com.vivo.push.C24058p;
import com.vivo.push.cache.C24039b;
import com.vivo.push.cache.InterfaceC24041d;
import com.vivo.push.model.C24055b;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.vivo.push.util.s */
/* JADX INFO: compiled from: PushPackageUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24081s {

    /* JADX INFO: renamed from: a */
    private static Boolean f75835a;

    /* JADX INFO: renamed from: b */
    private static String f75836b;

    /* JADX INFO: renamed from: a */
    public static C24055b m83652a(Context context) {
        C24055b c24055bM83664f;
        C24055b c24055bM83664f2;
        Context applicationContext = ContextDelegate.getContext(context).getApplicationContext();
        C24055b c24055bM83660d = m83660d(applicationContext);
        if (c24055bM83660d != null) {
            C24077o.m83645d("PushPackageUtils", "get system push info :".concat(String.valueOf(c24055bM83660d)));
            return c24055bM83660d;
        }
        List<String> listM83662e = m83662e(applicationContext);
        C24055b c24055bM83664f3 = m83664f(applicationContext, applicationContext.getPackageName());
        if (listM83662e.size() <= 0) {
            if (c24055bM83664f3 != null && c24055bM83664f3.m83560d()) {
                c24055bM83660d = c24055bM83664f3;
            }
            C24077o.m83632a("PushPackageUtils", "findAllPushPackages error: find no package!");
        } else {
            C24055b c24055b = null;
            String strMo83600a = C24087y.m83675b(applicationContext).mo83600a("com.vivo.push.cur_pkg", null);
            if (TextUtils.isEmpty(strMo83600a) || !m83655a(applicationContext, strMo83600a, "com.vivo.pushservice.action.METHOD") || (c24055bM83664f = m83664f(applicationContext, strMo83600a)) == null || !c24055bM83664f.m83560d()) {
                c24055bM83664f = null;
            }
            if (c24055bM83664f3 == null || !c24055bM83664f3.m83560d()) {
                c24055bM83664f3 = null;
            }
            if (c24055bM83664f == null) {
                c24055bM83664f = null;
            }
            if (c24055bM83664f3 == null || (c24055bM83664f != null && (!c24055bM83664f3.m83559c() ? !(c24055bM83664f.m83559c() || c24055bM83664f3.m83557b() > c24055bM83664f.m83557b()) : !(c24055bM83664f.m83559c() && c24055bM83664f3.m83557b() > c24055bM83664f.m83557b())))) {
                c24055bM83664f3 = c24055bM83664f;
            }
            HashMap map = new HashMap();
            if (c24055bM83664f3 == null) {
                c24055bM83664f3 = null;
            } else if (c24055bM83664f3.m83559c()) {
                c24055b = c24055bM83664f3;
                c24055bM83664f3 = null;
            }
            int size = listM83662e.size();
            for (int i = 0; i < size; i++) {
                String str = listM83662e.get(i);
                if (!TextUtils.isEmpty(str) && (c24055bM83664f2 = m83664f(applicationContext, str)) != null) {
                    map.put(str, c24055bM83664f2);
                    if (c24055bM83664f2.m83560d()) {
                        if (c24055bM83664f2.m83559c()) {
                            if (c24055b == null || c24055bM83664f2.m83557b() > c24055b.m83557b()) {
                                c24055b = c24055bM83664f2;
                            }
                        } else if (c24055bM83664f3 == null || c24055bM83664f2.m83557b() > c24055bM83664f3.m83557b()) {
                            c24055bM83664f3 = c24055bM83664f2;
                        }
                    }
                }
            }
            if (c24055bM83664f3 != null) {
                c24055bM83660d = c24055bM83664f3;
            } else {
                C24077o.m83645d("PushPackageUtils", "findSuitablePushPackage, all push app in balck list.");
                c24055bM83660d = c24055b;
            }
        }
        if (c24055bM83660d != null) {
            if (c24055bM83660d.m83559c()) {
                C24077o.m83636a(applicationContext, "查找最优包为:" + c24055bM83660d.m83552a() + "(" + c24055bM83660d.m83557b() + ", Black)");
                C24077o.m83645d("PushPackageUtils", "finSuitablePushPackage" + c24055bM83660d.m83552a() + "(" + c24055bM83660d.m83557b() + ", Black)");
            } else {
                C24077o.m83636a(applicationContext, "查找最优包为:" + c24055bM83660d.m83552a() + "(" + c24055bM83660d.m83557b() + ")");
                C24077o.m83645d("PushPackageUtils", "finSuitablePushPackage" + c24055bM83660d.m83552a() + "(" + c24055bM83660d.m83557b() + ")");
            }
        } else {
            C24077o.m83642b(applicationContext, "查找最优包为空!");
            C24077o.m83645d("PushPackageUtils", "finSuitablePushPackage is null");
        }
        return c24055bM83660d;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae A[Catch: Exception -> 0x009e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x009e, blocks: (B:46:0x009a, B:56:0x00ae), top: B:67:0x0012 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m83657b(Context context) {
        String string;
        Cursor cursorQuery;
        if (!TextUtils.isEmpty(f75836b)) {
            return f75836b;
        }
        Cursor cursor = null;
        try {
            try {
                try {
                    cursorQuery = context.getContentResolver().query(C24058p.f75775a, null, null, null, null);
                    try {
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception e) {
                                C24077o.m83633a("PushPackageUtils", "close", e);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    C24077o.m83633a("PushPackageUtils", "close", e2);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            string = null;
        }
        if (cursorQuery != null) {
            boolean z = false;
            string = null;
            while (cursorQuery.moveToNext()) {
                try {
                    if ("pushPkgName".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                    } else if ("pushEnable".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                        z = Boolean.parseBoolean(cursorQuery.getString(cursorQuery.getColumnIndex("value")));
                    }
                } catch (Exception e4) {
                    e = e4;
                    cursor = cursorQuery;
                    C24077o.m83633a("PushPackageUtils", "getSystemPush", e);
                    if (cursor != null) {
                    }
                    return string;
                }
            }
            f75836b = string;
            if (TextUtils.isEmpty(string)) {
                try {
                    cursorQuery.close();
                } catch (Exception e5) {
                    C24077o.m83633a("PushPackageUtils", "close", e5);
                }
                return null;
            }
            if (z) {
                cursorQuery.close();
                return string;
            }
            try {
                cursorQuery.close();
            } catch (Exception e6) {
                C24077o.m83633a("PushPackageUtils", "close", e6);
            }
            return null;
        }
        try {
            C24077o.m83632a("PushPackageUtils", "cursor is null");
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e7) {
                    C24077o.m83633a("PushPackageUtils", "close", e7);
                }
            }
            return null;
        } catch (Exception e8) {
            e = e8;
            string = null;
        }
        cursor = cursorQuery;
        C24077o.m83633a("PushPackageUtils", "getSystemPush", e);
        if (cursor != null) {
            cursor.close();
        }
        return string;
    }

    /* JADX INFO: renamed from: d */
    private static C24055b m83660d(Context context) {
        String strM83657b = m83657b(context);
        ApplicationInfo applicationInfo = null;
        if (TextUtils.isEmpty(strM83657b)) {
            return null;
        }
        C24055b c24055b = new C24055b(strM83657b);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(strM83657b, 128);
            if (packageInfo != null) {
                c24055b.m83553a(packageInfo.versionCode);
                c24055b.m83555a(packageInfo.versionName);
                applicationInfo = packageInfo.applicationInfo;
            }
            if (applicationInfo != null) {
                c24055b.m83554a(C24088z.m83677a(context, strM83657b));
            }
            c24055b.m83556a(m83653a(context, c24055b.m83557b()));
            c24055b.m83558b(m83654a(context, strM83657b));
            return c24055b;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            C24077o.m83645d("PushPackageUtils", "PackageManager NameNotFoundException is null");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private static C24055b m83664f(Context context, String str) {
        ApplicationInfo applicationInfo = null;
        if (TextUtils.isEmpty(str) || !(m83655a(context, str, "com.vivo.pushservice.action.METHOD") || m83655a(context, str, "com.vivo.pushservice.action.RECEIVE"))) {
            return null;
        }
        C24055b c24055b = new C24055b(str);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 128);
            if (packageInfo != null) {
                c24055b.m83553a(packageInfo.versionCode);
                c24055b.m83555a(packageInfo.versionName);
                applicationInfo = packageInfo.applicationInfo;
            }
            if (applicationInfo != null) {
                c24055b.m83554a(C24088z.m83677a(context, str));
            }
        } catch (PackageManager.NameNotFoundException e) {
            C24077o.m83633a("PushPackageUtils", "getPushPackageInfo exception: ", e);
        }
        c24055b.m83558b(m83654a(context, str));
        c24055b.m83556a(m83653a(context, c24055b.m83557b()));
        return c24055b;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83654a(Context context, String str) {
        ServiceInfo serviceInfo;
        if (!TextUtils.isEmpty(str) && context != null) {
            Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent.setPackage(str);
            PackageManager packageManager = context.getPackageManager();
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 576);
            if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                C24077o.m83632a("PushPackageUtils", "isEnablePush error: can not find push service.");
            } else {
                int size = listQueryIntentServices.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    ResolveInfo resolveInfo = listQueryIntentServices.get(i);
                    if (resolveInfo != null && (serviceInfo = resolveInfo.serviceInfo) != null) {
                        String str2 = serviceInfo.name;
                        boolean z2 = serviceInfo.exported;
                        if ("com.vivo.push.sdk.service.PushService".equals(str2) && z2) {
                            boolean z3 = resolveInfo.serviceInfo.enabled;
                            int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(str, "com.vivo.push.sdk.service.PushService"));
                            z = componentEnabledSetting == 1 || (componentEnabledSetting == 0 && z3);
                        }
                    }
                }
                return z;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m83653a(Context context, long j) {
        InterfaceC24041d interfaceC24041dM83484a = C24039b.m83483a().m83484a(context);
        if (interfaceC24041dM83484a != null) {
            return interfaceC24041dM83484a.isInBlackList(j);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m83655a(Context context, String str, String str2) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        try {
            listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            listQueryBroadcastReceivers = null;
        }
        return listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m83659c(Context context, String str) {
        return m83655a(context, str, "com.vivo.pushclient.action.RECEIVE");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m83661d(Context context, String str) {
        return m83655a(context, str, "com.vivo.pushservice.action.RECEIVE");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m83663e(Context context, String str) {
        return m83655a(context, str, "com.vivo.pushservice.action.METHOD");
    }

    /* JADX INFO: renamed from: e */
    private static List<String> m83662e(Context context) {
        List<ResolveInfo> listQueryIntentServices;
        C24069g.m83607a("findAllCoreClientPush");
        ArrayList arrayList = new ArrayList();
        try {
            listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent("com.vivo.pushservice.action.PUSH_SERVICE"), 576);
        } catch (Exception unused) {
            listQueryIntentServices = null;
        }
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
            int size = listQueryIntentServices.size();
            for (int i = 0; i < size; i++) {
                ResolveInfo resolveInfo = listQueryIntentServices.get(i);
                if (resolveInfo != null) {
                    String str = resolveInfo.serviceInfo.packageName;
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            C24077o.m83645d("PushPackageUtils", "get all push packages is null");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private static String m83665g(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
                byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(signatureArr[0].toByteArray());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b : bArrDigest) {
                    String upperCase = Integer.toHexString(b & 255).toUpperCase(Locale.US);
                    if (upperCase.length() == 1) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(upperCase);
                }
                return stringBuffer.toString();
            } catch (Exception e) {
                C24077o.m83634a("PushPackageUtils", e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m83658c(Context context) {
        ProviderInfo providerInfoResolveContentProvider;
        Boolean bool = f75835a;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = null;
        if (context != null && !TextUtils.isEmpty("com.vivo.push.sdk.service.SystemPushConfig") && (providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.vivo.push.sdk.service.SystemPushConfig", 128)) != null) {
            str = providerInfoResolveContentProvider.packageName;
        }
        boolean zEquals = "BCC35D4D3606F154F0402AB7634E8490C0B244C2675C3C6238986987024F0C02".equals(m83665g(context, str));
        f75835a = Boolean.valueOf(zEquals);
        return zEquals;
    }

    /* JADX INFO: renamed from: b */
    public static int m83656b(Context context, String str) {
        int i = m83655a(context, str, "com.vivo.pushservice.action.RECEIVE") ? 0 : -1;
        if (m83655a(context, str, "com.vivo.pushclient.action.RECEIVE")) {
            return 1;
        }
        return i;
    }
}
