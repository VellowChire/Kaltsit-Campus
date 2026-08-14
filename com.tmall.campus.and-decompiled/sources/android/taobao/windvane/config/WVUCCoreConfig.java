package android.taobao.windvane.config;

import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.ConfigStorage;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.p1574uc.webview.export.extension.GlobalSettings;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVUCCoreConfig implements IConfig {
    public static final WVUCCoreConfigData configData = new WVUCCoreConfigData();
    public static volatile WVUCCoreConfig instance;
    public volatile boolean mHasInitialized = false;

    public static WVUCCoreConfig getInstance() {
        if (instance == null) {
            synchronized (WVUCCoreConfig.class) {
                try {
                    if (instance == null) {
                        instance = new WVUCCoreConfig();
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
                parseConfig(ConfigStorage.getStringVal("wv_main_config", "uc_corewv-data"));
                this.mHasInitialized = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean hasInited() {
        return this.mHasInitialized;
    }

    private boolean parseConfig(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                WVUCCoreConfigData wVUCCoreConfigData = configData;
                wVUCCoreConfigData.webMultiPolicy = jSONObject.optInt("webMultiPolicy", wVUCCoreConfigData.webMultiPolicy);
                wVUCCoreConfigData.gpuMultiPolicy = jSONObject.optInt("gpuMultiPolicy", wVUCCoreConfigData.gpuMultiPolicy);
                wVUCCoreConfigData.openUCExperiment = jSONObject.optBoolean("openUCExperiment", wVUCCoreConfigData.openUCExperiment);
                while (itKeys != null) {
                    if (!itKeys.hasNext()) {
                        return true;
                    }
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next);
                    TaoLog.m19e("WVUCCoreConfig", "WVUCCoreConfig key=" + next + " value=" + strOptString);
                    try {
                        GlobalSettings.set(next, strOptString);
                    } catch (Throwable th) {
                        TaoLog.m19e("WVUCCoreConfig", CommonUtils.getStackTrace(th));
                    }
                }
                return true;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return false;
    }

    @Override // android.taobao.windvane.config.IConfig
    public void setConfig(String str) {
        parseConfig(str);
        ConfigStorage.putStringVal("wv_main_config", "uc_corewv-data", str);
    }
}
