package com.anythink.core.common.inner.p136ui.p137a.p138a;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.view.View;
import com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.a.a.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4776a implements InterfaceC4782b {

    /* JADX INFO: renamed from: a */
    protected View f14342a;

    /* JADX INFO: renamed from: b */
    protected ValueAnimator f14343b;

    /* JADX INFO: renamed from: c */
    protected int f14344c;

    /* JADX INFO: renamed from: d */
    protected int f14345d;

    @Override // com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: a */
    public void mo11186a(Canvas canvas) {
    }

    /* JADX INFO: renamed from: e */
    public ValueAnimator mo11190e() {
        return null;
    }

    public AbstractC4776a(View view) {
        this.f14342a = view;
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: a */
    public void mo11185a(int i, int i2) {
        this.f14344c = i;
        this.f14345d = i2;
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: a */
    public synchronized void mo11184a() {
        if (this.f14342a == null) {
            return;
        }
        mo11189d();
        ValueAnimator valueAnimatorMo11190e = mo11190e();
        this.f14343b = valueAnimatorMo11190e;
        if (valueAnimatorMo11190e != null) {
            this.f14342a.post(new Runnable() { // from class: com.anythink.core.common.inner.ui.a.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    ValueAnimator valueAnimator = AbstractC4776a.this.f14343b;
                    if (valueAnimator == null || valueAnimator.isStarted()) {
                        return;
                    }
                    AbstractC4776a.this.mo11191f();
                    try {
                        AbstractC4776a.this.f14343b.start();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: b */
    public void mo11187b() {
        ValueAnimator valueAnimator = this.f14343b;
        if (valueAnimator != null) {
            try {
                valueAnimator.pause();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: c */
    public void mo11188c() {
        ValueAnimator valueAnimator = this.f14343b;
        if (valueAnimator != null) {
            try {
                valueAnimator.resume();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: d */
    public void mo11189d() {
        ValueAnimator valueAnimator = this.f14343b;
        if (valueAnimator != null) {
            try {
                valueAnimator.cancel();
                this.f14343b = null;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo11191f() {
        View view = this.f14342a;
        if (view == null) {
            return;
        }
        if (this.f14344c == 0 || this.f14345d == 0) {
            this.f14344c = view.getWidth();
            this.f14345d = this.f14342a.getHeight();
        }
    }
}
