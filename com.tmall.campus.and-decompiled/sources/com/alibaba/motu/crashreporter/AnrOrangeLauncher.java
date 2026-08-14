package com.alibaba.motu.crashreporter;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AnrOrangeLauncher {
    public void init(Context context, Map<String, Object> map) {
        OrangeConfig.getInstance().registerListener(new String[]{"CrashReportSwitcher"}, new OrangeListener(context), true);
    }

    public static class OrangeListener implements OConfigListener {
        public final Context mContext;

        public OrangeListener(Context context) {
            this.mContext = context;
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map<String, String> map) {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs("CrashReportSwitcher");
            if (configs == null || configs.size() <= 0) {
                return;
            }
            onUpdate(configs);
        }

        public final void onUpdate(Map<String, String> map) {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                editorEdit.putString(entry.getKey(), entry.getValue());
            }
            editorEdit.apply();
        }
    }
}
