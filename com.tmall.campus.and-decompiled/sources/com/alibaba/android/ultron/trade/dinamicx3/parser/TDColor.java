package com.alibaba.android.ultron.trade.dinamicx3.parser;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.dinamicx3.tools.ParserExceptionTools;
import com.alibaba.android.ultron.trade.utils.ColorUtils;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.ultron.common.utils.UnifyLog;

/* JADX INFO: loaded from: classes2.dex */
public class TDColor extends DXAbsDinamicDataParser {
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        try {
            return delegateEvalWithArgs(objArr, dXRuntimeContext);
        } catch (Exception e) {
            UnifyLog.m78505e("tdcolor", String.valueOf(objArr), e.toString(), String.valueOf(dXRuntimeContext));
            return null;
        }
    }

    public final Object delegateEvalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) throws Exception {
        String strDealOperationList = ParserExceptionTools.dealOperationList(objArr, 2, new Class[]{null, String.class});
        if (!TextUtils.isEmpty(strDealOperationList)) {
            throw new RuntimeException(strDealOperationList);
        }
        Object obj = objArr[0];
        String str = (String) objArr[1];
        if (obj == null) {
            return str;
        }
        String string = obj.toString();
        if (ColorUtils.parseColor(string, 0) == 0) {
            return str;
        }
        if (string.startsWith("#")) {
            return string;
        }
        return string + "#";
    }
}
