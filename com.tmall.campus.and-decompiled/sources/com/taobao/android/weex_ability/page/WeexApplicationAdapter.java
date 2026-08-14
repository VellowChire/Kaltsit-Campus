package com.taobao.android.weex_ability.page;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Rect;
import com.taobao.android.autosize.TBDeviceUtils;
import com.taobao.android.autosize.WindowMetricsCalculatorCompat;
import com.taobao.android.weex_framework.adapter.IWeexApplicationAdapter;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSViewUtil;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
public class WeexApplicationAdapter implements IWeexApplicationAdapter {
    private static boolean sInvalidDep = false;

    @Override // com.taobao.android.weex_framework.adapter.IWeexApplicationAdapter
    public Rect computeCurrentWindowMetrics(Activity activity) {
        if (!sInvalidDep) {
            try {
                if (!TBDeviceUtils.isFoldDevice(activity)) {
                    if (TBDeviceUtils.isTablet(activity)) {
                    }
                }
                return WindowMetricsCalculatorCompat.computeCurrentWindowMetrics(activity);
            } catch (Throwable th) {
                MUSLog.m78524e(MUSLog.exceptionToMsg(th));
                if (th instanceof NoClassDefFoundError) {
                    sInvalidDep = true;
                }
            }
        }
        return new Rect(0, 0, MUSViewUtil.getScreenWidthNoCache(activity), MUSViewUtil.getScreenHeightNoCache(activity));
    }
}
