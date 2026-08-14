package com.alibaba.android.ultron.trade.event;

import android.content.Intent;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AutoJumpOpenUrlResultSubscriber extends OpenUrlResultSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.OpenUrlResultSubscriber, com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        super.onHandleEvent(tradeEvent);
    }

    @Override // com.alibaba.android.ultron.trade.event.OpenUrlResultSubscriber
    public void handleH5Result(Intent intent, int i) {
        if (i != -1 || intent == null) {
            handleBackOperate();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", (Object) "H5AsyncRequest");
        writeDataBackToEvent(this.mLastIDMEvent, jSONObject);
        super.handleH5Result(intent, i);
    }

    public final void handleBackOperate() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", (Object) "H5Back");
        writeDataBackToEvent(this.mLastIDMEvent, jSONObject);
        this.mPresenter.getDataManager().respondToLinkage(this.mComponent);
    }
}
