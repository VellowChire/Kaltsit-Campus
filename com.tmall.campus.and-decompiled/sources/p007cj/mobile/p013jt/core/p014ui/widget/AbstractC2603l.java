package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p007cj.mobile.p013jt.common.video.C2390k;
import p007cj.mobile.p013jt.common.video.C2394m;
import p007cj.mobile.p013jt.common.video.C2396n;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.p014ui.gif.RunnableC2567k;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2603l extends FrameLayout implements InterfaceC2571a {

    /* JADX INFO: renamed from: a */
    public final boolean f4089a;

    /* JADX INFO: renamed from: b */
    public final String f4090b;

    /* JADX INFO: renamed from: c */
    public final String f4091c;

    /* JADX INFO: renamed from: d */
    public final String f4092d;

    /* JADX INFO: renamed from: e */
    public RunnableC2567k f4093e;

    /* JADX INFO: renamed from: f */
    public C2390k f4094f;

    /* JADX INFO: renamed from: g */
    public final C2458b0 f4095g;

    /* JADX INFO: renamed from: h */
    public C2617s f4096h;

    public AbstractC2603l(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m1787a() {
        if (this.f4095g.f3667k != 2) {
            return;
        }
        C2390k c2390kM1601a = C2396n.m1601a(getContext(), this.f4095g.f3659c);
        c2390kM1601a.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        C2394m config = c2390kM1601a.getConfig();
        C2458b0 c2458b0 = this.f4095g;
        config.f3436b = c2458b0.f3666j;
        config.f3438d = c2458b0.f3665i;
        c2390kM1601a.m1591a(config);
        addView(c2390kM1601a);
        this.f4094f = c2390kM1601a;
        c2390kM1601a.m1592a(this.f4090b, ImageView.ScaleType.FIT_CENTER);
        c2390kM1601a.setDataSource(this.f4092d);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo1779b();

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public View getAdView() {
        return this;
    }

    public abstract /* synthetic */ View getHotRegionView();

    public ImageView getImageView() {
        return this.f4093e;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public ViewGroup getRoot() {
        return this;
    }

    public abstract /* synthetic */ C2630y0 getShakeView();

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public C2390k getVideoView() {
        return this.f4094f;
    }

    public AbstractC2603l(Context context, AbstractC2601k abstractC2601k) {
        this(context);
        abstractC2601k.getClass();
        this.f4089a = abstractC2601k.f4083a;
        this.f4090b = abstractC2601k.f4084b;
        this.f4091c = abstractC2601k.f4085c;
        this.f4092d = abstractC2601k.f4086d;
        this.f4095g = abstractC2601k.f4087e;
        mo1779b();
    }
}
