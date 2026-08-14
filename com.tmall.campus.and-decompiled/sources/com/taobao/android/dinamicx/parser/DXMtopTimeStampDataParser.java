package com.taobao.android.dinamicx.parser;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import mtopsdk.mtop.global.SDKUtils;

/* JADX INFO: loaded from: classes6.dex */
public class DXMtopTimeStampDataParser extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_MTOPTIMESTAMP = -4910321926597179039L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        return String.valueOf(SDKUtils.getCorrectionTimeMillis());
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "mtopTimeStamp";
    }
}
