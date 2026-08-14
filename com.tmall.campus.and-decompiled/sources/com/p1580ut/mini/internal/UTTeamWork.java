package com.p1580ut.mini.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.SpSetting;
import com.alibaba.analytics.utils.StringUtils;
import com.p1450ta.utdid2.device.UTDevice;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.exposure.ExposureUtils;
import com.p1580ut.mini.exposure.TrackerManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class UTTeamWork {
    private static final String TAG = "UTTeamWork";
    private static UTTeamWork s_instance;
    private List<H5JSCallback> callbacks = new ArrayList();

    public interface H5JSCallback {
        void onH5JSCall(Object obj, Map<String, String> map);
    }

    public void initialized() {
    }

    public static synchronized UTTeamWork getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new UTTeamWork();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s_instance;
    }

    public void turnOnRealTimeDebug(Map<String, String> map) {
        Logger.m1865d(TAG, "", map.entrySet().toArray());
        UTAnalytics.getInstance().turnOnRealTimeDebug(map);
    }

    public void turnOffRealTimeDebug() {
        Logger.m1866e();
        UTAnalytics.getInstance().turnOffRealTimeDebug();
    }

    public void dispatchLocalHits() {
        UTAnalytics.getInstance().dispatchLocalHits();
    }

    public void saveCacheDataToLocal() {
        UTAnalytics.getInstance().saveCacheDataToLocal();
    }

    public void setToAliyunOsPlatform() {
        UTAnalytics.getInstance().setToAliyunOsPlatform();
    }

    public void closeAuto1010Track() {
        ClientVariables.getInstance().set1010AutoTrackClose();
    }

    public String getUtsid() {
        Context context = ClientVariables.getInstance().getContext();
        if (context == null) {
            return null;
        }
        try {
            String value = AnalyticsMgr.getValue("session_timestamp");
            if (StringUtils.isEmpty(value)) {
                return null;
            }
            long j = Long.parseLong(value);
            String appKey = ClientVariables.getInstance().getAppKey();
            String utdid = UTDevice.getUtdid(context);
            if (!StringUtils.isEmpty(appKey) && !StringUtils.isEmpty(utdid)) {
                return utdid + "_" + appKey + "_" + j;
            }
        } catch (Exception e) {
            Logger.m1872w("", e, new Object[0]);
        }
        return null;
    }

    public void setStaticHostPort4Tnet(Context context, String str, int i) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w("UTAnalytics", "host or port is empty");
            return;
        }
        SpSetting.put(context, "utanalytics_static_tnet_host_port", str + SymbolExpUtil.SYMBOL_COLON + i);
    }

    public void clearStaticHostPort4Tnet(Context context) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
        } else {
            SpSetting.put(context, "utanalytics_static_tnet_host_port", null);
        }
    }

    public void setHostPort4Tnet(Context context, String str, int i) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w("UTAnalytics", "host or port is empty");
            return;
        }
        SpSetting.put(context, "utanalytics_tnet_host_port", str + SymbolExpUtil.SYMBOL_COLON + i);
    }

    public void clearHostPort4Tnet(Context context) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
        } else {
            SpSetting.put(context, "utanalytics_tnet_host_port", null);
        }
    }

    public void setHostPort4TnetIpv6(Context context, String str, int i) {
        if (context == null) {
            Log.w(TAG, "context is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "host or port is empty");
            return;
        }
        SpSetting.put(context, "utanalytics_tnet_host_port_ipv6", str + SymbolExpUtil.SYMBOL_COLON + i);
    }

    public void clearHostPort4TnetIpv6(Context context) {
        if (context == null) {
            Log.w(TAG, "context is null");
        } else {
            SpSetting.put(context, "utanalytics_tnet_host_port_ipv6", null);
        }
    }

    public void setHost4Https(Context context, String str) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
        } else if (TextUtils.isEmpty(str)) {
            Log.w("UTAnalytics", "host or port is empty");
        } else {
            SpSetting.put(context, "utanalytics_https_host", str);
        }
    }

    public void clearHost4Https(Context context) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
        } else {
            SpSetting.put(context, "utanalytics_https_host", null);
        }
    }

    public void setHostPort4Http(Context context, String str) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
        } else if (TextUtils.isEmpty(str)) {
            Log.w("UTAnalytics", "host  is empty");
        } else {
            SpSetting.put(context, "http_host", str);
        }
    }

    public void clearHostPort4Http(Context context) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
        } else {
            SpSetting.put(context, "http_host", null);
        }
    }

    public void setHost4TimeAdjustService(Context context, String str) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
        } else if (TextUtils.isEmpty(str)) {
            Log.w("UTAnalytics", "host is empty");
        } else {
            SpSetting.put(context, "time_adjust_host", str);
        }
    }

    public void clearHost4TimeAdjustService(Context context) {
        if (context == null) {
            Log.w("UTAnalytics", "context =null");
        } else {
            SpSetting.put(context, "time_adjust_host", null);
        }
    }

    public void registerExposureViewHandler(ExposureViewHandle exposureViewHandle) {
        TrackerManager.getInstance().registerExposureViewHandler(exposureViewHandle);
    }

    public void unRegisterExposureViewHandler(ExposureViewHandle exposureViewHandle) {
        TrackerManager.getInstance().unRegisterExposureViewHandler(exposureViewHandle);
    }

    public ExposureViewHandle getExposureViewHandler(Activity activity) {
        return TrackerManager.getInstance().getExposureViewHandle();
    }

    public void setExposureTagForWeex(View view) {
        ExposureUtils.setExposureForWeex(view);
    }

    public boolean startExpoTrack(Activity activity) {
        return TrackerManager.getInstance().addToTrack(activity);
    }

    public boolean stopExpoTrack(Activity activity) {
        return TrackerManager.getInstance().removeToTrack(activity);
    }

    public void setIgnoreTagForExposureView(View view) {
        ExposureUtils.setIgnoreTagForExposureView(view);
    }

    public void clearIgnoreTagForExposureView(View view) {
        ExposureUtils.clearIgnoreTagForExposureView(view);
    }

    public void setViewGroupTagForExposureView(View view) {
        ExposureUtils.setViewGroupTagForExposureView(view);
    }

    public void clearViewGroupTagForExposureView(View view) {
        ExposureUtils.clearViewGroupTagForExposureView(view);
    }

    public void registerH5JSCallback(H5JSCallback h5JSCallback) {
        if (h5JSCallback == null || this.callbacks.contains(h5JSCallback)) {
            return;
        }
        this.callbacks.add(h5JSCallback);
    }

    public void unRegisterH5JSCallback(H5JSCallback h5JSCallback) {
        if (h5JSCallback == null) {
            return;
        }
        this.callbacks.remove(h5JSCallback);
    }

    public void dispatchH5JSCall(Object obj, Map<String, String> map) {
        int size = this.callbacks.size();
        for (int i = 0; i < size; i++) {
            this.callbacks.get(i).onH5JSCall(obj, map);
        }
    }
}
