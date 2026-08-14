package com.octopus.p1218ad.p1257e;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.C17306q;

/* JADX INFO: renamed from: com.octopus.ad.e.b */
/* JADX INFO: compiled from: ShakeView.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17193b extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private boolean f63178a;

    /* JADX INFO: renamed from: b */
    private TextView f63179b;

    /* JADX INFO: renamed from: c */
    private String f63180c;

    /* JADX INFO: renamed from: d */
    private AnimationDrawable f63181d;

    public C17193b(Context context, int i, float f, float f2, int i2) {
        super(context);
        this.f63178a = false;
        m74625a(context, i, f, f2, i2);
    }

    public void setTitleText(String str) {
        this.f63180c = str;
        TextView textView = this.f63179b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74624a() {
        AnimationDrawable animationDrawable = this.f63181d;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m74626b() {
        AnimationDrawable animationDrawable = this.f63181d;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74625a(Context context, int i, float f, float f2, int i2) {
        if (this.f63178a) {
            return;
        }
        this.f63178a = true;
        setGravity(1);
        setOrientation(1);
        ImageView imageView = new ImageView(context);
        int i3 = (int) (((double) i) * 0.5d);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
        if (i2 == 0) {
            imageView.setImageResource(C17080R.drawable.oct_anim_shake);
        } else {
            int iApplyDimension = (int) TypedValue.applyDimension(1, 3.0f, C17306q.m75560a().m75605s());
            layoutParams.setMargins(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
            imageView.setImageResource(C17080R.drawable.oct_anim_rotate);
            imageView.setBackgroundResource(C17080R.drawable.oct_bg_rotate);
            int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, C17306q.m75560a().m75605s());
            imageView.setPadding(iApplyDimension2, (int) TypedValue.applyDimension(1, f2 * 6.0f, C17306q.m75560a().m75605s()), iApplyDimension2, iApplyDimension2);
        }
        this.f63181d = (AnimationDrawable) imageView.getDrawable();
        addView(imageView, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        TextView textView = new TextView(context);
        this.f63179b = textView;
        textView.getPaint().setFakeBoldText(true);
        this.f63179b.setGravity(1);
        this.f63179b.setTextColor(-1);
        this.f63179b.setTextSize(2, f);
        this.f63179b.setText(this.f63180c);
        this.f63179b.setShadowLayer(5.0f, 1.0f, 1.0f, Color.parseColor("#80000000"));
        addView(this.f63179b, layoutParams2);
    }
}
