package com.taobao.android.dinamicx_v4.expr.fuction;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXSubStringFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return AtomString.ATOM_EXT_substring;
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr == null || dXExpressionVarArr.length <= 0 || dXExpressionVar == null) {
            return DXExpressionVar.ofNull();
        }
        if (dXExpressionVar.isString()) {
            int i2 = dXExpressionVarArr[0].getInt();
            if (dXExpressionVarArr.length == 1) {
                return DXExpressionVar.ofString(dXExpressionVar.toString().substring(i2));
            }
            return DXExpressionVar.ofString(dXExpressionVar.toString().substring(i2, dXExpressionVarArr[1].getInt()));
        }
        return DXExpressionVar.ofNull();
    }
}
