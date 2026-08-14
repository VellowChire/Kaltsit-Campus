package com.taobao.android.dinamicx.notification;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.IDXApmManager;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.event.DXControlEventCenter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes6.dex */
public class DXSignalProduce implements IDXApmManager.IDXApmEventListener {
    public static int PERIOD_TIME = 50;
    private int MAX_TRACKER_COUNT;
    CopyOnWriteArrayList<WeakReference<DXControlEventCenter>> controlEventCenter;
    private volatile ScheduledFuture<?> mScheduledTask;
    CopyOnWriteArrayList<WeakReference<DXNotificationCenter>> notificationCenter;
    CopyOnWriteArrayList<WeakReference<DXRemoteTemplateNotificationCenter>> remoteTemplateNotificationCenter;
    int trackerCount;

    public interface SignalReceiver {
        void onReceiver();
    }

    public static DXSignalProduce getInstance() {
        return DXSignalProduceHolder.INSTANCE;
    }

    @Override // com.taobao.android.dinamicx.IDXApmManager.IDXApmEventListener
    public void onEvent(int i) {
        if (i == 1) {
            stopProduce();
        } else if (i == 2) {
            restartProduce();
        }
    }

    public static final class DXSignalProduceHolder {
        private static final DXSignalProduce INSTANCE = new DXSignalProduce();

        private DXSignalProduceHolder() {
        }
    }

    private DXSignalProduce() {
        this.MAX_TRACKER_COUNT = 10;
        this.notificationCenter = new CopyOnWriteArrayList<>();
        this.controlEventCenter = new CopyOnWriteArrayList<>();
        this.remoteTemplateNotificationCenter = new CopyOnWriteArrayList<>();
        startProduce();
    }

