package com.byazt.p334dt;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.kur.C8707vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 71, 2102})
public class TTDislikeToast extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public TextView f31988a;

    /* JADX INFO: renamed from: vf */
    public Handler f31989vf;

    public TTDislikeToast(Context context) {
        this(context, null);
    }

    public TTDislikeToast(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTDislikeToast(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31989vf = new Handler(Looper.getMainLooper());
        setVisibility(8);
        setClickable(false);
        setFocusable(false);
        m32246vf(context);
    }

    /* JADX INFO: renamed from: vf */
    private void m32246vf(Context context) {
        TextView textView = new TextView(context);
        this.f31988a = textView;
        textView.setClickable(false);
        this.f31988a.setFocusable(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int iMo34860vf = C8707vf.m40352a().mo34860vf(getContext(), 20.0f);
        int iMo34860vf2 = C8707vf.m40352a().mo34860vf(getContext(), 12.0f);
        this.f31988a.setPadding(iMo34860vf, iMo34860vf2, iMo34860vf, iMo34860vf2);
        this.f31988a.setLayoutParams(layoutParams);
        this.f31988a.setTextColor(-1);
        this.f31988a.setTextSize(16.0f);
        this.f31988a.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#CC000000"));
        gradientDrawable.setCornerRadius(C8707vf.m40352a().mo34860vf(getContext(), 6.0f));
        this.f31988a.setBackgroundDrawable(gradientDrawable);
        addView(this.f31988a);
    }

    /* JADX INFO: renamed from: vf */
    public void m32248vf(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f31989vf.removeCallbacksAndMessages(null);
        this.f31989vf.post(new Runnable() { // from class: com.byazt.dt.TTDislikeToast.1
            @Override // java.lang.Runnable
            public void run() {
                if (TTDislikeToast.this.f31988a != null) {
                    TTDislikeToast.this.f31988a.setText(String.valueOf(str));
                }
                TTDislikeToast.this.setVisibility(0);
            }
        });
        this.f31989vf.postDelayed(new Runnable() { // from class: com.byazt.dt.TTDislikeToast.2
            @Override // java.lang.Runnable
            public void run() {
                TTDislikeToast.this.setVisibility(8);
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: vf */
    public void m32247vf() {
        setVisibility(8);
        this.f31989vf.removeCallbacksAndMessages(null);
    }
}
