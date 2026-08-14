package com.meizu.cloud.pushsdk.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.text.TextUtils;
import com.ali.user.mobile.utils.UTConstans;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16666d;
import com.meizu.cloud.pushsdk.notification.MPushMessage;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.meizu.cloud.pushsdk.p1186c.p1189c.InterfaceC16589a;
import com.meizu.cloud.pushsdk.p1195d.C16625a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.InterfaceC16636f;
import com.meizu.cloud.pushsdk.p1195d.p1199c.C16640b;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.util.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16737d {
    /* JADX INFO: renamed from: a */
    public static int m73364a(Context context) {
        if (MzSystemUtils.isMeizu(context)) {
            return 1;
        }
        if (MzSystemUtils.isXiaoMi()) {
            return 2;
        }
        return MzSystemUtils.isHuaWei() ? 3 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static Intent m73365a(Context context, Map<String, String> map) {
        String str;
        String str2;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent(PushConstants.MZ_PUSH_TRACKER_SERVICE_ACTION), 0);
        if (listQueryIntentServices != null) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    str2 = null;
                    break;
                }
                ResolveInfo next = it.next();
                if (PushConstants.PUSH_PACKAGE_NAME.equals(next.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = next.serviceInfo;
                    str2 = serviceInfo.packageName;
                    str = serviceInfo.name;
                    break;
                }
            }
            if (TextUtils.isEmpty(str) && listQueryIntentServices.size() > 0) {
                str2 = listQueryIntentServices.get(0).serviceInfo.packageName;
                str = listQueryIntentServices.get(0).serviceInfo.name;
            }
        } else {
            str = null;
            str2 = null;
        }
        DebugLogger.m72307i("UxIPUtils", "current process packageName " + str2);
        if (!TextUtils.isEmpty(str)) {
            try {
                String string = C16653e.m72932a(map).toString();
                Intent intent = new Intent();
                intent.setPackage(str2);
                intent.setAction(PushConstants.MZ_PUSH_TRACKER_SERVICE_ACTION);
                intent.putExtra(PushConstants.EXTRA_PUSH_TRACKER_JSON_DATA, string);
                return intent;
            } catch (Exception e) {
                e.printStackTrace();
                DebugLogger.m72305e("UxIPUtils", "getRemotePushTrackerIntent error " + e.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C16666d m73366a(String str) {
        String str2;
        C16666d c16666d = new C16666d();
        if (TextUtils.isEmpty(str)) {
            str2 = "the platformExtra is empty";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                return C16666d.m73021a().m73031a(jSONObject.has("task_id") ? jSONObject.getString("task_id") : null).m73035d(jSONObject.has("device_id") ? jSONObject.getString("device_id") : null).m73034c(jSONObject.has("push_timestamp") ? jSONObject.getString("push_timestamp") : null).m73033b(jSONObject.has("seq_id") ? jSONObject.getString("seq_id") : null).m73032a();
            } catch (Exception unused) {
                str2 = "the platformExtra parse error";
            }
        }
        DebugLogger.m72305e("UxIPUtils", str2);
        return c16666d;
    }

    /* JADX INFO: renamed from: a */
    public static String m73367a(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_TASK_ID);
        if (!TextUtils.isEmpty(stringExtra)) {
            return stringExtra;
        }
        try {
            MPushMessage mPushMessage = (MPushMessage) intent.getSerializableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            return mPushMessage != null ? mPushMessage.getTaskId() : stringExtra;
        } catch (Exception e) {
            DebugLogger.m72305e("UxIPUtils", "parse MessageV2 error " + e.getMessage());
            return "no push platform task";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m73368a(Context context, Intent intent, String str, int i) {
        m73369a(context, intent, PushManager.TAG, str, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m73369a(Context context, Intent intent, String str, String str2, int i) {
        if (TextUtils.isEmpty(m73367a(intent))) {
            return;
        }
        m73372a(context, context.getPackageName(), intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY), m73367a(intent), str, str2, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m73370a(Context context, String str, int i, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        m73372a(context, context.getPackageName(), str3, str2, PushManager.TAG, str, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m73371a(Context context, String str, String str2, String str3, String str4, String str5) {
        m73374a(context, true, str, str2, str3, str4, "dpm", str5);
    }

    /* JADX INFO: renamed from: a */
    public static void m73372a(Context context, String str, String str2, String str3, String str4, String str5, int i) {
        HashMap map = new HashMap(8);
        map.put("taskId", str3);
        map.put("deviceId", str2);
        map.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        map.put("package_name", str);
        map.put("pushsdk_version", str4);
        map.put("push_info", str5);
        map.put("push_info_type", String.valueOf(i));
        m73376a(context, false, "notification_service_message", (Map<String, String>) map);
    }

    /* JADX INFO: renamed from: a */
    public static void m73373a(Context context, String str, String str2, String str3, String str4, String str5, long j) {
        m73375a(context, true, str, str2, str3, str4, UTConstans.Args.UT_SPM, str5, j);
    }

    /* JADX INFO: renamed from: a */
    public static void m73374a(Context context, boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        m73375a(context, z, str, str2, str3, str4, str5, str6, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static void m73375a(Context context, boolean z, String str, String str2, String str3, String str4, String str5, String str6, long j) {
        HashMap map = new HashMap(8);
        map.put("en", str5);
        map.put("ti", str3);
        map.put(AppIconSetting.DEFAULT_LARGE_ICON, str2);
        if (TextUtils.isEmpty(str6)) {
            str6 = String.valueOf(System.currentTimeMillis() / 1000);
        }
        map.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, str6);
        map.put("pn", str);
        map.put(XStateConstants.KEY_PV, PushManager.TAG);
        map.put("nm", String.valueOf(System.currentTimeMillis() / 1000));
        if (!TextUtils.isEmpty(str4)) {
            map.put("si", str4);
        }
        if (m73378a(context, map, z, j)) {
            return;
        }
        m73376a(context, z, str5, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m73376a(Context context, boolean z, String str, Map<String, String> map) {
        DebugLogger.m72305e("UxIPUtils", "onLogEvent eventName [" + str + "] properties = " + map);
        if ("notification_service_message".equals(str)) {
            return;
        }
        C16625a.m72783a(context, (InterfaceC16589a) null, (InterfaceC16636f) null).mo72886a(((C16640b.a) C16640b.m72846d().m72858a(str).m72857a(m73364a(context)).m72845a(Long.valueOf(map.get(TimeDisplaySetting.TIME_DISPLAY_SETTING)).longValue())).m72866h(map.get("nm") != null ? map.get("nm") : String.valueOf(System.currentTimeMillis() / 1000)).m72861c(map.get(AppIconSetting.DEFAULT_LARGE_ICON)).m72863e(map.get("pn")).m72862d(map.get(XStateConstants.KEY_PV)).m72859b(map.get("ti")).m72864f(TextUtils.isEmpty(map.get("si")) ? "" : map.get("si")).m72865g(String.valueOf(C16735b.m73353j(context, map.get("pn")))).m72860b(), z);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m73377a(final Context context, final Intent intent, final boolean z, final Map<String, String> map, final long j) {
        String str;
        if (intent == null) {
            str = "startRemotePushTracker error intent is null";
        } else {
            if (j != 0) {
                new Handler(context.getMainLooper()).postDelayed(new Runnable() { // from class: com.meizu.cloud.pushsdk.util.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            context.startService(intent);
                            DebugLogger.m72307i("UxIPUtils", "delayed " + j + " ms start tracker data in mz_tracker process " + intent.getStringExtra(PushConstants.EXTRA_PUSH_TRACKER_JSON_DATA));
                        } catch (Exception e) {
                            e.printStackTrace();
                            DebugLogger.m72305e("UxIPUtils", "delayed startRemotePushTracker error " + e.getMessage());
                            C16737d.m73376a(context, z, (String) map.get("en"), (Map<String, String>) map);
                        }
                    }
                }, j);
                return true;
            }
            try {
                context.startService(intent);
                DebugLogger.m72307i("UxIPUtils", "immediately start tracker data in mz_tracker process " + intent.getStringExtra(PushConstants.EXTRA_PUSH_TRACKER_JSON_DATA));
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                str = "startRemotePushTracker error " + e.getMessage();
            }
        }
        DebugLogger.m72305e("UxIPUtils", str);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m73378a(Context context, Map<String, String> map, boolean z, long j) {
        return m73377a(context, m73365a(context, map), z, map, j);
    }

    /* JADX INFO: renamed from: b */
    public static void m73379b(Context context, String str, String str2, String str3, String str4, String str5) {
        m73374a(context, false, str, str2, str3, str4, "rpe", str5);
    }

    /* JADX INFO: renamed from: b */
    public static void m73380b(Context context, String str, String str2, String str3, String str4, String str5, long j) {
        m73375a(context, false, str, str2, str3, str4, "rpe", str5, j);
    }

    /* JADX INFO: renamed from: c */
    public static void m73381c(Context context, String str, String str2, String str3, String str4, String str5) {
        m73374a(context, true, str, str2, str3, str4, "rpe", str5);
    }

    /* JADX INFO: renamed from: c */
    public static void m73382c(Context context, String str, String str2, String str3, String str4, String str5, long j) {
        m73375a(context, false, str, str2, str3, str4, "sipm", str5, j);
    }

    /* JADX INFO: renamed from: d */
    public static void m73383d(Context context, String str, String str2, String str3, String str4, String str5) {
        m73374a(context, true, str, str2, str3, str4, "cpm", str5);
    }

    /* JADX INFO: renamed from: d */
    public static void m73384d(Context context, String str, String str2, String str3, String str4, String str5, long j) {
        m73375a(context, false, str, str2, str3, str4, "npm", str5, j);
    }

    /* JADX INFO: renamed from: e */
    public static void m73385e(Context context, String str, String str2, String str3, String str4, String str5) {
        m73374a(context, true, str, str2, str3, str4, "acce", str5);
    }

    /* JADX INFO: renamed from: f */
    public static void m73386f(Context context, String str, String str2, String str3, String str4, String str5) {
        m73374a(context, true, str, str2, str3, str4, "acsm", str5);
    }
}
