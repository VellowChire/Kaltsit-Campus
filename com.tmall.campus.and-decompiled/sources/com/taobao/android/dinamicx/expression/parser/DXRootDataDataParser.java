package com.taobao.android.dinamicx.expression.parser;

import com.taobao.android.dinamicx.DXRuntimeContext;

/* JADX INFO: loaded from: classes6.dex */
public class DXRootDataDataParser extends DXExpressionParser {
    public static final long DX_PARSER_ROOTDATA = 6173462809577930310L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXExpressionParser
    public Object getData(DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null || dXRuntimeContext.getRootView() == null) {
            return null;
        }
        return dXRuntimeContext.getRootView().getData();
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "rootData";
    }
}
