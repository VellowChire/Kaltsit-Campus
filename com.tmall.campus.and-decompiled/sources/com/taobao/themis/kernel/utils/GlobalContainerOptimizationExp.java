package com.taobao.themis.kernel.utils;

import android.content.Context;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.themis.kernel.adapter.IABTestAdapter;
import com.taobao.themis.kernel.manager.TMSAdapterManager;

/* JADX INFO: loaded from: classes7.dex */
public class GlobalContainerOptimizationExp {
    public static volatile Boolean sValue;

    public static boolean enable(Context context) {
        if (sValue != null) {
            return sValue.booleanValue();
        }
        synchronized (GlobalContainerOptimizationExp.class) {
            if (sValue != null) {
                return sValue.booleanValue();
            }
            try {
                if (context == null) {
                    sValue = Boolean.FALSE;
                } else {
                    if (((IABTestAdapter) TMSAdapterManager.get(IABTestAdapter.class)) == null) {
                        RVLLog.log(RVLLevel.Error, "WindVane/Launch", "IABTestAdapter is null");
                        sValue = Boolean.FALSE;
                    } else {
                        sValue = Boolean.valueOf(!r1.isFeatureOpened(context, "TMS_globalContainerOptimization"));
                    }
                }
            } catch (Throwable th) {
                RVLLog.log(RVLLevel.Error, "WindVane/Launch", "TMS_globalContainerOptimization error" + th.getMessage());
                sValue = Boolean.FALSE;
            }
            return sValue.booleanValue();
        }
    }
}
