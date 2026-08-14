package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserToBindingXUnit extends DXAbsDinamicDataParser {

    /* JADX INFO: renamed from: AP */
    private static final String f71229AP = "ap";
    public static final long DX_PARSER_TOBINDINGXUNIT = 6677129169796262308L;

    /* JADX INFO: renamed from: NP */
    private static final String f71230NP = "np";

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        int iDip2px;
        if (objArr != null) {
            try {
                if (objArr.length == 1) {
                    Object obj = objArr[0];
                    if (obj instanceof Number) {
                        return Integer.valueOf(DXScreenTool.ap2px(dXRuntimeContext.getEngine(), DinamicXEngine.getApplicationContext(), ((Number) obj).floatValue()));
                    }
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (str.endsWith("ap")) {
                            iDip2px = DXScreenTool.ap2px(dXRuntimeContext.getEngine(), DinamicXEngine.getApplicationContext(), Float.parseFloat(str.substring(0, str.length() - 2)));
                        } else if (str.endsWith("np")) {
                            iDip2px = DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), Float.parseFloat(str.substring(0, str.length() - 2)));
                        } else {
                            return Integer.valueOf(DXScreenTool.ap2px(dXRuntimeContext.getEngine(), DinamicXEngine.getApplicationContext(), Float.valueOf(str).floatValue()));
                        }
                        return Integer.valueOf(iDip2px);
                    }
                    return 0;
                }
            } catch (Throwable unused) {
                return 0;
            }
        }
        return 0;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "toBindingXUnit";
    }
}
