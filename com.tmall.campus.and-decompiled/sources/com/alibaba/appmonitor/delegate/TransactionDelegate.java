package com.alibaba.appmonitor.delegate;

import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.appmonitor.event.EventRepo;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.sample.AMSamplingMgr;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;

/* JADX INFO: loaded from: classes2.dex */
public class TransactionDelegate {
    public static void begin(Transaction transaction, String str) {
        try {
            if (AppMonitorDelegate.sdkInit && transaction != null) {
                Logger.m1865d("TransactionDelegate", "statEvent begin. module: ", transaction.module, " monitorPoint: ", transaction.monitorPoint, " measureName: ", str);
                EventType eventType = EventType.STAT;
                if (eventType.isOpen()) {
                    if (!AppMonitorDelegate.isDebug() && !AMSamplingMgr.getInstance().checkSampled(eventType, transaction.module, transaction.monitorPoint)) {
                        return;
                    }
                    EventRepo.getRepo().beginStatEvent(transaction.transactionId, transaction.eventId, transaction.module, transaction.monitorPoint, str);
                    addElapseEventDimensionValue(transaction);
                }
            }
        } catch (Throwable th) {
            ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
        }
    }

    public static void addElapseEventDimensionValue(Transaction transaction) {
        if (transaction == null || transaction.dimensionValues == null) {
            return;
        }
        EventRepo.getRepo().commitElapseEventDimensionValue(transaction.transactionId, transaction.eventId, transaction.module, transaction.monitorPoint, DimensionValueSet.create().addValues(transaction.dimensionValues));
    }

    public static void end(Transaction transaction, String str) {
        try {
            if (AppMonitorDelegate.sdkInit && transaction != null) {
                Logger.m1865d("TransactionDelegate", "statEvent end. module: ", transaction.module, " monitorPoint: ", transaction.monitorPoint, " measureName: ", str);
                EventType eventType = EventType.STAT;
                if (eventType.isOpen()) {
                    if (!AppMonitorDelegate.isDebug() && !AMSamplingMgr.getInstance().checkSampled(eventType, transaction.module, transaction.monitorPoint)) {
                        return;
                    }
                    addElapseEventDimensionValue(transaction);
                    EventRepo.getRepo().endStatEvent(transaction.transactionId, str, false);
                }
            }
        } catch (Throwable th) {
            ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, th);
        }
    }
}
