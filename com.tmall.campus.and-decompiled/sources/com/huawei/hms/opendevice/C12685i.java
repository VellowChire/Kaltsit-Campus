package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.aaid.encrypt.PushEncrypter;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.support.log.HMSLog;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.i */
/* JADX INFO: compiled from: PushClientSp.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12685i extends PushPreferences {
    public static final String TAG = "i";

    /* JADX INFO: renamed from: b */
    public Context f53465b;

    public C12685i(Context context) {
        super(context, "push_client_self_info");
        this.f53465b = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12685i m57107a(Context context) {
        return new C12685i(context);
    }

    /* JADX INFO: renamed from: b */
    public String m57111b(String str) {
        try {
            return TextUtils.isEmpty(str) ? m57108a("token_info_v2") : m57108a(str);
        } catch (Exception e) {
            HMSLog.m57337e(TAG, "getSecureData" + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m57113c(String str) {
        try {
            return TextUtils.isEmpty(str) ? removeKey("token_info_v2") : removeKey(str);
        } catch (Exception e) {
            HMSLog.m57337e(TAG, "removeToken" + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m57108a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return PushEncrypter.decrypter(this.f53465b, getString(str));
        } catch (Exception e) {
            HMSLog.m57337e(TAG, "getSecureData" + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m57110a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return saveString(str, PushEncrypter.encrypter(this.f53465b, str2));
        } catch (Exception e) {
            HMSLog.m57337e(TAG, "saveSecureData" + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m57112b(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return m57110a("token_info_v2", str2);
            }
            return m57110a(str, str2);
        } catch (Exception e) {
            HMSLog.m57337e(TAG, "saveSecureData" + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57109a() {
        Map<String, ?> all = getAll();
        if (all.isEmpty() || all.keySet().isEmpty()) {
            return;
        }
        for (String str : all.keySet()) {
            if (!"push_kit_auto_init_enabled".equals(str) && !"_proxy_init".equals(str)) {
                removeKey(str);
            }
        }
    }
}
