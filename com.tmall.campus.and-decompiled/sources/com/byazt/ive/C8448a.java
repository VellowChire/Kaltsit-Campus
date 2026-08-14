package com.byazt.ive;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.dku.C7522a;
import com.byazt.dku.C7523vf;
import com.byazt.fim.C7774dt;
import com.byazt.fim.C7775i;
import com.byazt.hqs.C8151vf;
import com.byazt.p264aq.C7036t;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.AbstractC7447a;
import com.byazt.p315cx.C7450g;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.InterfaceC7495g;
import com.byazt.p321de.InterfaceC7498t;
import com.byazt.p321de.InterfaceC7500w;
import com.byazt.p321de.InterfaceC7501y;
import com.byazt.p354eq.C7675a;
import com.byazt.p354eq.C7676dt;
import com.byazt.p354eq.C7677fo;
import com.byazt.p354eq.C7681ju;
import com.byazt.p354eq.C7685t;
import com.byazt.p392gn.InterfaceC8011vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p517md.C8908t;
import com.byazt.p538nc.C9114ju;
import com.byazt.p538nc.C9115l;
import com.byazt.p538nc.C9121z;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9234l;
import com.byazt.p551nt.C9235lg;
import com.byazt.p559ob.C9274vf;
import com.byazt.p576oz.C9424dt;
import com.byazt.p617qv.InterfaceC9671dt;
import com.byazt.p617qv.InterfaceC9674vf;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9897fo;
import com.byazt.p649se.AbstractC9900i;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.AbstractC9905t;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p732vy.AbstractC10381vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p796yt.C10955a;
import com.byazt.p821zr.C11178a;
import com.byazt.p821zr.C11179t;
import com.byazt.p821zr.C11180vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ive.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 547, 63})
public class C8448a extends AbstractC9897fo {
    public static final String REGISTER_VIEW_TIP = "当前广告为模版广告，不能使用自渲染接口进行渲染，请使用render进行渲染";
    public static final String RENDER_TIP = "当前广告为自渲染广告，不能使用模版接口进行渲染，请使用registerViewForInteraction进行渲染";

    /* JADX INFO: renamed from: a */
    public AbstractC10288t f37188a;

    /* JADX INFO: renamed from: dt */
    public C7523vf f37189dt;

    /* JADX INFO: renamed from: fo */
    public C11074a f37190fo;

    /* JADX INFO: renamed from: g */
    public C11075t f37191g;

    /* JADX INFO: renamed from: i */
    public C7522a f37192i;

    /* JADX INFO: renamed from: mj */
    public C11180vf f37193mj;

    /* JADX INFO: renamed from: t */
    public C10105a f37194t;

    /* JADX INFO: renamed from: vf */
    public C7450g f37195vf;

    /* JADX INFO: renamed from: w */
    public View f37196w;

