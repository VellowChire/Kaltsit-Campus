package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgFileContent implements Serializable {
    private static final long serialVersionUID = 3920819233254752589L;
    public String fileName;
    public long fileSize;
    public String fileType;
    public String localPath;
    public String mediaId;
    public String mimeType;
    public String url;

    public AIMMsgFileContent(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        this.localPath = str;
        this.fileName = str2;
        this.fileType = str3;
        this.mediaId = str4;
        this.mimeType = str5;
        this.url = str6;
        this.fileSize = j;
    }

    public AIMMsgFileContent() {
        this.fileSize = 0L;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getFileType() {
        return this.fileType;
    }

    public String getMediaId() {
        return this.mediaId;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getUrl() {
        return this.url;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String toString() {
        return "AIMMsgFileContent{localPath=" + this.localPath + SymbolExpUtil.SYMBOL_COMMA + "fileName=" + this.fileName + SymbolExpUtil.SYMBOL_COMMA + "fileType=" + this.fileType + SymbolExpUtil.SYMBOL_COMMA + "mediaId=" + this.mediaId + SymbolExpUtil.SYMBOL_COMMA + "mimeType=" + this.mimeType + SymbolExpUtil.SYMBOL_COMMA + "url=" + this.url + SymbolExpUtil.SYMBOL_COMMA + "fileSize=" + this.fileSize + C3781i.f5608d;
    }
}