    public void startProduce() {
        this.mScheduledTask = DXRunnableManager.scheduledExecutorService().scheduleAtFixedRate(new Runnable() { // from class: com.taobao.android.dinamicx.notification.DXSignalProduce.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DXSignalProduce.this.scheduleNotification();
                    DXSignalProduce.this.scheduleControlEvent();
                    DXSignalProduce.this.scheduleRemoteTemplateNotification();
                } catch (Throwable th) {
                    DXSignalProduce dXSignalProduce = DXSignalProduce.this;
                    if (dXSignalProduce.trackerCount < dXSignalProduce.MAX_TRACKER_COUNT) {
                        DXError dXError = new DXError("dinamicx");
                        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_SIGNAL, DXMonitorConstant.DX_MONITOR_SIGNAL_EXCETION_, DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH);
                        dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                        dXError.dxErrorInfoList.add(dXErrorInfo);
                        DXAppMonitor.trackerError(dXError);
                        DXSignalProduce.this.trackerCount++;
                    }
                }
            }
        }, 0L, PERIOD_TIME, TimeUnit.MILLISECONDS);
    }

    public void restartProduce() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.notification.DXSignalProduce.2
                @Override // java.lang.Runnable
                public void run() {
                    DXSignalProduce.this.restartProduce();
                }
            });
            return;
        }
        try {
            if (this.mScheduledTask == null || this.mScheduledTask.isDone()) {
                if (DinamicXEngine.isDebug()) {
                    DXLog.m78477e("DXSignalProduce", "restartProduce");
                }
                startProduce();
            }
        } catch (Exception e) {
            trackerSignalBackgroundStopError("restartProduce", e);
        }
    }

    public void stopProduce() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.notification.DXSignalProduce.3
                @Override // java.lang.Runnable
                public void run() {
                    DXSignalProduce.this.stopProduce();
                }
            });
            return;
        }
        try {
            if (this.mScheduledTask == null || this.mScheduledTask.isDone()) {
                return;
            }
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXSignalProduce", "stopProduce");
            }
            this.mScheduledTask.cancel(false);
            this.mScheduledTask = null;
        } catch (Exception e) {
            trackerSignalBackgroundStopError("stopProduce", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleControlEvent() {
        int i = 0;
        while (i < this.controlEventCenter.size()) {
            DXControlEventCenter dXControlEventCenter = this.controlEventCenter.get(i).get();
            if (dXControlEventCenter != null) {
                dXControlEventCenter.onReceiver();
                i++;
            } else {
                this.controlEventCenter.remove(i);
            }
        }
    }

    public void registerControlEventCenter(DXControlEventCenter dXControlEventCenter) {
        if (dXControlEventCenter != null) {
            this.controlEventCenter.add(new WeakReference<>(dXControlEventCenter));
        }
    }

    public void unregisterControlEventCenter(DXControlEventCenter dXControlEventCenter) {
        if (dXControlEventCenter == null) {
            return;
        }
        for (int i = 0; i < this.controlEventCenter.size(); i++) {
            if (this.controlEventCenter.get(i).get() == dXControlEventCenter) {
                this.controlEventCenter.remove(i);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNotification() {
        int i = 0;
        while (i < this.notificationCenter.size()) {
            DXNotificationCenter dXNotificationCenter = this.notificationCenter.get(i).get();
            if (dXNotificationCenter != null) {
                dXNotificationCenter.onReceiver();
                i++;
            } else {
                this.notificationCenter.remove(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleRemoteTemplateNotification() {
        int i = 0;
        while (i < this.remoteTemplateNotificationCenter.size()) {
            DXRemoteTemplateNotificationCenter dXRemoteTemplateNotificationCenter = this.remoteTemplateNotificationCenter.get(i).get();
            if (dXRemoteTemplateNotificationCenter != null) {
                dXRemoteTemplateNotificationCenter.onReceiver();
                i++;
            } else {
                this.remoteTemplateNotificationCenter.remove(i);
            }
        }
    }

    public void registerNotificationCenter(DXNotificationCenter dXNotificationCenter) {
        if (dXNotificationCenter != null) {
            this.notificationCenter.add(new WeakReference<>(dXNotificationCenter));
        }
    }

    public void unregisterNotificationCenter(DXNotificationCenter dXNotificationCenter) {
        if (dXNotificationCenter == null) {
            return;
        }
        for (int i = 0; i < this.notificationCenter.size(); i++) {
            if (this.notificationCenter.get(i).get() == dXNotificationCenter) {
                this.notificationCenter.remove(i);
                return;
            }
        }
    }

    public void registerRemoteTemplateNotificationCenter(DXRemoteTemplateNotificationCenter dXRemoteTemplateNotificationCenter) {
        if (dXRemoteTemplateNotificationCenter != null) {
            this.remoteTemplateNotificationCenter.add(new WeakReference<>(dXRemoteTemplateNotificationCenter));
        }
    }

    public void unregisterRemoteTemplateNotificationCenter(DXRemoteTemplateNotificationCenter dXRemoteTemplateNotificationCenter) {
        if (dXRemoteTemplateNotificationCenter == null) {
            return;
        }
        for (int i = 0; i < this.remoteTemplateNotificationCenter.size(); i++) {
            if (this.remoteTemplateNotificationCenter.get(i).get() == dXRemoteTemplateNotificationCenter) {
                this.remoteTemplateNotificationCenter.remove(i);
                return;
            }
        }
    }

    public void trackerSignalBackgroundStopError(@NonNull String str, @NonNull Exception exc) {
        DXError dXError = new DXError("dinamicx");
        dXError.dxErrorInfoList = new ArrayList();
        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_SIGNAL, DXMonitorConstant.DX_MONITOR_SIGNAL_EXCETION_, DXError.DX_ERROR_SIGNAL_BACKGROUND_STOP);
        dXErrorInfo.reason = str + ResponseProtocolType.COMMENT + DXExceptionUtil.getStackTrace(exc);
        dXError.dxErrorInfoList.add(dXErrorInfo);
        DXAppMonitor.trackerError(dXError);
    }
}
