package com.alibaba.android.ultron.trade.event;

import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.rollback.MultiComponentRollbackHandler;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ConfirmPopupWindowSubscriber extends BaseSubscriber {
    public ConfirmPopupWindowSubscriber() {
        enableControlFrequency();
    }

    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        IDMEvent triggerEvent = getTriggerEvent();
        if (triggerEvent == null) {
            return;
        }
        List<IDMComponent> components = triggerEvent.getComponents();
        if (hasComponnetsDataChanged(components)) {
            tradeEvent.setRollbackListener(new MultiComponentRollbackHandler(components));
            writeEventFieldsToPopupTrigger();
            this.mPresenter.getDataManager().respondToLinkage(getTrigger(), tradeEvent);
        }
        this.mPresenter.getViewManager().closePopupWindow(true);
    }

    public final IDMComponent getTrigger() {
        Pair<IDMComponent, IDMEvent> popupWindowTrigger = this.mPresenter.getViewManager().getPopupWindowTrigger();
        if (popupWindowTrigger == null) {
            return null;
        }
        return (IDMComponent) popupWindowTrigger.first;
    }

    public final IDMEvent getTriggerEvent() {
        Pair<IDMComponent, IDMEvent> popupWindowTrigger = this.mPresenter.getViewManager().getPopupWindowTrigger();
        if (popupWindowTrigger == null) {
            return null;
        }
        return (IDMEvent) popupWindowTrigger.second;
    }

    public final void writeEventFieldsToPopupTrigger() {
        List<IDMComponent> components;
        if (this.mPresenter.getViewManager().isPopupShowing()) {
            IDMComponent trigger = getTrigger();
            IDMEvent triggerEvent = getTriggerEvent();
            if (trigger == null || triggerEvent == null || (components = triggerEvent.getComponents()) == null) {
                return;
            }
            int size = components.size();
            JSONObject jSONObject = new JSONObject();
            for (int i = 0; i < size; i++) {
                IDMComponent iDMComponent = components.get(i);
                jSONObject.put(iDMComponent.getKey(), (Object) iDMComponent.getData().toJSONString());
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("params", (Object) jSONObject);
            writeDataBackToEvent(triggerEvent, jSONObject2);
        }
    }

    public final boolean hasComponnetsDataChanged(List<IDMComponent> list) {
        if (list != null && !list.isEmpty()) {
            for (IDMComponent iDMComponent : list) {
                if (iDMComponent != null && hasComponentDataChanged(iDMComponent)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean hasComponentDataChanged(IDMComponent iDMComponent) {
        JSONObject stashData = iDMComponent.getStashData();
        JSONObject data = iDMComponent.getData();
        boolean zIsJsonEqual = false;
        if (stashData == null || data == null) {
            return false;
        }
        try {
            zIsJsonEqual = isJsonEqual(data, stashData);
        } catch (Exception unused) {
        }
        return !zIsJsonEqual;
    }

    public static boolean isJsonEqual(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return false;
        }
        for (String str : jSONObject.keySet()) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Object obj = jSONObject.get(str);
            Object obj2 = jSONObject2.get(str);
            if (obj instanceof JSONObject) {
                if (!isJsonEqual((JSONObject) obj, (JSONObject) obj2)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }
}
