package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1336h2.C18009a;
import com.smartdigimkt.p1336h2.C18010b;
import com.smartdigimkt.p1336h2.C18011c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience.BubbleDropAnimView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C17951d extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public BubbleDropAnimView f66459i;

    /* JADX INFO: renamed from: j */
    public int f66460j;

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76937a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, InterfaceC17953e interfaceC17953e) {
        super.mo76937a(context, abstractC18074c, c18016a, viewGroup, relativeLayout, view, i, interfaceC17953e);
        this.f66460j = 1;
        if (this.f66467e == 3) {
            this.f66460j = this.f66465c.f66605r.f66907m;
        } else {
            this.f66460j = AbstractC19244h.m78310y(this.f66463a);
        }
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        switch (i) {
            case 110:
                BubbleDropAnimView bubbleDropAnimView = this.f66459i;
                if (bubbleDropAnimView != null) {
                    bubbleDropAnimView.onResume();
                }
                break;
            case 111:
                BubbleDropAnimView bubbleDropAnimView2 = this.f66459i;
                if (bubbleDropAnimView2 != null) {
                    bubbleDropAnimView2.onPause();
                }
                break;
            case 112:
            case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                BubbleDropAnimView bubbleDropAnimView3 = this.f66459i;
                if (bubbleDropAnimView3 != null) {
                    bubbleDropAnimView3.release();
                    AbstractC19107d.m78052a(this.f66459i);
                }
                break;
            case 113:
                Object obj = map.get("click_type");
                Object obj2 = map.get("click_area");
                if (obj != null && (obj instanceof Integer) && obj2 != null && (obj2 instanceof Integer)) {
                    break;
                }
                break;
            case 114:
                Object obj3 = map.get("material_direction");
                if (obj3 != null && (obj3 instanceof Integer)) {
                }
                int i2 = this.f66465c.f66605r.f66909m1;
                if (i2 != 2) {
                    if (i2 == 3 && this.f66467e == 2) {
                        ViewGroup viewGroup = this.f66466d;
                        int i3 = this.f66460j;
                        if (viewGroup != null) {
                            Context context = viewGroup.getContext();
                            if (viewGroup.getParent() != null && (viewGroup.getParent() instanceof RelativeLayout)) {
                                RelativeLayout relativeLayout = (RelativeLayout) viewGroup.getParent();
                                ImageView imageView = new ImageView(context);
                                imageView.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_bg_ambience_border", "drawable"));
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                                layoutParams.addRule(6, viewGroup.getId());
                                layoutParams.addRule(7, viewGroup.getId());
                                layoutParams.addRule(8, viewGroup.getId());
                                layoutParams.addRule(5, viewGroup.getId());
                                int i4 = -AbstractC19247k.m78321a(context, 5.0f);
                                layoutParams.topMargin = i4;
                                layoutParams.rightMargin = i4;
                                layoutParams.bottomMargin = i4;
                                layoutParams.leftMargin = i4;
                                relativeLayout.addView(imageView, 0, layoutParams);
                                if (i3 == 1) {
                                    ImageView imageView2 = new ImageView(context);
                                    imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (((double) AbstractC19244h.m78280j(context)) * 0.424d));
                                    layoutParams2.addRule(2, viewGroup.getId());
                                    layoutParams2.addRule(14);
                                    layoutParams2.bottomMargin = -((int) ((context.getResources().getDisplayMetrics().density * 24.0f) + 0.5f));
                                    relativeLayout.addView(imageView2, 0, layoutParams2);
                                    String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f11003q);
                                    if (!TextUtils.isEmpty(strM77413b)) {
                                        AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C18009a(imageView2));
                                    }
                                } else {
                                    ImageView imageView3 = new ImageView(context);
                                    ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                                    imageView3.setScaleType(scaleType);
                                    imageView3.setImageResource(AbstractC19247k.m78322a(context, "myoffer_ambience_left", "drawable"));
                                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) ((context.getResources().getDisplayMetrics().density * 140.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 330.0f) + 0.5f));
                                    layoutParams3.addRule(0, viewGroup.getId());
                                    layoutParams3.addRule(15);
                                    layoutParams3.rightMargin = -((int) ((context.getResources().getDisplayMetrics().density * 42.0f) + 0.5f));
                                    relativeLayout.addView(imageView3, 0, layoutParams3);
                                    String strM77413b2 = C18444d.m77410a().m77413b(C4522b.d.f11004r);
                                    if (!TextUtils.isEmpty(strM77413b2)) {
                                        AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b2), -1, -1, new C18010b(imageView3));
                                    }
                                    ImageView imageView4 = new ImageView(context);
                                    imageView4.setScaleType(scaleType);
                                    imageView4.setImageResource(AbstractC19247k.m78322a(context, "myoffer_ambience_right", "drawable"));
                                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) ((context.getResources().getDisplayMetrics().density * 140.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 330.0f) + 0.5f));
                                    layoutParams4.addRule(1, viewGroup.getId());
                                    layoutParams4.addRule(15);
                                    layoutParams4.leftMargin = -((int) ((context.getResources().getDisplayMetrics().density * 42.0f) + 0.5f));
                                    relativeLayout.addView(imageView4, 0, layoutParams4);
                                    String strM77413b3 = C18444d.m77410a().m77413b(C4522b.d.f11005s);
                                    if (!TextUtils.isEmpty(strM77413b3)) {
                                        AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b3), -1, -1, new C18011c(imageView4));
                                    }
                                }
                                break;
                            }
                        }
                    }
                } else if (this.f66459i == null) {
                    BubbleDropAnimView bubbleDropAnimView4 = new BubbleDropAnimView(this.f66463a);
                    this.f66459i = bubbleDropAnimView4;
                    bubbleDropAnimView4.initSetting(this.f66465c, this.f66470h);
                    if (this.f66465c.f66605r.f66909m1 == 2) {
                        if (this.f66467e == 2) {
                            if (this.f66466d.getParent() != null && (this.f66466d.getParent() instanceof ViewGroup)) {
                                ((ViewGroup) this.f66466d.getParent()).addView(this.f66459i, -1, -1);
                                break;
                            }
                        } else {
                            this.f66466d.addView(this.f66459i, -1, -1);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
