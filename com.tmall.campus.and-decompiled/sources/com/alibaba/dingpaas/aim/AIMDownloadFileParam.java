package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMDownloadFileParam implements Serializable {
    private static final long serialVersionUID = -5193312235886561442L;
    public String downloadUrl;
    public String path;

    public AIMDownloadFileParam(String str, String str2) {
        this.downloadUrl = str;
        this.path = str2;
    }

    public AIMDownloadFileParam() {
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getPath() {
        return this.path;
    }

    public String toString() {
        return "AIMDownloadFileParam{downloadUrl=" + this.downloadUrl + SymbolExpUtil.SYMBOL_COMMA + "path=" + this.path + C3781i.f5608d;
    }
}
