package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.DXV3VariableInfo;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserGetSubVariable extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_GET_SUB_VARIABLE = 8408886169094158494L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr != null && objArr.length != 0) {
            String strValueOf = String.valueOf(objArr[0]);
            obj = objArr.length == 2 ? objArr[1] : null;
            DXV3VariableInfo subdataVariableInfo = dXRuntimeContext.getSubdataVariableInfo();
            if (subdataVariableInfo == null) {
                return obj;
            }
            Object subDataValue = subdataVariableInfo.getSubDataValue(strValueOf, dXRuntimeContext);
            if (subDataValue != null && !(subDataValue instanceof DXV3VariableInfo.DXNULLObject)) {
                return subDataValue;
            }
        }
        return obj;
    }
}
