package com.alibaba.android.ultron.trade.event;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.android.ultron.utils.ExpressionUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UserTrackSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        int iIntValue;
        JSONObject fields = getIDMEvent().getFields();
        if (fields == null) {
            return;
        }
        try {
            iIntValue = fields.getInteger("eventId").intValue();
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue;
        if (i < 0) {
            return;
        }
        String string = fields.getString(UTDataCollectorNodeColumn.PAGE);
        String string2 = fields.getString("arg1");
        String string3 = fields.getString("arg2");
        String string4 = fields.getString("arg3");
        String str = TextUtils.isEmpty(string3) ? "" : string3;
        String str2 = TextUtils.isEmpty(string4) ? "" : string4;
        JSONObject jSONObject = fields.getJSONObject("args");
        HashMap map = new HashMap();
        if (jSONObject != null) {
            for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!TextUtils.isEmpty(key) && (value instanceof String)) {
                    map.put(key, String.valueOf(ExpressionUtils.parseExpressionObj(this.mComponent.getData(), value)));
                }
            }
        }
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(string, i, string2, str, str2, map).build());
    }
}
