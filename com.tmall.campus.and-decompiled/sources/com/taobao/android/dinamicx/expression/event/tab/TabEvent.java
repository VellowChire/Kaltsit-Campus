package com.taobao.android.dinamicx.expression.event.tab;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TabEvent extends DXEvent {
    protected JSONObject data;
    protected int fromIndex;
    protected int index;
    protected int indexChangeType;
    protected boolean isFirstSelected;
    private boolean isTapEvent;

    public int getIndexChangeType(int i) {
        return i;
    }

    public TabEvent(long j, int i, int i2, JSONObject jSONObject, boolean z, boolean z2, int i3) {
        super(j);
        this.index = i;
        this.data = jSONObject;
        this.isFirstSelected = z;
        this.isTapEvent = z2;
        this.indexChangeType = i3;
        HashMap map = new HashMap();
        map.put("index", DXExprVar.ofInt(i));
        map.put("fromIndex", DXExprVar.ofInt(i2));
        map.put("data", DXExprVar.ofObject(jSONObject));
        map.put("isFirstSelected", DXExprVar.ofBool(z));
        map.put("isTapEvent", DXExprVar.ofBool(z2));
        map.put("indexChangeType", DXExprVar.ofInt(i3));
        setArgs(map);
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public JSONObject getData() {
        return this.data;
    }

    public void setData(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public boolean isFirstSelected() {
        return this.isFirstSelected;
    }

    public void setFirstSelected(boolean z) {
        this.isFirstSelected = z;
    }

    public int getFromIndex() {
        return this.fromIndex;
    }

    public void setFromIndex(int i) {
        this.fromIndex = i;
    }

    public boolean isTapEvent() {
        return this.isTapEvent;
    }

    public void setTapEvent(boolean z) {
        this.isTapEvent = z;
    }

    public void setIndexChangeType(int i) {
        this.indexChangeType = i;
    }
}
