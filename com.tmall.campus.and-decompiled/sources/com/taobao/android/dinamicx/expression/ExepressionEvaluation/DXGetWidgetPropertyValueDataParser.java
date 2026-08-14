package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import android.text.TextUtils;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.IDXNodePropProvider;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: classes6.dex */
public class DXGetWidgetPropertyValueDataParser extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_GETWIDGETPROPERTYVALUE = 1720632590440773916L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode widgetNode;
        IDXBuilderWidgetNode iDXBuilderWidgetNodeQueryRootWidgetNode;
        Object nodePropByKey;
        DXRootView rootView;
        DXWidgetNode expandWidgetNode;
        if (objArr == null || objArr.length < 2 || objArr[1] == null) {
            return null;
        }
        Object obj = objArr[0];
        String str = (!(obj instanceof String) || TextUtils.isEmpty((CharSequence) obj)) ? "" : (String) obj;
        Object obj2 = objArr[1];
        String str2 = obj2 instanceof String ? (String) obj2 : "";
        Object obj3 = objArr.length >= 3 ? objArr[2] : null;
        if (TextUtils.isEmpty(str2) || (widgetNode = dXRuntimeContext.getWidgetNode()) == null) {
            return obj3;
        }
        if (TextUtils.isEmpty(str) || str.equals(widgetNode.getUserId())) {
            iDXBuilderWidgetNodeQueryRootWidgetNode = widgetNode;
        } else {
            iDXBuilderWidgetNodeQueryRootWidgetNode = widgetNode.queryWidgetNodeByUserId(str);
            if (iDXBuilderWidgetNodeQueryRootWidgetNode == null && widgetNode.getDXRuntimeContext() != null && (rootView = widgetNode.getDXRuntimeContext().getRootView()) != null && (expandWidgetNode = rootView.getExpandWidgetNode()) != null) {
                iDXBuilderWidgetNodeQueryRootWidgetNode = expandWidgetNode.queryWidgetNodeByUserId(str);
            }
        }
        if (ProtocolConst.KEY_ROOT.equals(str) && iDXBuilderWidgetNodeQueryRootWidgetNode == null) {
            iDXBuilderWidgetNodeQueryRootWidgetNode = widgetNode.queryRootWidgetNode();
        }
        return ((iDXBuilderWidgetNodeQueryRootWidgetNode instanceof IDXNodePropProvider) && (nodePropByKey = ((IDXNodePropProvider) iDXBuilderWidgetNodeQueryRootWidgetNode).getNodePropByKey(str2)) != null) ? nodePropByKey : obj3;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "getWidgetPropertyValue";
    }
}
