package com.taobao.android.dinamicx_v4.expr;

import android.util.SparseArray;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx_v4.expr.fuction.string.DXCompareToFunction;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.IDXAttrProxy;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionFunctionManager;
import com.taobao.android.dxv4common.v4protocol.IDXVariableProvider;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class DXExpressionVM {
    private static final String DEBUG_FILE_PATH = "/data/local/tmp/.expressionVM";
    private final IDXExpressionFunctionManager mFunctionManager;
    private boolean mPrintCode = true;
    private boolean mActualRun = true;
    private final Stack<DXExpressionVar> mVarStack = new Stack<>();

    public DXExpressionVM(IDXExpressionFunctionManager iDXExpressionFunctionManager) {
        this.mFunctionManager = iDXExpressionFunctionManager;
    }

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

    public String toString() {
        return "DXExpressionVM{ mVarStack=" + this.mVarStack + DinamicTokenizer.TokenRBR;
    }

    public DXExpressionVar run(DXRuntimeContext dXRuntimeContext, byte[] bArr, SparseArray<Object> sparseArray, IDXVariableProvider iDXVariableProvider, Map map) throws Exception {
        if (bArr == null || bArr.length <= 0) {
            throw new IllegalStateException("DXExpressionVM: empty expression bytes");
        }
        runLoop(dXRuntimeContext, bArr, bArr.length, sparseArray, iDXVariableProvider, map);
        if (this.mVarStack.size() != 1) {
            throw new IllegalStateException("DXExpressionVM: expression has error count return value");
        }
        return this.mVarStack.pop();
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x051d A[PHI: r0 r2 r14
  0x051d: PHI (r0v190 int) = (r0v78 int), (r0v80 int), (r0v194 int) binds: [B:324:0x0a3e, B:316:0x09fd, B:153:0x051b] A[DONT_GENERATE, DONT_INLINE]
  0x051d: PHI (r2v47 int) = (r2v21 int), (r2v22 int), (r2v48 int) binds: [B:324:0x0a3e, B:316:0x09fd, B:153:0x051b] A[DONT_GENERATE, DONT_INLINE]
  0x051d: PHI (r14v35 java.lang.String) = (r14v14 java.lang.String), (r14v15 java.lang.String), (r14v36 java.lang.String) binds: [B:324:0x0a3e, B:316:0x09fd, B:153:0x051b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0e12  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0e16 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0200 A[PHI: r2 r14 r16 r20
  0x0200: PHI (r2v120 int) = 
  (r2v2 int)
  (r2v5 int)
  (r2v5 int)
  (r2v5 int)
  (r2v5 int)
  (r2v6 int)
  (r2v6 int)
  (r2v7 int)
  (r2v7 int)
  (r2v8 int)
  (r2v8 int)
  (r2v9 int)
  (r2v9 int)
  (r2v10 int)
  (r2v10 int)
  (r2v11 int)
  (r2v11 int)
  (r2v13 int)
  (r2v13 int)
  (r2v15 int)
  (r2v15 int)
  (r2v17 int)
  (r2v17 int)
  (r2v19 int)
  (r2v19 int)
  (r2v21 int)
  (r2v21 int)
  (r2v22 int)
  (r2v22 int)
  (r2v23 int)
  (r2v23 int)
  (r2v25 int)
  (r2v25 int)
  (r2v27 int)
  (r2v27 int)
  (r2v29 int)
  (r2v29 int)
  (r2v31 int)
  (r2v31 int)
  (r2v32 int)
  (r2v32 int)
  (r2v33 int)
  (r2v33 int)
  (r2v34 int)
  (r2v34 int)
  (r2v35 int)
  (r2v35 int)
  (r2v36 int)
  (r2v36 int)
  (r2v37 int)
  (r2v37 int)
  (r2v38 int)
  (r2v38 int)
  (r2v39 int)
  (r2v39 int)
  (r2v40 int)
  (r2v40 int)
  (r2v41 int)
  (r2v41 int)
  (r2v42 int)
  (r2v42 int)
  (r2v43 int)
  (r2v43 int)
  (r2v44 int)
  (r2v45 int)
  (r2v45 int)
  (r2v48 int)
  (r2v49 int)
  (r2v49 int)
  (r2v93 int)
  (r2v107 int)
  (r2v122 int)
 binds: [B:445:0x0e06, B:436:0x0dcd, B:443:0x0df5, B:442:0x0de9, B:439:0x0ddd, B:430:0x0d85, B:431:0x0d87, B:424:0x0d49, B:425:0x0d4b, B:421:0x0d2e, B:422:0x0d30, B:418:0x0d07, B:419:0x0d09, B:415:0x0cdc, B:416:0x0cde, B:389:0x0c11, B:410:0x0c9c, B:372:0x0b9e, B:387:0x0c00, B:355:0x0b29, B:370:0x0b8d, B:338:0x0ab3, B:353:0x0b18, B:327:0x0a4c, B:334:0x0a87, B:322:0x0a30, B:324:0x0a3e, B:314:0x09ef, B:316:0x09fd, B:292:0x0954, B:307:0x099e, B:273:0x08dc, B:288:0x0926, B:254:0x0866, B:269:0x08b0, B:235:0x07f0, B:250:0x083a, B:232:0x07c4, B:233:0x07c6, B:229:0x0796, B:230:0x0798, B:220:0x075e, B:227:0x0780, B:210:0x0725, B:218:0x0748, B:207:0x06ff, B:208:0x0701, B:204:0x06e7, B:205:0x06e9, B:201:0x06ce, B:202:0x06d0, B:198:0x06b6, B:199:0x06b8, B:192:0x0679, B:193:0x067b, B:186:0x063c, B:187:0x063e, B:180:0x0600, B:181:0x0602, B:174:0x05c4, B:175:0x05c6, B:168:0x0586, B:169:0x0588, B:166:0x0575, B:156:0x052d, B:163:0x0557, B:153:0x051b, B:147:0x04d5, B:148:0x04d7, B:70:0x0227, B:64:0x01fe, B:145:0x04c2] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r14v60 java.lang.String) = 
  (r14v2 java.lang.String)
  (r14v3 java.lang.String)
  (r14v3 java.lang.String)
  (r14v3 java.lang.String)
  (r14v3 java.lang.String)
  (r14v4 java.lang.String)
  (r14v4 java.lang.String)
  (r14v5 java.lang.String)
  (r14v5 java.lang.String)
  (r14v6 java.lang.String)
  (r14v6 java.lang.String)
  (r14v7 java.lang.String)
  (r14v7 java.lang.String)
  (r14v8 java.lang.String)
  (r14v8 java.lang.String)
  (r14v9 java.lang.String)
  (r14v9 java.lang.String)
  (r14v10 java.lang.String)
  (r14v10 java.lang.String)
  (r14v11 java.lang.String)
  (r14v11 java.lang.String)
  (r14v12 java.lang.String)
  (r14v12 java.lang.String)
  (r14v13 java.lang.String)
  (r14v13 java.lang.String)
  (r14v14 java.lang.String)
  (r14v14 java.lang.String)
  (r14v15 java.lang.String)
  (r14v15 java.lang.String)
  (r14v16 java.lang.String)
  (r14v16 java.lang.String)
  (r14v17 java.lang.String)
  (r14v17 java.lang.String)
  (r14v18 java.lang.String)
  (r14v18 java.lang.String)
  (r14v19 java.lang.String)
  (r14v19 java.lang.String)
  (r14v20 java.lang.String)
  (r14v20 java.lang.String)
  (r14v21 java.lang.String)
  (r14v21 java.lang.String)
  (r14v22 java.lang.String)
  (r14v22 java.lang.String)
  (r14v23 java.lang.String)
  (r14v23 java.lang.String)
  (r14v24 java.lang.String)
  (r14v24 java.lang.String)
  (r14v25 java.lang.String)
  (r14v25 java.lang.String)
  (r14v26 java.lang.String)
  (r14v26 java.lang.String)
  (r14v27 java.lang.String)
  (r14v27 java.lang.String)
  (r14v28 java.lang.String)
  (r14v28 java.lang.String)
  (r14v29 java.lang.String)
  (r14v29 java.lang.String)
  (r14v30 java.lang.String)
  (r14v30 java.lang.String)
  (r14v31 java.lang.String)
  (r14v31 java.lang.String)
  (r14v32 java.lang.String)
  (r14v32 java.lang.String)
  (r14v33 java.lang.String)
  (r14v34 java.lang.String)
  (r14v34 java.lang.String)
  (r14v36 java.lang.String)
  (r14v37 java.lang.String)
  (r14v37 java.lang.String)
  (r14v43 java.lang.String)
  (r14v51 java.lang.String)
  (r14v62 java.lang.String)
 binds: [B:445:0x0e06, B:436:0x0dcd, B:443:0x0df5, B:442:0x0de9, B:439:0x0ddd, B:430:0x0d85, B:431:0x0d87, B:424:0x0d49, B:425:0x0d4b, B:421:0x0d2e, B:422:0x0d30, B:418:0x0d07, B:419:0x0d09, B:415:0x0cdc, B:416:0x0cde, B:389:0x0c11, B:410:0x0c9c, B:372:0x0b9e, B:387:0x0c00, B:355:0x0b29, B:370:0x0b8d, B:338:0x0ab3, B:353:0x0b18, B:327:0x0a4c, B:334:0x0a87, B:322:0x0a30, B:324:0x0a3e, B:314:0x09ef, B:316:0x09fd, B:292:0x0954, B:307:0x099e, B:273:0x08dc, B:288:0x0926, B:254:0x0866, B:269:0x08b0, B:235:0x07f0, B:250:0x083a, B:232:0x07c4, B:233:0x07c6, B:229:0x0796, B:230:0x0798, B:220:0x075e, B:227:0x0780, B:210:0x0725, B:218:0x0748, B:207:0x06ff, B:208:0x0701, B:204:0x06e7, B:205:0x06e9, B:201:0x06ce, B:202:0x06d0, B:198:0x06b6, B:199:0x06b8, B:192:0x0679, B:193:0x067b, B:186:0x063c, B:187:0x063e, B:180:0x0600, B:181:0x0602, B:174:0x05c4, B:175:0x05c6, B:168:0x0586, B:169:0x0588, B:166:0x0575, B:156:0x052d, B:163:0x0557, B:153:0x051b, B:147:0x04d5, B:148:0x04d7, B:70:0x0227, B:64:0x01fe, B:145:0x04c2] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r16v4 int) = 
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v0 int)
  (r16v1 int)
  (r16v0 int)
 binds: [B:445:0x0e06, B:436:0x0dcd, B:443:0x0df5, B:442:0x0de9, B:439:0x0ddd, B:430:0x0d85, B:431:0x0d87, B:424:0x0d49, B:425:0x0d4b, B:421:0x0d2e, B:422:0x0d30, B:418:0x0d07, B:419:0x0d09, B:415:0x0cdc, B:416:0x0cde, B:389:0x0c11, B:410:0x0c9c, B:372:0x0b9e, B:387:0x0c00, B:355:0x0b29, B:370:0x0b8d, B:338:0x0ab3, B:353:0x0b18, B:327:0x0a4c, B:334:0x0a87, B:322:0x0a30, B:324:0x0a3e, B:314:0x09ef, B:316:0x09fd, B:292:0x0954, B:307:0x099e, B:273:0x08dc, B:288:0x0926, B:254:0x0866, B:269:0x08b0, B:235:0x07f0, B:250:0x083a, B:232:0x07c4, B:233:0x07c6, B:229:0x0796, B:230:0x0798, B:220:0x075e, B:227:0x0780, B:210:0x0725, B:218:0x0748, B:207:0x06ff, B:208:0x0701, B:204:0x06e7, B:205:0x06e9, B:201:0x06ce, B:202:0x06d0, B:198:0x06b6, B:199:0x06b8, B:192:0x0679, B:193:0x067b, B:186:0x063c, B:187:0x063e, B:180:0x0600, B:181:0x0602, B:174:0x05c4, B:175:0x05c6, B:168:0x0586, B:169:0x0588, B:166:0x0575, B:156:0x052d, B:163:0x0557, B:153:0x051b, B:147:0x04d5, B:148:0x04d7, B:70:0x0227, B:64:0x01fe, B:145:0x04c2] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r20v44 int) = 
  (r20v0 int)
  (r20v1 int)
  (r20v1 int)
  (r20v1 int)
  (r20v1 int)
  (r20v2 int)
  (r20v2 int)
  (r20v3 int)
  (r20v3 int)
  (r20v4 int)
  (r20v4 int)
  (r20v5 int)
  (r20v5 int)
  (r20v6 int)
  (r20v6 int)
  (r20v7 int)
  (r20v7 int)
  (r20v8 int)
  (r20v8 int)
  (r20v9 int)
  (r20v9 int)
  (r20v10 int)
  (r20v10 int)
  (r20v11 int)
  (r20v11 int)
  (r20v12 int)
  (r20v12 int)
  (r20v13 int)
  (r20v13 int)
  (r20v14 int)
  (r20v14 int)
  (r20v15 int)
  (r20v15 int)
  (r20v16 int)
  (r20v16 int)
  (r20v17 int)
  (r20v17 int)
  (r20v18 int)
  (r20v18 int)
  (r20v19 int)
  (r20v19 int)
  (r20v20 int)
  (r20v20 int)
  (r20v21 int)
  (r20v21 int)
  (r20v22 int)
  (r20v22 int)
  (r20v23 int)
  (r20v23 int)
  (r20v24 int)
  (r20v24 int)
  (r20v25 int)
  (r20v25 int)
  (r20v26 int)
  (r20v26 int)
  (r20v27 int)
  (r20v27 int)
  (r20v28 int)
  (r20v28 int)
  (r20v29 int)
  (r20v29 int)
  (r20v30 int)
  (r20v30 int)
  (r20v31 int)
  (r20v32 int)
  (r20v32 int)
  (r20v33 int)
  (r20v34 int)
  (r20v34 int)
  (r20v40 int)
  (r20v42 int)
  (r20v45 int)
 binds: [B:445:0x0e06, B:436:0x0dcd, B:443:0x0df5, B:442:0x0de9, B:439:0x0ddd, B:430:0x0d85, B:431:0x0d87, B:424:0x0d49, B:425:0x0d4b, B:421:0x0d2e, B:422:0x0d30, B:418:0x0d07, B:419:0x0d09, B:415:0x0cdc, B:416:0x0cde, B:389:0x0c11, B:410:0x0c9c, B:372:0x0b9e, B:387:0x0c00, B:355:0x0b29, B:370:0x0b8d, B:338:0x0ab3, B:353:0x0b18, B:327:0x0a4c, B:334:0x0a87, B:322:0x0a30, B:324:0x0a3e, B:314:0x09ef, B:316:0x09fd, B:292:0x0954, B:307:0x099e, B:273:0x08dc, B:288:0x0926, B:254:0x0866, B:269:0x08b0, B:235:0x07f0, B:250:0x083a, B:232:0x07c4, B:233:0x07c6, B:229:0x0796, B:230:0x0798, B:220:0x075e, B:227:0x0780, B:210:0x0725, B:218:0x0748, B:207:0x06ff, B:208:0x0701, B:204:0x06e7, B:205:0x06e9, B:201:0x06ce, B:202:0x06d0, B:198:0x06b6, B:199:0x06b8, B:192:0x0679, B:193:0x067b, B:186:0x063c, B:187:0x063e, B:180:0x0600, B:181:0x0602, B:174:0x05c4, B:175:0x05c6, B:168:0x0586, B:169:0x0588, B:166:0x0575, B:156:0x052d, B:163:0x0557, B:153:0x051b, B:147:0x04d5, B:148:0x04d7, B:70:0x0227, B:64:0x01fe, B:145:0x04c2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void runLoop(DXRuntimeContext dXRuntimeContext, byte[] bArr, int i, SparseArray<Object> sparseArray, IDXVariableProvider iDXVariableProvider, Map map) throws Exception {
        String str;
        int i2;
        int i3;
        String str2;
        DXExpressionVar dXExpressionVarOfString;
        DXExpressionVar dXExpressionVarOfDouble;
        DXExpressionVar dXExpressionVarOfDouble2;
        DXExpressionVar dXExpressionVarOfDouble3;
        DXExpressionVar dXExpressionVarOfDouble4;
        int iB3toi;
        DXExpressionVar dXExpressionVarOfBool;
        DXExpressionVar dXExpressionVarOfBool2;
        DXExpressionVar dXExpressionVarOfBool3;
        DXExpressionVar dXExpressionVarOfBool4;
        DXExpressionVar dXExpressionVarOfDouble5;
        long jBtoi;
        int i4;
        int i5;
        int i6 = i;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            byte b = bArr[i7];
            int opCode = DXExpressionOPCode.getOpCode(bArr, i7);
            int opSize = DXExpressionOPCode.getOpSize(opCode);
            String opName = DXExpressionOPCode.getOpName(opCode);
            if (i7 + opSize + 1 > i6) {
                throw new IllegalStateException("DXExpressionVM: Exceed End of code");
            }
            if (!this.mPrintCode) {
                str = "";
            } else {
                str = String.format("PC: %3d %3d [count:%-3d]<size:%-3d> %-25s stack->%3d", Byte.valueOf(b), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(opSize), opName, Integer.valueOf(this.mVarStack.size()));
            }
            String str3 = str;
            int i9 = i8;
            switch (b) {
                case 0:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    if (this.mActualRun) {
                        throw new IllegalStateException("OP Invalid in pc:" + i3);
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                        throw new IllegalStateException("OP length error pc > length info:" + str2);
                    }
                    i7 = i5;
                    i6 = i2;
                    break;
                    break;
                case 1:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    int iB2toi = DXExpressionUtil.b2toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" const_id: %3d %s", Integer.valueOf(iB2toi), sparseArray.get(iB2toi)));
                    }
                    if (this.mActualRun) {
                        DXExpressionVar funcByName = this.mFunctionManager.getFuncByName((String) sparseArray.get(iB2toi));
                        if (funcByName != null) {
                            this.mVarStack.push(funcByName);
                        } else {
                            Object obj = sparseArray.get(iB2toi);
                            if (obj != null) {
                                this.mVarStack.push(DXExpressionVar.ofString((String) obj));
                            } else {
                                this.mVarStack.push(DXExpressionVar.ofNull());
                            }
                        }
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 2:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    int iB2toi2 = DXExpressionUtil.b2toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" const_id: %3d %s", Integer.valueOf(iB2toi2), sparseArray.get(iB2toi2)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofString(sparseArray.get(iB2toi2).toString()));
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 3:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.pop();
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 4:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(this.mVarStack.peek());
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 5:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(doIndex(this.mVarStack.pop(), this.mVarStack.pop(), dXRuntimeContext));
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 6:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    int iB2toi3 = DXExpressionUtil.b2toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" const_id: %d %s", Integer.valueOf(iB2toi3), sparseArray.get(iB2toi3).toString()));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(doIndex(this.mVarStack.pop(), DXExpressionVar.ofString(sparseArray.get(iB2toi3).toString()), dXRuntimeContext));
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 7:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop2 = this.mVarStack.pop();
                        if (dXExpressionVarPop2.isString() || dXExpressionVarPop.isString()) {
                            dXExpressionVarOfString = DXExpressionVar.ofString(dXExpressionVarPop2.convertToString() + dXExpressionVarPop.convertToString());
                        } else if (dXExpressionVarPop2.isDouble() || dXExpressionVarPop.isDouble()) {
                            dXExpressionVarOfString = DXExpressionVar.ofDouble(dXExpressionVarPop2.convertToDouble() + dXExpressionVarPop.convertToDouble());
                        } else if (dXExpressionVarPop2.isInt() || dXExpressionVarPop.isInt()) {
                            dXExpressionVarOfString = DXExpressionVar.ofInt(dXExpressionVarPop2.convertToInt() + dXExpressionVarPop.convertToInt());
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop2 + " + " + dXExpressionVarPop);
                        }
                        this.mVarStack.push(dXExpressionVarOfString);
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 8:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop3 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop4 = this.mVarStack.pop();
                        if (dXExpressionVarPop4.isDouble() || dXExpressionVarPop3.isDouble()) {
                            dXExpressionVarOfDouble = DXExpressionVar.ofDouble(dXExpressionVarPop4.convertToDouble() - dXExpressionVarPop3.convertToDouble());
                        } else if (dXExpressionVarPop4.isInt() || dXExpressionVarPop3.isInt()) {
                            dXExpressionVarOfDouble = DXExpressionVar.ofInt(dXExpressionVarPop4.convertToInt() - dXExpressionVarPop3.convertToInt());
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop4 + " + " + dXExpressionVarPop3);
                        }
                        this.mVarStack.push(dXExpressionVarOfDouble);
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 9:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop5 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop6 = this.mVarStack.pop();
                        if (dXExpressionVarPop6.isDouble() || dXExpressionVarPop5.isDouble()) {
                            dXExpressionVarOfDouble2 = DXExpressionVar.ofDouble(dXExpressionVarPop6.convertToDouble() * dXExpressionVarPop5.convertToDouble());
                        } else if (dXExpressionVarPop6.isInt() || dXExpressionVarPop5.isInt()) {
                            dXExpressionVarOfDouble2 = DXExpressionVar.ofInt(dXExpressionVarPop6.convertToInt() * dXExpressionVarPop5.convertToInt());
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop6 + " * " + dXExpressionVarPop5);
                        }
                        this.mVarStack.push(dXExpressionVarOfDouble2);
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 10:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop7 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop8 = this.mVarStack.pop();
                        if (dXExpressionVarPop8.isDouble() || dXExpressionVarPop7.isDouble()) {
                            dXExpressionVarOfDouble3 = DXExpressionVar.ofDouble(dXExpressionVarPop8.convertToDouble() / dXExpressionVarPop7.convertToDouble());
                        } else if (dXExpressionVarPop8.isInt() || dXExpressionVarPop7.isInt()) {
                            dXExpressionVarOfDouble3 = DXExpressionVar.ofInt(dXExpressionVarPop8.getInt() / dXExpressionVarPop7.getInt());
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop8 + " / " + dXExpressionVarPop7);
                        }
                        this.mVarStack.push(dXExpressionVarOfDouble3);
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 11:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop9 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop10 = this.mVarStack.pop();
                        if (dXExpressionVarPop10.isInt()) {
                            dXExpressionVarOfDouble4 = DXExpressionVar.ofInt(((long) dXExpressionVarPop10.getInt()) % dXExpressionVarPop9.convertToInt());
                        } else if (dXExpressionVarPop10.isDouble()) {
                            dXExpressionVarOfDouble4 = DXExpressionVar.ofDouble(dXExpressionVarPop10.convertToInt() % dXExpressionVarPop9.convertToInt());
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop10 + " + " + dXExpressionVarPop9);
                        }
                        this.mVarStack.push(dXExpressionVarOfDouble4);
                    }
                    i5 = i + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 12:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    iB3toi = DXExpressionUtil.b3toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi)));
                    }
                    int i10 = (!this.mActualRun || this.mVarStack.pop().conditionBool()) ? i3 : (iB3toi - opSize) - 1;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 13:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    iB3toi = DXExpressionUtil.b3toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi)));
                    }
                    if (!this.mActualRun || !this.mVarStack.pop().conditionBool()) {
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 14:
                case 33:
                case 34:
                case 35:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 15:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop11 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop12 = this.mVarStack.pop();
                        if (dXExpressionVarPop12.isInt()) {
                            dXExpressionVarOfBool = DXExpressionVar.ofBool(((long) dXExpressionVarPop12.getInt()) > dXExpressionVarPop11.convertToInt());
                        } else if (dXExpressionVarPop12.isDouble()) {
                            dXExpressionVarOfBool = DXExpressionVar.ofBool(DXCompareToFunction.doubleCompare(dXExpressionVarPop12.getDouble(), dXExpressionVarPop11.convertToDouble()) > 0);
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop12 + " > " + dXExpressionVarPop11);
                        }
                        this.mVarStack.push(dXExpressionVarOfBool);
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 16:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop13 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop14 = this.mVarStack.pop();
                        if (dXExpressionVarPop14.isInt()) {
                            dXExpressionVarOfBool2 = DXExpressionVar.ofBool(((long) dXExpressionVarPop14.getInt()) >= dXExpressionVarPop13.convertToInt());
                        } else if (dXExpressionVarPop14.isDouble()) {
                            dXExpressionVarOfBool2 = DXExpressionVar.ofBool(DXCompareToFunction.doubleCompare(dXExpressionVarPop14.getDouble(), dXExpressionVarPop13.convertToDouble()) >= 0);
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop14 + " >= " + dXExpressionVarPop13);
                        }
                        this.mVarStack.push(dXExpressionVarOfBool2);
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 17:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop15 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop16 = this.mVarStack.pop();
                        if (dXExpressionVarPop16.isInt()) {
                            dXExpressionVarOfBool3 = DXExpressionVar.ofBool(((long) dXExpressionVarPop16.getInt()) < dXExpressionVarPop15.convertToInt());
                        } else if (dXExpressionVarPop16.isDouble()) {
                            dXExpressionVarOfBool3 = DXExpressionVar.ofBool(DXCompareToFunction.doubleCompare(dXExpressionVarPop16.getDouble(), dXExpressionVarPop15.convertToDouble()) < 0);
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop16 + " > " + dXExpressionVarPop15);
                        }
                        this.mVarStack.push(dXExpressionVarOfBool3);
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 18:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop17 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop18 = this.mVarStack.pop();
                        if (dXExpressionVarPop18.isInt()) {
                            dXExpressionVarOfBool4 = DXExpressionVar.ofBool(((long) dXExpressionVarPop18.getInt()) <= dXExpressionVarPop17.convertToInt());
                        } else if (dXExpressionVarPop18.isDouble()) {
                            dXExpressionVarOfBool4 = DXExpressionVar.ofBool(DXCompareToFunction.doubleCompare(dXExpressionVarPop18.getDouble(), dXExpressionVarPop17.convertToDouble()) <= 0);
                        } else {
                            throw new IllegalStateException("Can't do " + dXExpressionVarPop18 + " > " + dXExpressionVarPop17);
                        }
                        this.mVarStack.push(dXExpressionVarOfBool4);
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 19:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofBool(strictEqual(this.mVarStack.pop(), this.mVarStack.pop())));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 20:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofBool(!strictEqual(this.mVarStack.pop(), this.mVarStack.pop())));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 21:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofBool(this.mVarStack.pop().conditionBool() && this.mVarStack.pop().conditionBool()));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 22:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofBool(this.mVarStack.pop().conditionBool() || this.mVarStack.pop().conditionBool()));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 23:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofBool(!this.mVarStack.pop().conditionBool()));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 24:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofBool(true));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 25:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofBool(false));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 26:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    int iB1toi = DXExpressionUtil.b1toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %d", Integer.valueOf(iB1toi)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofInt(iB1toi));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 27:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    int iB2toi4 = DXExpressionUtil.b2toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %d", Integer.valueOf(iB2toi4)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofInt(iB2toi4));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 28:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    int iB4toi = DXExpressionUtil.b4toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %d", Integer.valueOf(iB4toi)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofInt(iB4toi));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 29:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    long jB8toi = DXExpressionUtil.b8toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %d", Long.valueOf(jB8toi)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofInt(jB8toi));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 30:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    double dB8tod = DXExpressionUtil.b8tod(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" value: %f", Double.valueOf(dB8tod)));
                    }
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofDouble(dB8tod));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 31:
                case 32:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        this.mVarStack.push(DXExpressionVar.ofNull());
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 36:
                default:
                    throw new IllegalStateException("Unsupported code: " + opCode);
                case 37:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop19 = this.mVarStack.pop();
                        if (dXExpressionVarPop19.isInt()) {
                            dXExpressionVarOfDouble5 = DXExpressionVar.ofInt(-dXExpressionVarPop19.getInt());
                        } else if (dXExpressionVarPop19.isDouble()) {
                            dXExpressionVarOfDouble5 = DXExpressionVar.ofDouble(-dXExpressionVarPop19.getDouble());
                        } else {
                            throw new IllegalStateException("Can't do -" + dXExpressionVarPop19);
                        }
                        this.mVarStack.push(dXExpressionVarOfDouble5);
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 38:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    iB3toi = DXExpressionUtil.b3toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + String.format(" pc_inc: %3d", Integer.valueOf(iB3toi)));
                    }
                    if (this.mActualRun) {
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 39:
                    i2 = i6;
                    i3 = i7;
                    str2 = str3;
                    logStr(str2);
                    if (this.mActualRun) {
                        Stack<DXExpressionVar> stack = this.mVarStack;
                        stack.push(DXExpressionVar.ofString(stack.pop().typeof()));
                    }
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 40:
                    i3 = i7;
                    str2 = str3;
                    int iB3toi2 = DXExpressionUtil.b3toi(bArr, i3 + 1);
                    DXExpressionVar dXExpressionVarPop20 = this.mVarStack.pop();
                    if (dXExpressionVarPop20.isNullOrUndefined()) {
                        this.mVarStack.push(DXExpressionVar.ofUndefined());
                        if (iB3toi2 > i) {
                            throw new IllegalArgumentException("unable to goto pc " + iB3toi2);
                        }
                        i6 = i;
                        i7 = iB3toi2;
                        i8 = i9;
                        break;
                    } else {
                        i2 = i;
                        this.mVarStack.push(dXExpressionVarPop20);
                        i5 = i10 + opSize + 1;
                        i8 = i9 + 1;
                        if (i5 > i2) {
                        }
                    }
                    break;
                case 41:
                    i3 = i7;
                    str2 = str3;
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop21 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop22 = this.mVarStack.pop();
                        try {
                            if (dXExpressionVarPop22.typeof().equals(dXExpressionVarPop21.getString())) {
                                this.mVarStack.push(dXExpressionVarPop22);
                            } else {
                                throw new IllegalArgumentException("OP_AS type cast error left:" + dXExpressionVarPop22.typeof() + " right: " + dXExpressionVarPop21.getString());
                            }
                        } catch (Exception e) {
                            throw new IllegalArgumentException("OP_AS Error: " + e.getMessage(), e);
                        }
                    }
                    i2 = i;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 42:
                    i3 = i7;
                    str2 = str3;
                    if (this.mActualRun) {
                        DXExpressionVar dXExpressionVarPop23 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop24 = this.mVarStack.pop();
                        try {
                            if (dXExpressionVarPop24.typeof().equals(dXExpressionVarPop23.getString())) {
                                this.mVarStack.push(DXExpressionVar.ofJavaObject(dXExpressionVarPop24.getValue()));
                            } else {
                                this.mVarStack.push(DXExpressionVar.ofNull());
                            }
                        } catch (Exception e2) {
                            throw new IllegalArgumentException("OP_AS_OR_NULL Error: " + e2.getMessage(), e2);
                        }
                    }
                    i2 = i;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 43:
                    i3 = i7;
                    str2 = str3;
                    if (this.mActualRun) {
                        try {
                            this.mVarStack.push(DXExpressionVar.ofBool(this.mVarStack.pop().typeof().equals(this.mVarStack.pop().getString())));
                        } catch (Exception e3) {
                            throw new IllegalArgumentException("OP_IS Error: " + e3.getMessage(), e3);
                        }
                    }
                    i2 = i;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 44:
                    i3 = i7;
                    str2 = str3;
                    if (this.mActualRun) {
                        try {
                            this.mVarStack.push(DXExpressionVar.ofBool(!this.mVarStack.pop().typeof().equals(this.mVarStack.pop().getString())));
                        } catch (Exception e4) {
                            throw new IllegalArgumentException("OP_IS_NOT Error: " + e4.getMessage(), e4);
                        }
                    }
                    i2 = i;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 45:
                    i3 = i7;
                    str2 = str3;
                    int iB1toi2 = DXExpressionUtil.b1toi(bArr, i3 + 1);
                    if (this.mPrintCode) {
                        logStr(str2 + " argc: " + iB1toi2);
                    }
                    if (this.mActualRun) {
                        DXExpressionVar[] dXExpressionVarArr = new DXExpressionVar[iB1toi2];
                        for (int i11 = 0; i11 < iB1toi2; i11++) {
                            dXExpressionVarArr[(iB1toi2 - i11) - 1] = this.mVarStack.pop();
                        }
                        DXExpressionVar dXExpressionVarPop25 = this.mVarStack.pop();
                        DXExpressionVar dXExpressionVarPop26 = this.mVarStack.pop();
                        if (IDXExpressionFunctionManager.CONST_FUNC_GET_VAR.equals(dXExpressionVarPop25.toString())) {
                            this.mVarStack.push(readConstVar(dXRuntimeContext, dXExpressionVarArr[0].getString(), iDXVariableProvider));
                        } else {
                            if (!dXExpressionVarPop25.isFunction()) {
                                throw new IllegalArgumentException("call on none function value: " + dXExpressionVarPop25);
                            }
                            try {
                                this.mVarStack.push(dXExpressionVarPop25.getFunction().execute(dXRuntimeContext, dXExpressionVarPop26, iB1toi2, dXExpressionVarArr, map));
                            } catch (DXExprFunctionError e5) {
                                throw new IllegalArgumentException("FunctionError: " + (dXExpressionVarPop25.isFunction() ? dXExpressionVarPop25.getFunction().getDxFunctionName() : "empty or not fuc") + " error:" + e5.getMessage(), e5);
                            }
                        }
                    }
                    i2 = i;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 46:
                    i3 = i7;
                    str2 = str3;
                    if (this.mActualRun) {
                        this.mVarStack.pop();
                        this.mVarStack.pop();
                        try {
                            this.mVarStack.push(DXExpressionVar.ofString("OP_ASSIGN"));
                        } catch (Exception e6) {
                            throw new IllegalArgumentException("OP_ASSIGN Error: " + e6.getMessage(), e6);
                        }
                    }
                    i2 = i;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
                case 47:
                    int iB2toi5 = DXExpressionUtil.b2toi(bArr, i7 + 1);
                    int iB1toi3 = DXExpressionUtil.b1toi(bArr, i7 + 3);
                    int iB2toi6 = DXExpressionUtil.b2toi(bArr, i7 + 4);
                    int i12 = i7 + 6;
                    DXExpressionVar[] dXExpressionVarArr2 = new DXExpressionVar[iB1toi3];
                    int i13 = iB1toi3;
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < i13) {
                        int iB1toi4 = DXExpressionUtil.b1toi(bArr, i12);
                        int iB1toi5 = DXExpressionUtil.b1toi(bArr, i12 + 1);
                        int i16 = i7;
                        i12 += 2;
                        if (iB1toi4 == 37) {
                            if (i15 == 30) {
                                int i17 = i14 - 1;
                                dXExpressionVarArr2[i17] = DXExpressionVar.ofDouble(dXExpressionVarArr2[i17].getDouble() * (-1.0d));
                            } else {
                                int i18 = i14 - 1;
                                dXExpressionVarArr2[i18] = DXExpressionVar.ofInt(dXExpressionVarArr2[i18].getLong() * (-1));
                            }
                            i14--;
                            i13--;
                        } else {
                            if (iB1toi5 == 8) {
                                i4 = i13;
                                jBtoi = DXExpressionUtil.b8toi(bArr, i12);
                            } else {
                                int i19 = i13;
                                jBtoi = DXExpressionUtil.btoi(iB1toi5, bArr, i12);
                                i4 = i19;
                            }
                            if (iB1toi4 != 2) {
                                switch (iB1toi4) {
                                    case 24:
                                        dXExpressionVarArr2[i14] = DXExpressionVar.ofBool(true);
                                        break;
                                    case 25:
                                        dXExpressionVarArr2[i14] = DXExpressionVar.ofBool(false);
                                        break;
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                        dXExpressionVarArr2[i14] = DXExpressionVar.ofInt(jBtoi);
                                        break;
                                    case 30:
                                        dXExpressionVarArr2[i14] = DXExpressionVar.ofDouble(DXExpressionUtil.b8tod(bArr, i12));
                                        break;
                                    case 31:
                                        dXExpressionVarArr2[i14] = DXExpressionVar.ofNull();
                                        break;
                                }
                            } else {
                                Object obj2 = sparseArray.get((int) jBtoi);
                                if (obj2 instanceof String) {
                                    dXExpressionVarArr2[i14] = DXExpressionVar.ofString((String) obj2);
                                } else if (obj2 == null) {
                                    dXExpressionVarArr2[i14] = DXExpressionVar.ofNull();
                                } else {
                                    throw new IllegalArgumentException("OP_GET_CONST Error: " + obj2);
                                }
                            }
                            i12 += iB1toi5;
                            i13 = i4;
                        }
                        i14++;
                        i15 = iB1toi4;
                        i7 = i16;
                    }
                    int i20 = i13;
                    i3 = i7;
                    opSize += iB2toi6;
                    DXExpressionVar dXExpressionVarPop27 = this.mVarStack.pop();
                    String str4 = (String) sparseArray.get(iB2toi5);
                    if (IDXExpressionFunctionManager.CONST_FUNC_GET_VAR.equals(str4)) {
                        this.mVarStack.push(readConstVar(dXRuntimeContext, dXExpressionVarArr2[0].getString(), iDXVariableProvider));
                        str2 = str3;
                    } else {
                        DXExpressionVar funcByName2 = this.mFunctionManager.getFuncByName(str4);
                        if (funcByName2 == null) {
                            str2 = str3;
                            throw new IllegalArgumentException("找不到对应的方法 " + str4);
                        }
                        try {
                            str2 = str3;
                        } catch (DXExprFunctionError e7) {
                            e = e7;
                            str2 = str3;
                            DXExceptionUtil.printStack(e);
                        }
                        try {
                            this.mVarStack.push(funcByName2.getFunction().execute(dXRuntimeContext, dXExpressionVarPop27, i20, dXExpressionVarArr2, map));
                        } catch (DXExprFunctionError e8) {
                            e = e8;
                            DXExceptionUtil.printStack(e);
                        }
                        e = e8;
                        DXExceptionUtil.printStack(e);
                    }
                    if (this.mPrintCode) {
                        logStr(str2 + "方法名Id: " + iB2toi5 + "  funcName " + str4 + " 参数：" + Arrays.toString(dXExpressionVarArr2));
                    }
                    i2 = i;
                    i5 = i10 + opSize + 1;
                    i8 = i9 + 1;
                    if (i5 > i2) {
                    }
                    break;
            }
        }
    }

    private DXExpressionVar readConstVar(DXRuntimeContext dXRuntimeContext, String str, IDXVariableProvider iDXVariableProvider) {
        return iDXVariableProvider.getVariable(dXRuntimeContext, str).convertToExpressionVar();
    }

    public void logStr(String str) {
        if (isPrintCode()) {
            DXLog.m78477e("nov_expr", str);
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
                    throw new IllegalArgumentException("invalid type");
            }
        } else if (dXExpressionVar2.toObject() == dXExpressionVar.toObject()) {
        }
        return z;
    }

    private DXExpressionVar doIndex(DXExpressionVar dXExpressionVar, DXExpressionVar dXExpressionVar2, DXRuntimeContext dXRuntimeContext) {
        switch (dXExpressionVar.getType()) {
            case 1:
                return DXExpressionVar.ofNull();
            case 2:
                if (checkRememberValue(dXExpressionVar2)) {
                    return dXExpressionVar;
                }
                throw new IllegalStateException("get property on int is not allowed");
            case 3:
                if (checkRememberValue(dXExpressionVar2)) {
                    return dXExpressionVar;
                }
                throw new IllegalStateException("get property on float is not allowed");
            case 4:
                if (checkRememberValue(dXExpressionVar2)) {
                    return dXExpressionVar;
                }
                throw new IllegalStateException("get property on bool is not allowed");
            case 5:
                if (!dXExpressionVar2.isString() || !"length".equals(dXExpressionVar2.getString())) {
                    if (checkRememberValue(dXExpressionVar2)) {
                        return dXExpressionVar;
                    }
                    throw new IllegalStateException("get property on string is not allowed of key: " + dXExpressionVar2.convertToString());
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
                throw new IllegalStateException("get property on array is not allowed of key: " + dXExpressionVar2.convertToString());
            case 7:
                if (dXExpressionVar2.isString()) {
                    if ("size".equals(dXExpressionVar2.getString())) {
                        return DXExpressionVar.ofInt(dXExpressionVar.getMap().size());
                    }
                    DXExpressionVar dXExpressionVarFromMap = fromMap(dXExpressionVar.getMap(), dXExpressionVar2.getString());
                    return (dXExpressionVarFromMap.isNullOrUndefined() && checkRememberValue(dXExpressionVar2)) ? dXExpressionVar : dXExpressionVarFromMap;
                }
                throw new IllegalStateException("get property object is not allowed of type: " + dXExpressionVar2.getTypeName());
            case 8:
                if (!dXExpressionVar2.isString()) {
                    throw new IllegalStateException("get property on builtinObject is not allowed of type: " + dXExpressionVar2.getTypeName());
                }
                return dXExpressionVar.getBuiltInMap().getByString(dXExpressionVar2.getString());
            case 9:
                throw new IllegalStateException("get property on function is not allowed");
            case 10:
                if (!dXExpressionVar2.isString()) {
                    throw new IllegalStateException("get property object is not allowed of type: " + dXExpressionVar2.getTypeName());
                }
                if ((dXExpressionVar.getValue() instanceof DXRuntimeContext) && dXExpressionVar2.getValue().toString().equals("data")) {
                    return DXExpressionVar.ofMap(((DXRuntimeContext) dXExpressionVar.getValue()).getData());
                }
                IDXAttrProxy idxAttrProxy = dXRuntimeContext.getIdxAttrProxy();
                if (idxAttrProxy != null) {
                    Object value = idxAttrProxy.getValue(dXExpressionVar.getValue(), dXExpressionVar2.getValue().toString());
                    return (value == null && checkRememberValue(dXExpressionVar2)) ? dXExpressionVar : DXExpressionVar.ofJavaObject(value);
                }
                throw new IllegalStateException("get property object is not allowed of type: " + dXExpressionVar2.getTypeName());
            default:
                throw new IllegalStateException("Unsupported type: " + dXExpressionVar.getType());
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
