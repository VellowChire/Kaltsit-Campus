package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserRecyclerDataIndex extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_RECYCLERDATAINDEX = -1158194156417975076L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext != null && dXRuntimeContext.getWidgetNode() != null) {
            DXWidgetNode widgetNode = dXRuntimeContext.getWidgetNode();
            DXWidgetNode parentWidget = widgetNode;
            while (parentWidget.getParentWidget() != null) {
                parentWidget = parentWidget.getParentWidget();
                if (parentWidget instanceof DXRecyclerLayout) {
                    return Integer.valueOf(((DXRecyclerLayout) parentWidget).getDataIndex(widgetNode));
                }
            }
            return -1;
        }
        return -1;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "recyclerDataIndex";
    }
}
