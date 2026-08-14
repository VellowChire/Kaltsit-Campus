package com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1330g2.C17963m;
import com.smartdigimkt.p1342i2.C18067k;
import com.smartdigimkt.p1342i2.InterfaceC18059c;
import com.smartdigimkt.p1342i2.ViewOnClickListenerC18069m;
import com.smartdigimkt.p1342i2.ViewOnClickListenerC18070n;
import com.smartdigimkt.p1342i2.ViewOnClickListenerC18071o;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class QAIncentiveTaskView extends BaseIncentiveTaskView {

    /* JADX INFO: renamed from: c */
    public TextView f69818c;

    /* JADX INFO: renamed from: d */
    public TextView f69819d;

    /* JADX INFO: renamed from: e */
    public TextView f69820e;

    /* JADX INFO: renamed from: f */
    public TextView f69821f;

    /* JADX INFO: renamed from: g */
    public TextView f69822g;

    /* JADX INFO: renamed from: h */
    public View f69823h;

    /* JADX INFO: renamed from: i */
    public ImageView f69824i;

    /* JADX INFO: renamed from: j */
    public long f69825j;

    public QAIncentiveTaskView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView
    /* JADX INFO: renamed from: a */
    public final void mo77841a() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_qa", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69818c = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_title", "id"));
        this.f69819d = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_subtitle", "id"));
        this.f69820e = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_answer_hint", "id"));
        this.f69821f = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_answer_right", "id"));
        this.f69822g = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_answer_wrong", "id"));
        this.f69823h = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_close_view", "id"));
        ImageView imageView = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_right_hint", "id"));
        this.f69824i = imageView;
        if (imageView != null) {
            String strM77413b = AbstractC19247k.m78330a() ? C18444d.m77410a().m77413b(C4522b.d.f11001o) : C18444d.m77410a().m77413b(C4522b.d.f11000n);
            if (TextUtils.isEmpty(strM77413b)) {
                return;
            }
            AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C18067k(this));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView
    public void initSetting(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d, long j, InterfaceC18059c interfaceC18059c) {
        super.initSetting(abstractC18074c, abstractC18075d, j, interfaceC18059c);
        long j2 = abstractC18075d.f66903k1;
        long j3 = abstractC18075d.f66940x;
        if (j3 <= 0) {
            j3 = 30000;
        }
        long jMin = (j > 0 ? Math.min(j3, j) : j3) - abstractC18075d.f66900j1;
        if (j2 > jMin) {
            j2 = jMin;
        }
        if (j2 == 0) {
            InterfaceC18059c interfaceC18059c2 = this.f69809b;
            if (interfaceC18059c2 != null) {
                ((C17963m) interfaceC18059c2).m76941a();
                return;
            }
            return;
        }
        this.f69825j = (j < j3 ? j3 - j : 0L) + j2;
        double d = j2 / 1000.0d;
        String str = String.format(getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_qa_title", "string")), Integer.valueOf((int) Math.ceil(d)));
        String str2 = String.format(getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_inctask_qa_subtitle", "string")), Integer.valueOf((int) Math.ceil(d)));
        TextView textView = this.f69818c;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f69819d;
        if (textView2 != null) {
            textView2.setText(str2);
        }
        if (this.f69821f != null) {
            String str3 = !TextUtils.isEmpty(abstractC18074c.f66769c) ? abstractC18074c.f66769c : !TextUtils.isEmpty(abstractC18074c.f66771d) ? abstractC18074c.f66771d : "";
            if (!TextUtils.isEmpty(str3)) {
                this.f69821f.setText(str3);
            }
            this.f69821f.setOnClickListener(new ViewOnClickListenerC18069m(this));
        }
        if (this.f69822g != null) {
            if (!TextUtils.isEmpty(abstractC18075d.f66929t0)) {
                this.f69822g.setText(abstractC18075d.f66929t0);
            }
            this.f69822g.setOnClickListener(new ViewOnClickListenerC18070n(this));
        }
        View view = this.f69823h;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC18071o(this));
        }
    }

    public QAIncentiveTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public QAIncentiveTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
