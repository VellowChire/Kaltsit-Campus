package com.byazt.oqi;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.fal.AbstractC7748vf;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7116u;
import com.byazt.p277be.C7169vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.FullRewardExpressBackupView;
import com.byazt.p370fm.InterfaceC7832lg;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8819lg;
import com.byazt.p557nz.C9263dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p584ph.C9476t;
import com.byazt.p584ph.InterfaceC9477vf;
import com.byazt.p598pz.C9541vf;
import com.byazt.p630rl.FullSwiperItemView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.InterfaceC10648dt;
import com.byazt.p762xc.InterfaceC10658t;
import com.byazt.p817zn.C11112ab;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 445, 747})
public class FullRewardExpressView extends NativeExpressView implements InterfaceC7845z {

    /* JADX INFO: renamed from: a */
    public FullRewardExpressBackupView f41459a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10648dt f41460dt;

    /* JADX INFO: renamed from: e */
    public HashSet<String> f41461e;

    /* JADX INFO: renamed from: i */
    public C10651h f41462i;

    /* JADX INFO: renamed from: mg */
    public C7169vf f41463mg;

    /* JADX INFO: renamed from: p */
    public ImageView f41464p;

    /* JADX INFO: renamed from: pw */
    public InterfaceC9350vf f41465pw;

    /* JADX INFO: renamed from: t */
    public AbstractC7748vf f41466t;

    /* JADX INFO: renamed from: td */
    public AbstractC7655vf.vf f41467td;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7845z f41468vf;

    /* JADX INFO: renamed from: ww */
    public View f41469ww;

    /* JADX INFO: renamed from: yz */
    public FullSwiperItemView.InterfaceC9775vf f41470yz;

    /* JADX INFO: renamed from: com.byazt.oqi.FullRewardExpressView$vf */
    public interface InterfaceC9350vf {
        /* JADX INFO: renamed from: vf */
        void mo43746vf(int i);
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    public void setPauseFromExpressView(boolean z) {
    }

    public FullRewardExpressView(Context context, C7088k c7088k, C7762a c7762a, String str, boolean z, String str2) {
        super(context, c7088k, c7762a, str, z, str2);
        this.f41461e = new HashSet<>();
    }

    @Override // com.byazt.p370fm.NativeExpressView
    /* JADX INFO: renamed from: z */
    public void mo34451z() {
        this.f33377qa = true;
        this.f33351h = new FrameLayout(this.f33387w);
        super.mo34451z();
        m44200h();
        if (getJsObject() != null) {
            getJsObject().m44553l(this.f33334c);
        }
    }

    public void setEasyPlayableContainer(View view) {
        this.f41469ww = view;
    }

    public void setInteractListener(FullSwiperItemView.InterfaceC9775vf interfaceC9775vf) {
        this.f41470yz = interfaceC9775vf;
    }

