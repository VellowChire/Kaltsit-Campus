package com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1342i2.C18060d;
import com.smartdigimkt.p1342i2.C18061e;
import com.smartdigimkt.p1342i2.C18064h;
import com.smartdigimkt.p1342i2.InterfaceC18059c;
import com.smartdigimkt.p1342i2.ViewOnClickListenerC18062f;
import com.smartdigimkt.p1342i2.ViewOnClickListenerC18063g;
import com.smartdigimkt.p1342i2.ViewOnClickListenerC18065i;
import com.smartdigimkt.p1342i2.ViewOnClickListenerC18066j;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.SimpleGuideToClickView;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class CountDownSkipIncentiveTaskView extends BaseIncentiveTaskView {

    /* JADX INFO: renamed from: c */
    public TextView f69810c;

    /* JADX INFO: renamed from: d */
    public TextView f69811d;

    /* JADX INFO: renamed from: e */
    public TextView f69812e;

    /* JADX INFO: renamed from: f */
    public RoundImageView f69813f;

    /* JADX INFO: renamed from: g */
    public ImageView f69814g;

    /* JADX INFO: renamed from: h */
    public C18060d f69815h;

    /* JADX INFO: renamed from: i */
    public boolean f69816i;

    /* JADX INFO: renamed from: j */
    public SimpleGuideToClickView f69817j;

    public CountDownSkipIncentiveTaskView(Context context) {
        super(context);
        this.f69816i = false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView
    /* JADX INFO: renamed from: a */
    public final void mo77841a() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_count_down_skip", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69810c = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_title", "id"));
        this.f69811d = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_desc", "id"));
        this.f69812e = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_cta", "id"));
        this.f69813f = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_icon", "id"));
        this.f69814g = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_close_view", "id"));
        this.f69817j = (SimpleGuideToClickView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_g2c_fingerview", "id"));
    }

    /* JADX INFO: renamed from: b */
    public final void m77842b() {
        TextView textView = this.f69810c;
        if (textView != null) {
            textView.setText(getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_cts_completed", "string")));
        }
        TextView textView2 = this.f69812e;
        if (textView2 != null) {
            textView2.setText(getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_cts_completed_cta", "string")));
            this.f69812e.setOnClickListener(new ViewOnClickListenerC18065i(this));
        }
        ImageView imageView = this.f69814g;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC18066j(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initSetting(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d, long j, InterfaceC18059c interfaceC18059c) {
        TextView textView;
        RoundImageView roundImageView;
        super.initSetting(abstractC18074c, abstractC18075d, j, interfaceC18059c);
        if (j > 0) {
            long j2 = abstractC18075d.f66940x;
            if (j2 <= 0) {
                j2 = 30000;
            }
            if (j >= j2) {
                j = abstractC18075d.f66940x;
                if (j <= 0) {
                    j = 30000;
                }
            }
        }
        long j3 = j - abstractC18075d.f66900j1;
        long j4 = abstractC18075d.f66903k1;
        if (j4 < j3) {
            String str = String.format(getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_cts_hint", "string")), Integer.valueOf((int) Math.ceil(j4 / 1000.0d)));
            TextView textView2 = this.f69810c;
            if (textView2 != null) {
                textView2.setText(str);
            }
            this.f69815h = new C18060d(this, j4);
        } else {
            String string = getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_cts_hint2", "string"));
            TextView textView3 = this.f69810c;
            if (textView3 != null) {
                textView3.setText(string);
            }
        }
        String str2 = abstractC18074c.f66773e;
        if (!TextUtils.isEmpty(str2) && (roundImageView = this.f69813f) != null) {
            roundImageView.setNeedRadiu(true);
            this.f69813f.setRadiusInDip(20);
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, str2), -1, -1, new C18061e(this, str2));
        }
        if (!TextUtils.isEmpty(abstractC18074c.f66769c) && (textView = this.f69811d) != null) {
            textView.setText(abstractC18074c.f66769c);
            this.f69811d.setVisibility(0);
        }
        TextView textView4 = this.f69812e;
        if (textView4 != null) {
            textView4.setOnClickListener(new ViewOnClickListenerC18062f(this));
        }
        ImageView imageView = this.f69814g;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC18063g(this));
        }
        SimpleGuideToClickView simpleGuideToClickView = this.f69817j;
        if (simpleGuideToClickView != null) {
            simpleGuideToClickView.init(AbstractC19247k.m78322a(getContext(), "myoffer_simple_guide_to_click_s", DinamicConstant.DEFAULT_TEMPLATE_TYPE), AbstractC19247k.m78321a(getContext(), 4.0f), AbstractC19247k.m78321a(getContext(), 6.0f), AbstractC19247k.m78321a(getContext(), 8.0f), AbstractC19247k.m78321a(getContext(), 12.0f));
            ImageView imageView2 = (ImageView) this.f69817j.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_guide_to_click_finger", "id"));
            if (imageView2 != null) {
                String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10997k);
                if (TextUtils.isEmpty(strM77413b)) {
                    return;
                }
                AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C18064h(imageView2));
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void onPause() {
        super.onPause();
        this.f69816i = false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void onResume() {
        super.onResume();
        if (this.f69816i) {
            m77842b();
        } else {
            this.f69816i = true;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void release() {
        super.release();
        C18060d c18060d = this.f69815h;
        if (c18060d != null) {
            c18060d.m78047b();
            this.f69815h = null;
        }
    }

    public CountDownSkipIncentiveTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69816i = false;
    }

    public CountDownSkipIncentiveTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69816i = false;
    }
}
