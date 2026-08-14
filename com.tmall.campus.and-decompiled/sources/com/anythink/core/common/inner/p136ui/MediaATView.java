package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.inner.p123a.C4688a;
import com.anythink.core.common.inner.p136ui.BaseMediaATView;
import com.anythink.core.common.inner.p136ui.p142e.C4787a;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p201ui.component.RoundImageView;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5193g;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MediaATView extends BaseMediaATView {
    public static final String TAG = "anythink_" + MediaATView.class.getSimpleName();

    /* JADX INFO: renamed from: j */
    protected TextView f14268j;

    /* JADX INFO: renamed from: k */
    protected TextView f14269k;

    /* JADX INFO: renamed from: l */
    protected ImageView f14270l;

    /* JADX INFO: renamed from: m */
    protected ImageView f14271m;

    /* JADX INFO: renamed from: n */
    protected RoundImageView f14272n;

    /* JADX INFO: renamed from: o */
    protected TextView f14273o;

    /* JADX INFO: renamed from: p */
    protected ImageView f14274p;

    /* JADX INFO: renamed from: q */
    RelativeLayout f14275q;

    /* JADX INFO: renamed from: d */
    private static void m11153d() {
    }

    public MediaATView(Context context, AbstractC4681w abstractC4681w, C4682x c4682x, boolean z, BaseMediaATView.InterfaceC4737a interfaceC4737a) {
        super(context, abstractC4681w, c4682x, z, interfaceC4737a);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseMediaATView
    public void init(int i, int i2, int i3) {
        String str;
        FrameLayout frameLayout;
        TextView textView;
        AbstractC4681w abstractC4681w;
        View viewFindViewById;
        super.init(i, i2, i3);
        int i4 = this.f14108h;
        if (i4 == 1) {
            str = "myoffer_template_left_image";
        } else if (i4 == 2) {
            str = "myoffer_template_left_text";
        } else if (i4 == 3) {
            str = "myoffer_template_top_image";
        } else if (i4 == 4) {
            str = "myoffer_template_top_text";
        } else if (i4 == 5) {
            str = "myoffer_template_text_float";
        } else {
            str = "myoffer_media_ad_view";
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), str, DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null, false);
        FrameLayout frameLayout2 = this.f14106f;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
            this.f14106f.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        }
        this.f14268j = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_title", "id"));
        this.f14269k = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_media_ad_cta", "id"));
        this.f14270l = (ImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_media_ad_bg_blur", "id"));
        this.f14271m = (ImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_media_ad_main_image", "id"));
        this.f14274p = (ImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_ad_logo", "id"));
        this.f14272n = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_media_ad_icon", "id"));
        this.f14273o = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_desc", "id"));
        this.f14275q = (RelativeLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_media_ad_container", "id"));
        String strM10501k = this.f14101a.m10501k();
        if (!TextUtils.isEmpty(strM10501k)) {
            this.f14268j.setText(strM10501k);
        } else {
            this.f14268j.setVisibility(8);
        }
        String strM10516p = this.f14101a.m10516p();
        if (!TextUtils.isEmpty(strM10516p)) {
            this.f14269k.setText(strM10516p);
        } else {
            this.f14269k.setText(C5202p.m14641a(getContext(), "myoffer_cta_learn_more", "string"));
        }
        String strM10504l = this.f14101a.m10504l();
        if (!TextUtils.isEmpty(strM10504l)) {
            this.f14273o.setText(strM10504l);
        } else {
            this.f14273o.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f14101a.m10507m())) {
            this.f14272n.setRadiusInDip(6);
            this.f14272n.setNeedRadiu(true);
            ViewGroup.LayoutParams layoutParams = this.f14272n.getLayoutParams();
            C5089b.m13499a(getContext()).m13513a(new C5095e(1, this.f14101a.m10507m()), layoutParams.width, layoutParams.height, new C5089b.a() { // from class: com.anythink.core.common.inner.ui.MediaATView.1
                @Override // com.anythink.core.common.res.C5089b.a
                public final void onFail(String str2, String str3) {
                }

                @Override // com.anythink.core.common.res.C5089b.a
                public final void onSuccess(String str2, Bitmap bitmap) {
                    if (TextUtils.equals(MediaATView.this.f14101a.m10507m(), str2)) {
                        MediaATView.this.f14272n.setImageBitmap(bitmap);
                    }
                }
            });
        } else {
            this.f14272n.setVisibility(8);
        }
        C4787a c4787a = new C4787a(this.f14101a, this.f14103c);
        this.f14109i = c4787a;
        c4787a.m11221b(this);
        if (!C4688a.m10857a(this.f14101a) && (viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_media_ad_main_image_container", "id"))) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams2).bottomMargin = C5202p.m14640a(getContext(), 84.0f);
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        mo11154a(i, i2);
        if ((this.f14269k instanceof ScanningAnimButton) && (abstractC4681w = this.f14101a) != null && abstractC4681w.m10490g() != null) {
            ((ScanningAnimButton) this.f14269k).startAnimation(this.f14101a.m10490g().m10638D());
        }
        if (mo11155a()) {
            int i5 = this.f14108h;
            if (i5 == 3 || i5 == 4 || i5 == 5) {
                ViewGroup viewGroup = (ViewGroup) findViewById(C5202p.m14641a(getContext(), "myoffer_title_desc", "id"));
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                    if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams3).leftMargin = getResources().getDimensionPixelSize(C5202p.m14641a(getContext(), "myoffer_template_margin_white", "dimen"));
                        viewGroup.setLayoutParams(layoutParams3);
                    }
                }
            } else if ((i5 == 1 || i5 == 2) && (textView = this.f14268j) != null) {
                ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
                if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams4).leftMargin = 0;
                    this.f14268j.setLayoutParams(layoutParams4);
                }
            }
        }
        if (TextUtils.isEmpty(this.f14101a.m10501k()) && this.f14108h == 6) {
            ViewGroup.LayoutParams layoutParams5 = this.f14273o.getLayoutParams();
            if (layoutParams5 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams5).topMargin = 0;
                this.f14273o.setLayoutParams(layoutParams5);
            }
        }
        if (TextUtils.isEmpty(this.f14101a.m10504l())) {
            int i6 = this.f14108h;
            if (i6 == 2 || i6 == 1) {
                ViewGroup.LayoutParams layoutParams6 = this.f14269k.getLayoutParams();
                if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                    layoutParams7.addRule(13);
                    layoutParams7.removeRule(12);
                }
            }
            if (this.f14108h != 5 || (frameLayout = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_template_bg_desc", "id"))) == null) {
                return;
            }
            frameLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m11150b() {
        int i = this.f14108h;
        if (i == 1) {
            return "myoffer_template_left_image";
        }
        if (i == 2) {
            return "myoffer_template_left_text";
        }
        if (i == 3) {
            return "myoffer_template_top_image";
        }
        if (i == 4) {
            return "myoffer_template_top_text";
        }
        if (i == 5) {
            return "myoffer_template_text_float";
        }
        return "myoffer_media_ad_view";
    }

    /* JADX INFO: renamed from: c */
    private void m11152c() {
        FrameLayout frameLayout;
        TextView textView;
        if (mo11155a()) {
            int i = this.f14108h;
            if (i == 3 || i == 4 || i == 5) {
                ViewGroup viewGroup = (ViewGroup) findViewById(C5202p.m14641a(getContext(), "myoffer_title_desc", "id"));
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams).leftMargin = getResources().getDimensionPixelSize(C5202p.m14641a(getContext(), "myoffer_template_margin_white", "dimen"));
                        viewGroup.setLayoutParams(layoutParams);
                    }
                }
            } else if ((i == 1 || i == 2) && (textView = this.f14268j) != null) {
                ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams2).leftMargin = 0;
                    this.f14268j.setLayoutParams(layoutParams2);
                }
            }
        }
        if (TextUtils.isEmpty(this.f14101a.m10501k()) && this.f14108h == 6) {
            ViewGroup.LayoutParams layoutParams3 = this.f14273o.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams3).topMargin = 0;
                this.f14273o.setLayoutParams(layoutParams3);
            }
        }
        if (TextUtils.isEmpty(this.f14101a.m10504l())) {
            int i2 = this.f14108h;
            if (i2 == 2 || i2 == 1) {
                ViewGroup.LayoutParams layoutParams4 = this.f14269k.getLayoutParams();
                if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams4;
                    layoutParams5.addRule(13);
                    layoutParams5.removeRule(12);
                }
            }
            if (this.f14108h != 5 || (frameLayout = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_template_bg_desc", "id"))) == null) {
                return;
            }
            frameLayout.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo11155a() {
        return TextUtils.isEmpty(this.f14101a.m10507m());
    }

    /* JADX INFO: renamed from: b */
    private void m11151b(int i, int i2) {
        this.f14271m.setScaleType(ImageView.ScaleType.FIT_CENTER);
        C5089b.m13499a(getContext()).m13513a(new C5095e(1, this.f14101a.m10510n()), i, i2, new C47672());
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.MediaATView$2 */
    public class C47672 implements C5089b.a {
        public C47672() {
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onSuccess(String str, final Bitmap bitmap) {
            if (TextUtils.equals(MediaATView.this.f14101a.m10510n(), str)) {
                MediaATView.this.f14271m.setVisibility(0);
                MediaATView.this.f14271m.setImageBitmap(bitmap);
                MediaATView.this.post(new Runnable() { // from class: com.anythink.core.common.inner.ui.MediaATView.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        int width = MediaATView.this.getWidth();
                        int height = MediaATView.this.getHeight();
                        if (width <= 0 || height <= 0) {
                            return;
                        }
                        int[] iArrM14366a = C5180ak.m14366a(width, height, bitmap.getWidth() / bitmap.getHeight());
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) MediaATView.this.f14271m.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = iArrM14366a[0];
                            layoutParams.height = iArrM14366a[1];
                            layoutParams.addRule(13);
                            MediaATView.this.f14271m.setLayoutParams(layoutParams);
                        }
                    }
                });
                C5193g.m14461a(MediaATView.this.getContext(), bitmap, new C5193g.a() { // from class: com.anythink.core.common.inner.ui.MediaATView.2.2
                    @Override // com.anythink.core.common.p202v.C5193g.a
                    /* JADX INFO: renamed from: a */
                    public final void mo11030a() {
                    }

                    @Override // com.anythink.core.common.p202v.C5193g.a
                    /* JADX INFO: renamed from: a */
                    public final void mo11031a(Bitmap bitmap2) {
                        MediaATView.this.f14270l.setVisibility(0);
                        MediaATView.this.f14270l.setScaleType(ImageView.ScaleType.FIT_XY);
                        MediaATView.this.f14270l.setImageBitmap(bitmap2);
                    }
                });
            }
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onFail(String str, String str2) {
            Log.e(MediaATView.TAG, "load: image load fail:".concat(String.valueOf(str2)));
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseMediaATView
    public List<View> getClickViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f14269k);
        if (this.f14102b.m10793q() == 1) {
            return arrayList;
        }
        arrayList.add(this.f14268j);
        arrayList.add(this.f14271m);
        arrayList.add(this.f14272n);
        arrayList.add(this.f14273o);
        AbstractC4683y abstractC4683y = this.f14102b;
        if (abstractC4683y != null && abstractC4683y.m10793q() == 0) {
            arrayList.add(this.f14270l);
            arrayList.add(this.f14275q);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void mo11154a(int i, int i2) {
        this.f14271m.setScaleType(ImageView.ScaleType.FIT_CENTER);
        C5089b.m13499a(getContext()).m13513a(new C5095e(1, this.f14101a.m10510n()), i, i2, new C47672());
    }
}
