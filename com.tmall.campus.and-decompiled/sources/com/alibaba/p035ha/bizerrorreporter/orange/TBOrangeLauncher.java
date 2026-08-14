package com.alibaba.p035ha.bizerrorreporter.orange;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TBOrangeLauncher {
    private static final String ORANGE_NAMESPACE = "BizErrorReport";

    public static void init(Application application, HashMap<String, Object> map) {
        OrangeConfig.getInstance().getConfigs("BizErrorReport");
        OrangeConfig.getInstance().registerListener(new String[]{"BizErrorReport"}, new OrangeListener(application), true);
    }

    @TargetApi(14)
    public static class OrangeListener implements OConfigListener {
        private final Context mContext;

        public OrangeListener(Context context) {
            this.mContext = context;
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map<String, String> map) {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs("BizErrorReport");
            if (configs == null || configs.size() <= 0) {
                return;
            }
            onUpdate(configs);
        }

        private void onUpdate(Map<String, String> map) {
            SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences("BizErrorReport", 0).edit();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                editorEdit.putString(entry.getKey(), entry.getValue());
            }
            editorEdit.apply();
        }
    }
}
