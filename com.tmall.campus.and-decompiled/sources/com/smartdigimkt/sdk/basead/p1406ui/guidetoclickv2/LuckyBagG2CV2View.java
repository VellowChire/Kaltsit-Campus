package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1310d2.C17677j0;
import com.smartdigimkt.p1310d2.C17679k0;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17681l0;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17683m0;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17685n0;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.SimpleGuideToClickView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class LuckyBagG2CV2View extends BaseLifecycleG2CV2View {

    /* JADX INFO: renamed from: i */
    public SimpleGuideToClickView f69722i;

    /* JADX INFO: renamed from: j */
    public ImageView f69723j;

    /* JADX INFO: renamed from: k */
    public ImageView f69724k;

    /* JADX INFO: renamed from: l */
    public View f69725l;

    public LuckyBagG2CV2View(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View
    public int getClickArea() {
        return 43;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_lucky_bag", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setBackgroundColor(Color.parseColor("#80000000"));
        this.f69724k = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_close_iv", "id"));
        this.f69725l = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_container", "id"));
        this.f69722i = (SimpleGuideToClickView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_g2c_fingerview", "id"));
        ImageView imageView = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_lucky_bag_icon", "id"));
        this.f69723j = imageView;
        if (imageView != null) {
            String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10999m);
            if (!TextUtils.isEmpty(strM77413b)) {
                AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C17677j0(this));
            }
        }
        SimpleGuideToClickView simpleGuideToClickView = this.f69722i;
        if (simpleGuideToClickView != null) {
            simpleGuideToClickView.init(AbstractC19247k.m78322a(getContext(), "myoffer_simple_guide_to_click", DinamicConstant.DEFAULT_TEMPLATE_TYPE), AbstractC19247k.m78321a(getContext(), 4.0f), AbstractC19247k.m78321a(getContext(), 6.0f), AbstractC19247k.m78321a(getContext(), 8.0f), AbstractC19247k.m78321a(getContext(), 12.0f));
            ImageView imageView2 = (ImageView) this.f69722i.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_guide_to_click_finger", "id"));
            if (imageView2 != null) {
                String strM77413b2 = C18444d.m77410a().m77413b(C4522b.d.f10997k);
                if (!TextUtils.isEmpty(strM77413b2)) {
                    AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b2), -1, -1, new C17679k0(imageView2));
                }
            }
        }
        this.f69725l.setOnClickListener(new ViewOnClickListenerC17681l0(this));
        setOnClickListener(new ViewOnClickListenerC17683m0());
        ImageView imageView3 = this.f69724k;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new ViewOnClickListenerC17685n0(this));
        }
    }
}
