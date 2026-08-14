package com.alibaba.android.events;

import com.alibaba.android.core.CashierDataManager;
import com.alibaba.android.core.CashierPresenter;
import com.alibaba.android.status.AggrementCallback;
import com.alibaba.android.ultron.trade.event.BaseSubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.utils.TrackerUtils;
import com.taobao.android.dinamicx.widget.viewpager.tab.DXTabItemWidgetNode;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class SubmitSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        CashierPresenter cashierPresenter = (CashierPresenter) this.mPresenter;
        try {
            if (this.mComponent.getFields().getBoolean("needAgreementPaymentRemind").booleanValue() && cashierPresenter.getStatusManager().needRemind()) {
                cashierPresenter.getStatusManager().showAggrementPayConfirm(new AggrementCallback() { // from class: com.alibaba.android.events.SubmitSubscriber.1
                    @Override // com.alibaba.android.status.AggrementCallback
                    public void cancel() {
                    }

                    @Override // com.alibaba.android.status.AggrementCallback
                    public void submit() {
                        SubmitSubscriber.this.doSubmit();
                    }
                });
                return;
            }
        } catch (Exception unused) {
        }
        doSubmit();
    }

    public final void doSubmit() {
        ((CashierDataManager) this.mPresenter.getDataManager()).submit();
        HashMap map = new HashMap();
        boolean zBooleanValue = false;
        for (IDMComponent iDMComponent : this.mPresenter.getDataManager().getDataContext().getComponents()) {
            if (iDMComponent.getType().contains("aggrementpay")) {
                zBooleanValue = iDMComponent.getFields().getBoolean(DXTabItemWidgetNode.TYPE_SELECTED).booleanValue();
            }
        }
        map.put("autoPay_sel", String.valueOf(zBooleanValue));
        TrackerUtils.sendTracker(this.mPresenter, this.mComponent, map);
    }
}
