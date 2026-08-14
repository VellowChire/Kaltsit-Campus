package android.taobao.windvane;

import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.util.ConfigStorage;
import android.taobao.windvane.util.TaoLog;

/* JADX INFO: loaded from: classes.dex */
public class WindVaneSDK {
    public static final /* synthetic */ int $r8$clinit = 0;

    public static void setEnvMode(EnvEnum envEnum) {
        if (envEnum != null) {
            try {
                TaoLog.m22i("wv_evn", "setEnvMode : " + envEnum.getValue());
                GlobalConfig.env = envEnum;
                if (ConfigStorage.getLongVal("wv_evn", "evn_value") == envEnum.getKey()) {
                    return;
                }
                WVConfigManager.getInstance().resetConfig();
                ConfigStorage.putLongVal("wv_evn", "evn_value", envEnum.getKey());
            } catch (Throwable unused) {
            }
        }
    }
}
