package android.taobao.windvane.jsbridge.api;

import android.media.ToneGenerator;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.util.TaoLog;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVNotification extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"beep".equals(str)) {
            return false;
        }
        beep(str2, wVCallBackContext);
        return true;
    }

    public final void beep(String str, WVCallBackContext wVCallBackContext) {
        String str2 = "WVNotification";
        try {
            final int i = Integer.parseInt(new JSONObject(str).optString(MUSMonitor.MODULE_MEASURE_KEY_COUNT));
            new Thread(str2) { // from class: android.taobao.windvane.jsbridge.api.WVNotification.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    ToneGenerator toneGenerator = new ToneGenerator(1, 100);
                    for (int i2 = 0; i2 < i; i2++) {
                        toneGenerator.startTone(24);
                        try {
                            Thread.sleep(500L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    toneGenerator.stopTone();
                    toneGenerator.release();
                }
            }.start();
            wVCallBackContext.success("{}");
        } catch (JSONException unused) {
            TaoLog.m19e("WVNotification", "openWindow: param parse to JSON error, param=" + str);
            wVCallBackContext.error("param error");
        }
    }
}
