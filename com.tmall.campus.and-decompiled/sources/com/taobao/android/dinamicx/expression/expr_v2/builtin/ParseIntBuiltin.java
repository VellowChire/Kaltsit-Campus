package com.taobao.android.dinamicx.expression.expr_v2.builtin;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.expr_v2.DXFunctionParams;
import com.taobao.android.dinamicx.expression.expr_v2.IDXFunction;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class ParseIntBuiltin implements IDXFunction {
    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return AtomString.ATOM_EXT_parseInt;
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public DXExprVar call(DXRuntimeContext dXRuntimeContext, DXExprVar dXExprVar, int i, DXExprVar[] dXExprVarArr, DXFunctionParams dXFunctionParams) throws DXExprFunctionError {
        String strValueOf;
        if (i == 0) {
            throw new DXExprFunctionError("argc == 0");
        }
        if (dXExprVarArr == null || dXExprVarArr.length != i) {
            throw new DXExprFunctionError("args == null || args.length != argc");
        }
        DXExprVar dXExprVar2 = dXExprVarArr[0];
        if (dXExprVar2 == null || (!dXExprVar2.isString() && !dXExprVar2.isNumber())) {
            throw new DXExprFunctionError("args[0] not string or number");
        }
        int i2 = 10;
        if (dXExprVar2.isString()) {
            strValueOf = dXExprVar2.getString();
            if (strValueOf.startsWith("0x") || strValueOf.startsWith("0X")) {
                i2 = 16;
            }
        } else {
            strValueOf = String.valueOf((long) Math.floor(dXExprVar2.asNumber()));
        }
        if (i == 2) {
            DXExprVar dXExprVar3 = dXExprVarArr[1];
            if (dXExprVar3 == null || !dXExprVar3.isInt()) {
                throw new DXExprFunctionError("args[1] not int");
            }
            i2 = (int) dXExprVar3.getInt();
        }
        return DXExprVar.ofInt(Long.parseLong(strValueOf, i2));
    }
}
