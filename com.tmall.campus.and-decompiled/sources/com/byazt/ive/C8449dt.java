package com.byazt.ive;

import android.app.Activity;
import android.app.Dialog;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.anythink.core.common.p157m.C4913q;
import com.byazt.fim.C7773a;
import com.byazt.fim.C7774dt;
import com.byazt.hqs.C8151vf;
import com.byazt.p264aq.C7036t;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.AbstractC7447a;
import com.byazt.p315cx.C7450g;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.InterfaceC7498t;
import com.byazt.p321de.InterfaceC7500w;
import com.byazt.p321de.InterfaceC7501y;
import com.byazt.p354eq.C7677fo;
import com.byazt.p354eq.C7678g;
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
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p730vw.C10373a;
import com.byazt.p730vw.C10374t;
import com.byazt.p730vw.C10375vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p796yt.C10955a;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11075t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ive.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 547, 71})
public class C8449dt extends AbstractC9899h {

    /* JADX INFO: renamed from: a */
    public AbstractC10288t f37220a;

    /* JADX INFO: renamed from: dt */
    public View f37221dt;

    /* JADX INFO: renamed from: g */
    public C11074a f37222g;

    /* JADX INFO: renamed from: i */
    public C10374t f37223i;

    /* JADX INFO: renamed from: mj */
    public C11075t f37224mj;

    /* JADX INFO: renamed from: t */
    public C10105a f37225t;

    /* JADX INFO: renamed from: vf */
    public C7450g f37226vf;

    /* JADX INFO: renamed from: w */
    public C10373a f37227w;

    /* JADX INFO: renamed from: y */
    public C7773a f37228y;

