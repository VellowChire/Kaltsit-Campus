package com.smartdigimkt.sdk.basead.p1406ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.smartdigimkt.p1308d0.C17637j;
import com.smartdigimkt.p1316e1.C17785c;
import com.smartdigimkt.p1316e1.C17788f;
import com.smartdigimkt.p1316e1.C17789g;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1396r1.C18630h1;
import com.smartdigimkt.p1396r1.C18670m1;
import com.smartdigimkt.p1396r1.C18678n1;
import com.smartdigimkt.p1396r1.C18686o1;
import com.smartdigimkt.p1396r1.C18701q1;
import com.smartdigimkt.p1396r1.C18708r1;
import com.smartdigimkt.p1396r1.C18729u1;
import com.smartdigimkt.p1396r1.InterfaceC18736v1;
import com.smartdigimkt.p1396r1.InterpolatorC18638i1;
import com.smartdigimkt.p1396r1.InterpolatorC18694p1;
import com.smartdigimkt.p1396r1.InterpolatorC18715s1;
import com.smartdigimkt.p1396r1.RunnableC18646j1;
import com.smartdigimkt.p1396r1.RunnableC18654k1;
import com.smartdigimkt.p1396r1.RunnableC18662l1;
import com.smartdigimkt.p1396r1.RunnableC18722t1;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1444z0.C19291a;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseShakeView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f69138a;

    /* JADX INFO: renamed from: b */
    public ImageView f69139b;

    /* JADX INFO: renamed from: c */
    public int f69140c;

    /* JADX INFO: renamed from: d */
    public ValueAnimator f69141d;

    /* JADX INFO: renamed from: e */
    public int f69142e;

    /* JADX INFO: renamed from: f */
    public String f69143f;

    /* JADX INFO: renamed from: g */
    public String f69144g;

    /* JADX INFO: renamed from: h */
    public String f69145h;

    /* JADX INFO: renamed from: i */
    public String f69146i;

    /* JADX INFO: renamed from: j */
    public Bitmap f69147j;

    /* JADX INFO: renamed from: k */
    public InterfaceC18736v1 f69148k;

    /* JADX INFO: renamed from: l */
    public final C18670m1 f69149l;

    public BaseShakeView(Context context) {
        super(context);
        this.f69140c = 0;
        this.f69149l = new C18670m1(this);
        mo77777a();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77777a();

    /* JADX INFO: renamed from: b */
    public void mo77778b() {
        C19291a.m78395a().m78396a(this.f69149l);
    }

    /* JADX INFO: renamed from: c */
    public void mo77779c() {
        C19291a.m78395a().m78397b(this.f69149l);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        startShakeIconAnimation();
        mo77778b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f69141d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        mo77779c();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            mo77778b();
        } else {
            mo77779c();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            mo77778b();
        } else {
            mo77779c();
        }
    }

    public void setOnShakeListener(InterfaceC18736v1 interfaceC18736v1, AbstractC18075d abstractC18075d) {
        List list;
        C18670m1 c18670m1 = this.f69149l;
        c18670m1.getClass();
        C17788f c17788f = new C17788f(abstractC18075d);
        if (c17788f.f65875a != 1 || (list = c17788f.f65877c) == null || list.size() <= 0) {
            c18670m1.f65411a = new C17789g();
        } else {
            c18670m1.f65411a = new C17785c();
        }
        c17788f.toString();
        c18670m1.f65411a.getClass();
        c18670m1.f65411a.mo76773a(new C17788f(abstractC18075d));
        c18670m1.f65411a.mo76772a(new C17637j(c18670m1));
        this.f69148k = interfaceC18736v1;
    }

    public void setShakeSetting(AbstractC18075d abstractC18075d, int i) {
        if (abstractC18075d != null) {
            this.f69142e = abstractC18075d.f66932u0;
            String str = abstractC18075d.f66935v0;
            this.f69143f = str;
            this.f69144g = abstractC18075d.f66938w0;
            this.f69145h = abstractC18075d.f66941x0;
            this.f69146i = abstractC18075d.f66944y0;
            if (TextUtils.isEmpty(str)) {
                C19202e.m78157a().m78162a(new RunnableC18662l1(this));
            } else {
                C19202e.m78157a().m78165c(new RunnableC18654k1(this));
            }
        }
    }

    public void startShakeIconAnimation() {
        ValueAnimator valueAnimatorOfFloat;
        if (this.f69138a != null) {
            ValueAnimator valueAnimator = this.f69141d;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = this.f69142e;
            if (i == 1) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -25.0f, 0.0f, 25.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new C18701q1(this));
                valueAnimatorOfFloat.addListener(new C18708r1(this));
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC18715s1(this));
                this.f69138a.post(new RunnableC18722t1(this));
            } else if (i != 2) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(-10.0f, 10.0f);
                valueAnimatorOfFloat.setDuration(150L);
                valueAnimatorOfFloat.setRepeatMode(2);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new C18729u1(this));
                valueAnimatorOfFloat.addListener(new C18630h1(this));
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC18638i1(this));
                this.f69138a.post(new RunnableC18646j1(this));
            } else {
                int iM78321a = AbstractC19247k.m78321a(getContext(), 8.0f);
                float f = iM78321a;
                float f2 = -iM78321a;
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f, f2, f, f2, iM78321a / 2, r8 / 2, iM78321a / 4, r8 / 4, 0.0f);
                valueAnimatorOfFloat.setDuration(1000L);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new C18678n1(this));
                valueAnimatorOfFloat.addListener(new C18686o1(this));
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC18694p1(this));
            }
            this.f69141d = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    public BaseShakeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69140c = 0;
        this.f69149l = new C18670m1(this);
        mo77777a();
    }

    public BaseShakeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69140c = 0;
        this.f69149l = new C18670m1(this);
        mo77777a();
    }

    @RequiresApi(api = 21)
    public BaseShakeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f69140c = 0;
        this.f69149l = new C18670m1(this);
        mo77777a();
    }
}
