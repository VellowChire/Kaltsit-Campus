package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1310d2.C17688p;
import com.smartdigimkt.p1310d2.C17690q;
import com.smartdigimkt.p1310d2.C17692r;
import com.smartdigimkt.p1310d2.InterfaceC17700v;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17694s;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17696t;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17698u;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class GTCV2InnerCountDownView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public C17692r f69692a;

    /* JADX INFO: renamed from: b */
    public TextView f69693b;

    /* JADX INFO: renamed from: c */
    public TextView f69694c;

    /* JADX INFO: renamed from: d */
    public TextView f69695d;

    /* JADX INFO: renamed from: e */
    public ImageView f69696e;

    /* JADX INFO: renamed from: f */
    public ImageView f69697f;

    /* JADX INFO: renamed from: g */
    public ImageView f69698g;

    public GTCV2InnerCountDownView(Context context) {
        super(context);
        m77824a();
    }

    /* JADX INFO: renamed from: a */
    public final void m77824a() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_inner_count_down_view", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69696e = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_close_iv", "id"));
        this.f69697f = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_gift_icon", "id"));
        this.f69698g = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_ribbon", "id"));
        this.f69693b = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_ct_min", "id"));
        this.f69694c = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_ct_sec", "id"));
        this.f69695d = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_ct_cta", "id"));
        String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10993g);
        if (!TextUtils.isEmpty(strM77413b)) {
            AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C17688p(this));
        }
        String strM77413b2 = C18444d.m77410a().m77413b(C4522b.d.f10994h);
        if (TextUtils.isEmpty(strM77413b2)) {
            return;
        }
        AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b2), -1, -1, new C17690q(this));
    }

    public void initSetting(InterfaceC17700v interfaceC17700v) {
        C17692r c17692r = new C17692r(this, interfaceC17700v);
        this.f69692a = c17692r;
        c17692r.m78046a(c17692r.f70382e, c17692r.f70379b);
        setOnClickListener(new ViewOnClickListenerC17694s());
        this.f69695d.setOnClickListener(new ViewOnClickListenerC17696t(interfaceC17700v));
        this.f69696e.setOnClickListener(new ViewOnClickListenerC17698u(interfaceC17700v));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    public final void onPause() {
        C17692r c17692r = this.f69692a;
        if (c17692r == null || c17692r.f70380c) {
            return;
        }
        try {
            c17692r.f70378a.cancel();
        } catch (Throwable unused) {
        }
        c17692r.f70380c = true;
    }

    public final void onResume() {
        C17692r c17692r = this.f69692a;
        if (c17692r == null || (!c17692r.f70380c)) {
            return;
        }
        c17692r.m78046a(c17692r.f70382e, c17692r.f70379b);
    }

    public final void release() {
        C17692r c17692r = this.f69692a;
        if (c17692r != null) {
            c17692r.m78047b();
        }
    }

    public GTCV2InnerCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m77824a();
    }

    public GTCV2InnerCountDownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m77824a();
    }
}
