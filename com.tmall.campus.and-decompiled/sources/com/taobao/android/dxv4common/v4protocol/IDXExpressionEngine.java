package com.taobao.android.dxv4common.v4protocol;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXExpressionEngine {
    void addCustomerFunction(IDXV4Function iDXV4Function);

    DXExpressionVar callFunction(DXRuntimeContext dXRuntimeContext, String str, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError;

    EngineResult run(DXRuntimeContext dXRuntimeContext, int i, IDXVariableProvider iDXVariableProvider, Map map);

    public static class EngineResult {
        public final String errorMsg;
        public final DXExpressionVar result;
        public final boolean success;

        public EngineResult(boolean z, String str, DXExpressionVar dXExpressionVar) {
            this.success = z;
            this.errorMsg = str;
            this.result = dXExpressionVar;
        }

        public String toString() {
            return "EngineResult{success=" + this.success + ", errorMsg='" + this.errorMsg + DinamicTokenizer.TokenSQ + ", result=" + this.result + DinamicTokenizer.TokenRBR;
        }
    }
}
