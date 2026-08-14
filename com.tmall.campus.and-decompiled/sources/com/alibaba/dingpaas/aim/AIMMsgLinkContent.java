package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgLinkContent implements Serializable {
    private static final long serialVersionUID = -3943581329527170059L;
    public String desc;
    public HashMap<String, String> extension;
    public String picMediaId;
    public String title;
    public String url;

    public AIMMsgLinkContent(String str, String str2, String str3, String str4, HashMap<String, String> map) {
        this.url = str;
        this.title = str2;
        this.desc = str3;
        this.picMediaId = str4;
        this.extension = map;
    }

    public AIMMsgLinkContent() {
    }

    public String getUrl() {
        return this.url;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getPicMediaId() {
        return this.picMediaId;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public String toString() {
        return "AIMMsgLinkContent{url=" + this.url + SymbolExpUtil.SYMBOL_COMMA + "title=" + this.title + SymbolExpUtil.SYMBOL_COMMA + "desc=" + this.desc + SymbolExpUtil.SYMBOL_COMMA + "picMediaId=" + this.picMediaId + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + C3781i.f5608d;
    }
}
