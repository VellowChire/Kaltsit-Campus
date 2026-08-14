package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXLocalizedTextDataParser extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_LOCALIZEDTEXT = 9207027465889631337L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        Object obj;
        if (objArr == null || objArr.length == 0 || objArr[0] == null) {
            return null;
        }
        DXWidgetNode dXWidgetNodeFindRoot = findRoot(dXRuntimeContext.getWidgetNode());
        String string = objArr[0].toString();
        if (objArr.length > 1 && (obj = objArr[1]) != null) {
            return dXWidgetNodeFindRoot.getLanguageString(string, (String) obj);
        }
        return dXWidgetNodeFindRoot.getLanguageString(DXGlobalCenter.getIDXLanguageInterface().getLanguageConfigStr(), string);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "localizedText";
    }

    private DXWidgetNode findRoot(DXWidgetNode dXWidgetNode) {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
        if (dXWidgetNode == null || (dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode()) == null) {
            return null;
        }
        return ((dXWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) dXWidgetNodeQueryRootWidgetNode.getParentWidget()).get__StorageType() == 1) ? findRoot(dXWidgetNodeQueryRootWidgetNode.getParentWidget()) : dXWidgetNodeQueryRootWidgetNode;
    }
}
