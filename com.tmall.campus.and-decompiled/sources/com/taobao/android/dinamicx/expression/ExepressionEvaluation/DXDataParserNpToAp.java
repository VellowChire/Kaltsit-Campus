package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserNpToAp extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_NPTOAP = 9786929335827800L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr != null && objArr.length != 0) {
            try {
                return Integer.valueOf(DXScreenTool.px2ap(dXRuntimeContext.getEngine(), dXRuntimeContext.getContext(), DXScreenTool.dip2px(dXRuntimeContext.getContext(), Float.parseFloat(objArr[0].toString()))));
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "npToAp";
    }
}
