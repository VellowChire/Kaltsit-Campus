package com.byazt.dvn;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ali.user.mobile.login.model.LoginConstant;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.abx.InterfaceC6959vf;
import com.byazt.dku.C7522a;
import com.byazt.dku.C7523vf;
import com.byazt.fim.C7774dt;
import com.byazt.kow.C8666dt;
import com.byazt.nqo.C9198a;
import com.byazt.ogx.EcMallWebView;
import com.byazt.p256af.C6965a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p271az.C7104ox;
import com.byazt.p289bu.C7279dt;
import com.byazt.p364fe.C7762a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p396gr.C8052t;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8075y;
import com.byazt.p426hy.C8189t;
import com.byazt.p427hz.C8192dt;
import com.byazt.p427hz.C8196w;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p732vy.AbstractC10381vf;
import com.byazt.p749wp.NativeDrawVideoTsView;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p794yq.C10944h;
import com.byazt.p794yq.C10945i;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11147xj;
import com.byazt.p818zo.C11152cz;
import com.byazt.p821zr.C11178a;
import com.byazt.p821zr.C11180vf;
import com.byazt.wuj.C10554vf;
import com.byazt.xft.C10707dt;
import com.byazt.xtd.InterfaceC10846vf;
import com.byazt.xtd.LazeLayout;
import com.byazt.zsh.AbstractC11188a;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.p1574uc.crashsdk.export.LogType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dvn.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.DEEPLINK_FALL_BACK_CODE, 71})
public class C7574dt extends AbstractC11188a implements InterfaceC6959vf, InterfaceC8551t.dt, InterfaceC8551t.t, C7966vf.vf, LazeLayout.InterfaceC10843vf<NativeVideoTsView>, InterfaceC10846vf<NativeVideoTsView> {

    /* JADX INFO: renamed from: a */
    public C7762a f32140a;

    /* JADX INFO: renamed from: cz */
    public CreativeContainer f32141cz;

    /* JADX INFO: renamed from: dt */
    public int[] f32142dt;

    /* JADX INFO: renamed from: fo */
    public LazeLayout f32143fo;

    /* JADX INFO: renamed from: g */
    public boolean f32144g;

    /* JADX INFO: renamed from: h */
    public volatile int f32145h;

    /* JADX INFO: renamed from: i */
    public C7523vf f32146i;

    /* JADX INFO: renamed from: jq */
    public C11180vf f32147jq;

    /* JADX INFO: renamed from: ju */
    public C7522a f32148ju;

    /* JADX INFO: renamed from: l */
    public WeakReference<View> f32149l;

    /* JADX INFO: renamed from: lg */
    public volatile boolean f32150lg;

    /* JADX INFO: renamed from: mj */
    public int f32151mj;

    /* JADX INFO: renamed from: qa */
    public C7088k f32152qa;

    /* JADX INFO: renamed from: t */
    public int f32153t;

    /* JADX INFO: renamed from: vf */
    public C7966vf f32154vf;

    /* JADX INFO: renamed from: w */
    public C8189t f32155w;

    /* JADX INFO: renamed from: y */
    public AbstractC10381vf f32156y;

    /* JADX INFO: renamed from: z */
    public volatile WeakReference<NativeVideoTsView> f32157z;

