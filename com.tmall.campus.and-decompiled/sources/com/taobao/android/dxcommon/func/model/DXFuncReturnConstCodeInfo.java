package com.taobao.android.dxcommon.func.model;

import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dxcommon.DXConstantSectionLoader;
import com.taobao.android.dxcommon.func.DXFuncUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXFuncReturnConstCodeInfo implements IDXFuncCodeInfo {
    private final byte funcCodeType = 3;
    private byte returnType;
    private Object value;

    @Override // com.taobao.android.dxcommon.func.model.IDXFuncCodeInfo
    public byte getFuncCodeType() {
        return (byte) 3;
    }

    public DXFuncReturnConstCodeInfo(byte b) {
        this.returnType = b;
    }

    @Override // com.taobao.android.dxcommon.func.model.IDXFuncCodeInfo
    public void init(DXCodeReader dXCodeReader, DXConstantSectionLoader dXConstantSectionLoader) {
        this.value = DXFuncUtil.readConstValueFromBinary(dXConstantSectionLoader, dXCodeReader, this.returnType);
    }

    public Object getValue() {
        return this.value;
    }
}
