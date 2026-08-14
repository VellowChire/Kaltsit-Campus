package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.IDXAbTestInterface;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserDxAB extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_DXAB = 33582044307L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        JSONObject jSONObject = new JSONObject();
        if (objArr != null && objArr.length > 1) {
            String string = objArr[0].toString();
            String string2 = objArr[1].toString();
            IDXAbTestInterface dXAbTestInterface = DXGlobalCenter.getDXAbTestInterface();
            if (dXAbTestInterface != null) {
                try {
                    jSONObject.putAll(dXAbTestInterface.getClientABInfo(string, string2));
                } catch (Throwable th) {
                    DXLog.m78477e("DXDataParserDxAB", "获取ABTest信息错误: \n" + th.getMessage());
                }
            }
        }
        return jSONObject;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "dxAB";
    }
}
