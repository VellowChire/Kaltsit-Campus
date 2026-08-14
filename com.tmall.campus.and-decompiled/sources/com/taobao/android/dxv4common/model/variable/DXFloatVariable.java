package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dxv4common.model.variable.result.DXVariableFloatResult;

/* JADX INFO: loaded from: classes6.dex */
public class DXFloatVariable extends DXVariableInfo {
    public DXFloatVariable() {
        setVariableValueType((short) 17);
    }

    public DXFloatVariable(float f) {
        setVariableValueType((short) 17);
        this.variableResult = new DXVariableFloatResult(f);
    }

    @Override // com.taobao.android.dxv4common.model.variable.DXVariableInfo
    public DXVariableInfo deepClone() {
        DXFloatVariable dXFloatVariable = new DXFloatVariable();
        cloneContent(dXFloatVariable);
        return dXFloatVariable;
    }
}
