package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.inner.p136ui.BaseEndCardView;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p201ui.component.RoundImageView;
import com.anythink.core.common.p202v.C5193g;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;

/* JADX INFO: loaded from: classes2.dex */
public class EndCardView extends BaseEndCardView {

    /* JADX INFO: renamed from: e */
    private int f14249e;

    /* JADX INFO: renamed from: f */
    private int f14250f;

    /* JADX INFO: renamed from: g */
    private ImageView f14251g;

    /* JADX INFO: renamed from: h */
    private ImageView f14252h;

    /* JADX INFO: renamed from: i */
    private TextView f14253i;

    /* JADX INFO: renamed from: j */
    private Bitmap f14254j;

    /* JADX INFO: renamed from: k */
    private final View.OnClickListener f14255k;

    @Override // com.anythink.core.common.inner.p136ui.BaseEndCardView
    /* JADX INFO: renamed from: a */
    public final void mo11053a() {
    }

    public EndCardView(Context context, AbstractC4681w abstractC4681w, C4682x c4682x) {
        super(context, abstractC4681w, c4682x);
        this.f14255k = new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.EndCardView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC4683y abstractC4683y = EndCardView.this.f14099d;
                if (abstractC4683y != null) {
                    if (abstractC4683y.m10793q() == 0) {
                        TextView unused = EndCardView.this.f14253i;
                    } else {
                        if (EndCardView.this.f14253i == null || view != EndCardView.this.f14253i) {
                            return;
                        }
                        EndCardView.this.f14253i.getVisibility();
                    }
                }
            }
        };
    }

    public void setSize(int i, int i2) {
        this.f14249e = i;
        this.f14250f = i2;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.EndCardView$2 */
    public class C47642 implements C5089b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4681w f14257a;

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onFail(String str, String str2) {
        }

        public C47642(AbstractC4681w abstractC4681w) {
            this.f14257a = abstractC4681w;
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, this.f14257a.m10510n())) {
                EndCardView.this.f14251g.setImageBitmap(bitmap);
                C5193g.m14461a(EndCardView.this.getContext(), bitmap, new C5193g.a() { // from class: com.anythink.core.common.inner.ui.EndCardView.2.1
                    @Override // com.anythink.core.common.p202v.C5193g.a
                    /* JADX INFO: renamed from: a */
                    public final void mo11030a() {
                    }

                    @Override // com.anythink.core.common.p202v.C5193g.a
                    /* JADX INFO: renamed from: a */
                    public final void mo11031a(Bitmap bitmap2) {
                        EndCardView.this.f14254j = bitmap2;
                        EndCardView.this.setBackgroundDrawable(new BitmapDrawable(EndCardView.this.f14254j));
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11140a(AbstractC4681w abstractC4681w) {
        try {
            C5089b.m13499a(getContext()).m13513a(new C5095e(1, abstractC4681w.m10510n()), this.f14249e, this.f14250f, new C47642(abstractC4681w));
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
    }

    public void init(boolean z, boolean z2, BaseEndCardView.InterfaceC4734a interfaceC4734a) {
        setId(C5202p.m14641a(getContext(), "myoffer_end_card_id", "id"));
        this.mListener = interfaceC4734a;
        this.f14251g = new RoundImageView(getContext());
        addView(this.f14251g, new RelativeLayout.LayoutParams(-1, -1));
        if (z) {
            AbstractC4681w abstractC4681w = this.f14097b;
            this.f14252h = new RoundImageView(getContext());
            int iM14640a = C5202p.m14640a(getContext(), 12.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, iM14640a);
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            addView(this.f14252h, layoutParams);
            String strM10513o = abstractC4681w.m10513o();
            if (!TextUtils.isEmpty(strM10513o)) {
                ViewGroup.LayoutParams layoutParams2 = this.f14252h.getLayoutParams();
                C5089b.m13499a(getContext()).m13513a(new C5095e(1, strM10513o), layoutParams2.width, layoutParams2.height, new C47653(strM10513o, iM14640a));
            }
        }
        if (z2) {
            ScanningAnimButton scanningAnimButton = new ScanningAnimButton(getContext());
            this.f14253i = scanningAnimButton;
            scanningAnimButton.setText(C5202p.m14641a(getContext(), "myoffer_cta_learn_more", "string"));
            this.f14253i.setTextColor(Color.parseColor("#ffffffff"));
            this.f14253i.setTextSize(14.0f);
            this.f14253i.setGravity(17);
            this.f14253i.setBackgroundResource(C5202p.m14641a(getContext(), "myoffer_splash_bg_rectangle_btn_cta_asseblem", "drawable"));
            if (!this.f14097b.mo10451E()) {
                this.f14253i.setOnClickListener(this.f14255k);
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, C5202p.m14640a(getContext(), 48.0f));
            layoutParams3.addRule(12);
            layoutParams3.bottomMargin = C5202p.m14640a(getContext(), 96.0f);
            layoutParams3.leftMargin = C5202p.m14640a(getContext(), 24.0f);
            layoutParams3.rightMargin = C5202p.m14640a(getContext(), 24.0f);
            addView(this.f14253i, layoutParams3);
        }
        if (this.f14097b.mo10451E()) {
            return;
        }
        setOnClickListener(this.f14255k);
    }

    /* JADX INFO: renamed from: b */
    private void m11142b(AbstractC4681w abstractC4681w) {
        this.f14252h = new RoundImageView(getContext());
        int iM14640a = C5202p.m14640a(getContext(), 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, iM14640a);
        layoutParams.addRule(11);
        layoutParams.addRule(12);
        addView(this.f14252h, layoutParams);
        String strM10513o = abstractC4681w.m10513o();
        if (TextUtils.isEmpty(strM10513o)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.f14252h.getLayoutParams();
        C5089b.m13499a(getContext()).m13513a(new C5095e(1, strM10513o), layoutParams2.width, layoutParams2.height, new C47653(strM10513o, iM14640a));
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.EndCardView$3 */
    public class C47653 implements C5089b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f14260a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f14261b;

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onFail(String str, String str2) {
        }

        public C47653(String str, int i) {
            this.f14260a = str;
            this.f14261b = i;
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, this.f14260a)) {
                int i = this.f14261b;
                ViewGroup.LayoutParams layoutParams = EndCardView.this.f14252h.getLayoutParams();
                layoutParams.width = (int) (i * ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()));
                layoutParams.height = i;
                EndCardView.this.f14252h.setLayoutParams(layoutParams);
                EndCardView.this.f14252h.setScaleType(ImageView.ScaleType.FIT_XY);
                EndCardView.this.f14252h.setImageBitmap(bitmap);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11144c() {
        ScanningAnimButton scanningAnimButton = new ScanningAnimButton(getContext());
        this.f14253i = scanningAnimButton;
        scanningAnimButton.setText(C5202p.m14641a(getContext(), "myoffer_cta_learn_more", "string"));
        this.f14253i.setTextColor(Color.parseColor("#ffffffff"));
        this.f14253i.setTextSize(14.0f);
        this.f14253i.setGravity(17);
        this.f14253i.setBackgroundResource(C5202p.m14641a(getContext(), "myoffer_splash_bg_rectangle_btn_cta_asseblem", "drawable"));
        if (!this.f14097b.mo10451E()) {
            this.f14253i.setOnClickListener(this.f14255k);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C5202p.m14640a(getContext(), 48.0f));
        layoutParams.addRule(12);
        layoutParams.bottomMargin = C5202p.m14640a(getContext(), 96.0f);
        layoutParams.leftMargin = C5202p.m14640a(getContext(), 24.0f);
        layoutParams.rightMargin = C5202p.m14640a(getContext(), 24.0f);
        addView(this.f14253i, layoutParams);
    }

    public void load() {
        AbstractC4681w abstractC4681w = this.f14097b;
        try {
            C5089b.m13499a(getContext()).m13513a(new C5095e(1, abstractC4681w.m10510n()), this.f14249e, this.f14250f, new C47642(abstractC4681w));
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public View getLearnMoreButton() {
        return this.f14253i;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseEndCardView
    /* JADX INFO: renamed from: b */
    public final Drawable mo11054b() {
        Bitmap bitmap = this.f14254j;
        if (bitmap != null && !bitmap.isRecycled()) {
            return new BitmapDrawable(this.f14254j);
        }
        return super.mo11054b();
    }
}
