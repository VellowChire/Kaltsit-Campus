package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMShareLink implements Serializable {
    private static final long serialVersionUID = -3792093533092020086L;
    public String desc;
    public String picMediaId;
    public String title;
    public String url;

    public AIMShareLink(String str, String str2, String str3, String str4) {
        this.url = str;
        this.title = str2;
        this.desc = str3;
        this.picMediaId = str4;
    }

    public AIMShareLink() {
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

    public String toString() {
        return "AIMShareLink{url=" + this.url + SymbolExpUtil.SYMBOL_COMMA + "title=" + this.title + SymbolExpUtil.SYMBOL_COMMA + "desc=" + this.desc + SymbolExpUtil.SYMBOL_COMMA + "picMediaId=" + this.picMediaId + C3781i.f5608d;
    }
}
