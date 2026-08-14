package com.taobao.android.dinamicx.widget;

import android.util.SparseArray;
import com.taobao.android.dxcommon.func.model.DXFuncModel;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXOriginTreeProperty {
    SparseArray<String> constantContent;
    SparseArray<byte[]> exprGroupArray;
    Map<String, Short> funNameToIndexMap;
    private Map<String, DXFuncModel> funcModelMap;
    List<DXFuncModel> funcModels;

    public SparseArray<String> getConstantContent() {
        return this.constantContent;
    }

    public void setConstantContent(SparseArray<String> sparseArray) {
        this.constantContent = sparseArray;
    }

    public SparseArray<byte[]> getExprGroupArray() {
        return this.exprGroupArray;
    }

    public void setExprGroupArray(SparseArray<byte[]> sparseArray) {
        this.exprGroupArray = sparseArray;
    }

    public List<DXFuncModel> getFuncModels() {
        return this.funcModels;
    }

    public void setFuncModels(List<DXFuncModel> list) {
        this.funcModels = list;
    }

    public Map<String, Short> getFunNameToIndexMap() {
        return this.funNameToIndexMap;
    }

    public void setFunNameToIndexMap(Map<String, Short> map) {
        this.funNameToIndexMap = map;
    }
}
