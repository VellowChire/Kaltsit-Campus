package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.DXV3VariableInfo;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserGetVariable extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_GETVARIABLE = 6682077146294913393L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        DXV3VariableInfo dxv3VariableInfo;
        if (objArr != null && objArr.length != 0) {
            String strValueOf = String.valueOf(objArr[0]);
            obj = objArr.length == 2 ? objArr[1] : null;
            DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXRuntimeContext.getWidgetNode().queryRootWidgetNode();
            if (dXWidgetNodeQueryRootWidgetNode == null || (dxv3VariableInfo = dXWidgetNodeQueryRootWidgetNode.getDxv3VariableInfo()) == null) {
                return obj;
            }
            Object dataValue = dxv3VariableInfo.getDataValue(strValueOf, dXRuntimeContext);
            if (dataValue != null && !(dataValue instanceof DXV3VariableInfo.DXNULLObject)) {
                return dataValue;
            }
        }
        return obj;
    }
}
