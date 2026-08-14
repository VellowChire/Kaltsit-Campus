package com.byazt.p370fm;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7762a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p584ph.C9474i;
import com.byazt.p584ph.C9476t;
import com.byazt.p598pz.C9541vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.C10493dt;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.InterfaceC10648dt;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 1185})
public class NativeExpressVideoView extends NativeExpressView implements InterfaceC8551t.dt, InterfaceC8551t.t, InterfaceC7845z {

    /* JADX INFO: renamed from: a */
    public boolean f33310a;

    /* JADX INFO: renamed from: dt */
    public int f33311dt;

    /* JADX INFO: renamed from: e */
    public long f33312e;

    /* JADX INFO: renamed from: i */
    public boolean f33313i;

    /* JADX INFO: renamed from: p */
    public C7966vf f33314p;

    /* JADX INFO: renamed from: pw */
    public long f33315pw;

    /* JADX INFO: renamed from: t */
    public boolean f33316t;

    /* JADX INFO: renamed from: td */
    public HashSet<String> f33317td;

    /* JADX INFO: renamed from: vf */
    public int f33318vf;

    /* JADX INFO: renamed from: ww */
    public InterfaceC10648dt f33319ww;

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30477dt(int i) {
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: fo */
    public void mo30478fo() {
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30481i(int i) {
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public void mo30484t(int i) {
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30486vf(float f) {
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30487vf(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: y */
    public void mo30493y() {
    }

    public NativeExpressVideoView(Context context, C7088k c7088k, C7762a c7762a, String str) {
        super(context, c7088k, c7762a, str, true);
        this.f33318vf = 1;
        this.f33310a = false;
        this.f33316t = true;
        this.f33313i = true;
        this.f33334c = this.f33347g.m28388sz() == 1;
        m34383ju();
    }

    public NativeExpressVideoView(boolean z, Context context, C7088k c7088k, C7762a c7762a, String str) {
        super(z, context, c7088k, c7762a, str, true);
        this.f33318vf = 1;
        this.f33310a = false;
        this.f33316t = true;
        this.f33313i = true;
        this.f33334c = this.f33347g.m28388sz() == 1;
        m34383ju();
    }

    /* JADX INFO: renamed from: ju */
    public void m34383ju() {
        this.f33351h = new FrameLayout(this.f33387w);
        this.f33311dt = C11136po.m54514l(this.f33347g);
        this.f33317td = new HashSet<>();
        m34385w(this.f33311dt);
        m34376p();
    }

    /* JADX INFO: renamed from: vf */
    public ExpressVideoView mo34372vf(Context context, C7088k c7088k, String str) {
        return new ExpressVideoView(context, c7088k, str, false);
    }

    /* JADX INFO: renamed from: p */
    private void m34376p() {
        ExpressVideoView expressVideoView;
        try {
            this.f33314p = new C7966vf();
            ExpressVideoView expressVideoViewMo34372vf = mo34372vf(this.f33387w, this.f33347g, this.f33365mj);
            this.f33396z = expressVideoViewMo34372vf;
            expressVideoViewMo34372vf.setNativeExpressVideoView(this);
            this.f33396z.setAdCreativeClickListener(new NativeVideoTsView.InterfaceC10491vf() { // from class: com.byazt.fm.NativeExpressVideoView.1
                @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10491vf
                /* JADX INFO: renamed from: vf */
                public void mo32407vf(View view, int i) {
                    AbstractC7841vf expressInteractionListener = NativeExpressVideoView.this.getExpressInteractionListener();
                    if (expressInteractionListener == null) {
                        return;
                    }
                    expressInteractionListener.mo30497vf(view, i);
                }
            });
            boolean z = false;
            this.f33396z.setShouldCheckNetChange(false);
            this.f33396z.setControllerStatusCallBack(new NativeVideoTsView.InterfaceC10489dt() { // from class: com.byazt.fm.NativeExpressVideoView.2
                @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10489dt
                /* JADX INFO: renamed from: vf */
                public void mo32408vf(boolean z2, long j, long j2, long j3, boolean z3, boolean z4) {
                    NativeExpressVideoView.this.f33314p.f34340vf = z2;
                    NativeExpressVideoView.this.f33314p.f34337i = j;
                    NativeExpressVideoView.this.f33314p.f34341w = j2;
                    NativeExpressVideoView.this.f33314p.f34338mj = j3;
                    NativeExpressVideoView.this.f33314p.f34336dt = z3;
                    NativeExpressVideoView.this.f33314p.f34342y = z4;
                }
            });
            this.f33396z.setVideoAdLoadListener(this);
            this.f33396z.setVideoAdInteractionListener(this);
            if (C7555a.AD_TAG_FEED.equals(this.f33365mj)) {
                this.f33396z.setIsAutoPlay(this.f33310a ? this.f33392y.mo28815i() : this.f33316t);
            } else if ("splash_ad".equals(this.f33365mj)) {
                this.f33396z.setIsAutoPlay(true);
            } else {
                this.f33396z.setIsAutoPlay(this.f33316t);
            }
            if ("splash_ad".equals(this.f33365mj)) {
                expressVideoView = this.f33396z;
            } else {
                expressVideoView = this.f33396z;
                if (this.f33347g.m28388sz() == 1) {
                }
                expressVideoView.setIsQuiet(z);
                this.f33396z.m34362t();
            }
            z = true;
            expressVideoView.setIsQuiet(z);
            this.f33396z.m34362t();
        } catch (Exception e) {
            this.f33396z = null;
            C8826qa.m41125dt("NativeExpressVideoView", "（dev ignore）ExpressVideoView-->print:" + e.toString());
        }
    }

    /* JADX INFO: renamed from: w */
    public void m34385w(int i) {
        int iM52411w = C9390c.m44357a().m52411w(i);
        if (3 == iM52411w) {
            this.f33310a = false;
            this.f33316t = false;
        } else if (1 == iM52411w) {
            this.f33310a = false;
            this.f33316t = C8816jq.m41017dt(this.f33387w);
        } else if (2 == iM52411w) {
            if (C8816jq.m41018i(this.f33387w) || C8816jq.m41017dt(this.f33387w) || C8816jq.m41023w(this.f33387w)) {
                this.f33310a = false;
                this.f33316t = true;
            }
        } else if (5 == iM52411w) {
            if (C8816jq.m41017dt(this.f33387w) || C8816jq.m41023w(this.f33387w)) {
                this.f33310a = false;
                this.f33316t = true;
            }
        } else if (4 == iM52411w) {
            this.f33310a = true;
        }
        if (!this.f33316t) {
            this.f33318vf = 3;
        }
        C8826qa.m41136vf("NativeVideoAdView", "mIsAutoPlay=" + this.f33316t + ",status=" + iM52411w);
    }

    public C7966vf getVideoModel() {
        return this.f33314p;
    }

    public void setCanInterruptVideoPlay(boolean z) {
        ExpressVideoView expressVideoView = this.f33396z;
        if (expressVideoView != null) {
            expressVideoView.setCanInterruptVideoPlay(z);
        }
    }

    private void setShowAdInteractionView(boolean z) {
        ExpressVideoView expressVideoView = this.f33396z;
        if (expressVideoView != null) {
            expressVideoView.setShowAdInteractionView(z);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView
    /* JADX INFO: renamed from: a */
    public void mo34381a(InterfaceC10648dt<? extends View> interfaceC10648dt, C10651h c10651h) {
        ExpressVideoView expressVideoView;
        this.f33319ww = interfaceC10648dt;
        if ((interfaceC10648dt instanceof InterfaceC7832lg) && ((InterfaceC7832lg) interfaceC10648dt).mo34554J_() != null) {
            ((InterfaceC7832lg) this.f33319ww).mo34554J_().m44588vf((InterfaceC7845z) this);
        }
        if (c10651h != null && c10651h.m51978t()) {
            if ((c10651h.m51959a() == 2 || c10651h.m51959a() == 7) && (expressVideoView = this.f33396z) != null) {
                expressVideoView.m51148vf(this.f33387w, 25, C7104ox.m28709a(this.f33347g));
            }
            m34379vf(c10651h);
        }
        InterfaceC10648dt interfaceC10648dt2 = this.f33319ww;
        if (interfaceC10648dt2 != null && (interfaceC10648dt2 instanceof C9541vf)) {
            ((C9541vf) interfaceC10648dt2).m45756vf(this.f33347g.m28388sz() == 1);
        }
        super.mo34381a(interfaceC10648dt, c10651h);
    }

    /* JADX INFO: renamed from: vf */
    private void m34379vf(final C10651h c10651h) {
        if (c10651h == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m34374a(c10651h);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.fm.NativeExpressVideoView.3
                @Override // java.lang.Runnable
                public void run() {
                    NativeExpressVideoView.this.m34374a(c10651h);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34374a(C10651h c10651h) {
        if (c10651h == null) {
            return;
        }
        double dM51986w = c10651h.m51986w();
        double dM51975mj = c10651h.m51975mj();
        double dM51988y = c10651h.m51988y();
        double dM51968g = c10651h.m51968g();
        int iM54256t = C11112ab.m54256t(this.f33387w, (float) dM51986w);
        int iM54256t2 = C11112ab.m54256t(this.f33387w, (float) dM51975mj);
        int iM54256t3 = C11112ab.m54256t(this.f33387w, (float) dM51988y);
        int iM54256t4 = C11112ab.m54256t(this.f33387w, (float) dM51968g);
        float fM54256t = c10651h.m51973l() > 0.0f ? C11112ab.m54256t(this.f33387w, c10651h.m51973l()) : 0.0f;
        float fM54256t2 = c10651h.m51972ju() > 0.0f ? C11112ab.m54256t(this.f33387w, c10651h.m51972ju()) : 0.0f;
        float fM54256t3 = c10651h.m51969h() > 0.0f ? C11112ab.m54256t(this.f33387w, c10651h.m51969h()) : 0.0f;
        float fM54256t4 = c10651h.m51974lg() > 0.0f ? C11112ab.m54256t(this.f33387w, c10651h.m51974lg()) : 0.0f;
        if (fM54256t2 < fM54256t) {
            fM54256t = fM54256t2;
        }
        if (fM54256t3 >= fM54256t) {
            fM54256t3 = fM54256t;
        }
        if (fM54256t4 >= fM54256t3) {
            fM54256t4 = fM54256t3;
        }
        if (c10651h.m51959a() != 2) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f33351h.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(iM54256t3, iM54256t4);
            }
            layoutParams.width = iM54256t3;
            layoutParams.height = iM54256t4;
            layoutParams.topMargin = iM54256t2;
            layoutParams.leftMargin = iM54256t;
            this.f33351h.setLayoutParams(layoutParams);
        }
        C11112ab.m54228a(this.f33351h, fM54256t4);
        this.f33351h.removeAllViews();
        ExpressVideoView expressVideoView = this.f33396z;
        if (expressVideoView != null) {
            this.f33351h.addView(expressVideoView);
            this.f33396z.mo50405vf(0L, true, false);
            m34385w(this.f33311dt);
            if (!C8816jq.m41017dt(this.f33387w) && !this.f33316t && this.f33313i) {
                this.f33396z.m34358F_();
            }
            setShowAdInteractionView(false);
        }
        ViewGroup viewGroup = (ViewGroup) this.f33351h.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f33351h);
        }
        if (c10651h instanceof C9476t) {
            FrameLayout frameLayoutM45315qa = ((C9476t) c10651h).m45315qa();
            if (frameLayoutM45315qa != null) {
                ExpressVideoView expressVideoView2 = this.f33396z;
                if (expressVideoView2 != null) {
                    expressVideoView2.setClickable(false);
                }
                frameLayoutM45315qa.addView(this.f33351h, new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        if (c10651h.m51959a() == 2) {
            View viewM51979vf = c10651h.m51979vf();
            if (viewM51979vf instanceof ViewGroup) {
                ExpressVideoView expressVideoView3 = this.f33396z;
                if (expressVideoView3 != null) {
                    expressVideoView3.setClickable(false);
                }
                ((ViewGroup) viewM51979vf).addView(this.f33351h);
                return;
            }
            return;
        }
        this.f33373ot.addView(this.f33351h);
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30491vf(boolean z) {
        super.mo30491vf(z);
        this.f33334c = z;
        this.f33396z.m51132a(z, true);
        ExpressVideoView expressVideoView = this.f33396z;
        if (expressVideoView != null && expressVideoView.getNativeVideoController() != null) {
            this.f33396z.getNativeVideoController().mo33180a(z);
        }
        InterfaceC10648dt interfaceC10648dt = this.f33319ww;
        if (interfaceC10648dt == null || !(interfaceC10648dt instanceof C9541vf)) {
            return;
        }
        ((C9541vf) interfaceC10648dt).m45756vf(z);
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: w */
    public void mo30492w() {
        super.mo30492w();
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: mj */
    public void mo30482mj() {
        super.mo30482mj();
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30488vf(int i) {
        ExpressVideoView expressVideoView = this.f33396z;
        if (expressVideoView == null) {
            C8826qa.m41125dt("NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
            return;
        }
        if (i == 1) {
            expressVideoView.mo50405vf(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            expressVideoView.setVideoPlayStatus(i);
            this.f33396z.setCanInterruptVideoPlay(true);
            this.f33396z.performClick();
        } else if (i == 4) {
            expressVideoView.getNativeVideoController().mo34011fo();
        } else {
            if (i != 5) {
                return;
            }
            expressVideoView.mo50405vf(0L, true, false);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p762xc.InterfaceC10661y
    /* JADX INFO: renamed from: vf */
    public void mo30416vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        if (i == -1 || interfaceC8047t == null) {
            return;
        }
        if (i == 4) {
            m34375e();
        } else if (i == 5) {
            mo30491vf(!this.f33334c);
        } else {
            super.mo30416vf(view, i, interfaceC8047t, i2);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m34375e() {
        ExpressVideoView expressVideoView;
        InterfaceC10648dt interfaceC10648dt = this.f33319ww;
        if (((interfaceC10648dt instanceof C9541vf) || (interfaceC10648dt instanceof C9474i)) && (expressVideoView = this.f33396z) != null) {
            expressVideoView.m34361a(true);
            if (this.f33396z.m34359G_()) {
                this.f33396z.setPauseIcon(true);
                this.f33396z.setVideoPlayStatus(2);
            } else {
                this.f33396z.setVideoPlayStatus(3);
                this.f33396z.setPauseIcon(false);
            }
            this.f33396z.performClick();
            this.f33396z.m34365w();
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ExpressVideoView expressVideoView;
        int i;
        super.onAttachedToWindow();
        InterfaceC10648dt interfaceC10648dt = this.f33319ww;
        if ((!(interfaceC10648dt instanceof C9541vf) && !(interfaceC10648dt instanceof C9474i)) || (expressVideoView = this.f33396z) == null || (i = this.f33318vf) == 2 || i == 5) {
            return;
        }
        expressVideoView.setNeedNativeVideoPlayBtnVisible(true);
        this.f33396z.m34358F_();
        this.f33396z.m34357E_();
    }

    @Override // com.byazt.p370fm.NativeExpressView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ExpressVideoView expressVideoView;
        ImageView imageView;
        super.onWindowFocusChanged(z);
        InterfaceC10648dt interfaceC10648dt = this.f33319ww;
        if (((interfaceC10648dt instanceof C9541vf) || (interfaceC10648dt instanceof C9474i)) && (expressVideoView = this.f33396z) != null && z && (imageView = expressVideoView.f33300a) != null && imageView.getVisibility() == 0) {
            this.f33396z.f33300a.setVisibility(8);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p762xc.InterfaceC10661y
    /* JADX INFO: renamed from: a */
    public void mo30415a(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        if (i == -1 || interfaceC8047t == null) {
            return;
        }
        if (i != 4) {
            if (i != 5) {
                super.mo30415a(view, i, interfaceC8047t, i2);
                return;
            }
        } else if (this.f33365mj == "draw_ad") {
            ExpressVideoView expressVideoView = this.f33396z;
            if (expressVideoView != null) {
                expressVideoView.performClick();
                return;
            }
            return;
        }
        mo30491vf(!this.f33334c);
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public long mo30485vf() {
        return this.f33312e;
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public int mo30474a() {
        ExpressVideoView expressVideoView;
        if (this.f33318vf == 3 && (expressVideoView = this.f33396z) != null) {
            expressVideoView.m34362t();
        }
        ExpressVideoView expressVideoView2 = this.f33396z;
        if (expressVideoView2 == null || !expressVideoView2.getNativeVideoController().mo34005cp()) {
            return this.f33318vf;
        }
        return 1;
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: g */
    public void mo30479g() {
        super.mo30479g();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdStartPlay() {
        this.f33313i = false;
        InterfaceC8551t.t tVar = this.f33357ju;
        if (tVar != null) {
            tVar.onVideoAdStartPlay();
        }
        this.f33318vf = 2;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdPaused() {
        this.f33313i = false;
        InterfaceC8551t.t tVar = this.f33357ju;
        if (tVar != null) {
            tVar.onVideoAdPaused();
        }
        this.f33361lg = true;
        this.f33318vf = 3;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdContinuePlay() {
        this.f33313i = false;
        InterfaceC8551t.t tVar = this.f33357ju;
        if (tVar != null) {
            tVar.onVideoAdContinuePlay();
        }
        this.f33361lg = false;
        this.f33318vf = 2;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onProgressUpdate(long j, long j2) {
        this.f33313i = false;
        InterfaceC8551t.t tVar = this.f33357ju;
        if (tVar != null) {
            tVar.onProgressUpdate(j, j2);
        }
        if (m34380vf(j)) {
            this.f33318vf = 2;
        }
        this.f33312e = j;
        this.f33315pw = j2;
        if (!this.f33317td.isEmpty()) {
            InterfaceC8551t videoController = this.f33396z.getVideoController();
            if (videoController instanceof C10493dt) {
                ((C10493dt) videoController).m33200t(50);
            }
        }
        C7966vf c7966vf = this.f33314p;
        if (c7966vf != null) {
            c7966vf.f34338mj = j;
        }
        InterfaceC10648dt interfaceC10648dt = this.f33319ww;
        if (interfaceC10648dt instanceof C9474i) {
            ((C9474i) interfaceC10648dt).m45291vf(j, j2);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoComplete() {
        this.f33313i = false;
        InterfaceC10648dt interfaceC10648dt = this.f33319ww;
        if (interfaceC10648dt != null) {
            if (interfaceC10648dt instanceof C9541vf) {
                ((C9541vf) interfaceC10648dt).m45752dt();
            }
            InterfaceC10648dt interfaceC10648dt2 = this.f33319ww;
            if (interfaceC10648dt2 instanceof C9474i) {
                ((C9474i) interfaceC10648dt2).m45287ju();
            }
        }
        InterfaceC8551t.t tVar = this.f33357ju;
        if (tVar != null) {
            tVar.onVideoComplete();
        }
        this.f33318vf = 5;
        C7966vf c7966vf = this.f33314p;
        if (c7966vf != null) {
            c7966vf.f34340vf = true;
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.dt
    public void onVideoLoad() {
        InterfaceC8551t.dt dtVar = this.f33360l;
        if (dtVar != null) {
            dtVar.onVideoLoad();
        }
        InterfaceC10648dt interfaceC10648dt = this.f33319ww;
        if (interfaceC10648dt != null) {
            if (interfaceC10648dt instanceof C9541vf) {
                ((C9541vf) interfaceC10648dt).m45753i();
            }
            InterfaceC10648dt interfaceC10648dt2 = this.f33319ww;
            if (interfaceC10648dt2 instanceof C9474i) {
                ((C9474i) interfaceC10648dt2).m45285h();
            }
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.dt
    public void onVideoError(int i, int i2) {
        InterfaceC8551t.dt dtVar = this.f33360l;
        if (dtVar != null) {
            dtVar.onVideoError(i, i2);
        }
        this.f33312e = this.f33315pw;
        this.f33318vf = 4;
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30489vf(final int i, final String str) {
        super.mo30489vf(i, str);
        InterfaceC8551t videoController = this.f33396z.getVideoController();
        if (videoController instanceof C10493dt) {
            C10493dt c10493dt = (C10493dt) videoController;
            c10493dt.m33200t(50);
            c10493dt.m33211vf(new AbstractC7655vf.vf() { // from class: com.byazt.fm.NativeExpressVideoView.4
                @Override // com.byazt.enb.AbstractC7655vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo33220vf(long j, long j2) {
                    int iAbs = (int) Math.abs(((long) i) - j);
                    int i2 = i;
                    if (i2 < 0 || iAbs > 50 || i2 > j2 || iAbs >= 50 || NativeExpressVideoView.this.f33317td.contains(str)) {
                        return;
                    }
                    if (i > j) {
                        NativeExpressVideoView.this.postDelayed(new Runnable() { // from class: com.byazt.fm.NativeExpressVideoView.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NativeExpressVideoView.this.f33396z.setVideoPlayStatus(2);
                                NativeExpressVideoView.this.f33396z.setCanInterruptVideoPlay(true);
                                NativeExpressVideoView.this.f33396z.performClick();
                                C78064 c78064 = C78064.this;
                                NativeExpressVideoView.this.m34429a(i, str);
                            }
                        }, iAbs);
                    } else {
                        NativeExpressVideoView.this.f33396z.setVideoPlayStatus(2);
                        NativeExpressVideoView.this.f33396z.setCanInterruptVideoPlay(true);
                        NativeExpressVideoView.this.f33396z.performClick();
                        NativeExpressVideoView.this.m34429a(i, str);
                    }
                    NativeExpressVideoView.this.f33317td.add(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m34380vf(long j) {
        int i = this.f33318vf;
        if (i != 5 && i != 3 && j > this.f33312e) {
            return true;
        }
        ExpressVideoView expressVideoView = this.f33396z;
        return expressVideoView != null && expressVideoView.m34359G_();
    }

    @Override // com.byazt.p370fm.NativeExpressView
    public InterfaceC8551t getVideoController() {
        ExpressVideoView expressVideoView = this.f33396z;
        if (expressVideoView != null) {
            return expressVideoView.getVideoController();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public void m34382h() {
        this.f33396z.m51152z();
    }

    @Override // com.byazt.p370fm.NativeExpressView
    /* JADX INFO: renamed from: l */
    public void mo34384l() {
        super.mo34384l();
        ExpressVideoView expressVideoView = this.f33396z;
        if (expressVideoView != null) {
            expressVideoView.m51133c();
        }
    }
}