    public C7574dt(Context context, C7088k c7088k, int i, C7762a c7762a) {
        super(new C8189t(context, c7088k, i, c7762a, true));
        this.f32142dt = null;
        this.f32144g = false;
        this.f32143fo = null;
        this.f32157z = null;
        this.f32149l = null;
        this.f32147jq = new C11180vf(null) { // from class: com.byazt.dvn.dt.4
            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32411vf(AbstractC9901ju abstractC9901ju) {
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32410vf(View view, AbstractC9901ju abstractC9901ju) {
                if (C7574dt.this.f32157z == null || C7574dt.this.f32157z.get() == null) {
                    return;
                }
                ((NativeVideoTsView) C7574dt.this.f32157z.get()).m51152z();
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: a */
            public void mo32409a(View view, AbstractC9901ju abstractC9901ju) {
                if (C7574dt.this.f32157z == null || C7574dt.this.f32157z.get() == null) {
                    return;
                }
                ((NativeVideoTsView) C7574dt.this.f32157z.get()).m51152z();
            }
        };
        C8189t c8189t = (C8189t) getNativeAd();
        this.f32155w = c8189t;
        c8189t.getInteractionManager().m44810vf(this);
        this.f32153t = i;
        this.f32140a = c7762a;
        this.f32154vf = new C7966vf();
        this.f32152qa = c7088k;
        int iM54514l = C11136po.m54514l(c7088k);
        this.f32151mj = iM54514l;
        m32404vf(iM54514l);
        this.f32155w.setPluginAdInteractionListener(this.f32147jq);
        if (context == null || C7088k.m28108t(c7088k) || !CreativeContainer.m32378vf(c7088k)) {
            return;
        }
        this.f32141cz = new CreativeContainer(context, c7088k, this.f32155w.getInteractionManager());
    }

    public NativeVideoTsView getNativeVideoTsView() {
        if (this.f32157z != null) {
            return this.f32157z.get();
        }
        return null;
    }

    public int getAdType() {
        return this.f32153t;
    }

    public int getCodeId() {
        return this.f32151mj;
    }

    @Override // com.byazt.p386gf.C7966vf.vf
    public boolean getHasUseCustomizeVideo() {
        return this.f32144g;
    }

    public NativeVideoTsView createNativeVideoTsView(boolean z) {
        NativeVideoTsView nativeVideoTsView;
        if (z) {
            nativeVideoTsView = new NativeDrawVideoTsView(this.f32155w.getContext(), this.f32155w.getMaterialMeta());
        } else {
            nativeVideoTsView = new NativeVideoTsView(this.f32155w.getContext(), this.f32155w.getMaterialMeta(), false, false, C11136po.m54471a(this.f32153t), false, false);
        }
        this.f32157z = new WeakReference<>(nativeVideoTsView);
        this.f32155w.setWeakReferenceTsView(this.f32157z);
        this.f32155w.setVideoViewEasyPlayableSender();
        return nativeVideoTsView;
    }

    /* JADX INFO: renamed from: vf */
    private View m32402vf() {
        View view;
        WeakReference<View> weakReference = this.f32149l;
        if (weakReference != null && (view = weakReference.get()) != null) {
            return view;
        }
        EcMallWebView ecMallWebView = new EcMallWebView(this.f32155w.getContext(), this.f32155w.getMaterialMeta(), this.f32153t == 9 ? 6 : 1);
        ecMallWebView.setMaterialMeta(C11147xj.m54690vf(this.f32152qa));
        this.f32149l = new WeakReference<>(ecMallWebView);
        return ecMallWebView;
    }

    @Override // com.byazt.zsh.AbstractC11188a, com.byazt.p649se.AbstractC9901ju
    public View getAdView() {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsViewInflate = null;
        if (this.f32155w.getMaterialMeta() == null || this.f32155w.getContext() == null) {
            return null;
        }
        C9198a.m43287vf(this.f32155w.getMaterialMeta().m28425vf());
        if (C7088k.m28101a(this.f32155w.getMaterialMeta())) {
            C10944h.m53426vf().m53470vf(this.f32155w.getMaterialMeta(), 3, "valid invoke");
        }
        if (C8666dt.m40105vf(this.f32155w.getMaterialMeta())) {
            return m32402vf();
        }
        Context context = this.f32155w.getContext();
        if (C7088k.m28108t(this.f32152qa)) {
            if (C8075y.m36208vf() && C9390c.m44357a().m52391tk().f48634a) {
                if (this.f32157z != null && (nativeVideoTsView = this.f32157z.get()) != null) {
                    nativeVideoTsView.setNativeRenderAd(true);
                    return nativeVideoTsView;
                }
                this.f32143fo = new LazeLayout(context, this, this);
            } else {
                try {
                    nativeVideoTsViewInflate = inflate(context);
                } catch (Throwable unused) {
                }
                if (nativeVideoTsViewInflate != null) {
                    onFill(nativeVideoTsViewInflate);
                }
                return nativeVideoTsViewInflate;
            }
        } else if (this.f32141cz != null) {
            C8189t c8189t = this.f32155w;
            if (c8189t != null && c8189t.getInteractionManager() != null) {
                this.f32155w.getInteractionManager().m44807vf(this.f32141cz);
            }
            return this.f32141cz;
        }
        C10707dt.m52517vf().m52520vf(this.f32155w.getMaterialMeta()).m52519vf(this.f32153t).m52518a(this.f32151mj);
        return this.f32143fo;
    }

    @Override // com.byazt.xtd.InterfaceC10846vf
    public NativeVideoTsView inflate(Context context) {
        NativeVideoTsView nativeVideoTsViewCreateNativeVideoTsView = createNativeVideoTsView(false);
        nativeVideoTsViewCreateNativeVideoTsView.setVideoAdClickListenerTTNativeAd(this);
        nativeVideoTsViewCreateNativeVideoTsView.setAdCreativeClickListener(new NativeVideoTsView.InterfaceC10491vf() { // from class: com.byazt.dvn.dt.1
            @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10491vf
            /* JADX INFO: renamed from: vf */
            public void mo32407vf(View view, int i) {
                if (C7574dt.this.f32155w.getInteractionManager() != null) {
                    C7574dt.this.f32155w.getInteractionManager().m44804vf(view, i);
                }
            }
        });
        C9420y.m44864qa().m44942vf(-1L);
        nativeVideoTsViewCreateNativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.InterfaceC10489dt() { // from class: com.byazt.dvn.dt.2
            @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10489dt
            /* JADX INFO: renamed from: vf */
            public void mo32408vf(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                C7966vf c7966vf = C7574dt.this.f32154vf;
                if (c7966vf != null) {
                    c7966vf.f34340vf = z;
                    c7966vf.f34337i = j;
                    c7966vf.f34341w = j2;
                    c7966vf.f34338mj = j3;
                    c7966vf.f34336dt = z2;
                    c7966vf.f34342y = z3;
                }
            }
        });
        nativeVideoTsViewCreateNativeVideoTsView.setVideoAdLoadListener(this);
        nativeVideoTsViewCreateNativeVideoTsView.setVideoAdInteractionListener(this);
        if (5 == this.f32153t) {
            nativeVideoTsViewCreateNativeVideoTsView.setIsAutoPlay(this.f32155w.isAllowDevOperate() ? this.f32140a.mo28815i() : this.f32155w.isAutoPlay());
        } else {
            nativeVideoTsViewCreateNativeVideoTsView.setIsAutoPlay(this.f32155w.isAutoPlay());
        }
        nativeVideoTsViewCreateNativeVideoTsView.setIsQuiet(this.f32152qa.m28388sz() == 1);
        InterfaceC8941t interfaceC8941tM44801vf = this.f32155w.getInteractionManager().m44801vf();
        if (interfaceC8941tM44801vf != null) {
            interfaceC8941tM44801vf.mo41818vf(this);
        }
        return nativeVideoTsViewCreateNativeVideoTsView;
    }

    @Override // com.byazt.xtd.LazeLayout.InterfaceC10843vf
    public void onFill(NativeVideoTsView nativeVideoTsView) {
        if (nativeVideoTsView != null) {
            nativeVideoTsView.setNativeRenderAd(true);
            nativeVideoTsView.mo50405vf(0L, true, false);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32404vf(int i) {
        int iM52411w = C9390c.m44357a().m52411w(i);
        if (3 == iM52411w) {
            this.f32155w.setAllowDevOperate(false);
            this.f32155w.setAutoPlay(false);
            return;
        }
        if (1 == iM52411w && C8816jq.m41017dt(this.f32155w.getContext())) {
            this.f32155w.setAllowDevOperate(false);
        } else if (2 == iM52411w) {
            if (!C8816jq.m41018i(this.f32155w.getContext()) && !C8816jq.m41017dt(this.f32155w.getContext()) && !C8816jq.m41023w(this.f32155w.getContext())) {
                return;
            } else {
                this.f32155w.setAllowDevOperate(false);
            }
        } else if (4 == iM52411w) {
            this.f32155w.setAllowDevOperate(true);
            return;
        } else {
            if (5 != iM52411w) {
                return;
            }
            if (!C8816jq.m41017dt(this.f32155w.getContext()) && !C8816jq.m41023w(this.f32155w.getContext())) {
                return;
            }
        }
        this.f32155w.setAutoPlay(true);
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public void setVideoAdListener(C7523vf c7523vf) {
        this.f32146i = c7523vf;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public double getVideoDuration() {
        if (C8070l.m36175vf(this.f32155w.getMaterialMeta())) {
            return 0.0d;
        }
        return C7104ox.m28720mj(this.f32155w.getMaterialMeta());
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public int getAdViewWidth() {
        C8189t c8189t = this.f32155w;
        if (c8189t != null) {
            C7088k materialMeta = c8189t.getMaterialMeta();
            int imageMode = this.f32155w.getImageMode();
            if (CreativeContainer.m32378vf(materialMeta) && (imageMode == 5 || imageMode == 15 || imageMode == 2001 || imageMode == 2002)) {
                return materialMeta.m28346pv().get(0).m28752a();
            }
        }
        try {
            if (this.f32142dt == null) {
                this.f32142dt = m32398a();
            }
            int[] iArr = this.f32142dt;
            if (iArr != null && iArr.length >= 2) {
                return iArr[0];
            }
            return LogType.UNEXP_ANR;
        } catch (Throwable th) {
            C8826qa.m41128t("TTFeedAdImpl", "getAdViewWidth error", th);
            return LogType.UNEXP_ANR;
        }
    }

    /* JADX INFO: renamed from: a */
    private int[] m32398a() {
        if (this.f32155w.getMaterialMeta() == null) {
            return null;
        }
        if (this.f32155w.getMaterialMeta().m28539zc() == 166 && C7096mp.m28597vf(this.f32155w.getMaterialMeta())) {
            return new int[]{C7096mp.m28594l(this.f32155w.getMaterialMeta()), C7096mp.m28593ju(this.f32155w.getMaterialMeta())};
        }
        if (this.f32155w.getMaterialMeta().m28133ay() == 1 && this.f32155w.getMaterialMeta().m28217gg() == 1 && C7104ox.m28721qa(this.f32155w.getMaterialMeta()) != null) {
            return C7104ox.m28721qa(this.f32155w.getMaterialMeta()).getWidthAndHeight();
        }
        if (C7104ox.m28719lg(this.f32155w.getMaterialMeta()) != null) {
            return C7104ox.m28719lg(this.f32155w.getMaterialMeta()).getWidthAndHeight();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public int getAdViewHeight() {
        C8189t c8189t = this.f32155w;
        if (c8189t != null) {
            C7088k materialMeta = c8189t.getMaterialMeta();
            int imageMode = this.f32155w.getImageMode();
            if (CreativeContainer.m32378vf(materialMeta) && (imageMode == 5 || imageMode == 15 || imageMode == 2001 || imageMode == 2002)) {
                return materialMeta.m28346pv().get(0).m28758t();
            }
        }
        try {
            if (this.f32142dt == null) {
                this.f32142dt = m32398a();
            }
            int[] iArr = this.f32142dt;
            if (iArr != null && iArr.length >= 2) {
                return iArr[1];
            }
            return LoginConstant.RESULT_WINDWANE_CLOSEW;
        } catch (Throwable th) {
            C8826qa.m41128t("TTFeedAdImpl", "getAdViewHeight error", th);
            return LoginConstant.RESULT_WINDWANE_CLOSEW;
        }
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public void setVideoRewardListener(C7522a c7522a) {
        this.f32148ju = c7522a;
    }

    @Override // com.byazt.p649se.AbstractC9897fo
    public AbstractC10381vf getCustomVideo() {
        if (C7088k.m28101a(this.f32152qa)) {
            C10944h.m53426vf().m53470vf(this.f32152qa, 1, "invalid invoke");
            return null;
        }
        if (!C7088k.m28109vf(this.f32155w.getMaterialMeta())) {
            return null;
        }
        if (this.f32156y == null) {
            this.f32156y = new AbstractC10381vf() { // from class: com.byazt.dvn.dt.3

                /* JADX INFO: renamed from: a */
                public long f32160a = 0;

                @Override // com.byazt.p732vy.AbstractC10381vf
                public String getVideoUrl() {
                    if (C7088k.m28101a(C7574dt.this.f32152qa)) {
                        C10944h.m53426vf().m53470vf(C7574dt.this.f32152qa, 2, "invalid invoke url");
                        return null;
                    }
                    if (C7574dt.this.f32155w.getMaterialMeta() == null || C7574dt.this.f32155w.getMaterialMeta().m28423vc() != 1 || C7104ox.m28719lg(C7574dt.this.f32155w.getMaterialMeta()) == null) {
                        return null;
                    }
                    if (!C7574dt.this.f32144g) {
                        C7574dt.this.f32144g = true;
                    }
                    return C7104ox.m28725vf(C7574dt.this.f32155w.getMaterialMeta());
                }

                @Override // com.byazt.p732vy.AbstractC10381vf
                public void reportVideoStart() {
                    this.f32160a = SystemClock.elapsedRealtime();
                    C11152cz.vf vfVar = new C11152cz.vf();
                    vfVar.m54738a(true);
                    vfVar.m54760vf(true);
                    C7279dt.m30246vf(C7574dt.this, vfVar);
                }

                @Override // com.byazt.p732vy.AbstractC10381vf
                public void reportVideoPause(long j) {
                    if (this.f32160a == 0) {
                        this.f32160a = SystemClock.elapsedRealtime();
                    }
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.f32160a) - j;
                    long j2 = jElapsedRealtime >= 0 ? jElapsedRealtime : 0L;
                    C11152cz.vf vfVar = new C11152cz.vf();
                    vfVar.m54757vf(j);
                    vfVar.m54753t(((long) C7574dt.this.getVideoDuration()) * 1000);
                    vfVar.m54737a(j2);
                    vfVar.m54760vf(true);
                    C7279dt.m30247vf(C7574dt.this, vfVar, -1);
                }

                @Override // com.byazt.p732vy.AbstractC10381vf
                public void reportVideoContinue(long j) {
                    if (this.f32160a == 0) {
                        this.f32160a = SystemClock.elapsedRealtime();
                    }
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.f32160a) - j;
                    long j2 = jElapsedRealtime >= 0 ? jElapsedRealtime : 0L;
                    C11152cz.vf vfVar = new C11152cz.vf();
                    vfVar.m54757vf(j);
                    vfVar.m54753t(((long) C7574dt.this.getVideoDuration()) * 1000);
                    vfVar.m54737a(j2);
                    vfVar.m54760vf(true);
                    C7279dt.m30227a(C7574dt.this, vfVar);
                }

                @Override // com.byazt.p732vy.AbstractC10381vf
                public void reportVideoFinish() {
                    if (this.f32160a == 0) {
                        this.f32160a = SystemClock.elapsedRealtime();
                    }
                    long videoDuration = ((long) C7574dt.this.getVideoDuration()) * 1000;
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.f32160a) - videoDuration;
                    long j = jElapsedRealtime >= 0 ? jElapsedRealtime : 0L;
                    C11152cz.vf vfVar = new C11152cz.vf();
                    vfVar.m54757vf(videoDuration);
                    vfVar.m54753t(videoDuration);
                    vfVar.m54737a(j);
                    vfVar.m54762w(0);
                    vfVar.m54760vf(true);
                    C7279dt.m30233dt(C7574dt.this, vfVar);
                }

                @Override // com.byazt.p732vy.AbstractC10381vf
                public void reportVideoBreak(long j) {
                    if (this.f32160a == 0) {
                        this.f32160a = SystemClock.elapsedRealtime();
                    }
                    long videoDuration = ((long) C7574dt.this.getVideoDuration()) * 1000;
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.f32160a) - j;
                    long j2 = jElapsedRealtime >= 0 ? jElapsedRealtime : 0L;
                    C11152cz.vf vfVar = new C11152cz.vf();
                    vfVar.m54757vf(j);
                    vfVar.m54753t(videoDuration);
                    vfVar.m54737a(j2);
                    vfVar.m54745i(0);
                    vfVar.m54762w(0);
                    vfVar.m54760vf(true);
                    C7279dt.m30249vf(C7574dt.this, vfVar, null, -1);
                }

                @Override // com.byazt.p732vy.AbstractC10381vf
                public void reportVideoAutoStart() {
                    C8567dt.m39490vf(C7574dt.this.f32155w.getMaterialMeta(), C11136po.m54473a(C7574dt.this.f32155w.getMaterialMeta()), "feed_auto_play", 0L, 0, (Map<String, Object>) null);
                    if (C7104ox.m28719lg(C7574dt.this.f32155w.getMaterialMeta()) != null) {
                        C8196w c8196wM28724vf = C7104ox.m28724vf(4, C7574dt.this.f32155w.getMaterialMeta());
                        c8196wM28724vf.putExtra("material_meta", C7574dt.this.f32155w.getMaterialMeta());
                        C7762a c7762aM28208fy = C7574dt.this.f32155w.getMaterialMeta().m28208fy();
                        c8196wM28724vf.putExtra("ad_slot", Integer.valueOf(c7762aM28208fy != null ? c7762aM28208fy.mo28807c() : 0));
                        c8196wM28724vf.setPlayerType(-1);
                        C7279dt.m30250vf(C7574dt.this.f32155w.getMaterialMeta(), (InterfaceC6959vf) C7574dt.this, c8196wM28724vf, true, C7279dt.m30242vf());
                    }
                }

                @Override // com.byazt.p732vy.AbstractC10381vf
                public void reportVideoStartError(int i, int i2) {
                    HashMap map = new HashMap();
                    map.put("creative_id", C7574dt.this.f32155w.getMaterialMeta().mo28171dt());
                    map.put("error_code", Integer.valueOf(i));
                    map.put("extra_error_code", Integer.valueOf(i2));
                    map.put("is_customer", 1);
                    C8192dt c8192dtM28719lg = C7104ox.m28719lg(C7574dt.this.f32155w.getMaterialMeta());
                    if (c8192dtM28719lg != null) {
                        map.put("video_size", Long.valueOf(c8192dtM28719lg.getSize()));
                        map.put("video_resolution", c8192dtM28719lg.getResolution());
                    }
                    C8567dt.m39470t(C7574dt.this.f32155w.getMaterialMeta(), C11136po.m54473a(C7574dt.this.f32155w.getMaterialMeta()), "play_start_error", map);
                }

                @Override // com.byazt.p732vy.AbstractC10381vf
                public void reportVideoError(long j, int i, int i2) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (this.f32160a == 0) {
                        this.f32160a = jElapsedRealtime;
                    }
                    long j2 = jElapsedRealtime - this.f32160a;
                    long videoDuration = ((long) C7574dt.this.getVideoDuration()) * 1000;
                    long j3 = j2 - j;
                    if (j3 < 0) {
                        j3 = 0;
                    }
                    int i3 = j2 == 0 ? 1 : 0;
                    C11152cz.vf vfVar = new C11152cz.vf();
                    vfVar.m54737a(j3);
                    vfVar.m54753t(videoDuration);
                    vfVar.m54757vf(j);
                    vfVar.m54756vf(i);
                    vfVar.m54736a(i2);
                    vfVar.m54760vf(true);
                    C7279dt.m30248vf((InterfaceC6959vf) C7574dt.this, vfVar, "customer error", i3, false);
                }
            };
        }
        return this.f32156y;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.dt
    public void onVideoLoad() {
        C7523vf c7523vf = this.f32146i;
        if (c7523vf != null) {
            c7523vf.mo32198vf(this);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.dt
    public void onVideoError(int i, int i2) {
        C7523vf c7523vf = this.f32146i;
        if (c7523vf != null) {
            c7523vf.mo32196vf(i, i2);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdStartPlay() {
        C7523vf c7523vf = this.f32146i;
        if (c7523vf != null) {
            c7523vf.mo32192a(this);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdPaused() {
        C7523vf c7523vf = this.f32146i;
        if (c7523vf != null) {
            c7523vf.mo32195t(this);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdContinuePlay() {
        C7523vf c7523vf = this.f32146i;
        if (c7523vf != null) {
            c7523vf.mo32193dt(this);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onProgressUpdate(long j, long j2) {
        C7523vf c7523vf = this.f32146i;
        if (c7523vf != null) {
            c7523vf.mo32197vf(j, j2);
        }
        m32405vf(j, j2);
    }

    /* JADX INFO: renamed from: t */
    private boolean m32400t() {
        if (this.f32155w.getMaterialMeta() == null || this.f32148ju == null) {
            return false;
        }
        int iM28384st = this.f32155w.getMaterialMeta().m28384st();
        return iM28384st == 1 || iM28384st == 2;
    }

    /* JADX INFO: renamed from: vf */
    private void m32405vf(long j, long j2) {
        int i;
        if (m32400t() && !this.f32150lg) {
            int iM28384st = this.f32155w.getMaterialMeta().m28384st();
            long j3 = iM28384st == 1 ? 15000L : iM28384st == 2 ? 30000L : 0L;
            if (j2 <= j3) {
                i = (int) ((j2 - j) / 1000);
            } else {
                i = (int) ((j3 - j) / 1000);
            }
            if (i < 0) {
                i = 0;
            }
            if (i == this.f32145h) {
                return;
            }
            this.f32145h = i;
            if (this.f32145h == 0) {
                this.f32150lg = true;
            }
            this.f32148ju.mo32191vf(this.f32145h);
        }
    }

    public JSONObject filterVideoKeys(Map<String, Object> map) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && (key.contains("video") || key.contains(C4594s.a.f12185b) || key.contains("videoUrl"))) {
                    jSONObject.put(key, value);
                }
            }
        }
        return jSONObject;
    }

    @Override // com.byazt.zsh.AbstractC11188a, com.byazt.p649se.AbstractC9901ju
    public Map<String, Object> getMediaExtraInfo() {
        JSONObject jSONObjectFilterVideoKeys;
        Map<String, Object> mediaExtraInfo = this.f32155w.getMediaExtraInfo();
        if (C10945i.m53498vf("media_ext_video", 1.0d)) {
            Exception e = null;
            try {
                jSONObjectFilterVideoKeys = filterVideoKeys(mediaExtraInfo);
                try {
                    C7088k materialMeta = this.f32155w.getMaterialMeta();
                    if (jSONObjectFilterVideoKeys != null && jSONObjectFilterVideoKeys.length() > 0) {
                        jSONObjectFilterVideoKeys.put("rit", C11136po.m54554vf(materialMeta, ""));
                        jSONObjectFilterVideoKeys.put("req_id", materialMeta.mo28151cp());
                        jSONObjectFilterVideoKeys.put(InnoMain.INNO_KEY_CID, materialMeta.mo28171dt());
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                jSONObjectFilterVideoKeys = null;
                e = e3;
            }
            if (jSONObjectFilterVideoKeys != null && jSONObjectFilterVideoKeys.length() > 0) {
                C10944h.m53426vf().m53489vf("media_ext_video", jSONObjectFilterVideoKeys, e);
            }
        }
        C7088k materialMeta2 = this.f32155w.getMaterialMeta();
        if (materialMeta2 == null) {
            return mediaExtraInfo;
        }
        if (mediaExtraInfo == null) {
            mediaExtraInfo = new HashMap<>();
        }
        mediaExtraInfo.put("reward_task_type", Integer.valueOf(materialMeta2.m28248in()));
        mediaExtraInfo.put("reward_task_threshold", Integer.valueOf(materialMeta2.m28406tm() != null ? materialMeta2.m28406tm().m28832a() : -1));
        if (materialMeta2.m28539zc() == 166 && C10554vf.m51549vf(materialMeta2)) {
            int iM28588dt = C7096mp.m28588dt(materialMeta2);
            int iM28592i = C7096mp.m28592i(materialMeta2);
            mediaExtraInfo.put("live_author_follower_count", Integer.valueOf(iM28588dt));
            mediaExtraInfo.put("live_watch_count", Integer.valueOf(iM28592i));
        }
        return mediaExtraInfo;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void registerViewForInteraction(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C11180vf c11180vf, C7774dt c7774dt) {
        View adView;
        try {
            registerViewForInteraction(viewGroup, (List<View>) null, list, list2, list3, (View) null, c11180vf);
            if (c7774dt != null) {
                View viewFindViewById = viewGroup.findViewById(c7774dt.m34270l());
                if (viewFindViewById != null && getAdLogo() != null) {
                    viewFindViewById.setVisibility(0);
                    if (viewFindViewById instanceof ViewGroup) {
                        ((ViewGroup) viewFindViewById).removeAllViews();
                        ImageView imageView = new ImageView(viewGroup.getContext());
                        imageView.setImageBitmap(getAdLogo());
                        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                        layoutParams.width = C11112ab.m54256t(viewGroup.getContext(), 38.0f);
                        layoutParams.height = C11112ab.m54256t(viewGroup.getContext(), 38.0f);
                        viewFindViewById.setLayoutParams(layoutParams);
                        ((ViewGroup) viewFindViewById).addView(imageView, -1, -1);
                    } else if (viewFindViewById instanceof ImageView) {
                        ((ImageView) viewFindViewById).setImageBitmap(getAdLogo());
                    }
                }
                FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(c7774dt.m34271mj());
                if (frameLayout == null || (adView = getAdView()) == null) {
                    return;
                }
                C11112ab.m54294y(adView);
                frameLayout.removeAllViews();
                frameLayout.addView(adView, -1, -1);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public void setEasyPlayWidgetListener(C11178a c11178a) {
        C8189t c8189t = this.f32155w;
        if (c8189t != null) {
            c8189t.setEasyPlayWidgetListener(c11178a);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoComplete() {
        C7523vf c7523vf = this.f32146i;
        if (c7523vf != null) {
            c7523vf.mo32194i(this);
        }
        if (!m32400t() || this.f32150lg) {
            return;
        }
        this.f32148ju.mo32191vf(0);
        this.f32150lg = true;
    }

    @Override // com.byazt.p386gf.C7966vf.vf
    public C7966vf getVideoModel() {
        return this.f32154vf;
    }

    @Override // com.byazt.zsh.AbstractC11188a, com.byazt.p649se.AbstractC9901ju
    public void destroy() {
        NativeVideoTsView nativeVideoTsView;
        if (this.f32157z != null && (nativeVideoTsView = this.f32157z.get()) != null) {
            nativeVideoTsView.m51133c();
        }
        LazeLayout lazeLayout = this.f32143fo;
        if (lazeLayout != null) {
            lazeLayout.m52986vf();
        }
        CreativeContainer creativeContainer = this.f32141cz;
        if (creativeContainer != null) {
            creativeContainer.setOnClickListener(null);
        }
        super.destroy();
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getLifecycleId() {
        C7088k c7088k = this.f32152qa;
        if (c7088k != null) {
            return c7088k.m28347pw();
        }
        return null;
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9758i getMediationManager() {
        return new C8052t();
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6965a.m26589t(getLifecycleId(), 3);
    }
}
