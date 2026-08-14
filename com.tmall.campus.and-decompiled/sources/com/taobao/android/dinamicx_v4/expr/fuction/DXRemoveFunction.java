package com.taobao.android.dinamicx_v4.expr.fuction;

import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXRemoveFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return EngineStorageAbility.API_REMOVE;
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr == null || dXExpressionVarArr.length != 1 || dXExpressionVar == null) {
            return DXExpressionVar.ofNull();
        }
        try {
            DXExpressionVar dXExpressionVar2 = dXExpressionVarArr[0];
            int type = dXExpressionVar.getType();
            if (type == 6) {
                return DXExpressionVar.ofJavaObject(Boolean.valueOf(dXExpressionVar.getArray().remove(dXExpressionVar2.getValue())));
            }
            if (type == 7) {
                Object objRemove = dXExpressionVar.getMap().remove(dXExpressionVar2.getString());
                if (objRemove == null) {
                    return DXExpressionVar.ofNull();
                }
                return DXExpressionVar.ofJavaObject(objRemove);
            }
            throw new DXExprFunctionError("remove type has not size func type:" + type);
        } catch (Exception e) {
            throw new DXExprFunctionError(e);
        }
    }
}
