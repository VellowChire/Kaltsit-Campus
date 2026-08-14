package com.alibaba.analytics;

import android.app.Application;
import android.os.RemoteException;
import com.alibaba.analytics.IAnalytics;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.logbuilder.SessionTimeAndIndexMgr;
import com.alibaba.analytics.core.sync.UploadMgr;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.UTServerAppStatusTrigger;
import com.alibaba.appmonitor.delegate.AppMonitorDelegate;
import com.alibaba.appmonitor.delegate.TransactionDelegate;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.p1580ut.mini.UTAnalyticsDelegate;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AnalyticsImp extends IAnalytics.Stub {
    public static Application mApplication;

    @Override // com.alibaba.analytics.IAnalytics
    public String selfCheck(String str) throws RemoteException {
        return null;
    }

    public AnalyticsImp(Application application) {
        mApplication = application;
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void initUT() throws RemoteException {
        Logger.m1865d("AnalyticsImp", "initUT start..");
        Variables.getInstance().init(mApplication);
        Logger.m1865d("AnalyticsImp", "initUT end..");
    }

    public static Application getApplication() {
        return mApplication;
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void updateUserAccount(String str, String str2, String str3, String str4) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().updateUserAccount(str, str2, str3, str4);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setAppVersion(String str) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().setAppVersion(str);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setChannel(String str) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().setChannel(str);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void updateSessionProperties(Map map) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().updateSessionProperties(map);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setSessionProperties(Map map) throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().setSessionProperties(map);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void turnOnDebug() throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().turnOnDebug();
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void transferLog(Map map) throws RemoteException {
        Logger.m1870sd();
        try {
            if (!Variables.getInstance().isInit()) {
                Variables.getInstance().init(mApplication);
            }
            UTAnalyticsDelegate.getInstance().transferLog(map);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void dispatchLocalHits() throws RemoteException {
        try {
            UploadMgr.getInstance().dispatchHits();
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void saveCacheDataToLocal() throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().saveCacheDataToLocal();
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void init() throws RemoteException {
        try {
            initUT();
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void destroy() throws RemoteException {
        try {
            AppMonitorDelegate.destroy();
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void triggerUpload() throws RemoteException {
        try {
            AppMonitorDelegate.triggerUpload();
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setSampling(int i) throws RemoteException {
        try {
            AppMonitorDelegate.setSampling(i);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void enableLog(boolean z) throws RemoteException {
        try {
            AppMonitorDelegate.enableLog(z);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setStatisticsInterval2(int i, int i2) throws RemoteException {
        try {
            AppMonitorDelegate.setStatisticsInterval(getEventType(i), i2);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setRequestAuthInfo(boolean z, boolean z2, String str, String str2) throws RemoteException {
        try {
            AppMonitorDelegate.setRequestAuthInfo(z, z2, str, str2);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void turnOnRealTimeDebug(Map map) throws RemoteException {
        try {
            Variables.getInstance().turnOnRealTimeDebug(map);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void turnOffRealTimeDebug() throws RemoteException {
        try {
            Variables.getInstance().turnOffRealTimeDebug();
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void counter_setStatisticsInterval(int i) throws RemoteException {
        try {
            AppMonitorDelegate.Counter.setStatisticsInterval(i);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void counter_setSampling(int i) throws RemoteException {
        try {
            AppMonitorDelegate.Counter.setSampling(i);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public boolean counter_checkSampled(String str, String str2) throws RemoteException {
        try {
            return AppMonitorDelegate.Counter.checkSampled(str, str2);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
            return false;
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void counter_commit1(String str, String str2, double d) throws RemoteException {
        try {
            AppMonitorDelegate.Counter.commit(str, str2, d);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void counter_commit2(String str, String str2, String str3, double d) throws RemoteException {
        try {
            AppMonitorDelegate.Counter.commit(str, str2, str3, d);
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_setStatisticsInterval(int i) throws RemoteException {
        try {
            AppMonitorDelegate.Alarm.setStatisticsInterval(i);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_setSampling(int i) throws RemoteException {
        try {
            AppMonitorDelegate.Alarm.setSampling(i);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public boolean alarm_checkSampled(String str, String str2) throws RemoteException {
        try {
            return AppMonitorDelegate.Alarm.checkSampled(str, str2);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
            return false;
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_commitSuccess1(String str, String str2) throws RemoteException {
        try {
            AppMonitorDelegate.Alarm.commitSuccess(str, str2);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_commitSuccess2(String str, String str2, String str3) throws RemoteException {
        try {
            AppMonitorDelegate.Alarm.commitSuccess(str, str2, str3);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_commitFail1(String str, String str2, String str3, String str4) throws RemoteException {
        try {
            AppMonitorDelegate.Alarm.commitFail(str, str2, str3, str4);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void alarm_commitFail2(String str, String str2, String str3, String str4, String str5) throws RemoteException {
        try {
            AppMonitorDelegate.Alarm.commitFail(str, str2, str3, str4, str5);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void offlinecounter_setStatisticsInterval(int i) throws RemoteException {
        try {
            AppMonitorDelegate.OffLineCounter.setStatisticsInterval(i);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void offlinecounter_setSampling(int i) throws RemoteException {
        AppMonitorDelegate.OffLineCounter.setSampling(i);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public boolean offlinecounter_checkSampled(String str, String str2) throws RemoteException {
        return AppMonitorDelegate.OffLineCounter.checkSampled(str, str2);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void offlinecounter_commit(String str, String str2, double d) throws RemoteException {
        AppMonitorDelegate.OffLineCounter.commit(str, str2, d);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setStatisticsInterval1(int i) throws RemoteException {
        try {
            AppMonitorDelegate.setStatisticsInterval(i);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void register1(String str, String str2, MeasureSet measureSet) throws RemoteException {
        try {
            AppMonitorDelegate.register(str, str2, measureSet);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void register2(String str, String str2, MeasureSet measureSet, boolean z) throws RemoteException {
        try {
            AppMonitorDelegate.register(str, str2, measureSet, z);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void register3(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) throws RemoteException {
        try {
            AppMonitorDelegate.register(str, str2, measureSet, dimensionSet);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void register4(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z) throws RemoteException {
        try {
            AppMonitorDelegate.register(str, str2, measureSet, dimensionSet, z);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_begin(String str, String str2, String str3) throws RemoteException {
        try {
            AppMonitorDelegate.Stat.begin(str, str2, str3);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_end(String str, String str2, String str3) throws RemoteException {
        try {
            AppMonitorDelegate.Stat.end(str, str2, str3);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_setStatisticsInterval(int i) throws RemoteException {
        try {
            AppMonitorDelegate.Stat.setStatisticsInterval(i);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_setSampling(int i) throws RemoteException {
        try {
            AppMonitorDelegate.Stat.setSampling(i);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public boolean stat_checkSampled(String str, String str2) throws RemoteException {
        return AppMonitorDelegate.Stat.checkSampled(str, str2);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_commit1(String str, String str2, double d) throws RemoteException {
        try {
            AppMonitorDelegate.Stat.commit(str, str2, d);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_commit2(String str, String str2, DimensionValueSet dimensionValueSet, double d) throws RemoteException {
        try {
            AppMonitorDelegate.Stat.commit(str, str2, dimensionValueSet, d);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void stat_commit3(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) throws RemoteException {
        try {
            AppMonitorDelegate.Stat.commit(str, str2, dimensionValueSet, measureValueSet);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    public final EventType getEventType(int i) {
        return EventType.getEventType(i);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void transaction_begin(Transaction transaction, String str) throws RemoteException {
        try {
            TransactionDelegate.begin(transaction, str);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void transaction_end(Transaction transaction, String str) throws RemoteException {
        try {
            TransactionDelegate.end(transaction, str);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void updateMeasure(String str, String str2, String str3, double d, double d2, double d3) throws RemoteException {
        AppMonitorDelegate.updateMeasure(str, str2, str3, d, d2, d3);
    }

    @Override // com.alibaba.analytics.IAnalytics
    public String getValue(String str) throws RemoteException {
        try {
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
        if ("sw_plugin".equals(str)) {
            return SystemConfigMgr.getInstance().get(str);
        }
        if ("tpk_md5".equals(str)) {
            return Variables.getInstance().getTpkMD5();
        }
        if ("tpk_string".equals(str)) {
            return Variables.getInstance().getTPKString();
        }
        if ("session_timestamp".equals(str)) {
            return "" + SessionTimeAndIndexMgr.getInstance().getSessionTimestamp();
        }
        if ("autoExposure".equalsIgnoreCase(str)) {
            return SystemConfigMgr.getInstance().get(str);
        }
        return null;
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void setGlobalProperty(String str, String str2) throws RemoteException {
        try {
            AppMonitorDelegate.setGlobalProperty(str, str2);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void removeGlobalProperty(String str) throws RemoteException {
        try {
            AppMonitorDelegate.removeGlobalProperty(str);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void sessionTimeout() throws RemoteException {
        try {
            UTAnalyticsDelegate.getInstance().sessionTimeout();
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void onBackground() throws RemoteException {
        try {
            saveCacheDataToLocal();
            UTServerAppStatusTrigger.onBackground();
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void onForeground() throws RemoteException {
        try {
            UTServerAppStatusTrigger.onForeground();
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    @Override // com.alibaba.analytics.IAnalytics
    public void startMainProcess(long j) throws RemoteException {
        try {
            Logger.m1865d("AnalyticsImp", "startMainProcess", Long.valueOf(j));
            if (j == 0) {
                return;
            }
            long mainProcessTimestamp = Variables.getInstance().getMainProcessTimestamp();
            if (mainProcessTimestamp == 0) {
                Variables.getInstance().setMainProcessTimestamp(j);
            } else if (mainProcessTimestamp != j) {
                sessionTimeout();
                if (j - mainProcessTimestamp > 600000) {
                    Variables.getInstance().setMainProcessTimestamp(j);
                    setSessionProperties(new HashMap());
                }
            }
        } catch (VerifyError e) {
            Logger.m1867e(null, e, new Object[0]);
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }
}
