package com.byazt.p433if;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.byazt.cpd.InterfaceC7410a;
import com.byazt.cpd.InterfaceC7411vf;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p320dd.C7479dt;
import com.byazt.p320dd.C7485l;
import com.byazt.p320dd.C7489w;
import com.byazt.p361fa.C7739dt;
import com.byazt.p361fa.C7744vf;
import com.byazt.p361fa.C7745w;
import com.byazt.p361fa.InterfaceC7740g;
import com.byazt.p361fa.InterfaceC7742mj;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8090w;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p433if.C8317w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.MainThread;
import com.bytedance.component.sdk.annotation.RawRes;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 528})
public class LottieAnimationView extends ImageView {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC8303fo<Throwable> f36440a = new InterfaceC8303fo<Throwable>() { // from class: com.byazt.if.LottieAnimationView.1
        @Override // com.byazt.p433if.InterfaceC8303fo
        /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo37941vf(Throwable th) {
            if (C8084fo.m36278vf(th)) {
                C8090w.m36333vf("Unable to load composition.", th);
            } else {
                C8090w.m36333vf("Unable to parse composition:", th);
            }
        }
    };

    /* JADX INFO: renamed from: vf */
    public static final String f36441vf = "LottieAnimationView";

    /* JADX INFO: renamed from: ab */
    public int f36442ab;

    /* JADX INFO: renamed from: bp */
    public int f36443bp;

    /* JADX INFO: renamed from: c */
    public AbstractC7487t f36444c;

    /* JADX INFO: renamed from: cp */
    public final RectF f36445cp;

    /* JADX INFO: renamed from: cz */
    public final Handler f36446cz;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC8303fo<Throwable> f36447dt;

    /* JADX INFO: renamed from: e */
    public InterfaceC7410a f36448e;

    /* JADX INFO: renamed from: f */
    public String f36449f;

    /* JADX INFO: renamed from: fj */
    public int f36450fj;

    /* JADX INFO: renamed from: fo */
    public boolean f36451fo;

    /* JADX INFO: renamed from: g */
    @RawRes
    public int f36452g;

    /* JADX INFO: renamed from: gn */
    public final Runnable f36453gn;

    /* JADX INFO: renamed from: h */
    public final Set<Object> f36454h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8303fo<Throwable> f36455i;

    /* JADX INFO: renamed from: jq */
    public final Handler f36456jq;

    /* JADX INFO: renamed from: ju */
    public final Set<EnumC8296dt> f36457ju;

    /* JADX INFO: renamed from: k */
    public int f36458k;

    /* JADX INFO: renamed from: l */
    public boolean f36459l;

    /* JADX INFO: renamed from: lg */
    public C8308ju<C8317w> f36460lg;

    /* JADX INFO: renamed from: m */
    public JSONArray f36461m;

    /* JADX INFO: renamed from: mg */
    public volatile int f36462mg;

    /* JADX INFO: renamed from: mj */
    public final C8318y f36463mj;

    /* JADX INFO: renamed from: mp */
    public int f36464mp;

    /* JADX INFO: renamed from: n */
    public C7489w f36465n;

    /* JADX INFO: renamed from: oi */
    public final Runnable f36466oi;

    /* JADX INFO: renamed from: ot */
    public final RectF f36467ot;

    /* JADX INFO: renamed from: p */
    public final InterfaceC7411vf f36468p;

    /* JADX INFO: renamed from: po */
    public int f36469po;

    /* JADX INFO: renamed from: pw */
    public volatile boolean f36470pw;

    /* JADX INFO: renamed from: qa */
    public C8317w f36471qa;

    /* JADX INFO: renamed from: r */
    public List<C7489w> f36472r;

    /* JADX INFO: renamed from: s */
    public C7485l f36473s;

    /* JADX INFO: renamed from: sh */
    public InterfaceC8295a f36474sh;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8303fo<C8317w> f36475t;

    /* JADX INFO: renamed from: td */
    public Handler f36476td;

    /* JADX INFO: renamed from: tn */
    public InterfaceC8191a f36477tn;

    /* JADX INFO: renamed from: w */
    public int f36478w;

    /* JADX INFO: renamed from: ww */
    public int f36479ww;

    /* JADX INFO: renamed from: xj */
    public List<C7485l> f36480xj;

    /* JADX INFO: renamed from: y */
    public String f36481y;

    /* JADX INFO: renamed from: yq */
    public InterfaceC8298vf f36482yq;

    /* JADX INFO: renamed from: yz */
    public long f36483yz;

    /* JADX INFO: renamed from: z */
    public boolean f36484z;

    /* JADX INFO: renamed from: com.byazt.if.LottieAnimationView$a */
    public interface InterfaceC8295a {
        /* JADX INFO: renamed from: vf */
        void mo30646vf(String str, JSONArray jSONArray);
    }

    /* JADX INFO: renamed from: com.byazt.if.LottieAnimationView$dt */
    public enum EnumC8296dt {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* JADX INFO: renamed from: com.byazt.if.LottieAnimationView$vf */
    public interface InterfaceC8298vf {
        /* JADX INFO: renamed from: a */
        void mo30649a(Map<String, Object> map);

        /* JADX INFO: renamed from: vf */
        void mo30650vf(Map<String, Object> map);
    }

