package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.DXMethodNode;
import com.taobao.android.dinamicx.expression.DXNumberUtil;
import com.taobao.android.dinamicx.expression.parser.DXAbsFastReturnDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserTriple extends DXAbsFastReturnDinamicDataParser {
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsFastReturnDinamicDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext, DXMethodNode.DXBoolean dXBoolean, int i) {
        if (dXRuntimeContext != null && dXRuntimeContext.isOpenNewFastReturnLogic() && i == 0) {
            if (DXNumberUtil.parseBoolean(objArr[0])) {
                return null;
            }
            dXBoolean.value = false;
            dXBoolean.skipIndex = 1;
        }
        if (i < 1) {
            return null;
        }
        if (i == 1) {
            if (!DXNumberUtil.parseBoolean(objArr[0])) {
                return null;
            }
            dXBoolean.value = true;
            return objArr[1];
        }
        dXBoolean.value = true;
        if (i == 2) {
            return objArr[2];
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return DinamicConstant.TRIPLE_PREFIX;
    }
}
