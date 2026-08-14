package com.byazt.p401gx;

import android.view.Choreographer;
import com.byazt.p433if.C8306i;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.MainThread;

/* JADX INFO: renamed from: com.byazt.gx.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, 120})
public class ChoreographerFrameCallbackC8087mj extends AbstractC8089vf implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: fo */
    public C8317w f34941fo;

    /* JADX INFO: renamed from: a */
    public float f34939a = 1.0f;

    /* JADX INFO: renamed from: t */
    public boolean f34945t = false;

    /* JADX INFO: renamed from: dt */
    public long f34940dt = 0;

    /* JADX INFO: renamed from: i */
    public float f34943i = 0.0f;

    /* JADX INFO: renamed from: w */
    public float f34947w = 0.0f;

    /* JADX INFO: renamed from: mj */
    public int f34944mj = 0;

    /* JADX INFO: renamed from: y */
    public float f34948y = -2.1474836E9f;

    /* JADX INFO: renamed from: g */
    public float f34942g = 2.1474836E9f;

    /* JADX INFO: renamed from: vf */
    public boolean f34946vf = false;

    /* JADX INFO: renamed from: z */
    public boolean f34949z = false;

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m36318w());
    }

    /* JADX INFO: renamed from: w */
    public float m36318w() {
        C8317w c8317w = this.f34941fo;
        if (c8317w == null) {
            return 0.0f;
        }
        return (this.f34947w - c8317w.m38074w()) / (this.f34941fo.m38063mj() - this.f34941fo.m38074w());
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM36309lg;
        float fM36311qa;
        float fM36309lg2;
        if (this.f34941fo == null) {
            return 0.0f;
        }
        if (m36296c()) {
            fM36309lg = m36311qa() - this.f34947w;
            fM36311qa = m36311qa();
            fM36309lg2 = m36309lg();
        } else {
            fM36309lg = this.f34947w - m36309lg();
            fM36311qa = m36311qa();
            fM36309lg2 = m36309lg();
        }
        return fM36309lg / (fM36311qa - fM36309lg2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C8317w c8317w = this.f34941fo;
        if (c8317w == null) {
            return 0L;
        }
        return (long) c8317w.m38058i();
    }

    /* JADX INFO: renamed from: mj */
    public float m36310mj() {
        return this.f34947w;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f34946vf;
    }

    /* JADX INFO: renamed from: t */
    public void m36313t(boolean z) {
        this.f34949z = z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        m36301cz();
        if (this.f34941fo == null || !isRunning()) {
            return;
        }
        C8306i.m37978vf("LottieValueAnimator#doFrame");
        float fM36298tn = (this.f34940dt != 0 ? j - r1 : 0L) / m36298tn();
        float f = this.f34943i;
        if (m36296c()) {
            fM36298tn = -fM36298tn;
        }
        float f2 = f + fM36298tn;
        boolean z = !C8085g.m36285t(f2, m36309lg(), m36311qa());
        float f3 = this.f34943i;
        float fM36283a = C8085g.m36283a(f2, m36309lg(), m36311qa());
        this.f34943i = fM36283a;
        if (this.f34949z) {
            fM36283a = (float) Math.floor(fM36283a);
        }
        this.f34947w = fM36283a;
        this.f34940dt = j;
        if (!this.f34949z || this.f34943i != f3) {
            m36327t();
        }
        if (z) {
            if (getRepeatCount() != -1 && this.f34944mj >= getRepeatCount()) {
                float fM36309lg = this.f34939a < 0.0f ? m36309lg() : m36311qa();
                this.f34943i = fM36309lg;
                this.f34947w = fM36309lg;
                m36306jq();
                m36324a(m36296c());
            } else {
                m36328vf();
                this.f34944mj++;
                if (getRepeatMode() == 2) {
                    this.f34945t = !this.f34945t;
                    m36304g();
                } else {
                    float fM36311qa = m36296c() ? m36311qa() : m36309lg();
                    this.f34943i = fM36311qa;
                    this.f34947w = fM36311qa;
                }
                this.f34940dt = j;
            }
        }
        m36297ot();
        C8306i.m37975a("LottieValueAnimator#doFrame");
    }

    /* JADX INFO: renamed from: tn */
    private float m36298tn() {
        C8317w c8317w = this.f34941fo;
        if (c8317w == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c8317w.m38060ju()) / Math.abs(this.f34939a);
    }

    /* JADX INFO: renamed from: y */
    public void m36319y() {
        this.f34941fo = null;
        this.f34948y = -2.1474836E9f;
        this.f34942g = 2.1474836E9f;
    }

    /* JADX INFO: renamed from: vf */
    public void m36317vf(C8317w c8317w) {
        boolean z = this.f34941fo == null;
        this.f34941fo = c8317w;
        if (z) {
            m36315vf(Math.max(this.f34948y, c8317w.m38074w()), Math.min(this.f34942g, c8317w.m38063mj()));
        } else {
            m36315vf((int) c8317w.m38074w(), (int) c8317w.m38063mj());
        }
        float f = this.f34947w;
        this.f34947w = 0.0f;
        this.f34943i = 0.0f;
        m36314vf((int) f);
        m36327t();
    }

    /* JADX INFO: renamed from: vf */
    public void m36314vf(float f) {
        if (this.f34943i == f) {
            return;
        }
        float fM36283a = C8085g.m36283a(f, m36309lg(), m36311qa());
        this.f34943i = fM36283a;
        if (this.f34949z) {
            fM36283a = (float) Math.floor(fM36283a);
        }
        this.f34947w = fM36283a;
        this.f34940dt = 0L;
        m36327t();
    }

    /* JADX INFO: renamed from: vf */
    public void m36316vf(int i) {
        m36315vf(i, (int) this.f34942g);
    }

    /* JADX INFO: renamed from: a */
    public void m36300a(float f) {
        m36315vf(this.f34948y, f);
    }

    /* JADX INFO: renamed from: vf */
    public void m36315vf(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        C8317w c8317w = this.f34941fo;
        float fM38074w = c8317w == null ? -3.4028235E38f : c8317w.m38074w();
        C8317w c8317w2 = this.f34941fo;
        float fM38063mj = c8317w2 == null ? Float.MAX_VALUE : c8317w2.m38063mj();
        float fM36283a = C8085g.m36283a(f, fM38074w, fM38063mj);
        float fM36283a2 = C8085g.m36283a(f2, fM38074w, fM38063mj);
        if (fM36283a == this.f34948y && fM36283a2 == this.f34942g) {
            return;
        }
        this.f34948y = fM36283a;
        this.f34942g = fM36283a2;
        m36314vf((int) C8085g.m36283a(this.f34947w, fM36283a, fM36283a2));
    }

    /* JADX INFO: renamed from: g */
    public void m36304g() {
        m36312t(-m36303fo());
    }

    /* JADX INFO: renamed from: t */
    public void m36312t(float f) {
        this.f34939a = f;
    }

    /* JADX INFO: renamed from: fo */
    public float m36303fo() {
        return this.f34939a;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.f34945t) {
            return;
        }
        this.f34945t = false;
        m36304g();
    }

    @MainThread
    /* JADX INFO: renamed from: z */
    public void m36320z() {
        this.f34946vf = true;
        m36329vf(m36296c());
        m36314vf((int) (m36296c() ? m36311qa() : m36309lg()));
        this.f34940dt = 0L;
        this.f34944mj = 0;
        m36301cz();
    }

    @MainThread
    /* JADX INFO: renamed from: l */
    public void m36308l() {
        m36306jq();
        m36324a(m36296c());
    }

    @MainThread
    /* JADX INFO: renamed from: ju */
    public void m36307ju() {
        m36306jq();
        m36325dt();
    }

    @MainThread
    /* JADX INFO: renamed from: h */
    public void m36305h() {
        this.f34946vf = true;
        m36301cz();
        this.f34940dt = 0L;
        if (m36296c() && m36310mj() == m36309lg()) {
            m36314vf(m36311qa());
        } else if (!m36296c() && m36310mj() == m36311qa()) {
            m36314vf(m36309lg());
        }
        m36326i();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        mo36299a();
        m36306jq();
    }

    /* JADX INFO: renamed from: c */
    private boolean m36296c() {
        return m36303fo() < 0.0f;
    }

    /* JADX INFO: renamed from: lg */
    public float m36309lg() {
        C8317w c8317w = this.f34941fo;
        if (c8317w == null) {
            return 0.0f;
        }
        float f = this.f34948y;
        return f == -2.1474836E9f ? c8317w.m38074w() : f;
    }

    /* JADX INFO: renamed from: qa */
    public float m36311qa() {
        C8317w c8317w = this.f34941fo;
        if (c8317w == null) {
            return 0.0f;
        }
        float f = this.f34942g;
        return f == 2.1474836E9f ? c8317w.m38063mj() : f;
    }

    @Override // com.byazt.p401gx.AbstractC8089vf
    /* JADX INFO: renamed from: a */
    public void mo36299a() {
        super.mo36299a();
        m36324a(m36296c());
    }

    /* JADX INFO: renamed from: cz */
    public void m36301cz() {
        if (isRunning()) {
            m36302dt(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: jq */
    public void m36306jq() {
        m36302dt(true);
    }

    @MainThread
    /* JADX INFO: renamed from: dt */
    public void m36302dt(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.f34946vf = false;
        }
    }

    /* JADX INFO: renamed from: ot */
    private void m36297ot() {
        if (this.f34941fo == null) {
            return;
        }
        float f = this.f34947w;
        if (f < this.f34948y || f > this.f34942g) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f34948y), Float.valueOf(this.f34942g), Float.valueOf(this.f34947w)));
        }
    }
}
