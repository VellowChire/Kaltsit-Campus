package com.taobao.android.dxcommon.func.model;

import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dxcommon.DXConstantSectionLoader;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXFuncCodeInfo {
    byte getFuncCodeType();

    void init(DXCodeReader dXCodeReader, DXConstantSectionLoader dXConstantSectionLoader);
}
