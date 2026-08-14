package com.alibaba.android.ultron.trade.event;

import com.alibaba.android.ultron.trade.event.base.TradeEvent;

/* JADX INFO: loaded from: classes2.dex */
public class ClosePopupWindowSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        this.mPresenter.getViewManager().closePopupWindow(false);
    }
}
