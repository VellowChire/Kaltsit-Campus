package com.meishu.sdk.core.loader;

import com.meishu.sdk.activity.C15897a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes5.dex */
public class ShareInfo {
    private String currentUrl;
    private String shareInfo;

    public ShareInfo(String str, String str2) {
        this.shareInfo = str;
        this.currentUrl = str2;
    }

    public String getCurrentUrl() {
        return this.currentUrl;
    }

    public String getShareInfo() {
        return this.shareInfo;
    }

    public void setCurrentUrl(String str) {
        this.currentUrl = str;
    }

    public void setShareInfo(String str) {
        this.shareInfo = str;
    }

    public String toString() {
        StringBuilder sbM71655a = C15897a.m71655a("ShareInfo{shareInfo='");
        sbM71655a.append(this.shareInfo);
        sbM71655a.append(DinamicTokenizer.TokenSQ);
        sbM71655a.append(", currentUrl='");
        sbM71655a.append(this.currentUrl);
        sbM71655a.append(DinamicTokenizer.TokenSQ);
        sbM71655a.append(DinamicTokenizer.TokenRBR);
        return sbM71655a.toString();
    }
}
