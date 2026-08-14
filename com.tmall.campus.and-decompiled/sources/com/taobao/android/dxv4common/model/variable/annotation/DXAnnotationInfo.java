package com.taobao.android.dxv4common.model.variable.annotation;

/* JADX INFO: loaded from: classes6.dex */
public class DXAnnotationInfo {
    private String annotationKeyPath;
    private short annotationType;
    private int annotationValueIndex;

    public DXAnnotationInfo(short s, String str, int i) {
        this.annotationType = s;
        this.annotationKeyPath = str;
        this.annotationValueIndex = i;
    }

    public short getAnnotationType() {
        return this.annotationType;
    }

    public String getAnnotationKeyPath() {
        return this.annotationKeyPath;
    }

    public int getAnnotationValueIndex() {
        return this.annotationValueIndex;
    }
}
