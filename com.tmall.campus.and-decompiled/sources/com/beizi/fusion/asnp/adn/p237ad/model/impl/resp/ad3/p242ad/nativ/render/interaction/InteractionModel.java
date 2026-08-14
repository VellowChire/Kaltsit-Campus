package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction;

import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.EulerAngleModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.ShakeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.SlideModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class InteractionModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "autoClose")
    private int autoClose;

    @InterfaceC6439ng(key = "bindEvent")
    private String bindEvent;

    @InterfaceC6439ng(key = "clickRemoveSensor")
    private boolean clickRemoveSensor;

    @InterfaceC6439ng(key = "coolTime")
    private long coolTime;

    @InterfaceC6439ng(key = "countDownTime")
    private int countDownTime;

    @InterfaceC6439ng(key = "interactionDuration")
    private int duration;

    @InterfaceC6439ng(key = "eulerAngle")
    private EulerAngleModel eulerAngle;

    @InterfaceC6439ng(key = "execution")
    private String execution;

    @InterfaceC6439ng(key = "feedbackAnimation")
    private int feedbackAnimation;

    @InterfaceC6439ng(key = "hideRemoveSensor")
    private boolean hideRemoveSensor;

    @InterfaceC6439ng(key = "passivationTime")
    private long passivationTime;

    @InterfaceC6439ng(key = "passivationType")
    private int passivationType;

    @InterfaceC6439ng(key = "protectTime")
    private long protectTime;

    @InterfaceC6439ng(key = "shake")
    private ShakeModel shake;

    @InterfaceC6439ng(key = "slide")
    private SlideModel slideModel;

    public InteractionModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getBindEvent() {
        ShakeModel shakeModel;
        return (TextUtils.isEmpty(this.bindEvent) || "none".equalsIgnoreCase(this.bindEvent)) ? "" : (!"shake".equals(this.bindEvent) || (shakeModel = this.shake) == null || shakeModel.getRegulatoryAngle() == null) ? this.bindEvent : "mixed";
    }

    public long getCoolTime() {
        return this.coolTime;
    }

    public int getCountDownTime() {
        return this.countDownTime;
    }

    public int getDuration() {
        return this.duration;
    }

    public EulerAngleModel getEulerAngle() {
        return this.eulerAngle;
    }

    public String getExecution() {
        return this.execution;
    }

    public int getFeedbackAnimation() {
        return this.feedbackAnimation;
    }

    public long getPassivationTime() {
        return this.passivationTime;
    }

    public int getPassivationType() {
        return this.passivationType;
    }

    public long getProtectTime() {
        return this.protectTime;
    }

    public ShakeModel getShake() {
        return this.shake;
    }

    public SlideModel getSlideModel() {
        return this.slideModel;
    }

    public boolean isAutoSkip() {
        return this.autoClose == 1;
    }

    public boolean isClickRemoveSensor() {
        return this.clickRemoveSensor;
    }

    public boolean isHideRemoveSensor() {
        return this.hideRemoveSensor;
    }
}
