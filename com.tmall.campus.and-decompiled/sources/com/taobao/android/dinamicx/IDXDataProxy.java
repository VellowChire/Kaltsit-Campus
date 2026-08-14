package com.taobao.android.dinamicx;

import com.alibaba.fastjson.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IDXDataProxy {
    public abstract Object getValue(Object obj, String str);

    public boolean setValue(Object obj, String str, Object obj2) {
        return false;
    }

    public abstract Object updateValueWithActions(Object obj, JSONArray jSONArray);
}
