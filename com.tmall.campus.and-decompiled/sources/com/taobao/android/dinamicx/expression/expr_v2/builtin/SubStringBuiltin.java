package com.taobao.android.dinamicx.expression.expr_v2.builtin;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.expr_v2.DXFunctionParams;
import com.taobao.android.dinamicx.expression.expr_v2.IDXFunction;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class SubStringBuiltin implements IDXFunction {
    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return AtomString.ATOM_EXT_substring;
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public DXExprVar call(DXRuntimeContext dXRuntimeContext, DXExprVar dXExprVar, int i, DXExprVar[] dXExprVarArr, DXFunctionParams dXFunctionParams) throws DXExprFunctionError {
        DXExprVar dXExprVar2;
        if (i == 0) {
            throw new DXExprFunctionError("argc == 0");
        }
        if (dXExprVar == null || !dXExprVar.isString() || dXExprVar.getString() == null) {
            throw new DXExprFunctionError("self is not string");
        }
        if (dXExprVarArr == null || dXExprVarArr.length != i) {
            throw new DXExprFunctionError("args == null || args.length != argc");
        }
        DXExprVar dXExprVar3 = dXExprVarArr[0];
        if (dXExprVar3 == null || !dXExprVar3.isInt()) {
            throw new DXExprFunctionError("start index is not int");
        }
        String string = dXExprVar.getString();
        long j = dXExprVar3.getInt();
        long length = string.length();
        if (i == 2 && (dXExprVar2 = dXExprVarArr[1]) != null && dXExprVar2.isInt()) {
            length = dXExprVar2.getInt();
        }
        if (length <= j) {
            j = length;
            length = j;
        }
        if (j < 0) {
            j = 0;
        }
        if (j >= string.length()) {
            return DXExprVar.ofString("");
        }
        if (length > string.length()) {
            return DXExprVar.ofString(string.substring((int) j));
        }
        return DXExprVar.ofString(string.substring((int) j, (int) length));
    }
}
