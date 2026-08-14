package com.taobao.android.dxv4common.model.variable.result;

/* JADX INFO: loaded from: classes6.dex */
public class DXVariableResult {
    String errorInfo;
    short variableValueType;

    public DXVariableResult deepClone() {
        return null;
    }

    public boolean getBoolValue() {
        return false;
    }

    public double getDoubleValue() {
        return -1.0d;
    }

    public float getFloatValue() {
        return -1.0f;
    }

    public int getIntValue() {
        return -1;
    }

    public long getLongValue() {
        return -1L;
    }

    public Object getValue() {
        return null;
    }

    public void setValue(Object obj) {
    }

    public String getErrorInfo() {
        return this.errorInfo;
    }

    public void setErrorInfo(String str) {
        this.errorInfo = str;
    }

    public short getVariableValueType() {
        return this.variableValueType;
    }
}
