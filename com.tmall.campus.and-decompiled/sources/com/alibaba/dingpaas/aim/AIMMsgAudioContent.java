package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgAudioContent implements Serializable {
    private static final long serialVersionUID = 8327191143264808589L;
    public AIMMsgAudioType audioType;
    public byte[] binaryData;
    public long duration;
    public String localPath;
    public String mediaId;
    public String mimeType;
    public String uploadPath;
    public String url;

    public AIMMsgAudioContent(String str, String str2, String str3, String str4, String str5, byte[] bArr, AIMMsgAudioType aIMMsgAudioType, long j) {
        this.audioType = AIMMsgAudioType.AUDIO_TYPE_UNKNOWN;
        this.duration = 0L;
        this.localPath = str;
        this.uploadPath = str2;
        this.mimeType = str3;
        this.url = str4;
        this.mediaId = str5;
        this.binaryData = bArr;
        if (aIMMsgAudioType != null) {
            this.audioType = aIMMsgAudioType;
        }
        this.duration = j;
    }

    public AIMMsgAudioContent() {
        this.audioType = AIMMsgAudioType.AUDIO_TYPE_UNKNOWN;
        this.duration = 0L;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getUploadPath() {
        return this.uploadPath;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getUrl() {
        return this.url;
    }

    public String getMediaId() {
        return this.mediaId;
    }

    public byte[] getBinaryData() {
        return this.binaryData;
    }

    public AIMMsgAudioType getAudioType() {
        return this.audioType;
    }

    public long getDuration() {
        return this.duration;
    }

    public String toString() {
        return "AIMMsgAudioContent{localPath=" + this.localPath + SymbolExpUtil.SYMBOL_COMMA + "uploadPath=" + this.uploadPath + SymbolExpUtil.SYMBOL_COMMA + "mimeType=" + this.mimeType + SymbolExpUtil.SYMBOL_COMMA + "url=" + this.url + SymbolExpUtil.SYMBOL_COMMA + "mediaId=" + this.mediaId + SymbolExpUtil.SYMBOL_COMMA + "binaryData=" + this.binaryData + SymbolExpUtil.SYMBOL_COMMA + "audioType=" + this.audioType + SymbolExpUtil.SYMBOL_COMMA + "duration=" + this.duration + C3781i.f5608d;
    }
}
