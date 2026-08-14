package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dxv4common.model.variable.result.DXVariableObjectResult;

/* JADX INFO: loaded from: classes6.dex */
public class DXRuntimeContextVariable extends DXVariableInfo {
    public DXRuntimeContextVariable() {
    }

    public DXRuntimeContextVariable(DXRuntimeContext dXRuntimeContext) {
        setVariableValueType((short) 14);
        this.variableResult = new DXVariableObjectResult(dXRuntimeContext, (short) 14);
    }

    @Override // com.taobao.android.dxv4common.model.variable.DXVariableInfo
    public DXVariableInfo deepClone() {
        DXRuntimeContextVariable dXRuntimeContextVariable = new DXRuntimeContextVariable();
        cloneContent(dXRuntimeContextVariable);
        return dXRuntimeContextVariable;
    }
}
