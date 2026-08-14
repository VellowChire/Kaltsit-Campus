package com.taobao.android.dxcommon.func;

import com.taobao.android.dxcommon.IDXRuntimeContext;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXFuncContext {
    int getApiVersion();

    String getConstantStringByIndex(int i);

    byte[] getExprBytesByIndex(int i);

    IDXRuntimeContext getIDXRuntimeContext();
}
