package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17675i0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class JumpConfirmG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public LinearLayout f69721h;

    public JumpConfirmG2CV2View(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_jump_confirm", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setBackgroundResource(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_jump_confirm_bg", "drawable"));
        this.f69721h = (LinearLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_ll_jump_confirm_container", "id"));
        ((TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_jump_confirm_ignore", "id"))).setOnClickListener(new ViewOnClickListenerC17675i0(this));
        if (i != 2) {
            this.f69721h.setPadding(AbstractC19247k.m78321a(getContext(), 18.0f), 0, 0, 0);
        }
    }
}