    /* JADX INFO: renamed from: y */
    public C11179t f37197y;

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getLifecycleId() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setEasyPlayWidgetListener(C11178a c11178a) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void showInteractionExpressAd(Activity activity) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
    }

    public C8448a(C7450g c7450g, AbstractC10288t abstractC10288t, C10105a c10105a) {
        this.f37195vf = c7450g;
        this.f37188a = abstractC10288t;
        if (abstractC10288t != null && abstractC10288t.getSubAdType() == 3) {
            this.f37188a.setExpressAd(true);
        }
        this.f37194t = c10105a;
        m38628vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m38628vf() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            abstractC10288t.setTTVideoListener(new InterfaceC7501y() { // from class: com.byazt.ive.a.1
                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: vf */
                public void mo32092vf() {
                    if (C8448a.this.f37189dt != null) {
                        C8448a.this.f37189dt.mo32198vf(C8448a.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: a */
                public void mo32088a() {
                    if (C8448a.this.f37189dt != null) {
                        C8448a.this.f37189dt.mo32192a(C8448a.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: t */
                public void mo32091t() {
                    if (C8448a.this.f37189dt != null) {
                        C8448a.this.f37189dt.mo32195t(C8448a.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: dt */
                public void mo32089dt() {
                    if (C8448a.this.f37189dt != null) {
                        C8448a.this.f37189dt.mo32193dt(C8448a.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: i */
                public void mo32090i() {
                    if (C8448a.this.f37189dt != null) {
                        C8448a.this.f37189dt.mo32194i(C8448a.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: vf */
                public void mo32094vf(C7303vf c7303vf) {
                    String strM43492a;
                    long jCurrentTimeMillis;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (C9224cz.m43499vf(C8448a.this.f37188a)) {
                        strM43492a = C9224cz.m43492a();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } else {
                        strM43492a = null;
                        jCurrentTimeMillis = -1;
                    }
                    C10923w.m53322vf(C8448a.this.f37188a, C8448a.this.f37194t, (C7303vf) null, 2, 0, strM43492a, jCurrentTimeMillis);
                    if (c7303vf == null || C8448a.this.f37189dt == null) {
                        return;
                    }
                    C8448a.this.f37189dt.mo32196vf(c7303vf.f30746vf, -1);
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: vf */
                public void mo32093vf(long j, long j2) {
                    if (C8448a.this.f37189dt != null) {
                        C8448a.this.f37189dt.mo32197vf(j, j2);
                    }
                }
            });
            this.f37188a.setTTAdAppDownloadListener(new InterfaceC7273a() { // from class: com.byazt.ive.a.3
                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: a */
                public void mo27521a() {
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27523vf() {
                    if (C8448a.this.f37191g != null) {
                        C8448a.this.f37191g.mo39213vf();
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27524vf(long j, long j2, int i, int i2, String str, String str2) {
                    if (C8448a.this.f37191g != null) {
                        C8448a.this.f37191g.mo39214vf(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27525vf(long j, long j2, String str, String str2) {
                    if (C8448a.this.f37191g != null) {
                        C8448a.this.f37191g.mo39211a(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: a */
                public void mo27522a(long j, long j2, String str, String str2) {
                    if (C8448a.this.f37191g != null) {
                        C8448a.this.f37191g.mo39212t(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27526vf(long j, String str, String str2) {
                    if (C8448a.this.f37191g != null) {
                        C8448a.this.f37191g.mo39215vf(j, str, str2);
                    }
                }

                @Override // com.byazt.p288bt.InterfaceC7273a
                /* JADX INFO: renamed from: vf */
                public void mo27527vf(String str, String str2) {
                    if (C8448a.this.f37191g != null) {
                        C8448a.this.f37191g.mo39216vf(str, str2);
                    }
                }
            });
            this.f37188a.setGMVideoRewardListener(new InterfaceC7495g() { // from class: com.byazt.ive.a.4
                @Override // com.byazt.p321de.InterfaceC7495g
                /* JADX INFO: renamed from: vf */
                public void mo32057vf(int i) {
                    if (C8448a.this.f37192i != null) {
                        C8448a.this.f37192i.mo32191vf(i);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public void setVideoAdListener(C7523vf c7523vf) {
        this.f37189dt = c7523vf;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public void setVideoRewardListener(C7522a c7522a) {
        this.f37192i = c7522a;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public double getVideoDuration() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getVideoDuration();
        }
        return 0.0d;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public AbstractC10381vf getCustomVideo() {
        return new C7685t(this.f37188a);
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public int getAdViewWidth() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            if (abstractC10288t.isExpressAd()) {
                View view = this.f37196w;
                if (view != null) {
                    return view.getWidth();
                }
                return 0;
            }
            AbstractC10288t abstractC10288t2 = this.f37188a;
            if (abstractC10288t2 != null) {
                return abstractC10288t2.getVideoWidth();
            }
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public int getAdViewHeight() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            if (abstractC10288t.isExpressAd()) {
                View view = this.f37196w;
                if (view != null) {
                    return view.getHeight();
                }
                return 0;
            }
            AbstractC10288t abstractC10288t2 = this.f37188a;
            if (abstractC10288t2 != null) {
                return abstractC10288t2.getVideoHeight();
            }
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getVideoCoverImage() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getVideoCoverImage();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Bitmap getAdLogo() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAdLogo();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getTitle() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAdTitle();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getDescription() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAdDescription();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getButtonText() {
        AbstractC10288t abstractC10288t = this.f37188a;
        return abstractC10288t != null ? abstractC10288t.getActionText() : "";
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppScore() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return (int) abstractC10288t.getStarRating();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppCommentNum() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAppCommentNum();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppSize() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAppSize();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getSource() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getSource();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getIcon() {
        AbstractC10288t abstractC10288t = this.f37188a;
        return new C7681ju(abstractC10288t != null ? abstractC10288t.getIconUrl() : null);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public List<AbstractC9902l> getImageList() {
        ArrayList arrayList = new ArrayList();
        AbstractC10288t abstractC10288t = this.f37188a;
        List<String> images = abstractC10288t != null ? abstractC10288t.getImages() : null;
        AbstractC10288t abstractC10288t2 = this.f37188a;
        String imageUrl = abstractC10288t2 != null ? abstractC10288t2.getImageUrl() : null;
        if (images != null) {
            if (images.size() != 0) {
                Iterator<String> it = images.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C7681ju(it.next()));
                }
            } else if (!TextUtils.isEmpty(imageUrl)) {
                AbstractC10288t abstractC10288t3 = this.f37188a;
                int imageWidth = abstractC10288t3 != null ? abstractC10288t3.getImageWidth() : 0;
                AbstractC10288t abstractC10288t4 = this.f37188a;
                arrayList.add(new C7681ju(imageUrl, imageWidth, abstractC10288t4 != null ? abstractC10288t4.getImageHeight() : 0));
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getInteractionType() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getInteractionType();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getImageMode() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getImageMode();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9896dt getDislikeInfo() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeInfo();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9905t getComplianceInfo() {
        return new C7675a(this.f37188a);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9900i getDownloadStatusController() {
        return new C7676dt(this.f37188a);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public View getAdView() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t == null) {
            return null;
        }
        if (abstractC10288t.isExpressAd()) {
            C10923w.m53305vf(this.f37194t);
            if (this.f37188a.getCallBack() != null) {
                this.f37188a.getCallBack().mo31471vf();
            }
            AbstractC10288t abstractC10288t2 = this.f37188a;
            C10923w.m53330vf(abstractC10288t2, this.f37194t, abstractC10288t2.isShowRepeatOnce(), 0);
            View adView = this.f37188a.getAdView();
            this.f37196w = adView;
            return adView;
        }
        return this.f37188a.getVideoView();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Map<String, Object> getMediaExtraInfo() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t == null) {
            return null;
        }
        Map<String, Object> mediaExtraInfo = abstractC10288t.getMediaExtraInfo();
        if (mediaExtraInfo == null) {
            C10105a c10105a = this.f37194t;
            mediaExtraInfo = AbstractC7447a.m31386t(c10105a != null ? c10105a.mo49178c() : "");
        }
        if (this.f37188a.isHasShowCallback() && C9235lg.m43543vf()) {
            String strM43541vf = C9235lg.m43541vf(C9234l.m43532vf(this.f37194t, this.f37188a, true));
            if (!TextUtils.isEmpty(strM43541vf)) {
                mediaExtraInfo.put("get_show_ecpm_info", strM43541vf);
            }
        }
        return C10955a.m53533vf(mediaExtraInfo, this.f37188a.getExtraMsg());
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeDialog(activity);
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeDialog(dialog, numArr);
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, View view, C11180vf c11180vf) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(view);
        registerViewForInteraction(viewGroup, (List<View>) null, arrayList, (List<View>) null, (List<View>) null, (View) null, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, C11180vf c11180vf) {
        registerViewForInteraction(viewGroup, (List<View>) null, list, list2, (List<View>) null, (View) null, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, C11180vf c11180vf) {
        registerViewForInteraction(viewGroup, (List<View>) null, list, list2, (List<View>) null, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, C11180vf c11180vf) {
        registerViewForInteraction(viewGroup, list, list2, list3, (List<View>) null, view, c11180vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, final List<View> list4, final View view, C11180vf c11180vf) {
        m38616a();
        if (this.f37188a != null) {
            m38632vf(c11180vf);
            m38633vf(false, new Handler.Callback() { // from class: com.byazt.ive.a.5
                @Override // android.os.Handler.Callback
                public boolean handleMessage(@NonNull Message message) {
                    if (TextUtils.equals(C8448a.this.f37188a.getAdNetWorkName(), MediationConstant.ADN_PANGLE)) {
                        C8448a.this.f37188a.registerView(viewGroup, list, list2, list3, list4, view);
                        return false;
                    }
                    C8448a.this.f37188a.registerViewForInteraction(null, viewGroup, list2, list3, list4, null, list);
                    return false;
                }
            });
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(final Activity activity, final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, C11180vf c11180vf, final C7774dt c7774dt) {
        m38616a();
        if (this.f37188a != null) {
            m38632vf(c11180vf);
            m38633vf(true, new Handler.Callback() { // from class: com.byazt.ive.a.6
                @Override // android.os.Handler.Callback
                public boolean handleMessage(@NonNull Message message) {
                    C8448a.this.f37188a.registerViewForInteraction(activity, viewGroup, list, list2, list3, C7494fo.m32042vf(c7774dt), null);
                    return false;
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38616a() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t == null || !abstractC10288t.isExpressAd()) {
            return;
        }
        C8651a.m40000a(MediationConstant.TAG, REGISTER_VIEW_TIP);
    }

    /* JADX INFO: renamed from: t */
    private void m38626t() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t == null || abstractC10288t.isExpressAd()) {
            return;
        }
        C8651a.m40000a(MediationConstant.TAG, RENDER_TIP);
    }

    /* JADX INFO: renamed from: vf */
    private void m38632vf(C11180vf c11180vf) {
        this.f37193mj = c11180vf;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDownloadListener(C11075t c11075t) {
        this.f37191g = c11075t;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setActivityForDownloadApp(Activity activity) {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            abstractC10288t.setActivityForDownloadApp(activity);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void render() {
        C11179t c11179t;
        m38626t();
        if (this.f37188a != null) {
            m38620dt();
            this.f37188a.render();
            m38631vf(this.f37188a);
            if (this.f37188a.getSubAdType() != 3 || (c11179t = this.f37197y) == null) {
                return;
            }
            c11179t.mo39314vf(this.f37196w, -1.0f, -2.0f, true);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setExpressRenderListener(C11179t c11179t) {
        this.f37197y = c11179t;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t == null || activity == null) {
            return;
        }
        abstractC10288t.setDislikeCallback(activity, c8151vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            abstractC10288t.setDislikeDialog(dialog, numArr);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void uploadDislikeEvent(String str) {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            abstractC10288t.uploadDislikeEvent(str);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void destroy() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            try {
                abstractC10288t.onDestroy();
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9758i getMediationManager() {
        return new C7677fo(new C8451t(this.f37195vf, this.f37188a, this.f37194t));
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        this.f37190fo = c11074a;
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t != null) {
            abstractC10288t.setAdInteractionListener(c11074a);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m38633vf(boolean z, Handler.Callback callback) {
        C10923w.m53305vf(this.f37194t);
        if (this.f37188a != null) {
            m38620dt();
            if (callback != null) {
                callback.handleMessage(null);
            }
            if (this.f37188a.getCallBack() != null) {
                this.f37188a.getCallBack().mo31471vf();
            }
            m38631vf(this.f37188a);
            HashMap map = new HashMap();
            map.put("has_view_binder", Boolean.valueOf(z));
            AbstractC10288t abstractC10288t = this.f37188a;
            C10923w.m53331vf(abstractC10288t, this.f37194t, abstractC10288t.isShowRepeatOnce(), 0, map);
            return;
        }
        C10923w.m53337vf((List<AbstractC10288t>) null, this.f37194t, 0);
    }

    /* JADX INFO: renamed from: dt */
    private void m38620dt() {
        int subAdType = this.f37188a.getSubAdType();
        if (subAdType != 4) {
            if (subAdType == 5) {
                m38635w();
                return;
            } else if (subAdType == 3) {
                m38622i();
                return;
            }
        }
        m38624mj();
    }

    /* JADX INFO: renamed from: i */
    private void m38622i() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t == null) {
            return;
        }
        abstractC10288t.setTTAdatperCallback(new InterfaceC8011vf() { // from class: com.byazt.ive.a.7
            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31578vf(@NonNull C7303vf c7303vf) {
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31574vf() {
                if (C8448a.this.f37188a.getDislikeCallback() != null) {
                    C8448a.this.f37188a.getDislikeCallback().mo31585vf(0, "banner ad closed", false);
                }
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31577vf(View view) {
                C8448a.this.m38629vf(view);
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: a */
            public void mo31565a(View view) {
                C8448a.this.m38617a(view);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    private void m38635w() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t == null) {
            return;
        }
        if (abstractC10288t.isExpressAd()) {
            this.f37188a.setGMDrawAdListener(new InterfaceC9671dt() { // from class: com.byazt.ive.a.8
                @Override // com.byazt.p617qv.InterfaceC9671dt
                /* JADX INFO: renamed from: vf */
                public void mo33337vf(View view, String str, int i) {
                    if (C8448a.this.f37197y instanceof C7775i) {
                        ((C7775i) C8448a.this.f37197y).m34279vf(view, str, i);
                    }
                }

                @Override // com.byazt.p617qv.InterfaceC9671dt
                /* JADX INFO: renamed from: vf */
                public void mo33335vf(float f, float f2) {
                    if (C8448a.this.f37197y != null) {
                        C8448a.this.f37197y.mo39314vf(C8448a.this.f37196w, f, f2, true);
                    }
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33336vf(View view) {
                    C8448a.this.m38629vf(view);
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33334vf() {
                    C8448a.this.m38617a((View) null);
                }
            });
        } else {
            this.f37188a.setGMDrawAdListener(new InterfaceC9674vf() { // from class: com.byazt.ive.a.9
                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33336vf(View view) {
                    C8448a.this.m38629vf(view);
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33334vf() {
                    C8448a.this.m38617a((View) null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m38624mj() {
        AbstractC10288t abstractC10288t = this.f37188a;
        if (abstractC10288t == null) {
            return;
        }
        if (abstractC10288t.isExpressAd()) {
            this.f37188a.setTTNativeAdListener(new InterfaceC7500w() { // from class: com.byazt.ive.a.10
                @Override // com.byazt.p321de.InterfaceC7500w
                /* JADX INFO: renamed from: vf */
                public void mo32087vf(View view, String str, int i) {
                    if (C8448a.this.f37197y instanceof C7775i) {
                        ((C7775i) C8448a.this.f37197y).m34279vf(view, str, i);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7500w
                /* JADX INFO: renamed from: vf */
                public void mo32086vf(float f, float f2) {
                    if (C8448a.this.f37197y != null) {
                        C8448a.this.f37197y.mo39314vf(C8448a.this.f37196w, f, f2, true);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7492a
                /* JADX INFO: renamed from: vf */
                public void mo32039vf(View view) {
                    C8448a.this.m38629vf(view);
                }

                @Override // com.byazt.p321de.InterfaceC7492a
                /* JADX INFO: renamed from: vf */
                public void mo32038vf() {
                    C8448a.this.m38617a((View) null);
                }
            });
        } else {
            this.f37188a.setTTNativeAdListener(new InterfaceC7498t() { // from class: com.byazt.ive.a.2
                @Override // com.byazt.p321de.InterfaceC7492a
                /* JADX INFO: renamed from: vf */
                public void mo32039vf(View view) {
                    C8448a.this.m38629vf(view);
                }

                @Override // com.byazt.p321de.InterfaceC7492a
                /* JADX INFO: renamed from: vf */
                public void mo32038vf() {
                    C8448a.this.m38617a((View) null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m38631vf(AbstractC10288t abstractC10288t) {
        if (C8155a.m36855a().m41494m()) {
            C10923w.m53328vf(abstractC10288t, this.f37194t, C9224cz.m43495vf(), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38629vf(View view) {
        C11179t c11179t = this.f37197y;
        if (c11179t instanceof C7775i) {
            ((C7775i) c11179t).m34278vf();
        }
        C11180vf c11180vf = this.f37193mj;
        if (c11180vf != null) {
            c11180vf.mo32410vf(view, this);
        }
        m38636y();
    }

    /* JADX INFO: renamed from: y */
    private void m38636y() {
        String strM43492a;
        long jCurrentTimeMillis;
        if (this.f37188a == null || this.f37194t == null) {
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f37188a)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str = strM43492a;
        long j = jCurrentTimeMillis;
        C9274vf.m43820i(this.f37194t.mo49178c());
        AbstractC10288t abstractC10288t = this.f37188a;
        C10923w.m53320vf(abstractC10288t, this.f37194t, 0, str, j, abstractC10288t.isClickListenRepeatOnce());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38617a(View view) {
        AbstractC10288t abstractC10288t;
        String strM43492a;
        long jCurrentTimeMillis;
        if (this.f37194t == null || (abstractC10288t = this.f37188a) == null) {
            return;
        }
        abstractC10288t.setHasShowCallback(true);
        C11179t c11179t = this.f37197y;
        if (c11179t instanceof C7775i) {
            ((C7775i) c11179t).m34277a();
        }
        C11180vf c11180vf = this.f37193mj;
        if (c11180vf != null) {
            c11180vf.mo32411vf(this);
        }
        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f37194t.mo49178c(), "show_listen") + "adSlotId：" + this.f37188a.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(this.f37188a.getAdNetworkPlatformId()));
        C9114ju c9114juM42779vf = C9114ju.m42779vf();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f37194t.mo49178c());
        c9114juM42779vf.m42791mj(sb.toString());
        C9114ju.m42779vf().m42786a(this.f37194t.mo49178c());
        C9121z.m42840vf().m42845a(this.f37194t.mo49178c(), this.f37188a.getAdNetworkSlotId());
        C9115l.m42801vf().m42805a(this.f37194t.mo49178c(), this.f37188a.getAdNetworkSlotId());
        C7036t.m27075vf(this.f37188a.getAdnName(), this.f37194t.mo49178c(), this.f37188a.getAdNetworkSlotId());
        if (this.f37188a.getCallBack() != null) {
            this.f37188a.getCallBack().mo31472vf(this.f37188a);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f37188a)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str = strM43492a;
        long j = jCurrentTimeMillis;
        boolean zIsShowListenRepeatOnce = this.f37188a.isShowListenRepeatOnce();
        if (!zIsShowListenRepeatOnce) {
            C9274vf.m43822mj(this.f37194t.mo49178c());
            C9274vf.m43824t(this.f37194t.mo49178c());
            C9424dt.m44994vf(1, this.f37194t.mo49178c(), this.f37188a.getAdType(), this.f37188a.getCpm());
        }
        C10923w.m53321vf(this.f37188a, this.f37194t, 0, str, j, zIsShowListenRepeatOnce, 1);
        C10105a c10105a = this.f37194t;
        C8908t.m41601vf(c10105a != null ? c10105a.mo49178c() : "", this.f37188a);
    }
}
