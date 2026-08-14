package com.huawei.hms.opendevice;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.push.HmsMessaging;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.util.UUID;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.o */
/* JADX INFO: compiled from: AaidUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12691o {
    /* JADX INFO: renamed from: a */
    public static String m57131a(Context context) {
        PushPreferences pushPreferences = new PushPreferences(context, "aaid");
        if (pushPreferences.containsKey("aaid")) {
            return pushPreferences.getString("aaid");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static TokenReq m57134b(Context context, String str, String str2) {
        return m57135b(context, str, null, null, str2);
    }

    /* JADX INFO: renamed from: c */
    public static synchronized String m57136c(Context context) {
        String string;
        try {
            PushPreferences pushPreferences = new PushPreferences(context, "aaid");
            if (pushPreferences.containsKey("aaid")) {
                string = pushPreferences.getString("aaid");
            } else {
                string = UUID.randomUUID().toString();
                pushPreferences.saveString("aaid", string);
                pushPreferences.saveLong("creationTime", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return string;
    }

    /* JADX INFO: renamed from: d */
    public static String m57137d(Context context) {
        return AGConnectServicesConfig.fromContext(context).getString("client/project_id");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m57138e(Context context) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                if (!TextUtils.isEmpty(bundle.getString("com.huawei.hms.client.service.name:base"))) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m57337e(HmsInstanceId.TAG, "isIntegratedBaseSdk failed.");
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static TokenReq m57133b(Context context, String str) {
        return m57135b(context, null, null, str, null);
    }

    /* JADX INFO: renamed from: b */
    public static TokenReq m57135b(Context context, String str, String str2, String str3, String str4) {
        TokenReq tokenReq = new TokenReq();
        tokenReq.setPackageName(context.getPackageName());
        tokenReq.setAppId(str);
        tokenReq.setScope(str4);
        tokenReq.setProjectId(str2);
        tokenReq.setSubjectId(str3);
        tokenReq.setMultiSender(false);
        if (TextUtils.isEmpty(str)) {
            tokenReq.setAppId(Util.getAppId(context));
        }
        if (TextUtils.isEmpty(str2)) {
            tokenReq.setProjectId(m57137d(context));
        }
        if (TextUtils.isEmpty(str4)) {
            tokenReq.setScope(HmsMessaging.DEFAULT_TOKEN_SCOPE);
        }
        C12685i c12685iM57107a = C12685i.m57107a(context);
        if (!c12685iM57107a.getBoolean("hasRequestAgreement")) {
            tokenReq.setFirstTime(true);
            c12685iM57107a.saveBoolean("hasRequestAgreement", true);
        } else {
            tokenReq.setFirstTime(false);
        }
        return tokenReq;
    }

    /* JADX INFO: renamed from: a */
    public static DeleteTokenReq m57130a(Context context, String str, String str2, String str3, String str4) {
        DeleteTokenReq deleteTokenReq = new DeleteTokenReq();
        deleteTokenReq.setAppId(str);
        deleteTokenReq.setScope(str4);
        deleteTokenReq.setProjectId(str2);
        deleteTokenReq.setPkgName(context.getPackageName());
        deleteTokenReq.setSubjectId(str3);
        if (TextUtils.isEmpty(str)) {
            deleteTokenReq.setAppId(Util.getAppId(context));
        }
        if (TextUtils.isEmpty(str4)) {
            deleteTokenReq.setScope(HmsMessaging.DEFAULT_TOKEN_SCOPE);
        }
        if (TextUtils.isEmpty(str2)) {
            deleteTokenReq.setProjectId(m57137d(context));
        }
        return deleteTokenReq;
    }

    /* JADX INFO: renamed from: a */
    public static DeleteTokenReq m57129a(Context context, String str, String str2) {
        return m57130a(context, str, null, null, str2);
    }

    /* JADX INFO: renamed from: a */
    public static DeleteTokenReq m57128a(Context context, String str) {
        return m57130a(context, null, null, str, null);
    }

    /* JADX INFO: renamed from: b */
    public static DeleteTokenReq m57132b(Context context) {
        return m57130a(context, null, null, null, null);
    }
}
