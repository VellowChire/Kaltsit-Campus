package com.alibaba.android.ultron.trade.event;

import android.content.Context;
import com.alibaba.android.ultron.trade.event.base.ISubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.presenter.IPresenter;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.IDMContext;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSubscriber implements ISubscriber {
    public IDMComponent mComponent;
    public Context mContext;
    public TradeEvent mEvent;
    public IDMContext mIDMContext;
    public IPresenter mPresenter;
    public boolean needControlFrequency = false;
    public int intervalTime = 200;
    public long lastTimeMillis = 0;
    public String lastEventType = "";

    public abstract void onHandleEvent(TradeEvent tradeEvent);

    @Override // com.alibaba.android.ultron.trade.event.base.ISubscriber
    public final void handleEvent(TradeEvent tradeEvent) {
        if (tradeEvent == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastTimeMillis < this.intervalTime && this.needControlFrequency && this.lastEventType.equals(tradeEvent.getEventType())) {
            return;
        }
        this.lastTimeMillis = jCurrentTimeMillis;
        this.lastEventType = tradeEvent.getEventType();
        this.mEvent = tradeEvent;
        this.mContext = tradeEvent.getContext();
        IPresenter presenter = tradeEvent.getPresenter();
        this.mPresenter = presenter;
        if (this.mContext == null || presenter == null) {
            return;
        }
        this.mIDMContext = presenter.getDataContext();
        IDMComponent component = tradeEvent.getComponent();
        this.mComponent = component;
        if (component != null) {
            component.updateModifiedCount();
        }
        onHandleEvent(tradeEvent);
    }

    public void enableControlFrequency() {
        this.needControlFrequency = true;
    }

    public <T> T getViewParams(int i) {
        return (T) getExtraListData("viewParams", i);
    }

    public <T> T getExtraParams(int i) {
        return (T) getExtraListData("extraParams", i);
    }

    public <T> T getExtraData(String str) {
        TradeEvent tradeEvent = this.mEvent;
        if (tradeEvent == null) {
            return null;
        }
        return (T) tradeEvent.getExtraData(str);
    }

    public final <T> T getExtraListData(String str, int i) {
        List listAsList;
        TradeEvent tradeEvent = this.mEvent;
        if (tradeEvent == null) {
            return null;
        }
        Object extraData = tradeEvent.getExtraData(str);
        if (extraData instanceof Object[]) {
            listAsList = Arrays.asList((Object[]) extraData);
        } else {
            listAsList = extraData instanceof List ? (List) extraData : null;
        }
        if (listAsList == null || i >= listAsList.size()) {
            return null;
        }
        return (T) listAsList.get(i);
    }

    public IDMEvent getIDMEvent() {
        TradeEvent tradeEvent = this.mEvent;
        if (tradeEvent == null) {
            return null;
        }
        Object eventParams = tradeEvent.getEventParams();
        if (eventParams instanceof IDMEvent) {
            return (IDMEvent) eventParams;
        }
        return null;
    }

    public JSONObject getEventFields() {
        JSONObject fields;
        IDMEvent iDMEvent = getIDMEvent();
        if (iDMEvent == null || (fields = iDMEvent.getFields()) == null) {
            return null;
        }
        return fields;
    }

    public boolean isRequestEvent() {
        JSONObject eventFields = getEventFields();
        return eventFields != null && eventFields.getBooleanValue("request");
    }

    public boolean writeDataBackToComponent(IDMComponent iDMComponent, Map<String, ? extends Object> map) {
        if (map != null && !map.isEmpty() && iDMComponent != null) {
            try {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    iDMComponent.getFields().put(entry.getKey(), entry.getValue());
                    UnifyLog.m78505e("BaseSubscriber", "writeDataBackToComponent:", entry.getKey(), String.valueOf(entry.getValue()));
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public boolean writeDataBackToComponent(Map<String, ? extends Object> map) {
        return writeDataBackToComponent(this.mComponent, map);
    }

    public boolean writeDataBackToEvent(IDMEvent iDMEvent, Map<String, ? extends Object> map) {
        JSONObject fields;
        if (map == null || map.isEmpty() || iDMEvent == null || (fields = iDMEvent.getFields()) == null) {
            return false;
        }
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            fields.put(entry.getKey(), entry.getValue());
        }
        return true;
    }

    public boolean writeDataBackToEvent(Map<String, ? extends Object> map) {
        return writeDataBackToEvent(getIDMEvent(), map);
    }
}
