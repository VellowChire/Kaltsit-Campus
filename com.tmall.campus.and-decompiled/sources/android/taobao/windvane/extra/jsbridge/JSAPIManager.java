package android.taobao.windvane.extra.jsbridge;

import android.os.SystemClock;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.api.WVDevelopTool;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.interact.core.h5.JsBridgeRegisterManager;
import com.taobao.tao.alipay.export.PayPasswrdValidateBridge;

/* JADX INFO: loaded from: classes.dex */
public class JSAPIManager {
    public static final JSAPIManager INSTANCE = new JSAPIManager();
    public static boolean sInitialized = false;

    public static JSAPIManager getInstance() {
        return INSTANCE;
    }

    public void register() {
        RVLBuilder rVLBuilderAppend;
        synchronized (JSAPIManager.class) {
            try {
                if (sInitialized) {
                    return;
                }
                sInitialized = true;
                long jUptimeMillis = SystemClock.uptimeMillis();
                try {
                    WVPluginManager.registerPlugin("TBWVPayPasswrdValidateHandler", PayPasswrdValidateBridge.class, true);
                    try {
                        JsBridgeRegisterManager.registerPlugin();
                    } catch (Exception e) {
                        RVLLog.log(RVLLevel.Error, "WindVane/JSBridge", "registerPlugin error: " + e.getMessage());
                    }
                    WVPluginManager.registerPlugin("triver-widget", Class.forName("com.alibaba.triver.cannal_engine.scene.TRWidgetJsPlugin"));
                    WVPluginManager.registerPlugin("WVDevelopTool", WVDevelopTool.class);
                    rVLBuilderAppend = RVLLog.build(RVLLevel.Info, "WindVane/JSBridge").event("register").append("cost", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                } catch (Throwable th) {
                    try {
                        RVLLog.log(RVLLevel.Error, "WindVane/JSBridge", "registerPlugin error: " + th.getMessage());
                        rVLBuilderAppend = RVLLog.build(RVLLevel.Info, "WindVane/JSBridge").event("register").append("cost", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                    } catch (Throwable th2) {
                        RVLLog.build(RVLLevel.Info, "WindVane/JSBridge").event("register").append("cost", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis)).done();
                        throw th2;
                    }
                }
                rVLBuilderAppend.done();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
