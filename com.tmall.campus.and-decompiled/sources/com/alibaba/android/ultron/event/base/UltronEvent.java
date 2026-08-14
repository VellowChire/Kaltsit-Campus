package com.alibaba.android.ultron.event.base;

import android.content.Context;
import com.alibaba.android.ultron.vfw.instance.IUltronInstance;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UltronEvent {
    public IDMComponent mComponent;
    public Context mContext;
    public Object mEventParams;
    public String mEventType;
    public Map<String, Object> mExtraDatas = new HashMap();
    public String mTriggerArea;
    public IUltronInstance mUltronInstance;

    public Context getContext() {
        return this.mContext;
    }

    public UltronEvent setContext(Context context) {
        this.mContext = context;
        return this;
    }

    public String getEventType() {
        return this.mEventType;
    }

    public UltronEvent setEventType(String str) {
        this.mEventType = str;
        return this;
    }

    public IDMComponent getComponent() {
        return this.mComponent;
    }

    public UltronEvent setComponent(IDMComponent iDMComponent) {
        this.mComponent = iDMComponent;
        return this;
    }

    public IUltronInstance getUltronInstance() {
        return this.mUltronInstance;
    }

    public UltronEvent setUltronInstance(IUltronInstance iUltronInstance) {
        this.mUltronInstance = iUltronInstance;
        return this;
    }

    public UltronEvent setExtraData(String str, Object obj) {
        if (str != null) {
            this.mExtraDatas.put(str, obj);
        }
        return this;
    }

    public UltronEvent setExtraData(Map<? extends String, ? extends Object> map) {
        if (map != null) {
            this.mExtraDatas.putAll(map);
        }
        return this;
    }

    public <T> T getExtraData(String str) {
        if (str == null) {
            return null;
        }
        return (T) this.mExtraDatas.get(str);
    }

    public <T> T getEventParams() {
        try {
            return (T) this.mEventParams;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public UltronEvent setEventParams(Object obj) {
        this.mEventParams = obj;
        return this;
    }

    public UltronEvent setTriggerArea(String str) {
        this.mTriggerArea = str;
        return this;
    }
}
