package com.taobao.android.dxv4common.model.variable;

/* JADX INFO: loaded from: classes6.dex */
public class DXDynamicVariable extends DXVariableInfo {
    private int valueExprIndex;

    public DXDynamicVariable() {
    }

    public DXDynamicVariable(int i, short s) {
        this.valueExprIndex = i;
        setVariableValueType(s);
        setVariableKind((byte) 2);
    }

    public int getValueExprIndex() {
        return this.valueExprIndex;
    }

    @Override // com.taobao.android.dxv4common.model.variable.DXVariableInfo
    public DXVariableInfo deepClone() {
        DXDynamicVariable dXDynamicVariable = new DXDynamicVariable();
        dXDynamicVariable.valueExprIndex = this.valueExprIndex;
        cloneContent(dXDynamicVariable);
        return dXDynamicVariable;
    }
}
