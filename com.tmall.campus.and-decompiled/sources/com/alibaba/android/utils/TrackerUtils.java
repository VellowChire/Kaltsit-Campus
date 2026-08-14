package com.alibaba.android.utils;

import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.presenter.IPresenter;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMEvent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_ability.WXUserTrackModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TrackerUtils {
    public static void sendTracker(IPresenter iPresenter, IDMComponent iDMComponent) {
        sendTracker(iPresenter, iDMComponent, new HashMap(), WXUserTrackModule.NAME);
    }

    public static void sendTracker(IPresenter iPresenter, IDMComponent iDMComponent, HashMap<String, String> map) {
        sendTracker(iPresenter, iDMComponent, map, WXUserTrackModule.NAME);
    }

    public static void sendTracker(IPresenter iPresenter, IDMComponent iDMComponent, HashMap<String, String> map, String str) {
        TradeEvent tradeEventBuildTradeEvent = iPresenter.getTradeEventHandler().buildTradeEvent();
        if (iDMComponent.getEvents().containsKey(str)) {
            JSONObject jSONObject = iDMComponent.getEvents().getJSONArray(str).getJSONObject(0);
            tradeEventBuildTradeEvent.setEventType(jSONObject.getString("type"));
            JSONObject jSONObject2 = jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS) == null ? new JSONObject() : jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject2.getJSONObject("args").put(entry.getKey(), (Object) entry.getValue());
            }
            tradeEventBuildTradeEvent.setEventParams(new DMEvent(jSONObject.getString("type"), jSONObject2, new ArrayList()));
            tradeEventBuildTradeEvent.setComponent(iDMComponent);
            iPresenter.getTradeEventHandler().dispatchEvent(tradeEventBuildTradeEvent);
        }
    }
}
