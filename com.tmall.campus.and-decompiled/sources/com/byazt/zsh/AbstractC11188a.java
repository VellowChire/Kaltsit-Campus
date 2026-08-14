package com.byazt.zsh;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.hqs.C8151vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p649se.AbstractC9900i;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.AbstractC9905t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p821zr.C11179t;
import com.byazt.p821zr.C11180vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zsh.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 756, 63})
public abstract class AbstractC11188a extends AbstractC9897fo {

    /* JADX INFO: renamed from: vf */
    public final AbstractC9901ju f51300vf;

    @Override // com.byazt.p649se.AbstractC9901ju
    public void showInteractionExpressAd(Activity activity) {
    }

    public AbstractC11188a(AbstractC9901ju abstractC9901ju) {
        this.f51300vf = abstractC9901ju;
    }

    public AbstractC9901ju getNativeAd() {
        return this.f51300vf;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
        this.f51300vf.win(d);
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
        this.f51300vf.loss(d, str, str2);
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
        this.f51300vf.setPrice(d);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getVideoCoverImage() {
        return this.f51300vf.getVideoCoverImage();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Bitmap getAdLogo() {
        return this.f51300vf.getAdLogo();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getTitle() {
        return this.f51300vf.getTitle();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getDescription() {
        return this.f51300vf.getDescription();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getButtonText() {
        return this.f51300vf.getButtonText();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppScore() {
        return this.f51300vf.getAppScore();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppCommentNum() {
        return this.f51300vf.getAppCommentNum();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppSize() {
        return this.f51300vf.getAppSize();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getSource() {
        return this.f51300vf.getSource();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getIcon() {
        return this.f51300vf.getIcon();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public List<AbstractC9902l> getImageList() {
        return this.f51300vf.getImageList();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getInteractionType() {
        return this.f51300vf.getInteractionType();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getImageMode() {
        return this.f51300vf.getImageMode();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9896dt getDislikeInfo() {
        return this.f51300vf.getDislikeInfo();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9905t getComplianceInfo() {
        return this.f51300vf.getComplianceInfo();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9900i getDownloadStatusController() {
        return this.f51300vf.getDownloadStatusController();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public View getAdView() {
        View adView = this.f51300vf.getAdView();
        C8826qa.m41125dt("wzj", "3-BaseFeedAd:140016:view=".concat(String.valueOf(adView)));
        return adView;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Map<String, Object> getMediaExtraInfo() {
        return this.f51300vf.getMediaExtraInfo();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        return this.f51300vf.getDislikeDialog(activity);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
        return this.f51300vf.getDislikeDialog(dialog, numArr);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, View view, C11180vf c11180vf) {
        this.f51300vf.registerViewForInteraction(viewGroup, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, C11180vf c11180vf) {
        this.f51300vf.registerViewForInteraction(viewGroup, list, list2, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, C11180vf c11180vf) {
        this.f51300vf.registerViewForInteraction(viewGroup, list, list2, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, C11180vf c11180vf) {
        this.f51300vf.registerViewForInteraction(viewGroup, list, list2, list3, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, C11180vf c11180vf) {
        this.f51300vf.registerViewForInteraction(viewGroup, list, list2, list3, list4, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDownloadListener(C11075t c11075t) {
        this.f51300vf.setDownloadListener(c11075t);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setActivityForDownloadApp(Activity activity) {
        this.f51300vf.setActivityForDownloadApp(activity);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void render() {
        this.f51300vf.render();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setExpressRenderListener(C11179t c11179t) {
        this.f51300vf.setExpressRenderListener(c11179t);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        this.f51300vf.setDislikeCallback(activity, c8151vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        this.f51300vf.setDislikeDialog(dialog, numArr);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void uploadDislikeEvent(String str) {
        this.f51300vf.uploadDislikeEvent(str);
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        this.f51300vf.setAdInteractionListener(c11074a);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void destroy() {
        this.f51300vf.destroy();
    }
}
