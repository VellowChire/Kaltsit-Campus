package com.taobao.android.dxcommon.func;

import com.taobao.android.dxcommon.expression.DXNanoExprEngine;
import com.taobao.android.dxcommon.func.model.DXFuncModel;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;

/* JADX INFO: loaded from: classes6.dex */
public class DXFuncEngine {
    DXNanoExprEngine nanoExprEngine;

    public DXFuncEngine(DXNanoExprEngine dXNanoExprEngine) {
        this.nanoExprEngine = dXNanoExprEngine;
    }

    public DXExpressionVar invokeFunc(DXFuncModel dXFuncModel, DXExpressionVar[] dXExpressionVarArr, IDXFuncContext iDXFuncContext) {
        return new DXFuncVM(this.nanoExprEngine).invokeFunc(dXFuncModel, dXExpressionVarArr, iDXFuncContext);
    }
}
