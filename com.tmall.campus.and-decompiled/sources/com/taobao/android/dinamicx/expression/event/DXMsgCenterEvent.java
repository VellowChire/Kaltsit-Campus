package com.taobao.android.dinamicx.expression.event;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class DXMsgCenterEvent extends DXEvent {
    String method;
    JSONObject params;
    private String targetId;
    String type;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public void setTargetId(String str) {
        this.targetId = str;
    }

    public DXMsgCenterEvent(long j) {
        super(j);
    }

    public void setParams(JSONObject jSONObject) {
        this.params = jSONObject;
    }

    public JSONObject getParams() {
        return this.params;
    }

    public String getMethod() {
        return this.method;
    }

    public void setMethod(String str) {
        this.method = str;
    }
}
