package com.taobao.android.dinamicx.expression.expr_v2.builtin;

import com.alibaba.fastjson.JSONArray;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.expr_v2.DXFunctionParams;
import com.taobao.android.dinamicx.expression.expr_v2.IDXFunction;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class ArraySliceBuiltin implements IDXFunction {
    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return AtomString.ATOM_EXT_slice;
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public DXExprVar call(DXRuntimeContext dXRuntimeContext, DXExprVar dXExprVar, int i, DXExprVar[] dXExprVarArr, DXFunctionParams dXFunctionParams) throws DXExprFunctionError {
        DXExprVar dXExprVar2;
        if (i == 0) {
            throw new DXExprFunctionError("argc == 0");
        }
        if (dXExprVar == null || !dXExprVar.isArray() || dXExprVar.getArray() == null) {
            throw new DXExprFunctionError("self is not array");
        }
        if (dXExprVarArr == null || dXExprVarArr.length != i) {
            throw new DXExprFunctionError("args == null || args.length != argc");
        }
        DXExprVar dXExprVar3 = dXExprVarArr[0];
        if (dXExprVar3 == null || !dXExprVar3.isInt()) {
            throw new DXExprFunctionError("start index is not int");
        }
        JSONArray array = dXExprVar.getArray();
        long j = dXExprVar3.getInt();
        if (j >= array.size() || j < 0) {
            return DXExprVar.ofArray(new JSONArray());
        }
        long size = array.size();
        if (i == 2 && (dXExprVar2 = dXExprVarArr[1]) != null && dXExprVar2.isInt()) {
            size = dXExprVar2.getInt();
        }
        if (size <= j) {
            return DXExprVar.ofArray(new JSONArray());
        }
        if (size > array.size()) {
            return DXExprVar.ofArray(new JSONArray(array.subList((int) j, array.size())));
        }
        return DXExprVar.ofArray(new JSONArray(array.subList((int) j, (int) size)));
    }
}
