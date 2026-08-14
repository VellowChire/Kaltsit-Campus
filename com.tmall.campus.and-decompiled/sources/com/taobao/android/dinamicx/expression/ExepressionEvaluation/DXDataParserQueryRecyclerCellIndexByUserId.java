package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import android.text.TextUtils;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserQueryRecyclerCellIndexByUserId extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_QUERYRECYCLERCELLINDEXBYUSERID = 2161714594209669644L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode dXWidgetNodeQueryWTByUserId;
        if (dXRuntimeContext == null || dXRuntimeContext.getWidgetNode() == null) {
            return -1;
        }
        if (objArr == null || objArr.length != 2) {
            return -2;
        }
        Object obj = objArr[0];
        if (obj == null) {
            return -20;
        }
        if (objArr[1] == null) {
            return -21;
        }
        String string = obj.toString();
        if (TextUtils.isEmpty(string)) {
            return -3;
        }
        DXRootView rootView = dXRuntimeContext.getRootView();
        if (rootView == null) {
            return -4;
        }
        DXWidgetNode expandWidgetNode = rootView.getExpandWidgetNode();
        if (expandWidgetNode == null) {
            return -5;
        }
        if (DXConfigCenter.useNewQueryNodeByIdBiztype(expandWidgetNode.getDXRuntimeContext())) {
            dXWidgetNodeQueryWTByUserId = expandWidgetNode.queryWidgetNodeByUserId(string);
        } else {
            dXWidgetNodeQueryWTByUserId = expandWidgetNode.queryWTByUserId(string);
        }
        if (!(dXWidgetNodeQueryWTByUserId instanceof DXRecyclerLayout)) {
            return -7;
        }
        String string2 = objArr[1].toString();
        if (TextUtils.isEmpty(string2)) {
            return -8;
        }
        int cellIndexByTemplateUserId = ((DXRecyclerLayout) dXWidgetNodeQueryWTByUserId).getCellIndexByTemplateUserId(string2);
        if (cellIndexByTemplateUserId < 0) {
            return -9;
        }
        return Integer.valueOf(cellIndexByTemplateUserId);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "queryRecyclerCellIndexByUserId";
    }
}
