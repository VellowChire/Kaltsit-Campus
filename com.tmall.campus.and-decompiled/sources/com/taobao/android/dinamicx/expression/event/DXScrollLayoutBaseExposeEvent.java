package com.taobao.android.dinamicx.expression.event;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXScrollLayoutBaseExposeEvent extends DXEvent {
    public static final long DXSCROLLLAYOUTBASE_ONEXPOSURE = 6278152710403332930L;

    public DXScrollLayoutBaseExposeEvent(int i, Object obj) {
        super(DXSCROLLLAYOUTBASE_ONEXPOSURE);
        setData(i, obj);
    }

    private void setData(int i, Object obj) {
        if (this.args == null) {
            this.args = new HashMap();
        }
        HashMap map = new HashMap();
        map.put("index", DXExprVar.ofInt(i));
        if (obj instanceof JSONObject) {
            map.put("data", DXExprVar.ofObject((JSONObject) obj));
        } else if (obj != null) {
            map.put("data", DXExprVar.ofJavaObject(obj));
        }
        setArgs(map);
    }
}
