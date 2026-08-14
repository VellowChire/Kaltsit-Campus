package com.taobao.android.dinamicx.notification;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.notification.DXSignalProduce;
import com.taobao.android.dinamicx.template.download.DXDownloadResult;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXNotificationCenter implements DXSignalProduce.SignalReceiver {
    List<DXTemplateItem> failedTemplateItems;
    List<DXTemplateItem> finishedTemplateItems;
    IDXNotificationListener listener;
    int periodCount;
    int periodTime;
    int receiverCount;
    List<DXTemplateUpdateRequest> templateUpdateRequestList;
    Map<String, List<DXTemplateUpdateRequest>> updateRequestMap;
    boolean hasRegiserToSignalProduce = false;
    List<IDXNotificationListener> extraNotificationListeners = new ArrayList();

    public DXNotificationCenter(@NonNull DXEngineConfig dXEngineConfig) {
        int periodTime = dXEngineConfig.getPeriodTime();
        this.periodTime = periodTime;
        int i = DXSignalProduce.PERIOD_TIME;
        this.periodCount = (periodTime < i ? i : periodTime) / i;
        this.finishedTemplateItems = new ArrayList();
        this.failedTemplateItems = new ArrayList();
        this.templateUpdateRequestList = new ArrayList();
    }

    public void registerNotificationListener(IDXNotificationListener iDXNotificationListener) {
        if (iDXNotificationListener != null) {
            this.listener = iDXNotificationListener;
            if (this.hasRegiserToSignalProduce) {
                return;
            }
            DXSignalProduce.getInstance().registerNotificationCenter(this);
            this.hasRegiserToSignalProduce = true;
        }
    }

    public void unRegisterNotificationListener(IDXNotificationListener iDXNotificationListener) {
        if (this.hasRegiserToSignalProduce) {
            if (iDXNotificationListener != null) {
                this.listener = null;
            }
            DXSignalProduce.getInstance().unregisterNotificationCenter(this);
            this.hasRegiserToSignalProduce = false;
        }
    }

    public void addExtraNotificationListener(IDXNotificationListener iDXNotificationListener) {
        if (iDXNotificationListener == null || this.extraNotificationListeners.contains(iDXNotificationListener)) {
            return;
        }
        this.extraNotificationListeners.add(iDXNotificationListener);
    }

    public void removeExtraNotificationListener(IDXNotificationListener iDXNotificationListener) {
        if (iDXNotificationListener == null || !this.extraNotificationListeners.contains(iDXNotificationListener)) {
            return;
        }
        this.extraNotificationListeners.remove(iDXNotificationListener);
    }

    public synchronized void clear() {
        this.finishedTemplateItems = new ArrayList();
        this.failedTemplateItems = new ArrayList();
        this.templateUpdateRequestList = new ArrayList();
    }

    public synchronized void sendNotification() {
        if (needSendNotification()) {
            final DXNotificationResult dXNotificationResult = new DXNotificationResult(this.finishedTemplateItems, this.failedTemplateItems, this.templateUpdateRequestList);
            clear();
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.notification.DXNotificationCenter.1
                @Override // java.lang.Runnable
                public void run() {
                    IDXNotificationListener iDXNotificationListener = DXNotificationCenter.this.listener;
                    if (iDXNotificationListener != null) {
                        iDXNotificationListener.onNotificationListener(dXNotificationResult);
                        try {
                            List<IDXNotificationListener> list = DXNotificationCenter.this.extraNotificationListeners;
                            if (list == null || list.size() <= 0) {
                                return;
                            }
                            for (int i = 0; i < DXNotificationCenter.this.extraNotificationListeners.size(); i++) {
                                DXNotificationCenter.this.extraNotificationListeners.get(i).onNotificationListener(dXNotificationResult);
                            }
                        } catch (Throwable th) {
                            DXExceptionUtil.printStack(th);
                            DXAppMonitor.trackerError("DinamicX", null, DXMonitorConstant.DX_MONITOR_SIGNAL, DXMonitorConstant.DX_MONITOR_SIGNAL_EXCETION_, DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH_2, DXExceptionUtil.getStackTrace(th));
                        }
                    }
                }
            });
        }
    }

    private boolean needSendNotification() {
        return this.finishedTemplateItems.size() > 0 || this.failedTemplateItems.size() > 0 || this.templateUpdateRequestList.size() > 0;
    }

    public synchronized void postNotification(DXTemplateUpdateRequest dXTemplateUpdateRequest) {
        if (dXTemplateUpdateRequest != null) {
            if (dXTemplateUpdateRequest.item != null) {
                addRequest(dXTemplateUpdateRequest);
            }
        }
    }

    public synchronized void postNotification(DXDownloadResult dXDownloadResult) {
        if (dXDownloadResult == null) {
            return;
        }
        try {
            if (dXDownloadResult.isSuccess() && dXDownloadResult.getItem() != null) {
                this.finishedTemplateItems.add(dXDownloadResult.getItem());
            } else if (dXDownloadResult.getItem() != null) {
                this.failedTemplateItems.add(dXDownloadResult.getItem());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void postNotification(List<DXTemplateItem> list, List<DXTemplateItem> list2) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.finishedTemplateItems.addAll(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list2 != null && list2.size() > 0) {
            this.failedTemplateItems.addAll(list2);
        }
    }

    private void addRequest(DXTemplateUpdateRequest dXTemplateUpdateRequest) {
        if (dXTemplateUpdateRequest == null || dXTemplateUpdateRequest.item == null) {
            return;
        }
        this.templateUpdateRequestList.add(dXTemplateUpdateRequest);
    }

    @Override // com.taobao.android.dinamicx.notification.DXSignalProduce.SignalReceiver
    public void onReceiver() {
        if (this.listener != null && this.receiverCount == this.periodCount) {
            sendNotification();
            this.receiverCount = 0;
        } else {
            this.receiverCount++;
        }
    }

    public IDXNotificationListener getListener() {
        return this.listener;
    }
}
