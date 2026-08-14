package com.taobao.android.dinamicx.widget.recycler.event;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerLayoutExposeEventBase extends DXEvent {
    protected Object data;
    protected long duration;
    protected int index;

    public DXRecyclerLayoutExposeEventBase(long j, int i, Object obj, long j2) {
        super(j);
        this.index = i;
        this.data = obj;
        this.duration = j2;
        HashMap map = new HashMap();
        map.put("index", DXExprVar.ofInt(i));
        if (obj instanceof JSONObject) {
            map.put("data", DXExprVar.ofObject((JSONObject) obj));
        } else if (obj instanceof Object) {
            map.put("data", DXExprVar.ofJavaObject(obj));
        }
        map.put("duration", DXExprVar.ofInt(j2));
        setArgs(map);
    }

    public String toStr() {
        return "DXRecyclerLayoutExposeEventBase{index=" + this.index + ", duration=" + this.duration + DinamicTokenizer.TokenRBR;
    }

    public int getIndex() {
        return this.index;
    }

    public Object getData() {
        return this.data;
    }

    public long getDuration() {
        return this.duration;
    }
}
