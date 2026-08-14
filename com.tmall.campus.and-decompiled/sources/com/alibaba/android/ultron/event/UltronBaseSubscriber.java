package com.alibaba.android.ultron.event;

import android.content.Context;
import com.alibaba.android.ultron.event.base.ISubscriber;
import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.android.ultron.event.base.UltronEventHandler;
import com.alibaba.android.ultron.vfw.instance.IUltronInstance;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMEvent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class UltronBaseSubscriber implements ISubscriber {
    public IDMComponent mComponent;
    public Context mContext;
    public UltronEvent mEvent;
    public IDMContext mIDMContext;
    public IUltronInstance mInstance;
    public boolean needControlFrequency = false;
    public int intervalTime = 200;
    public long lastTimeMillis = 0;
    public String lastEventType = "";

    public abstract void onHandleEvent(UltronEvent ultronEvent);

    @Override // com.alibaba.android.ultron.event.base.ISubscriber
    public final void handleEvent(UltronEvent ultronEvent) {
        if (ultronEvent == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastTimeMillis < this.intervalTime && this.needControlFrequency && this.lastEventType.equals(ultronEvent.getEventType())) {
            return;
        }
        this.lastTimeMillis = jCurrentTimeMillis;
        this.lastEventType = ultronEvent.getEventType();
        this.mEvent = ultronEvent;
        this.mContext = ultronEvent.getContext();
        IUltronInstance ultronInstance = ultronEvent.getUltronInstance();
        this.mInstance = ultronInstance;
        if (this.mContext == null || ultronInstance == null) {
            return;
        }
        this.mIDMContext = ultronInstance.getDataContext();
        IDMComponent component = ultronEvent.getComponent();
        this.mComponent = component;
        if (component != null) {
            component.updateModifiedCount();
        }
        onHandleEvent(ultronEvent);
    }

    public void enableControlFrequency() {
        this.needControlFrequency = true;
    }

    public <T> T getExtraData(String str) {
        UltronEvent ultronEvent = this.mEvent;
        if (ultronEvent == null) {
            return null;
        }
        return (T) ultronEvent.getExtraData(str);
    }

    public IDMEvent getIDMEvent() {
        UltronEvent ultronEvent = this.mEvent;
        if (ultronEvent == null) {
            return null;
        }
        Object eventParams = ultronEvent.getEventParams();
        if (eventParams instanceof IDMEvent) {
            return (IDMEvent) eventParams;
        }
        return null;
    }

    public boolean writeDataBackToComponent(IDMComponent iDMComponent, Map<String, ? extends Object> map) {
        if (map != null && !map.isEmpty() && iDMComponent != null) {
            try {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    iDMComponent.getFields().put(entry.getKey(), entry.getValue());
                    UnifyLog.m78505e("UltronBaseSubscriber", "writeDataBackToComponent:", entry.getKey(), String.valueOf(entry.getValue()));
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

    public void handleNextEvent(JSONArray jSONArray) {
        handleNextEvent(jSONArray, null);
    }

    public void handleNextEvent(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.isEmpty()) {
            return;
        }
        for (Object obj2 : jSONArray) {
            if (obj2 instanceof JSONObject) {
                dispatchNextEvent((JSONObject) obj2, obj);
            }
        }
    }

    public final void dispatchNextEvent(JSONObject jSONObject, Object obj) {
        UltronEventHandler eventHandler;
        IUltronInstance iUltronInstance = this.mInstance;
        if (iUltronInstance == null || (eventHandler = iUltronInstance.getEventHandler()) == null) {
            return;
        }
        UltronEvent ultronEventBuildUltronEvent = eventHandler.buildUltronEvent();
        String string = jSONObject.getString("type");
        ultronEventBuildUltronEvent.setEventType(string);
        ultronEventBuildUltronEvent.setEventParams(new DMEvent(string, jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS), null));
        if (obj != null) {
            ultronEventBuildUltronEvent.setExtraData("extraData", obj);
        }
        eventHandler.dispatchEvent(ultronEventBuildUltronEvent);
    }
}
