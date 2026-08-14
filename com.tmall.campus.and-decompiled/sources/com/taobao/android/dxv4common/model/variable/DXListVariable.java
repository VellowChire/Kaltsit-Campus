package com.taobao.android.dxv4common.model.variable;

import com.taobao.android.dxv4common.model.variable.result.DXVariableObjectResult;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXListVariable extends DXVariableInfo {
    public DXListVariable() {
    }

    public DXListVariable(List<Object> list) {
        setVariableValueType((short) 8);
        this.variableResult = new DXVariableObjectResult(list, (short) 8);
    }

    @Override // com.taobao.android.dxv4common.model.variable.DXVariableInfo
    public DXVariableInfo deepClone() {
        DXListVariable dXListVariable = new DXListVariable();
        cloneContent(dXListVariable);
        return dXListVariable;
    }
}
