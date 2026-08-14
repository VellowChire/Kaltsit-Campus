package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import android.content.Context;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserDxDefaultScale extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_DXDEFAULTSCALE = -6138832447406711913L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[0];
        Context context = dXRuntimeContext.getEngine().getCurrentActivity() == null ? dXRuntimeContext.getContext() : dXRuntimeContext.getEngine().getCurrentActivity();
        if (DXScreenConfig.enableScale(DXScreenConfig.getScreenConfig(dXRuntimeContext.getEngine()))) {
            try {
                return Integer.valueOf(DXScreenTool.px2ap(dXRuntimeContext.getEngine(), context, DXScreenTool.getScreenWidth(context) * (Float.parseFloat(obj.toString()) / 375.0f)));
            } catch (Exception unused) {
                return 0;
            }
        }
        return Float.valueOf(Float.parseFloat(obj.toString()));
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "dxDefaultScale";
    }
}
