package com.taobao.android.dinamicx_v4.expr.fuction.sys;

import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import com.taobao.android.megautils.KeyPathUtils;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class DXRuntimeDataFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "runtimeData";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f7 A[SYNTHETIC] */
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        byte b;
        if (dXExpressionVarArr == null || dXExpressionVarArr.length != 2 || dXExpressionVar == null) {
            return DXExpressionVar.ofMap(dXRuntimeContext.getData());
        }
        DXExpressionVar dXExpressionVar2 = dXExpressionVarArr[0];
        String string = (dXExpressionVar2 == null || !dXExpressionVar2.isString()) ? "" : dXExpressionVarArr[0].getString();
        StringTokenizer stringTokenizer = new StringTokenizer(TextUtils.isEmpty(string) ? dXExpressionVarArr[1].getString() : string + "." + dXExpressionVarArr[1].getString(), KeyPathUtils.DELIMITER, false);
        Object data = dXRuntimeContext;
        while (stringTokenizer.hasMoreElements()) {
            try {
                String strNextToken = stringTokenizer.nextToken();
                if (data instanceof Map) {
                    data = ((Map) data).get(strNextToken);
                } else if (data instanceof List) {
                    data = ((List) data).get(Integer.parseInt(strNextToken));
                } else if (data instanceof DXRuntimeContext) {
                    String lowerCase = strNextToken.toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -1868067350:
                            b = lowerCase.equals(DinamicConstant.SUBDATA_PREFIX) ? (byte) 1 : (byte) -1;
                            if (b != 0) {
                                return DXExpressionVar.ofInt(((DXRuntimeContext) data).getSubdataIndex());
                            }
                            if (b == 1) {
                                data = ((DXRuntimeContext) data).getSubData();
                            } else if (b == 2) {
                                data = ((DXRuntimeContext) data).getRootView().getData();
                            } else if (b == 3) {
                                data = !(dXRuntimeContext.getWidgetNode() instanceof DXLayout) ? null : ((DXLayout) dXRuntimeContext.getWidgetNode()).getListData();
                            } else {
                                data = dXRuntimeContext.getData();
                            }
                            break;
                            break;
                        case -263078616:
                            if (lowerCase.equals("subdataindex")) {
                                b = 0;
                            }
                            if (b != 0) {
                            }
                            break;
                        case -166383732:
                            if (lowerCase.equals("rootdata")) {
                                b = 2;
                            }
                            if (b != 0) {
                            }
                            break;
                        case 3076010:
                            if (lowerCase.equals("data")) {
                                b = 4;
                            }
                            if (b != 0) {
                            }
                            break;
                        case 1346117960:
                            if (lowerCase.equals("listdata")) {
                                b = 3;
                            }
                            if (b != 0) {
                            }
                            break;
                        default:
                            if (b != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            } catch (Exception e) {
                throw new DXExprFunctionError(e);
            }
        }
        if (data == null) {
            return DXExpressionVar.ofNull();
        }
        return DXExpressionVar.ofJavaObject(data);
    }
}
