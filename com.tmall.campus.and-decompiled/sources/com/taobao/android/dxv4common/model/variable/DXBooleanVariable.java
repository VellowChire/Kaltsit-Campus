package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dxv4common.model.variable.result.DXVariableBooleanResult;

/* JADX INFO: loaded from: classes6.dex */
public class DXBooleanVariable extends DXVariableInfo {
    public DXBooleanVariable() {
    }

    public DXBooleanVariable(boolean z) {
        setVariableValueType((short) 15);
        this.variableResult = new DXVariableBooleanResult(z);
    }

    @Override // com.taobao.android.dxv4common.model.variable.DXVariableInfo
    public DXVariableInfo deepClone() {
        DXBooleanVariable dXBooleanVariable = new DXBooleanVariable();
        cloneContent(dXBooleanVariable);
        return dXBooleanVariable;
    }
}
