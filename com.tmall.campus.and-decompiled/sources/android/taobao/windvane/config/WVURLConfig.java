package android.taobao.windvane.config;

import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.ConfigStorage;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVURLConfig implements IConfig {
    public static volatile WVURLConfig instance;
    public String forbiddenDomainRedirectURL = "";
    public AtomicBoolean inited = new AtomicBoolean(false);

    public static WVURLConfig getInstance() {
        if (instance == null) {
            synchronized (WVURLConfig.class) {
                try {
                    if (instance == null) {
                        instance = new WVURLConfig();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public String getForbiddenDomainRedirectURL() {
        return this.forbiddenDomainRedirectURL;
    }

    public void init() {
        String stringVal;
        if (this.inited.compareAndSet(false, true)) {
            WVCommonConfig.getInstance();
            if (WVCommonConfig.commonConfig.fixConfigStorageBug) {
                stringVal = ConfigStorage.getStringValByLock("wv_main_config", "WindVane_URL_configwv-data");
            } else {
                stringVal = ConfigStorage.getStringVal("wv_main_config", "WindVane_URL_configwv-data");
            }
            parseConfig(stringVal);
        }
    }

    private boolean parseConfig(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            TaoLog.m19e("WVURLConfig", CommonUtils.getStackTrace(e));
            jSONObject = null;
        }
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("url_patterns", "");
        String strOptString2 = jSONObject.optString("url_rules", "");
        String strOptString3 = jSONObject.optString("api_group", "");
        this.forbiddenDomainRedirectURL = jSONObject.optString("forbiddenDomainRedirectURL", "https://h5.m.taobao.com/forbidden_error.html");
        WVUrlMatchUtils.getInstance().urlMatcherConfig(strOptString, strOptString2, strOptString3, false);
        if (TextUtils.isEmpty(this.forbiddenDomainRedirectURL) || !WVUrlMatchUtils.getInstance().isForbiddenOpen(this.forbiddenDomainRedirectURL)) {
            return true;
        }
        this.forbiddenDomainRedirectURL = "";
        return true;
    }

    @Override // android.taobao.windvane.config.IConfig
    public void setConfig(String str) {
        parseConfig(str);
        WVCommonConfig.getInstance();
        if (WVCommonConfig.commonConfig.fixConfigStorageBug) {
            ConfigStorage.putStringValByLock("wv_main_config", "WindVane_URL_configwv-data", str);
        } else {
            ConfigStorage.putStringVal("wv_main_config", "WindVane_URL_configwv-data", str);
        }
    }

    public boolean hasInited() {
        return this.inited.get();
    }
}
