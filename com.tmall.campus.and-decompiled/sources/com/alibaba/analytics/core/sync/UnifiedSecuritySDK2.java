package com.alibaba.analytics.core.sync;

import android.content.Context;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.device.Device;
import com.alibaba.analytics.core.device.DeviceInfo;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack.UserTrackUFWrapper;
import com.p1580ut.device.UTDevice;
import com.p1580ut.mini.extend.UTExtendSwitch;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes2.dex */
public class UnifiedSecuritySDK2 {
    public static volatile UnifiedSecuritySDK2 mInstance;
    public boolean mInitSecurityCheck = false;
    public boolean mInitSecuritySuccess = false;

    public static UnifiedSecuritySDK2 getInstance() {
        UnifiedSecuritySDK2 unifiedSecuritySDK2;
        if (mInstance == null) {
            synchronized (UnifiedSecuritySDK2.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UnifiedSecuritySDK2();
                    }
                    unifiedSecuritySDK2 = mInstance;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return unifiedSecuritySDK2;
        }
        return mInstance;
    }

    public synchronized void initSecurity(Context context) {
        if (UTExtendSwitch.bXmodule) {
            if (this.mInitSecurityCheck) {
                return;
            }
            Logger.m1865d("UnifiedSecuritySDK2", "initSecurity begin");
            try {
                String appkey = Variables.getInstance().getAppkey();
                if (appkey == null || appkey.isEmpty()) {
                    appkey = ClientVariables.getInstance().getAppKey();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                UserTrackUFWrapper.init(context, appkey);
                Logger.m1865d("UnifiedSecuritySDK2", "init cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                this.mInitSecuritySuccess = true;
            } catch (Throwable th) {
                this.mInitSecuritySuccess = false;
                Logger.m1867e("UnifiedSecuritySDK2", th, "initSecurity Throwable");
            }
            Logger.m1865d("UnifiedSecuritySDK2", "initSecurity End");
            this.mInitSecurityCheck = true;
        }
    }

    public synchronized HashMap<String, String> getSecurityFactorsImpl() {
        HashMap<String, String> uFWrapper;
        if (!this.mInitSecuritySuccess) {
            return null;
        }
        HashMap<String, String> mapInitUTFactors = initUTFactors();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                uFWrapper = UserTrackUFWrapper.getUFWrapper();
            } catch (Throwable th) {
                Logger.m1867e("UnifiedSecuritySDK2", th, "getSecurityFactorsImpl");
                uFWrapper = null;
            }
            if (uFWrapper != null && !uFWrapper.isEmpty()) {
                checkSecurityFactors(uFWrapper);
                uFWrapper.putAll(mapInitUTFactors);
                Logger.m1865d("UnifiedSecuritySDK2", "getSecurityFactorsImpl cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                Logger.m1864d("UnifiedSecuritySDK2", uFWrapper);
                return uFWrapper;
            }
            return null;
        } catch (Throwable th2) {
            Logger.m1867e("UnifiedSecuritySDK2", th2, "getSecurityFactorsImpl Throwable");
            return null;
        }
    }

    public final void checkSecurityFactors(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            map = new HashMap<>();
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (key == null || key.isEmpty() || !key.startsWith("x-")) {
                it.remove();
            }
        }
    }

    public final HashMap<String, String> initUTFactors() {
        DeviceInfo device;
        HashMap<String, String> map = new HashMap<>();
        String appkey = Variables.getInstance().getAppkey();
        if (appkey == null || appkey.isEmpty()) {
            appkey = ClientVariables.getInstance().getAppKey();
        }
        map.put(HttpHeaderConstant.X_APPKEY, appkey);
        String appVersion = Variables.getInstance().getAppVersion();
        if ((appVersion == null || appVersion.isEmpty()) && (device = Device.getDevice(Variables.getInstance().getContext())) != null) {
            appVersion = device.getAppVersion();
        }
        map.put(HttpHeaderConstant.X_APP_VER, appVersion);
        map.put(HttpHeaderConstant.X_UTDID, UTDevice.getUtdid(Variables.getInstance().getContext()));
        map.put(HttpHeaderConstant.X_UID, Variables.getInstance().getUserid());
        map.put(HttpHeaderConstant.X_PV, "1");
        map.put(HttpHeaderConstant.X_TTID, Variables.getInstance().getChannel());
        return map;
    }
}
