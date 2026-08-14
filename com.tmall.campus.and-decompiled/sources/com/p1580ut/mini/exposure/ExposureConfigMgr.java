package com.p1580ut.mini.exposure;

import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.utils.SpSetting;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.fastjson.JSON;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ExposureConfigMgr {
    private static final String EXP_CONFIG_TAG = "autoExposure";
    public static double dimThreshold = 0.5d;
    private static String mConfig = null;
    public static int maxTimeThreshold = 3600000;
    public static boolean notClearTagAfterDisAppear = false;
    public static int timeThreshold = 500;
    public static boolean trackerExposureOpen = true;

    public static void init() {
        TaskExecutor.getInstance().submit(new Runnable() { // from class: com.ut.mini.exposure.ExposureConfigMgr.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ExposureConfigMgr.updateExposureConfig(SpSetting.get(ClientVariables.getInstance().getContext(), ExposureConfigMgr.EXP_CONFIG_TAG));
                    TrackerManager.getInstance().getThreadHandle().postDelayed(new Runnable() { // from class: com.ut.mini.exposure.ExposureConfigMgr.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ExposureConfigMgr.updateExposureConfig();
                        }
                    }, 15000L);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void updateExposureConfig() {
        try {
            updateExposureConfig(AnalyticsMgr.getValue(EXP_CONFIG_TAG));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void updateExposureConfig(String str) {
        int i;
        double d;
        if (str != null) {
            try {
                if (!str.equalsIgnoreCase(mConfig)) {
                    if (str != null || mConfig != null) {
                        mConfig = str;
                        SpSetting.put(ClientVariables.getInstance().getContext(), EXP_CONFIG_TAG, mConfig);
                        String str2 = mConfig;
                        if (str2 != null) {
                            try {
                                Map map = (Map) JSON.parseObject(str2, Map.class);
                                if (map != null && map.size() > 0) {
                                    if (("" + map.get("turnOn")).equals("1")) {
                                        trackerExposureOpen = true;
                                    } else {
                                        trackerExposureOpen = false;
                                    }
                                    try {
                                        i = Integer.parseInt("" + map.get("timeThreshold"));
                                    } catch (Exception unused) {
                                        i = -1;
                                    }
                                    if (i >= 0) {
                                        timeThreshold = i;
                                    }
                                    try {
                                        d = Double.parseDouble("" + map.get("areaThreshold"));
                                    } catch (Exception unused2) {
                                        d = -1.0d;
                                    }
                                    if (d >= 0.0d) {
                                        dimThreshold = d;
                                    }
                                    if (("" + map.get("notClearTag")).equals("1")) {
                                        notClearTagAfterDisAppear = true;
                                    } else {
                                        notClearTagAfterDisAppear = false;
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        } else {
                            trackerExposureOpen = true;
                            timeThreshold = 500;
                            dimThreshold = 0.5d;
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        }
        ExpLogger.m83309d("ExposureConfigMgr", "trackerExposureOpen", Boolean.valueOf(trackerExposureOpen), "timeThreshold", Integer.valueOf(timeThreshold), " dimThreshold", Double.valueOf(dimThreshold));
    }
}
