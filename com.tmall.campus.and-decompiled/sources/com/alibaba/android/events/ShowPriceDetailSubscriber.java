package com.alibaba.android.events;

import com.alibaba.android.ultron.trade.event.BaseSubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ShowPriceDetailSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        ArrayList arrayList = new ArrayList();
        boolean zBooleanValue = this.mComponent.getFields().getBoolean("hiddenPromotionList").booleanValue();
        JSONObject fields = this.mComponent.getFields();
        StringBuilder sb = new StringBuilder();
        sb.append(!zBooleanValue);
        sb.append("");
        fields.put("hiddenPromotionList", (Object) sb.toString());
        arrayList.add(this.mComponent);
        this.mPresenter.getViewManager().getViewEngine().refreshComponents(arrayList);
    }
}
