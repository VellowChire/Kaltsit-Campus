package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.IDXLanguageInterface;
import java.util.Arrays;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class ParserIsLanguageDXDataParse extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_ISLANGUAGE = -63944323374154486L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length == 0) {
            return Boolean.FALSE;
        }
        IDXLanguageInterface iDXLanguageInterface = DXGlobalCenter.getIDXLanguageInterface();
        if (iDXLanguageInterface == null) {
            return Boolean.FALSE;
        }
        Object obj = objArr[0];
        if (obj instanceof String) {
            return Boolean.valueOf(Arrays.toString(((String) obj).split(SymbolExpUtil.SYMBOL_COMMA)).contains(iDXLanguageInterface.getLanguageConfigStr()));
        }
        return Boolean.FALSE;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "isLanguage";
    }
}
