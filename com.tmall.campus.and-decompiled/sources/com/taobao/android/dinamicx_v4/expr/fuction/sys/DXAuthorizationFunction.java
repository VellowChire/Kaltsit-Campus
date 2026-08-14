package com.taobao.android.dinamicx_v4.expr.fuction.sys;

import androidx.core.app.NotificationManagerCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXAuthorizationFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr != null && dXExpressionVarArr.length != 1 && dXExpressionVarArr[0].isString() && dXExpressionVarArr[0].getString().equalsIgnoreCase(RemoteMessageConst.NOTIFICATION)) {
            try {
                return DXExpressionVar.ofBool(NotificationManagerCompat.from(dXRuntimeContext.getContext()).areNotificationsEnabled());
            } catch (Exception unused) {
                return DXExpressionVar.ofBool(false);
            }
        }
        return DXExpressionVar.ofBool(false);
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "authorization";
    }
}
