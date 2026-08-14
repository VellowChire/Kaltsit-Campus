package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dxv4common.model.variable.result.DXVariableObjectResult;

/* JADX INFO: loaded from: classes6.dex */
public class DXColorVariable extends DXVariableInfo {
    public DXColorVariable() {
        setVariableValueType((short) 5);
    }

    public DXColorVariable(String str) {
        setVariableValueType((short) 5);
        this.variableResult = new DXVariableObjectResult(str, (short) 4);
    }

    @Override // com.taobao.android.dxv4common.model.variable.DXVariableInfo
    public DXVariableInfo deepClone() {
        DXColorVariable dXColorVariable = new DXColorVariable();
        cloneContent(dXColorVariable);
        return dXColorVariable;
    }
}
