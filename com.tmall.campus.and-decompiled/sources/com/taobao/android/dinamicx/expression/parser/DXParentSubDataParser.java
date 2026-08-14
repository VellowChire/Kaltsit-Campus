package com.taobao.android.dinamicx.expression.parser;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXLayout;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class DXParentSubDataParser extends DXAbsDinamicDataParser {
    private static final String DELIMITER = " .[]";
    public static final long DX_PARSER_PARENTSUBDATA = -1943779674642760869L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        Object parentData = getParentData(dXRuntimeContext);
        if (parentData == null) {
            return null;
        }
        if (objArr != null && objArr.length != 0) {
            if (objArr.length > 1) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer((String) obj, " .[]", false);
            while (stringTokenizer.hasMoreTokens()) {
                parentData = getValue(dXRuntimeContext, parentData, stringTokenizer.nextToken());
            }
        }
        return parentData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object getParentData(DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode widgetNode;
        DXWidgetNode parentWidget;
        if (dXRuntimeContext == null || (widgetNode = dXRuntimeContext.getWidgetNode()) == null || (parentWidget = widgetNode.getParentWidget()) == 0) {
            return null;
        }
        if (((IDXLayout) parentWidget).isHandleListData()) {
            return parentWidget.getDXRuntimeContext().getSubData();
        }
        return getParentData(parentWidget.getDXRuntimeContext());
    }

    private Object getValue(DXRuntimeContext dXRuntimeContext, Object obj, String str) {
        if (obj == null || str == null) {
            return null;
        }
        return DXDataUtil.getValue(dXRuntimeContext, obj, str);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "parentSubdata";
    }
}
