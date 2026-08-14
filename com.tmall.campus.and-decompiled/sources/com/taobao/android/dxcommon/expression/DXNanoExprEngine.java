package com.taobao.android.dxcommon.expression;

import androidx.annotation.RestrictTo;
import com.taobao.android.dinamicx_v4.expr.DXExpressionFunctionManager;
import com.taobao.android.dxcommon.DXNanoExprUserContext;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoExprEngine {
    private final DXExpressionFunctionManager mFunctionManager = new DXExpressionFunctionManager();
    private IDXExprGetFuncByName idxExprGetFuncByName = new IDXExprGetFuncByName() { // from class: com.taobao.android.dxcommon.expression.DXNanoExprEngine.1
        @Override // com.taobao.android.dxcommon.expression.IDXExprGetFuncByName
        public DXExpressionVar getFuncByName(String str) {
            return DXNanoExprEngine.this.mFunctionManager.getFuncByName(str);
        }
    };
    DXNanoExpressionVM dxNanoExpressionVM = new DXNanoExpressionVM();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public DXNanoExprEngine() {
    }

    public DXExpressionVar executeExpr(int i, IDXExprContext iDXExprContext, Map map, DXNanoExprUserContext dXNanoExprUserContext) {
        return this.dxNanoExpressionVM.executeExpr(i, iDXExprContext, map, this.idxExprGetFuncByName, dXNanoExprUserContext);
    }

    public void addCustomerFunction(IDXV4Function iDXV4Function) {
        if (iDXV4Function == null) {
            return;
        }
        this.mFunctionManager.registerFunction(iDXV4Function);
    }
}
