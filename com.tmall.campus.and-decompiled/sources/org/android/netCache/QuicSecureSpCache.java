package org.android.netCache;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import org.android.adapter.SwitchConfig;
import org.android.netutil.SecurityUtils;
import org.android.spdy.QuicCacher;
import org.android.spdy.SpdyAgent;
import org.android.spdy.spduLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class QuicSecureSpCache implements QuicCacher {
    public static Context mContext;
    public static SharedPreferences sessionSp;

    @Override // org.android.spdy.QuicCacher
    public void init(Context context) {
        if (SwitchConfig.isQuic0RttOptEnable() && sessionSp == null) {
            if (context == null) {
                context = SpdyAgent.getContext();
            }
            if (context == null || sessionSp != null) {
                return;
            }
            mContext = context;
            sessionSp = context.getSharedPreferences("tnet_session_cache", 0);
        }
    }

    @Override // org.android.spdy.QuicCacher
    public boolean store(String str, String str2) {
        try {
            checkInit();
            if (sessionSp != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String strEncrypt = SecurityUtils.encrypt(str, str2);
                if (TextUtils.isEmpty(strEncrypt)) {
                    return false;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("time", System.currentTimeMillis());
                jSONObject.put("cache", strEncrypt);
                sessionSp.edit().putString(str, jSONObject.toString()).apply();
                return true;
            }
            return false;
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.QuicSecureSpCache", null, "store except, key=" + str, th);
            return false;
        }
    }

    @Override // org.android.spdy.QuicCacher
    public byte[] load(String str) {
        try {
            checkInit();
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.QuicSecureSpCache", null, "load except, key=" + str, th);
        }
        if (sessionSp != null && !TextUtils.isEmpty(str)) {
            String string = sessionSp.getString(str, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            String strOptString = new JSONObject(string).optString("cache");
            if (!TextUtils.isEmpty(strOptString)) {
                String strDecrypt = SecurityUtils.decrypt(str, strOptString);
                if (!TextUtils.isEmpty(strDecrypt)) {
                    return strDecrypt.getBytes();
                }
                sessionSp.edit().remove(str).apply();
            }
            return null;
        }
        return null;
    }

    @Override // org.android.spdy.QuicCacher
    public void remove(String str) {
        try {
            checkInit();
            if (sessionSp != null && !TextUtils.isEmpty(str)) {
                sessionSp.edit().remove(str).apply();
            }
        } catch (Throwable unused) {
        }
    }

    public final void checkInit() {
        if (sessionSp == null) {
            Context context = mContext;
            if (context == null) {
                context = SpdyAgent.getContext();
            }
            init(context);
        }
    }
}
