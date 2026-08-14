package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgContent implements Serializable {
    private static final long serialVersionUID = 2592248770349950272L;
    public AIMMsgAudioContent audioContent;
    public AIMMsgCombineForwardContent combineForwardContent;
    public AIMMsgContentType contentType;
    public AIMMsgCustomContent customContent;
    public AIMMsgFileContent fileContent;
    public AIMMsgGeoContent geoContent;
    public AIMMsgImageContent imageContent;
    public AIMMsgLinkContent linkContent;
    public AIMMsgReplyContent replyContent;
    public AIMMsgStructContent structContent;
    public AIMMsgTextContent textContent;
    public AIMMsgVideoContent videoContent;

    public AIMMsgContent(AIMMsgContentType aIMMsgContentType, AIMMsgTextContent aIMMsgTextContent, AIMMsgImageContent aIMMsgImageContent, AIMMsgAudioContent aIMMsgAudioContent, AIMMsgVideoContent aIMMsgVideoContent, AIMMsgGeoContent aIMMsgGeoContent, AIMMsgCustomContent aIMMsgCustomContent, AIMMsgStructContent aIMMsgStructContent, AIMMsgLinkContent aIMMsgLinkContent, AIMMsgFileContent aIMMsgFileContent, AIMMsgReplyContent aIMMsgReplyContent, AIMMsgCombineForwardContent aIMMsgCombineForwardContent) {
        this.contentType = AIMMsgContentType.CONTENT_TYPE_UNKNOW;
        if (aIMMsgContentType != null) {
            this.contentType = aIMMsgContentType;
        }
        this.textContent = aIMMsgTextContent;
        this.imageContent = aIMMsgImageContent;
        this.audioContent = aIMMsgAudioContent;
        this.videoContent = aIMMsgVideoContent;
        this.geoContent = aIMMsgGeoContent;
        this.customContent = aIMMsgCustomContent;
        this.structContent = aIMMsgStructContent;
        this.linkContent = aIMMsgLinkContent;
        this.fileContent = aIMMsgFileContent;
        this.replyContent = aIMMsgReplyContent;
        this.combineForwardContent = aIMMsgCombineForwardContent;
    }

    public AIMMsgContent() {
        this.contentType = AIMMsgContentType.CONTENT_TYPE_UNKNOW;
    }

    public AIMMsgContentType getContentType() {
        return this.contentType;
    }

    public AIMMsgTextContent getTextContent() {
        return this.textContent;
    }

    public AIMMsgImageContent getImageContent() {
        return this.imageContent;
    }

    public AIMMsgAudioContent getAudioContent() {
        return this.audioContent;
    }

    public AIMMsgVideoContent getVideoContent() {
        return this.videoContent;
    }

    public AIMMsgGeoContent getGeoContent() {
        return this.geoContent;
    }

    public AIMMsgCustomContent getCustomContent() {
        return this.customContent;
    }

    public AIMMsgStructContent getStructContent() {
        return this.structContent;
    }

    public AIMMsgLinkContent getLinkContent() {
        return this.linkContent;
    }

    public AIMMsgFileContent getFileContent() {
        return this.fileContent;
    }

    public AIMMsgReplyContent getReplyContent() {
        return this.replyContent;
    }

    public AIMMsgCombineForwardContent getCombineForwardContent() {
        return this.combineForwardContent;
    }

    public String toString() {
        return "AIMMsgContent{contentType=" + this.contentType + SymbolExpUtil.SYMBOL_COMMA + "textContent=" + this.textContent + SymbolExpUtil.SYMBOL_COMMA + "imageContent=" + this.imageContent + SymbolExpUtil.SYMBOL_COMMA + "audioContent=" + this.audioContent + SymbolExpUtil.SYMBOL_COMMA + "videoContent=" + this.videoContent + SymbolExpUtil.SYMBOL_COMMA + "geoContent=" + this.geoContent + SymbolExpUtil.SYMBOL_COMMA + "customContent=" + this.customContent + SymbolExpUtil.SYMBOL_COMMA + "structContent=" + this.structContent + SymbolExpUtil.SYMBOL_COMMA + "linkContent=" + this.linkContent + SymbolExpUtil.SYMBOL_COMMA + "fileContent=" + this.fileContent + SymbolExpUtil.SYMBOL_COMMA + "replyContent=" + this.replyContent + SymbolExpUtil.SYMBOL_COMMA + "combineForwardContent=" + this.combineForwardContent + C3781i.f5608d;
    }
}
