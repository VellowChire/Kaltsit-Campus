package com.taobao.android.dinamicx.expression.event;

import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXEvent implements Serializable {
    Map<String, DXExprVar> args;
    protected long eventId;
    protected boolean isPrepareBind;

    public Map<String, DXExprVar> getArgs() {
        return this.args;
    }

    public void setArgs(Map<String, DXExprVar> map) {
        this.args = map;
    }

    public DXEvent(long j) {
        this.eventId = j;
    }

    public long getEventId() {
        return this.eventId;
    }

    public void setEventId(long j) {
        this.eventId = j;
    }

    public boolean isPrepareBind() {
        return this.isPrepareBind;
    }

    public void setPrepareBind(boolean z) {
        this.isPrepareBind = z;
    }
}
