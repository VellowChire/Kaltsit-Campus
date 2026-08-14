package com.alibaba.analytics.core.config;

import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UTOrangeConfMgr extends UTBaseConfMgr {
    public static final String[] ORANGE_CONFIGS = {"ut_sample", "ut_stream", "ut_bussiness", "utap_system", "ap_alarm", "ap_counter", "ap_stat", "ut_realtime"};

    @Override // com.alibaba.analytics.core.config.UTBaseConfMgr
    public void requestOnlineConfig() {
        try {
            OrangeConfig.getInstance().init(Variables.getInstance().getContext());
            TaskExecutor.getInstance().submit(new OrangeGetConfigsRunnable());
            OrangeConfig.getInstance().registerListener(ORANGE_CONFIGS, new OrangeConfigListenerV1() { // from class: com.alibaba.analytics.core.config.UTOrangeConfMgr.1
                @Override // com.taobao.orange.OrangeConfigListenerV1
                public void onConfigUpdate(String str, boolean z) {
                    Logger.m1865d((String) null, "aGroupname", str, "aIsCached", Boolean.valueOf(z));
                    Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
                    if (configs != null) {
                        UTOrangeConfMgr.super.updateAndDispatch(str, configs);
                        UTBaseConfMgr.sendConfigTimeStamp("2");
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final class OrangeGetConfigsRunnable implements Runnable {
        public final int[] mSleepIntervalList = {1, 1, 2, 2, 4, 4, 8, 8};

        public OrangeGetConfigsRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String[] strArr = UTOrangeConfMgr.ORANGE_CONFIGS;
            UTOrangeConfMgr.super.init();
            UTOrangeConfMgr.super.dispatchLocalCacheConfigs();
            UTBaseConfMgr.sendConfigTimeStamp("0");
            int i = 0;
            int i2 = 0;
            do {
                for (int i3 = 0; i3 < strArr.length; i3++) {
                    if (strArr[i3] != null && OrangeConfig.getInstance().getConfigs(UTOrangeConfMgr.ORANGE_CONFIGS[i3]) != null) {
                        strArr[i3] = null;
                        i++;
                    }
                }
                if (i == strArr.length) {
                    break;
                }
                try {
                    Thread.sleep(this.mSleepIntervalList[i2] * 1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                i2++;
            } while (i2 <= this.mSleepIntervalList.length);
            for (String str : strArr) {
                if (str != null) {
                    UTOrangeConfMgr.super.deleteDBConfigEntity(str);
                }
            }
        }
    }
}
