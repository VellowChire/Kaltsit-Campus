package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserRecyclerCurrentPosition extends DXAbsDinamicDataParser {
    public static final long DX_DATA_PARSER_RECYCLER_CURRENT_POSITION = -4732527849534416472L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode expandWidgetNode;
        int scrollPosition = -1;
        if (objArr == null || objArr.length < 2 || dXRuntimeContext == null) {
            return -1;
        }
        Object obj = objArr[1];
        if (obj instanceof String) {
            String str = (String) obj;
            DXRootView rootView = dXRuntimeContext.getRootView();
            if (rootView != null && (expandWidgetNode = rootView.getExpandWidgetNode()) != null) {
                DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode.queryWidgetNodeByUserId(str);
                if (dXWidgetNodeQueryWidgetNodeByUserId instanceof DXRecyclerLayout) {
                    scrollPosition = ((DXRecyclerLayout) dXWidgetNodeQueryWidgetNodeByUserId).getScrollPosition();
                }
            }
        }
        return Integer.valueOf(scrollPosition);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "recyclerCurrentPosition";
    }
}
