package com.byazt.p677ti;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.NativeExpressVideoView;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p386gf.C7966vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10374t;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 468, 1926})
public class BannerExpressVideoView extends C10122vf {
    @Override // com.byazt.p677ti.C10122vf
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo49257a() {
        return super.mo49257a();
    }

    @Override // com.byazt.p677ti.C10122vf
    /* JADX INFO: renamed from: dt */
    public /* bridge */ /* synthetic */ void mo49258dt() {
        super.mo49258dt();
    }

    @Override // com.byazt.p677ti.C10122vf
    public /* bridge */ /* synthetic */ NativeExpressView getCurView() {
        return super.getCurView();
    }

    @Override // com.byazt.p677ti.C10122vf
    public /* bridge */ /* synthetic */ NativeExpressView getNextView() {
        return super.getNextView();
    }

    @Override // com.byazt.p677ti.C10122vf
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ void mo49259i() {
        super.mo49259i();
    }

    @Override // com.byazt.p677ti.C10122vf
    public /* bridge */ /* synthetic */ void setDuration(int i) {
        super.setDuration(i);
    }

    @Override // com.byazt.p677ti.C10122vf
    public /* bridge */ /* synthetic */ void setExpressInteractionListener(AbstractC7841vf abstractC7841vf) {
        super.setExpressInteractionListener(abstractC7841vf);
    }

    @Override // com.byazt.p677ti.C10122vf
    public /* bridge */ /* synthetic */ void setVideoAdListener(C10374t c10374t) {
        super.setVideoAdListener(c10374t);
    }

    @Override // com.byazt.p677ti.C10122vf
    /* JADX INFO: renamed from: t */
    public /* bridge */ /* synthetic */ void mo49260t() {
        super.mo49260t();
    }

    public BannerExpressVideoView(Context context, C7088k c7088k, C7762a c7762a) {
        super(context, c7088k, c7762a);
    }

    @Override // com.byazt.p677ti.C10122vf
    /* JADX INFO: renamed from: vf */
    public void mo49261vf() {
        NativeExpressVideoView nativeExpressVideoView = new NativeExpressVideoView(this.f45671vf, this.f45665dt, this.f45668i, this.f45666fo);
        this.f45664a = nativeExpressVideoView;
        addView(nativeExpressVideoView, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.byazt.p677ti.C10122vf
    /* JADX INFO: renamed from: vf */
    public void mo49262vf(C7088k c7088k, C7762a c7762a) {
        NativeExpressVideoView nativeExpressVideoView = new NativeExpressVideoView(this.f45671vf, c7088k, c7762a, this.f45666fo);
        this.f45670t = nativeExpressVideoView;
        nativeExpressVideoView.setExpressInteractionListener(new AbstractC7841vf() { // from class: com.byazt.ti.BannerExpressVideoView.1
            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30497vf(View view, int i) {
                BannerExpressVideoView bannerExpressVideoView = BannerExpressVideoView.this;
                AbstractC7841vf abstractC7841vf = bannerExpressVideoView.f45672w;
                if (abstractC7841vf != null) {
                    abstractC7841vf.mo30497vf(bannerExpressVideoView, i);
                }
            }

            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30496vf(View view, float f, float f2) {
                BannerExpressVideoView.this.m49301vf(f, f2);
                BannerExpressVideoView.this.m49302w();
            }
        });
        C11112ab.m54270vf((View) this.f45670t, 8);
        addView(this.f45670t, new ViewGroup.LayoutParams(-1, -1));
    }

    public C7966vf getVideoModel() {
        NativeExpressView nativeExpressView = this.f45664a;
        if (nativeExpressView != null) {
            return ((NativeExpressVideoView) nativeExpressView).getVideoModel();
        }
        return null;
    }
}
