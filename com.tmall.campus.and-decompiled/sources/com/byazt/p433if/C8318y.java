package com.byazt.p433if;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.byazt.p266as.C7048vf;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p320dd.C7479dt;
import com.byazt.p401gx.C8085g;
import com.byazt.p401gx.C8090w;
import com.byazt.p401gx.ChoreographerFrameCallbackC8087mj;
import com.byazt.p436ii.C8329cp;
import com.byazt.p626rg.C9751mj;
import com.byazt.p626rg.C9752t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p819zp.C11168a;
import com.byazt.p819zp.C11169vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.IntRange;
import com.bytedance.component.sdk.annotation.MainThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.if.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8318y extends Drawable implements Animatable, Drawable.Callback {

    /* JADX INFO: renamed from: a */
    public C8314t f36706a;

    /* JADX INFO: renamed from: ab */
    public Matrix f36707ab;

    /* JADX INFO: renamed from: c */
    public C7479dt f36708c;

    /* JADX INFO: renamed from: cp */
    public boolean f36709cp;

    /* JADX INFO: renamed from: cz */
    public boolean f36710cz;

    /* JADX INFO: renamed from: dt */
    public C8317w f36711dt;

    /* JADX INFO: renamed from: e */
    public boolean f36712e;

    /* JADX INFO: renamed from: f */
    public C8312ot f36713f;

    /* JADX INFO: renamed from: fj */
    public RectF f36714fj;

    /* JADX INFO: renamed from: fo */
    public final ArrayList<vf> f36715fo;

    /* JADX INFO: renamed from: g */
    public a f36716g;

    /* JADX INFO: renamed from: gn */
    public Rect f36717gn;

    /* JADX INFO: renamed from: h */
    public InterfaceC8302dt f36718h;

    /* JADX INFO: renamed from: i */
    public final ChoreographerFrameCallbackC8087mj f36719i;

    /* JADX INFO: renamed from: jq */
    public boolean f36720jq;

    /* JADX INFO: renamed from: ju */
    public String f36721ju;

    /* JADX INFO: renamed from: k */
    public boolean f36722k;

    /* JADX INFO: renamed from: l */
    public C11168a f36723l;

    /* JADX INFO: renamed from: lg */
    public C11169vf f36724lg;

    /* JADX INFO: renamed from: m */
    public LottieAnimationView f36725m;

    /* JADX INFO: renamed from: mg */
    public Canvas f36726mg;

    /* JADX INFO: renamed from: mj */
    public boolean f36727mj;

    /* JADX INFO: renamed from: mp */
    public Matrix f36728mp;

    /* JADX INFO: renamed from: n */
    public RectF f36729n;

    /* JADX INFO: renamed from: ot */
    public int f36730ot;

    /* JADX INFO: renamed from: p */
    public boolean f36731p;

    /* JADX INFO: renamed from: po */
    public RectF f36732po;

    /* JADX INFO: renamed from: pw */
    public EnumC8315tn f36733pw;

    /* JADX INFO: renamed from: qa */
    public Map<String, Typeface> f36734qa;

    /* JADX INFO: renamed from: r */
    public Paint f36735r;

    /* JADX INFO: renamed from: s */
    public Rect f36736s;

    /* JADX INFO: renamed from: t */
    public C8300c f36737t;

    /* JADX INFO: renamed from: td */
    public final Matrix f36738td;

    /* JADX INFO: renamed from: tn */
    public boolean f36739tn;

    /* JADX INFO: renamed from: vf */
    public String f36740vf;

    /* JADX INFO: renamed from: w */
    public boolean f36741w;

    /* JADX INFO: renamed from: ww */
    public boolean f36742ww;

    /* JADX INFO: renamed from: xj */
    public Rect f36743xj;

    /* JADX INFO: renamed from: y */
    public boolean f36744y;

    /* JADX INFO: renamed from: yz */
    public Bitmap f36745yz;

    /* JADX INFO: renamed from: z */
    public final ValueAnimator.AnimatorUpdateListener f36746z;

    /* JADX INFO: renamed from: com.byazt.if.y$a */
    public enum a {
        NONE,
        PLAY,
        RESUME
    }

    /* JADX INFO: renamed from: com.byazt.if.y$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo38164vf(C8317w c8317w);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C8318y(LottieAnimationView lottieAnimationView) {
        ChoreographerFrameCallbackC8087mj choreographerFrameCallbackC8087mj = new ChoreographerFrameCallbackC8087mj();
        this.f36719i = choreographerFrameCallbackC8087mj;
        this.f36741w = true;
        this.f36727mj = false;
        this.f36744y = false;
        this.f36716g = a.NONE;
        this.f36715fo = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.if.y.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (C8318y.this.f36708c != null) {
                    C8318y.this.f36708c.mo31895vf(C8318y.this.f36719i.m36318w());
                }
            }
        };
        this.f36746z = animatorUpdateListener;
        this.f36720jq = false;
        this.f36739tn = true;
        this.f36730ot = 255;
        this.f36733pw = EnumC8315tn.AUTOMATIC;
        this.f36742ww = false;
        this.f36738td = new Matrix();
        this.f36722k = false;
        this.f36725m = lottieAnimationView;
        choreographerFrameCallbackC8087mj.addUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: vf */
    public void m38147vf(C8312ot c8312ot) {
        this.f36713f = c8312ot;
    }

    /* JADX INFO: renamed from: vf */
    public C8312ot m38139vf() {
        return this.f36713f;
    }

    /* JADX INFO: renamed from: a */
    public LottieAnimationView m38093a() {
        return this.f36725m;
    }

    /* JADX INFO: renamed from: vf */
    public void m38154vf(boolean z, Context context) {
        if (this.f36710cz == z) {
            return;
        }
        this.f36710cz = z;
        if (this.f36711dt != null) {
            m38085vf(context);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38153vf(boolean z) {
        if (z != this.f36739tn) {
            this.f36739tn = z;
            C7479dt c7479dt = this.f36708c;
            if (c7479dt != null) {
                c7479dt.m31893a(z);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: t */
    public C7479dt m38130t() {
        return this.f36708c;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m38107dt() {
        return this.f36739tn;
    }

    /* JADX INFO: renamed from: vf */
    public void m38151vf(String str) {
        this.f36721ju = str;
    }

    /* JADX INFO: renamed from: i */
    public String m38114i() {
        return this.f36721ju;
    }

    /* JADX INFO: renamed from: a */
    public void m38099a(boolean z) {
        this.f36720jq = z;
    }

    /* JADX INFO: renamed from: w */
    public boolean m38158w() {
        return this.f36720jq;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38155vf(C8317w c8317w, Context context) {
        if (this.f36711dt == c8317w) {
            return false;
        }
        this.f36722k = true;
        m38163z();
        this.f36711dt = c8317w;
        m38085vf(context);
        this.f36719i.m36317vf(c8317w);
        m38103dt(this.f36719i.getAnimatedFraction());
        Iterator it = new ArrayList(this.f36715fo).iterator();
        while (it.hasNext()) {
            vf vfVar = (vf) it.next();
            if (vfVar != null) {
                vfVar.mo38164vf(c8317w);
            }
            it.remove();
        }
        this.f36715fo.clear();
        c8317w.m38052a(this.f36709cp);
        m38082r();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m38149vf(EnumC8315tn enumC8315tn) {
        this.f36733pw = enumC8315tn;
        m38082r();
    }

    /* JADX INFO: renamed from: mj */
    public EnumC8315tn m38122mj() {
        return this.f36742ww ? EnumC8315tn.SOFTWARE : EnumC8315tn.HARDWARE;
    }

    /* JADX INFO: renamed from: r */
    private void m38082r() {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            return;
        }
        this.f36742ww = this.f36733pw.m38040vf(Build.VERSION.SDK_INT, c8317w.m38073vf(), c8317w.m38050a());
    }

    /* JADX INFO: renamed from: y */
    public boolean m38161y() {
        return this.f36742ww;
    }

    /* JADX INFO: renamed from: t */
    public void m38134t(boolean z) {
        this.f36709cp = z;
        C8317w c8317w = this.f36711dt;
        if (c8317w != null) {
            c8317w.m38052a(z);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m38106dt(boolean z) {
        if (this.f36731p == z) {
            return;
        }
        this.f36731p = z;
        C7479dt c7479dt = this.f36708c;
        if (c7479dt != null) {
            c7479dt.mo31897vf(z);
        }
    }

    /* JADX INFO: renamed from: g */
    public C8307jq m38110g() {
        C8317w c8317w = this.f36711dt;
        if (c8317w != null) {
            return c8317w.m38065t();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public void m38116i(boolean z) {
        this.f36712e = z;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m38109fo() {
        return this.f36712e;
    }

    /* JADX INFO: renamed from: vf */
    private void m38085vf(Context context) {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            return;
        }
        C7479dt c7479dt = this.f36708c;
        if (c7479dt != null) {
            m38091vf(c7479dt);
        }
        C7479dt c7479dt2 = new C7479dt(this, C8329cp.m38223vf(c8317w), c8317w.m38057h(), c8317w, context);
        this.f36708c = c7479dt2;
        if (this.f36731p) {
            c7479dt2.mo31897vf(true);
        }
        this.f36708c.m31893a(this.f36739tn);
    }

    /* JADX INFO: renamed from: vf */
    private void m38091vf(C7479dt c7479dt) {
        if (c7479dt != null) {
            c7479dt.m31969t();
            List<AbstractC7487t> listM31894h = c7479dt.m31894h();
            if (listM31894h != null) {
                for (AbstractC7487t abstractC7487t : listM31894h) {
                    if (abstractC7487t instanceof C7479dt) {
                        m38091vf((C7479dt) abstractC7487t);
                    } else if (abstractC7487t != null) {
                        abstractC7487t.m31969t();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m38163z() {
        if (this.f36719i.isRunning()) {
            this.f36719i.cancel();
            if (!isVisible()) {
                this.f36716g = a.NONE;
            }
        }
        this.f36711dt = null;
        C7479dt c7479dt = this.f36708c;
        if (c7479dt != null) {
            m38091vf(c7479dt);
        }
        this.f36708c = null;
        this.f36723l = null;
        this.f36719i.m36319y();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: w */
    public void m38157w(boolean z) {
        this.f36744y = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f36722k) {
            return;
        }
        this.f36722k = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i) {
        this.f36730ot = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f36730ot;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        C8090w.m36330a("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C8306i.m37978vf("Drawable#draw");
        try {
            if (this.f36742ww) {
                m38087vf(canvas, this.f36708c);
            } else {
                m38086vf(canvas);
            }
        } catch (Throwable th) {
            C8090w.m36331a("Lottie crashed in draw!", th);
        }
        this.f36722k = false;
        C8306i.m37975a("Drawable#draw");
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m38119l();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public void stop() {
        m38118ju();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m38127p();
    }

    @MainThread
    /* JADX INFO: renamed from: l */
    public void m38119l() {
        if (this.f36708c == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.6
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w) {
                    C8318y.this.m38119l();
                }
            });
            return;
        }
        m38082r();
        if (m38083s() || m38101cp() == 0) {
            if (isVisible()) {
                this.f36719i.m36320z();
                this.f36716g = a.NONE;
            } else {
                this.f36716g = a.PLAY;
            }
        }
        if (m38083s()) {
            return;
        }
        m38132t((int) (m38102cz() < 0.0f ? m38120lg() : m38129qa()));
        this.f36719i.m36308l();
        if (isVisible()) {
            return;
        }
        this.f36716g = a.NONE;
    }

    @MainThread
    /* JADX INFO: renamed from: ju */
    public void m38118ju() {
        this.f36715fo.clear();
        this.f36719i.m36308l();
        if (isVisible()) {
            return;
        }
        this.f36716g = a.NONE;
    }

    @MainThread
    /* JADX INFO: renamed from: h */
    public void m38112h() {
        if (this.f36708c == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.7
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w) {
                    C8318y.this.m38112h();
                }
            });
            return;
        }
        m38082r();
        if (m38083s() || m38101cp() == 0) {
            if (isVisible()) {
                this.f36719i.m36305h();
                this.f36716g = a.NONE;
            } else {
                this.f36716g = a.RESUME;
            }
        }
        if (m38083s()) {
            return;
        }
        m38132t((int) (m38102cz() < 0.0f ? m38120lg() : m38129qa()));
        this.f36719i.m36308l();
        if (isVisible()) {
            return;
        }
        this.f36716g = a.NONE;
    }

    /* JADX INFO: renamed from: vf */
    public void m38141vf(final int i) {
        if (this.f36711dt == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.8
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w) {
                    C8318y.this.m38141vf(i);
                }
            });
        } else {
            this.f36719i.m36316vf(i);
        }
    }

    /* JADX INFO: renamed from: lg */
    public float m38120lg() {
        return this.f36719i.m36309lg();
    }

    /* JADX INFO: renamed from: vf */
    public void m38140vf(final float f) {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.9
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w2) {
                    C8318y.this.m38140vf(f);
                }
            });
        } else {
            m38141vf((int) C8085g.m36286vf(c8317w.m38074w(), this.f36711dt.m38063mj(), f));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38095a(final int i) {
        if (this.f36711dt == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.10
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w) {
                    C8318y.this.m38095a(i);
                }
            });
        } else {
            this.f36719i.m36300a(i + 0.99f);
        }
    }

    /* JADX INFO: renamed from: qa */
    public float m38129qa() {
        return this.f36719i.m36311qa();
    }

    /* JADX INFO: renamed from: a */
    public void m38094a(final float f) {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.11
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w2) {
                    C8318y.this.m38094a(f);
                }
            });
        } else {
            this.f36719i.m36300a(C8085g.m36286vf(c8317w.m38074w(), this.f36711dt.m38063mj(), f));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38098a(final String str) {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.12
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w2) {
                    C8318y.this.m38098a(str);
                }
            });
            return;
        }
        C9751mj c9751mjM38066t = c8317w.m38066t(str);
        if (c9751mjM38066t == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
        m38141vf((int) c9751mjM38066t.f43859vf);
    }

    /* JADX INFO: renamed from: t */
    public void m38133t(final String str) {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.13
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w2) {
                    C8318y.this.m38133t(str);
                }
            });
            return;
        }
        C9751mj c9751mjM38066t = c8317w.m38066t(str);
        if (c9751mjM38066t == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
        m38095a((int) (c9751mjM38066t.f43859vf + c9751mjM38066t.f43857a));
    }

    /* JADX INFO: renamed from: dt */
    public void m38105dt(final String str) {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.2
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w2) {
                    C8318y.this.m38105dt(str);
                }
            });
            return;
        }
        C9751mj c9751mjM38066t = c8317w.m38066t(str);
        if (c9751mjM38066t == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
        int i = (int) c9751mjM38066t.f43859vf;
        m38142vf(i, ((int) c9751mjM38066t.f43857a) + i);
    }

    /* JADX INFO: renamed from: vf */
    public void m38142vf(final int i, final int i2) {
        if (this.f36711dt == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.3
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w) {
                    C8318y.this.m38142vf(i, i2);
                }
            });
        } else {
            this.f36719i.m36315vf(i, i2 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m38131t(float f) {
        this.f36719i.m36312t(f);
    }

    /* JADX INFO: renamed from: cz */
    public float m38102cz() {
        return this.f36719i.m36303fo();
    }

    /* JADX INFO: renamed from: vf */
    public void m38144vf(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f36719i.addUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: a */
    public void m38097a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f36719i.removeUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: jq */
    public void m38117jq() {
        this.f36719i.removeAllUpdateListeners();
        this.f36719i.addUpdateListener(this.f36746z);
    }

    /* JADX INFO: renamed from: vf */
    public void m38143vf(Animator.AnimatorListener animatorListener) {
        this.f36719i.addListener(animatorListener);
    }

    /* JADX INFO: renamed from: a */
    public void m38096a(Animator.AnimatorListener animatorListener) {
        this.f36719i.removeListener(animatorListener);
    }

    /* JADX INFO: renamed from: tn */
    public void m38136tn() {
        this.f36719i.removeAllListeners();
    }

    /* JADX INFO: renamed from: t */
    public void m38132t(final int i) {
        if (this.f36711dt == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.4
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w) {
                    C8318y.this.m38132t(i);
                }
            });
        } else {
            this.f36719i.m36314vf(i);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m38100c() {
        return (int) this.f36719i.m36310mj();
    }

    /* JADX INFO: renamed from: dt */
    public void m38103dt(final float f) {
        if (this.f36711dt == null) {
            this.f36715fo.add(new vf() { // from class: com.byazt.if.y.5
                @Override // com.byazt.p433if.C8318y.vf
                /* JADX INFO: renamed from: vf */
                public void mo38164vf(C8317w c8317w) {
                    C8318y.this.m38103dt(f);
                }
            });
            return;
        }
        C8306i.m37978vf("Drawable#setProgress");
        this.f36719i.m36314vf(this.f36711dt.m38067vf(f));
        C8306i.m37975a("Drawable#setProgress");
    }

    /* JADX INFO: renamed from: dt */
    public void m38104dt(int i) {
        this.f36719i.setRepeatMode(i);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: ot */
    public int m38126ot() {
        return this.f36719i.getRepeatMode();
    }

    /* JADX INFO: renamed from: i */
    public void m38115i(int i) {
        this.f36719i.setRepeatCount(i);
    }

    /* JADX INFO: renamed from: cp */
    public int m38101cp() {
        return this.f36719i.getRepeatCount();
    }

    /* JADX INFO: renamed from: p */
    public boolean m38127p() {
        ChoreographerFrameCallbackC8087mj choreographerFrameCallbackC8087mj = this.f36719i;
        if (choreographerFrameCallbackC8087mj == null) {
            return false;
        }
        return choreographerFrameCallbackC8087mj.isRunning();
    }

    /* JADX INFO: renamed from: e */
    public boolean m38108e() {
        if (isVisible()) {
            return this.f36719i.isRunning();
        }
        a aVar = this.f36716g;
        return aVar == a.PLAY || aVar == a.RESUME;
    }

    /* JADX INFO: renamed from: s */
    private boolean m38083s() {
        return this.f36741w || this.f36727mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m38150vf(Boolean bool) {
        this.f36741w = bool.booleanValue();
    }

    /* JADX INFO: renamed from: mj */
    public void m38124mj(boolean z) {
        this.f36727mj = z;
    }

    /* JADX INFO: renamed from: y */
    public void m38160y(boolean z) {
        this.f36719i.m36313t(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m38146vf(InterfaceC8302dt interfaceC8302dt) {
        this.f36718h = interfaceC8302dt;
        C11168a c11168a = this.f36723l;
        if (c11168a != null) {
            c11168a.m54823vf(interfaceC8302dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38148vf(C8314t c8314t) {
        this.f36706a = c8314t;
        C11169vf c11169vf = this.f36724lg;
        if (c11169vf != null) {
            c11169vf.m54828vf(c8314t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38152vf(Map<String, Typeface> map) {
        if (map == this.f36734qa) {
            return;
        }
        this.f36734qa = map;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: vf */
    public void m38145vf(C8300c c8300c) {
        this.f36737t = c8300c;
    }

    /* JADX INFO: renamed from: pw */
    public C8300c m38128pw() {
        return this.f36737t;
    }

    /* JADX INFO: renamed from: ww */
    public boolean m38159ww() {
        return this.f36734qa == null && this.f36737t == null && this.f36711dt.m38062lg().size() > 0;
    }

    /* JADX INFO: renamed from: td */
    public C8317w m38135td() {
        return this.f36711dt;
    }

    /* JADX INFO: renamed from: yz */
    public void m38162yz() {
        this.f36715fo.clear();
        this.f36719i.cancel();
        if (isVisible()) {
            return;
        }
        this.f36716g = a.NONE;
    }

    /* JADX INFO: renamed from: mg */
    public void m38121mg() {
        this.f36715fo.clear();
        this.f36719i.m36307ju();
        if (isVisible()) {
            return;
        }
        this.f36716g = a.NONE;
    }

    /* JADX INFO: renamed from: gn */
    public float m38111gn() {
        return this.f36719i.m36318w();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            return -1;
        }
        return c8317w.m38054dt().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            return -1;
        }
        return c8317w.m38054dt().height();
    }

    /* JADX INFO: renamed from: vf */
    public Bitmap m38137vf(String str, Bitmap bitmap) {
        C11168a c11168aM38092xj = m38092xj();
        if (c11168aM38092xj == null) {
            C8090w.m36330a("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap bitmapM54822vf = c11168aM38092xj.m54822vf(str, bitmap);
        invalidateSelf();
        return bitmapM54822vf;
    }

    /* JADX INFO: renamed from: i */
    public Bitmap m38113i(String str) {
        C11168a c11168aM38092xj = m38092xj();
        if (c11168aM38092xj != null) {
            return c11168aM38092xj.m54821vf(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public C8304g m38156w(String str) {
        C8317w c8317w = this.f36711dt;
        if (c8317w == null) {
            return null;
        }
        return c8317w.m38053cz().get(str);
    }

    /* JADX INFO: renamed from: xj */
    private C11168a m38092xj() {
        C11168a c11168a = this.f36723l;
        if (c11168a != null && !c11168a.m54824vf(getContext())) {
            this.f36723l = null;
        }
        if (this.f36723l == null) {
            this.f36723l = new C11168a(getCallback(), this.f36721ju, this.f36718h, this.f36711dt.m38053cz());
        }
        return this.f36723l;
    }

    /* JADX INFO: renamed from: vf */
    public Typeface m38138vf(C9752t c9752t) {
        Map<String, Typeface> map = this.f36734qa;
        if (map != null) {
            String strM46991vf = c9752t.m46991vf();
            if (map.containsKey(strM46991vf)) {
                return map.get(strM46991vf);
            }
            String strM46988a = c9752t.m46988a();
            if (map.containsKey(strM46988a)) {
                return map.get(strM46988a);
            }
            String str = c9752t.m46991vf() + "-" + c9752t.m46990t();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C11169vf c11169vfM38080fj = m38080fj();
        if (c11169vfM38080fj != null) {
            return c11169vfM38080fj.m54827vf(c9752t);
        }
        return null;
    }

    /* JADX INFO: renamed from: fj */
    private C11169vf m38080fj() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f36724lg == null) {
            C11169vf c11169vf = new C11169vf(getCallback(), this.f36706a);
            this.f36724lg = c11169vf;
            String str = this.f36740vf;
            if (str != null) {
                c11169vf.m54829vf(str);
            }
        }
        return this.f36724lg;
    }

    /* JADX INFO: renamed from: mj */
    public void m38123mj(String str) {
        this.f36740vf = str;
        C11169vf c11169vfM38080fj = m38080fj();
        if (c11169vfM38080fj != null) {
            c11169vfM38080fj.m54829vf(str);
        }
    }

    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            a aVar = this.f36716g;
            if (aVar == a.PLAY) {
                m38119l();
            } else if (aVar == a.RESUME) {
                m38112h();
            }
        } else if (this.f36719i.isRunning()) {
            m38121mg();
            this.f36716g = a.RESUME;
        } else if (!z3) {
            this.f36716g = a.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: vf */
    private void m38086vf(Canvas canvas) {
        C7479dt c7479dt = this.f36708c;
        C8317w c8317w = this.f36711dt;
        if (c7479dt == null || c8317w == null) {
            return;
        }
        this.f36738td.reset();
        if (!getBounds().isEmpty()) {
            this.f36738td.preScale(r2.width() / c8317w.m38054dt().width(), r2.height() / c8317w.m38054dt().height());
            this.f36738td.preTranslate(r2.left, r2.top);
        }
        c7479dt.mo31972vf(canvas, this.f36738td, this.f36730ot);
    }

    /* JADX INFO: renamed from: n */
    public RectF m38125n() {
        return this.f36732po;
    }

    /* JADX INFO: renamed from: vf */
    private void m38087vf(Canvas canvas, C7479dt c7479dt) {
        if (this.f36711dt == null || c7479dt == null) {
            return;
        }
        m38081po();
        canvas.getMatrix(this.f36707ab);
        canvas.getClipBounds(this.f36717gn);
        m38088vf(this.f36717gn, this.f36729n);
        this.f36707ab.mapRect(this.f36729n);
        m38090vf(this.f36729n, this.f36717gn);
        if (this.f36739tn) {
            this.f36732po.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c7479dt.mo31896vf(this.f36732po, (Matrix) null, false);
        }
        this.f36707ab.mapRect(this.f36732po);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m38089vf(this.f36732po, fWidth, fHeight);
        if (!m38079ab()) {
            RectF rectF = this.f36732po;
            Rect rect = this.f36717gn;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.f36732po.width());
        int iCeil2 = (int) Math.ceil(this.f36732po.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        m38078a(iCeil, iCeil2);
        if (this.f36722k) {
            this.f36738td.set(this.f36707ab);
            this.f36738td.preScale(fWidth, fHeight);
            Matrix matrix = this.f36738td;
            RectF rectF2 = this.f36732po;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f36745yz.eraseColor(0);
            c7479dt.mo31972vf(this.f36726mg, this.f36738td, this.f36730ot);
            this.f36707ab.invert(this.f36728mp);
            this.f36728mp.mapRect(this.f36714fj, this.f36732po);
            m38090vf(this.f36714fj, this.f36743xj);
        }
        this.f36736s.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f36745yz, this.f36736s, this.f36743xj, this.f36735r);
    }

    /* JADX INFO: renamed from: po */
    private void m38081po() {
        if (this.f36726mg != null) {
            return;
        }
        this.f36726mg = new Canvas();
        this.f36732po = new RectF();
        this.f36707ab = new Matrix();
        this.f36728mp = new Matrix();
        this.f36717gn = new Rect();
        this.f36729n = new RectF();
        this.f36735r = new C7048vf();
        this.f36736s = new Rect();
        this.f36743xj = new Rect();
        this.f36714fj = new RectF();
    }

    /* JADX INFO: renamed from: a */
    private void m38078a(int i, int i2) {
        Bitmap bitmap = this.f36745yz;
        if (bitmap == null || bitmap.getWidth() < i || this.f36745yz.getHeight() < i2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.f36745yz = bitmapCreateBitmap;
            this.f36726mg.setBitmap(bitmapCreateBitmap);
            this.f36722k = true;
            return;
        }
        if (this.f36745yz.getWidth() > i || this.f36745yz.getHeight() > i2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f36745yz, 0, 0, i, i2);
            this.f36745yz = bitmapCreateBitmap2;
            this.f36726mg.setBitmap(bitmapCreateBitmap2);
            this.f36722k = true;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m38090vf(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: vf */
    private void m38088vf(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: vf */
    private void m38089vf(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    /* JADX INFO: renamed from: ab */
    private boolean m38079ab() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        return (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren();
    }
}
