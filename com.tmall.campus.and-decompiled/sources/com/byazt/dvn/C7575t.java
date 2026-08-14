package com.byazt.dvn;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.fim.C7774dt;
import com.byazt.nqo.C9198a;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p396gr.C8052t;
import com.byazt.p399gv.C8075y;
import com.byazt.p426hy.C8189t;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9415tn;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.NativeDrawVideoTsView;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p821zr.C11178a;
import com.byazt.p821zr.C11180vf;
import com.byazt.swg.C10068vf;
import com.byazt.xft.C10707dt;
import com.byazt.xtd.InterfaceC10846vf;
import com.byazt.xtd.LazeLayout;
import com.byazt.zsh.AbstractC11191vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.dvn.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.DEEPLINK_FALL_BACK_CODE, 15})
public class C7575t extends AbstractC11191vf implements LazeLayout.InterfaceC10843vf<NativeVideoTsView>, InterfaceC10846vf<NativeVideoTsView> {

    /* JADX INFO: renamed from: a */
    public Bitmap f32163a;

    /* JADX INFO: renamed from: dt */
    public C10068vf f32164dt;

    /* JADX INFO: renamed from: fo */
    public volatile WeakReference<NativeVideoTsView> f32165fo;

    /* JADX INFO: renamed from: g */
    public LazeLayout f32166g;

    /* JADX INFO: renamed from: i */
    public C7574dt f32167i;

    /* JADX INFO: renamed from: l */
    public C11180vf f32168l;

    /* JADX INFO: renamed from: mj */
    public final C7088k f32169mj;

    /* JADX INFO: renamed from: t */
    public int f32170t;

    /* JADX INFO: renamed from: vf */
    public boolean f32171vf;

    /* JADX INFO: renamed from: w */
    public final Context f32172w;

    /* JADX INFO: renamed from: y */
    public C7762a f32173y;

    /* JADX INFO: renamed from: z */
    public CreativeContainer f32174z;

    public C7575t(Context context, C7088k c7088k, int i, C7762a c7762a) {
        super(new C7574dt(context, c7088k, i, c7762a));
        this.f32166g = null;
        this.f32165fo = null;
        this.f32168l = new C11180vf(null) { // from class: com.byazt.dvn.t.3
            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32410vf(View view, AbstractC9901ju abstractC9901ju) {
                NativeVideoTsView nativeVideoTsView = C7575t.this.f32167i.getNativeVideoTsView();
                if (nativeVideoTsView != null) {
                    nativeVideoTsView.m51152z();
                }
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: a */
            public void mo32409a(View view, AbstractC9901ju abstractC9901ju) {
                NativeVideoTsView nativeVideoTsView = C7575t.this.f32167i.getNativeVideoTsView();
                if (nativeVideoTsView != null) {
                    nativeVideoTsView.m51152z();
                }
            }

            @Override // com.byazt.p821zr.C11180vf
            /* JADX INFO: renamed from: vf */
            public void mo32411vf(AbstractC9901ju abstractC9901ju) {
                NativeVideoTsView nativeVideoTsView = C7575t.this.f32167i.getNativeVideoTsView();
                if (nativeVideoTsView != null) {
                    nativeVideoTsView.m51133c();
                }
            }
        };
        this.f32173y = c7762a;
        C7574dt c7574dt = (C7574dt) getFeedAd();
        this.f32167i = c7574dt;
        this.f32169mj = c7088k;
        this.f32172w = context;
        ((C8189t) c7574dt.getNativeAd()).setPluginAdInteractionListener(this.f32168l);
        if (context == null || C7088k.m28108t(c7088k) || !CreativeContainer.m32378vf(c7088k)) {
            return;
        }
        this.f32174z = new CreativeContainer(context, c7088k, ((C8189t) this.f32167i.getNativeAd()).getInteractionManager());
    }

    @Override // com.byazt.zsh.AbstractC11191vf, com.byazt.p649se.AbstractC9901ju
    public View getAdView() {
        C7088k c7088k = this.f32169mj;
        NativeVideoTsView nativeVideoTsViewInflate = null;
        if (c7088k == null || this.f32172w == null) {
            return null;
        }
        C9198a.m43287vf(c7088k.m28425vf());
        if (C7088k.m28101a(this.f32169mj)) {
            C10944h.m53426vf().m53470vf(this.f32169mj, 3, "valid invoke");
        }
        if (C7088k.m28108t(this.f32169mj)) {
            if (C8075y.m36208vf()) {
                this.f32166g = new LazeLayout(this.f32172w, this, this);
            } else {
                try {
                    nativeVideoTsViewInflate = inflate(this.f32172w);
                } catch (Throwable unused) {
                }
                if (nativeVideoTsViewInflate != null) {
                    onFill(nativeVideoTsViewInflate);
                }
                return nativeVideoTsViewInflate;
            }
        } else if (this.f32174z != null) {
            C8189t c8189t = (C8189t) this.f32167i.getNativeAd();
            if (c8189t != null && c8189t.getInteractionManager() != null) {
                c8189t.getInteractionManager().m44807vf(this.f32174z);
            }
            return this.f32174z;
        }
        C10707dt.m52517vf().m52520vf(this.f32169mj).m52519vf(this.f32167i.getAdType()).m52518a(this.f32167i.getCodeId());
        return this.f32166g;
    }

    @Override // com.byazt.xtd.InterfaceC10846vf
    public NativeVideoTsView inflate(Context context) {
        NativeVideoTsView nativeVideoTsViewCreateNativeVideoTsView = this.f32167i.createNativeVideoTsView(true);
        nativeVideoTsViewCreateNativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.InterfaceC10489dt() { // from class: com.byazt.dvn.t.1
            @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10489dt
            /* JADX INFO: renamed from: vf */
            public void mo32408vf(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                C7575t.this.f32167i.f32154vf.f34340vf = z;
                C7575t.this.f32167i.f32154vf.f34337i = j;
                C7575t.this.f32167i.f32154vf.f34341w = j2;
                C7575t.this.f32167i.f32154vf.f34338mj = j3;
                C7575t.this.f32167i.f32154vf.f34336dt = z2;
                C7575t.this.f32167i.f32154vf.f34342y = z3;
            }
        });
        nativeVideoTsViewCreateNativeVideoTsView.setAdCreativeClickListener(new NativeVideoTsView.InterfaceC10491vf() { // from class: com.byazt.dvn.t.2
            @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10491vf
            /* JADX INFO: renamed from: vf */
            public void mo32407vf(View view, int i) {
                C9415tn interactionManager = ((C8189t) C7575t.this.f32167i.getNativeAd()).getInteractionManager();
                if (interactionManager != null) {
                    interactionManager.m44804vf(view, i);
                }
            }
        });
        nativeVideoTsViewCreateNativeVideoTsView.setVideoAdLoadListener(this.f32167i);
        nativeVideoTsViewCreateNativeVideoTsView.setVideoAdInteractionListener(this.f32167i);
        nativeVideoTsViewCreateNativeVideoTsView.setIsAutoPlay(m32414vf(C11136po.m54514l(this.f32169mj)));
        nativeVideoTsViewCreateNativeVideoTsView.setIsQuiet(this.f32169mj.m28388sz() == 1);
        NativeDrawVideoTsView nativeDrawVideoTsView = (NativeDrawVideoTsView) nativeVideoTsViewCreateNativeVideoTsView;
        nativeDrawVideoTsView.setCanInterruptVideoPlay(this.f32171vf);
        Bitmap bitmap = this.f32163a;
        if (bitmap != null) {
            nativeDrawVideoTsView.m51103vf(bitmap, this.f32170t);
        }
        nativeVideoTsViewCreateNativeVideoTsView.setDrawVideoListener(this.f32164dt);
        this.f32165fo = new WeakReference<>(nativeVideoTsViewCreateNativeVideoTsView);
        return nativeVideoTsViewCreateNativeVideoTsView;
    }

