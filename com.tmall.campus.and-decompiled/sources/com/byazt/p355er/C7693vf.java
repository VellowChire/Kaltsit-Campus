package com.byazt.p355er;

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
import com.byazt.ive.C8448a;
import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.AbstractC7447a;
import com.byazt.p315cx.C7454mj;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.InterfaceC7501y;
import com.byazt.p354eq.C7677fo;
import com.byazt.p354eq.C7681ju;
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
import com.byazt.p649se.AbstractC9898g;
import com.byazt.p649se.AbstractC9900i;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p649se.AbstractC9905t;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p724vo.C10345a;
import com.byazt.p724vo.C10347vf;
import com.byazt.p732vy.AbstractC10381vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p796yt.C10955a;
import com.byazt.p821zr.C11178a;
import com.byazt.p821zr.C11179t;
import com.byazt.p821zr.C11180vf;
import com.byazt.swg.C10068vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.er.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1043, 16})
public class C7693vf extends AbstractC9898g {

    /* JADX INFO: renamed from: a */
    public AbstractC10288t f32748a;

    /* JADX INFO: renamed from: dt */
    public View f32749dt;

    /* JADX INFO: renamed from: i */
    public C11179t f32750i;

    /* JADX INFO: renamed from: mj */
    public C7523vf f32751mj;

    /* JADX INFO: renamed from: t */
    public C10105a f32752t;

    /* JADX INFO: renamed from: vf */
    public C7454mj f32753vf;

    /* JADX INFO: renamed from: w */
    public C11180vf f32754w;

    /* JADX INFO: renamed from: y */
    public C11074a f32755y;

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

    @Override // com.byazt.p649se.AbstractC9897fo
    public void setVideoRewardListener(C7522a c7522a) {
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void showInteractionExpressAd(Activity activity) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
    }

