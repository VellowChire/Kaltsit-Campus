package com.alibaba.android.ultron.trade.event;

import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: classes2.dex */
public class ConfirmSimplePopupSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        TradeEvent currentEvent = this.mPresenter.getTradeEventHandler().getCurrentEvent();
        if (currentEvent == null || this.mComponent == null) {
            return;
        }
        IDMComponent component = currentEvent.getComponent();
        if (hasComponentDataChanged(component)) {
            this.mPresenter.getDataManager().respondToLinkage(component, currentEvent);
        }
        this.mPresenter.getViewManager().closePopupWindow(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    private boolean hasComponentDataChanged(IDMComponent iDMComponent) {
        ?? IsEqual;
        JSONObject stashData = iDMComponent.getStashData();
        JSONObject data = iDMComponent.getData();
        int i = 0;
        i = 0;
        i = 0;
        if (stashData == null || data == null) {
            return false;
        }
        try {
            JSONObject jSONObject = data.getJSONObject(ProtocolConst.KEY_FIELDS);
            JSONObject jSONObject2 = stashData.getJSONObject(ProtocolConst.KEY_FIELDS);
            if (jSONObject.containsKey("componentGroups")) {
                JSONArray jSONArray = jSONObject.getJSONArray("componentGroups");
                JSONArray jSONArray2 = jSONObject2.getJSONArray("componentGroups");
                int iMin = Math.min(jSONArray.size(), jSONArray2.size());
                IsEqual = 0;
                while (i < iMin) {
                    try {
                        IsEqual = isEqual(((JSONObject) jSONArray.get(i == true ? 1 : 0)).getJSONObject("asSelect"), ((JSONObject) jSONArray2.get(i == true ? 1 : 0)).getJSONObject("asSelect"));
                        if (IsEqual != 0) {
                            i = (i == true ? 1 : 0) + 1;
                            IsEqual = IsEqual;
                        }
                    } catch (Exception unused) {
                        i = IsEqual == true ? 1 : 0;
                        IsEqual = i;
                    }
                }
            } else {
                IsEqual = isEqual(jSONObject.getJSONObject("asSelect"), jSONObject2.getJSONObject("asSelect"));
            }
            break;
        } catch (Exception unused2) {
        }
        return IsEqual ^ 1;
    }

    public final boolean isEqual(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.toJSONString().equals(jSONObject2.toJSONString());
    }
}
