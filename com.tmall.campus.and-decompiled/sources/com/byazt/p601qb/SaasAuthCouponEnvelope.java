package com.byazt.p601qb;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.ckr.C7387t;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7074f;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 427, 2294})
public class SaasAuthCouponEnvelope extends BaseSaasEnvelope {

    /* JADX INFO: renamed from: vf */
    public TextView f42907vf;

    public SaasAuthCouponEnvelope(@NonNull Context context, C7074f.a aVar) {
        super(context);
        m45860vf(context, aVar);
    }

    /* JADX INFO: renamed from: vf */
    private void m45860vf(Context context, C7074f.a aVar) {
        if (aVar == null) {
            setVisibility(8);
            return;
        }
        RelativeLayout relativeLayoutM45857vf = m45857vf(context);
        ImageView imageView = new ImageView(context);
        try {
            C8661a.m40084vf(C7387t.m31143vf("saas_reward_coupon_bg.webp")).mo35633to(imageView);
        } catch (Error unused) {
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayoutM45857vf.addView(imageView, new RelativeLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(context);
        textView.setId(2114387802);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        textView.setLayoutParams(layoutParams);
        layoutParams.topMargin = C11112ab.m54256t(context, 20.0f);
        textView.setText("优惠券");
        textView.setTextColor(Color.parseColor("#A9512C"));
        textView.setTextSize(2, 16.0f);
        relativeLayoutM45857vf.addView(textView);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(2114387461);
        linearLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(3, textView.getId());
        linearLayout.setLayoutParams(layoutParams2);
        TextView textView2 = new TextView(context);
        this.f42907vf = textView2;
        textView2.setId(2114387460);
        this.f42907vf.setText(String.valueOf(aVar.m27841vf()));
        this.f42907vf.setTextColor(Color.parseColor("#F93F3F"));
        this.f42907vf.setTextSize(2, 60.0f);
        linearLayout.addView(this.f42907vf, new RelativeLayout.LayoutParams(-2, -2));
        TextView textView3 = new TextView(context);
        textView3.setText("元");
        textView3.setTextColor(Color.parseColor("#F93F3F"));
        textView3.setTextSize(2, 20.0f);
        linearLayout.addView(textView3, new RelativeLayout.LayoutParams(-2, -2));
        relativeLayoutM45857vf.addView(linearLayout);
        TextView textView4 = new TextView(context);
        textView4.setId(2114387459);
        textView4.setText("满" + aVar.m27839a() + "元可用");
        textView4.setTextColor(Color.parseColor("#F93F3F"));
        textView4.setTextSize(2, 16.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, linearLayout.getId());
        layoutParams3.topMargin = C11112ab.m54256t(context, -4.0f);
        relativeLayoutM45857vf.addView(textView4, layoutParams3);
        TextView textView5 = new TextView(context);
        textView5.setText("领取后30分钟内有效");
        textView5.setTextColor(Color.parseColor("#894200"));
        textView5.setTextSize(2, 14.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(14);
        layoutParams4.addRule(3, textView4.getId());
        layoutParams4.topMargin = C11112ab.m54256t(context, 8.0f);
        relativeLayoutM45857vf.addView(textView5, layoutParams4);
        m45859vf(context, "一键关联抖音领取", relativeLayoutM45857vf);
        addView(relativeLayoutM45857vf);
    }

    @Override // com.byazt.p601qb.BaseSaasEnvelope
    /* JADX INFO: renamed from: vf */
    public void mo45858vf() {
        setVisibility(0);
    }

    @Override // com.byazt.p601qb.BaseSaasEnvelope
    /* JADX INFO: renamed from: a */
    public void mo45856a() {
        setVisibility(8);
        super.mo45856a();
    }
}
