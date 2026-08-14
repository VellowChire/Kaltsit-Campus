package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dxv4common.model.variable.result.DXVariableLongResult;

/* JADX INFO: loaded from: classes6.dex */
public class DXLongVariable extends DXVariableInfo {
    public DXLongVariable() {
    }

    public DXLongVariable(long j) {
        setVariableValueType((short) 2);
        this.variableResult = new DXVariableLongResult(j);
    }

    @Override // com.taobao.android.dxv4common.model.variable.DXVariableInfo
    public DXVariableInfo deepClone() {
        DXLongVariable dXLongVariable = new DXLongVariable();
        cloneContent(dXLongVariable);
        return dXLongVariable;
    }
}
