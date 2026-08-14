package com.huawei.hms.push.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.push.C12703e;
import com.huawei.hms.push.C12706h;
import com.huawei.hms.push.C12707i;
import com.huawei.hms.push.C12718t;
import com.huawei.hms.push.C12724w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class PluginUtil {
    /* JADX INFO: renamed from: a */
    public static void m57293a(Context context, String str, String str2, String str3) {
        HMSLog.m57339i("PluginUtil", "onNotification");
        if (!C12718t.m57286a(context)) {
            HMSLog.m57339i("PluginUtil", context.getPackageName() + " disable display notification.");
            C12703e.m57184a(context, str, null, "103");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.huawei.push.msg.NOTIFY_MSG");
        Charset charset = C12724w.f53613a;
        intent.putExtra("selfshow_info", str3.getBytes(charset));
        intent.putExtra("selfshow_token", str2.getBytes(charset));
        intent.setPackage(context.getPackageName());
        C12707i.m57189a(context, intent);
        HMSLog.m57339i("PluginUtil", "invokeSelfShow done");
    }

    public static void onAppOpened(Context context, String str, String str2) {
        C12703e.m57184a(context, str, str2, "appHasOpenedId");
    }

    public static boolean onDataMessage(Context context, String str, String str2, boolean z) {
        HMSLog.m57339i("PluginUtil", "onDataMessage");
        if (TextUtils.isEmpty(str2)) {
            HMSLog.m57339i("PluginUtil", "Empty message received");
            return true;
        }
        if (z) {
            m57292a(context, str);
        }
        Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
        intent.setPackage(context.getPackageName());
        Bundle bundle = new Bundle();
        bundle.putString("message_id", str);
        bundle.putByteArray(RemoteMessageConst.MSGBODY, str2.getBytes(C12724w.f53613a));
        bundle.putString(RemoteMessageConst.MSGTYPE, "received_message");
        return new C12706h().m57188a(context, bundle, intent);
    }

    public static boolean onDeletedMessages(Context context) {
        HMSLog.m57339i("PluginUtil", "onDeletedMessages");
        if (context == null) {
            return false;
        }
        Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
        intent.setPackage(context.getPackageName());
        Bundle bundle = new Bundle();
        bundle.putString("message_proxy_type", ProxyCenter.getProxy().getProxyType());
        bundle.putString(RemoteMessageConst.MSGTYPE, "server_deleted_message");
        return new C12706h().m57188a(context, bundle, intent);
    }

    public static void onMessage(Context context, String[] strArr) {
        HMSLog.m57339i("PluginUtil", "onMessage");
        if (context == null || strArr == null || strArr.length < 5) {
            return;
        }
        if (ResourceLoaderUtil.getmContext() == null) {
            ResourceLoaderUtil.setmContext(context.getApplicationContext());
        }
        if (m57295a(context, strArr)) {
            m57293a(context, strArr[0], strArr[3], strArr[4]);
        } else {
            onDataMessage(context, strArr[0], strArr[4], true);
        }
    }

    public static boolean onNewToken(Context context, String str, String str2, ErrorEnum errorEnum) {
        HMSLog.m57339i("PluginUtil", "onNewToken called.");
        Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
        intent.setPackage(context.getPackageName());
        Bundle bundle = new Bundle();
        bundle.putInt("error", errorEnum.getInternalCode());
        bundle.putString(RemoteMessageConst.MSGTYPE, "new_token");
        bundle.putString(RemoteMessageConst.DEVICE_TOKEN, str);
        if (TextUtils.equals(str2, context.getPackageName())) {
            bundle.putString("subjectId", null);
        } else {
            bundle.putString("subjectId", str2);
        }
        bundle.putString("message_proxy_type", ProxyCenter.getProxy().getProxyType());
        return new C12706h().m57188a(context, bundle, intent);
    }

    public static void onNotificationArrived(Context context, String str, String str2) {
        C12703e.m57184a(context, str, str2, "100");
    }

    public static void onNotificationClicked(Context context, String str, String str2) {
        C12703e.m57184a(context, str, str2, "1");
        onAppOpened(context, str, str2);
    }

    public static boolean onOldDataMessage(Context context, String str, String str2) {
        if (ResourceLoaderUtil.getmContext() == null) {
            ResourceLoaderUtil.setmContext(context.getApplicationContext());
        }
        return onDataMessage(context, str, m57291a(str2), true);
    }

    public static void saveNotifySwitch(Context context, boolean z) {
        new PushPreferences(context, "push_notify_flag").saveBoolean("notify_msg_enable", z);
    }

    /* JADX INFO: renamed from: a */
    public static String m57291a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("data", str);
            jSONObject2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject);
            return jSONObject2.toString();
        } catch (JSONException unused) {
            HMSLog.m57337e("PluginUtil", "rebuild message failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57294a(Context context) {
        while (true) {
            boolean z = true;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(context.getPackageName())) {
                    int i = runningAppProcessInfo.importance;
                    if (i == 100 || i == 200) {
                        z = false;
                    }
                }
            }
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57295a(Context context, String[] strArr) {
        if (TextUtils.equals(strArr[1], "0")) {
            return m57294a(context) || TextUtils.equals(strArr[2], "1");
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m57292a(Context context, String str) {
        C12703e.m57184a(context, str, null, "102");
    }
}
