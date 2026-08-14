package com.taobao.android.weex_framework;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class WeexInstanceGroup {

    public interface IWeexEngineGroup {
        String createEngine(MUSDKInstance mUSDKInstance, String[] strArr);

        void destroyMainEngine();

        String getEngineTimeline(int i);

        long getFirstScreenAreaCoverage(int i);

        HashMap<String, String> getFirstScreenInfo(int i);

        HashMap<String, Long> getFirstScreenTimeInfo(int i);

        long getFirstScreenTimeStamp(int i);

        boolean registerJSPlugin(int i, String str, String str2);
    }
}
