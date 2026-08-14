package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.IDXHardwareInterface;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserDxDeviceLevel extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_DXDEVICELEVEL = 3863236816138429745L;
    public static final String PARAM_LEVEL_HIGH = "high";
    public static final String PARAM_LEVEL_LOW = "low";
    public static final String PARAM_LEVEL_MEDIUM = "medium";
    public static final String PARAM_LEVEL_UNKNOWN = "unknown";

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length == 0) {
            return Boolean.FALSE;
        }
        IDXHardwareInterface dxHardwareInterface = DXGlobalCenter.getDxHardwareInterface();
        if (dxHardwareInterface == null) {
            return Boolean.FALSE;
        }
        Object obj = objArr[0];
        if (!(obj instanceof String)) {
            return Boolean.FALSE;
        }
        String lowerCase = ((String) obj).toLowerCase();
        try {
            int deviceLevel = dxHardwareInterface.getDeviceLevel();
            if ("low".equals(lowerCase)) {
                return Boolean.valueOf(deviceLevel == 2);
            }
            if ("medium".equals(lowerCase)) {
                return Boolean.valueOf(deviceLevel == 1);
            }
            if ("high".equals(lowerCase)) {
                return Boolean.valueOf(deviceLevel == 0);
            }
            if ("unknown".equals(lowerCase)) {
                return Boolean.valueOf(deviceLevel == -1);
            }
            return Boolean.FALSE;
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "deviceLevel";
    }
}
