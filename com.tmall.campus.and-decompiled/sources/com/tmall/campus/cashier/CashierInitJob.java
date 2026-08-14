package com.tmall.campus.cashier;

import com.tmall.campus.logger.Logger;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;

/* JADX INFO: compiled from: CashierInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "cashier", priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/cashier/CashierInitJob;", "Ljava/lang/Runnable;", "()V", "run", "", "campus_cashier_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CashierInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Logger.d$default(Logger.INSTANCE, "CashierInitJob", "start", null, 4, null);
        CashierErrorMsg.INSTANCE.init();
    }
}
