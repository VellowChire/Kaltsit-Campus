package org.android.agoo.assist.util;

import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import org.android.agoo.assist.AssistManager;

/* JADX INFO: loaded from: classes8.dex */
public class OrangeUtil {
    public static boolean mOrangeValid = true;

    public static void registerListener() {
        if (mOrangeValid) {
            OrangeConfig.getInstance().registerListener(new String[]{"accs"}, new OrangeListener());
        } else {
            ALog.m78460w("OrangeUtil", "no orange sdk", new Object[0]);
        }
    }

    public static String getConfig(String str, String str2) {
        return mOrangeValid ? OrangeConfig.getInstance().getConfig("accs", str, str2) : str2;
    }

    public static String getConfigFromSp(String str, String str2) {
        return SharedPreferencesUtil.getStringVal(AssistManager.appContext, str, str2);
    }

    public static boolean isAssistEnabled() {
        return Boolean.parseBoolean(getConfigFromSp("assist_enable", "false"));
    }

    public static void saveConfig2SP() {
        String config = getConfig("assist_enable", "false");
        SharedPreferencesUtil.editor(AssistManager.appContext).putString("assist_enable", config).apply();
        ALog.m78457i("OrangeUtil", "onConfigUpdate", "saveConfig2SP-agas", config);
    }

    public static class OrangeListener implements OrangeConfigListenerV1 {
        @Override // com.taobao.orange.OrangeConfigListenerV1
        public void onConfigUpdate(String str, boolean z) {
            if (GlobalClientInfo.getContext() != null) {
                try {
                    ALog.m78457i("OrangeUtil", "onConfigUpdate", "namespace", str);
                    if ("accs".equals(str)) {
                        OrangeUtil.saveConfig2SP();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ALog.m78455e("OrangeUtil", "onConfigUpdate", th, new Object[0]);
                    return;
                }
            }
            ALog.m78456e("OrangeUtil", "onConfigUpdate context null", new Object[0]);
        }
    }
}
