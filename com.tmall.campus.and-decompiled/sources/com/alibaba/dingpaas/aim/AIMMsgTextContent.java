package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgTextContent implements Serializable {
    private static final long serialVersionUID = 6800891814637130955L;
    public String encryptedText;
    public HashMap<String, String> extension;
    public String text;

    public AIMMsgTextContent(String str, String str2, HashMap<String, String> map) {
        this.text = str;
        this.encryptedText = str2;
        this.extension = map;
    }

    public AIMMsgTextContent() {
    }

    public String getText() {
        return this.text;
    }

    public String getEncryptedText() {
        return this.encryptedText;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public String toString() {
        return "AIMMsgTextContent{text=" + this.text + SymbolExpUtil.SYMBOL_COMMA + "encryptedText=" + this.encryptedText + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + C3781i.f5608d;
    }
}
