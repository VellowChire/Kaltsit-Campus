package com.meishu.sdk.meishu_ad;

import android.os.Handler;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.p */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16245p extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f60729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ImageView f60730b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RelativeLayout f60731c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C16276v f60732d;

    public C16245p(C16276v c16276v, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout) {
        this.f60732d = c16276v;
        this.f60729a = imageView;
        this.f60730b = imageView2;
        this.f60731c = relativeLayout;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C16276v c16276v = this.f60732d;
        int i = c16276v.f60869c + 1;
        c16276v.f60869c = i;
        if (i % 2 == 0) {
            this.f60729a.setVisibility(8);
            this.f60730b.setVisibility(0);
            this.f60731c.setVisibility(0);
            C16276v c16276v2 = this.f60732d;
            ImageView imageView = this.f60730b;
            c16276v2.getClass();
            if (imageView != null) {
                imageView.post(new C16247r(c16276v2, imageView, 1));
            }
        } else {
            this.f60730b.setVisibility(8);
            this.f60731c.setVisibility(8);
            this.f60729a.setVisibility(0);
            C16276v c16276v3 = this.f60732d;
            ImageView imageView2 = this.f60729a;
            c16276v3.getClass();
            if (imageView2 != null) {
                imageView2.post(new C16259s(c16276v3, imageView2, 1));
            }
        }
        Handler handler = C16276v.f60864C;
        this.f60732d.getClass();
        handler.postDelayed(this, 800L);
    }
}
