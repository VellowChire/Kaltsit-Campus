package com.anythink.core.common.inner.p136ui.p142e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.anythink.core.api.BaseAd;
import com.anythink.core.basead.p105b.C4471b;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.C5210x;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.e.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4787a {

    /* JADX INFO: renamed from: a */
    View f14425a;

    /* JADX INFO: renamed from: b */
    ImageView f14426b;

    /* JADX INFO: renamed from: c */
    TextView f14427c;

    /* JADX INFO: renamed from: d */
    TextView f14428d;

    /* JADX INFO: renamed from: e */
    TextView f14429e;

    /* JADX INFO: renamed from: f */
    TextView f14430f;

    /* JADX INFO: renamed from: g */
    TextView f14431g;

    /* JADX INFO: renamed from: h */
    TextView f14432h;

    /* JADX INFO: renamed from: i */
    ImageView f14433i;

    /* JADX INFO: renamed from: j */
    private final AbstractC4681w<?> f14434j;

    /* JADX INFO: renamed from: k */
    private final C4682x f14435k;

    /* JADX INFO: renamed from: l */
    private AbstractC4683y f14436l;

    /* JADX INFO: renamed from: m */
    private FrameLayout f14437m;

    /* JADX INFO: renamed from: n */
    private View f14438n;

    public C4787a(AbstractC4681w<?> abstractC4681w, C4682x c4682x) {
        this.f14434j = abstractC4681w;
        this.f14435k = c4682x;
        if (abstractC4681w != null) {
            this.f14436l = c4682x.f13661t;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11219a(View view) {
        this.f14438n = view;
    }

    /* JADX INFO: renamed from: b */
    public final void m11221b(View view) {
        Context context = view.getContext();
        Context context2 = view.getContext();
        this.f14437m = (FrameLayout) view.findViewById(C5202p.m14641a(context2, "myoffer_ad_logo_container", "id"));
        this.f14426b = (ImageView) view.findViewById(C5202p.m14641a(context2, "myoffer_ad_logo", "id"));
        this.f14433i = (ImageView) view.findViewById(C5202p.m14641a(context2, "myoffer_banner_self_ad_logo_label", "id"));
        if (this.f14426b == null) {
            this.f14426b = (ImageView) view.findViewById(C5202p.m14641a(context2, "myoffer_banner_self_ad_logo", "id"));
        }
        View view2 = this.f14438n;
        if (this.f14437m == null || view2 == null || view2.getVisibility() != 0) {
            ImageView imageView = this.f14426b;
            if (imageView != null) {
                imageView.setVisibility(0);
                this.f14426b.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.f14426b.setOnClickListener(new AnonymousClass7());
                this.f14426b.setImageResource(C5202p.m14641a(context2, "myoffer_ad_logo_default", "drawable"));
                if (!TextUtils.isEmpty(this.f14434j.m10513o())) {
                    int iM14640a = C5202p.m14640a(context2, 100.0f);
                    C5089b.m13499a(context2).m13513a(new C5095e(3, this.f14434j.m10513o()), iM14640a, iM14640a, new AnonymousClass8());
                } else if (this.f14434j.m10446C() != null) {
                    Bitmap bitmapM10446C = this.f14434j.m10446C();
                    ViewGroup.LayoutParams layoutParams = this.f14426b.getLayoutParams();
                    int i = layoutParams.height;
                    layoutParams.width = (int) (i * ((bitmapM10446C.getWidth() * 1.0f) / bitmapM10446C.getHeight()));
                    layoutParams.height = i;
                    this.f14426b.setLayoutParams(layoutParams);
                    this.f14426b.setScaleType(ImageView.ScaleType.FIT_XY);
                    this.f14426b.setImageBitmap(bitmapM10446C);
                    this.f14426b.setImageBitmap(this.f14434j.m10446C());
                    this.f14426b.setVisibility(0);
                } else if (this.f14434j.mo10451E()) {
                    this.f14426b.setVisibility(4);
                }
            }
        } else {
            if (view2.getParent() != null && (view2.getParent() instanceof ViewGroup)) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            this.f14437m.removeAllViews();
            this.f14437m.addView(view2);
            view2.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass9(view2));
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C5202p.m14641a(context, "myoffer_four_element_container", "id"));
        this.f14425a = viewGroup;
        if (viewGroup == null) {
            return;
        }
        this.f14427c = (TextView) viewGroup.findViewById(C5202p.m14641a(context, "myoffer_publisher_name", "id"));
        this.f14429e = (TextView) this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_privacy_agreement", "id"));
        this.f14430f = (TextView) this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_permission_manage", "id"));
        this.f14428d = (TextView) this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_version_name", "id"));
        this.f14431g = (TextView) this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_function_manage", "id"));
        this.f14432h = (TextView) this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_disclaimer", "id"));
        View viewFindViewById = view.findViewById(C5202p.m14641a(context, "myoffer_four_element_container_bg", "id"));
        View viewFindViewById2 = this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_center_line1", "id"));
        if (viewFindViewById2 == null) {
            viewFindViewById2 = this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_banner_center_line", "id"));
        }
        View viewFindViewById3 = this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_center_line2", "id"));
        if (viewFindViewById3 == null) {
            viewFindViewById3 = this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_banner_center_line2", "id"));
        }
        View viewFindViewById4 = this.f14425a.findViewById(C5202p.m14641a(context, "myoffer_center_line3", "id"));
        if (this.f14434j.m10449D()) {
            this.f14425a.setVisibility(0);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            TextView textView = this.f14427c;
            if (textView != null) {
                textView.setVisibility(0);
                this.f14427c.setText(this.f14434j.m10533x());
                this.f14427c.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.e.a.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                    }
                });
            }
            TextView textView2 = this.f14428d;
            if (textView2 != null) {
                textView2.setVisibility(0);
                this.f14428d.setText(context.getResources().getString(C5202p.m14641a(context, "myoffer_panel_version", "string"), this.f14434j.m10535y()));
                this.f14428d.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.e.a.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                    }
                });
            }
            if (this.f14429e != null) {
                if (!TextUtils.isEmpty(this.f14434j.m10537z())) {
                    this.f14429e.setVisibility(0);
                    this.f14429e.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.e.a.3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            C5210x.m14756a(C4569s.m8182b().m8317g(), C4787a.this.f14434j.m10537z());
                        }
                    });
                } else {
                    this.f14429e.setVisibility(8);
                }
            }
            if (this.f14430f != null) {
                if (!TextUtils.isEmpty(this.f14434j.m10442A())) {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                    this.f14430f.setVisibility(0);
                    this.f14430f.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.e.a.4
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            C5210x.m14756a(C4569s.m8182b().m8317g(), C4787a.this.f14434j.m10442A());
                        }
                    });
                } else {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    this.f14430f.setVisibility(8);
                }
            }
            if (this.f14431g != null) {
                if (!TextUtils.isEmpty(this.f14434j.m10477b())) {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(0);
                    }
                    this.f14431g.setVisibility(0);
                    this.f14431g.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.e.a.5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            C5210x.m14756a(C4569s.m8182b().m8317g(), C4787a.this.f14434j.m10477b());
                        }
                    });
                } else {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                    this.f14431g.setVisibility(8);
                }
            }
        } else {
            if (this.f14425a != null && !TextUtils.equals(String.valueOf(this.f14436l.m10781n()), "2")) {
                this.f14425a.setVisibility(8);
            }
            TextView textView3 = this.f14428d;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.f14427c;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.f14429e;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.f14430f;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = this.f14431g;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            if (viewFindViewById != null) {
                try {
                    viewFindViewById.setBackground(null);
                } catch (Throwable unused) {
                }
            }
        }
        if (this.f14432h != null) {
            View view3 = this.f14425a;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            this.f14432h.setVisibility(0);
            if (viewFindViewById4 != null && this.f14434j.m10449D()) {
                viewFindViewById4.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.f14435k.f13661t.m10654L())) {
                return;
            }
            this.f14432h.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.e.a.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    C5210x.m14756a(C4569s.m8182b().m8317g(), C4787a.this.f14435k.f13661t.m10654L());
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11217c(View view) {
        Context context = view.getContext();
        this.f14437m = (FrameLayout) view.findViewById(C5202p.m14641a(context, "myoffer_ad_logo_container", "id"));
        this.f14426b = (ImageView) view.findViewById(C5202p.m14641a(context, "myoffer_ad_logo", "id"));
        this.f14433i = (ImageView) view.findViewById(C5202p.m14641a(context, "myoffer_banner_self_ad_logo_label", "id"));
        if (this.f14426b == null) {
            this.f14426b = (ImageView) view.findViewById(C5202p.m14641a(context, "myoffer_banner_self_ad_logo", "id"));
        }
        View view2 = this.f14438n;
        if (this.f14437m == null || view2 == null || view2.getVisibility() != 0) {
            ImageView imageView = this.f14426b;
            if (imageView != null) {
                imageView.setVisibility(0);
                this.f14426b.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.f14426b.setOnClickListener(new AnonymousClass7());
                this.f14426b.setImageResource(C5202p.m14641a(context, "myoffer_ad_logo_default", "drawable"));
                if (!TextUtils.isEmpty(this.f14434j.m10513o())) {
                    int iM14640a = C5202p.m14640a(context, 100.0f);
                    C5089b.m13499a(context).m13513a(new C5095e(3, this.f14434j.m10513o()), iM14640a, iM14640a, new AnonymousClass8());
                    return;
                }
                if (this.f14434j.m10446C() != null) {
                    Bitmap bitmapM10446C = this.f14434j.m10446C();
                    ViewGroup.LayoutParams layoutParams = this.f14426b.getLayoutParams();
                    int i = layoutParams.height;
                    layoutParams.width = (int) (i * ((bitmapM10446C.getWidth() * 1.0f) / bitmapM10446C.getHeight()));
                    layoutParams.height = i;
                    this.f14426b.setLayoutParams(layoutParams);
                    this.f14426b.setScaleType(ImageView.ScaleType.FIT_XY);
                    this.f14426b.setImageBitmap(bitmapM10446C);
                    this.f14426b.setImageBitmap(this.f14434j.m10446C());
                    this.f14426b.setVisibility(0);
                    return;
                }
                if (this.f14434j.mo10451E()) {
                    this.f14426b.setVisibility(4);
                    return;
                }
                return;
            }
            return;
        }
        if (view2.getParent() != null && (view2.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view2.getParent()).removeView(view2);
        }
        this.f14437m.removeAllViews();
        this.f14437m.addView(view2);
        view2.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass9(view2));
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.e.a$7, reason: invalid class name */
    public class AnonymousClass7 implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }

        public AnonymousClass7() {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.e.a$8, reason: invalid class name */
    public class AnonymousClass8 implements C5089b.a {
        @Override // com.anythink.core.common.res.C5089b.a
        public final void onFail(String str, String str2) {
        }

        public AnonymousClass8() {
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, C4787a.this.f14434j.m10513o())) {
                C4787a.this.f14426b.setScaleType(ImageView.ScaleType.FIT_CENTER);
                C4787a.this.f14426b.setImageBitmap(bitmap);
                C4787a.this.f14426b.setVisibility(0);
                C4787a.this.f14426b.post(new Runnable() { // from class: com.anythink.core.common.inner.ui.e.a.8.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C4787a.this.f14435k != null && C4787a.this.f14434j.mo10451E() && C4787a.this.f14435k.f13651j == 28) {
                            C4787a.this.f14426b.setBackgroundColor(Color.parseColor("#66999999"));
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m11218d(View view) {
        if (this.f14437m == null || view == null || view.getVisibility() != 0) {
            return false;
        }
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        this.f14437m.removeAllViews();
        this.f14437m.addView(view);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass9(view));
        return true;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.e.a$9, reason: invalid class name */
    public class AnonymousClass9 implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f14448a;

        public AnonymousClass9(View view) {
            this.f14448a = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            this.f14448a.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            int height = this.f14448a.getHeight();
            int width = this.f14448a.getWidth();
            int iM14640a = C5202p.m14640a(this.f14448a.getContext(), 8.0f);
            ViewGroup.LayoutParams layoutParams = this.f14448a.getLayoutParams();
            layoutParams.height = iM14640a;
            if (width <= 0 || height <= 0) {
                layoutParams.width = iM14640a;
            } else {
                layoutParams.width = (iM14640a * width) / height;
            }
            this.f14448a.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11213a() {
        ImageView imageView = this.f14426b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.f14425a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11215a(BaseAd baseAd, C4471b c4471b) {
        m11220a(baseAd, c4471b, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m11220a(BaseAd baseAd, C4471b c4471b, boolean z) {
        C4682x c4682x = this.f14435k;
        if (c4682x == null || baseAd == null || c4471b == null || this.f14425a == null || c4682x.f13651j != 34) {
            return;
        }
        String domain = baseAd.getDomain();
        String warning = baseAd.getWarning();
        String adFrom = baseAd.getAdFrom();
        if (TextUtils.isEmpty(domain) && TextUtils.isEmpty(warning) && TextUtils.isEmpty(adFrom)) {
            return;
        }
        this.f14425a.setVisibility(0);
        if (z && this.f14428d != null && !TextUtils.isEmpty(adFrom)) {
            m11214a(this.f14428d, adFrom);
            c4471b.m7464f(this.f14428d);
        }
        if (this.f14430f != null && !TextUtils.isEmpty(domain)) {
            m11214a(this.f14430f, domain);
            c4471b.m7466g(this.f14430f);
        }
        if (this.f14431g == null || TextUtils.isEmpty(warning)) {
            return;
        }
        m11214a(this.f14431g, warning);
        c4471b.m7468h(this.f14431g);
    }

    /* JADX INFO: renamed from: a */
    private static void m11214a(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }
}
