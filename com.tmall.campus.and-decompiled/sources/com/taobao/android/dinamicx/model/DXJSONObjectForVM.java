package com.taobao.android.dinamicx.model;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class DXJSONObjectForVM extends JSONObject {
    public static final String KEY = "DX_USER_DEFINED_DATA";

    public void setData(Object obj) {
        put(KEY, obj);
    }

    public Object getData() {
        return get(KEY);
    }
}
