package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgSimpleContent implements Serializable {
    private static final long serialVersionUID = 5381698275657520350L;
    public AIMMsgAudioContent audioContent;
    public AIMMsgCustomContent customContent;
    public AIMMsgFileContent fileContent;
    public AIMMsgGeoContent geoContent;
    public AIMMsgImageContent imageContent;
    public AIMMsgLinkContent linkContent;
    public AIMMsgStructContent structContent;
    public AIMMsgTextContent textContent;
    public AIMMsgVideoContent videoContent;

    public AIMMsgSimpleContent(AIMMsgTextContent aIMMsgTextContent, AIMMsgImageContent aIMMsgImageContent, AIMMsgAudioContent aIMMsgAudioContent, AIMMsgVideoContent aIMMsgVideoContent, AIMMsgGeoContent aIMMsgGeoContent, AIMMsgCustomContent aIMMsgCustomContent, AIMMsgStructContent aIMMsgStructContent, AIMMsgLinkContent aIMMsgLinkContent, AIMMsgFileContent aIMMsgFileContent) {
        this.textContent = aIMMsgTextContent;
        this.imageContent = aIMMsgImageContent;
        this.audioContent = aIMMsgAudioContent;
        this.videoContent = aIMMsgVideoContent;
        this.geoContent = aIMMsgGeoContent;
        this.customContent = aIMMsgCustomContent;
        this.structContent = aIMMsgStructContent;
        this.linkContent = aIMMsgLinkContent;
        this.fileContent = aIMMsgFileContent;
    }

    public AIMMsgSimpleContent() {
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

    public String toString() {
        return "AIMMsgSimpleContent{textContent=" + this.textContent + SymbolExpUtil.SYMBOL_COMMA + "imageContent=" + this.imageContent + SymbolExpUtil.SYMBOL_COMMA + "audioContent=" + this.audioContent + SymbolExpUtil.SYMBOL_COMMA + "videoContent=" + this.videoContent + SymbolExpUtil.SYMBOL_COMMA + "geoContent=" + this.geoContent + SymbolExpUtil.SYMBOL_COMMA + "customContent=" + this.customContent + SymbolExpUtil.SYMBOL_COMMA + "structContent=" + this.structContent + SymbolExpUtil.SYMBOL_COMMA + "linkContent=" + this.linkContent + SymbolExpUtil.SYMBOL_COMMA + "fileContent=" + this.fileContent + C3781i.f5608d;
    }
}
