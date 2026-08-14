package com.byazt.p601qb;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.ckr.C7387t;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7074f;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 427, 1524})
public class SaasAuthProductEnvelope extends BaseSaasEnvelope {
    @Override // com.byazt.p601qb.BaseSaasEnvelope
    /* JADX INFO: renamed from: vf */
    public void mo45858vf() {
    }

    public SaasAuthProductEnvelope(@NonNull Context context, C7074f.vf vfVar) {
        super(context);
        m45864vf(context, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    private void m45864vf(Context context, C7074f.vf vfVar) {
        if (vfVar == null) {
            setVisibility(8);
            return;
        }
        RelativeLayout relativeLayoutM45857vf = m45857vf(context);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        try {
            C8661a.m40084vf(C7387t.m31143vf("saas_reward_goods_bg.webp")).mo35633to(imageView);
        } catch (Error unused) {
        }
        relativeLayoutM45857vf.addView(imageView);
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        textView.setId(2114387802);
        layoutParams.topMargin = C11112ab.m54256t(context, 20.0f);
        textView.setLayoutParams(layoutParams);
        textView.setTextSize(2, 16.0f);
        textView.setGravity(17);
        textView.setText("超值好物");
        textView.setTextColor(Color.parseColor("#A9512C"));
        textView.setTypeface(null, 1);
        relativeLayoutM45857vf.addView(textView);
        TextView textView2 = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(3, textView.getId());
        layoutParams2.topMargin = C11112ab.m54256t(context, 20.0f);
        textView2.setId(2114387462);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(1);
        textView2.setMaxWidth(C11112ab.m54256t(context, 200.0f));
        textView2.setLayoutParams(layoutParams2);
        textView2.setTextSize(2, 12.0f);
        textView2.setGravity(17);
        textView2.setText(vfVar.m27847vf());
        textView2.setTextColor(Color.parseColor("#161823"));
        relativeLayoutM45857vf.addView(textView2);
        int iM54256t = C11112ab.m54256t(context, 80.0f);
        int iM54256t2 = C11112ab.m54256t(context, 10.0f);
        ImageView tTRoundRectImageView = new TTRoundRectImageView(context, iM54256t2, iM54256t2);
        tTRoundRectImageView.setId(2114387456);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM54256t, iM54256t);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, textView2.getId());
        layoutParams3.topMargin = C11112ab.m54256t(context, 12.0f);
        C8661a.m40084vf(vfVar.m27843a()).width(iM54256t).height(iM54256t).mo35633to(tTRoundRectImageView);
        tTRoundRectImageView.setLayoutParams(layoutParams3);
        relativeLayoutM45857vf.addView(tTRoundRectImageView);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(2114387457);
        linearLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(14);
        layoutParams4.addRule(3, tTRoundRectImageView.getId());
        layoutParams4.topMargin = C11112ab.m54256t(context, 12.0f);
        linearLayout.setLayoutParams(layoutParams4);
        TextView textView3 = new TextView(context);
        textView3.setTextSize(2, 11.0f);
        textView3.setTypeface(null, 1);
        textView3.setTextColor(Color.parseColor("#F93F3F"));
        textView3.setText("¥");
        linearLayout.addView(textView3);
        double dM27844dt = vfVar.m27844dt();
        int iFloor = (int) Math.floor(dM27844dt);
        int i = (int) ((dM27844dt - ((double) iFloor)) * 100.0d);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(2, 16.0f);
        textView4.setTypeface(null, 1);
        textView4.setTextColor(Color.parseColor("#F93F3F"));
        textView4.setText(String.valueOf(iFloor));
        linearLayout.addView(textView4);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(2, 11.0f);
        textView5.setTypeface(null, 1);
        textView5.setTextColor(Color.parseColor("#F93F3F"));
        StringBuilder sb = new StringBuilder(".");
        sb.append(i);
        sb.append(i >= 10 ? "" : "0");
        textView5.setText(sb.toString());
        linearLayout.addView(textView5);
        TextView textView6 = new TextView(context);
        textView6.getPaint().setFlags(16);
        textView6.setTextSize(2, 11.0f);
        textView6.setTextColor(Color.parseColor("#161823"));
        textView6.setText("￥" + vfVar.m27846t());
        linearLayout.addView(textView6);
        relativeLayoutM45857vf.addView(linearLayout);
        m45859vf(context, "一键关联抖音购买", relativeLayoutM45857vf);
        addView(relativeLayoutM45857vf);
    }

    @Override // com.byazt.p601qb.BaseSaasEnvelope
    /* JADX INFO: renamed from: a */
    public void mo45856a() {
        super.mo45856a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo45856a();
    }
}
