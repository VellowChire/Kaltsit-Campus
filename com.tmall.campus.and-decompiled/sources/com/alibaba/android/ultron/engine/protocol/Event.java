package com.alibaba.android.ultron.engine.protocol;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Event extends BaseProtocol {
    public JSONObject fields;
    public String type;

    public JSONObject getFields() {
        return this.fields;
    }

    public void setFields(JSONObject jSONObject) {
        this.fields = jSONObject;
    }
}
