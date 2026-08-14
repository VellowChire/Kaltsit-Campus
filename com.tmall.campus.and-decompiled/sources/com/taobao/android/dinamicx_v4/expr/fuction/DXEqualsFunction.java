package com.taobao.android.dinamicx_v4.expr.fuction;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx_v4.expr.fuction.string.DXCompareToFunction;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXEqualsFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "equals";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        boolean zEquals = false;
        if (dXExpressionVarArr == null || dXExpressionVarArr.length != 1 || dXExpressionVar == null) {
            return DXExpressionVar.ofBool(false);
        }
        try {
            DXExpressionVar dXExpressionVar2 = dXExpressionVarArr[0];
            if (dXExpressionVar.getType() == dXExpressionVar2.getType()) {
                switch (dXExpressionVar.getType()) {
                    case 1:
                        zEquals = true;
                        break;
                    case 2:
                        if (dXExpressionVar.getInt() == dXExpressionVar2.getInt()) {
                        }
                        break;
                    case 3:
                        if (DXCompareToFunction.doubleCompare(dXExpressionVar.getDouble(), dXExpressionVar2.convertToDouble()) == 0) {
                            zEquals = true;
                        }
                        break;
                    case 4:
                        if (dXExpressionVar.getBool() == dXExpressionVar2.getBool()) {
                            zEquals = true;
                        }
                        break;
                    case 5:
                        zEquals = dXExpressionVar.getString().equals(dXExpressionVar2.getString());
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        zEquals = dXExpressionVar.isSameObject(dXExpressionVar2);
                        break;
                    default:
                        throw new DXExprFunctionError("equals invalid type");
                }
            }
            return DXExpressionVar.ofBool(zEquals);
        } catch (Exception e) {
            throw new DXExprFunctionError(e);
        }
    }
}
