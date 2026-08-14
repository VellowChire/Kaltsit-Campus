package android.taobao.windvane.config;

import android.taobao.windvane.util.ConfigStorage;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVCookieConfig implements IConfig {
    public static volatile WVCookieConfig instance;
    public volatile boolean mHasInitialized = false;
    public String cookieBlackList = "";

    public static WVCookieConfig getInstance() {
        if (instance == null) {
            synchronized (WVCookieConfig.class) {
                try {
                    if (instance == null) {
                        instance = new WVCookieConfig();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void init() {
        if (this.mHasInitialized) {
            return;
        }
        synchronized (this) {
            try {
                if (this.mHasInitialized) {
                    return;
                }
                parseConfig(ConfigStorage.getStringVal("wv_main_config", "cookie_black_list"));
                this.mHasInitialized = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void parseConfig(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            this.cookieBlackList = jSONObject.optString("cookieBlackList", this.cookieBlackList);
        }
    }

    @Override // android.taobao.windvane.config.IConfig
    public void setConfig(String str) {
        TaoLog.m22i("WVCookieConfig", "receive cookie config = [" + str + "]");
        parseConfig(str);
        ConfigStorage.putStringVal("wv_main_config", "cookie_black_list", str);
    }

    public boolean hasInited() {
        return this.mHasInitialized;
    }
}
