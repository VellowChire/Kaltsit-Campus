package android.taobao.windvane.util;

import android.app.Application;
import android.content.res.Resources;
import android.taobao.windvane.config.GlobalConfig;

/* JADX INFO: loaded from: classes.dex */
public class EnvUtil {
    public static boolean DEBUG = false;
    public static boolean inited = false;
    public static boolean openSpdyforDebug = false;

    public static boolean isDebug() {
        return TaoLog.getLogStatus() && isAppDebug();
    }

    public static boolean isAppDebug() {
        if (!inited) {
            init();
        }
        return DEBUG;
    }

    public static synchronized void init() {
        if (!inited) {
            try {
                Application application = GlobalConfig.context;
                if (application != null) {
                    DEBUG = (application.getApplicationInfo().flags & 2) != 0;
                    inited = true;
                } else {
                    inited = false;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                inited = false;
            }
        }
    }

    public static void setOpenSpdyforDebug(boolean z) {
        openSpdyforDebug = z;
    }

    public static boolean isCN() {
        try {
            return Resources.getSystem().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isTaobao() {
        Application application = GlobalConfig.context;
        if (application != null) {
            return "com.taobao.taobao".equals(application.getPackageName());
        }
        return false;
    }
}
