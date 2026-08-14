package com.alibaba.appmonitor.delegate;

import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.UTServerAppStatusTrigger;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.sample.AMSamplingMgr;

/* JADX INFO: loaded from: classes2.dex */
public class BackgroundTrigger implements UTServerAppStatusTrigger.UTServerAppStatusChangeCallback {
    public static BackgroundTrigger mInstance = new BackgroundTrigger();

    public BackgroundTrigger() {
        UTServerAppStatusTrigger.registerCallback(this);
    }

    public static BackgroundTrigger getInstance() {
        return mInstance;
    }

    @Override // com.alibaba.analytics.utils.UTServerAppStatusTrigger.UTServerAppStatusChangeCallback
    public void onBackground() {
        post(false);
    }

    @Override // com.alibaba.analytics.utils.UTServerAppStatusTrigger.UTServerAppStatusChangeCallback
    public void onForeground() {
        post(true);
    }

    public final void post(boolean z) {
        Logger.m1865d("BackgroundTrigger", "isAppOnForeground", Boolean.valueOf(z));
        int i = 0;
        if (z) {
            AMSamplingMgr.getInstance().updateSamplingSeed();
            EventType[] eventTypeArrValues = EventType.values();
            int length = eventTypeArrValues.length;
            while (i < length) {
                EventType eventType = eventTypeArrValues[i];
                AppMonitorDelegate.setStatisticsInterval(eventType, eventType.getForegroundStatisticsInterval());
                i++;
            }
            return;
        }
        EventType[] eventTypeArrValues2 = EventType.values();
        int length2 = eventTypeArrValues2.length;
        while (i < length2) {
            EventType eventType2 = eventTypeArrValues2[i];
            AppMonitorDelegate.setStatisticsInterval(eventType2, eventType2.getBackgroundStatisticsInterval());
            i++;
        }
        AppMonitorDelegate.triggerUpload();
    }
}
