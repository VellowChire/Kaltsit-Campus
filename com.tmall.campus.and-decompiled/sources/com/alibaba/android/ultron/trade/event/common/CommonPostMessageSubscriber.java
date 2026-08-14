package com.alibaba.android.ultron.trade.event.common;

import com.alibaba.android.ultron.trade.event.BaseSubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CommonPostMessageSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        JSONObject fields = getIDMEvent().getFields();
        if (fields == null) {
            return;
        }
        this.mPresenter.getViewManager().getViewEngine().getMessageManager().postMessage(fields.getString("target"), fields);
    }
}
