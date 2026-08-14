package com.smartdigimkt.p1372n2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.basead.p1406ui.RoundCornerRelativeLayout;

/* JADX INFO: renamed from: com.smartdigimkt.n2.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18330l {

    /* JADX INFO: renamed from: a */
    public ViewGroup f67928a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18074c f67929b;

    /* JADX INFO: renamed from: c */
    public final C18016a f67930c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18075d f67931d;

    /* JADX INFO: renamed from: e */
    public ImageView f67932e;

    /* JADX INFO: renamed from: f */
    public TextView f67933f;

    /* JADX INFO: renamed from: g */
    public TextView f67934g;

    /* JADX INFO: renamed from: h */
    public TextView f67935h;

    /* JADX INFO: renamed from: i */
    public TextView f67936i;

    /* JADX INFO: renamed from: j */
    public TextView f67937j;

    /* JADX INFO: renamed from: k */
    public TextView f67938k;

    /* JADX INFO: renamed from: l */
    public RoundCornerRelativeLayout f67939l;

    /* JADX INFO: renamed from: m */
    public ImageView f67940m;

    public C18330l(AbstractC18074c abstractC18074c, C18016a c18016a) {
        this.f67929b = abstractC18074c;
        this.f67930c = c18016a;
        if (abstractC18074c != null) {
            this.f67931d = c18016a.f66605r;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77342a(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        Context context2 = view.getContext();
        this.f67932e = (ImageView) view.findViewById(AbstractC19247k.m78322a(context2, "myoffer_ad_logo", "id"));
        this.f67939l = (RoundCornerRelativeLayout) view.findViewById(AbstractC19247k.m78322a(context2, "myoffer_banner_ad_logo_container", "id"));
        this.f67940m = (ImageView) view.findViewById(AbstractC19247k.m78322a(context2, "myoffer_banner_self_ad_logo_label", "id"));
        if (this.f67932e == null) {
            this.f67932e = (ImageView) view.findViewById(AbstractC19247k.m78322a(context2, "myoffer_banner_self_ad_logo", "id"));
        }
        ImageView imageView = this.f67932e;
        if (imageView != null) {
            imageView.setVisibility(0);
            this.f67932e.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f67932e.setOnClickListener(new ViewOnClickListenerC18325g());
            this.f67932e.setImageResource(AbstractC19247k.m78322a(context2, "myoffer_ad_logo_default", "drawable"));
            if (SDMSDK.getInstance().isUseLocalLogo() || TextUtils.isEmpty(this.f67929b.f66775g)) {
                this.f67929b.getClass();
                this.f67929b.getClass();
            } else {
                int iM78321a = AbstractC19247k.m78321a(context2, 100.0f);
                C18478m.m77456a(context2).m77460a(new C18480o(3, this.f67929b.f66775g), iM78321a, iM78321a, new C18327i(this));
            }
        }
        if (this.f67939l != null) {
            AbstractC18074c abstractC18074c = this.f67929b;
            if (abstractC18074c == null || TextUtils.isEmpty(abstractC18074c.f66758T) || this.f67940m == null) {
                this.f67939l.setRadius(0);
            } else {
                this.f67939l.setRadius(2);
                this.f67940m.setVisibility(0);
                this.f67932e.setClickable(false);
                this.f67939l.setOnClickListener(new ViewOnClickListenerC18329k(this, context2));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(AbstractC19247k.m78322a(context, "myoffer_four_element_container", "id"));
        this.f67928a = viewGroup;
        if (viewGroup == null) {
            return;
        }
        this.f67933f = (TextView) viewGroup.findViewById(AbstractC19247k.m78322a(context, "myoffer_publisher_name", "id"));
        this.f67935h = (TextView) this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_privacy_agreement", "id"));
        this.f67936i = (TextView) this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_permission_manage", "id"));
        this.f67934g = (TextView) this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_version_name", "id"));
        this.f67937j = (TextView) this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_function_manage", "id"));
        this.f67938k = (TextView) this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_disclaimer", "id"));
        View viewFindViewById = view.findViewById(AbstractC19247k.m78322a(context, "myoffer_four_element_container_bg", "id"));
        View viewFindViewById2 = this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_center_line1", "id"));
        if (viewFindViewById2 == null) {
            viewFindViewById2 = this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_banner_center_line", "id"));
        }
        View viewFindViewById3 = this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_center_line2", "id"));
        if (viewFindViewById3 == null) {
            viewFindViewById3 = this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_banner_center_line2", "id"));
        }
        View viewFindViewById4 = this.f67928a.findViewById(AbstractC19247k.m78322a(context, "myoffer_center_line3", "id"));
        if (this.f67929b.m77081f()) {
            this.f67928a.setVisibility(0);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            TextView textView = this.f67933f;
            if (textView != null) {
                textView.setVisibility(0);
                this.f67933f.setText(this.f67929b.f66786r);
                this.f67933f.setOnClickListener(new ViewOnClickListenerC18319a());
            }
            TextView textView2 = this.f67934g;
            if (textView2 != null) {
                textView2.setVisibility(0);
                this.f67934g.setText(context.getResources().getString(AbstractC19247k.m78322a(context, "myoffer_panel_version", "string"), this.f67929b.f66787s));
                this.f67934g.setOnClickListener(new ViewOnClickListenerC18320b());
            }
            if (this.f67935h != null) {
                if (TextUtils.isEmpty(this.f67929b.f66788t)) {
                    this.f67935h.setVisibility(8);
                } else {
                    this.f67935h.setVisibility(0);
                    this.f67935h.setOnClickListener(new ViewOnClickListenerC18321c(this));
                }
            }
            if (this.f67936i != null) {
                if (TextUtils.isEmpty(this.f67929b.f66789u)) {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    this.f67936i.setVisibility(8);
                } else {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                    this.f67936i.setVisibility(0);
                    this.f67936i.setOnClickListener(new ViewOnClickListenerC18322d(this));
                }
            }
            if (this.f67937j != null) {
                if (TextUtils.isEmpty(this.f67929b.f66790v)) {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                    this.f67937j.setVisibility(8);
                } else {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(0);
                    }
                    this.f67937j.setVisibility(0);
                    this.f67937j.setOnClickListener(new ViewOnClickListenerC18323e(this));
                }
            }
        } else {
            if (this.f67928a != null && !TextUtils.equals(String.valueOf(this.f67931d.f66871a), "2")) {
                this.f67928a.setVisibility(8);
            }
            TextView textView3 = this.f67934g;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.f67933f;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.f67935h;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.f67936i;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = this.f67937j;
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
        if (this.f67938k != null) {
            ViewGroup viewGroup2 = this.f67928a;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            this.f67938k.setVisibility(0);
            if (viewFindViewById4 != null && this.f67929b.m77081f()) {
                viewFindViewById4.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.f67930c.f66605r.f66850S0)) {
                return;
            }
            this.f67938k.setOnClickListener(new ViewOnClickListenerC18324f(this));
        }
    }
}
