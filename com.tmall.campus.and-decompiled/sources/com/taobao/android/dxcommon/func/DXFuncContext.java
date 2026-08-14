package com.taobao.android.dxcommon.func;

import android.util.SparseArray;
import com.taobao.android.dxcommon.IDXRuntimeContext;

/* JADX INFO: loaded from: classes6.dex */
public class DXFuncContext implements IDXFuncContext {
    int apiVersion;
    SparseArray<String> constantStringArray;
    SparseArray<byte[]> exprGroupArray;
    IDXRuntimeContext runtimeContext;

    public DXFuncContext(SparseArray<byte[]> sparseArray, SparseArray<String> sparseArray2, int i, IDXRuntimeContext iDXRuntimeContext) {
        this.exprGroupArray = sparseArray;
        this.constantStringArray = sparseArray2;
        this.apiVersion = i;
        this.runtimeContext = iDXRuntimeContext;
    }

    @Override // com.taobao.android.dxcommon.func.IDXFuncContext
    public byte[] getExprBytesByIndex(int i) {
        SparseArray<byte[]> sparseArray = this.exprGroupArray;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    @Override // com.taobao.android.dxcommon.func.IDXFuncContext
    public String getConstantStringByIndex(int i) {
        SparseArray<String> sparseArray = this.constantStringArray;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    @Override // com.taobao.android.dxcommon.func.IDXFuncContext
    public int getApiVersion() {
        return this.apiVersion;
    }

    @Override // com.taobao.android.dxcommon.func.IDXFuncContext
    public IDXRuntimeContext getIDXRuntimeContext() {
        return this.runtimeContext;
    }
}
