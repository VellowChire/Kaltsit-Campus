package com.alibaba.android.ultron.trade.dinamicx3.parser;

import android.text.TextUtils;
import com.alibaba.android.ultron.trade.dinamicx3.ParserExceptionHelp;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.weex_framework.common.MUSConfig;

/* JADX INFO: loaded from: classes2.dex */
public class TDPlatform extends DXAbsDinamicDataParser {
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        try {
            return delegateEvalWithArgs(objArr, dXRuntimeContext);
        } catch (Exception unused) {
            return null;
        }
    }

    private Object delegateEvalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) throws Exception {
        String strDealOperationList = ParserExceptionHelp.dealOperationList(objArr, 1, new Class[]{String.class});
        if (!TextUtils.isEmpty(strDealOperationList)) {
            throw new RuntimeException(strDealOperationList);
        }
        if (MUSConfig.ANDROID.equalsIgnoreCase(((String) objArr[0]).trim())) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
