package com.alibaba.android.utils;

import android.text.TextUtils;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alibaba.android.halo.monitor.AlarmMonitor;
import com.alibaba.android.halo.monitor.bean.AlarmArg;
import com.alibaba.android.pay.ICashierAlarmMonitor;
import com.alibaba.android.pay.PayRequest;
import com.alibaba.android.pay.PayResultInfo;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.android.abilitykit.AKBaseAbility;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class CashierAlarmMonitor extends AlarmMonitor implements ICashierAlarmMonitor {
    @Override // com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskStart(PayRequest payRequest) {
        sendTrack("payment_start", payRequest);
        commit("performance", AlarmArg.build("finish-task", "", "commit", ""));
    }

    @Override // com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskSuccess(PayRequest payRequest, PayResultInfo payResultInfo) {
        sendTrack("payment_success", payRequest, payResultInfo.resultStatus);
        commit("performance", AlarmArg.build("finish-task", "", "success", ""));
    }

    @Override // com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskFailed(PayRequest payRequest, PayResultInfo payResultInfo) {
        sendTrack("payment_failure", payRequest, payResultInfo.resultStatus);
        commit("performance", AlarmArg.build("finish-task", "", AKBaseAbility.CALLBACK_FAILURE, payResultInfo.resultString));
    }

    @Override // com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskUNKOWN(PayRequest payRequest, PayResultInfo payResultInfo) {
        sendTrack("payment_unknown", payRequest, payResultInfo.resultStatus);
        commit("performance", AlarmArg.build("finish-task", "", AKBaseAbility.CALLBACK_FAILURE, payResultInfo.resultString));
    }

    @Override // com.alibaba.android.pay.ICashierAlarmMonitor
    public void commitFinishTaskCancel(PayRequest payRequest, PayResultInfo payResultInfo) {
        sendTrack("payment_cancel", payRequest, payResultInfo.resultStatus);
        commit("performance", AlarmArg.build("finish-task", "", EventBusEnum.ResultType.RESULT_CANCEL, payResultInfo.resultString));
    }

    public void sendTrack(String str, PayRequest payRequest) {
        sendTrack(str, payRequest, null);
    }

    public void sendTrack(String str, PayRequest payRequest, String str2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            map.put("code", str2);
        }
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("cp_rear_cashier", 2101, str, payRequest.getNextAction(), payRequest.getUserTrackParams(), map).build());
    }
}
