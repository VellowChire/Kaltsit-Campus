package com.byazt.p797yu;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.p633ro.C9786a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1181})
public class DynamicUnlockView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ImageView f50188a;

    /* JADX INFO: renamed from: dt */
    public final RotateAnimation f50189dt;

    /* JADX INFO: renamed from: t */
    public final FlowLightView f50190t;

    /* JADX INFO: renamed from: vf */
    public final TextView f50191vf;

    public DynamicUnlockView(Context context) {
        super(context);
        addView(C9786a.m47166dt(context));
        this.f50191vf = (TextView) findViewById(2097610742);
        this.f50188a = (ImageView) findViewById(2097610745);
        this.f50190t = (FlowLightView) findViewById(2097610744);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.f50189dt = rotateAnimation;
        rotateAnimation.setDuration(300L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "滑动或点击跳转至详情页或第三方应用";
        }
        TextView textView = this.f50191vf;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53613vf() {
        postDelayed(getHaloAnimation(), 300L);
    }

    /* JADX INFO: renamed from: a */
    public void m53612a() {
        this.f50189dt.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable getHaloAnimation() {
        return new Runnable() { // from class: com.byazt.yu.DynamicUnlockView.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicUnlockView.this.f50188a.startAnimation(DynamicUnlockView.this.f50189dt);
                DynamicUnlockView.this.postDelayed(new Runnable() { // from class: com.byazt.yu.DynamicUnlockView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DynamicUnlockView.this.f50190t.m53616vf(4);
                    }
                }, 100L);
                DynamicUnlockView.this.postDelayed(new Runnable() { // from class: com.byazt.yu.DynamicUnlockView.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DynamicUnlockView.this.f50190t.m53616vf(4);
                    }
                }, 300L);
                DynamicUnlockView dynamicUnlockView = DynamicUnlockView.this;
                dynamicUnlockView.postDelayed(dynamicUnlockView.getHaloAnimation(), 1200L);
            }
        };
    }
}
