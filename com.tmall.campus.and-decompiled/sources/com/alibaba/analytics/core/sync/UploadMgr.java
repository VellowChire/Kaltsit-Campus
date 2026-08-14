package com.alibaba.analytics.core.sync;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.DisableUtDebugConfigListener;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.store.ILogChangeListener;
import com.alibaba.analytics.core.store.LogStoreMgr;
import com.alibaba.analytics.core.sync.UploadLog;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.analytics.utils.UTServerAppStatusTrigger;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public class UploadMgr implements UTServerAppStatusTrigger.UTServerAppStatusChangeCallback {
    public static UploadMgr mInstance = new UploadMgr();
    public ILogChangeListener mListener;
    public ScheduledFuture mUploadFuture;
    public long mCurrentUploadInterval = 30000;
    public UploadMode mCurrentMode = null;
    public UploadTask mUploadTaskTask = new UploadTask();
    public UploadLog.NetworkStatus mAllowedNetworkStatus = UploadLog.NetworkStatus.ALL;
    public boolean mIsAppOnBackground = false;
    public final Object mInsertLockObj = new Object();
    public boolean mIsMainProcessDead = false;
    public long mIsMainProcessDeadCheckTime = 0;

    public UploadMgr() {
        UTServerAppStatusTrigger.registerCallback(this);
    }

    public static UploadMgr getInstance() {
        return mInstance;
    }

    public synchronized void init(Context context) {
        boolean z = !AppInfoUtil.isAppOnForeground(context);
        this.mIsAppOnBackground = z;
        Logger.m1865d("UploadMgr", "init mIsAppOnBackground", Boolean.valueOf(z));
        start();
    }

    public synchronized void start() {
        try {
            Logger.m1870sd();
            readLocalConfig();
            UploadQueueMgr.getInstance().start();
            UploadLogFromCache.getInstance().setAllowedNetworkStatus(this.mAllowedNetworkStatus);
            UploadLogFromCache.getInstance().setIUploadExcuted(new IUploadExcuted() { // from class: com.alibaba.analytics.core.sync.UploadMgr.1
                @Override // com.alibaba.analytics.core.sync.IUploadExcuted
                public void onUploadExcuted(long j) {
                    UploadLogFromCache.getInstance().setAllowedNetworkStatus(UploadMgr.this.mAllowedNetworkStatus);
                }
            });
            if (this.mCurrentMode == null) {
                this.mCurrentMode = UploadMode.INTERVAL;
            }
            ScheduledFuture scheduledFuture = this.mUploadFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            start(this.mCurrentMode);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void readLocalConfig() {
        String string = AppInfoUtil.getString(Variables.getInstance().getContext(), "UTANALYTICS_UPLOAD_ALLOWED_NETWORK_STATUS");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        if ("ALL".equalsIgnoreCase(string)) {
            this.mAllowedNetworkStatus = UploadLog.NetworkStatus.ALL;
            return;
        }
        if ("2G".equalsIgnoreCase(string)) {
            this.mAllowedNetworkStatus = UploadLog.NetworkStatus.TWO_GENERATION;
            return;
        }
        if ("3G".equalsIgnoreCase(string)) {
            this.mAllowedNetworkStatus = UploadLog.NetworkStatus.THRID_GENERATION;
        } else if ("4G".equalsIgnoreCase(string)) {
            this.mAllowedNetworkStatus = UploadLog.NetworkStatus.FOUR_GENERATION;
        } else if ("WIFI".equalsIgnoreCase(string)) {
            this.mAllowedNetworkStatus = UploadLog.NetworkStatus.WIFI;
        }
    }

    public void setMode(UploadMode uploadMode) {
        if (uploadMode == null || this.mCurrentMode == uploadMode) {
            return;
        }
        this.mCurrentMode = uploadMode;
        start();
    }

    /* JADX INFO: renamed from: com.alibaba.analytics.core.sync.UploadMgr$4 */
    public static /* synthetic */ class C32174 {
        public static final /* synthetic */ int[] $SwitchMap$com$alibaba$analytics$core$sync$UploadMode;

        static {
            int[] iArr = new int[UploadMode.values().length];
            $SwitchMap$com$alibaba$analytics$core$sync$UploadMode = iArr;
            try {
                iArr[UploadMode.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public final synchronized void start(UploadMode uploadMode) {
        try {
            Logger.m1865d("startMode", Constants.KEY_MODE, uploadMode);
            if (C32174.$SwitchMap$com$alibaba$analytics$core$sync$UploadMode[uploadMode.ordinal()] == 1) {
                startRealTimeMode();
            } else {
                startIntervalMode();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void startRealTimeMode() {
        if (this.mListener != null) {
            LogStoreMgr.getInstance().unRegisterChangeListener(this.mListener);
        }
        this.mListener = new ILogChangeListener() { // from class: com.alibaba.analytics.core.sync.UploadMgr.2
            @Override // com.alibaba.analytics.core.store.ILogChangeListener
            public void onDelete(long j, long j2) {
            }

            @Override // com.alibaba.analytics.core.store.ILogChangeListener
            public void onInsert(long j, long j2) {
                if (DisableUtDebugConfigListener.isDisable()) {
                    synchronized (UploadMgr.this.mInsertLockObj) {
                        if (UploadMgr.this.mListener != null) {
                            LogStoreMgr.getInstance().unRegisterChangeListener(UploadMgr.this.mListener);
                        }
                        try {
                            Variables.getInstance().turnOffRealTimeDebug();
                        } catch (Throwable th) {
                            Logger.m1867e(null, th, new Object[0]);
                        }
                    }
                    return;
                }
                Logger.m1865d("RealTimeMode", MUSMonitor.MODULE_MEASURE_KEY_COUNT, Long.valueOf(j), "dbSize", Long.valueOf(j2));
                if (j <= 0 || j2 <= 0 || UploadMode.REALTIME != UploadMgr.this.mCurrentMode) {
                    return;
                }
                UploadMgr.this.mUploadFuture = TaskExecutor.getInstance().schedule(null, UploadMgr.this.mUploadTaskTask, 0L);
            }
        };
        LogStoreMgr.getInstance().registerLogChangeListener(this.mListener);
    }

    public final void startIntervalMode() {
        Logger.m1865d("UploadMgr", "startIntervalMode CurrentUploadInterval", Long.valueOf(this.mCurrentUploadInterval));
        UploadLogFromDB.getInstance().setIUploadExcuted(new IUploadExcuted() { // from class: com.alibaba.analytics.core.sync.UploadMgr.3
            @Override // com.alibaba.analytics.core.sync.IUploadExcuted
            public void onUploadExcuted(long j) {
                UploadMgr uploadMgr = UploadMgr.this;
                uploadMgr.mCurrentUploadInterval = uploadMgr.calNextInterval();
                Logger.m1865d("UploadMgr", "CurrentUploadInterval", Long.valueOf(UploadMgr.this.mCurrentUploadInterval));
                UploadLogFromDB.getInstance().setAllowedNetworkStatus(UploadMgr.this.mAllowedNetworkStatus);
                UploadMgr.this.mUploadFuture = TaskExecutor.getInstance().schedule(UploadMgr.this.mUploadFuture, UploadMgr.this.mUploadTaskTask, UploadMgr.this.mCurrentUploadInterval);
            }
        });
        this.mUploadFuture = TaskExecutor.getInstance().schedule(this.mUploadFuture, this.mUploadTaskTask, C3774b.f5560a);
    }

    public final long calNextInterval() {
        if (this.mIsAppOnBackground) {
            return isMainProcessDeadExtend() ? getBgInterval2() : getBgInterval();
        }
        this.mIsMainProcessDead = false;
        long fuInterval = getFuInterval();
        if (fuInterval == 0) {
            return 30000L;
        }
        return fuInterval;
    }

    public final boolean isMainProcessDeadExtend() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.mIsMainProcessDeadCheckTime > 60000) {
            this.mIsMainProcessDeadCheckTime = jElapsedRealtime;
            boolean zIsMainProcessDead = AppInfoUtil.isMainProcessDead(Variables.getInstance().getContext());
            this.mIsMainProcessDead = zIsMainProcessDead;
            Logger.m1865d("UploadMgr", "isMainProcessDeadExtend", Boolean.valueOf(zIsMainProcessDead));
        } else {
            Logger.m1865d("UploadMgr", "time limit. isMainProcessDeadExtend", Boolean.valueOf(this.mIsMainProcessDead));
        }
        return this.mIsMainProcessDead;
    }

    public final long getFuInterval() {
        long j = SystemConfigMgr.getInstance().getInt("fu") * 1000;
        if (j <= 0) {
            return 30000L;
        }
        return j;
    }

    public final long getBgInterval() {
        long j = SystemConfigMgr.getInstance().getInt("bu") * 1000;
        if (j <= 0) {
            return 300000L;
        }
        return j;
    }

    public final long getBgInterval2() {
        long j = SystemConfigMgr.getInstance().getInt("bu2") * 1000;
        if (j <= 0) {
            return 600000L;
        }
        return j;
    }

    @Override // com.alibaba.analytics.utils.UTServerAppStatusTrigger.UTServerAppStatusChangeCallback
    public void onBackground() {
        Logger.m1865d("UploadMgr", "onBackground", Boolean.TRUE);
        dispatchHits();
        if (UploadMode.INTERVAL == this.mCurrentMode) {
            this.mIsAppOnBackground = true;
            long jCalNextInterval = calNextInterval();
            if (this.mCurrentUploadInterval != jCalNextInterval) {
                this.mCurrentUploadInterval = jCalNextInterval;
                start();
            }
        }
    }

    @Override // com.alibaba.analytics.utils.UTServerAppStatusTrigger.UTServerAppStatusChangeCallback
    public void onForeground() {
        Logger.m1865d("UploadMgr", "onForeground", Boolean.TRUE);
        dispatchHits();
        if (UploadMode.INTERVAL == this.mCurrentMode) {
            this.mIsAppOnBackground = false;
            long jCalNextInterval = calNextInterval();
            if (this.mCurrentUploadInterval != jCalNextInterval) {
                this.mCurrentUploadInterval = jCalNextInterval;
                start();
            }
        }
    }

    public void dispatchHits() {
        Logger.m1863d();
        TaskExecutor.getInstance().submit(this.mUploadTaskTask);
    }
}
