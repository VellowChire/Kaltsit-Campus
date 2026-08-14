package com.taobao.android.dinamicx.expression.expr_v2.builtin;

import android.text.TextUtils;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.expr_v2.DXFunctionParams;
import com.taobao.android.dinamicx.expression.expr_v2.IDXFunctionObject;

/* JADX INFO: loaded from: classes6.dex */
public class MathBuiltin implements IDXFunctionObject {
    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunctionObject
    public DXExprVar call(DXRuntimeContext dXRuntimeContext, DXExprVar dXExprVar, int i, DXExprVar[] dXExprVarArr, String str, DXFunctionParams dXFunctionParams) throws DXExprFunctionError {
        if (i == 0) {
            throw new DXExprFunctionError("argc == 0");
        }
        if (dXExprVarArr == null || dXExprVarArr.length != i) {
            throw new DXExprFunctionError("args == null || args.length != argc");
        }
        if (TextUtils.isEmpty(str)) {
            throw new DXExprFunctionError("function is null");
        }
        str.hashCode();
        switch (str) {
            case "abs":
                return abs(dXExprVarArr);
            case "exp":
                return exp(dXExprVarArr);
            case "max":
                return max(i, dXExprVarArr);
            case "min":
                return min(i, dXExprVarArr);
            case "ceil":
                return ceil(dXExprVarArr);
            case "floor":
                return floor(dXExprVarArr);
            case "round":
                return round(dXExprVarArr);
            default:
                throw new DXExprFunctionError("can not find function on Math:" + str);
        }
    }

    private DXExprVar round(DXExprVar[] dXExprVarArr) throws DXExprFunctionError {
        DXExprVar dXExprVar = dXExprVarArr[0];
        if (dXExprVar == null || !dXExprVar.isNumber()) {
            throw new DXExprFunctionError("args[0] not number");
        }
        return DXExprVar.ofInt(Math.round(dXExprVar.asNumber()));
    }

    private DXExprVar max(int i, DXExprVar[] dXExprVarArr) throws DXExprFunctionError {
        DXExprVar dXExprVar = null;
        for (int i2 = 0; i2 < i; i2++) {
            DXExprVar dXExprVar2 = dXExprVarArr[i2];
            if (dXExprVar2 == null || !dXExprVar2.isNumber()) {
                throw new DXExprFunctionError("args[" + i2 + "] not number");
            }
            if (dXExprVar == null || dXExprVar.asNumber() < dXExprVar2.asNumber()) {
                dXExprVar = dXExprVar2;
            }
        }
        return dXExprVar;
    }

    private DXExprVar min(int i, DXExprVar[] dXExprVarArr) throws DXExprFunctionError {
        DXExprVar dXExprVar = null;
        for (int i2 = 0; i2 < i; i2++) {
            DXExprVar dXExprVar2 = dXExprVarArr[i2];
            if (dXExprVar2 == null || !dXExprVar2.isNumber()) {
                throw new DXExprFunctionError("args[" + i2 + "] not number");
            }
            if (dXExprVar == null || dXExprVar.asNumber() > dXExprVar2.asNumber()) {
                dXExprVar = dXExprVar2;
            }
        }
        return dXExprVar;
    }

    private DXExprVar floor(DXExprVar[] dXExprVarArr) throws DXExprFunctionError {
        DXExprVar dXExprVar = dXExprVarArr[0];
        if (dXExprVar == null || !dXExprVar.isNumber()) {
            throw new DXExprFunctionError("args[0] not number");
        }
        return DXExprVar.ofInt((int) Math.floor(dXExprVar.asNumber()));
    }

    private DXExprVar abs(DXExprVar[] dXExprVarArr) throws DXExprFunctionError {
        DXExprVar dXExprVar = dXExprVarArr[0];
        if (dXExprVar == null || !dXExprVar.isNumber()) {
            throw new DXExprFunctionError("args[0] not number");
        }
        if (dXExprVar.isInt()) {
            return DXExprVar.ofInt(Math.abs(dXExprVar.getInt()));
        }
        return DXExprVar.ofFloat(Math.abs(dXExprVar.getFloat()));
    }

    private DXExprVar ceil(DXExprVar[] dXExprVarArr) throws DXExprFunctionError {
        DXExprVar dXExprVar = dXExprVarArr[0];
        if (dXExprVar == null || !dXExprVar.isNumber()) {
            throw new DXExprFunctionError("args[0] not number");
        }
        return DXExprVar.ofInt((int) Math.ceil(dXExprVar.asNumber()));
    }

    private DXExprVar exp(DXExprVar[] dXExprVarArr) throws DXExprFunctionError {
        DXExprVar dXExprVar = dXExprVarArr[0];
        if (dXExprVar == null || !dXExprVar.isNumber()) {
            throw new DXExprFunctionError("args[0] not number");
        }
        return DXExprVar.ofFloat(Math.exp(dXExprVar.asNumber()));
    }
}
