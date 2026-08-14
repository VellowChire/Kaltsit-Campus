package com.taobao.orange.launch;

import android.app.Application;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.OConfig;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.OLog;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class HTaoLaunchOrange implements Serializable {
    private static final String TAG = "HTaoLaunchOrange";

    public void init(Application application, HashMap<String, Object> map) {
        String str;
        String str2;
        OLog.m78560d(TAG, "init start", new Object[0]);
        String str3 = AtomString.ATOM__star_;
        OConstant.ENV env = OConstant.ENV.ONLINE;
        int envMode = env.getEnvMode();
        try {
            str2 = (String) map.get("appVersion");
        } catch (Throwable th) {
            th = th;
        }
        try {
            envMode = ((Integer) map.get("envIndex")).intValue();
            if (envMode == env.getEnvMode()) {
                str = (String) map.get("onlineAppKey");
            } else if (envMode == OConstant.ENV.PREPARE.getEnvMode()) {
                str = (String) map.get("preAppKey");
            } else {
                str = (String) map.get("dailyAppkey");
            }
        } catch (Throwable th2) {
            th = th2;
            str3 = str2;
            OLog.m78561e(TAG, "init", th, new Object[0]);
            str = "23070080";
            str2 = str3;
        }
        OrangeConfig.getInstance().init(application, new OConfig.Builder().setAppKey(str).setAppVersion(str2).setEnv(envMode).setServerType(OConstant.SERVER.TAOBAO.ordinal()).setIndexUpdateMode(OConstant.UPDMODE.O_XMD.ordinal()).setReportAck(false).build());
    }
}
