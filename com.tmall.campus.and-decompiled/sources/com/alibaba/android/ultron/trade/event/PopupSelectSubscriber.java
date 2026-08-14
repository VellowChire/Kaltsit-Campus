package com.alibaba.android.ultron.trade.event;

import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.model.SimplePopupModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PopupSelectSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        IDMComponent iDMComponent;
        IDMComponent parent;
        if (this.mPresenter.getTradeEventHandler().getCurrentEvent() == null || (iDMComponent = this.mComponent) == null || "true".equals(iDMComponent.getFields().getString("disabled")) || (parent = this.mComponent.getParent()) == null) {
            return;
        }
        Object obj = parent.getExtMap().get("simplePopupModel");
        Object obj2 = parent.getExtMap().get("simplePopupFields");
        if ((obj instanceof SimplePopupModel) && (obj2 instanceof JSONObject)) {
            processSingleGroupSelect((SimplePopupModel) obj, parent, (JSONObject) obj2);
        }
    }

    public final void processSingleGroupSelect(SimplePopupModel simplePopupModel, IDMComponent iDMComponent, JSONObject jSONObject) {
        int i;
        SimplePopupModel.AsSelect asSelect = simplePopupModel.getAsSelect();
        if (asSelect == null) {
            return;
        }
        boolean zEquals = Boolean.TRUE.toString().equals(asSelect.getOptional());
        try {
            i = Integer.parseInt(asSelect.getMax());
        } catch (Exception unused) {
            i = 1;
        }
        List<String> selectedIds = asSelect.getSelectedIds();
        if (selectedIds == null) {
            selectedIds = new ArrayList<>();
        }
        String string = this.mComponent.getFields().getString("id");
        int size = selectedIds.size();
        List<IDMComponent> children = iDMComponent.getChildren();
        if (children == null) {
            return;
        }
        if (selectedIds.contains(string)) {
            if (zEquals || (size > 0 && i > 1)) {
                selectedIds.remove(string);
                this.mComponent.getFields().put("isChecked", (Object) Boolean.FALSE.toString());
                for (IDMComponent iDMComponent2 : children) {
                    if (iDMComponent2 != null && !iDMComponent2.equals(this.mComponent)) {
                        iDMComponent2.getFields().put("disabled", (Object) "false");
                    }
                }
                writeBackAsSelect(jSONObject, simplePopupModel);
            }
            this.mPresenter.getViewManager().refreshCurrentContainer();
            return;
        }
        if (i == 1) {
            selectedIds.clear();
            selectedIds.add(string);
            this.mComponent.getFields().put("isChecked", (Object) "true");
            for (IDMComponent iDMComponent3 : children) {
                if (iDMComponent3 != null && !iDMComponent3.equals(this.mComponent)) {
                    iDMComponent3.getFields().put("isChecked", (Object) "false");
                }
            }
        } else {
            if (size >= i) {
                return;
            }
            selectedIds.add(string);
            this.mComponent.getFields().put("isChecked", (Object) "true");
            if (selectedIds.size() == i) {
                for (IDMComponent iDMComponent4 : children) {
                    if (iDMComponent4 != null && !"true".equals(iDMComponent4.getFields().getString("isChecked"))) {
                        iDMComponent4.getFields().put("disabled", (Object) "true");
                    }
                }
            }
        }
        writeBackAsSelect(jSONObject, simplePopupModel);
        this.mPresenter.getViewManager().refreshCurrentContainer();
    }

    public final void writeBackAsSelect(JSONObject jSONObject, SimplePopupModel simplePopupModel) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = (JSONObject) JSON.toJSON(simplePopupModel);
        } catch (Exception unused) {
            jSONObject2 = null;
        }
        jSONObject.putAll(jSONObject2);
    }
}
