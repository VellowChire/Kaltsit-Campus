package com.taobao.android.dinamicx.notification;

import com.taobao.android.dinamicx.notification.DXSignalProduce;
import com.taobao.android.dinamicx.template.download.DXDownloadResult;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXRemoteTemplateNotificationCenter implements DXSignalProduce.SignalReceiver {
    List<DXTemplateItem> failedTemplateItems;
    List<DXTemplateItem> finishedTemplateItems;
    IDXNotificationListener listener;
    int periodCount;
    int receiverCount;
    List<DXTemplateUpdateRequest> templateUpdateRequestList;
    Map<String, List<DXTemplateUpdateRequest>> updateRequestMap;
    boolean hasRegiserToSignalProduce = false;
    int periodTime = 500;
    List<IDXNotificationListener> extraNotificationListeners = new ArrayList();

    public DXRemoteTemplateNotificationCenter() {
        int i = this.periodTime;
        int i2 = DXSignalProduce.PERIOD_TIME;
        this.periodCount = (i < i2 ? i2 : i) / i2;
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
            DXSignalProduce.getInstance().registerRemoteTemplateNotificationCenter(this);
            this.hasRegiserToSignalProduce = true;
        }
    }

    public void unRegisterNotificationListener(IDXNotificationListener iDXNotificationListener) {
        if (this.hasRegiserToSignalProduce) {
            if (iDXNotificationListener != null) {
                this.listener = null;
            }
            DXSignalProduce.getInstance().unregisterRemoteTemplateNotificationCenter(this);
            this.hasRegiserToSignalProduce = false;
        }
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
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.notification.DXRemoteTemplateNotificationCenter.1
                @Override // java.lang.Runnable
                public void run() {
                    IDXNotificationListener iDXNotificationListener = DXRemoteTemplateNotificationCenter.this.listener;
                    if (iDXNotificationListener != null) {
                        iDXNotificationListener.onNotificationListener(dXNotificationResult);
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