    public C7693vf(C7454mj c7454mj, AbstractC10288t abstractC10288t, C10105a c10105a) {
        this.f32753vf = c7454mj;
        this.f32748a = abstractC10288t;
        this.f32752t = c10105a;
        m33327vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m33327vf() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.setTTVideoListener(new InterfaceC7501y() { // from class: com.byazt.er.vf.1
                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: vf */
                public void mo32092vf() {
                    if (C7693vf.this.f32751mj != null) {
                        C7693vf.this.f32751mj.mo32198vf(C7693vf.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: a */
                public void mo32088a() {
                    if (C7693vf.this.f32751mj != null) {
                        C7693vf.this.f32751mj.mo32192a(C7693vf.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: t */
                public void mo32091t() {
                    if (C7693vf.this.f32751mj != null) {
                        C7693vf.this.f32751mj.mo32195t(C7693vf.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: dt */
                public void mo32089dt() {
                    if (C7693vf.this.f32751mj != null) {
                        C7693vf.this.f32751mj.mo32193dt(C7693vf.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: i */
                public void mo32090i() {
                    if (C7693vf.this.f32751mj != null) {
                        C7693vf.this.f32751mj.mo32194i(C7693vf.this);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: vf */
                public void mo32094vf(C7303vf c7303vf) {
                    String strM43492a;
                    long jCurrentTimeMillis;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (C9224cz.m43499vf(C7693vf.this.f32748a)) {
                        strM43492a = C9224cz.m43492a();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } else {
                        strM43492a = null;
                        jCurrentTimeMillis = -1;
                    }
                    C10923w.m53322vf(C7693vf.this.f32748a, C7693vf.this.f32752t, (C7303vf) null, 2, 0, strM43492a, jCurrentTimeMillis);
                    if (c7303vf == null || C7693vf.this.f32751mj == null) {
                        return;
                    }
                    C7693vf.this.f32751mj.mo32196vf(c7303vf.f30746vf, -1);
                }

                @Override // com.byazt.p321de.InterfaceC7501y
                /* JADX INFO: renamed from: vf */
                public void mo32093vf(long j, long j2) {
                    if (C7693vf.this.f32751mj != null) {
                        C7693vf.this.f32751mj.mo32197vf(j, j2);
                    }
                }
            });
        }
    }

    @Override // com.byazt.p649se.AbstractC9898g
    public void setCanInterruptVideoPlay(boolean z) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.setCanInterruptVideoPlay(z);
        }
    }

    @Override // com.byazt.p649se.AbstractC9898g
    public void setPauseIcon(Bitmap bitmap, int i) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.setPauseIcon(bitmap, i);
        }
    }

    @Override // com.byazt.p649se.AbstractC9898g
    public void setDrawVideoListener(C10068vf c10068vf) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.setDrawVideoListener(c10068vf);
        }
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public void setVideoAdListener(C7523vf c7523vf) {
        this.f32751mj = c7523vf;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public double getVideoDuration() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getVideoDuration();
        }
        return 0.0d;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public AbstractC10381vf getCustomVideo() {
        return new C10345a(this.f32748a);
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public int getAdViewWidth() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            if (abstractC10288t.isExpressAd()) {
                View view = this.f32749dt;
                if (view != null) {
                    return view.getWidth();
                }
                return 0;
            }
            AbstractC10288t abstractC10288t2 = this.f32748a;
            if (abstractC10288t2 != null) {
                return abstractC10288t2.getVideoWidth();
            }
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public int getAdViewHeight() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            if (abstractC10288t.isExpressAd()) {
                View view = this.f32749dt;
                if (view != null) {
                    return view.getHeight();
                }
                return 0;
            }
            AbstractC10288t abstractC10288t2 = this.f32748a;
            if (abstractC10288t2 != null) {
                return abstractC10288t2.getVideoHeight();
            }
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getVideoCoverImage() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getVideoCoverImage();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Bitmap getAdLogo() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAdLogo();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getTitle() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAdTitle();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getDescription() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAdDescription();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getButtonText() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getActionText();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppScore() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return (int) abstractC10288t.getStarRating();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppCommentNum() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAppCommentNum();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getAppSize() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getAppSize();
        }
        return 0;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getSource() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getSource();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9902l getIcon() {
        AbstractC10288t abstractC10288t = this.f32748a;
        return new C7681ju(abstractC10288t != null ? abstractC10288t.getIconUrl() : "");
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public List<AbstractC9902l> getImageList() {
        ArrayList arrayList = new ArrayList();
        AbstractC10288t abstractC10288t = this.f32748a;
        List<String> images = abstractC10288t != null ? abstractC10288t.getImages() : null;
        AbstractC10288t abstractC10288t2 = this.f32748a;
        String imageUrl = abstractC10288t2 != null ? abstractC10288t2.getImageUrl() : null;
        if (images != null) {
            if (images.size() != 0) {
                Iterator<String> it = images.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C7681ju(it.next()));
                }
            } else if (!TextUtils.isEmpty(imageUrl)) {
                AbstractC10288t abstractC10288t3 = this.f32748a;
                int imageWidth = abstractC10288t3 != null ? abstractC10288t3.getImageWidth() : 0;
                AbstractC10288t abstractC10288t4 = this.f32748a;
                arrayList.add(new C7681ju(imageUrl, imageWidth, abstractC10288t4 != null ? abstractC10288t4.getImageHeight() : 0));
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getInteractionType() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getInteractionType();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public int getImageMode() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getImageMode();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9896dt getDislikeInfo() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeInfo();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9905t getComplianceInfo() {
        return new C10347vf(this.f32748a);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9900i getDownloadStatusController() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getDownloadStatusController();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public View getAdView() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t == null) {
            return null;
        }
        if (abstractC10288t.isExpressAd()) {
            C10923w.m53305vf(this.f32752t);
            if (this.f32748a.getCallBack() != null) {
                this.f32748a.getCallBack().mo31471vf();
            }
            AbstractC10288t abstractC10288t2 = this.f32748a;
            C10923w.m53330vf(abstractC10288t2, this.f32752t, abstractC10288t2.isShowRepeatOnce(), 0);
            View adView = this.f32748a.getAdView();
            this.f32749dt = adView;
            return adView;
        }
        return this.f32748a.getVideoView();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public Map<String, Object> getMediaExtraInfo() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t == null) {
            return null;
        }
        Map<String, Object> mediaExtraInfo = abstractC10288t.getMediaExtraInfo();
        if (mediaExtraInfo == null) {
            C10105a c10105a = this.f32752t;
            mediaExtraInfo = AbstractC7447a.m31386t(c10105a != null ? c10105a.mo49178c() : "");
        }
        if (this.f32748a.isHasShowCallback() && C9235lg.m43543vf()) {
            String strM43541vf = C9235lg.m43541vf(C9234l.m43532vf(this.f32752t, this.f32748a, true));
            if (!TextUtils.isEmpty(strM43541vf)) {
                mediaExtraInfo.put("get_show_ecpm_info", strM43541vf);
            }
        }
        return C10955a.m53533vf(mediaExtraInfo, this.f32748a.getExtraMsg());
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeDialog(activity);
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr) {
        AbstractC10288t abstractC10288t = this.f32748a;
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
        m33319a();
        if (this.f32748a != null) {
            m33331vf(c11180vf);
            m33332vf(false, new Handler.Callback() { // from class: com.byazt.er.vf.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(@NonNull Message message) {
                    if (TextUtils.equals(C7693vf.this.f32748a.getAdNetWorkName(), MediationConstant.ADN_PANGLE)) {
                        C7693vf.this.f32748a.registerView(viewGroup, list, list2, list3, list4, view);
                        return false;
                    }
                    C7693vf.this.f32748a.registerViewForInteraction(null, viewGroup, list2, list3, list4, null, list);
                    return false;
                }
            });
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(final Activity activity, final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, C11180vf c11180vf, final C7774dt c7774dt) {
        m33319a();
        if (this.f32748a != null) {
            m33331vf(c11180vf);
            m33332vf(true, new Handler.Callback() { // from class: com.byazt.er.vf.3
                @Override // android.os.Handler.Callback
                public boolean handleMessage(@NonNull Message message) {
                    C7693vf.this.f32748a.registerViewForInteraction(activity, viewGroup, list, list2, list3, C7494fo.m32042vf(c7774dt), null);
                    return false;
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33319a() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t == null || !abstractC10288t.isExpressAd()) {
            return;
        }
        C8651a.m40000a(MediationConstant.TAG, C8448a.REGISTER_VIEW_TIP);
    }

    /* JADX INFO: renamed from: t */
    private void m33325t() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t == null || abstractC10288t.isExpressAd()) {
            return;
        }
        C8651a.m40000a(MediationConstant.TAG, C8448a.RENDER_TIP);
    }

    /* JADX INFO: renamed from: vf */
    private void m33331vf(C11180vf c11180vf) {
        this.f32754w = c11180vf;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDownloadListener(C11075t c11075t) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.setDownloadListener(c11075t);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setActivityForDownloadApp(Activity activity) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.setActivityForDownloadApp(activity);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void render() {
        m33325t();
        if (this.f32748a != null) {
            m33321dt();
            this.f32748a.render();
            m33330vf(this.f32748a);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setExpressRenderListener(C11179t c11179t) {
        this.f32750i = c11179t;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t == null || activity == null) {
            return;
        }
        abstractC10288t.setDislikeCallback(activity, c8151vf);
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.setDislikeDialog(dialog, numArr);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void uploadDislikeEvent(String str) {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.uploadDislikeEvent(str);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void destroy() {
        AbstractC10288t abstractC10288t = this.f32748a;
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
        return new C7677fo(new C7690a(this.f32753vf, this.f32748a, this.f32752t));
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        this.f32755y = c11074a;
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t != null) {
            abstractC10288t.setAdInteractionListener(c11074a);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m33332vf(boolean z, Handler.Callback callback) {
        C10923w.m53305vf(this.f32752t);
        if (this.f32748a != null) {
            m33321dt();
            if (callback != null) {
                callback.handleMessage(null);
            }
            if (this.f32748a.getCallBack() != null) {
                this.f32748a.getCallBack().mo31471vf();
            }
            m33330vf(this.f32748a);
            HashMap map = new HashMap();
            map.put("has_view_binder", Boolean.valueOf(z));
            AbstractC10288t abstractC10288t = this.f32748a;
            C10923w.m53331vf(abstractC10288t, this.f32752t, abstractC10288t.isShowRepeatOnce(), 0, map);
            return;
        }
        C10923w.m53337vf((List<AbstractC10288t>) null, this.f32752t, 0);
    }

    /* JADX INFO: renamed from: dt */
    private void m33321dt() {
        AbstractC10288t abstractC10288t = this.f32748a;
        if (abstractC10288t == null) {
            return;
        }
        if (abstractC10288t.isExpressAd()) {
            this.f32748a.setGMDrawAdListener(new InterfaceC9671dt() { // from class: com.byazt.er.vf.4
                @Override // com.byazt.p617qv.InterfaceC9671dt
                /* JADX INFO: renamed from: vf */
                public void mo33337vf(View view, String str, int i) {
                    if (C7693vf.this.f32750i instanceof C7775i) {
                        ((C7775i) C7693vf.this.f32750i).m34279vf(view, str, i);
                    }
                }

                @Override // com.byazt.p617qv.InterfaceC9671dt
                /* JADX INFO: renamed from: vf */
                public void mo33335vf(float f, float f2) {
                    if (C7693vf.this.f32750i != null) {
                        C7693vf.this.f32750i.mo39314vf(C7693vf.this.f32749dt, f, f2, true);
                    }
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33336vf(View view) {
                    C7693vf.this.m33328vf(view);
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33334vf() {
                    C7693vf.this.m33323i();
                }
            });
        } else {
            this.f32748a.setGMDrawAdListener(new InterfaceC9674vf() { // from class: com.byazt.er.vf.5
                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33336vf(View view) {
                    C7693vf.this.m33328vf(view);
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33334vf() {
                    C7693vf.this.m33323i();
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m33330vf(AbstractC10288t abstractC10288t) {
        if (C8155a.m36855a().m41494m()) {
            C10923w.m53328vf(abstractC10288t, this.f32752t, C9224cz.m43495vf(), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m33328vf(View view) {
        String strM43492a;
        long jCurrentTimeMillis;
        C11179t c11179t = this.f32750i;
        if (c11179t instanceof C7775i) {
            ((C7775i) c11179t).m34278vf();
        }
        C11180vf c11180vf = this.f32754w;
        if (c11180vf != null) {
            c11180vf.mo32410vf(view, this);
        }
        if (this.f32748a == null || this.f32752t == null) {
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f32748a)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str = strM43492a;
        long j = jCurrentTimeMillis;
        C9274vf.m43820i(this.f32752t.mo49178c());
        AbstractC10288t abstractC10288t = this.f32748a;
        C10923w.m53320vf(abstractC10288t, this.f32752t, 0, str, j, abstractC10288t.isClickListenRepeatOnce());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m33323i() {
        AbstractC10288t abstractC10288t;
        String strM43492a;
        long jCurrentTimeMillis;
        if (this.f32752t == null || (abstractC10288t = this.f32748a) == null) {
            return;
        }
        abstractC10288t.setHasShowCallback(true);
        C11179t c11179t = this.f32750i;
        if (c11179t instanceof C7775i) {
            ((C7775i) c11179t).m34277a();
        }
        C11180vf c11180vf = this.f32754w;
        if (c11180vf != null) {
            c11180vf.mo32411vf(this);
        }
        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f32752t.mo49178c(), "show_listen") + "adSlotId：" + this.f32748a.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(this.f32748a.getAdNetworkPlatformId()));
        C9114ju c9114juM42779vf = C9114ju.m42779vf();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f32752t.mo49178c());
        c9114juM42779vf.m42791mj(sb.toString());
        C9114ju.m42779vf().m42786a(this.f32752t.mo49178c());
        C9121z.m42840vf().m42845a(this.f32752t.mo49178c(), this.f32748a.getAdNetworkSlotId());
        C9115l.m42801vf().m42805a(this.f32752t.mo49178c(), this.f32748a.getAdNetworkSlotId());
        C7036t.m27075vf(this.f32748a.getAdnName(), this.f32752t.mo49178c(), this.f32748a.getAdNetworkSlotId());
        if (this.f32748a.getCallBack() != null) {
            this.f32748a.getCallBack().mo31472vf(this.f32748a);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f32748a)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str = strM43492a;
        long j = jCurrentTimeMillis;
        boolean zIsShowListenRepeatOnce = this.f32748a.isShowListenRepeatOnce();
        if (!zIsShowListenRepeatOnce) {
            C9274vf.m43822mj(this.f32752t.mo49178c());
            C9274vf.m43824t(this.f32752t.mo49178c());
            C9424dt.m44994vf(1, this.f32752t.mo49178c(), this.f32748a.getAdType(), this.f32748a.getCpm());
        }
        C10923w.m53321vf(this.f32748a, this.f32752t, 0, str, j, zIsShowListenRepeatOnce, 1);
        C10105a c10105a = this.f32752t;
        C8908t.m41601vf(c10105a != null ? c10105a.mo49178c() : "", this.f32748a);
    }
}
