package com.p1580ut.mini;

import android.app.Application;
import android.os.RemoteException;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.logbuilder.SessionTimeAndIndexMgr;
import com.alibaba.analytics.core.store.LogStoreMgr;
import com.alibaba.analytics.utils.Logger;
import com.p1580ut.mini.core.UTLogTransferMain;
import com.p1580ut.mini.internal.UTTeamWork;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class UTAnalyticsDelegate {
    private static UTAnalyticsDelegate s_instance;
    private Application mApplication;
    private UTTracker mDefaultTracker;
    private Map<String, UTTracker> mTrackerMap = new HashMap();

    public static synchronized UTAnalyticsDelegate getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new UTAnalyticsDelegate();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s_instance;
    }

    private UTAnalyticsDelegate() {
    }

    public void initUT(Application application) {
        this.mApplication = application;
        UTTeamWork.getInstance().initialized();
    }

    public void setAppVersion(String str) {
        Variables.getInstance().setAppVersion(str);
    }

    public void setChannel(String str) {
        Logger.m1865d((String) null, "channel", str);
        Variables.getInstance().setChannel(str);
    }

    public void turnOnDebug() {
        Variables.getInstance().turnOnDebug();
    }

    @Deprecated
    public void updateUserAccount(String str, String str2, String str3) {
        Variables.getInstance().updateUserAccount(str, str2, str3);
    }

    public void updateUserAccount(String str, String str2, String str3, String str4) {
        Variables.getInstance().updateUserAccount(str, str2, str3, str4);
    }

    public void updateSessionProperties(Map map) {
        Map<String, String> sessionProperties = Variables.getInstance().getSessionProperties();
        HashMap map2 = new HashMap();
        if (sessionProperties != null) {
            map2.putAll(sessionProperties);
        }
        if (map != null) {
            map2.putAll(map);
        }
        Variables.getInstance().setSessionProperties(map2);
    }

    public void transferLog(Map<String, String> map) {
        UTLogTransferMain.getInstance().transferLog(map);
    }

    public void turnOnRealTimeDebug(Map map) throws RemoteException {
        Variables.getInstance().turnOnRealTimeDebug(map);
    }

    public void turnOffRealTimeDebug() throws RemoteException {
        Variables.getInstance().turnOffRealTimeDebug();
    }

    public void saveCacheDataToLocal() throws RemoteException {
        LogStoreMgr.getInstance().store();
    }

    public void setSessionProperties(Map map) {
        Variables.getInstance().setSessionProperties(map);
    }

    public void sessionTimeout() {
        SessionTimeAndIndexMgr.getInstance().sessionTimeout();
    }
}
