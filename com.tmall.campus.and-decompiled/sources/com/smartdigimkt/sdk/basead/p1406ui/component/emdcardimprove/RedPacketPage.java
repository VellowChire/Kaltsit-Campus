package com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1289a2.C17470d;
import com.smartdigimkt.p1289a2.C17480n;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17475i;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17476j;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17477k;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17478l;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17479m;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1409t1.C18955h;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class RedPacketPage extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public final RelativeLayout f69625a;

    /* JADX INFO: renamed from: b */
    public final RelativeLayout f69626b;

    /* JADX INFO: renamed from: c */
    public final RoundImageView f69627c;

    /* JADX INFO: renamed from: d */
    public final RoundImageView f69628d;

    /* JADX INFO: renamed from: e */
    public final TextView f69629e;

    /* JADX INFO: renamed from: f */
    public final TextView f69630f;

    /* JADX INFO: renamed from: g */
    public final TextView f69631g;

    /* JADX INFO: renamed from: h */
    public final TextView f69632h;

    /* JADX INFO: renamed from: i */
    public final TextView f69633i;

    /* JADX INFO: renamed from: j */
    public final ImageView f69634j;

    /* JADX INFO: renamed from: k */
    public final ImageView f69635k;

    /* JADX INFO: renamed from: l */
    public final ImageView f69636l;

    /* JADX INFO: renamed from: m */
    public final ImageView f69637m;

    /* JADX INFO: renamed from: n */
    public final TextView f69638n;

    /* JADX INFO: renamed from: o */
    public C18955h f69639o;

    /* JADX INFO: renamed from: p */
    public ValueAnimator f69640p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f69641q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f69642r;

    /* JADX INFO: renamed from: s */
    public int f69643s;

    /* JADX INFO: renamed from: t */
    public InterfaceC18331m f69644t;

    public RedPacketPage(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            C18955h c18955h = this.f69639o;
            if (c18955h != null) {
                c18955h.mo77583a();
                return;
            }
            return;
        }
        C18955h c18955h2 = this.f69639o;
        if (c18955h2 != null) {
            c18955h2.pause();
        }
    }

    public void setAdBless(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f69632h.setText(str);
        this.f69633i.setText(str);
    }

    public void setAdIconUrl(String str) {
        if (this.f69627c == null || this.f69628d == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.f69627c.setVisibility(8);
            this.f69628d.setVisibility(8);
        } else {
            ViewGroup.LayoutParams layoutParams = this.f69627c.getLayoutParams();
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), layoutParams.width, layoutParams.height, new C17480n(this, str));
        }
    }

    public void setAdNotice(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            this.f69631g.setText(str);
        } else if (i == 4) {
            this.f69631g.setText(getResources().getString(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_hint_link4_text", "string")));
        }
    }

    public void setAdTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f69629e.setText(str);
        this.f69630f.setText(str);
    }

    public void setCTAText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f69638n.setText(str);
    }

    public void setOpenIconClickClickAction(int i) {
        this.f69643s = i;
    }

    public void setRedPacketClickListener(InterfaceC18331m interfaceC18331m) {
        this.f69644t = interfaceC18331m;
    }

    public void stopAnimation() {
        C18955h c18955h = this.f69639o;
        if (c18955h != null) {
            c18955h.stop();
            this.f69639o = null;
        }
        ValueAnimator valueAnimator = this.f69640p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f69640p = null;
        }
        ValueAnimator valueAnimator2 = this.f69641q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f69641q = null;
        }
    }

    public RedPacketPage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RedPacketPage(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_endcard_improve_red_packet", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_receive_page", "id"));
        this.f69626b = relativeLayout;
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_cover", "id"));
        this.f69625a = relativeLayout2;
        this.f69635k = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_half_topbg", "id"));
        this.f69636l = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_half_bottombg", "id"));
        RoundImageView roundImageView = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_ad_icon", "id"));
        this.f69627c = roundImageView;
        RoundImageView roundImageView2 = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_ad_icon_2", "id"));
        this.f69628d = roundImageView2;
        this.f69629e = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_ad_title", "id"));
        TextView textView = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_ad_title_2", "id"));
        this.f69630f = textView;
        this.f69632h = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_ad_bless", "id"));
        TextView textView2 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_ad_bless_2", "id"));
        this.f69633i = textView2;
        TextView textView3 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_ad_hint_link", "id"));
        this.f69631g = textView3;
        ImageView imageView = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_open_icon", "id"));
        this.f69634j = imageView;
        this.f69637m = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_anim_open_icon", "id"));
        TextView textView4 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_cta", "id"));
        this.f69638n = textView4;
        roundImageView.setRadiusInDip(18);
        roundImageView.setNeedRadiu(true);
        roundImageView2.setRadiusInDip(12);
        roundImageView2.setNeedRadiu(true);
        ArrayList arrayList = new ArrayList();
        this.f69642r = arrayList;
        arrayList.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_frame1", "drawable")));
        arrayList.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_frame2", "drawable")));
        arrayList.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_frame3", "drawable")));
        arrayList.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_frame4", "drawable")));
        arrayList.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_frame5", "drawable")));
        arrayList.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_red_packet_frame6", "drawable")));
        if (imageView != null) {
            C18955h c18955h = this.f69639o;
            if (c18955h != null) {
                c18955h.stop();
            }
            C18955h c18955h2 = new C18955h(imageView);
            this.f69639o = c18955h2;
            c18955h2.f70021e = 0.85f;
            c18955h2.start();
        }
        imageView.setOnClickListener(new ViewOnClickListenerC17475i(this));
        relativeLayout2.setOnClickListener(new ViewOnClickListenerC17476j(this));
        setOnClickListener(new ViewOnClickListenerC17477k(this));
        ViewOnClickListenerC17478l viewOnClickListenerC17478l = new ViewOnClickListenerC17478l(this);
        textView4.setOnClickListener(viewOnClickListenerC17478l);
        textView.setOnClickListener(viewOnClickListenerC17478l);
        roundImageView2.setOnClickListener(viewOnClickListenerC17478l);
        textView2.setOnClickListener(viewOnClickListenerC17478l);
        textView3.setOnClickListener(viewOnClickListenerC17478l);
        relativeLayout.setOnClickListener(new ViewOnClickListenerC17479m(this));
        String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10987a);
        if (TextUtils.isEmpty(strM77413b)) {
            return;
        }
        AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C17470d(this));
    }
}
