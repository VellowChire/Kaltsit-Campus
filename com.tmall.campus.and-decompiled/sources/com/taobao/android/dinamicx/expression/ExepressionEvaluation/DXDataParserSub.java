package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.expression.utils.DXNumArithmeticUtils;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserSub extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_SUB = 526946229;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        return DXNumArithmeticUtils.evalWithArgs(objArr, 2);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return AtomString.ATOM_EXT_sub;
    }
}
