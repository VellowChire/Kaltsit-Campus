package com.taobao.android.dxcommon.expression;

import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx_v4.expr.DXExpressionUtil;
import com.taobao.android.dinamicx_v4.expr.fuction.string.DXCompareToFunction;
import com.taobao.android.dxcommon.DXNanoExprUserContext;
import com.taobao.android.dxcommon.IDXRuntimeContext;
import com.taobao.android.dxcommon.expression.mega.DXCallMegaChainNodeOpImpl;
import com.taobao.android.dxcommon.expression.mega.DXKTEventChainRuntimeContextV3;
import com.taobao.android.dxcommon.expression.mega.IDXCallMegaRuntimeContext;
import com.taobao.android.dxcommon.func.model.DXFuncModel;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.model.variable.DXExpressionVarPool;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionFunctionManager;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoExpressionVM {
    public static final int API_3 = 3;
    private static final String DEBUG_FILE_PATH = "/data/local/tmp/.expressionVM";
    boolean reuseVar;
    private boolean mPrintCode = true;
    private boolean mActualRun = true;
    DXExpressionVarPool dxExpressionVarPool = new DXExpressionVarPool();

    public void setPrintCode(boolean z) {
        this.mPrintCode = z;
    }

    public boolean isPrintCode() {
        setPrintCode(isFilePrintCodeOpened());
        return this.mPrintCode;
    }

    public void setActualRun(boolean z) {
        this.mActualRun = z;
    }

    public DXExpressionVar executeExpr(int i, IDXExprContext iDXExprContext, Map map, IDXExprGetFuncByName iDXExprGetFuncByName, DXNanoExprUserContext dXNanoExprUserContext) {
        byte[] exprBytesByIndex = iDXExprContext.getExprBytesByIndex(i);
        if (exprBytesByIndex == null) {
            throw new RuntimeException("找不到 index " + i + "对应的表达式");
        }
        IDXRuntimeContext dXRuntimeContext = iDXExprContext.getDXRuntimeContext();
        if (iDXExprContext.getApiVersion() == 3) {
            return runV3(dXRuntimeContext, exprBytesByIndex, map, iDXExprContext, iDXExprGetFuncByName, dXNanoExprUserContext);
        }
        return DXExpressionVar.ofNull();
    }

    public DXExpressionVar runV3(IDXRuntimeContext iDXRuntimeContext, byte[] bArr, Map map, IDXExprContext iDXExprContext, IDXExprGetFuncByName iDXExprGetFuncByName, DXNanoExprUserContext dXNanoExprUserContext) {
        DXExprStack<DXExpressionVar> dXExprStack = new DXExprStack<>();
        if (bArr == null || bArr.length <= 0) {
            throw new DXExprException("DXNanoExpressionVM: empty expression bytes");
        }
        runLoop(iDXRuntimeContext, bArr, bArr.length, map, iDXExprContext, dXExprStack, iDXExprGetFuncByName, dXNanoExprUserContext);
        if (dXExprStack.size() == 1) {
            return dXExprStack.pop();
        }
        DXLog.m78477e("DXNanoExpressionVM", "mVarStack.size() != 1 " + dXExprStack.size());
        return DXExpressionVar.ofVoid();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x10e7  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x10ee A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void runLoop(IDXRuntimeContext iDXRuntimeContext, byte[] bArr, int i, Map map, IDXExprContext iDXExprContext, DXExprStack<DXExpressionVar> dXExprStack, IDXExprGetFuncByName iDXExprGetFuncByName, DXNanoExprUserContext dXNanoExprUserContext) {
        String str;
        DXExprStack<DXExpressionVar> dXExprStack2;
        IDXExprGetFuncByName iDXExprGetFuncByName2;
        char c;
        String str2;
        int i2;
        DXExprStack<DXExpressionVar> dXExprStack3;
        DXExpressionVar dXExpressionVarOfString;
        DXExpressionVar dXExpressionVarOfDouble;
        DXExpressionVar dXExpressionVarOfDouble2;
        DXExpressionVar dXExpressionVarOfDouble3;
        DXExpressionVar dXExpressionVarOfDouble4;
        int i3;
        DXExpressionVar dXExpressionVarOfBool;
        DXExpressionVar dXExpressionVarOfBool2;
        DXExpressionVar dXExpressionVarOfBool3;
        DXExpressionVar dXExpressionVarOfBool4;
        DXExprStack<DXExpressionVar> dXExprStack4;
        DXExpressionVar dXExpressionVarOfDouble5;
        DXExprStack<DXExpressionVar> dXExprStack5;
        DXExpressionVar[] dXExpressionVarArr;
        String str3;
        int i4;
        DXExprFunctionError e;
        DXExpressionVar[] dXExpressionVarArr2;
        int i5 = i;
        DXExprStack<DXExpressionVar> dXExprStack6 = dXExprStack;
        IDXExprGetFuncByName iDXExprGetFuncByName3 = iDXExprGetFuncByName;
        DXNanoExprUserContext dXNanoExprUserContext2 = dXNanoExprUserContext;
        char c2 = 0;
        int iB3toi = 0;
        while (iB3toi < i5) {
            byte b = bArr[iB3toi];
            int opCode = DXNanoExpressionOPCode.getOpCode(bArr, iB3toi);
            int opSize = DXNanoExpressionOPCode.getOpSize(opCode);
            String opName = DXNanoExpressionOPCode.getOpName(opCode);
            if (iB3toi + opSize + 1 > i5) {
                throw new DXExprException("DXNanoExpressionVM: Exceed End of code");
            }
            if (!this.mPrintCode) {
                str = "";
            } else {
                Object[] objArr = new Object[5];
                objArr[c2] = opName;
                objArr[1] = Byte.valueOf(b);
                objArr[2] = Integer.valueOf(iB3toi);
                objArr[3] = Integer.valueOf(dXExprStack.size());
                objArr[4] = dXExprStack6.size > 0 ? dXExprStack.peek().getValue() : DXRecyclerLayout.LOAD_MORE_EMPTY;
                str = String.format("OPName: %s OP_CODE: %d PC: %d  stackSize:%d TopStackValue: ", objArr);
            }
            String str4 = str;
            switch (b) {
                case 0:
                    i5 = i;
                    dXExprStack2 = dXExprStack6;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName3;
                    c = 0;
                    str2 = str4;
                    i2 = iB3toi;
                    if (this.mActualRun) {
                        throw new DXExprException("OP Invalid in pc:" + i2);
                    }
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                        throw new DXExprException("OP length error pc > length info:" + str2);
                    }
                    dXNanoExprUserContext2 = dXNanoExprUserContext;
                    c2 = c;
                    dXExprStack6 = dXExprStack2;
                    iDXExprGetFuncByName3 = iDXExprGetFuncByName2;
                    break;
                    break;
                case 1:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    int iB2toi = DXExpressionUtil.b2toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" const_id: %3d %s", Integer.valueOf(iB2toi), getStringValueFromConstant(iDXExprContext, iB2toi)));
                    }
                    if (this.mActualRun) {
                        iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                        dXExprStack2 = dXExprStack3;
                        DXExpressionVar funcByName = iDXExprGetFuncByName2.getFuncByName(getStringValueFromConstant(iDXExprContext, iB2toi));
                        if (funcByName != null) {
                            dXExprStack2.push(funcByName);
                        }
                    } else {
                        iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                        dXExprStack2 = dXExprStack3;
                    }
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 2:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    int iB2toi2 = DXExpressionUtil.b2toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" const_id: %3d %s", Integer.valueOf(iB2toi2), getStringValueFromConstant(iDXExprContext, iB2toi2)));
                    }
                    if (this.mActualRun) {
                        dXExprStack3.push(this.dxExpressionVarPool.ofString(getStringValueFromConstant(iDXExprContext, iB2toi2)));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 3:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.dxExpressionVarPool.releaseObject(dXExprStack.pop());
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 4:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        dXExprStack3.push(dXExprStack.peek());
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 5:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop2 = dXExprStack.pop();
                        dXExprStack3.push(doIndex(dXExpressionVarPop2, dXExpressionVarPop));
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop2);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 6:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    int iB2toi3 = DXExpressionUtil.b2toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" const_id: %d %s", Integer.valueOf(iB2toi3), getStringValueFromConstant(iDXExprContext, iB2toi3)));
                    }
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop3 = dXExprStack.pop();
                        dXExprStack3.push(doIndex(dXExpressionVarPop3, this.dxExpressionVarPool.ofString(getStringValueFromConstant(iDXExprContext, iB2toi3))));
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop3);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 7:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop4 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop5 = dXExprStack.pop();
                        if (dXExpressionVarPop5.isString() || dXExpressionVarPop4.isString()) {
                            dXExpressionVarOfString = this.dxExpressionVarPool.ofString(dXExpressionVarPop5.convertToString() + dXExpressionVarPop4.convertToString());
                        } else if (dXExpressionVarPop5.isDouble() || dXExpressionVarPop4.isDouble()) {
                            dXExpressionVarOfString = this.dxExpressionVarPool.ofDouble(dXExpressionVarPop5.convertToDouble() + dXExpressionVarPop4.convertToDouble());
                        } else if (dXExpressionVarPop5.isInt() || dXExpressionVarPop4.isInt()) {
                            dXExpressionVarOfString = this.dxExpressionVarPool.ofInt(dXExpressionVarPop5.convertToInt() + dXExpressionVarPop4.convertToInt());
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop5 + " + " + dXExpressionVarPop4);
                        }
                        dXExprStack3.push(dXExpressionVarOfString);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop5);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop4);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 8:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop6 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop7 = dXExprStack.pop();
                        if (dXExpressionVarPop7.isDouble() || dXExpressionVarPop6.isDouble()) {
                            dXExpressionVarOfDouble = this.dxExpressionVarPool.ofDouble(dXExpressionVarPop7.convertToDouble() - dXExpressionVarPop6.convertToDouble());
                        } else if (dXExpressionVarPop7.isInt() || dXExpressionVarPop6.isInt()) {
                            dXExpressionVarOfDouble = this.dxExpressionVarPool.ofInt(dXExpressionVarPop7.convertToInt() - dXExpressionVarPop6.convertToInt());
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop7 + " + " + dXExpressionVarPop6);
                        }
                        dXExprStack3.push(dXExpressionVarOfDouble);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop7);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop6);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 9:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop8 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop9 = dXExprStack.pop();
                        if (dXExpressionVarPop9.isDouble() || dXExpressionVarPop8.isDouble()) {
                            dXExpressionVarOfDouble2 = this.dxExpressionVarPool.ofDouble(dXExpressionVarPop9.convertToDouble() * dXExpressionVarPop8.convertToDouble());
                        } else if (dXExpressionVarPop9.isInt() || dXExpressionVarPop8.isInt()) {
                            dXExpressionVarOfDouble2 = this.dxExpressionVarPool.ofInt(dXExpressionVarPop9.convertToInt() * dXExpressionVarPop8.convertToInt());
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop9 + " * " + dXExpressionVarPop8);
                        }
                        dXExprStack3.push(dXExpressionVarOfDouble2);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop9);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop8);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 10:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop10 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop11 = dXExprStack.pop();
                        if (dXExpressionVarPop11.isDouble() || dXExpressionVarPop10.isDouble()) {
                            dXExpressionVarOfDouble3 = this.dxExpressionVarPool.ofDouble(dXExpressionVarPop11.convertToDouble() / dXExpressionVarPop10.convertToDouble());
                        } else if (dXExpressionVarPop11.isInt() || dXExpressionVarPop10.isInt()) {
                            dXExpressionVarOfDouble3 = this.dxExpressionVarPool.ofInt(dXExpressionVarPop11.getInt() / dXExpressionVarPop10.getInt());
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop11 + " / " + dXExpressionVarPop10);
                        }
                        dXExprStack3.push(dXExpressionVarOfDouble3);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop11);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop10);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 11:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop12 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop13 = dXExprStack.pop();
                        if (dXExpressionVarPop13.isInt()) {
                            dXExpressionVarOfDouble4 = this.dxExpressionVarPool.ofInt(((long) dXExpressionVarPop13.getInt()) % dXExpressionVarPop12.convertToInt());
                        } else if (dXExpressionVarPop13.isDouble()) {
                            dXExpressionVarOfDouble4 = this.dxExpressionVarPool.ofDouble(dXExpressionVarPop13.convertToInt() % dXExpressionVarPop12.convertToInt());
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop13 + " + " + dXExpressionVarPop12);
                        }
                        dXExprStack3.push(dXExpressionVarOfDouble4);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop13);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop12);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 12:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    int iB3toi2 = DXExpressionUtil.b3toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi2)));
                    }
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop14 = dXExprStack.pop();
                        i3 = !dXExpressionVarPop14.conditionBool() ? (iB3toi2 - opSize) - 1 : i2;
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop14);
                        iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                        dXExprStack2 = dXExprStack3;
                        iB3toi = i3 + opSize + 1;
                        if (iB3toi > i5) {
                        }
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 13:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    int iB3toi3 = DXExpressionUtil.b3toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi3)));
                    }
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop15 = dXExprStack.pop();
                        i3 = dXExpressionVarPop15.conditionBool() ? (iB3toi3 - opSize) - 1 : i2;
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop15);
                        iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                        dXExprStack2 = dXExprStack3;
                        iB3toi = i3 + opSize + 1;
                        if (iB3toi > i5) {
                        }
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 14:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop16 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop17 = dXExprStack.pop();
                        if (dXExpressionVarPop17.isInt()) {
                            dXExpressionVarOfBool = DXExpressionVar.ofBool(((long) dXExpressionVarPop17.getInt()) > dXExpressionVarPop16.convertToInt());
                        } else if (dXExpressionVarPop17.isDouble()) {
                            dXExpressionVarOfBool = DXExpressionVar.ofBool(DXCompareToFunction.doubleCompare(dXExpressionVarPop17.getDouble(), dXExpressionVarPop16.convertToDouble()) > 0);
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop17 + " > " + dXExpressionVarPop16);
                        }
                        dXExprStack3.push(dXExpressionVarOfBool);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop17);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop16);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 15:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop18 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop19 = dXExprStack.pop();
                        if (dXExpressionVarPop19.isInt()) {
                            dXExpressionVarOfBool2 = DXExpressionVar.ofBool(((long) dXExpressionVarPop19.getInt()) >= dXExpressionVarPop18.convertToInt());
                        } else if (dXExpressionVarPop19.isDouble()) {
                            dXExpressionVarOfBool2 = DXExpressionVar.ofBool(DXCompareToFunction.doubleCompare(dXExpressionVarPop19.getDouble(), dXExpressionVarPop18.convertToDouble()) >= 0);
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop19 + " >= " + dXExpressionVarPop18);
                        }
                        dXExprStack3.push(dXExpressionVarOfBool2);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop19);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop18);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 16:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop20 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop21 = dXExprStack.pop();
                        if (dXExpressionVarPop21.isInt()) {
                            dXExpressionVarOfBool3 = DXExpressionVar.ofBool(((long) dXExpressionVarPop21.getInt()) < dXExpressionVarPop20.convertToInt());
                        } else if (dXExpressionVarPop21.isDouble()) {
                            dXExpressionVarOfBool3 = DXExpressionVar.ofBool(DXCompareToFunction.doubleCompare(dXExpressionVarPop21.getDouble(), dXExpressionVarPop20.convertToDouble()) < 0);
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop21 + " > " + dXExpressionVarPop20);
                        }
                        dXExprStack3.push(dXExpressionVarOfBool3);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop21);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop20);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 17:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop22 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop23 = dXExprStack.pop();
                        if (dXExpressionVarPop23.isInt()) {
                            dXExpressionVarOfBool4 = DXExpressionVar.ofBool(((long) dXExpressionVarPop23.getInt()) <= dXExpressionVarPop22.convertToInt());
                        } else if (dXExpressionVarPop23.isDouble()) {
                            dXExpressionVarOfBool4 = DXExpressionVar.ofBool(DXCompareToFunction.doubleCompare(dXExpressionVarPop23.getDouble(), dXExpressionVarPop22.convertToDouble()) <= 0);
                        } else {
                            throw new DXExprException("Can't do " + dXExpressionVarPop23 + " > " + dXExpressionVarPop22);
                        }
                        dXExprStack3.push(dXExpressionVarOfBool4);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop23);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop22);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 18:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop24 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop25 = dXExprStack.pop();
                        dXExprStack3.push(DXExpressionVar.ofBool(strictEqual(dXExpressionVarPop24, dXExpressionVarPop25)));
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop25);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop24);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 19:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop26 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop27 = dXExprStack.pop();
                        dXExprStack3.push(DXExpressionVar.ofBool(!strictEqual(dXExpressionVarPop26, dXExpressionVarPop27)));
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop27);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop26);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 20:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop28 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop29 = dXExprStack.pop();
                        dXExprStack3.push(DXExpressionVar.ofBool(dXExpressionVarPop29.conditionBool() && dXExpressionVarPop28.conditionBool()));
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop29);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop28);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 21:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop30 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop31 = dXExprStack.pop();
                        dXExprStack3.push(DXExpressionVar.ofBool(dXExpressionVarPop31.conditionBool() || dXExpressionVarPop30.conditionBool()));
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop31);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop30);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 22:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop32 = dXExprStack.pop();
                        dXExprStack3.push(DXExpressionVar.ofBool(!dXExpressionVarPop32.conditionBool()));
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop32);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 23:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    c = 0;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        dXExprStack3.push(DXExpressionVar.ofBool(true));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 24:
                    i5 = i;
                    str2 = str4;
                    dXExprStack3 = dXExprStack6;
                    i2 = iB3toi;
                    logStr(str2);
                    c = 0;
                    if (this.mActualRun) {
                        dXExprStack3.push(DXExpressionVar.ofBool(false));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack3;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 25:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    int iB1toi = DXExpressionUtil.b1toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %d", Integer.valueOf(iB1toi)));
                    }
                    if (this.mActualRun) {
                        dXExprStack4.push(this.dxExpressionVarPool.ofInt(iB1toi));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 26:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    int iB2toi4 = DXExpressionUtil.b2toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %d", Integer.valueOf(iB2toi4)));
                    }
                    if (this.mActualRun) {
                        dXExprStack4.push(this.dxExpressionVarPool.ofInt(iB2toi4));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 27:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    int iB4toi = DXExpressionUtil.b4toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %d", Integer.valueOf(iB4toi)));
                    }
                    if (this.mActualRun) {
                        dXExprStack4.push(this.dxExpressionVarPool.ofInt(iB4toi));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 28:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    long jB8toi = DXExpressionUtil.b8toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %d", Long.valueOf(jB8toi)));
                    }
                    if (this.mActualRun) {
                        dXExprStack4.push(this.dxExpressionVarPool.ofInt(jB8toi));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 29:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    double dB8tod = DXExpressionUtil.b8tod(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %f", Double.valueOf(dB8tod)));
                    }
                    if (this.mActualRun) {
                        dXExprStack4.push(this.dxExpressionVarPool.ofDouble(dB8tod));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 30:
                case 31:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        dXExprStack4.push(DXExpressionVar.ofNull());
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 32:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop33 = dXExprStack.pop();
                        if (dXExpressionVarPop33.isInt()) {
                            dXExpressionVarOfDouble5 = this.dxExpressionVarPool.ofInt(-dXExpressionVarPop33.getInt());
                        } else if (dXExpressionVarPop33.isDouble()) {
                            dXExpressionVarOfDouble5 = this.dxExpressionVarPool.ofDouble(-dXExpressionVarPop33.getDouble());
                        } else {
                            throw new DXExprException("Can't do -" + dXExpressionVarPop33);
                        }
                        dXExprStack4.push(dXExpressionVarOfDouble5);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop33);
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 33:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    int iB3toi4 = DXExpressionUtil.b3toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi4)));
                    }
                    if (this.mActualRun) {
                        i3 = (iB3toi4 - opSize) - 1;
                        iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                        dXExprStack2 = dXExprStack4;
                        c = 0;
                        iB3toi = i3 + opSize + 1;
                        if (iB3toi > i5) {
                        }
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 34:
                    i5 = i;
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    logStr(str2);
                    if (this.mActualRun) {
                        dXExprStack4.push(this.dxExpressionVarPool.ofString(dXExprStack.pop().typeof()));
                    }
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 35:
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    iB3toi = DXExpressionUtil.b3toi(bArr, i2 + 1);
                    DXExpressionVar dXExpressionVarPop34 = dXExprStack.pop();
                    if (dXExpressionVarPop34.isNullOrUndefined()) {
                        dXExprStack4.push(DXExpressionVar.ofUndefined());
                        i5 = i;
                        if (iB3toi > i5) {
                            throw new DXExprException("unable to goto pc " + iB3toi);
                        }
                        iDXExprGetFuncByName3 = iDXExprGetFuncByName;
                        dXExprStack6 = dXExprStack4;
                        c2 = 0;
                        dXNanoExprUserContext2 = dXNanoExprUserContext;
                        break;
                    } else {
                        i5 = i;
                        dXExprStack4.push(dXExpressionVarPop34);
                        this.dxExpressionVarPool.releaseObject(dXExpressionVarPop34);
                        iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                        dXExprStack2 = dXExprStack4;
                        c = 0;
                        i3 = i2;
                        iB3toi = i3 + opSize + 1;
                        if (iB3toi > i5) {
                        }
                    }
                    break;
                case 36:
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop35 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop36 = dXExprStack.pop();
                        try {
                            if (dXExpressionVarPop36.typeEqual(dXExpressionVarPop35.getString())) {
                                dXExprStack4.push(dXExpressionVarPop36);
                                this.dxExpressionVarPool.releaseObject(dXExpressionVarPop35);
                            } else {
                                throw new DXExprException("OP_AS type cast error left:" + dXExpressionVarPop36.typeof() + " right: " + dXExpressionVarPop35.getString());
                            }
                        } catch (Exception e2) {
                            throw new DXExprException("OP_AS Error: " + e2.getMessage(), e2);
                        }
                    }
                    i5 = i;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 37:
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop37 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop38 = dXExprStack.pop();
                        try {
                            if (dXExpressionVarPop38.typeEqual(dXExpressionVarPop37.getString())) {
                                dXExprStack4.push(DXExpressionVar.ofJavaObject(dXExpressionVarPop38.getValue()));
                            } else {
                                dXExprStack4.push(DXExpressionVar.ofNull());
                            }
                            this.dxExpressionVarPool.releaseObject(dXExpressionVarPop37);
                        } catch (Exception e3) {
                            throw new DXExprException("OP_AS_OR_NULL Error: " + e3.getMessage(), e3);
                        }
                    }
                    i5 = i;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 38:
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop39 = dXExprStack.pop();
                        try {
                            dXExprStack4.push(DXExpressionVar.ofBool(dXExprStack.pop().typeof().equals(dXExpressionVarPop39.getString())));
                            this.dxExpressionVarPool.releaseObject(dXExpressionVarPop39);
                        } catch (Exception e4) {
                            throw new DXExprException("OP_IS Error: " + e4.getMessage(), e4);
                        }
                    }
                    i5 = i;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 39:
                    str2 = str4;
                    dXExprStack4 = dXExprStack6;
                    i2 = iB3toi;
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop40 = dXExprStack.pop();
                        try {
                            dXExprStack4.push(DXExpressionVar.ofBool(!dXExprStack.pop().typeof().equals(dXExpressionVarPop40.getString())));
                            this.dxExpressionVarPool.releaseObject(dXExpressionVarPop40);
                        } catch (Exception e5) {
                            throw new DXExprException("OP_IS_NOT Error: " + e5.getMessage(), e5);
                        }
                    }
                    i5 = i;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    dXExprStack2 = dXExprStack4;
                    c = 0;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 40:
                    str2 = str4;
                    DXExprStack<DXExpressionVar> dXExprStack7 = dXExprStack6;
                    i2 = iB3toi;
                    int iB1toi2 = DXExpressionUtil.b1toi(bArr, i2 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + " argc: " + iB1toi2);
                    }
                    if (this.mActualRun) {
                        DXExpressionVar[] dXExpressionVarArr3 = new DXExpressionVar[iB1toi2];
                        for (int i6 = 0; i6 < iB1toi2; i6++) {
                            dXExpressionVarArr3[(iB1toi2 - i6) - 1] = dXExprStack.pop();
                        }
                        DXExpressionVar dXExpressionVarPop41 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop42 = dXExprStack.pop();
                        if (IDXExpressionFunctionManager.CONST_FUNC_GET_VAR.equals(dXExpressionVarPop41.toString())) {
                            throw new DXExprException("没有 getVariableByName");
                        }
                        if (!dXExpressionVarPop41.isFunction()) {
                            throw new DXExprException("call on none function value: " + dXExpressionVarPop41);
                        }
                        dXExprStack4 = dXExprStack7;
                        try {
                            DXExpressionVar dXExpressionVarExecute = iDXExprContext.execute(dXExpressionVarPop41, iDXRuntimeContext, dXExpressionVarPop42, iB1toi2, dXExpressionVarArr3, map);
                            dXExprStack4.push(dXExpressionVarExecute);
                            if (this.mPrintCode) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("OP_CALL_FUNC的结果： name ");
                                sb.append(dXExpressionVarPop41.getFunction().getDxFunctionName());
                                sb.append(" ret ");
                                sb.append(!dXExpressionVarExecute.isNull() ? dXExpressionVarExecute.toString() : "null");
                                logStr(sb.toString());
                            }
                            i5 = i;
                            iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                            dXExprStack2 = dXExprStack4;
                            c = 0;
                            i3 = i2;
                            iB3toi = i3 + opSize + 1;
                            if (iB3toi > i5) {
                            }
                        } catch (DXExprFunctionError e6) {
                            throw new DXExprException("FunctionError: " + (dXExpressionVarPop41.isFunction() ? dXExpressionVarPop41.getFunction().getDxFunctionName() : "empty or not fuc") + " error:" + e6.getMessage(), e6);
                        }
                    } else {
                        i5 = i;
                        iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                        dXExprStack2 = dXExprStack7;
                        c = 0;
                        i3 = i2;
                        iB3toi = i3 + opSize + 1;
                        if (iB3toi > i5) {
                        }
                    }
                    break;
                case 41:
                    int iB2toi5 = DXExpressionUtil.b2toi(bArr, iB3toi + 1);
                    int iB1toi3 = DXExpressionUtil.b1toi(bArr, iB3toi + 3);
                    int iB2toi6 = DXExpressionUtil.b2toi(bArr, iB3toi + 4);
                    DXExpressionVar[] dXExpressionVarArr4 = new DXExpressionVar[iB1toi3];
                    int i7 = iB1toi3;
                    int i8 = iB3toi + 6;
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < i7) {
                        int i11 = iB3toi;
                        int iB1toi4 = DXExpressionUtil.b1toi(bArr, i8);
                        int iB1toi5 = DXExpressionUtil.b1toi(bArr, i8 + 1);
                        i8 += 2;
                        if (iB1toi4 == 32) {
                            if (i10 == 29) {
                                int i12 = i9 - 1;
                                dXExpressionVarArr4[i12] = this.dxExpressionVarPool.ofDouble(dXExpressionVarArr4[i12].getDouble() * (-1.0d));
                            } else {
                                int i13 = i9 - 1;
                                dXExpressionVarArr4[i13] = this.dxExpressionVarPool.ofInt(dXExpressionVarArr4[i13].getLong() * (-1));
                            }
                            i9--;
                            i7--;
                        } else {
                            long jB8toi2 = iB1toi5 == 8 ? DXExpressionUtil.b8toi(bArr, i8) : DXExpressionUtil.btoi(iB1toi5, bArr, i8);
                            if (iB1toi4 != 2) {
                                switch (iB1toi4) {
                                    case 23:
                                        dXExpressionVarArr4[i9] = DXExpressionVar.ofBool(true);
                                        break;
                                    case 24:
                                        dXExpressionVarArr4[i9] = DXExpressionVar.ofBool(false);
                                        break;
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                        dXExpressionVarArr4[i9] = this.dxExpressionVarPool.ofInt(jB8toi2);
                                        break;
                                    case 29:
                                        dXExpressionVarArr4[i9] = this.dxExpressionVarPool.ofDouble(DXExpressionUtil.b8tod(bArr, i8));
                                        break;
                                    case 30:
                                        dXExpressionVarArr4[i9] = DXExpressionVar.ofNull();
                                        break;
                                }
                            } else {
                                String stringValueFromConstant = getStringValueFromConstant(iDXExprContext, (int) jB8toi2);
                                if (stringValueFromConstant instanceof String) {
                                    dXExpressionVarArr4[i9] = this.dxExpressionVarPool.ofString(stringValueFromConstant);
                                } else if (stringValueFromConstant == null) {
                                    dXExpressionVarArr4[i9] = DXExpressionVar.ofNull();
                                } else {
                                    throw new DXExprException("OP_GET_CONST Error: " + ((Object) stringValueFromConstant));
                                }
                            }
                            i8 += iB1toi5;
                        }
                        i9++;
                        i10 = iB1toi4;
                        iB3toi = i11;
                    }
                    int i14 = iB3toi;
                    opSize += iB2toi6;
                    DXExpressionVar dXExpressionVarPop43 = dXExprStack.pop();
                    String stringValueFromConstant2 = getStringValueFromConstant(iDXExprContext, iB2toi5);
                    if (IDXExpressionFunctionManager.CONST_FUNC_GET_VAR.equals(stringValueFromConstant2)) {
                        throw new DXExprException("没有 getVariableByName");
                    }
                    DXExpressionVar funcByName2 = iDXExprGetFuncByName.getFuncByName(opName);
                    if (funcByName2 == null) {
                        dXExprStack5 = dXExprStack;
                        dXExpressionVarArr = dXExpressionVarArr4;
                        str3 = str4;
                        i4 = i14;
                        throw new DXExprException("找不到对应的方法 " + stringValueFromConstant2);
                    }
                    str3 = str4;
                    dXExpressionVarArr = dXExpressionVarArr4;
                    i4 = i14;
                    try {
                        dXExprStack5 = dXExprStack;
                    } catch (DXExprFunctionError e7) {
                        e = e7;
                        dXExprStack5 = dXExprStack;
                        DXExceptionUtil.printStack(e);
                    }
                    try {
                        dXExprStack5.push(iDXExprContext.execute(funcByName2, iDXRuntimeContext, dXExpressionVarPop43, i7, dXExpressionVarArr4, map));
                    } catch (DXExprFunctionError e8) {
                        e = e8;
                        DXExceptionUtil.printStack(e);
                    }
                    if (this.mPrintCode) {
                        logStr(str3 + "方法名Id: " + iB2toi5 + "  funcName " + stringValueFromConstant2 + " 参数：" + Arrays.toString(dXExpressionVarArr));
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack5;
                    i3 = i4;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    str2 = str3;
                    c = 0;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    e = e8;
                    DXExceptionUtil.printStack(e);
                    if (this.mPrintCode) {
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack5;
                    i3 = i4;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName;
                    str2 = str3;
                    c = 0;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 42:
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop44 = dXExprStack.pop();
                        DXExpressionVar dXExpressionVarPop45 = dXExprStack.pop();
                        byte bB1toi = (byte) DXExpressionUtil.b1toi(bArr, iB3toi + 1);
                        String stringValueFromConstant3 = getStringValueFromConstant(iDXExprContext, DXExpressionUtil.b4toi(bArr, iB3toi + 2));
                        String stringValueFromConstant4 = getStringValueFromConstant(iDXExprContext, DXExpressionUtil.b4toi(bArr, iB3toi + 6));
                        dXExprStack6.push(DXCallMegaChainNodeOpImpl.processMegaNode(stringValueFromConstant3, stringValueFromConstant4, bB1toi, dXExpressionVarPop44.getMap(), dXExpressionVarPop45.getMap(), buildCallMegaContext(iDXExprContext)));
                        if (this.mPrintCode) {
                            logStr("OP_CALL_MEGA " + stringValueFromConstant3 + " : " + stringValueFromConstant4 + " ret " + dXExprStack.peek().toString());
                        }
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack6;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName3;
                    c = 0;
                    str2 = str4;
                    i2 = iB3toi;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 43:
                    int iB1toi6 = DXExpressionUtil.b1toi(bArr, iB3toi + 1);
                    if (this.mPrintCode) {
                        logStr(str4 + " argc: " + iB1toi6);
                    }
                    if (this.mActualRun) {
                        DXExpressionVar[] dXExpressionVarArr5 = new DXExpressionVar[iB1toi6];
                        for (int i15 = 0; i15 < iB1toi6; i15++) {
                            dXExpressionVarArr5[(iB1toi6 - i15) - 1] = dXExprStack.pop();
                        }
                        DXExpressionVar dXExpressionVarPop46 = dXExprStack.pop();
                        dXExprStack.pop();
                        DXFuncModel funcModelById = iDXExprContext.getFuncModelById(dXExpressionVarPop46.getInt());
                        if (funcModelById == null) {
                            throw new DXExprException(" 无法找到内部的方法 " + dXExpressionVarPop46.getString());
                        }
                        Object objInvokeFunc = iDXExprContext.invokeFunc(funcModelById, dXExpressionVarArr5, iDXExprContext.getFuncContext());
                        if (objInvokeFunc == null) {
                            dXExprStack6.push(DXExpressionVar.ofNull());
                        } else {
                            dXExprStack6.push(DXExpressionVar.ofJavaObject(objInvokeFunc));
                        }
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack6;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName3;
                    c = 0;
                    str2 = str4;
                    i2 = iB3toi;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 44:
                default:
                    throw new DXExprException("Unsupported code: " + opCode);
                case 45:
                    dXExprStack6.push(DXExpressionVar.ofString(iDXExprContext.getConstantStringByIndex(DXExpressionUtil.b4toi(bArr, iB3toi + 1))));
                    throw new DXExprException("不支持 OP_GET_INNER_FUNC");
                case 46:
                    DXExpressionVar dXExpressionVarPop47 = dXExprStack.pop();
                    if (dXExpressionVarPop47 != null) {
                        if (dXNanoExprUserContext2 != null) {
                            dXNanoExprUserContext2.setHasReturn(true);
                        }
                        dXExprStack6.push(dXExpressionVarPop47);
                        if (this.mPrintCode) {
                            logStr(str4 + " OP_RETURN value " + dXExpressionVarPop47.getValue());
                        }
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack6;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName3;
                    c = 0;
                    str2 = str4;
                    i2 = iB3toi;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 47:
                    DXExpressionVar dXExpressionVarOfVoid = DXExpressionVar.ofVoid();
                    if (dXExpressionVarOfVoid != null) {
                        if (dXNanoExprUserContext2 != null) {
                            dXNanoExprUserContext2.setHasReturn(true);
                        }
                        dXExprStack6.push(dXExpressionVarOfVoid);
                    }
                    if (this.mPrintCode) {
                        logStr(str4 + " OP_RETURN_VOID");
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack6;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName3;
                    c = 0;
                    str2 = str4;
                    i2 = iB3toi;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 48:
                    int iB2toi7 = DXExpressionUtil.b2toi(bArr, iB3toi + 1);
                    DXExpressionVar dXExpressionVarPop48 = dXExprStack.pop();
                    iDXExprContext.storeFuncLocalVariableValue(iB2toi7, dXExpressionVarPop48);
                    if (this.mPrintCode) {
                        logStr(str4 + " OP_STORE index: " + iB2toi7 + " value " + dXExpressionVarPop48.getValue());
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack6;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName3;
                    c = 0;
                    str2 = str4;
                    i2 = iB3toi;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 49:
                    int iB2toi8 = DXExpressionUtil.b2toi(bArr, iB3toi + 1);
                    DXExpressionVar dXExpressionVarLoadFuncLocalVariableValue = iDXExprContext.loadFuncLocalVariableValue(iB2toi8);
                    dXExprStack6.push(this.dxExpressionVarPool.ofVar(dXExpressionVarLoadFuncLocalVariableValue));
                    if (this.mPrintCode) {
                        logStr(str4 + " OP_LOAD index: " + iB2toi8 + " value " + dXExpressionVarLoadFuncLocalVariableValue.getValue());
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack6;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName3;
                    c = 0;
                    str2 = str4;
                    i2 = iB3toi;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
                case 50:
                    int iB1toi7 = DXExpressionUtil.b1toi(bArr, iB3toi + 1);
                    if (this.mPrintCode) {
                        logStr(str4 + " OP_CALL_MEGA_CALLBACK argc: " + iB1toi7);
                    }
                    if (this.mActualRun) {
                        DXFuncModel funcModelById2 = iDXExprContext.getFuncModelById(dXExprStack.pop().getInt());
                        if (funcModelById2.getArgc() == iB1toi7) {
                            dXExpressionVarArr2 = new DXExpressionVar[iB1toi7];
                            for (int i16 = 0; i16 < iB1toi7; i16++) {
                                dXExpressionVarArr2[(iB1toi7 - i16) - 1] = dXExprStack.pop();
                            }
                        } else {
                            int i17 = iB1toi7 + 1;
                            dXExpressionVarArr2 = new DXExpressionVar[i17];
                            dXExpressionVarArr2[0] = DXExpressionVar.ofMap(map);
                            for (int i18 = 1; i18 < i17; i18++) {
                                dXExpressionVarArr2[(i17 - i18) - 1] = dXExprStack.pop();
                            }
                        }
                        Object objInvokeFunc2 = iDXExprContext.invokeFunc(funcModelById2, dXExpressionVarArr2, iDXExprContext.getFuncContext());
                        if (objInvokeFunc2 == null) {
                            dXExprStack6.push(DXExpressionVar.ofNull());
                        } else {
                            dXExprStack6.push(DXExpressionVar.ofJavaObject(objInvokeFunc2));
                        }
                    }
                    i5 = i;
                    dXExprStack2 = dXExprStack6;
                    iDXExprGetFuncByName2 = iDXExprGetFuncByName3;
                    c = 0;
                    str2 = str4;
                    i2 = iB3toi;
                    i3 = i2;
                    iB3toi = i3 + opSize + 1;
                    if (iB3toi > i5) {
                    }
                    break;
            }
        }
    }

    private IDXCallMegaRuntimeContext buildCallMegaContext(IDXExprContext iDXExprContext) {
        if (iDXExprContext.getApiVersion() == 3) {
            return new DXKTEventChainRuntimeContextV3(iDXExprContext);
        }
        return null;
    }

    private final String getStringValueFromConstant(IDXExprContext iDXExprContext, int i) {
        return iDXExprContext.getConstantStringByIndex(i);
    }

    public void logStr(String str) {
        if (isPrintCode()) {
            DXLog.m78477e("DXNanoExpressionVM", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean strictEqual(DXExpressionVar dXExpressionVar, DXExpressionVar dXExpressionVar2) {
        boolean z = false;
        if (dXExpressionVar2.getType() == dXExpressionVar.getType()) {
            switch (dXExpressionVar2.getType()) {
                case 1:
                    return true;
                case 2:
                    if (dXExpressionVar2.getInt() == dXExpressionVar.getInt()) {
                        z = true;
                    }
                    break;
                case 3:
                    if (DXCompareToFunction.doubleCompare(dXExpressionVar2.getDouble(), dXExpressionVar.getDouble()) == 0) {
                    }
                    break;
                case 4:
                    if (dXExpressionVar2.getBool() == dXExpressionVar.getBool()) {
                    }
                    break;
                case 5:
                    return dXExpressionVar2.getString().equals(dXExpressionVar.getString());
                case 6:
                case 7:
                case 8:
                case 9:
                    return dXExpressionVar2.isSameObject(dXExpressionVar);
                default:
                    throw new DXExprException("invalid type");
            }
        } else if (dXExpressionVar2.toObject() == dXExpressionVar.toObject()) {
        }
        return z;
    }

    private DXExpressionVar doIndex(DXExpressionVar dXExpressionVar, DXExpressionVar dXExpressionVar2) {
        switch (dXExpressionVar.getType()) {
            case 1:
                return DXExpressionVar.ofNull();
            case 2:
                if (checkRememberValue(dXExpressionVar2)) {
                    return dXExpressionVar;
                }
                throw new DXExprException("get property on int is not allowed");
            case 3:
                if (checkRememberValue(dXExpressionVar2)) {
                    return dXExpressionVar;
                }
                throw new DXExprException("get property on float is not allowed");
            case 4:
                if (checkRememberValue(dXExpressionVar2)) {
                    return dXExpressionVar;
                }
                throw new DXExprException("get property on bool is not allowed");
            case 5:
                if (!dXExpressionVar2.isString() || !"length".equals(dXExpressionVar2.getString())) {
                    if (checkRememberValue(dXExpressionVar2)) {
                        return dXExpressionVar;
                    }
                    throw new DXExprException("get property on string is not allowed of key: " + dXExpressionVar2.convertToString());
                }
                return DXExpressionVar.ofInt(dXExpressionVar.getString().length());
            case 6:
                if (dXExpressionVar2.isString()) {
                    if (checkRememberValue(dXExpressionVar2)) {
                        return dXExpressionVar;
                    }
                    if ("length".equals(dXExpressionVar2.getString()) || "size".equals(dXExpressionVar2.getString())) {
                        return DXExpressionVar.ofInt(dXExpressionVar.getArray().size());
                    }
                    return fromList(dXExpressionVar.getArray(), (int) dXExpressionVar2.convertToInt());
                }
                if (dXExpressionVar2.isInt()) {
                    return fromList(dXExpressionVar.getArray(), dXExpressionVar2.getInt());
                }
                throw new DXExprException("get property on array is not allowed of key: " + dXExpressionVar2.convertToString());
            case 7:
                if (dXExpressionVar2.isString()) {
                    if ("size".equals(dXExpressionVar2.getString())) {
                        return DXExpressionVar.ofInt(dXExpressionVar.getMap().size());
                    }
                    DXExpressionVar dXExpressionVarFromMap = fromMap(dXExpressionVar.getMap(), dXExpressionVar2.getString());
                    return (dXExpressionVarFromMap.isNullOrUndefined() && checkRememberValue(dXExpressionVar2)) ? dXExpressionVar : dXExpressionVarFromMap;
                }
                throw new DXExprException("get property object is not allowed of type: " + dXExpressionVar2.getTypeName());
            case 8:
                if (!dXExpressionVar2.isString()) {
                    throw new DXExprException("get property on builtinObject is not allowed of type: " + dXExpressionVar2.getTypeName());
                }
                return dXExpressionVar.getBuiltInMap().getByString(dXExpressionVar2.getString());
            case 9:
                throw new DXExprException("get property on function is not allowed");
            case 10:
                throw new DXExprException("get property object is not allowed of type: " + dXExpressionVar2.getTypeName());
            default:
                throw new DXExprException("Unsupported type: " + dXExpressionVar.getType());
        }
    }

    private boolean checkRememberValue(DXExpressionVar dXExpressionVar) {
        return dXExpressionVar.isString() && "value".equals(dXExpressionVar.getString());
    }

    private DXExpressionVar fromMap(Map<String, Object> map, String str) {
        if (map == null) {
            return DXExpressionVar.ofNull();
        }
        return DXExpressionVar.ofJavaObject(map.get(str));
    }

    private DXExpressionVar fromList(List<Object> list, int i) {
        if (list == null) {
            return DXExpressionVar.ofNull();
        }
        return DXExpressionVar.ofJavaObject(list.get(i));
    }

    private static boolean isFilePrintCodeOpened() {
        File[] fileArrListFiles;
        if (!DinamicXEngine.isDebug() || (fileArrListFiles = new File(DEBUG_FILE_PATH).listFiles()) == null) {
            return false;
        }
        for (File file : fileArrListFiles) {
            if (file.getName().contains(".printCode")) {
                return true;
            }
        }
        return false;
    }
}
