package com.taobao.android.dxcommon.func.model;

import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dxcommon.DXConstantSectionLoader;

/* JADX INFO: loaded from: classes6.dex */
public class DXFuncInvokeCodeInfo implements IDXFuncCodeInfo {
    private final int exprIndex;
    private byte funcCodeType = 2;

    @Override // com.taobao.android.dxcommon.func.model.IDXFuncCodeInfo
    public void init(DXCodeReader dXCodeReader, DXConstantSectionLoader dXConstantSectionLoader) {
    }

    public DXFuncInvokeCodeInfo(int i) {
        this.exprIndex = i;
    }

    public int getExprIndex() {
        return this.exprIndex;
    }

    @Override // com.taobao.android.dxcommon.func.model.IDXFuncCodeInfo
    public byte getFuncCodeType() {
        return this.funcCodeType;
    }
}
