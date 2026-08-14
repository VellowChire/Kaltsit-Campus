package com.taobao.android.dinamicx.expression.parser;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXV3WrapperLayout;

/* JADX INFO: loaded from: classes6.dex */
public class DXListDataDataParser extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_LISTDATA = 4399723831998020670L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext.getWidgetNode() instanceof DXLayout) {
            return ((DXLayout) dXRuntimeContext.getWidgetNode()).getListData();
        }
        if (dXRuntimeContext.getWidgetNode() instanceof DXV3WrapperLayout) {
            return ((DXV3WrapperLayout) dXRuntimeContext.getWidgetNode()).getListData();
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "listData";
    }
}
