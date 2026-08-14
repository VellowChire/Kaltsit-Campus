package com.taobao.android.dinamicx_v4.expr.fuction.list;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXAddFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return AtomString.ATOM_add;
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr == null || dXExpressionVarArr.length <= 0 || dXExpressionVar == null) {
            return DXExpressionVar.ofBool(false);
        }
        try {
            if (dXExpressionVarArr.length == 2) {
                dXExpressionVar.getArray().set(dXExpressionVarArr[0].getInt(), dXExpressionVarArr[1].getValue());
                return DXExpressionVar.ofBool(true);
            }
            return DXExpressionVar.ofBool(dXExpressionVar.getArray().add(dXExpressionVarArr[0].getValue()));
        } catch (Exception e) {
            throw new DXExprFunctionError(e);
        }
    }
}
