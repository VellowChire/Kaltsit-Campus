package com.taobao.slide.launch;

import android.app.Application;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.slide.api.SlideConfig;
import com.taobao.slide.api.SlideLoad;
import com.taobao.slide.util.SLog;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TaobaoLaunchSlide implements Serializable {
    private static final String LAUNCH_APPVERSION = "appVersion";
    private static final String LAUNCH_ENVINDEX = "envIndex";
    private static final String LAUNCH_ONLINEAPPKEY = "onlineAppKey";
    private static final String LAUNCH_PREAPPKEY = "preAppKey";
    private static final String LAUNCH_TESTAPPKEY = "dailyAppkey";
    private static final String LAUNCH_TTID = "ttid";
    private static final String TAG = "TaobaoLaunchSlide";

    public void init(Application application, HashMap<String, Object> map) {
        String str;
        Throwable th;
        String str2;
        SLog.m78582d(TAG, "init start", new Object[0]);
        SlideConfig.ENV env = SlideConfig.ENV.ONLINE;
        try {
            str = (String) map.get("appVersion");
            try {
                int iIntValue = ((Integer) map.get(LAUNCH_ENVINDEX)).intValue();
                if (iIntValue == env.ordinal()) {
                    str2 = (String) map.get(LAUNCH_ONLINEAPPKEY);
                } else {
                    SlideConfig.ENV env2 = SlideConfig.ENV.PREPARE;
                    if (iIntValue == env2.ordinal()) {
                        try {
                            str2 = (String) map.get(LAUNCH_PREAPPKEY);
                            env = env2;
                        } catch (Throwable th2) {
                            th = th2;
                            env = env2;
                            SLog.m78583e(TAG, "init", th, new Object[0]);
                            str2 = "21646297";
                        }
                    } else {
                        env = SlideConfig.ENV.TEST;
                        str2 = (String) map.get(LAUNCH_TESTAPPKEY);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            str = AtomString.ATOM__star_;
            th = th4;
        }
        SlideLoad.getInstance().init(application, new SlideConfig.Build().setAppKey(str2).setAppVersion(str).setEnv(env).setTtid((String) map.get("ttid")).setEnableCheck(false).build());
    }
}
