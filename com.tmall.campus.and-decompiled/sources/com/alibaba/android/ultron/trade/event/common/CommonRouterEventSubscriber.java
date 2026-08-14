package com.alibaba.android.ultron.trade.event.common;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.BaseSubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.base.TradeEventHandler;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.datamodel.IDMContext;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CommonRouterEventSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        IDMContext dataContext;
        IDMComponent componentByName;
        List<IDMEvent> list;
        JSONObject fields = getIDMEvent().getFields();
        if (fields == null) {
            return;
        }
        String string = fields.getString("eventKey");
        String string2 = fields.getString("target");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || (dataContext = this.mPresenter.getDataContext()) == null || (componentByName = dataContext.getComponentByName(string2)) == null || componentByName.getEventMap() == null || (list = componentByName.getEventMap().get(string)) == null) {
            return;
        }
        for (IDMEvent iDMEvent : list) {
            TradeEventHandler tradeEventHandler = this.mPresenter.getTradeEventHandler();
            TradeEvent tradeEventBuildTradeEvent = tradeEventHandler.buildTradeEvent();
            tradeEventBuildTradeEvent.setEventType(iDMEvent.getType());
            tradeEventBuildTradeEvent.setComponent(componentByName);
            tradeEventBuildTradeEvent.setEventParams(iDMEvent);
            tradeEventBuildTradeEvent.setExtraData("isFromRouterEvent", Boolean.TRUE);
            tradeEventHandler.dispatchEvent(tradeEventBuildTradeEvent);
        }
    }
}
