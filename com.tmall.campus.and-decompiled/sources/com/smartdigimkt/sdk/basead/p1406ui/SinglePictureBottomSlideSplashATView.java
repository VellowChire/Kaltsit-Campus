package com.smartdigimkt.sdk.basead.p1406ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18690o5;
import com.smartdigimkt.p1396r1.C18698p5;
import com.smartdigimkt.p1396r1.C18705q5;
import com.smartdigimkt.p1396r1.C18747w5;
import com.smartdigimkt.p1396r1.RunnableC18712r5;
import com.smartdigimkt.p1396r1.RunnableC18719s5;
import com.smartdigimkt.p1396r1.RunnableC18726t5;
import com.smartdigimkt.p1396r1.RunnableC18754x5;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class SinglePictureBottomSlideSplashATView extends BaseNewStyleSDKSplashATView {

    /* JADX INFO: renamed from: k0 */
    public View f69452k0;

    /* JADX INFO: renamed from: l0 */
    public ImageView f69453l0;

    /* JADX INFO: renamed from: m0 */
    public SplashBottomShakeTextHintView f69454m0;

    /* JADX INFO: renamed from: n0 */
    public TextView f69455n0;

    /* JADX INFO: renamed from: o0 */
    public TextView f69456o0;

    /* JADX INFO: renamed from: p0 */
    public ArrayList f69457p0;

    /* JADX INFO: renamed from: q0 */
    public ObjectAnimator f69458q0;

    /* JADX INFO: renamed from: r0 */
    public ValueAnimator f69459r0;

    public SinglePictureBottomSlideSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77722a(int i) {
        super.mo77722a(i);
        if (i != 110) {
            if (i == 111) {
                C19202e.m78157a().m78162a(new RunnableC18719s5(this));
                return;
            } else if (i != 114) {
                if (i != 115) {
                    return;
                }
                C19202e.m78157a().m78162a(new RunnableC18726t5(this));
                return;
            }
        }
        C19202e.m78157a().m78162a(new RunnableC18712r5(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_layout_single_bottom_slide", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        mo77775n();
        C18338t c18338t = this.f69164Q;
        if (c18338t != null) {
            c18338t.f67966c = -102;
            c18338t.f67975l = new C18690o5(this);
            c18338t.m77352a(getContext(), viewInflate);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: m */
    public final void mo77713m() {
        this.f69137h0 = true;
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69039c.f66774f), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C18747w5(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: o */
    public final void mo77714o() {
        View viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_bottom_container", "id"));
        this.f69049m = viewFindViewById;
        this.f69046j.add(viewFindViewById);
        this.f69452k0 = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_bottom_bg", "id"));
        this.f69453l0 = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_bottom_slide_icon", "id"));
        this.f69454m0 = (SplashBottomShakeTextHintView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_cta_shake", "id"));
        this.f69455n0 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_bottom_slide_hint", "id"));
        this.f69456o0 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_bottom_slide_title", "id"));
        if (AbstractC19080z.m77987a(this.f69038b)) {
            if (this.f69454m0 != null) {
                this.f69453l0.setVisibility(8);
                this.f69455n0.setVisibility(8);
                this.f69456o0.setText(AbstractC19080z.m77983a(getContext(), this.f69039c.f66783o));
                this.f69454m0.setVisibility(0);
                this.f69454m0.setShakeSetting(this.f69038b.f66605r, this.f69039c.f66783o);
                this.f69454m0.setOnShakeListener(new C18698p5(this), this.f69038b.f66605r);
                return;
            }
            return;
        }
        View view = this.f69452k0;
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f);
            this.f69458q0 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f69458q0.setRepeatCount(-1);
            this.f69458q0.setRepeatMode(2);
        }
        if (this.f69453l0 != null) {
            ArrayList arrayList = new ArrayList();
            this.f69457p0 = arrayList;
            arrayList.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_slide_up_arrow_1", "drawable")));
            this.f69457p0.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_slide_up_arrow_2", "drawable")));
            this.f69457p0.add(Integer.valueOf(AbstractC19247k.m78322a(getContext(), "myoffer_slide_up_arrow_3", "drawable")));
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.f69457p0.size());
            this.f69459r0 = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(700L);
            this.f69459r0.setRepeatCount(-1);
            this.f69459r0.addUpdateListener(new C18705q5(this));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: p */
    public final void mo77715p() {
        int i = this.f69038b.f66605r.f66849S;
        if (i < 0) {
            i = 100;
        }
        m77724a(i, new RunnableC18754x5(this));
    }

    public SinglePictureBottomSlideSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
    }
}
