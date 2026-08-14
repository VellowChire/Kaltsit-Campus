package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dxv4common.model.variable.result.DXVariableObjectResult;

/* JADX INFO: loaded from: classes6.dex */
public class DXIntWrapVariable extends DXVariableInfo {
    public DXIntWrapVariable() {
    }

    public DXIntWrapVariable(Integer num) {
        setVariableValueType((short) 11);
        this.variableResult = new DXVariableObjectResult(num, (short) 11);
    }

    @Override // com.taobao.android.dxv4common.model.variable.DXVariableInfo
    public DXVariableInfo deepClone() {
        DXIntWrapVariable dXIntWrapVariable = new DXIntWrapVariable();
        cloneContent(dXIntWrapVariable);
        return dXIntWrapVariable;
    }
}
