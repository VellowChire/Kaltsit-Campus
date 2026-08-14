package com.taobao.android.sopatch.p1461tb.env;

import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.sopatch.common.Global;
import com.taobao.android.sopatch.common.Switcher;
import com.taobao.android.sopatch.logger.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TBSoPatchLauncher {
    private static final SoPatchLauncher launcher = new SoPatchLauncher();

    public static void initPart1(Application application, Map<String, Object> map) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Global.instance().setContext(application);
        HashMap map2 = new HashMap();
        try {
            String string = application.getSharedPreferences(Constants.SHARE_PREFERENCES_NAME, 0).getString(Constants.NEED_SO_PATCH, "true");
            Logger.m78500e("needSoPatch", string);
            map2.put(Constants.NEED_SO_PATCH, string);
            Switcher.update(map2);
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
        if (Switcher.value(Constants.NEED_SO_PATCH, false)) {
            launcher.initPart1(application, map);
        }
        Logger.m78500e("SoLoader", "init duration", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
    }

    public static void initPart2() {
        new SoPatchOrangeLauncher().init();
        if (Switcher.value(Constants.NEED_SO_PATCH, false)) {
            launcher.initPart2();
        }
    }

    public static void notifyFromUpdate(String str) {
        if (!Switcher.value(Constants.NEED_SO_PATCH, false) || TextUtils.isEmpty(str)) {
            return;
        }
        launcher.notifyFromUpdate(str);
    }
}