    /* JADX INFO: renamed from: h */
    private void m44200h() {
        setBackupListener(new InterfaceC10658t() { // from class: com.byazt.oqi.FullRewardExpressView.1
            @Override // com.byazt.p762xc.InterfaceC10658t
            /* JADX INFO: renamed from: vf */
            public boolean mo34597vf(ViewGroup viewGroup, int i) {
                try {
                    ((NativeExpressView) viewGroup).m34441tn();
                    FullRewardExpressView.this.f41459a = new FullRewardExpressBackupView(viewGroup.getContext());
                    FullRewardExpressView fullRewardExpressView = FullRewardExpressView.this;
                    fullRewardExpressView.f41459a.m34368vf(fullRewardExpressView.f33347g, (NativeExpressView) viewGroup);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    public void setExpressVideoListenerProxy(InterfaceC7845z interfaceC7845z) {
        this.f41468vf = interfaceC7845z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    @Override // com.byazt.p370fm.NativeExpressView
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo34381a(InterfaceC10648dt<? extends View> interfaceC10648dt, C10651h c10651h) {
        FrameLayout frameLayoutM45313cz;
        View view;
        this.f41460dt = interfaceC10648dt;
        if (interfaceC10648dt instanceof InterfaceC7832lg) {
            InterfaceC7832lg interfaceC7832lg = (InterfaceC7832lg) interfaceC10648dt;
            if (interfaceC7832lg.mo34554J_() != null) {
                interfaceC7832lg.mo34554J_().m44588vf((InterfaceC7845z) this);
            }
            if (interfaceC7832lg.mo34554J_() != null) {
                interfaceC7832lg.mo34554J_().m44571t(this.f33346fo);
            }
        }
        if (interfaceC10648dt instanceof InterfaceC9477vf) {
            ((InterfaceC9477vf) interfaceC10648dt).mo45309vf(this);
        }
        if (c10651h != null && c10651h.m51978t()) {
            this.f41462i = c10651h;
            if (c10651h.m51959a() == 2) {
                View viewM51979vf = c10651h.m51979vf();
                if (viewM51979vf instanceof ViewGroup) {
                    ((ViewGroup) viewM51979vf).addView(getVideoContainer());
                } else {
                    m44210vf((ViewGroup) this.f33351h, true);
                }
                if (c10651h.m51959a() == 10 && (c10651h instanceof C9476t)) {
                    this.f41463mg = ((C9476t) c10651h).m45314jq();
                }
                if (c10651h.m51959a() == 10 && (c10651h instanceof C9476t) && (frameLayoutM45313cz = ((C9476t) c10651h).m45313cz()) != null && (view = this.f41469ww) != null) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(this.f41469ww);
                    }
                    frameLayoutM45313cz.addView(this.f41469ww);
                }
            }
        }
        super.mo34381a(interfaceC10648dt, c10651h);
        m34437mj(getVisibility());
    }

    /* JADX INFO: renamed from: vf */
    public void m44210vf(final ViewGroup viewGroup, final boolean z) {
        if (this.f41462i == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m44197a(viewGroup, z);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.byazt.oqi.FullRewardExpressView.2
                @Override // java.lang.Runnable
                public void run() {
                    FullRewardExpressView.this.m44197a(viewGroup, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0102  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m44197a(ViewGroup viewGroup, boolean z) {
        C10651h c10651h = this.f41462i;
        if (c10651h == null) {
            return;
        }
        double dM51986w = c10651h.m51986w();
        double dM51975mj = this.f41462i.m51975mj();
        double dM51988y = this.f41462i.m51988y();
        double dM51968g = this.f41462i.m51968g();
        int iM54256t = C11112ab.m54256t(this.f33387w, (float) dM51986w);
        int iM54256t2 = C11112ab.m54256t(this.f33387w, (float) dM51975mj);
        int iM54256t3 = C11112ab.m54256t(this.f33387w, (float) dM51988y);
        int iM54256t4 = C11112ab.m54256t(this.f33387w, (float) dM51968g);
        float fM54256t = this.f41462i.m51973l() > 0.0f ? C11112ab.m54256t(this.f33387w, this.f41462i.m51973l()) : 0.0f;
        float fM54256t2 = this.f41462i.m51972ju() > 0.0f ? C11112ab.m54256t(this.f33387w, this.f41462i.m51972ju()) : 0.0f;
        float fM54256t3 = this.f41462i.m51969h() > 0.0f ? C11112ab.m54256t(this.f33387w, this.f41462i.m51969h()) : 0.0f;
        float fM54256t4 = this.f41462i.m51974lg() > 0.0f ? C11112ab.m54256t(this.f33387w, this.f41462i.m51974lg()) : 0.0f;
        if (fM54256t2 < fM54256t) {
            fM54256t = fM54256t2;
        }
        if (fM54256t3 >= fM54256t) {
            fM54256t3 = fM54256t;
        }
        if (fM54256t4 >= fM54256t3) {
            fM54256t4 = fM54256t3;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iM54256t3, iM54256t4);
        }
        layoutParams.width = iM54256t3;
        layoutParams.height = iM54256t4;
        layoutParams.topMargin = iM54256t2;
        layoutParams.leftMargin = iM54256t;
        viewGroup.setLayoutParams(layoutParams);
        C11112ab.m54228a(viewGroup, fM54256t4);
        if (z) {
            viewGroup.removeAllViews();
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
            if (this.f41460dt.mo34644t() == 7 || this.f41460dt.mo34644t() == 10) {
                C10651h c10651h2 = this.f41462i;
                if (c10651h2 instanceof C9476t) {
                    FrameLayout frameLayoutM45315qa = ((C9476t) c10651h2).m45315qa();
                    if (frameLayoutM45315qa != null) {
                        frameLayoutM45315qa.addView(viewGroup, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else {
                    this.f33373ot.addView(viewGroup);
                }
            }
            InterfaceC9350vf interfaceC9350vf = this.f41465pw;
            if (interfaceC9350vf == null || iM54256t4 == 0) {
                return;
            }
            interfaceC9350vf.mo43746vf(iM54256t4);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30491vf(boolean z) {
        super.mo30491vf(z);
        this.f33334c = z;
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30491vf(z);
        }
        InterfaceC10648dt interfaceC10648dt = this.f41460dt;
        if (interfaceC10648dt == null || !(interfaceC10648dt instanceof C9541vf)) {
            return;
        }
        ((C9541vf) interfaceC10648dt).m45756vf(z);
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: w */
    public void mo30492w() {
        super.mo30492w();
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30492w();
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: mj */
    public void mo30482mj() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30482mj();
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30488vf(int i) {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30488vf(i);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public long mo30485vf() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            return interfaceC7845z.mo30485vf();
        }
        return 0L;
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public int mo30474a() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            return interfaceC7845z.mo30474a();
        }
        return 0;
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public int mo30483t() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            return interfaceC7845z.mo30483t();
        }
        return 0;
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: y */
    public void mo30493y() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30493y();
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: g */
    public void mo30479g() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30479g();
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: fo */
    public void mo30478fo() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30478fo();
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30481i(int i) {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30481i(i);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30487vf(float f, float f2, float f3, float f4, int i) {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30487vf(f, f2, f3, f4, i);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public void mo30475a(int i) {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30475a(i);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30476dt() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30476dt();
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30480i() {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30480i();
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30490vf(C7088k c7088k) {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30490vf(c7088k);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30489vf(final int i, final String str) {
        this.f41467td = new AbstractC7655vf.vf() { // from class: com.byazt.oqi.FullRewardExpressView.3
            @Override // com.byazt.enb.AbstractC7655vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo33220vf(long j, long j2) {
                int iAbs = (int) Math.abs(((long) i) - j);
                FullRewardExpressView fullRewardExpressView = FullRewardExpressView.this;
                int i2 = fullRewardExpressView.f41466t instanceof C9263dt ? 200 : 50;
                int i3 = i;
                if (i3 < 0 || iAbs > i2 || i3 > j2 || iAbs >= i2 || fullRewardExpressView.f41461e.contains(str)) {
                    return;
                }
                if (i > j) {
                    FullRewardExpressView.this.postDelayed(new Runnable() { // from class: com.byazt.oqi.FullRewardExpressView.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            FullRewardExpressView.this.f41466t.mo34045w();
                            C93493 c93493 = C93493.this;
                            FullRewardExpressView.this.m34429a(i, str);
                            if (C7116u.m28873cz(FullRewardExpressView.this.f33347g) || C7086jr.m28091vf(FullRewardExpressView.this.f33347g)) {
                                FullRewardExpressView.this.f41468vf.mo30488vf(2);
                            }
                            InterfaceC7845z interfaceC7845z = FullRewardExpressView.this.f41468vf;
                            if (interfaceC7845z != null) {
                                interfaceC7845z.setPauseFromExpressView(true);
                            }
                        }
                    }, iAbs);
                } else {
                    FullRewardExpressView.this.f41466t.mo34045w();
                    FullRewardExpressView.this.m34429a(i, str);
                    if (C7116u.m28873cz(FullRewardExpressView.this.f33347g) || C7086jr.m28091vf(FullRewardExpressView.this.f33347g)) {
                        FullRewardExpressView.this.f41468vf.mo30488vf(2);
                    }
                    InterfaceC7845z interfaceC7845z = FullRewardExpressView.this.f41468vf;
                    if (interfaceC7845z != null) {
                        interfaceC7845z.setPauseFromExpressView(true);
                    }
                }
                FullRewardExpressView.this.f41461e.add(str);
            }
        };
        AbstractC7748vf abstractC7748vf = this.f41466t;
        if (abstractC7748vf != null) {
            abstractC7748vf.m33200t(50);
            this.f41466t.m33211vf(this.f41467td);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30486vf(float f) {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30486vf(f);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public void mo30484t(int i) {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30484t(i);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30477dt(int i) {
        InterfaceC7845z interfaceC7845z = this.f41468vf;
        if (interfaceC7845z != null) {
            interfaceC7845z.mo30477dt(i);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p762xc.InterfaceC10661y
    /* JADX INFO: renamed from: vf */
    public void mo30416vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        FullSwiperItemView.InterfaceC9775vf interfaceC9775vf = this.f41470yz;
        if (interfaceC9775vf != null) {
            interfaceC9775vf.mo47104vf();
        }
        if (i != -1 && interfaceC8047t != null && i == 3) {
            mo30479g();
            return;
        }
        if (i == 5) {
            mo30491vf(!this.f33334c);
        } else if (i == 4) {
            m44202p();
        } else {
            super.mo30416vf(view, i, interfaceC8047t, i2);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m44202p() {
        AbstractC7748vf abstractC7748vf;
        if ((this.f41460dt instanceof C9541vf) && (abstractC7748vf = this.f41466t) != null) {
            if (abstractC7748vf.m34026sh()) {
                this.f41466t.mo34045w();
                m44207a(true);
            } else {
                this.f41466t.mo34047y();
                m44207a(false);
            }
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m44199dt(z);
    }

    @Override // com.byazt.p370fm.NativeExpressView, com.byazt.p762xc.InterfaceC10661y
    /* JADX INFO: renamed from: a */
    public void mo30415a(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
        FullSwiperItemView.InterfaceC9775vf interfaceC9775vf = this.f41470yz;
        if (interfaceC9775vf != null) {
            interfaceC9775vf.mo47104vf();
        }
        if (i != -1 && interfaceC8047t != null && i == 3) {
            mo30479g();
        } else {
            super.mo30415a(view, i, interfaceC8047t, i2);
        }
    }

    public FrameLayout getVideoFrameLayout() {
        if (m34438ot()) {
            return this.f41459a.getVideoContainer();
        }
        return this.f33351h;
    }

    public void setVideoController(InterfaceC8551t interfaceC8551t) {
        if (interfaceC8551t instanceof AbstractC7748vf) {
            AbstractC7748vf abstractC7748vf = (AbstractC7748vf) interfaceC8551t;
            this.f41466t = abstractC7748vf;
            abstractC7748vf.m33200t(50);
            this.f41466t.m33211vf(this.f41467td);
        }
    }

    @Override // com.byazt.p370fm.NativeExpressView
    public InterfaceC8551t getVideoController() {
        return this.f41466t;
    }

    /* JADX INFO: renamed from: a */
    public void m44207a(boolean z) {
        if (this.f41464p == null) {
            this.f41464p = new ImageView(getContext());
            if (C9420y.m44864qa().m44891f() != null) {
                this.f41464p.setImageBitmap(C9420y.m44864qa().m44891f());
            } else {
                C8819lg.m41042vf(C9390c.getContext(), "tt_new_play_video", this.f41464p, 320);
            }
            this.f41464p.setScaleType(ImageView.ScaleType.FIT_XY);
            int iM54256t = C11112ab.m54256t(getContext(), 50.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM54256t, iM54256t);
            layoutParams.gravity = 17;
            this.f33351h.addView(this.f41464p, layoutParams);
        }
        if (z) {
            this.f41464p.setVisibility(0);
        } else {
            this.f41464p.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m44199dt(boolean z) {
        AbstractC7748vf abstractC7748vf;
        if ((this.f41460dt instanceof C9541vf) && z) {
            ImageView imageView = this.f41464p;
            if (imageView != null && imageView.getVisibility() == 0 && (abstractC7748vf = this.f41466t) != null) {
                abstractC7748vf.mo34045w();
            } else {
                mo30491vf(this.f33334c);
            }
        }
    }

    public void setOnVideoSizeChangeListener(InterfaceC9350vf interfaceC9350vf) {
        this.f41465pw = interfaceC9350vf;
    }

    @Override // com.byazt.p370fm.NativeExpressView
    /* JADX INFO: renamed from: l */
    public void mo34384l() {
        super.mo34384l();
        this.f41461e.clear();
    }

    /* JADX INFO: renamed from: ju */
    public boolean m44208ju() {
        C10651h c10651h = this.f41462i;
        if (c10651h == null) {
            return true;
        }
        return c10651h instanceof C9476t ? ((C9476t) c10651h).m45315qa() != null : (c10651h.m51988y() == 0.0d || this.f41462i.m51968g() == 0.0d) ? false : true;
    }

    public C10651h getRenderResult() {
        return this.f41462i;
    }

    /* JADX INFO: renamed from: vf */
    public void m44209vf(int i, int i2, int i3, int i4) {
        C7169vf c7169vf = this.f41463mg;
        if (c7169vf != null) {
            c7169vf.m29359vf(i, i2, i3, i4);
        }
    }
}
