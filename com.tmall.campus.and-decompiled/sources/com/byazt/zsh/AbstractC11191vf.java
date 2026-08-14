package com.byazt.zsh;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.dku.C7522a;
import com.byazt.dku.C7523vf;
import com.byazt.hqs.C8151vf;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p649se.AbstractC9898g;
import com.byazt.p649se.AbstractC9900i;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.AbstractC9905t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p732vy.AbstractC10381vf;
import com.byazt.p821zr.C11179t;
import com.byazt.p821zr.C11180vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zsh.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 756, 16})
public abstract class AbstractC11191vf extends AbstractC9898g {

    /* JADX INFO: renamed from: vf */
    public final AbstractC9897fo f51304vf;

    @Override // com.byazt.p649se.AbstractC9901ju
    public void showInteractionExpressAd(Activity activity) {
    }

    public AbstractC11191vf(AbstractC9897fo abstractC9897fo) {
        this.f51304vf = abstractC9897fo;
    }

    public AbstractC9897fo getFeedAd() {
        return this.f51304vf;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
        this.f51304vf.win(d);
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
        this.f51304vf.loss(d, str, str2);
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
        this.f51304vf.setPrice(d);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getVideoCoverImage() {
        return this.f51304vf.getVideoCoverImage();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Bitmap getAdLogo() {
        return this.f51304vf.getAdLogo();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getTitle() {
        return this.f51304vf.getTitle();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getDescription() {
        return this.f51304vf.getDescription();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getButtonText() {
        return this.f51304vf.getButtonText();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppScore() {
        return this.f51304vf.getAppScore();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppCommentNum() {
        return this.f51304vf.getAppCommentNum();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppSize() {
        return this.f51304vf.getAppSize();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getSource() {
        return this.f51304vf.getSource();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getIcon() {
        return this.f51304vf.getIcon();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public List<AbstractC9902l> getImageList() {
        return this.f51304vf.getImageList();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getInteractionType() {
        return this.f51304vf.getInteractionType();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getImageMode() {
        return this.f51304vf.getImageMode();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9896dt getDislikeInfo() {
        return this.f51304vf.getDislikeInfo();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9905t getComplianceInfo() {
        return this.f51304vf.getComplianceInfo();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9900i getDownloadStatusController() {
        return this.f51304vf.getDownloadStatusController();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public View getAdView() {
        return this.f51304vf.getAdView();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Map<String, Object> getMediaExtraInfo() {
        return this.f51304vf.getMediaExtraInfo();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        return this.f51304vf.getDislikeDialog(activity);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
        return this.f51304vf.getDislikeDialog(dialog, numArr);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, View view, C11180vf c11180vf) {
        this.f51304vf.registerViewForInteraction(viewGroup, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, C11180vf c11180vf) {
        this.f51304vf.registerViewForInteraction(viewGroup, list, list2, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, C11180vf c11180vf) {
        this.f51304vf.registerViewForInteraction(viewGroup, list, list2, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, C11180vf c11180vf) {
        this.f51304vf.registerViewForInteraction(viewGroup, list, list2, list3, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, C11180vf c11180vf) {
        this.f51304vf.registerViewForInteraction(viewGroup, list, list2, list3, list4, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDownloadListener(C11075t c11075t) {
        this.f51304vf.setDownloadListener(c11075t);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setActivityForDownloadApp(Activity activity) {
        this.f51304vf.setActivityForDownloadApp(activity);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void render() {
        this.f51304vf.render();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setExpressRenderListener(C11179t c11179t) {
        this.f51304vf.setExpressRenderListener(c11179t);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        this.f51304vf.setDislikeCallback(activity, c8151vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        this.f51304vf.setDislikeDialog(dialog, numArr);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void uploadDislikeEvent(String str) {
        this.f51304vf.uploadDislikeEvent(str);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void destroy() {
        this.f51304vf.destroy();
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public void setVideoAdListener(C7523vf c7523vf) {
        this.f51304vf.setVideoAdListener(c7523vf);
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public void setVideoRewardListener(C7522a c7522a) {
        this.f51304vf.setVideoRewardListener(c7522a);
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        this.f51304vf.setAdInteractionListener(c11074a);
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public double getVideoDuration() {
        return this.f51304vf.getVideoDuration();
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public AbstractC10381vf getCustomVideo() {
        return this.f51304vf.getCustomVideo();
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public int getAdViewWidth() {
        return this.f51304vf.getAdViewWidth();
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public int getAdViewHeight() {
        return this.f51304vf.getAdViewHeight();
    }
}