    /* JADX INFO: renamed from: dt */
    public static /* synthetic */ int m37860dt(LottieAnimationView lottieAnimationView) {
        int i = lottieAnimationView.f36479ww;
        lottieAnimationView.f36479ww = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: ot */
    public static /* synthetic */ int m37880ot(LottieAnimationView lottieAnimationView) {
        int i = lottieAnimationView.f36450fj;
        lottieAnimationView.f36450fj = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m37912vf(final C8317w c8317w, C7739dt c7739dt) {
        C7745w.m33854vf().m33870vf(c7739dt, new InterfaceC7742mj() { // from class: com.byazt.if.LottieAnimationView.10
            @Override // com.byazt.p361fa.InterfaceC7742mj
            /* JADX INFO: renamed from: vf */
            public void mo33842vf(C7739dt c7739dt2) {
                LottieAnimationView.this.setComposition(c8317w);
            }

            @Override // com.byazt.p361fa.InterfaceC7742mj
            /* JADX INFO: renamed from: vf */
            public void mo33843vf(C7739dt c7739dt2, int i, String str) {
                LottieAnimationView.this.m37901vf(i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m37901vf(int i, String str) {
        m37913vf(new Exception("Lottie zip download failed, errorCode: " + i + ", errorDesc: " + str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m37913vf(Throwable th) {
        int i = this.f36478w;
        if (i != 0) {
            setImageResource(i);
        }
        InterfaceC8303fo<Throwable> interfaceC8303fo = this.f36455i;
        if (interfaceC8303fo == null) {
            interfaceC8303fo = f36440a;
        }
        interfaceC8303fo.mo37941vf(th);
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f36475t = new InterfaceC8303fo<C8317w>() { // from class: com.byazt.if.LottieAnimationView.9
            @Override // com.byazt.p433if.InterfaceC8303fo
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo37941vf(C8317w c8317w) {
                C8317w.a aVarM38061l = c8317w.m38061l();
                C7739dt c7739dt = aVarM38061l != null ? aVarM38061l.f36679y : null;
                if (c7739dt != null && !C7745w.m33854vf().m33866t()) {
                    LottieAnimationView.this.m37912vf(c8317w, c7739dt);
                } else {
                    LottieAnimationView.this.setComposition(c8317w);
                }
            }
        };
        this.f36447dt = new InterfaceC8303fo<Throwable>() { // from class: com.byazt.if.LottieAnimationView.11
            @Override // com.byazt.p433if.InterfaceC8303fo
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo37941vf(Throwable th) {
                LottieAnimationView.this.m37913vf(th);
            }
        };
        this.f36478w = 0;
        this.f36463mj = new C8318y(this);
        this.f36451fo = false;
        this.f36484z = false;
        this.f36459l = true;
        this.f36457ju = new HashSet();
        this.f36454h = new HashSet();
        this.f36446cz = new Handler(Looper.getMainLooper());
        this.f36456jq = new Handler(Looper.getMainLooper());
        this.f36467ot = new RectF();
        this.f36445cp = new RectF();
        this.f36468p = new InterfaceC7411vf() { // from class: com.byazt.if.LottieAnimationView.12
            @Override // com.byazt.cpd.InterfaceC7411vf
            /* JADX INFO: renamed from: vf */
            public void mo31193vf() {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.m37905vf(lottieAnimationView.f36444c);
            }
        };
        this.f36470pw = false;
        this.f36479ww = 0;
        this.f36483yz = 0L;
        this.f36462mg = 0;
        this.f36453gn = new Runnable() { // from class: com.byazt.if.LottieAnimationView.6
            @Override // java.lang.Runnable
            public void run() {
                LottieAnimationView.this.m37877lg();
                if (LottieAnimationView.this.f36462mg == 0) {
                    return;
                }
                if (LottieAnimationView.this.isShown()) {
                    if (LottieAnimationView.this.f36462mg == 1) {
                        LottieAnimationView.this.f36462mg = 2;
                        LottieAnimationView.this.m37859cz();
                        return;
                    }
                    return;
                }
                if (LottieAnimationView.this.f36462mg == 2) {
                    LottieAnimationView.this.f36462mg = 1;
                    LottieAnimationView.this.m37871jq();
                }
            }
        };
        this.f36466oi = new Runnable() { // from class: com.byazt.if.LottieAnimationView.7
            @Override // java.lang.Runnable
            public void run() {
                C8826qa.m41136vf("TMe", "--==--- timer callback, timer: " + LottieAnimationView.this.f36450fj + ", " + LottieAnimationView.this.f36469po);
                if (LottieAnimationView.this.f36450fj <= LottieAnimationView.this.f36469po) {
                    LottieAnimationView.this.f36462mg = 0;
                    LottieAnimationView.this.m37885qa();
                    if (LottieAnimationView.this.f36442ab >= 0 && LottieAnimationView.this.f36464mp >= 0) {
                        C8826qa.m41136vf("TMe", "--==--- timer end, play anim, startframe: " + LottieAnimationView.this.f36442ab);
                        LottieAnimationView.this.m37923a();
                        LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                        lottieAnimationView.setFrame(lottieAnimationView.f36442ab);
                        LottieAnimationView.this.m37934vf(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.if.LottieAnimationView.7.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                if (LottieAnimationView.this.getFrame() < LottieAnimationView.this.f36464mp - 1 || LottieAnimationView.this.getFrame() >= LottieAnimationView.this.f36464mp + 2) {
                                    return;
                                }
                                C8826qa.m41136vf("TMe", "--==--- timer end, play anim, endframe: " + LottieAnimationView.this.f36464mp);
                                LottieAnimationView.this.m37925a(this);
                                LottieAnimationView.this.m37929mj();
                            }
                        });
                    } else {
                        C8826qa.m41136vf("TMe", "--==--- timer end, frame invalid: " + LottieAnimationView.this.f36442ab + SymbolExpUtil.SYMBOL_COMMA + LottieAnimationView.this.f36464mp);
                    }
                    if ((!TextUtils.isEmpty(LottieAnimationView.this.f36449f) || (LottieAnimationView.this.f36461m != null && LottieAnimationView.this.f36461m.length() > 0)) && LottieAnimationView.this.f36474sh != null) {
                        LottieAnimationView.this.f36474sh.mo30646vf(LottieAnimationView.this.f36449f, LottieAnimationView.this.f36461m);
                        return;
                    }
                    return;
                }
                LottieAnimationView.m37880ot(LottieAnimationView.this);
                LottieAnimationView.this.m37891tn();
                LottieAnimationView.this.invalidate();
                LottieAnimationView.this.m37859cz();
            }
        };
        m37920y();
    }

    /* JADX INFO: renamed from: y */
    private void m37920y() {
        setSaveEnabled(false);
        this.f36459l = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        m37900vf(0.0f, false);
        m37939vf(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        this.f36463mj.m38150vf(Boolean.valueOf(C8084fo.m36266vf(getContext()) != 0.0f));
        m37867g();
        m37865fo();
        m37876l();
    }

    public void setAutoPlay(boolean z) {
        this.f36484z = z;
    }

    /* JADX INFO: renamed from: g */
    private void m37867g() {
        m37933vf(new Animator.AnimatorListener() { // from class: com.byazt.if.LottieAnimationView.13
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LottieAnimationView.this.m37924a(this);
                LottieAnimationView.this.m37868h();
                LottieAnimationView.this.m37922z();
            }
        });
    }

    /* JADX INFO: renamed from: fo */
    private void m37865fo() {
        m37934vf(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.if.LottieAnimationView.14
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Map<String, Object> map;
                int i;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < 0.98f) {
                    return;
                }
                LottieAnimationView.m37860dt(LottieAnimationView.this);
                C8317w.a globalConfig = LottieAnimationView.this.getGlobalConfig();
                if (globalConfig != null && (i = globalConfig.f36673dt) > 0 && i > LottieAnimationView.this.f36479ww) {
                    LottieAnimationView.this.m37868h();
                    LottieAnimationView.this.m37932vf();
                    LottieAnimationView.this.setProgress(0.0f);
                    return;
                }
                LottieAnimationView.this.m37925a(this);
                if (LottieAnimationView.this.f36482yq != null) {
                    if (globalConfig == null || (map = globalConfig.f36676t) == null) {
                        map = null;
                    }
                    LottieAnimationView.this.f36482yq.mo30649a(map);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m37922z() {
        final C8317w.a globalConfig = getGlobalConfig();
        if (globalConfig == null || globalConfig.f36674i <= 0) {
            return;
        }
        if (TextUtils.isEmpty(globalConfig.f36678w) && globalConfig.f36675mj == null) {
            return;
        }
        int maxFrame = globalConfig.f36674i;
        if (maxFrame > getMaxFrame()) {
            maxFrame = (int) getMaxFrame();
        }
        final float maxFrame2 = maxFrame / getMaxFrame();
        m37934vf(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.if.LottieAnimationView.15
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float) || ((Float) animatedValue).floatValue() < maxFrame2) {
                    return;
                }
                LottieAnimationView.this.m37925a(this);
                if (LottieAnimationView.this.f36474sh != null) {
                    InterfaceC8295a interfaceC8295a = LottieAnimationView.this.f36474sh;
                    C8317w.a aVar = globalConfig;
                    interfaceC8295a.mo30646vf(aVar.f36678w, aVar.f36675mj);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m37902vf(long j) {
        Map<String, Object> map;
        C8317w.a globalConfig = getGlobalConfig();
        if (this.f36482yq != null) {
            HashMap map2 = new HashMap();
            map2.put("duration", Long.valueOf(j));
            if (globalConfig != null && (map = globalConfig.f36672a) != null && !map.isEmpty()) {
                map2.putAll(globalConfig.f36672a);
            }
            this.f36482yq.mo30650vf(map2);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m37876l() {
        m37933vf(new Animator.AnimatorListener() { // from class: com.byazt.if.LottieAnimationView.16
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                C8300c c8300cM38128pw;
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - LottieAnimationView.this.f36483yz;
                LottieAnimationView.this.m37924a(this);
                String playDelayedELExpressTimeS = LottieAnimationView.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(playDelayedELExpressTimeS) && (c8300cM38128pw = LottieAnimationView.this.f36463mj.m38128pw()) != null) {
                    try {
                        int i = Integer.parseInt(c8300cM38128pw.mo30647vf(playDelayedELExpressTimeS)) * 1000;
                        if (LottieAnimationView.this.f36483yz > 0) {
                            long jElapsedRealtime2 = (LottieAnimationView.this.f36483yz + ((long) i)) - SystemClock.elapsedRealtime();
                            C8826qa.m41136vf("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(jElapsedRealtime2)));
                            if (jElapsedRealtime2 > 0) {
                                LottieAnimationView.this.m37929mj();
                                LottieAnimationView.this.setVisibility(8);
                                if (LottieAnimationView.this.f36476td == null) {
                                    LottieAnimationView.this.f36476td = new Handler(Looper.getMainLooper());
                                }
                                LottieAnimationView.this.f36476td.removeCallbacksAndMessages(null);
                                LottieAnimationView.this.f36476td.postDelayed(new Runnable() { // from class: com.byazt.if.LottieAnimationView.16.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C8826qa.m41136vf("TMe", "--==-- lottie real start play");
                                        LottieAnimationView.this.setVisibility(0);
                                        LottieAnimationView.this.m37932vf();
                                        LottieAnimationView.this.m37902vf(jElapsedRealtime);
                                    }
                                }, jElapsedRealtime2);
                                return;
                            }
                        }
                    } catch (NumberFormatException e) {
                        C8826qa.m41139vf(e);
                    }
                }
                LottieAnimationView.this.m37902vf(jElapsedRealtime);
            }
        });
    }

    public void setVideoStats(InterfaceC8191a interfaceC8191a) {
        this.f36477tn = interfaceC8191a;
    }

    public InterfaceC8191a getVideoStats() {
        return this.f36477tn;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        m37873ju();
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m37873ju();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m37873ju();
        super.setImageBitmap(bitmap);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        C8318y c8318y;
        if (!this.f36451fo && drawable == (c8318y = this.f36463mj) && c8318y.m38127p()) {
            m37929mj();
        } else if (!this.f36451fo && (drawable instanceof C8318y)) {
            C8318y c8318y2 = (C8318y) drawable;
            if (c8318y2.m38127p()) {
                c8318y2.m38121mg();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof C8318y) && ((C8318y) drawable).m38122mj() == EnumC8315tn.SOFTWARE) {
            this.f36463mj.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C8318y c8318y = this.f36463mj;
        if (drawable2 == c8318y) {
            super.invalidateDrawable(c8318y);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        C8317w c8317wM38135td;
        C8318y c8318y = this.f36463mj;
        if (c8318y == null || (c8317wM38135td = c8318y.m38135td()) == null) {
            return null;
        }
        return c8317wM38135td.m38056g();
    }

    /* JADX INFO: renamed from: vf */
    private C8304g m37898vf(String str) {
        C8318y c8318y;
        C8317w c8317wM38135td;
        Map<String, C8304g> mapM38053cz;
        if (TextUtils.isEmpty(str) || (c8318y = this.f36463mj) == null || (c8317wM38135td = c8318y.m38135td()) == null || (mapM38053cz = c8317wM38135td.m38053cz()) == null) {
            return null;
        }
        return mapM38053cz.get(str);
    }

    private C8317w.vf getArea() {
        C8317w c8317wM38135td;
        C8318y c8318y = this.f36463mj;
        if (c8318y == null || (c8317wM38135td = c8318y.m38135td()) == null) {
            return null;
        }
        return c8317wM38135td.m38055fo();
    }

    private C8317w.t getGlobalEvent() {
        C8317w c8317wM38135td;
        C8318y c8318y = this.f36463mj;
        if (c8318y == null || (c8317wM38135td = c8318y.m38135td()) == null) {
            return null;
        }
        return c8317wM38135td.m38076z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C8317w.a getGlobalConfig() {
        C8317w c8317wM38135td;
        C8318y c8318y = this.f36463mj;
        if (c8318y == null || (c8317wM38135td = c8318y.m38135td()) == null) {
            return null;
        }
        return c8317wM38135td.m38061l();
    }

    /* JADX INFO: renamed from: vf */
    private void m37914vf(int[][] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        try {
            int[] iArr2 = iArr[0];
            int i = iArr2[0];
            final int i2 = iArr2[1];
            if (i < 0 || i2 < 0) {
                return;
            }
            C8826qa.m41136vf("TMe", "--==--- inel enter, play anim, startframe: " + i);
            m37871jq();
            m37932vf();
            setFrame(i);
            m37934vf(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.if.LottieAnimationView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    if (LottieAnimationView.this.getFrame() < i2 - 1 || LottieAnimationView.this.getFrame() >= i2 + 2) {
                        return;
                    }
                    C8826qa.m41136vf("TMe", "--==--- inel enter, play anim end, endframe: " + i2 + ", realFrame: " + LottieAnimationView.this.getFrame());
                    LottieAnimationView.this.m37925a(this);
                    LottieAnimationView.this.m37929mj();
                }
            });
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m37911vf(C8317w.vf vfVar) {
        vfVar.f36700i = C8084fo.m36268vf("x", vfVar.f36703vf, getWidth());
        vfVar.f36704w = C8084fo.m36268vf("y", vfVar.f36698a, getHeight());
        vfVar.f36701mj = C8084fo.m36268vf((String) null, vfVar.f36702t, getWidth());
        vfVar.f36705y = C8084fo.m36268vf((String) null, vfVar.f36699dt, getHeight());
    }

    /* JADX INFO: renamed from: vf */
    private boolean m37916vf(C8304g c8304g) {
        if (c8304g != null) {
            if (!TextUtils.isEmpty(c8304g.m37959mj())) {
                return true;
            }
            if (c8304g.m37953g() != null && c8304g.m37953g().length() > 0) {
                return true;
            }
            if ((c8304g.m37965y() != null && c8304g.m37965y().length > 0) || !TextUtils.isEmpty(c8304g.m37960qa())) {
                return true;
            }
        }
        C8317w.t globalEvent = getGlobalEvent();
        if (globalEvent == null) {
            return false;
        }
        if (!TextUtils.isEmpty(globalEvent.f36697vf)) {
            return true;
        }
        JSONArray jSONArray = globalEvent.f36696t;
        if (jSONArray != null && jSONArray.length() > 0) {
            return true;
        }
        int[][] iArr = globalEvent.f36693a;
        return (iArr != null && iArr.length > 0) || !TextUtils.isEmpty(globalEvent.f36695i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r4 <= (r5 + r0.f36705y)) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C8304g c8304gM37898vf;
        int i;
        String str;
        JSONArray jSONArray;
        String str2;
        if (motionEvent.getAction() == 0) {
            C8317w.vf area = getArea();
            if (area != null) {
                if (area.f36700i == -1.0f) {
                    m37911vf(area);
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = area.f36700i;
                if (x >= f && x <= f + area.f36701mj) {
                    float f2 = area.f36704w;
                    if (y >= f2) {
                    }
                }
                C8826qa.m41136vf("TMe", "--==--:width: " + getWidth() + ", height: " + getHeight());
                StringBuilder sb = new StringBuilder("--==--:");
                sb.append(area);
                C8826qa.m41136vf("TMe", sb.toString());
                C8826qa.m41136vf("TMe", "--==--:pintx: " + x + ", pointY: " + y);
                return false;
            }
            AbstractC7487t abstractC7487tM37895vf = m37895vf(motionEvent);
            if (abstractC7487tM37895vf == null || (abstractC7487tM37895vf instanceof C7479dt)) {
                if (getGlobalConfig() == null || getGlobalConfig().f36677vf != 1) {
                    return super.onTouchEvent(motionEvent);
                }
                return false;
            }
            String strM31979z = abstractC7487tM37895vf.m31979z();
            if (strM31979z != null && strM31979z.startsWith("CSJNTP")) {
                return false;
            }
            this.f36444c = abstractC7487tM37895vf;
        }
        AbstractC7487t abstractC7487t = this.f36444c;
        if (abstractC7487t != null && (c8304gM37898vf = m37898vf(abstractC7487t.m31968mj())) != null && m37916vf(c8304gM37898vf)) {
            if (this.f36448e != null) {
                AbstractC7487t abstractC7487t2 = this.f36444c;
                String strM31979z2 = abstractC7487t2.m31979z();
                C8317w.t globalEvent = getGlobalEvent();
                if (globalEvent != null) {
                    String str3 = globalEvent.f36697vf;
                    JSONArray jSONArray2 = globalEvent.f36696t;
                    int i2 = globalEvent.f36694dt;
                    str2 = globalEvent.f36695i;
                    i = i2;
                    jSONArray = jSONArray2;
                    str = str3;
                } else {
                    i = 10;
                    str = null;
                    jSONArray = null;
                    str2 = null;
                }
                C8318y c8318y = this.f36463mj;
                if (c8318y != null && c8318y.m38161y()) {
                    abstractC7487t2.mo31896vf(this.f36467ot, abstractC7487t2.m31977w(), true);
                    RectF rectFM38125n = this.f36463mj.m38125n();
                    if (rectFM38125n != null) {
                        m37904vf(this.f36467ot, rectFM38125n);
                    }
                } else {
                    abstractC7487t2.mo31896vf(this.f36445cp, abstractC7487t2.m31977w(), true);
                    m37853a(this.f36467ot, this.f36445cp);
                }
                this.f36448e.mo30653vf(motionEvent, strM31979z2, c8304gM37898vf, str, jSONArray, i, str2, this.f36468p, m37915vf(motionEvent, this.f36467ot));
            }
            int action = motionEvent.getAction();
            if (action == 1 || action == 3) {
                this.f36444c = null;
            }
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m37905vf(AbstractC7487t abstractC7487t) {
        int[][] iArr;
        int[][] iArrM37965y;
        if (abstractC7487t == null) {
            return;
        }
        String strM31979z = abstractC7487t.m31979z();
        if (strM31979z != null && strM31979z.startsWith("CSJCLOSE")) {
            m37871jq();
        }
        C8304g c8304gM37898vf = m37898vf(abstractC7487t.m31968mj());
        if (c8304gM37898vf != null && (iArrM37965y = c8304gM37898vf.m37965y()) != null) {
            m37914vf(iArrM37965y);
        } else {
            if (getGlobalEvent() == null || (iArr = getGlobalEvent().f36693a) == null) {
                return;
            }
            m37914vf(iArr);
        }
    }

    /* JADX INFO: renamed from: vf */
    private AbstractC7487t m37895vf(MotionEvent motionEvent) {
        C7479dt c7479dtM38130t;
        C8318y c8318y = this.f36463mj;
        if (c8318y == null || (c7479dtM38130t = c8318y.m38130t()) == null) {
            return null;
        }
        return m37896vf(c7479dtM38130t, motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    private AbstractC7487t m37896vf(C7479dt c7479dt, MotionEvent motionEvent) {
        AbstractC7487t abstractC7487tM37896vf;
        for (AbstractC7487t abstractC7487t : c7479dt.m31894h()) {
            if (abstractC7487t instanceof C7479dt) {
                if (abstractC7487t.m31965fo() && abstractC7487t.m31978y() > 0.0f) {
                    RectF rectF = new RectF();
                    abstractC7487t.mo31896vf(rectF, abstractC7487t.m31977w(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (abstractC7487tM37896vf = m37896vf((C7479dt) abstractC7487t, motionEvent)) != null) {
                        return abstractC7487tM37896vf;
                    }
                }
            } else if (abstractC7487t.m31965fo() && abstractC7487t.m31978y() > 0.0f) {
                RectF rectF2 = new RectF();
                C8318y c8318y = this.f36463mj;
                if (c8318y != null && c8318y.m38161y()) {
                    abstractC7487t.mo31896vf(rectF2, abstractC7487t.m31977w(), true);
                    RectF rectFM38125n = this.f36463mj.m38125n();
                    if (rectFM38125n != null) {
                        m37904vf(rectF2, rectFM38125n);
                    }
                } else {
                    RectF rectF3 = new RectF();
                    abstractC7487t.mo31896vf(rectF3, abstractC7487t.m31977w(), true);
                    m37853a(rectF2, rectF3);
                }
                if (m37915vf(motionEvent, rectF2)) {
                    return abstractC7487t;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m37915vf(MotionEvent motionEvent, RectF rectF) {
        if (motionEvent != null && rectF != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x >= rectF.left && x <= rectF.right && y >= rectF.top && y <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m37904vf(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = rectF2.width();
        float fHeight = rectF2.height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = C82938.f36511vf[getScaleType().ordinal()];
        if (i == 1) {
            m37903vf(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            m37852a(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            m37887t(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            m37862dt(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF);
    }

    /* JADX INFO: renamed from: com.byazt.if.LottieAnimationView$8 */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, 1492})
    public static /* synthetic */ class C82938 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f36511vf;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f36511vf = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36511vf[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36511vf[ImageView.ScaleType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36511vf[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37853a(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        float fWidth = this.f36463mj.getBounds().width();
        float fHeight = this.f36463mj.getBounds().height();
        if (width == 0.0f || height == 0.0f || fWidth == 0.0f || fHeight == 0.0f) {
            return;
        }
        Matrix matrix = new Matrix();
        int i = C82938.f36511vf[getScaleType().ordinal()];
        if (i == 1) {
            m37903vf(matrix, width, height, fWidth, fHeight);
        } else if (i == 2) {
            m37852a(matrix, width, height, fWidth, fHeight);
        } else if (i == 3) {
            m37887t(matrix, width, height, fWidth, fHeight);
        } else if (i == 4) {
            m37862dt(matrix, width, height, fWidth, fHeight);
        }
        matrix.mapRect(rectF, rectF2);
    }

    /* JADX INFO: renamed from: vf */
    private void m37903vf(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 / f4 >= f / f2) {
            float f5 = f2 / f4;
            matrix.preScale(f5, f5);
            matrix.postTranslate(-(((f3 * f5) - f) / 2.0f), 0.0f);
        } else {
            float f6 = f / f3;
            matrix.preScale(f6, f6);
            matrix.postTranslate(0.0f, -(((f4 * f6) - f2) / 2.0f));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37852a(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 < f && f4 < f2) {
            matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
            return;
        }
        if (f3 / f4 >= f / f2) {
            float f5 = f / f3;
            matrix.preScale(f5, f5);
            matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
        } else {
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m37887t(Matrix matrix, float f, float f2, float f3, float f4) {
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
    }

    /* JADX INFO: renamed from: dt */
    private void m37862dt(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 >= f || f4 >= f2) {
            if (f3 / f4 >= f / f2) {
                float f5 = f / f3;
                matrix.preScale(f5, f5);
                matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
                return;
            } else {
                float f6 = f2 / f4;
                matrix.preScale(f6, f6);
                matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
                return;
            }
        }
        if (f3 / f4 >= f / f2) {
            float f7 = f / f3;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f2 - (f4 * f7)) / 2.0f);
        } else {
            float f8 = f2 / f4;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f - (f3 * f8)) / 2.0f, 0.0f);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C8297t c8297t = new C8297t(super.onSaveInstanceState());
        c8297t.f36525vf = this.f36481y;
        c8297t.f36520a = this.f36452g;
        c8297t.f36524t = this.f36463mj.m38111gn();
        c8297t.f36521dt = this.f36463mj.m38108e();
        c8297t.f36522i = this.f36463mj.m38114i();
        c8297t.f36526w = this.f36463mj.m38126ot();
        c8297t.f36523mj = this.f36463mj.m38101cp();
        return c8297t;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof C8297t)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8297t c8297t = (C8297t) parcelable;
        super.onRestoreInstanceState(c8297t.getSuperState());
        this.f36481y = c8297t.f36525vf;
        Set<EnumC8296dt> set = this.f36457ju;
        EnumC8296dt enumC8296dt = EnumC8296dt.SET_ANIMATION;
        if (!set.contains(enumC8296dt) && !TextUtils.isEmpty(this.f36481y)) {
            setAnimation(this.f36481y);
        }
        this.f36452g = c8297t.f36520a;
        if (!this.f36457ju.contains(enumC8296dt) && (i = this.f36452g) != 0) {
            setAnimation(i);
        }
        if (!this.f36457ju.contains(EnumC8296dt.SET_PROGRESS)) {
            m37900vf(c8297t.f36524t, false);
        }
        if (!this.f36457ju.contains(EnumC8296dt.PLAY_OPTION) && c8297t.f36521dt) {
            m37932vf();
        }
        if (!this.f36457ju.contains(EnumC8296dt.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(c8297t.f36522i);
        }
        if (!this.f36457ju.contains(EnumC8296dt.SET_REPEAT_MODE)) {
            setRepeatMode(c8297t.f36526w);
        }
        if (this.f36457ju.contains(EnumC8296dt.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(c8297t.f36523mj);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f36484z) {
            return;
        }
        this.f36463mj.m38119l();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m37871jq();
        m37885qa();
        Handler handler = this.f36476td;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        m37927dt();
        m37930t();
        m37940w();
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.f36463mj.m38124mj(z);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.f36463mj.m38160y(z);
    }

    /* JADX INFO: renamed from: vf */
    public void m37939vf(boolean z, Context context) {
        this.f36463mj.m38154vf(z, context);
    }

    public void setClipToCompositionBounds(boolean z) {
        this.f36463mj.m38153vf(z);
    }

    public boolean getClipToCompositionBounds() {
        return this.f36463mj.m38107dt();
    }

    public void setCacheComposition(boolean z) {
        this.f36459l = z;
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.f36463mj.m38106dt(z);
    }

    public void setAnimation(@RawRes int i) {
        this.f36452g = i;
        this.f36481y = null;
        setCompositionTask(m37899vf(i));
    }

    /* JADX INFO: renamed from: vf */
    private C8308ju<C8317w> m37899vf(@RawRes final int i) {
        if (isInEditMode()) {
            return new C8308ju<>(new Callable<C8309l<C8317w>>() { // from class: com.byazt.if.LottieAnimationView.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public C8309l<C8317w> call() throws Exception {
                    return LottieAnimationView.this.f36459l ? C8311mj.m38011a(LottieAnimationView.this.getContext(), i) : C8311mj.m38012a(LottieAnimationView.this.getContext(), i, (String) null);
                }
            }, true);
        }
        return this.f36459l ? C8311mj.m38020vf(getContext(), i) : C8311mj.m38021vf(getContext(), i, (String) null);
    }

    public void setAnimation(String str) {
        this.f36481y = str;
        this.f36452g = 0;
        setCompositionTask(m37850a(str));
    }

    /* JADX INFO: renamed from: a */
    private C8308ju<C8317w> m37850a(final String str) {
        if (isInEditMode()) {
            return new C8308ju<>(new Callable<C8309l<C8317w>>() { // from class: com.byazt.if.LottieAnimationView.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public C8309l<C8317w> call() throws Exception {
                    return LottieAnimationView.this.f36459l ? C8311mj.m38016t(LottieAnimationView.this.getContext(), str) : C8311mj.m38017t(LottieAnimationView.this.getContext(), str, null);
                }
            }, true);
        }
        return this.f36459l ? C8311mj.m38009a(getContext(), str) : C8311mj.m38010a(getContext(), str, (String) null);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m37937vf(str, (String) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m37937vf(String str, String str2) {
        if (!this.f36470pw) {
            throw new IllegalStateException("必须先设置setImageAssetDelegate，再setAnimationFromJson");
        }
        m37935vf(new ByteArrayInputStream(str.getBytes()), str2);
    }

    /* JADX INFO: renamed from: vf */
    public void m37935vf(InputStream inputStream, String str) {
        setCompositionTask(C8311mj.m38024vf(inputStream, str));
    }

    public void setAnimationFromUrl(String str) {
        if (!this.f36470pw) {
            throw new IllegalStateException("必须先设置setImageAssetDelegate，再setAnimationFromUrl");
        }
        setCompositionTask(this.f36459l ? C8311mj.m38022vf(getContext(), str) : C8311mj.m38023vf(getContext(), str, (String) null));
    }

    /* JADX INFO: renamed from: a */
    public void m37926a(String str, String str2) {
        if (!this.f36470pw) {
            throw new IllegalStateException("必须先设置setImageAssetDelegate，再setAnimationFromUrl");
        }
        setCompositionTask(C8311mj.m38023vf(getContext(), str, str2));
    }

    public void setFailureListener(InterfaceC8303fo<Throwable> interfaceC8303fo) {
        this.f36455i = interfaceC8303fo;
    }

    public void setFallbackResource(int i) {
        this.f36478w = i;
    }

    private void setCompositionTask(C8308ju<C8317w> c8308ju) {
        this.f36457ju.add(EnumC8296dt.SET_ANIMATION);
        m37856c();
        m37873ju();
        this.f36460lg = c8308ju.m37993vf(this.f36475t).m37992t(this.f36447dt);
    }

    /* JADX INFO: renamed from: ju */
    private void m37873ju() {
        C8308ju<C8317w> c8308ju = this.f36460lg;
        if (c8308ju != null) {
            c8308ju.m37990a(this.f36475t);
            this.f36460lg.m37991dt(this.f36447dt);
        }
    }

    /* JADX INFO: renamed from: vf */
    private C7485l m37894vf(C7479dt c7479dt, String str) {
        for (AbstractC7487t abstractC7487t : c7479dt.m31894h()) {
            if (abstractC7487t instanceof C7479dt) {
                C7485l c7485lM37894vf = m37894vf((C7479dt) abstractC7487t, str);
                if (c7485lM37894vf != null) {
                    return c7485lM37894vf;
                }
            } else if (TextUtils.equals(str, abstractC7487t.m31979z()) && (abstractC7487t instanceof C7485l)) {
                return (C7485l) abstractC7487t;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private C7485l m37886t(String str) {
        C7479dt c7479dtM38130t;
        C8318y c8318y = this.f36463mj;
        if (c8318y == null || (c7479dtM38130t = c8318y.m38130t()) == null) {
            return null;
        }
        return m37894vf(c7479dtM38130t, str);
    }

    /* JADX INFO: renamed from: a */
    private C7489w m37849a(C7479dt c7479dt, String str) {
        for (AbstractC7487t abstractC7487t : c7479dt.m31894h()) {
            if (abstractC7487t instanceof C7479dt) {
                C7489w c7489wM37849a = m37849a((C7479dt) abstractC7487t, str);
                if (c7489wM37849a != null) {
                    return c7489wM37849a;
                }
            } else if (TextUtils.equals(str, abstractC7487t.m31979z()) && (abstractC7487t instanceof C7489w)) {
                return (C7489w) abstractC7487t;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    private C7489w m37861dt(String str) {
        C7479dt c7479dtM38130t;
        C8318y c8318y = this.f36463mj;
        if (c8318y == null || (c7479dtM38130t = c8318y.m38130t()) == null) {
            return null;
        }
        return m37849a(c7479dtM38130t, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m37868h() {
        C8318y c8318y;
        int i;
        int i2;
        int i3;
        if (this.f36471qa == null || (c8318y = this.f36463mj) == null) {
            return;
        }
        C8300c c8300cM38128pw = c8318y.m38128pw();
        final C8317w.dt dtVarM38075y = this.f36471qa.m38075y();
        if (dtVarM38075y == null || c8300cM38128pw == null) {
            return;
        }
        final int i4 = dtVarM38075y.f36689vf;
        if (i4 < 0) {
            C8826qa.m41136vf("TMe", "--==--- timer fail, ke is invalid: " + i4);
            return;
        }
        int[] iArr = dtVarM38075y.f36684i;
        final int i5 = -1;
        if (iArr == null || iArr.length < 2) {
            i = -1;
            i2 = -1;
        } else {
            i2 = iArr[0];
            i = iArr[1];
        }
        String strMo30647vf = c8300cM38128pw.mo30647vf(dtVarM38075y.f36688t);
        String strMo30647vf2 = c8300cM38128pw.mo30647vf(dtVarM38075y.f36681dt);
        try {
            i3 = Integer.parseInt(strMo30647vf);
            try {
                i5 = Integer.parseInt(strMo30647vf2);
            } catch (NumberFormatException e) {
                e = e;
                C8826qa.m41139vf(e);
            }
        } catch (NumberFormatException e2) {
            e = e2;
            i3 = -1;
        }
        C8826qa.m41136vf("TMe", "--==--- prepare timer, startS: " + i3 + ", lenS: " + i5);
        if (dtVarM38075y.f36692z == 2 && dtVarM38075y.f36686l != null) {
            this.f36472r = new ArrayList(3);
            this.f36480xj = new ArrayList(3);
            for (String str : dtVarM38075y.f36686l) {
                if (!TextUtils.isEmpty(str)) {
                    C8826qa.m41136vf("TMe", "--==--- timers, id:" + dtVarM38075y.f36680a);
                    C7489w c7489wM37861dt = m37861dt(str);
                    if (c7489wM37861dt != null) {
                        this.f36472r.add(c7489wM37861dt);
                    }
                    C7485l c7485lM37886t = m37886t(str);
                    if (c7485lM37886t != null) {
                        this.f36480xj.add(c7485lM37886t);
                    }
                }
            }
            if (this.f36472r.size() != 3 && this.f36480xj.size() != 3) {
                C8826qa.m41136vf("TMe", "--==--- timer layers size != 3, is " + this.f36472r.size() + ", timer is invalid");
                C8826qa.m41136vf("TMe", "--==--- textTimer layers size != 3, is " + this.f36480xj.size() + ", timer is invalid");
                return;
            }
        }
        if (!TextUtils.isEmpty(dtVarM38075y.f36680a)) {
            C8826qa.m41136vf("TMe", "--==--- timer, id:" + dtVarM38075y.f36680a);
            this.f36465n = m37861dt(dtVarM38075y.f36680a);
            this.f36473s = m37886t(dtVarM38075y.f36680a);
        }
        if (this.f36472r != null || this.f36465n != null || this.f36480xj != null || this.f36473s != null) {
            C8826qa.m41136vf("TMe", "--==--- timer success, timer tp: " + dtVarM38075y.f36692z);
            this.f36458k = dtVarM38075y.f36692z;
            this.f36449f = dtVarM38075y.f36690w;
            this.f36461m = dtVarM38075y.f36687mj;
            this.f36443bp = dtVarM38075y.f36685ju;
            this.f36450fj = i3;
            this.f36469po = i3 - i5;
            this.f36442ab = i2;
            this.f36464mp = i;
            m37891tn();
            final int i6 = i3;
            m37934vf(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.if.LottieAnimationView.5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    JSONArray jSONArray;
                    if (LottieAnimationView.this.getFrame() < i4 - 1 || LottieAnimationView.this.getFrame() >= i4 + 2) {
                        return;
                    }
                    C8826qa.m41136vf("TMe", "--==--- enter timer point, frame: " + LottieAnimationView.this.getFrame());
                    LottieAnimationView.this.m37925a(this);
                    if (i6 >= 0 && i5 >= 0) {
                        C8826qa.m41136vf("TMe", "--==--- enter timer callback, start timer");
                        LottieAnimationView.this.f36462mg = 2;
                        if (dtVarM38075y.f36682fo == 1) {
                            LottieAnimationView.this.m37877lg();
                        }
                        LottieAnimationView.this.m37859cz();
                        if ((!TextUtils.isEmpty(dtVarM38075y.f36691y) || ((jSONArray = dtVarM38075y.f36683g) != null && jSONArray.length() > 0)) && LottieAnimationView.this.f36474sh != null) {
                            InterfaceC8295a interfaceC8295a = LottieAnimationView.this.f36474sh;
                            C8317w.dt dtVar = dtVarM38075y;
                            interfaceC8295a.mo30646vf(dtVar.f36691y, dtVar.f36683g);
                        }
                    } else {
                        C8826qa.m41136vf("TMe", "--==--- enter timer callback, NOT start timer");
                    }
                    if (LottieAnimationView.this.f36443bp != 1) {
                        LottieAnimationView.this.m37929mj();
                    }
                }
            });
            return;
        }
        C8826qa.m41136vf("TMe", "--==--- timer fail, id is invalid: " + dtVarM38075y.f36680a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public void m37877lg() {
        m37885qa();
        this.f36456jq.postDelayed(this.f36453gn, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: qa */
    public void m37885qa() {
        this.f36456jq.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public void m37859cz() {
        m37871jq();
        this.f36446cz.postDelayed(this.f36466oi, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public void m37871jq() {
        this.f36446cz.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tn */
    public void m37891tn() {
        String[] strArrSplit;
        String[] strArrSplit2;
        List<C7489w> list = this.f36472r;
        if (list != null && list.size() == 3) {
            String strM37851a = m37851a(this.f36450fj);
            if (!TextUtils.isEmpty(strM37851a) && (strArrSplit2 = strM37851a.split(SymbolExpUtil.SYMBOL_COLON)) != null && strArrSplit2.length == 3) {
                for (int i = 0; i < 3; i++) {
                    C7489w c7489w = this.f36472r.get(i);
                    if (c7489w != null) {
                        c7489w.m32008vf(strArrSplit2[i]);
                    }
                }
            }
        } else {
            C7489w c7489w2 = this.f36465n;
            if (c7489w2 != null) {
                if (this.f36458k == 1) {
                    c7489w2.m32008vf(m37851a(this.f36450fj));
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f36450fj);
                    c7489w2.m32008vf(sb.toString());
                }
            }
        }
        List<C7485l> list2 = this.f36480xj;
        if (list2 != null && list2.size() == 3) {
            String strM37851a2 = m37851a(this.f36450fj);
            if (TextUtils.isEmpty(strM37851a2) || (strArrSplit = strM37851a2.split(SymbolExpUtil.SYMBOL_COLON)) == null || strArrSplit.length != 3) {
                return;
            }
            for (int i2 = 0; i2 < 3; i2++) {
                C7485l c7485l = this.f36480xj.get(i2);
                if (c7485l != null) {
                    c7485l.m31935vf(strArrSplit[i2]);
                }
            }
            return;
        }
        C7485l c7485l2 = this.f36473s;
        if (c7485l2 != null) {
            if (this.f36458k == 1) {
                c7485l2.m31935vf(m37851a(this.f36450fj));
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f36450fj);
            c7485l2.m31935vf(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private String m37851a(int i) {
        int i2 = i / 3600;
        int i3 = i % 3600;
        int i4 = i3 / 60;
        int i5 = i3 % 60;
        StringBuilder sb = new StringBuilder();
        if (i2 < 10) {
            sb.append("0");
        }
        sb.append(i2);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        if (i4 < 10) {
            sb.append("0");
        }
        sb.append(i4);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        if (i5 < 10) {
            sb.append("0");
        }
        sb.append(i5);
        return sb.toString();
    }

    public void setComposition(C8317w c8317w) {
        boolean z = C8306i.f36588vf;
        this.f36463mj.setCallback(this);
        this.f36471qa = c8317w;
        this.f36451fo = true;
        boolean zM38155vf = this.f36463mj.m38155vf(c8317w, getContext().getApplicationContext());
        this.f36451fo = false;
        if (getDrawable() != this.f36463mj || zM38155vf) {
            if (!zM38155vf) {
                m37881ot();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it = this.f36454h.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public C8317w getComposition() {
        return this.f36471qa;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m37932vf() {
        if (this.f36483yz == 0) {
            this.f36483yz = SystemClock.elapsedRealtime();
        }
        this.f36457ju.add(EnumC8296dt.PLAY_OPTION);
        this.f36463mj.m38119l();
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public void m37923a() {
        this.f36457ju.add(EnumC8296dt.PLAY_OPTION);
        this.f36463mj.m38112h();
    }

    public void setMinFrame(int i) {
        this.f36463mj.m38141vf(i);
    }

    public float getMinFrame() {
        return this.f36463mj.m38120lg();
    }

    public void setMinProgress(float f) {
        this.f36463mj.m38140vf(f);
    }

    public void setMaxFrame(int i) {
        this.f36463mj.m38095a(i);
    }

    public float getMaxFrame() {
        return this.f36463mj.m38129qa();
    }

    public void setMaxProgress(float f) {
        this.f36463mj.m38094a(f);
    }

    public void setMinFrame(String str) {
        this.f36463mj.m38098a(str);
    }

    public void setMaxFrame(String str) {
        this.f36463mj.m38133t(str);
    }

    public void setMinAndMaxFrame(String str) {
        this.f36463mj.m38105dt(str);
    }

    public void setSpeed(float f) {
        this.f36463mj.m38131t(f);
    }

    public float getSpeed() {
        return this.f36463mj.m38102cz();
    }

    /* JADX INFO: renamed from: vf */
    public void m37934vf(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f36463mj.m38144vf(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: a */
    public void m37925a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f36463mj.m38097a(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: t */
    public void m37930t() {
        this.f36463mj.m38117jq();
    }

    /* JADX INFO: renamed from: vf */
    public void m37933vf(Animator.AnimatorListener animatorListener) {
        this.f36463mj.m38143vf(animatorListener);
    }

    /* JADX INFO: renamed from: a */
    public void m37924a(Animator.AnimatorListener animatorListener) {
        this.f36463mj.m38096a(animatorListener);
    }

    /* JADX INFO: renamed from: dt */
    public void m37927dt() {
        this.f36463mj.m38136tn();
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public void m37938vf(boolean z) {
        this.f36463mj.m38115i(z ? -1 : 0);
    }

    public void setRepeatMode(int i) {
        this.f36457ju.add(EnumC8296dt.SET_REPEAT_MODE);
        this.f36463mj.m38104dt(i);
    }

    public int getRepeatMode() {
        return this.f36463mj.m38126ot();
    }

    public void setRepeatCount(int i) {
        this.f36457ju.add(EnumC8296dt.SET_REPEAT_COUNT);
        this.f36463mj.m38115i(i);
    }

    public int getRepeatCount() {
        return this.f36463mj.m38101cp();
    }

    /* JADX INFO: renamed from: i */
    public boolean m37928i() {
        return this.f36463mj.m38127p();
    }

    public void setImageAssetsFolder(String str) {
        this.f36463mj.m38151vf(str);
    }

    public String getImageAssetsFolder() {
        return this.f36463mj.m38114i();
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.f36463mj.m38099a(z);
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f36463mj.m38158w();
    }

    /* JADX INFO: renamed from: vf */
    public Bitmap m37931vf(String str, Bitmap bitmap) {
        return this.f36463mj.m38137vf(str, bitmap);
    }

    public void setImageAssetDelegate(InterfaceC8302dt interfaceC8302dt) {
        this.f36470pw = true;
        this.f36463mj.m38146vf(interfaceC8302dt);
    }

    public void setDefaultFontFileExtension(String str) {
        this.f36463mj.m38123mj(str);
    }

    public void setFontAssetDelegate(C8314t c8314t) {
        this.f36463mj.m38148vf(c8314t);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f36463mj.m38152vf(map);
    }

    public void setTextDelegate(C8300c c8300c) {
        this.f36463mj.m38145vf(c8300c);
    }

    public void setViewDelegate(C8312ot c8312ot) {
        this.f36463mj.m38147vf(c8312ot);
    }

    @MainThread
    /* JADX INFO: renamed from: w */
    public void m37940w() {
        this.f36457ju.add(EnumC8296dt.PLAY_OPTION);
        this.f36463mj.m38162yz();
    }

    @MainThread
    /* JADX INFO: renamed from: mj */
    public void m37929mj() {
        this.f36484z = false;
        this.f36463mj.m38121mg();
    }

    public void setFrame(int i) {
        this.f36463mj.m38132t(i);
    }

    public int getFrame() {
        return this.f36463mj.m38100c();
    }

    public void setProgress(float f) {
        m37900vf(f, true);
    }

    /* JADX INFO: renamed from: vf */
    private void m37900vf(float f, boolean z) {
        if (z) {
            this.f36457ju.add(EnumC8296dt.SET_PROGRESS);
        }
        this.f36463mj.m38103dt(f);
    }

    public float getProgress() {
        return this.f36463mj.m38111gn();
    }

    public long getDuration() {
        C8317w c8317w = this.f36471qa;
        if (c8317w != null) {
            return (long) c8317w.m38058i();
        }
        return 0L;
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.f36463mj.m38134t(z);
    }

    public C8307jq getPerformanceTracker() {
        return this.f36463mj.m38110g();
    }

    /* JADX INFO: renamed from: c */
    private void m37856c() {
        this.f36471qa = null;
        this.f36463mj.m38163z();
    }

    public void setSafeMode(boolean z) {
        this.f36463mj.m38157w(z);
    }

    public void setRenderMode(EnumC8315tn enumC8315tn) {
        this.f36463mj.m38149vf(enumC8315tn);
    }

    public EnumC8315tn getRenderMode() {
        return this.f36463mj.m38122mj();
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.f36463mj.m38116i(z);
    }

    /* JADX INFO: renamed from: ot */
    private void m37881ot() {
        boolean zM37928i = m37928i();
        setImageDrawable(null);
        setImageDrawable(this.f36463mj);
        if (zM37928i) {
            this.f36463mj.m38112h();
        }
    }

    /* JADX INFO: renamed from: com.byazt.if.LottieAnimationView$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, 1441})
    public static class C8297t extends View.BaseSavedState {
        public static final Parcelable.Creator<C8297t> CREATOR = new Parcelable.Creator<C8297t>() { // from class: com.byazt.if.LottieAnimationView.t.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public C8297t createFromParcel(Parcel parcel) {
                return new C8297t(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public C8297t[] newArray(int i) {
                return new C8297t[i];
            }
        };

        /* JADX INFO: renamed from: a */
        public int f36520a;

        /* JADX INFO: renamed from: dt */
        public boolean f36521dt;

        /* JADX INFO: renamed from: i */
        public String f36522i;

        /* JADX INFO: renamed from: mj */
        public int f36523mj;

        /* JADX INFO: renamed from: t */
        public float f36524t;

        /* JADX INFO: renamed from: vf */
        public String f36525vf;

        /* JADX INFO: renamed from: w */
        public int f36526w;

        public C8297t(Parcelable parcelable) {
            super(parcelable);
        }

        private C8297t(Parcel parcel) {
            super(parcel);
            this.f36525vf = parcel.readString();
            this.f36524t = parcel.readFloat();
            this.f36521dt = parcel.readInt() == 1;
            this.f36522i = parcel.readString();
            this.f36526w = parcel.readInt();
            this.f36523mj = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.f36525vf);
            parcel.writeFloat(this.f36524t);
            parcel.writeInt(this.f36521dt ? 1 : 0);
            parcel.writeString(this.f36522i);
            parcel.writeInt(this.f36526w);
            parcel.writeInt(this.f36523mj);
        }
    }

    public void setLottieClicklistener(InterfaceC8295a interfaceC8295a) {
        this.f36474sh = interfaceC8295a;
    }

    public void setLottieAnimListener(InterfaceC8298vf interfaceC8298vf) {
        this.f36482yq = interfaceC8298vf;
    }

    public void setEventMonitorProxy(InterfaceC7410a interfaceC7410a) {
        this.f36448e = interfaceC7410a;
    }

    /* JADX INFO: renamed from: vf */
    public void m37936vf(String str, InterfaceC7740g interfaceC7740g) {
        if (this.f36471qa != null) {
            C7744vf.m33846vf().m33852vf(this.f36471qa.m38061l(), str, interfaceC7740g);
        } else if (interfaceC7740g != null) {
            interfaceC7740g.mo30620vf();
        }
    }
}
