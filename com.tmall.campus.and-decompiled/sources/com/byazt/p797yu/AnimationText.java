package com.byazt.p797yu;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p633ro.C9787vf;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p777xt.C10839z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2042})
public class AnimationText extends TextSwitcher implements ViewSwitcher.ViewFactory, InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public List<String> f50083a;

    /* JADX INFO: renamed from: dt */
    public final int f50084dt;

    /* JADX INFO: renamed from: fo */
    public int f50085fo;

    /* JADX INFO: renamed from: g */
    public float f50086g;

    /* JADX INFO: renamed from: h */
    public Handler f50087h;

    /* JADX INFO: renamed from: i */
    public Context f50088i;

    /* JADX INFO: renamed from: ju */
    public int f50089ju;

    /* JADX INFO: renamed from: l */
    public int f50090l;

    /* JADX INFO: renamed from: mj */
    public int f50091mj;

    /* JADX INFO: renamed from: t */
    public int f50092t;

    /* JADX INFO: renamed from: vf */
    public Animation.AnimationListener f50093vf;

    /* JADX INFO: renamed from: w */
    public TextView f50094w;

    /* JADX INFO: renamed from: y */
    public int f50095y;

    /* JADX INFO: renamed from: z */
    public int f50096z;

    public AnimationText(Context context, int i, float f, int i2, int i3) {
        super(context);
        this.f50083a = new ArrayList();
        this.f50092t = 0;
        this.f50084dt = 1;
        this.f50087h = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f50093vf = new Animation.AnimationListener() { // from class: com.byazt.yu.AnimationText.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (AnimationText.this.f50094w != null) {
                    AnimationText.this.f50094w.setText("");
                }
            }
        };
        this.f50088i = context;
        this.f50095y = i;
        this.f50086g = f;
        this.f50085fo = i2;
        this.f50089ju = i3;
        m53564t();
    }

    /* JADX INFO: renamed from: t */
    private void m53564t() {
        setFactory(this);
    }

    public void setAnimationType(int i) {
        this.f50090l = i;
    }

    public void setAnimationDuration(int i) {
        this.f50091mj = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m53567vf() {
        int i = this.f50090l;
        if (i == 1) {
            setInAnimation(C9787vf.m47174a());
            setOutAnimation(C9787vf.m47175t());
        } else if (i == 0) {
            setInAnimation(C9787vf.m47176vf());
            setOutAnimation(C9787vf.m47176vf());
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.f50093vf);
            getOutAnimation().setAnimationListener(this.f50093vf);
        }
        this.f50087h.sendEmptyMessage(1);
    }

    public void setAnimationText(List<String> list) {
        this.f50083a = list;
    }

    /* JADX INFO: renamed from: a */
    public void m53566a() {
        List<String> list = this.f50083a;
        if (list == null || list.size() <= 0) {
            return;
        }
        int i = this.f50092t;
        this.f50092t = i + 1;
        this.f50096z = i;
        setText(this.f50083a.get(i));
        if (this.f50092t > this.f50083a.size() - 1) {
            this.f50092t = 0;
        }
    }

    public void setTextColor(int i) {
        this.f50095y = i;
    }

    public void setTextSize(float f) {
        this.f50086g = f;
    }

    public void setMaxLines(int i) {
        this.f50085fo = i;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        this.f50094w = textView;
        textView.setTextColor(this.f50095y);
        this.f50094w.setTextSize(this.f50086g);
        this.f50094w.setMaxLines(this.f50085fo);
        this.f50094w.setTextAlignment(this.f50089ju);
        return this.f50094w;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what != 1) {
            return;
        }
        m53566a();
        this.f50087h.sendEmptyMessageDelayed(1, this.f50091mj);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(C10839z.m52968a(this.f50083a.get(this.f50096z), this.f50086g, false)[0], 1073741824), i);
        } catch (Exception unused) {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f50087h.removeMessages(1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f50087h.sendEmptyMessageDelayed(1, this.f50091mj);
    }
}
