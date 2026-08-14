package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.DXNumberUtil;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.expression.utils.DXNumCompareUtils;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserMin extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_MIN = 523351935;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        Object objEvalWithArgs = DXNumCompareUtils.evalWithArgs(objArr, 1);
        if (!(objEvalWithArgs instanceof Boolean)) {
            return null;
        }
        if (((Boolean) objEvalWithArgs).booleanValue()) {
            return DXNumberUtil.parseObjToNumber(objArr[1]);
        }
        return DXNumberUtil.parseObjToNumber(objArr[0]);
    }
}
