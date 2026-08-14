package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.inner.p127e.InterfaceC4701a;
import com.anythink.core.common.inner.p136ui.p142e.C4789c;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p201ui.component.RoundImageView;
import com.anythink.core.common.p202v.C5193g;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes2.dex */
public class AsseblemSplashATView extends BaseSdkSplashATView {

    /* JADX INFO: renamed from: a */
    protected TextView f14047a;

    /* JADX INFO: renamed from: b */
    protected TextView f14048b;

    /* JADX INFO: renamed from: c */
    protected RoundImageView f14049c;

    /* JADX INFO: renamed from: d */
    protected View f14050d;

    public AsseblemSplashATView(Context context) {
        super(context);
    }

    public AsseblemSplashATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, InterfaceC4701a interfaceC4701a) {
        super(context, c4682x, abstractC4681w, interfaceC4701a);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11027a() {
        if (this.f14086f.f13661t.m10773l() == 2) {
            LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_splash_ad_layout_asseblem_vertical_land", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        } else {
            LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_splash_ad_layout_asseblem_vertical_port", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        }
        mo11097f();
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: b */
    public final void mo11028b() {
        this.f14050d = findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_bottom_container", "id"));
        this.f14047a = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_title", "id"));
        this.f14048b = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_desc", "id"));
        this.f14049c = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_icon", "id"));
        this.f14091k = (ScanningAnimButton) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        if (!TextUtils.isEmpty(this.f14087g.m10507m())) {
            this.f14049c.setVisibility(0);
            this.f14049c.setNeedRadiu(true);
            this.f14049c.setRadiusInDip(12);
            int i = this.f14049c.getLayoutParams().width;
            C5089b.m13499a(getContext()).m13513a(new C5095e(1, this.f14087g.m10507m()), i, i, new C5089b.a() { // from class: com.anythink.core.common.inner.ui.AsseblemSplashATView.1
                @Override // com.anythink.core.common.res.C5089b.a
                public final void onFail(String str, String str2) {
                }

                @Override // com.anythink.core.common.res.C5089b.a
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (TextUtils.equals(str, AsseblemSplashATView.this.f14087g.m10507m())) {
                        AsseblemSplashATView.this.f14049c.setImageBitmap(bitmap);
                    }
                }
            });
        } else {
            RoundImageView roundImageView = this.f14049c;
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.width = 0;
            roundImageView.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f14049c.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.rightMargin = 0;
                this.f14049c.setLayoutParams(layoutParams2);
            }
            if (this.f14086f.f13661t.m10773l() != 2) {
                TextView textView = this.f14047a;
                if (textView != null) {
                    textView.setGravity(17);
                }
                TextView textView2 = this.f14048b;
                if (textView2 != null) {
                    textView2.setGravity(17);
                }
            }
        }
        if (this.f14086f.f13661t.m10793q() != 1) {
            this.f14090j.add(this.f14049c);
        }
        if (!TextUtils.isEmpty(this.f14087g.m10501k())) {
            this.f14047a.setText(this.f14087g.m10501k());
            this.f14047a.setVisibility(0);
        } else {
            this.f14047a.setVisibility(4);
        }
        if (this.f14086f.f13661t.m10793q() != 1) {
            this.f14090j.add(this.f14047a);
        }
        if (this.f14091k != null) {
            if (!TextUtils.isEmpty(this.f14087g.m10516p())) {
                this.f14091k.setText(this.f14087g.m10516p());
            } else {
                this.f14091k.setText(C4789c.m11226a(getContext(), this.f14087g));
            }
            this.f14091k.startAnimation(this.f14086f.f13661t.m10638D());
            this.f14090j.add(this.f14091k);
        }
        if (this.f14048b != null) {
            if (!TextUtils.isEmpty(this.f14087g.m10504l())) {
                this.f14048b.setText(this.f14087g.m10504l());
            } else {
                this.f14048b.setVisibility(8);
            }
            if (this.f14086f.f13661t.m10793q() != 1) {
                this.f14090j.add(this.f14048b);
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: c */
    public final void mo11029c() {
        super.mo11029c();
        final FrameLayout frameLayout = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        final RoundImageView roundImageView = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_bg", "id"));
        frameLayout.removeAllViews();
        final WrapRoundImageView wrapRoundImageView = new WrapRoundImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        wrapRoundImageView.setLayoutParams(layoutParams);
        wrapRoundImageView.setNeedRadiu(false);
        wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        wrapRoundImageView.setVisibility(4);
        frameLayout.addView(wrapRoundImageView, layoutParams);
        frameLayout.setVisibility(0);
        roundImageView.setNeedRadiu(false);
        roundImageView.setVisibility(0);
        if (TextUtils.isEmpty(this.f14087g.m10510n())) {
            roundImageView.setBackgroundColor(Color.parseColor("#EFEFEF"));
            return;
        }
        C5089b.m13499a(getContext()).m13513a(new C5095e(1, this.f14087g.m10510n()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C5089b.a() { // from class: com.anythink.core.common.inner.ui.AsseblemSplashATView.2
            @Override // com.anythink.core.common.res.C5089b.a
            public final void onFail(String str, String str2) {
            }

            @Override // com.anythink.core.common.res.C5089b.a
            public final void onSuccess(String str, final Bitmap bitmap) {
                if (TextUtils.equals(str, AsseblemSplashATView.this.f14087g.m10510n())) {
                    frameLayout.post(new Runnable() { // from class: com.anythink.core.common.inner.ui.AsseblemSplashATView.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C47302 c47302 = C47302.this;
                            wrapRoundImageView.setBitmapAndResize(bitmap, frameLayout.getWidth(), frameLayout.getHeight());
                            wrapRoundImageView.setVisibility(0);
                        }
                    });
                    C5193g.m14461a(AsseblemSplashATView.this.getContext(), bitmap, new C5193g.a() { // from class: com.anythink.core.common.inner.ui.AsseblemSplashATView.2.2
                        @Override // com.anythink.core.common.p202v.C5193g.a
                        /* JADX INFO: renamed from: a */
                        public final void mo11030a() {
                        }

                        @Override // com.anythink.core.common.p202v.C5193g.a
                        /* JADX INFO: renamed from: a */
                        public final void mo11031a(Bitmap bitmap2) {
                            roundImageView.setImageBitmap(bitmap2);
                        }
                    });
                }
            }
        });
        if (this.f14086f.f13661t.m10793q() != 1) {
            this.f14090j.add(wrapRoundImageView);
        }
    }
}