    @Override // com.byazt.xtd.LazeLayout.InterfaceC10843vf
    public void onFill(NativeVideoTsView nativeVideoTsView) {
        if (nativeVideoTsView != null) {
            nativeVideoTsView.setNativeRenderAd(true);
            nativeVideoTsView.mo50405vf(0L, true, false);
        }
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
        C7574dt c7574dt = this.f32167i;
        if (c7574dt != null) {
            c7574dt.setEasyPlayWidgetListener(c11178a);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public AbstractC9758i getMediationManager() {
        return new C8052t();
    }

    @Override // com.byazt.p649se.AbstractC9898g
    public void setCanInterruptVideoPlay(boolean z) {
        this.f32171vf = z;
    }

    @Override // com.byazt.p649se.AbstractC9898g
    public void setPauseIcon(Bitmap bitmap, int i) {
        this.f32163a = bitmap;
        this.f32170t = i;
        m32413vf();
    }

    @Override // com.byazt.zsh.AbstractC11191vf, com.byazt.p649se.AbstractC9901ju
    public void destroy() {
        NativeVideoTsView nativeVideoTsView;
        super.destroy();
        if (this.f32165fo != null && (nativeVideoTsView = this.f32165fo.get()) != null) {
            nativeVideoTsView.m51133c();
        }
        LazeLayout lazeLayout = this.f32166g;
        if (lazeLayout != null) {
            lazeLayout.m52986vf();
        }
        CreativeContainer creativeContainer = this.f32174z;
        if (creativeContainer != null) {
            creativeContainer.setOnClickListener(null);
        }
    }

    @Override // com.byazt.p649se.AbstractC9901ju
    public String getLifecycleId() {
        C7088k c7088k = this.f32169mj;
        if (c7088k != null) {
            return c7088k.m28347pw();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m32414vf(int i) {
        int iM52411w = C9390c.m44357a().m52411w(i);
        if (3 == iM52411w) {
            return false;
        }
        if (1 != iM52411w || !C8816jq.m41017dt(this.f32172w)) {
            if (2 == iM52411w) {
                if (!C8816jq.m41018i(this.f32172w) && !C8816jq.m41017dt(this.f32172w)) {
                    C8816jq.m41023w(this.f32172w);
                }
            } else if (5 == iM52411w && !C8816jq.m41017dt(this.f32172w)) {
                C8816jq.m41023w(this.f32172w);
            }
        }
        return true;
    }

    @Override // com.byazt.p649se.AbstractC9898g
    public void setDrawVideoListener(C10068vf c10068vf) {
        this.f32164dt = c10068vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m32413vf() {
        int i = this.f32170t;
        if (i >= 200) {
            this.f32170t = 200;
        } else if (i <= 20) {
            this.f32170t = 20;
        }
    }
}
