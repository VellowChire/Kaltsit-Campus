package com.taobao.android.dxcommon.func.model;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXFuncModel {
    private int argc;
    private List<IDXFuncCodeInfo> codeInfoList;
    private String funcName;
    private short[] paramsIndex;
    private short[] paramsType;
    private short returnType;

    public List<IDXFuncCodeInfo> getCodeInfoList() {
        return this.codeInfoList;
    }

    public DXFuncModel(String str, int i, short[] sArr, short[] sArr2, short s, List<IDXFuncCodeInfo> list) {
        this.funcName = str;
        this.argc = i;
        this.paramsType = sArr;
        this.paramsIndex = sArr2;
        this.returnType = s;
        this.codeInfoList = list;
    }

    public String getFuncName() {
        return this.funcName;
    }

    public int getArgc() {
        return this.argc;
    }

    public short[] getParamsType() {
        return this.paramsType;
    }

    public short[] getParamsIndex() {
        return this.paramsIndex;
    }

    public short getReturnType() {
        return this.returnType;
    }
}
