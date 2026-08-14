package com.anythink.core.api;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class ATCustomContentInfo {
    ATAdInfo atAdInfo;
    double customContentDouble;
    Object customContentObject;
    String customContentString;

    public ATCustomContentInfo(String str, Object obj) {
        this.customContentDouble = -1.0d;
        this.customContentString = str;
        this.customContentObject = obj;
    }

    public ATCustomContentInfo(double d, Object obj) {
        this.customContentDouble = d;
        this.customContentObject = obj;
    }

    public String getCustomContentString() {
        return this.customContentString;
    }

    public double getCustomContentDouble() {
        return this.customContentDouble;
    }

    public Object getCustomContentObject() {
        return this.customContentObject;
    }

    public ATAdInfo getAdInfo() {
        return this.atAdInfo;
    }

    public void setATAdInfo(ATAdInfo aTAdInfo) {
        this.atAdInfo = aTAdInfo;
    }

    public String toString() {
        return "ATCustomContentInfo{customContentString='" + this.customContentString + DinamicTokenizer.TokenSQ + ", customContentDouble=" + this.customContentDouble + ", customContentObject=" + this.customContentObject + DinamicTokenizer.TokenRBR;
    }
}
