package com.taobao.android.dxv4common.model.variable;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXExpressionVarObject {
    private Map<String, DXExpressionVar> payload = new HashMap();

    public DXExpressionVar getByString(String str) {
        DXExpressionVar dXExpressionVar = this.payload.get(str);
        return dXExpressionVar == null ? DXExpressionVar.ofNull() : dXExpressionVar;
    }

    public void setValue(String str, DXExpressionVar dXExpressionVar) {
        if (str == null) {
            return;
        }
        if (dXExpressionVar == null) {
            this.payload.remove(str);
        } else {
            this.payload.put(str, dXExpressionVar);
        }
    }

    public String toString() {
        return "DXScriptVarObject" + this.payload.toString();
    }
}
