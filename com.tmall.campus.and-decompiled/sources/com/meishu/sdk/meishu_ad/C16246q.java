package com.meishu.sdk.meishu_ad;

import android.os.Handler;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.q */
/* JADX INFO: compiled from: AdNative.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16246q extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f60733a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RelativeLayout f60734b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RelativeLayout f60735c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ImageView f60736d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16276v f60737e;

    public C16246q(C16276v c16276v, ImageView imageView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ImageView imageView2) {
        this.f60737e = c16276v;
        this.f60733a = imageView;
        this.f60734b = relativeLayout;
        this.f60735c = relativeLayout2;
        this.f60736d = imageView2;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        C16276v c16276v = this.f60737e;
        int i = c16276v.f60869c + 1;
        c16276v.f60869c = i;
        if (i % 2 == 0) {
            this.f60733a.setVisibility(8);
            this.f60734b.setVisibility(8);
            this.f60735c.setVisibility(0);
            this.f60736d.setVisibility(0);
            C16276v c16276v2 = this.f60737e;
            ImageView imageView = this.f60736d;
            c16276v2.getClass();
            if (imageView != null) {
                imageView.post(new C16247r(c16276v2, imageView, 1));
            }
        } else {
            this.f60735c.setVisibility(8);
            this.f60736d.setVisibility(8);
            C16276v c16276v3 = this.f60737e;
            RelativeLayout relativeLayout = this.f60734b;
            ImageView imageView2 = this.f60733a;
            c16276v3.getClass();
            if (imageView2 != null) {
                imageView2.post(new C16274t(c16276v3, relativeLayout, imageView2, 1));
            }
        }
        Handler handler = C16276v.f60864C;
        this.f60737e.getClass();
        handler.postDelayed(this, 800L);
    }
}
