package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18730u2;
import com.smartdigimkt.p1396r1.InterfaceC18737v2;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18723t2;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class FullScreenHeaderPanelView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public View f69233a;

    /* JADX INFO: renamed from: b */
    public TextView f69234b;

    /* JADX INFO: renamed from: c */
    public TextView f69235c;

    /* JADX INFO: renamed from: d */
    public ScanningAnimButton f69236d;

    /* JADX INFO: renamed from: e */
    public RoundImageView f69237e;

    /* JADX INFO: renamed from: f */
    public AbstractC18074c f69238f;

    /* JADX INFO: renamed from: g */
    public C18016a f69239g;

    /* JADX INFO: renamed from: h */
    public AbstractC18075d f69240h;

    /* JADX INFO: renamed from: i */
    public InterfaceC18737v2 f69241i;

    /* JADX INFO: renamed from: j */
    public final ViewOnClickListenerC18723t2 f69242j;

    public FullScreenHeaderPanelView(Context context) {
        super(context);
        this.f69242j = new ViewOnClickListenerC18723t2(this);
        m77786a();
    }

    /* JADX INFO: renamed from: a */
    public final void m77786a() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_full_screen_top_panel", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
        this.f69233a = viewInflate;
        this.f69237e = (RoundImageView) viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_full_screen_top_banner_icon", "id"));
        this.f69236d = (ScanningAnimButton) this.f69233a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_full_screen_top_banner_cta", "id"));
        this.f69234b = (TextView) this.f69233a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_full_screen_top_banner_title", "id"));
        this.f69235c = (TextView) this.f69233a.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_full_screen_top_banner_desc", "id"));
        RoundImageView roundImageView = this.f69237e;
        if (roundImageView != null) {
            roundImageView.setNeedRadiu(true);
            this.f69237e.setRadiusInDip(12);
        }
        ScanningAnimButton scanningAnimButton = this.f69236d;
        if (scanningAnimButton != null) {
            scanningAnimButton.setOnClickListener(this.f69242j);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(AbstractC19247k.m78321a(getContext(), 12.0f));
        setBackground(gradientDrawable);
        setOnClickListener(this.f69242j);
    }

    public void initSetting(AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC18737v2 interfaceC18737v2) {
        this.f69238f = abstractC18074c;
        this.f69239g = c18016a;
        this.f69240h = c18016a.f66605r;
        this.f69241i = interfaceC18737v2;
        String str = abstractC18074c.f66773e;
        if (TextUtils.isEmpty(str)) {
            str = this.f69238f.f66774f;
        }
        if (TextUtils.isEmpty(str)) {
            this.f69237e.setVisibility(8);
        } else {
            this.f69237e.setVisibility(0);
            int iM78321a = AbstractC19247k.m78321a(getContext(), 42.0f);
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), iM78321a, iM78321a, new C18730u2(this, str));
        }
        if (this.f69236d != null) {
            if (TextUtils.isEmpty(this.f69238f.f66776h)) {
                this.f69236d.setText(AbstractC19080z.m77984a(getContext(), this.f69238f));
            } else {
                this.f69236d.setText(this.f69238f.f66776h);
            }
            this.f69236d.startAnimation(this.f69239g.f66605r.f66802C0);
        }
        if (TextUtils.isEmpty(this.f69238f.f66769c)) {
            this.f69234b.setVisibility(8);
        } else {
            this.f69234b.setVisibility(0);
            this.f69234b.setText(this.f69238f.f66769c);
        }
        if (TextUtils.isEmpty(this.f69238f.f66771d)) {
            this.f69235c.setVisibility(8);
        } else {
            this.f69235c.setVisibility(0);
            this.f69235c.setText(this.f69238f.f66771d);
        }
    }

    public FullScreenHeaderPanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69242j = new ViewOnClickListenerC18723t2(this);
        m77786a();
    }

    public FullScreenHeaderPanelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69242j = new ViewOnClickListenerC18723t2(this);
        m77786a();
    }
}
