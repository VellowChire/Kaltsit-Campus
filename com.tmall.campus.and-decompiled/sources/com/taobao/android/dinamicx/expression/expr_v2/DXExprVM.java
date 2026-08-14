package com.taobao.android.dinamicx.expression.expr_v2;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserAdd;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDiv;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserEqual;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGreater;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserGreaterEqual;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMod;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserMul;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserNotEqual;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserSub;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.utils.ByteUtil;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class DXExprVM {
    private DXExprEngine mEngine;
    private static DXDataParserAdd DX_ADD = new DXDataParserAdd();
    private static DXDataParserSub DX_SUB = new DXDataParserSub();
    private static DXDataParserMul DX_MUL = new DXDataParserMul();
    private static DXDataParserDiv DX_DIV = new DXDataParserDiv();
    private static DXDataParserMod DX_MOD = new DXDataParserMod();
    private static DXDataParserGreater DX_GREATE = new DXDataParserGreater();
    private static DXDataParserEqual DX_EQUAL = new DXDataParserEqual();
    private static DXDataParserNotEqual DX_NOT_EQUAL = new DXDataParserNotEqual();
    private static DXDataParserGreaterEqual DX_GREATE_EQUAL = new DXDataParserGreaterEqual();
    private boolean mPrintCode = false;
    private boolean mActualRun = true;
    private DXExprBinaryDecoder mDecoder = new DXExprBinaryDecoder();
    private final ArrayList<DXExprVar> mConst = new ArrayList<>();
    private final Stack<DXExprVar> mVarStack = new Stack<>();
    private boolean mDecodeDone = false;

    public void setPrintCode(boolean z) {
        this.mPrintCode = z;
    }

    public void setActualRun(boolean z) {
        this.mActualRun = z;
    }

    public void setEngine(DXExprEngine dXExprEngine) {
        this.mEngine = dXExprEngine;
    }

    public String toString() {
        return "DXExprVM{mConst=" + this.mConst + ", mVarStack=" + this.mVarStack + DinamicTokenizer.TokenRBR;
    }

    public void printInfo() {
        DXLog.m78471d("DXExprVM{\nmConst=" + this.mConst + ",\n mVarStack=" + this.mVarStack + "\n}");
    }

    public void decode(byte[] bArr, int i) {
        this.mDecodeDone = true;
        this.mDecoder.init(bArr, i);
        int constTableSize = this.mDecoder.getConstTableSize();
        this.mConst.clear();
        this.mConst.ensureCapacity(constTableSize);
        for (int i2 = 0; i2 < constTableSize; i2++) {
            this.mConst.add(null);
        }
    }

    public DXExprVar run(DXRuntimeContext dXRuntimeContext, DXEvent dXEvent, int i, Map<String, DXExprVar> map, DXJSMethodProxy dXJSMethodProxy, DXExprDxMethodProxy dXExprDxMethodProxy, DXBuiltinProvider dXBuiltinProvider) {
        if (!this.mDecodeDone) {
            throw new IllegalStateException("run before decode");
        }
        try {
            runLoop(dXRuntimeContext, dXEvent, this.mDecoder.getBytes(), this.mDecoder.getExprOffset(i), this.mDecoder.getExprLength(i), map, dXJSMethodProxy, dXExprDxMethodProxy, dXBuiltinProvider);
            if (this.mVarStack.size() == 0) {
                throw new IllegalStateException("expression has no return value");
            }
            if (this.mVarStack.size() > 1) {
                throw new IllegalStateException("invalid stack size. vm error");
            }
            return this.mVarStack.pop();
        } catch (Throwable th) {
            this.mVarStack.clear();
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:306:0x071a A[PHI: r1 r11 r13
  0x071a: PHI (r1v119 int) = (r1v118 int), (r1v122 int) binds: [B:315:0x0766, B:305:0x0718] A[DONT_GENERATE, DONT_INLINE]
  0x071a: PHI (r11v23 byte[]) = (r11v19 byte[]), (r11v24 byte[]) binds: [B:315:0x0766, B:305:0x0718] A[DONT_GENERATE, DONT_INLINE]
  0x071a: PHI (r13v13 boolean) = (r13v10 boolean), (r13v14 boolean) binds: [B:315:0x0766, B:305:0x0718] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0720 A[PHI: r11 r13 r15
  0x0720: PHI (r11v20 byte[]) = (r11v19 byte[]), (r11v24 byte[]) binds: [B:315:0x0766, B:305:0x0718] A[DONT_GENERATE, DONT_INLINE]
  0x0720: PHI (r13v11 boolean) = (r13v10 boolean), (r13v14 boolean) binds: [B:315:0x0766, B:305:0x0718] A[DONT_GENERATE, DONT_INLINE]
  0x0720: PHI (r15v17 int) = (r15v16 int), (r15v19 int) binds: [B:315:0x0766, B:305:0x0718] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void runLoop(DXRuntimeContext dXRuntimeContext, DXEvent dXEvent, byte[] bArr, int i, int i2, Map<String, DXExprVar> map, DXJSMethodProxy dXJSMethodProxy, DXExprDxMethodProxy dXExprDxMethodProxy, DXBuiltinProvider dXBuiltinProvider) {
        String str;
        int i3;
        byte[] bArr2;
        byte[] bArr3;
        boolean z;
        DXExprVar dXExprVarDoDXOperation;
        DXExprVar dXExprVarDoDXOperation2;
        DXExprVar dXExprVarDoDXOperation3;
        DXExprVar dXExprVarDoDXOperation4;
        DXExprVar dXExprVarDoDXOperation5;
        int iB3toi;
        DXExprVar dXExprVarDoDXOperation6;
        double dConvertToFloat;
        DXExprVar dXExprVarDoDXOperation7;
        DXExprVar dXExprVarDoDXOperation8;
        DXExprVar dXExprVarDoDXOperation9;
        double dConvertToFloat2;
        boolean z2;
        DXExprVar dXExprVarOfFloat;
        int iB3toi2;
        String str2;
        byte[] bArr4 = bArr;
        int i4 = i2;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            int i7 = i + i5;
            byte b = bArr4[i7];
            int opCode = OPCode.getOpCode(bArr4, i7);
            int opSize = OPCode.getOpSize(opCode);
            String opName = OPCode.getOpName(opCode);
            if (i5 + opSize + 1 > i4) {
                throw new IllegalStateException("Exceed End of code");
            }
            if (!this.mPrintCode) {
                str = "";
            } else {
                str = String.format("PC: %3d[c:%-3d]<sz:%-3d> %-25s", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(opSize), opName);
            }
            double dConvertToFloat3 = 0.0d;
            switch (b) {
                case 0:
                    i3 = i5;
                    bArr2 = bArr4;
                    if (this.mActualRun) {
                        throw new IllegalStateException("OP Invalid in pc:" + i3);
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                    break;
                case 1:
                    i3 = i5;
                    bArr2 = bArr4;
                    int iB2toi = ByteUtil.b2toi(bArr2, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" const_id: %3d", Integer.valueOf(iB2toi)));
                    }
                    if (this.mActualRun) {
                        String string = readConstVar(iB2toi).getString();
                        DXExprVar dXExprVar = map.get(string);
                        if (dXExprVar != null) {
                            this.mVarStack.push(dXExprVar);
                        } else {
                            DXExprVar function = dXBuiltinProvider.getFunction(dXRuntimeContext, string);
                            if (function != null) {
                                this.mVarStack.push(function);
                            } else {
                                DXExprVar builtIn = DXExprEngine.getBuiltIn(string);
                                if (builtIn != null) {
                                    this.mVarStack.push(builtIn);
                                } else {
                                    throw new IllegalArgumentException("找不到对应变量或者表达式函数 " + string);
                                }
                            }
                            i6++;
                            i4 = i2;
                            i5 = i3 + opSize + 1;
                            bArr4 = bArr2;
                        }
                        break;
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 2:
                    i3 = i5;
                    bArr2 = bArr4;
                    int iB2toi2 = ByteUtil.b2toi(bArr2, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" const_id: %3d", Integer.valueOf(iB2toi2)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(readConstVar(iB2toi2));
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 3:
                    i3 = i5;
                    bArr2 = bArr4;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.pop();
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 4:
                    i3 = i5;
                    bArr2 = bArr4;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(this.mVarStack.peek());
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 5:
                    i3 = i5;
                    int iB1toi = ByteUtil.b1toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + " argc: " + iB1toi);
                    }
                    if (this.mActualRun) {
                        DXExprVar[] dXExprVarArr = new DXExprVar[iB1toi];
                        for (int i8 = 0; i8 < iB1toi; i8++) {
                            dXExprVarArr[(iB1toi - i8) - 1] = this.mVarStack.pop();
                        }
                        DXExprVar dXExprVarPop = this.mVarStack.pop();
                        DXExprVar dXExprVarPop2 = this.mVarStack.pop();
                        if (!dXExprVarPop.isFunction()) {
                            throw new IllegalArgumentException("call on none function value: " + dXExprVarPop);
                        }
                        try {
                            DXFunctionParams dXFunctionParams = new DXFunctionParams();
                            dXFunctionParams.setEvent(dXEvent);
                            bArr2 = bArr4;
                            this.mVarStack.push(dXExprVarPop.getFunction().call(dXRuntimeContext, dXExprVarPop2, iB1toi, dXExprVarArr, dXFunctionParams));
                        } catch (DXExprFunctionError e) {
                            throw new IllegalArgumentException("FunctionError: " + e.getMessage(), e);
                        }
                    } else {
                        bArr2 = bArr4;
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 6:
                    i3 = i5;
                    byte[] bArr5 = bArr4;
                    int iB1toi2 = ByteUtil.b1toi(bArr5, i7 + 1);
                    int iB2toi3 = ByteUtil.b2toi(bArr5, i7 + 2);
                    int iB2toi4 = ByteUtil.b2toi(bArr5, i7 + 4);
                    DXExprVar constVar = readConstVar(iB2toi3);
                    DXExprVar constVar2 = readConstVar(iB2toi4);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + " module_id: " + iB2toi3 + " const_id: " + iB2toi4 + ", argc: " + iB1toi2);
                    }
                    if (this.mActualRun) {
                        if (dXJSMethodProxy == null || !dXJSMethodProxy.isValid()) {
                            throw new IllegalArgumentException("can not find js instance!");
                        }
                        DXExprVar[] dXExprVarArr2 = new DXExprVar[iB1toi2];
                        for (int i9 = 0; i9 < iB1toi2; i9++) {
                            dXExprVarArr2[(iB1toi2 - i9) - 1] = this.mVarStack.pop();
                        }
                        bArr4 = bArr5;
                        dXJSMethodProxy.call(dXRuntimeContext, dXEvent, constVar.getString(), constVar2.getString(), iB1toi2, dXExprVarArr2);
                        this.mVarStack.push(DXExprVar.ofNull());
                        bArr2 = bArr4;
                        i6++;
                        i4 = i2;
                        i5 = i3 + opSize + 1;
                        bArr4 = bArr2;
                    } else {
                        bArr2 = bArr5;
                        i6++;
                        i4 = i2;
                        i5 = i3 + opSize + 1;
                        bArr4 = bArr2;
                    }
                    break;
                case 7:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(doIndex(dXRuntimeContext, this.mVarStack.pop(), this.mVarStack.pop(), true));
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 8:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    int iB2toi5 = ByteUtil.b2toi(bArr3, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" const_id: %d", Integer.valueOf(iB2toi5)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(doIndex(dXRuntimeContext, this.mVarStack.pop(), readConstVar(iB2toi5), false));
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 9:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop3 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop4 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            dXExprVarDoDXOperation = doAdd(dXExprVarPop4, dXExprVarPop3);
                        } else {
                            dXExprVarDoDXOperation = doDXOperation(dXExprVarPop4, dXExprVarPop3, dXEvent, dXRuntimeContext, DX_ADD);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation);
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 10:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop5 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop6 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            dXExprVarDoDXOperation2 = doSub(dXExprVarPop6, dXExprVarPop5);
                        } else {
                            dXExprVarDoDXOperation2 = doDXOperation(dXExprVarPop6, dXExprVarPop5, dXEvent, dXRuntimeContext, DX_SUB);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation2);
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 11:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop7 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop8 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            dXExprVarDoDXOperation3 = doMul(dXExprVarPop8, dXExprVarPop7);
                        } else {
                            dXExprVarDoDXOperation3 = doDXOperation(dXExprVarPop8, dXExprVarPop7, dXEvent, dXRuntimeContext, DX_MUL);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation3);
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 12:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop9 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop10 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            dXExprVarDoDXOperation4 = doDiv(dXExprVarPop10, dXExprVarPop9);
                        } else {
                            dXExprVarDoDXOperation4 = doDXOperation(dXExprVarPop10, dXExprVarPop9, dXEvent, dXRuntimeContext, DX_DIV);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation4);
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 13:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop11 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop12 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            dXExprVarDoDXOperation5 = doDiv(dXExprVarPop12, dXExprVarPop11);
                        } else {
                            dXExprVarDoDXOperation5 = doDXOperation(dXExprVarPop12, dXExprVarPop11, dXEvent, dXRuntimeContext, DX_MOD);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation5);
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 14:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    iB3toi = ByteUtil.b3toi(bArr3, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi)));
                    }
                    if (this.mActualRun) {
                        int i10 = !this.mVarStack.pop().conditionBool() ? (iB3toi - opSize) - 1 : i3;
                        i3 = i10;
                        bArr2 = bArr3;
                        i6++;
                        i4 = i2;
                        i5 = i3 + opSize + 1;
                        bArr4 = bArr2;
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 15:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    iB3toi = ByteUtil.b3toi(bArr3, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi)));
                    }
                    if (this.mActualRun) {
                        if (this.mVarStack.pop().conditionBool()) {
                        }
                        i3 = i10;
                        bArr2 = bArr3;
                        i6++;
                        i4 = i2;
                        i5 = i3 + opSize + 1;
                        bArr4 = bArr2;
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 16:
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 17:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop13 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop14 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            if (dXExprVarPop14.isNumber() && dXExprVarPop13.isNumber()) {
                                dXExprVarDoDXOperation6 = DXExprVar.ofBool(dXExprVarPop14.asNumber() > dXExprVarPop13.asNumber());
                            } else if (dXExprVarPop14.isString() && dXExprVarPop13.isString()) {
                                dXExprVarDoDXOperation6 = DXExprVar.ofBool(dXExprVarPop14.getString().compareTo(dXExprVarPop13.getString()) > 0);
                            } else if (dXExprVarPop14.isNumber() || dXExprVarPop13.isNumber()) {
                                try {
                                    dConvertToFloat = dXExprVarPop14.convertToFloat();
                                } catch (Exception unused) {
                                    dConvertToFloat = 0.0d;
                                }
                                try {
                                    dConvertToFloat3 = dXExprVarPop13.convertToFloat();
                                    break;
                                } catch (Exception unused2) {
                                }
                                dXExprVarDoDXOperation6 = DXExprVar.ofBool(dConvertToFloat > dConvertToFloat3);
                            } else {
                                throw new IllegalStateException("Can't do " + dXExprVarPop14 + " > " + dXExprVarPop13);
                            }
                        } else {
                            dXExprVarDoDXOperation6 = doDXOperation(dXExprVarPop14, dXExprVarPop13, dXEvent, dXRuntimeContext, DX_GREATE);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation6);
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 18:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop15 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop16 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            dXExprVarDoDXOperation7 = DXExprVar.ofBool(!strictEqual(dXExprVarPop15, dXExprVarPop16));
                        } else {
                            dXExprVarDoDXOperation7 = doDXOperation(dXExprVarPop16, dXExprVarPop15, dXEvent, dXRuntimeContext, DX_NOT_EQUAL);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation7);
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 19:
                    i3 = i5;
                    bArr3 = bArr4;
                    z = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop17 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop18 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            dXExprVarDoDXOperation8 = DXExprVar.ofBool(strictEqual(dXExprVarPop17, dXExprVarPop18));
                        } else {
                            dXExprVarDoDXOperation8 = doDXOperation(dXExprVarPop18, dXExprVarPop17, dXEvent, dXRuntimeContext, DX_EQUAL);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation8);
                    }
                    bArr2 = bArr3;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 20:
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop19 = this.mVarStack.pop();
                        DXExprVar dXExprVarPop20 = this.mVarStack.pop();
                        if (isBlack(dXRuntimeContext)) {
                            if (dXExprVarPop20.isNumber() && dXExprVarPop19.isNumber()) {
                                dXExprVarDoDXOperation9 = DXExprVar.ofBool(dXExprVarPop20.asNumber() >= dXExprVarPop19.asNumber());
                            } else if (dXExprVarPop20.isString() && dXExprVarPop19.isString()) {
                                dXExprVarDoDXOperation9 = DXExprVar.ofBool(dXExprVarPop20.getString().compareTo(dXExprVarPop19.getString()) >= 0);
                            } else if (dXExprVarPop20.isNumber() || dXExprVarPop19.isNumber()) {
                                try {
                                    dConvertToFloat2 = dXExprVarPop20.convertToFloat();
                                } catch (Exception unused3) {
                                    dConvertToFloat2 = 0.0d;
                                }
                                try {
                                    dConvertToFloat3 = dXExprVarPop19.convertToFloat();
                                    break;
                                } catch (Exception unused4) {
                                }
                                dXExprVarDoDXOperation9 = DXExprVar.ofBool(dConvertToFloat2 >= dConvertToFloat3);
                            } else {
                                throw new IllegalStateException("Can't do " + dXExprVarPop20 + " >= " + dXExprVarPop19);
                            }
                            i3 = i5;
                            z = false;
                            bArr3 = bArr4;
                        } else {
                            i3 = i5;
                            z = false;
                            bArr3 = bArr4;
                            dXExprVarDoDXOperation9 = doDXOperation(dXExprVarPop20, dXExprVarPop19, dXEvent, dXRuntimeContext, DX_GREATE_EQUAL);
                        }
                        this.mVarStack.push(dXExprVarDoDXOperation9);
                        bArr2 = bArr3;
                        i6++;
                        i4 = i2;
                        i5 = i3 + opSize + 1;
                        bArr4 = bArr2;
                    } else {
                        i3 = i5;
                        bArr2 = bArr4;
                        i6++;
                        i4 = i2;
                        i5 = i3 + opSize + 1;
                        bArr4 = bArr2;
                    }
                    break;
                case 21:
                    z2 = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofBool(this.mVarStack.pop().conditionBool() && this.mVarStack.pop().conditionBool()));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 22:
                    z2 = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofBool(this.mVarStack.pop().conditionBool() || this.mVarStack.pop().conditionBool()));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 23:
                    z2 = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofBool(!this.mVarStack.pop().conditionBool()));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 24:
                    z2 = false;
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofBool(true));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 25:
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        z2 = false;
                        this.mVarStack.push(DXExprVar.ofBool(false));
                        i3 = i5;
                        bArr2 = bArr4;
                        i6++;
                        i4 = i2;
                        i5 = i3 + opSize + 1;
                        bArr4 = bArr2;
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 26:
                    int iB1toi3 = ByteUtil.b1toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" value: %d", Integer.valueOf(iB1toi3)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofInt(iB1toi3));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 27:
                    int iB2toi6 = ByteUtil.b2toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" value: %d", Integer.valueOf(iB2toi6)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofInt(iB2toi6));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 28:
                    int iB4toi = ByteUtil.b4toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" value: %d", Integer.valueOf(iB4toi)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofInt(iB4toi));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 29:
                    long jB8toi = ByteUtil.b8toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" value: %d", Long.valueOf(jB8toi)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofInt(jB8toi));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 30:
                    double dB8tod = ByteUtil.b8tod(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" value: %f", Double.valueOf(dB8tod)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofFloat(dB8tod));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 31:
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofNull());
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 32:
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExprVar.ofUndefined());
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 33:
                case 34:
                case 35:
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 36:
                default:
                    throw new IllegalStateException("Unsupported code: " + opCode);
                case 37:
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop21 = this.mVarStack.pop();
                        if (dXExprVarPop21.isInt()) {
                            dXExprVarOfFloat = DXExprVar.ofInt(-dXExprVarPop21.getInt());
                        } else if (dXExprVarPop21.isFloat()) {
                            dXExprVarOfFloat = DXExprVar.ofFloat(-dXExprVarPop21.getFloat());
                        } else {
                            throw new IllegalStateException("Can't do -" + dXExprVarPop21);
                        }
                        this.mVarStack.push(dXExprVarOfFloat);
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 38:
                    iB3toi2 = ByteUtil.b3toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi2)));
                    }
                    if (this.mActualRun) {
                        i5 = (iB3toi2 - opSize) - 1;
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 39:
                    if (this.mPrintCode) {
                        DXLog.m78471d(str);
                    }
                    if (this.mActualRun) {
                        Stack<DXExprVar> stack = this.mVarStack;
                        stack.push(DXExprVar.ofString(stack.pop().typeof()));
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 40:
                    int iB1toi4 = ByteUtil.b1toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + " argc: " + iB1toi4);
                    }
                    if (this.mActualRun) {
                        DXExprVar[] dXExprVarArr3 = new DXExprVar[iB1toi4];
                        for (int i11 = 0; i11 < iB1toi4; i11++) {
                            dXExprVarArr3[(iB1toi4 - i11) - 1] = this.mVarStack.pop();
                        }
                        DXExprVar dXExprVarPop22 = this.mVarStack.pop();
                        if (!dXExprVarPop22.isInt()) {
                            throw new IllegalArgumentException("invalid call to dx event: " + dXExprVarPop22);
                        }
                        if (dXExprDxMethodProxy != null) {
                            try {
                                DXExprVar dXExprVarCall = dXExprDxMethodProxy.call(dXRuntimeContext, dXEvent, dXExprVarPop22.getInt(), 0, iB1toi4, dXExprVarArr3);
                                if (dXExprVarCall == null) {
                                    dXExprVarCall = DXExprVar.ofUndefined();
                                }
                                this.mVarStack.push(dXExprVarCall);
                            } catch (Throwable th) {
                                throw new IllegalArgumentException("Call DxEventError: " + th.getMessage(), th);
                            }
                        } else {
                            this.mVarStack.push(DXExprVar.ofUndefined());
                        }
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 41:
                    int iB1toi5 = ByteUtil.b1toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + " argc: " + iB1toi5);
                    }
                    if (this.mActualRun) {
                        DXExprVar[] dXExprVarArr4 = new DXExprVar[iB1toi5];
                        for (int i12 = 0; i12 < iB1toi5; i12++) {
                            dXExprVarArr4[(iB1toi5 - i12) - 1] = this.mVarStack.pop();
                        }
                        DXExprVar dXExprVarPop23 = this.mVarStack.pop();
                        if (!dXExprVarPop23.isInt()) {
                            throw new IllegalArgumentException("invalid call to dx event: " + dXExprVarPop23);
                        }
                        if (dXExprDxMethodProxy != null) {
                            try {
                                long j = dXExprVarPop23.getInt();
                                str2 = "Call DxEventError: ";
                                try {
                                    DXExprVar dXExprVarCall2 = dXExprDxMethodProxy.call(dXRuntimeContext, dXEvent, j, 1, iB1toi5, dXExprVarArr4);
                                    if (dXExprVarCall2 == null) {
                                        dXExprVarCall2 = DXExprVar.ofUndefined();
                                    }
                                    this.mVarStack.push(dXExprVarCall2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw new IllegalArgumentException(str2 + th.getMessage(), th);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str2 = "Call DxEventError: ";
                            }
                        } else {
                            this.mVarStack.push(DXExprVar.ofUndefined());
                        }
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
                case 42:
                    iB3toi2 = ByteUtil.b3toi(bArr4, i7 + 1);
                    if (this.mPrintCode) {
                        DXLog.m78471d(str + String.format(" pc_inc: %d", Integer.valueOf(iB3toi2)));
                    }
                    if (this.mActualRun) {
                        DXExprVar dXExprVarPop24 = this.mVarStack.pop();
                        if (dXExprVarPop24.isNullOrUndefined()) {
                            this.mVarStack.push(DXExprVar.ofUndefined());
                            i5 = (iB3toi2 - opSize) - 1;
                        } else {
                            this.mVarStack.push(dXExprVarPop24);
                        }
                    }
                    i3 = i5;
                    bArr2 = bArr4;
                    i6++;
                    i4 = i2;
                    i5 = i3 + opSize + 1;
                    bArr4 = bArr2;
                    break;
            }
        }
    }

    private DXExprVar doMod(DXExprVar dXExprVar, DXExprVar dXExprVar2) {
        if (dXExprVar.isNumber() && dXExprVar2.isNumber()) {
            return getNumberVar(dXExprVar.asNumber() % dXExprVar2.asNumber());
        }
        throw new IllegalStateException("Can't do " + dXExprVar + " % " + dXExprVar2);
    }

    private DXExprVar doDiv(DXExprVar dXExprVar, DXExprVar dXExprVar2) {
        if (dXExprVar.isNumber() || dXExprVar2.isNumber()) {
            return getNumberVar(dXExprVar.asNumber() / dXExprVar2.asNumber());
        }
        throw new IllegalStateException("Can't do " + dXExprVar + " / " + dXExprVar2);
    }

    private DXExprVar doMul(DXExprVar dXExprVar, DXExprVar dXExprVar2) {
        if (dXExprVar.isNumber() || dXExprVar2.isNumber()) {
            return getNumberVar(dXExprVar.asNumber() * dXExprVar2.asNumber());
        }
        throw new IllegalStateException("Can't do " + dXExprVar + " * " + dXExprVar2);
    }

    private DXExprVar doSub(DXExprVar dXExprVar, DXExprVar dXExprVar2) {
        if (dXExprVar.isNumber() || dXExprVar2.isNumber()) {
            return getNumberVar(dXExprVar.convertToFloat() - dXExprVar2.convertToFloat());
        }
        throw new IllegalStateException("Can't do " + dXExprVar + " - " + dXExprVar2);
    }

    private DXExprVar doAdd(DXExprVar dXExprVar, DXExprVar dXExprVar2) {
        if (dXExprVar.isNumber() && dXExprVar2.isNumber()) {
            return getNumberVar(dXExprVar.asNumber() + dXExprVar2.asNumber());
        }
        if (dXExprVar.isFloat()) {
            dXExprVar = getNumberVar(dXExprVar.asNumber());
        }
        if (dXExprVar2.isFloat()) {
            dXExprVar2 = getNumberVar(dXExprVar2.asNumber());
        }
        return DXExprVar.ofString(dXExprVar.toString() + dXExprVar2.toString());
    }

    private DXExprVar doDXOperation(DXExprVar dXExprVar, DXExprVar dXExprVar2, DXEvent dXEvent, DXRuntimeContext dXRuntimeContext, DXAbsDinamicDataParser dXAbsDinamicDataParser) {
        DXExprVar[] dXExprVarArr = {dXExprVar, dXExprVar2};
        DXFunctionParams dXFunctionParams = new DXFunctionParams();
        dXFunctionParams.setEvent(dXEvent);
        try {
            return dXAbsDinamicDataParser.call(dXRuntimeContext, null, 2, dXExprVarArr, dXFunctionParams);
        } catch (Throwable th) {
            DXExprVar.ofNull();
            throw new IllegalArgumentException("FunctionError: " + th.getMessage(), th);
        }
    }

    private boolean strictEqual(DXExprVar dXExprVar, DXExprVar dXExprVar2) {
        if (dXExprVar2.getType() != dXExprVar.getType()) {
            return false;
        }
        switch (dXExprVar2.getType()) {
            case 0:
            case 1:
                return true;
            case 2:
                return dXExprVar2.getInt() == dXExprVar.getInt();
            case 3:
                return Double.compare(dXExprVar2.getFloat(), dXExprVar.getFloat()) == 0;
            case 4:
                return dXExprVar2.getBool() == dXExprVar.getBool();
            case 5:
                return dXExprVar2.getString().equals(dXExprVar.getString());
            case 6:
            case 7:
            case 8:
            case 9:
                return dXExprVar2.isSameObject(dXExprVar);
            default:
                throw new IllegalArgumentException("invalid type");
        }
    }

    private DXExprVar getNumberVar(double d) {
        long jRound = Math.round(d);
        if (jRound == d) {
            return DXExprVar.ofInt(jRound);
        }
        return DXExprVar.ofFloat(d);
    }

    private DXExprVar doIndex(DXRuntimeContext dXRuntimeContext, DXExprVar dXExprVar, DXExprVar dXExprVar2, boolean z) {
        switch (dXExprVar.getType()) {
            case 0:
            case 1:
                return DXExprVar.ofNull();
            case 2:
            case 3:
            case 4:
            case 9:
                return DXExprVar.ofUndefined();
            case 5:
                if (dXExprVar2.isString()) {
                    if ("length".equals(dXExprVar2.getString())) {
                        return DXExprVar.ofInt(dXExprVar.getString().length());
                    }
                    if (AtomString.ATOM_EXT_substring.equals(dXExprVar2.getString())) {
                        return DXExprEngine.getBuiltIn(AtomString.ATOM_EXT_substring);
                    }
                } else {
                    if (dXExprVar2.isInt() && z) {
                        if (dXExprVar2.getInt() < 0 || dXExprVar2.getInt() >= dXExprVar.getString().length()) {
                            return DXExprVar.ofUndefined();
                        }
                        return DXExprVar.ofString(String.valueOf(dXExprVar.getString().charAt((int) dXExprVar2.getInt())));
                    }
                    throw new IllegalStateException("get property on string is not allowed of key: " + dXExprVar2.convertToString());
                }
            case 6:
                if (dXExprVar2.isString()) {
                    if ("length".equals(dXExprVar2.getString())) {
                        return DXExprVar.ofInt(dXExprVar.getArray().size());
                    }
                    if (AtomString.ATOM_EXT_slice.equals(dXExprVar2.getString())) {
                        return DXExprEngine.getBuiltIn(AtomString.ATOM_EXT_slice);
                    }
                    if (z) {
                        return fromJSONArray(dXExprVar.getArray(), (int) dXExprVar2.convertToInt());
                    }
                    return DXExprVar.ofUndefined();
                }
                if (!dXExprVar2.isInt()) {
                    return DXExprVar.ofUndefined();
                }
                if (z) {
                    if (dXExprVar.getArray() == null) {
                        throw new IllegalStateException("get property on array is not allowed for null");
                    }
                    if (dXExprVar2.getInt() < 0 || dXExprVar2.getInt() >= r6.size()) {
                        return DXExprVar.ofUndefined();
                    }
                    return fromJSONArray(dXExprVar.getArray(), (int) dXExprVar2.getInt());
                }
                throw new IllegalStateException("get property on array is not allowed of number: " + dXExprVar2.convertToString());
            case 7:
                if (z) {
                    return fromJSONObject(dXExprVar.getObject(), dXExprVar2.toString());
                }
                if (!dXExprVar2.isString()) {
                    throw new IllegalStateException("get property object is not allowed of type: " + dXExprVar2.getTypeName());
                }
                return fromJSONObject(dXExprVar.getObject(), dXExprVar2.getString());
            case 8:
                if (!dXExprVar2.isString()) {
                    return DXExprVar.ofUndefined();
                }
                return dXExprVar.getBuiltInObject().getByString(dXExprVar2.getString());
            case 10:
                if (dXRuntimeContext.supportDataProxy() && dXExprVar2.isString() && dXExprVar.isJavaObject()) {
                    return DXExprVar.convertObjectToVar(dXRuntimeContext.getDataProxy().getValue(dXExprVar.getJavaObject(), dXExprVar2.getString()));
                }
            default:
                throw new IllegalStateException("Unsupported type: " + dXExprVar.getType());
        }
    }

    private DXExprVar fromJSONObject(JSONObject jSONObject, String str) {
        Object obj = jSONObject.get(str);
        if (obj == null) {
            return DXExprVar.ofUndefined();
        }
        return DXExprVar.convertObjectToVar(obj);
    }

    private DXExprVar fromJSONArray(JSONArray jSONArray, int i) {
        Object obj = jSONArray.get(i);
        if (obj == null) {
            return DXExprVar.ofUndefined();
        }
        return DXExprVar.convertObjectToVar(obj);
    }

    private DXExprVar readConstVar(int i) {
        DXExprVar dXExprVar = this.mConst.get(i);
        if (dXExprVar == null) {
            dXExprVar = this.mDecoder.getConst(i);
            this.mConst.set(i, dXExprVar);
        }
        if (dXExprVar != null) {
            return dXExprVar;
        }
        throw new IllegalArgumentException("Invalid const: " + i);
    }

    public void setConstTable(ArrayList<DXExprVar> arrayList) {
        this.mConst.clear();
        this.mConst.addAll(arrayList);
    }

    private boolean isBlack(DXRuntimeContext dXRuntimeContext) {
        return dXRuntimeContext.getEngineContext().isBlackExprVM();
    }
}
