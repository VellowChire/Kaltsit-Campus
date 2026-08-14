package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status.StatusTextModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status.StatusTitleModel;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.weex_framework.common.MUSConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ViewModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "animationType")
    private String animationType;

    @InterfaceC6439ng(key = "assetId")
    private String assetsId;

    @InterfaceC6439ng(key = "bgColor")
    private String bgColor;

    @InterfaceC6439ng(key = "borderColor")
    private String borderColor;

    @InterfaceC6439ng(key = "borderRadius")
    private String borderRadius;

    @InterfaceC6439ng(key = "borderSize")
    private String borderSize;
    private String cmd5;

    @InterfaceC6439ng(key = "controlType")
    private String controlType;

    @InterfaceC6439ng(key = "fontSize")
    private int fontSize;

    @InterfaceC6439ng(key = "fontWeight")
    private float fontWeight;

    @InterfaceC6439ng(key = XQRichTextView.IMAGE_URL)
    private String imgUrl;

    @InterfaceC6439ng(key = "interactiveSubTitle")
    private StatusTitleModel interactiveSubTitle;

    @InterfaceC6439ng(key = "interactiveTitle")
    private StatusTitleModel interactiveTitle;

    @InterfaceC6439ng(key = "lineCount")
    private int lineCount;

    @InterfaceC6439ng(key = "lineHeight")
    private float lineHeight;

    @InterfaceC6439ng(key = "replay")
    private int replay;

    @InterfaceC6439ng(key = "scrollInterval")
    private int scrollInterval;

    @InterfaceC6439ng(key = MUSConstants.TEXT_ALIGN)
    private String textAlign;

    @InterfaceC6439ng(key = "textColor")
    private String textColor;

    @InterfaceC6439ng(key = "title")
    private String title;

    @InterfaceC6439ng(key = "titleInfo")
    private StatusTextModel titleInfo;

    @InterfaceC6439ng(key = "isBlur")
    private boolean useGaussianBlur;

    @InterfaceC6439ng(key = "voiceOn")
    private int voiceOn;

    public ViewModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getAnimationType() {
        return this.animationType;
    }

    public String getAssetsId() {
        return this.assetsId;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getBorderColor() {
        return this.borderColor;
    }

    public String getBorderRadius() {
        return this.borderRadius;
    }

    public String getBorderSize() {
        return this.borderSize;
    }

    public String getCMD5() {
        return this.cmd5;
    }

    public String getControlType() {
        return this.controlType;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public float getFontWeight() {
        return this.fontWeight;
    }

    public String getImageURL() {
        return this.imgUrl;
    }

    public StatusTitleModel getInteractiveSubTitle() {
        return this.interactiveSubTitle;
    }

    public StatusTitleModel getInteractiveTitle() {
        return this.interactiveTitle;
    }

    public int getLineCount() {
        int i = this.lineCount;
        if (i > 0) {
            return i;
        }
        return 1;
    }

    public float getLineHeight() {
        return this.lineHeight;
    }

    public int getReplay() {
        return this.replay;
    }

    public int getScrollInterval() {
        return this.scrollInterval;
    }

    public String getTextAlign() {
        return this.textAlign;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public String getTitle() {
        return this.title;
    }

    public StatusTextModel getTitleInfo() {
        return this.titleInfo;
    }

    public boolean isMute() {
        return this.voiceOn <= 0;
    }

    public void setCMD5(String str) {
        this.cmd5 = str;
    }

    public boolean useGaussianBlur() {
        return this.useGaussianBlur;
    }
}
