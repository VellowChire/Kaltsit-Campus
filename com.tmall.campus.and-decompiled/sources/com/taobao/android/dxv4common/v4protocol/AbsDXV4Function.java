package com.taobao.android.dxv4common.v4protocol;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsDXV4Function implements IDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public abstract DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError;

    @Override // com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public abstract String getDxFunctionName();
}