    @Override // com.byazt.p649se.AbstractC9899h
    public String getLifecycleId() {
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void registerClickableRects(JSONObject jSONObject) {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setPrice(Double d) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void showInteractionExpressAd(Activity activity) {
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void unRegisterRects() {
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void win(Double d) {
    }

    public C8449dt(C7450g c7450g, AbstractC10288t abstractC10288t, C10105a c10105a, C7773a c7773a) {
        this.f37226vf = c7450g;
        this.f37228y = c7773a;
        this.f37220a = abstractC10288t;
        if (abstractC10288t != null && abstractC10288t.getSubAdType() == 3) {
            this.f37220a.setExpressAd(true);
        }
        this.f37225t = c10105a;
        m38646vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m38646vf() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t == null) {
            return;
        }
        abstractC10288t.setTTVideoListener(new InterfaceC7501y() { // from class: com.byazt.ive.dt.1
            @Override // com.byazt.p321de.InterfaceC7501y
            /* JADX INFO: renamed from: vf */
            public void mo32092vf() {
                if (C8449dt.this.f37223i != null) {
                    C8449dt.this.f37223i.mo39146vf();
                }
            }

            @Override // com.byazt.p321de.InterfaceC7501y
            /* JADX INFO: renamed from: a */
            public void mo32088a() {
                if (C8449dt.this.f37223i != null) {
                    C8449dt.this.f37223i.mo39142a();
                }
            }

            @Override // com.byazt.p321de.InterfaceC7501y
            /* JADX INFO: renamed from: t */
            public void mo32091t() {
                if (C8449dt.this.f37223i != null) {
                    C8449dt.this.f37223i.mo39145t();
                }
            }

            @Override // com.byazt.p321de.InterfaceC7501y
            /* JADX INFO: renamed from: dt */
            public void mo32089dt() {
                if (C8449dt.this.f37223i != null) {
                    C8449dt.this.f37223i.mo39143dt();
                }
            }

            @Override // com.byazt.p321de.InterfaceC7501y
            /* JADX INFO: renamed from: i */
            public void mo32090i() {
                if (C8449dt.this.f37223i != null) {
                    C8449dt.this.f37223i.mo39144i();
                }
            }

            @Override // com.byazt.p321de.InterfaceC7501y
            /* JADX INFO: renamed from: vf */
            public void mo32094vf(C7303vf c7303vf) {
                String strM43492a;
                long jCurrentTimeMillis;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43499vf(C8449dt.this.f37220a)) {
                    strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    strM43492a = null;
                    jCurrentTimeMillis = -1;
                }
                C10923w.m53322vf(C8449dt.this.f37220a, C8449dt.this.f37225t, (C7303vf) null, 2, 0, strM43492a, jCurrentTimeMillis);
                if (c7303vf == null || C8449dt.this.f37223i == null) {
                    return;
                }
                C8449dt.this.f37223i.mo39147vf(c7303vf.f30746vf, -1);
            }

            @Override // com.byazt.p321de.InterfaceC7501y
            /* JADX INFO: renamed from: vf */
            public void mo32093vf(long j, long j2) {
                if (C8449dt.this.f37223i != null) {
                    C8449dt.this.f37223i.mo39148vf(j, j2);
                }
            }
        });
        this.f37220a.setTTAdAppDownloadListener(new InterfaceC7273a() { // from class: com.byazt.ive.dt.2
            @Override // com.byazt.p288bt.InterfaceC7273a
            /* JADX INFO: renamed from: a */
            public void mo27521a() {
            }

            @Override // com.byazt.p288bt.InterfaceC7273a
            /* JADX INFO: renamed from: vf */
            public void mo27523vf() {
                if (C8449dt.this.f37224mj != null) {
                    C8449dt.this.f37224mj.mo39213vf();
                }
            }

            @Override // com.byazt.p288bt.InterfaceC7273a
            /* JADX INFO: renamed from: vf */
            public void mo27524vf(long j, long j2, int i, int i2, String str, String str2) {
                if (C8449dt.this.f37224mj != null) {
                    C8449dt.this.f37224mj.mo39214vf(j, j2, str, str2);
                }
            }

            @Override // com.byazt.p288bt.InterfaceC7273a
            /* JADX INFO: renamed from: vf */
            public void mo27525vf(long j, long j2, String str, String str2) {
                if (C8449dt.this.f37224mj != null) {
                    C8449dt.this.f37224mj.mo39211a(j, j2, str, str2);
                }
            }

            @Override // com.byazt.p288bt.InterfaceC7273a
            /* JADX INFO: renamed from: a */
            public void mo27522a(long j, long j2, String str, String str2) {
                if (C8449dt.this.f37224mj != null) {
                    C8449dt.this.f37224mj.mo39212t(j, j2, str, str2);
                }
            }

            @Override // com.byazt.p288bt.InterfaceC7273a
            /* JADX INFO: renamed from: vf */
            public void mo27526vf(long j, String str, String str2) {
                if (C8449dt.this.f37224mj != null) {
                    C8449dt.this.f37224mj.mo39215vf(j, str, str2);
                }
            }

            @Override // com.byazt.p288bt.InterfaceC7273a
            /* JADX INFO: renamed from: vf */
            public void mo27527vf(String str, String str2) {
                if (C8449dt.this.f37224mj != null) {
                    C8449dt.this.f37224mj.mo39216vf(str, str2);
                }
            }
        });
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public int getInteractionType() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            return abstractC10288t.getInteractionType();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public View getExpressAdView() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            if (abstractC10288t.isExpressAd()) {
                C10923w.m53305vf(this.f37225t);
                if (this.f37220a.getCallBack() != null) {
                    this.f37220a.getCallBack().mo31471vf();
                }
                AbstractC10288t abstractC10288t2 = this.f37220a;
                C10923w.m53330vf(abstractC10288t2, this.f37225t, abstractC10288t2.isShowRepeatOnce(), 0);
                View adView = this.f37220a.getAdView();
                this.f37221dt = adView;
                return adView;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(this.f37220a);
            C10923w.m53337vf(arrayList, this.f37225t, 0);
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public int getImageMode() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            return abstractC10288t.getImageMode();
        }
        return -1;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10373a c10373a) {
        this.f37227w = c10373a;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setExpressInteractionListener(C10375vf c10375vf) {
        this.f37227w = c10375vf;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public Map<String, Object> getMediaExtraInfo() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t == null) {
            return null;
        }
        Map<String, Object> mediaExtraInfo = abstractC10288t.getMediaExtraInfo();
        if (mediaExtraInfo == null) {
            C10105a c10105a = this.f37225t;
            mediaExtraInfo = AbstractC7447a.m31386t(c10105a != null ? c10105a.mo49178c() : "");
        }
        if (this.f37220a.isHasShowCallback() && C9235lg.m43543vf()) {
            String strM43541vf = C9235lg.m43541vf(C9234l.m43532vf(this.f37225t, this.f37220a, true));
            if (!TextUtils.isEmpty(strM43541vf)) {
                mediaExtraInfo.put("get_show_ecpm_info", strM43541vf);
            }
        }
        return C10955a.m53533vf(mediaExtraInfo, this.f37220a.getExtraMsg());
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDownloadListener(C11075t c11075t) {
        this.f37224mj = c11075t;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void render() {
        C10373a c10373a;
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            if (abstractC10288t.isExpressAd()) {
                m38652w();
                this.f37220a.render();
                m38650vf(this.f37220a);
                if (this.f37220a.getSubAdType() != 3 || (c10373a = this.f37227w) == null) {
                    return;
                }
                c10373a.mo37173vf((View) null, -1.0f, -2.0f);
                return;
            }
            C7773a c7773a = this.f37228y;
            if (c7773a != null) {
                try {
                    View viewM34263vf = c7773a.m34263vf(new C7678g(this.f37220a) { // from class: com.byazt.ive.dt.3
                        @Override // com.byazt.p354eq.C7678g, com.byazt.p639ru.AbstractC9847vf
                        public void registerView(final Activity activity, final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, final C7774dt c7774dt) {
                            C8449dt.this.m38651vf(true, new Handler.Callback() { // from class: com.byazt.ive.dt.3.1
                                @Override // android.os.Handler.Callback
                                public boolean handleMessage(@NonNull Message message) {
                                    if (C8449dt.this.f37220a == null) {
                                        return false;
                                    }
                                    C8449dt.this.f37220a.registerViewForInteraction(activity, viewGroup, list, list2, list3, C7494fo.m32042vf(c7774dt), null);
                                    return false;
                                }
                            });
                        }
                    });
                    this.f37221dt = viewM34263vf;
                    if (viewM34263vf == null) {
                        C8651a.m40009vf(MediationConstant.TAG, "--==-- 自渲染信息流转模板，getMediationBannerViewFromNativeAd()返回null，将无法展示该广告");
                        C10373a c10373a2 = this.f37227w;
                        if (c10373a2 != null) {
                            c10373a2.mo37175vf((View) null, "渲染失败", C4913q.f15309o);
                            return;
                        }
                        return;
                    }
                    C10373a c10373a3 = this.f37227w;
                    if (c10373a3 != null) {
                        c10373a3.mo37173vf(viewM34263vf, 0.0f, 0.0f);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    C8651a.m40009vf(MediationConstant.TAG, "--==-- 自渲染信息流转模板，getMediationBannerViewFromNativeAd()发生异常，将无法展示该广告，信息如下：");
                    C8826qa.m41139vf(th);
                    return;
                }
            }
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 自渲染信息流转模板，开发者未提供MediationNativeToBannerListener，将无法展示该广告");
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9896dt getDislikeInfo() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeInfo();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9904mj getDislikeDialog(Activity activity) {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            return abstractC10288t.getDislikeDialog(activity);
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t == null || activity == null) {
            return;
        }
        abstractC10288t.setDislikeCallback(activity, c8151vf);
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setDislikeDialog(Dialog dialog, Integer[] numArr) {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            abstractC10288t.setDislikeDialog(dialog, numArr);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void uploadDislikeEvent(String str) {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            abstractC10288t.uploadDislikeEvent(str);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setSlideIntervalTime(int i) {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            abstractC10288t.setSlideIntervalTime(i);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setVideoAdListener(C10374t c10374t) {
        this.f37223i = c10374t;
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void setCanInterruptVideoPlay(boolean z) {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            abstractC10288t.setCanInterruptVideoPlay(z);
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public void destroy() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            try {
                abstractC10288t.onDestroy();
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    @Override // com.byazt.p649se.AbstractC9899h
    public AbstractC9758i getMediationManager() {
        return new C7677fo(new C8451t(this.f37226vf, this.f37220a, this.f37225t));
    }

    @Override // com.byazt.p649se.AbstractC9908y
    public void setAdInteractionListener(C11074a c11074a) {
        this.f37222g = c11074a;
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t != null) {
            abstractC10288t.setAdInteractionListener(c11074a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38638a() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t == null) {
            return;
        }
        abstractC10288t.setTTAdatperCallback(new InterfaceC8011vf() { // from class: com.byazt.ive.dt.4
            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31578vf(@NonNull C7303vf c7303vf) {
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31574vf() {
                if (C8449dt.this.f37220a.getDislikeCallback() != null) {
                    C8449dt.this.f37220a.getDislikeCallback().mo31585vf(0, "banner ad closed", false);
                }
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: vf */
            public void mo31577vf(View view) {
                if (C8449dt.this.f37227w != null) {
                    C8449dt.this.f37227w.mo37174vf(view, 0);
                }
                C8449dt.this.m38642i();
            }

            @Override // com.byazt.hwf.InterfaceC8181vf
            /* JADX INFO: renamed from: a */
            public void mo31565a(View view) {
                C8449dt.this.m38647vf(view);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private void m38644t() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t == null) {
            return;
        }
        if (abstractC10288t.isExpressAd()) {
            this.f37220a.setGMDrawAdListener(new InterfaceC9671dt() { // from class: com.byazt.ive.dt.5
                @Override // com.byazt.p617qv.InterfaceC9671dt
                /* JADX INFO: renamed from: vf */
                public void mo33337vf(View view, String str, int i) {
                    if (C8449dt.this.f37227w != null) {
                        C8449dt.this.f37227w.mo37175vf(view, str, i);
                    }
                }

                @Override // com.byazt.p617qv.InterfaceC9671dt
                /* JADX INFO: renamed from: vf */
                public void mo33335vf(float f, float f2) {
                    if (C8449dt.this.f37227w != null) {
                        C8449dt.this.f37227w.mo37173vf((View) null, f, f2);
                    }
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33336vf(View view) {
                    if (C8449dt.this.f37227w != null) {
                        C8449dt.this.f37227w.mo37174vf(view, 0);
                    }
                    C8449dt.this.m38642i();
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33334vf() {
                    C8449dt.this.m38647vf((View) null);
                }
            });
        } else {
            this.f37220a.setGMDrawAdListener(new InterfaceC9674vf() { // from class: com.byazt.ive.dt.6
                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33336vf(View view) {
                    if (C8449dt.this.f37227w != null) {
                        C8449dt.this.f37227w.mo37174vf(view, 0);
                    }
                    C8449dt.this.m38642i();
                }

                @Override // com.byazt.p617qv.InterfaceC9674vf
                /* JADX INFO: renamed from: vf */
                public void mo33334vf() {
                    C8449dt.this.m38647vf((View) null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m38640dt() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t == null) {
            return;
        }
        if (abstractC10288t.isExpressAd()) {
            this.f37220a.setTTNativeAdListener(new InterfaceC7500w() { // from class: com.byazt.ive.dt.7
                @Override // com.byazt.p321de.InterfaceC7500w
                /* JADX INFO: renamed from: vf */
                public void mo32087vf(View view, String str, int i) {
                    if (C8449dt.this.f37227w != null) {
                        C8449dt.this.f37227w.mo37175vf(view, str, i);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7500w
                /* JADX INFO: renamed from: vf */
                public void mo32086vf(float f, float f2) {
                    if (C8449dt.this.f37227w != null) {
                        C8449dt.this.f37227w.mo37173vf((View) null, f, f2);
                    }
                }

                @Override // com.byazt.p321de.InterfaceC7492a
                /* JADX INFO: renamed from: vf */
                public void mo32039vf(View view) {
                    if (C8449dt.this.f37227w != null) {
                        C8449dt.this.f37227w.mo37174vf(view, 0);
                    }
                    C8449dt.this.m38642i();
                }

                @Override // com.byazt.p321de.InterfaceC7492a
                /* JADX INFO: renamed from: vf */
                public void mo32038vf() {
                    C8449dt.this.m38647vf((View) null);
                }
            });
        } else {
            this.f37220a.setTTNativeAdListener(new InterfaceC7498t() { // from class: com.byazt.ive.dt.8
                @Override // com.byazt.p321de.InterfaceC7492a
                /* JADX INFO: renamed from: vf */
                public void mo32039vf(View view) {
                    if (C8449dt.this.f37227w != null) {
                        C8449dt.this.f37227w.mo37174vf(view, 0);
                    }
                    C8449dt.this.m38642i();
                }

                @Override // com.byazt.p321de.InterfaceC7492a
                /* JADX INFO: renamed from: vf */
                public void mo32038vf() {
                    C8449dt.this.m38647vf((View) null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m38642i() {
        String strM43492a;
        long jCurrentTimeMillis;
        if (this.f37220a == null || this.f37225t == null) {
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f37220a)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str = strM43492a;
        long j = jCurrentTimeMillis;
        C9274vf.m43820i(this.f37225t.mo49178c());
        AbstractC10288t abstractC10288t = this.f37220a;
        C10923w.m53320vf(abstractC10288t, this.f37225t, 0, str, j, abstractC10288t.isClickListenRepeatOnce());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38647vf(View view) {
        AbstractC10288t abstractC10288t;
        String strM43492a;
        long jCurrentTimeMillis;
        if (this.f37225t == null || (abstractC10288t = this.f37220a) == null) {
            return;
        }
        abstractC10288t.setHasShowCallback(true);
        C10373a c10373a = this.f37227w;
        if (c10373a != null) {
            c10373a.mo37172a(view, 0);
        }
        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40015vf(this.f37225t.mo49178c(), "show_listen") + "adSlotId：" + this.f37220a.getAdNetworkSlotId() + "，广告类型：" + C10289vf.m50330vf(this.f37220a.getAdNetworkPlatformId()));
        C9114ju c9114juM42779vf = C9114ju.m42779vf();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f37225t.mo49178c());
        c9114juM42779vf.m42791mj(sb.toString());
        C9114ju.m42779vf().m42786a(this.f37225t.mo49178c());
        C9121z.m42840vf().m42845a(this.f37225t.mo49178c(), this.f37220a.getAdNetworkSlotId());
        C9115l.m42801vf().m42805a(this.f37225t.mo49178c(), this.f37220a.getAdNetworkSlotId());
        C7036t.m27075vf(this.f37220a.getAdnName(), this.f37225t.mo49178c(), this.f37220a.getAdNetworkSlotId());
        if (this.f37220a.getCallBack() != null) {
            this.f37220a.getCallBack().mo31472vf(this.f37220a);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C9224cz.m43499vf(this.f37220a)) {
            strM43492a = C9224cz.m43492a();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strM43492a = null;
            jCurrentTimeMillis = -1;
        }
        String str = strM43492a;
        long j = jCurrentTimeMillis;
        boolean zIsShowListenRepeatOnce = this.f37220a.isShowListenRepeatOnce();
        if (!zIsShowListenRepeatOnce) {
            C9274vf.m43822mj(this.f37225t.mo49178c());
            C9274vf.m43824t(this.f37225t.mo49178c());
            C9424dt.m44994vf(1, this.f37225t.mo49178c(), this.f37220a.getAdType(), this.f37220a.getCpm());
        }
        C10923w.m53321vf(this.f37220a, this.f37225t, 0, str, j, zIsShowListenRepeatOnce, 1);
        C8908t.m41601vf(this.f37225t.mo49178c(), this.f37220a);
    }

    /* JADX INFO: renamed from: vf */
    private void m38650vf(AbstractC10288t abstractC10288t) {
        if (C8155a.m36855a().m41494m()) {
            C10923w.m53328vf(abstractC10288t, this.f37225t, C9224cz.m43495vf(), 2);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m38652w() {
        AbstractC10288t abstractC10288t = this.f37220a;
        if (abstractC10288t == null) {
            return;
        }
        int subAdType = abstractC10288t.getSubAdType();
        if (subAdType != 4) {
            if (subAdType == 5) {
                m38644t();
                return;
            } else if (subAdType == 3) {
                m38638a();
                return;
            }
        }
        m38640dt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38651vf(boolean z, Handler.Callback callback) {
        C10923w.m53305vf(this.f37225t);
        if (this.f37220a != null) {
            m38652w();
            if (callback != null) {
                callback.handleMessage(null);
            }
            if (this.f37220a.getCallBack() != null) {
                this.f37220a.getCallBack().mo31471vf();
            }
            m38650vf(this.f37220a);
            HashMap map = new HashMap();
            map.put("has_view_binder", Boolean.valueOf(z));
            AbstractC10288t abstractC10288t = this.f37220a;
            C10923w.m53331vf(abstractC10288t, this.f37225t, abstractC10288t.isShowRepeatOnce(), 0, map);
            return;
        }
        C10923w.m53337vf((List<AbstractC10288t>) null, this.f37225t, 0);
    }
}
