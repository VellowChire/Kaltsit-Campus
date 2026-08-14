package com.taobao.falco;

import android.content.Context;
import android.content.SharedPreferences;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoLocalTool extends WVApiPlugin {
    public static boolean enable = false;
    public static SharedPreferences preferences;

    public static void register(Context context) {
        try {
            WVPluginManager.registerPlugin("FalcoLocalDebugPlugin", FalcoLocalTool.class);
        } catch (Throwable unused) {
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("falco", 0);
        preferences = sharedPreferences;
        long j = sharedPreferences.getLong("falco_local_debug_t", -1L);
        if (j <= 0 || System.currentTimeMillis() - j > 86400000) {
            return;
        }
        enable = true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, final String str2, final WVCallBackContext wVCallBackContext) {
        if (!"enable".equals(str)) {
            return false;
        }
        ThreadPoolExecutorFactory.submitWVPluginTask(new Runnable() { // from class: com.taobao.falco.FalcoLocalTool.1
            @Override // java.lang.Runnable
            public void run() {
                FalcoLocalTool.this.handlerAction(str2, wVCallBackContext);
            }
        });
        return true;
    }

    public final void handlerAction(String str, WVCallBackContext wVCallBackContext) {
        if (TextUtils.isEmpty(str)) {
            wVCallBackContext.error("params null.");
            return;
        }
        try {
            boolean zEquals = "1".equals(new JSONObject(str).getString("enable"));
            enable = zEquals;
            if (zEquals) {
                preferences.edit().putLong("falco_local_debug_t", System.currentTimeMillis()).apply();
            } else {
                preferences.edit().remove("falco_local_debug_t").apply();
            }
        } catch (Throwable unused) {
            wVCallBackContext.error("parse error.");
        }
    }
}
