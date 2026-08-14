package com.taobao.android.dinamicx_v4.expr;

import android.util.Log;
import android.util.SparseArray;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dxv4common.model.node.DXV4Properties;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import com.taobao.android.dxv4common.v4protocol.IDXVariableProvider;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXExpressionEngine implements IDXExpressionEngine {
    private final DXExpressionFunctionManager mFunctionManager = new DXExpressionFunctionManager();

    @Override // com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine
    public IDXExpressionEngine.EngineResult run(DXRuntimeContext dXRuntimeContext, int i, IDXVariableProvider iDXVariableProvider, Map map) {
        DXV4Properties dxv4Properties;
        try {
            dxv4Properties = dXRuntimeContext.getWidgetNode().getDxv4Properties();
        } catch (Throwable th) {
            th = th;
        }
        try {
            DXExpressionVM dXExpressionVM = new DXExpressionVM(this.mFunctionManager);
            dXExpressionVM.setPrintCode(DinamicXEngine.isDebug());
            SparseArray<byte[]> exprGroupArray = dxv4Properties.getExprGroupArray();
            SparseArray<Object> constantContent = dxv4Properties.getConstantContent();
            if (dXExpressionVM.isPrintCode()) {
                DXLog.m78477e("dx_v4_expression", "expr start index = " + i);
            }
            DXExpressionVar dXExpressionVarRun = dXExpressionVM.run(dXRuntimeContext, exprGroupArray.get(i), constantContent, iDXVariableProvider, map);
            if (dXExpressionVM.isPrintCode()) {
                String[] strArr = new String[1];
                StringBuilder sb = new StringBuilder();
                sb.append("expr result index:");
                sb.append(i);
                sb.append(" type:");
                sb.append(dXExpressionVarRun.getType());
                sb.append(" value:");
                sb.append(dXExpressionVarRun.getValue() == null ? "null" : dXExpressionVarRun.getValue().toString());
                strArr[0] = sb.toString();
                DXLog.m78477e("dx_v4_expression", strArr);
            }
            return new IDXExpressionEngine.EngineResult(true, "", dXExpressionVarRun);
        } catch (Throwable th2) {
            th = th2;
            DXTemplateItem dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("表达式执行异常 templateItem info:");
            sb2.append(dxTemplateItem != null ? dxTemplateItem.toString() : "null");
            sb2.append(" expr index:");
            sb2.append(i);
            String str = sb2.toString() + TextNode.PADDING_TEXT + Log.getStackTraceString(th);
            DXLog.m78473e(str);
            return new IDXExpressionEngine.EngineResult(false, str, null);
        }
    }

    @Override // com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine
    public void addCustomerFunction(IDXV4Function iDXV4Function) {
        if (iDXV4Function == null) {
            return;
        }
        this.mFunctionManager.registerFunction(iDXV4Function);
    }

    @Override // com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine
    public DXExpressionVar callFunction(DXRuntimeContext dXRuntimeContext, String str, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        DXExpressionVar funcByName = this.mFunctionManager.getFuncByName(str);
        if (funcByName != null) {
            try {
                return funcByName.getFunction().execute(dXRuntimeContext, dXExpressionVar, i, dXExpressionVarArr, map);
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        }
        return DXExpressionVar.ofNull();
    }
}
