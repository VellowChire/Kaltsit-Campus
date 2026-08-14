package com.smartdigimkt.sdk.basead.p1406ui;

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
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18655k2;
import com.smartdigimkt.p1396r1.C18663l2;
import com.smartdigimkt.p1396r1.InterfaceC18597d0;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18639i2;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: loaded from: classes6.dex */
public class EndCardView extends BaseEndCardView {

    /* JADX INFO: renamed from: e */
    public int f69216e;

    /* JADX INFO: renamed from: f */
    public int f69217f;

    /* JADX INFO: renamed from: g */
    public RoundImageView f69218g;

    /* JADX INFO: renamed from: h */
    public RoundImageView f69219h;

    /* JADX INFO: renamed from: i */
    public ScanningAnimButton f69220i;

    /* JADX INFO: renamed from: j */
    public Bitmap f69221j;

    /* JADX INFO: renamed from: k */
    public final ViewOnClickListenerC18639i2 f69222k;

    public EndCardView(Context context, AbstractC18074c abstractC18074c, C18016a c18016a) {
        super(context, abstractC18074c, c18016a);
        this.f69222k = new ViewOnClickListenerC18639i2(this);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseEndCardView
    /* JADX INFO: renamed from: a */
    public final void mo77740a() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseEndCardView
    public Drawable getBgDrawable() {
        Bitmap bitmap = this.f69221j;
        return (bitmap == null || bitmap.isRecycled()) ? super.getBgDrawable() : new BitmapDrawable(this.f69221j);
    }

    public View getLearnMoreButton() {
        return this.f69220i;
    }

    public void init(boolean z, boolean z2, InterfaceC18597d0 interfaceC18597d0) {
        setId(AbstractC19247k.m78322a(getContext(), "myoffer_end_card_id", "id"));
        this.mListener = interfaceC18597d0;
        this.f69218g = new RoundImageView(getContext());
        addView(this.f69218g, new RelativeLayout.LayoutParams(-1, -1));
        if (z) {
            AbstractC18074c abstractC18074c = this.f69068a;
            this.f69219h = new RoundImageView(getContext());
            int iM78321a = AbstractC19247k.m78321a(getContext(), 12.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, iM78321a);
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            addView(this.f69219h, layoutParams);
            this.f69219h.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f69219h.setImageResource(AbstractC19247k.m78322a(getContext(), "myoffer_ad_logo_default", "drawable"));
            String str = SDMSDK.getInstance().isUseLocalLogo() ? "" : abstractC18074c.f66775g;
            if (!TextUtils.isEmpty(str)) {
                ViewGroup.LayoutParams layoutParams2 = this.f69219h.getLayoutParams();
                C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), layoutParams2.width, layoutParams2.height, new C18663l2(this, str, iM78321a));
            }
        }
        if (z2) {
            ScanningAnimButton scanningAnimButton = new ScanningAnimButton(getContext());
            this.f69220i = scanningAnimButton;
            scanningAnimButton.setText(AbstractC19247k.m78322a(getContext(), "myoffer_cta_learn_more", "string"));
            this.f69220i.setTextColor(Color.parseColor("#ffffffff"));
            this.f69220i.setTextSize(14.0f);
            this.f69220i.setGravity(17);
            this.f69220i.setBackgroundResource(AbstractC19247k.m78322a(getContext(), "myoffer_splash_bg_rectangle_btn_cta_asseblem", "drawable"));
            this.f69068a.getClass();
            this.f69220i.setOnClickListener(this.f69222k);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, AbstractC19247k.m78321a(getContext(), 48.0f));
            layoutParams3.addRule(12);
            layoutParams3.bottomMargin = AbstractC19247k.m78321a(getContext(), 96.0f);
            layoutParams3.leftMargin = AbstractC19247k.m78321a(getContext(), 24.0f);
            layoutParams3.rightMargin = AbstractC19247k.m78321a(getContext(), 24.0f);
            addView(this.f69220i, layoutParams3);
        }
        this.f69068a.getClass();
        setOnClickListener(this.f69222k);
    }

    public void load() {
        AbstractC18074c abstractC18074c = this.f69068a;
        try {
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, abstractC18074c.f66774f), this.f69216e, this.f69217f, new C18655k2(this, abstractC18074c));
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setSize(int i, int i2) {
        this.f69216e = i;
        this.f69217f = i2;
    }
}
