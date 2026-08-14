package com.alibaba.android.ultron.trade.event;

import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.rollback.DefaultRollbackHandler;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SelectSubscriber extends BaseSubscriber {
    @Override // com.alibaba.android.ultron.trade.event.BaseSubscriber
    public void onHandleEvent(TradeEvent tradeEvent) {
        if (!this.mPresenter.getViewManager().isPopupShowing()) {
            tradeEvent.setRollbackListener(new DefaultRollbackHandler(this.mComponent, this.mPresenter));
        }
        boolean zIsChecked = isChecked();
        String groupType = getGroupType(this.mComponent);
        if (groupType != null) {
            if (groupType.equals("multiSelect")) {
                handleGroupMultiSelect(zIsChecked);
                return;
            } else if (groupType.equals("singleSelect")) {
                handleGroupSingleSelect(zIsChecked);
                return;
            }
        }
        changeItemSelectState(zIsChecked);
    }

    public final String getGroupType(IDMComponent iDMComponent) {
        IDMComponent parent = iDMComponent.getParent();
        if (parent == null || parent.getFields() == null || parent.getFields().get("groupType") == null) {
            return null;
        }
        return (String) parent.getFields().get("groupType");
    }

    public final boolean getOptional(IDMComponent iDMComponent) {
        IDMComponent parent = iDMComponent.getParent();
        if (parent == null || parent.getFields() == null || parent.getFields().get("optional") == null) {
            return false;
        }
        return parent.getFields().getBoolean("optional").booleanValue();
    }

    public final boolean isChecked() {
        Object extraData = this.mEvent.getExtraData("viewParams");
        JSONObject fields = this.mComponent.getFields();
        boolean z = false;
        if (fields == null) {
            return false;
        }
        if (extraData instanceof List) {
            if (!((List) extraData).isEmpty()) {
                return !"true".equals(String.valueOf(r0.get(0)));
            }
        }
        if (fields.containsKey("isChecked") && fields.getBoolean("isChecked").booleanValue()) {
            z = true;
        }
        return z;
    }

    public final void changeItemSelectState(boolean z) {
        setComponentSelectState(this.mComponent, !z);
        this.mPresenter.getDataManager().respondToLinkage(this.mComponent, this.mEvent);
    }

    public final void handleGroupSingleSelect(boolean z) {
        List<IDMComponent> children;
        IDMComponent trigger;
        IDMComponent parent = this.mComponent.getParent();
        if (parent == null || (children = parent.getChildren()) == null) {
            return;
        }
        if (getOptional(this.mComponent)) {
            setComponentSelectState(this.mComponent, !z);
        } else {
            setComponentSelectState(this.mComponent, true);
        }
        if (this.mPresenter.getViewManager().isPopupShowing() && (trigger = getTrigger()) != null) {
            List arrayList = (List) trigger.getExtMap().get(ProtocolConst.KEY_SUB_OPERATOR);
            if (arrayList == null) {
                arrayList = new ArrayList();
                trigger.getExtMap().put(ProtocolConst.KEY_SUB_OPERATOR, arrayList);
            }
            arrayList.add(this.mComponent.getKey());
        }
        for (IDMComponent iDMComponent : children) {
            if (iDMComponent != null) {
                String componentPosition = ParseModule.getComponentPosition(iDMComponent);
                if (!this.mComponent.equals(iDMComponent) && !ProtocolConst.VAL_POSITION_HEADER.equals(componentPosition) && !ProtocolConst.VAL_POSITION_FOOTER.equals(componentPosition)) {
                    setComponentSelectState(iDMComponent, false);
                }
            }
        }
        this.mPresenter.getDataManager().respondToLinkage(this.mComponent, this.mEvent);
    }

    public final void handleGroupMultiSelect(boolean z) {
        List<IDMComponent> children;
        IDMComponent parent = this.mComponent.getParent();
        if (parent == null || (children = parent.getChildren()) == null || z) {
            return;
        }
        setComponentSelectState(this.mComponent, z);
        int iIntValue = parent.getFields().getInteger("maxCount").intValue();
        ArrayList<IDMComponent> arrayList = new ArrayList();
        int i = 0;
        for (IDMComponent iDMComponent : children) {
            JSONObject fields = iDMComponent.getFields();
            if (fields.containsKey("isChecked") && fields.getBoolean("isChecked").booleanValue()) {
                i++;
            } else {
                arrayList.add(iDMComponent);
            }
        }
        if (i >= iIntValue) {
            for (IDMComponent iDMComponent2 : arrayList) {
                if (iDMComponent2 != null) {
                    String componentPosition = ParseModule.getComponentPosition(iDMComponent2);
                    if (!ProtocolConst.VAL_POSITION_HEADER.equals(componentPosition) && !ProtocolConst.VAL_POSITION_FOOTER.equals(componentPosition)) {
                        iDMComponent2.getFields().put("status", (Object) "disable");
                    }
                }
            }
        }
        this.mPresenter.getDataManager().respondToLinkage(getTrigger(), this.mEvent);
    }

    public final void setComponentSelectState(IDMComponent iDMComponent, boolean z) {
        if (iDMComponent == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("isChecked", String.valueOf(z));
        writeDataBackToComponent(iDMComponent, map);
        writeDataToEvent(iDMComponent, map);
    }

    public final void writeDataToEvent(IDMComponent iDMComponent, Map<String, String> map) {
        List<IDMEvent> list;
        Map<String, List<IDMEvent>> eventMap = iDMComponent.getEventMap();
        if (eventMap == null || (list = eventMap.get(this.mEvent.getTriggerArea())) == null) {
            return;
        }
        writeDataBackToEvent(getEventByType(list, this.mEvent.getEventType()), map);
    }

    public final IDMEvent getEventByType(List<IDMEvent> list, String str) {
        if (list != null && !list.isEmpty()) {
            for (IDMEvent iDMEvent : list) {
                if (iDMEvent != null && str != null && str.equals(iDMEvent.getType())) {
                    return iDMEvent;
                }
            }
        }
        return null;
    }

    private IDMComponent getTrigger() {
        if (this.mPresenter.getViewManager().isPopupShowing()) {
            return (IDMComponent) this.mPresenter.getViewManager().getPopupWindowTrigger().first;
        }
        return this.mComponent;
    }
}
