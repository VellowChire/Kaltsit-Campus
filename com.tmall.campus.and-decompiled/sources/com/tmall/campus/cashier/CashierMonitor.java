package com.tmall.campus.cashier;

import com.alibaba.android.pay.PayRequest;
import com.alibaba.android.pay.PayResultInfo;
import com.alibaba.android.utils.CashierAlarmMonitor;
import com.tmall.campus.logger.Logger;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CashierMonitor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/cashier/CashierMonitor;", "Lcom/alibaba/android/utils/CashierAlarmMonitor;", "()V", "commitFinishTaskCancel", "", "payRequest", "Lcom/alibaba/android/pay/PayRequest;", "resultInfo", "Lcom/alibaba/android/pay/PayResultInfo;", "commitFinishTaskFailed", "commitFinishTaskStart", "commitFinishTaskSuccess", "Companion", "campus_cashier_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CashierMonitor extends CashierAlarmMonitor {
    @Override // com.alibaba.android.utils.CashierAlarmMonitor, com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskStart(@Nullable PayRequest payRequest) {
        Logger.d$default(Logger.INSTANCE, "CashierMonitor", "commitFinishTaskStart", null, 4, null);
    }

    @Override // com.alibaba.android.utils.CashierAlarmMonitor, com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskSuccess(@Nullable PayRequest payRequest, @Nullable PayResultInfo resultInfo) {
        Logger.d$default(Logger.INSTANCE, "CashierMonitor", "commitFinishTaskSuccess", null, 4, null);
    }

    @Override // com.alibaba.android.utils.CashierAlarmMonitor, com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskFailed(@Nullable PayRequest payRequest, @Nullable PayResultInfo resultInfo) {
        Logger.d$default(Logger.INSTANCE, "CashierMonitor", "commitFinishTaskFailed", null, 4, null);
    }

    @Override // com.alibaba.android.utils.CashierAlarmMonitor, com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskCancel(@Nullable PayRequest payRequest, @Nullable PayResultInfo resultInfo) {
        Logger.d$default(Logger.INSTANCE, "CashierMonitor", "commitFinishTaskCancel", null, 4, null);
    }
}
