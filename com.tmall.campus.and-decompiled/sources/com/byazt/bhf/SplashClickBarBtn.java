package com.byazt.bhf;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.p271az.C7066d;
import com.byazt.p271az.C7088k;
import com.byazt.p419hr.C8154vf;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p480kh.C8615w;
import com.byazt.p505ln.C8825pw;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10012vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 1931})
public class SplashClickBarBtn extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public C7066d f30071a;

    /* JADX INFO: renamed from: c */
    public int[] f30072c;

    /* JADX INFO: renamed from: cp */
    public C8825pw f30073cp;

    /* JADX INFO: renamed from: cz */
    public final ValueAnimator f30074cz;

    /* JADX INFO: renamed from: dt */
    public TextView f30075dt;

    /* JADX INFO: renamed from: e */
    public float f30076e;

    /* JADX INFO: renamed from: fo */
    public SlideUpView f30077fo;

    /* JADX INFO: renamed from: g */
    public SplashClickBarArrow f30078g;

    /* JADX INFO: renamed from: gn */
    public int f30079gn;

    /* JADX INFO: renamed from: h */
    public Rect f30080h;

    /* JADX INFO: renamed from: i */
    public LottieAnimationView f30081i;

    /* JADX INFO: renamed from: jq */
    public final ValueAnimator f30082jq;

    /* JADX INFO: renamed from: ju */
    public Path f30083ju;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f30084l;

    /* JADX INFO: renamed from: lg */
    public Paint f30085lg;

    /* JADX INFO: renamed from: mg */
    public JSONObject f30086mg;

    /* JADX INFO: renamed from: mj */
    public RelativeLayout f30087mj;

    /* JADX INFO: renamed from: n */
    public int f30088n;

    /* JADX INFO: renamed from: ot */
    public boolean f30089ot;

    /* JADX INFO: renamed from: p */
    public C10012vf f30090p;

    /* JADX INFO: renamed from: pw */
    public float f30091pw;

    /* JADX INFO: renamed from: qa */
    public final AnimatorSet f30092qa;

    /* JADX INFO: renamed from: r */
    public C7088k f30093r;

    /* JADX INFO: renamed from: t */
    public TextView f30094t;

    /* JADX INFO: renamed from: td */
    public JSONObject f30095td;

    /* JADX INFO: renamed from: tn */
    public LinearGradient f30096tn;

    /* JADX INFO: renamed from: vf */
    public GradientDrawable f30097vf;

    /* JADX INFO: renamed from: w */
    public RelativeLayout f30098w;

    /* JADX INFO: renamed from: ww */
    public float f30099ww;

    /* JADX INFO: renamed from: y */
    public LinearLayout f30100y;

    /* JADX INFO: renamed from: yz */
    public JSONObject f30101yz;

    /* JADX INFO: renamed from: z */
    public RockView f30102z;

    public SplashClickBarBtn(Context context, C7088k c7088k) {
        super(context);
        this.f30071a = new C7066d();
        this.f30092qa = new AnimatorSet();
        this.f30074cz = new ValueAnimator();
        this.f30082jq = new ValueAnimator();
        this.f30072c = new int[]{Color.parseColor("#00FFFFFF"), Color.parseColor("#47FFFFFF"), Color.parseColor("#00FFFFFF")};
        this.f30089ot = false;
        this.f30076e = 13.0f;
        this.f30099ww = 50.0f;
        this.f30093r = c7088k;
        m29550i();
    }

    /* JADX INFO: renamed from: vf */
    private View m29557vf(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        relativeLayout.setClipChildren(false);
        layoutParams.addRule(14);
        relativeLayout.setId(2114387577);
        relativeLayout.setLayoutParams(layoutParams);
        this.f30098w = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.f30098w.setId(2114387576);
        this.f30098w.setClipChildren(false);
        layoutParams2.addRule(13);
        this.f30098w.setLayoutParams(layoutParams2);
        relativeLayout.addView(this.f30098w);
        this.f30102z = new RockView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        this.f30102z.setId(2114387575);
        layoutParams3.addRule(14);
        this.f30102z.setLayoutParams(layoutParams3);
        C11112ab.m54270vf((View) this.f30102z, 8);
        this.f30098w.addView(this.f30102z);
        this.f30087mj = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        this.f30087mj.setId(2114387574);
        this.f30087mj.setClipChildren(false);
        layoutParams4.addRule(13);
        this.f30087mj.setGravity(17);
        this.f30087mj.setLayoutParams(layoutParams4);
        this.f30098w.addView(this.f30087mj);
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(2, 2114387573);
        layoutParams5.addRule(14);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams5);
        this.f30087mj.addView(linearLayout);
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        this.f30081i = lottieAnimationView;
        lottieAnimationView.setId(2114387572);
        this.f30081i.setAnimation("lottie_json/twist_multi_angle.json");
        this.f30081i.setImageAssetsFolder("images/");
        this.f30081i.m37938vf(true);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 100.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 100.0f, resources.getDisplayMetrics()));
        layoutParams6.bottomMargin = C11112ab.m54256t(context, 4.0f);
        layoutParams6.gravity = 17;
        this.f30081i.setLayoutParams(layoutParams6);
        linearLayout.addView(this.f30081i);
        C11112ab.m54270vf((View) this.f30081i, 8);
        SlideUpView slideUpView = new SlideUpView(context);
        this.f30077fo = slideUpView;
        slideUpView.setId(2114387569);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 200.0f, resources.getDisplayMetrics()));
        layoutParams7.topMargin = C11112ab.m54256t(context, -140.0f);
        this.f30077fo.setLayoutParams(layoutParams7);
        linearLayout.addView(this.f30077fo);
        C11112ab.m54270vf((View) this.f30077fo, 8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.f30100y = linearLayout2;
        linearLayout2.setId(2114387573);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(12);
        this.f30100y.setGravity(17);
        this.f30100y.setOrientation(1);
        this.f30100y.setLayoutParams(layoutParams8);
        this.f30087mj.addView(this.f30100y);
        TextView textView = new TextView(context);
        this.f30075dt = textView;
        textView.setId(2114387568);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        this.f30075dt.setSingleLine();
        this.f30075dt.setText("查看详情");
        this.f30075dt.setTextColor(-1);
        this.f30075dt.setTextSize(20.0f);
        this.f30075dt.setTypeface(Typeface.defaultFromStyle(1));
        this.f30075dt.setLayoutParams(layoutParams9);
        this.f30100y.addView(this.f30075dt);
        C11112ab.m54270vf((View) this.f30075dt, 8);
        TextView textView2 = new TextView(context);
        this.f30094t = textView2;
        textView2.setId(2114387567);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -2);
        this.f30094t.setShadowLayer(2.0f, 0.0f, 0.5f, 1291845632);
        this.f30094t.setSingleLine();
        this.f30094t.setText("查看详情");
        this.f30094t.setTextColor(-1);
        this.f30094t.setTextSize(15.0f);
        this.f30094t.setTypeface(Typeface.defaultFromStyle(1));
        this.f30094t.setLayoutParams(layoutParams10);
        this.f30100y.addView(this.f30094t);
        C11112ab.m54270vf((View) this.f30094t, 8);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: i */
    private void m29550i() {
        View viewM29557vf = m29557vf(getContext());
        if (viewM29557vf == null) {
            return;
        }
        addView(viewM29557vf);
        SplashClickBarArrow splashClickBarArrow = new SplashClickBarArrow(getContext());
        this.f30078g = splashClickBarArrow;
        this.f30098w.addView(splashClickBarArrow);
        this.f30078g.setClipChildren(false);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f30078g.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.addRule(11);
        layoutParams.addRule(15);
        layoutParams.addRule(1, this.f30087mj.getId());
        this.f30097vf = m29555vf(Color.parseColor("#57000000"));
        this.f30083ju = new Path();
        Paint paint = new Paint();
        this.f30085lg = paint;
        paint.isAntiAlias();
    }

    /* JADX INFO: renamed from: vf */
    private GradientDrawable m29555vf(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setSize(32, 12);
        gradientDrawable.setStroke(1, -2130706433);
        gradientDrawable.setCornerRadius(C11112ab.m54256t(C9390c.getContext(), 50.0f));
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: vf */
    public void m29566vf(C7066d c7066d) {
        if (c7066d == null) {
            return;
        }
        this.f30071a = c7066d;
        if (c7066d.m27695g() == 4) {
            this.f30102z.m29524vf(this.f30071a);
            return;
        }
        TextView textView = this.f30094t;
        if (textView != null) {
            textView.setVisibility(0);
            this.f30094t.setText(TextUtils.isEmpty(this.f30071a.m27682a()) ? "点击跳转至详情页或第三方应用" : this.f30071a.m27682a());
            if (this.f30071a.m27704l() != null) {
                this.f30094t.setTextSize(2, this.f30071a.m27704l().m27731a());
            }
        }
        if (this.f30075dt != null && this.f30071a.m27702ju() != null) {
            this.f30075dt.setTextSize(2, this.f30071a.m27702ju().m27731a());
        }
        this.f30097vf.setColor(Color.parseColor("#57000000"));
        this.f30078g.m29543vf(this.f30071a.m27695g());
        int iM27695g = this.f30071a.m27695g();
        if (iM27695g == 1 || iM27695g == 2) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f30084l = animatorSet;
            animatorSet.playTogether(getAnimator(), this.f30078g.getAnimator());
        } else if (iM27695g == 3) {
            TextView textView2 = this.f30075dt;
            if (textView2 != null) {
                textView2.setVisibility(0);
                this.f30075dt.setText(this.f30071a.m27729z());
            }
            TextView textView3 = this.f30094t;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.defaultFromStyle(0));
            }
            this.f30097vf = m29555vf(Color.parseColor(this.f30071a.m27693fo()));
        } else {
            if (iM27695g == 4) {
                return;
            }
            if (iM27695g == 5) {
                SlideUpView slideUpView = this.f30077fo;
                if (slideUpView != null) {
                    slideUpView.setVisibility(0);
                }
                LinearLayout linearLayout = this.f30100y;
                if (linearLayout != null) {
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    layoutParams.width = -1;
                    this.f30100y.setLayoutParams(layoutParams);
                }
                TextView textView4 = this.f30075dt;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    this.f30075dt.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
                    if (TextUtils.isEmpty(this.f30071a.m27729z())) {
                        this.f30075dt.setText("向上滑动");
                    } else {
                        this.f30075dt.setText(this.f30071a.m27729z());
                    }
                }
                TextView textView5 = this.f30094t;
                if (textView5 != null) {
                    textView5.setText(TextUtils.isEmpty(this.f30071a.m27682a()) ? "滑动查看详情" : this.f30071a.m27682a());
                    this.f30094t.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
                    return;
                }
                return;
            }
            if (iM27695g == 7) {
                TextView textView6 = this.f30075dt;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                    this.f30075dt.setText(this.f30071a.m27729z());
                    this.f30075dt.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
                }
                TextView textView7 = this.f30094t;
                if (textView7 != null) {
                    textView7.setTypeface(Typeface.defaultFromStyle(0));
                    this.f30094t.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
                }
                LottieAnimationView lottieAnimationView = this.f30081i;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(0);
                    return;
                }
                return;
            }
            this.f30097vf.setStroke(0, -16777216);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f30084l = animatorSet2;
            animatorSet2.playTogether(getAnimator(), this.f30078g.getAnimator());
            try {
                setBackgroundColor(Color.parseColor(this.f30071a.m27693fo()));
            } catch (Throwable unused) {
                setBackgroundColor(Color.parseColor("#008DEA"));
            }
        }
        setBackgroundDrawable(this.f30097vf);
    }

    /* JADX INFO: renamed from: w */
    private void m29559w() {
        if (this.f30089ot) {
            return;
        }
        this.f30089ot = true;
        int iM27695g = this.f30071a.m27695g();
        if (iM27695g == 1 || iM27695g == 2) {
            m29561y();
            m29552mj();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f30097vf.setColor(i);
        setBackgroundDrawable(this.f30097vf);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        m29559w();
        super.onDraw(canvas);
        if (this.f30074cz.isRunning()) {
            this.f30085lg.setShader(this.f30096tn);
            canvas.drawRoundRect(new RectF(this.f30080h), C11112ab.m54256t(getContext(), 50.0f), C11112ab.m54256t(getContext(), 50.0f), this.f30085lg);
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m29552mj() {
        int color = Color.parseColor("#57000000");
        int color2 = Color.parseColor(this.f30071a.m27693fo());
        this.f30097vf.setColor(color);
        this.f30082jq.setIntValues(color, color2);
        this.f30082jq.setEvaluator(new ArgbEvaluator());
        this.f30082jq.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.bhf.SplashClickBarBtn.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SplashClickBarBtn.this.f30097vf.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                SplashClickBarBtn splashClickBarBtn = SplashClickBarBtn.this;
                splashClickBarBtn.setBackgroundDrawable(splashClickBarBtn.f30097vf);
            }
        });
        this.f30082jq.setDuration(300L);
        this.f30082jq.setStartDelay(800L);
        this.f30082jq.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
        this.f30092qa.playTogether(this.f30082jq);
    }

    /* JADX INFO: renamed from: y */
    private void m29561y() {
        Point point = new Point(0, 0);
        Point point2 = new Point(getMeasuredWidth(), 0);
        Point point3 = new Point(getMeasuredWidth(), getMeasuredHeight());
        Point point4 = new Point(0, getMeasuredHeight());
        this.f30083ju.moveTo(point.x, point.y);
        this.f30083ju.lineTo(point2.x, point2.y);
        this.f30083ju.lineTo(point3.x, point3.y);
        this.f30083ju.lineTo(point4.x, point4.y);
        this.f30083ju.close();
        this.f30080h = getBackground().getBounds();
        final int iM54256t = C11112ab.m54256t(getContext(), 36.0f);
        final int iM54256t2 = C11112ab.m54256t(getContext(), 45.0f);
        this.f30074cz.setIntValues(point.x - iM54256t, point2.x + iM54256t);
        this.f30074cz.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
        this.f30074cz.setDuration(1600L);
        this.f30074cz.setStartDelay(1300L);
        this.f30074cz.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.bhf.SplashClickBarBtn.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SplashClickBarBtn.this.f30096tn = new LinearGradient(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0.0f, r11 + iM54256t, iM54256t2, SplashClickBarBtn.this.f30072c, (float[]) null, Shader.TileMode.CLAMP);
                SplashClickBarBtn.this.postInvalidate();
            }
        });
        this.f30092qa.playTogether(this.f30074cz);
    }

    public Animator getAnimator() {
        return this.f30092qa;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        C8825pw c8825pw = this.f30073cp;
        if (c8825pw != null) {
            if (z) {
                C7088k c7088k = this.f30093r;
                c8825pw.m41115vf(c7088k != null ? c7088k.m28315n() : 0);
            } else {
                C7088k c7088k2 = this.f30093r;
                c8825pw.m41101a(c7088k2 != null ? c7088k2.m28315n() : 0);
            }
        }
    }

    public C8825pw getShakeUtils() {
        return this.f30073cp;
    }

    public void setShakeValue(float f) {
        this.f30076e = f;
    }

    public void setDeepShakeValue(float f) {
        this.f30091pw = f;
    }

    public void setWriggleValue(float f) {
        this.f30099ww = f;
    }

    public void setTwistConfig(JSONObject jSONObject) {
        this.f30095td = jSONObject;
    }

    public void setShakeInteractConf(JSONObject jSONObject) {
        this.f30101yz = jSONObject;
    }

    public void setTwistInteractConf(JSONObject jSONObject) {
        this.f30086mg = jSONObject;
    }

    public void setCalculationMethod(int i) {
        this.f30079gn = i;
    }

    public void setCalculationTwistMethod(int i) {
        this.f30088n = i;
    }

    /* JADX INFO: renamed from: g */
    private void m29548g() {
        if (this.f30071a != null && isShown()) {
            if (this.f30071a.m27695g() == 4 || this.f30071a.m27695g() == 7) {
                if (this.f30073cp == null) {
                    if (this.f30071a.m27695g() == 4) {
                        this.f30073cp = new C8825pw(C9390c.getContext(), 1, C9420y.m44864qa().m44888dt());
                    } else if (this.f30071a.m27695g() == 7) {
                        this.f30073cp = new C8825pw(C9390c.getContext(), 2, C9420y.m44864qa().m44888dt());
                    }
                }
                this.f30073cp.m41108vf(this.f30076e);
                this.f30073cp.m41105t(this.f30091pw);
                this.f30073cp.m41100a(this.f30099ww);
                this.f30073cp.m41112vf(this.f30095td);
                this.f30073cp.m41107t(this.f30101yz);
                this.f30073cp.m41102a(this.f30086mg);
                this.f30073cp.m41104i(this.f30079gn);
                this.f30073cp.m41116w(this.f30088n);
                this.f30073cp.m41111vf(new C8825pw.vf() { // from class: com.byazt.bhf.SplashClickBarBtn.3
                    @Override // com.byazt.p505ln.C8825pw.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29568vf(int i) {
                        if (SplashClickBarBtn.this.f30090p == null || !SplashClickBarBtn.this.isShown()) {
                            return;
                        }
                        if (SplashClickBarBtn.this.f30073cp.m41114vf() && SplashClickBarBtn.this.f30093r != null) {
                            C8615w.f38228dt = true;
                        }
                        if (i != 1) {
                            if (i == 2 && SplashClickBarBtn.this.f30071a.m27695g() == 7) {
                                ((C8154vf) SplashClickBarBtn.this.f30090p.m48344vf(C8154vf.class)).m36843a();
                                SplashClickBarBtn.this.f30090p.onClick(SplashClickBarBtn.this);
                                return;
                            }
                            return;
                        }
                        if (SplashClickBarBtn.this.f30071a.m27695g() == 4) {
                            ((C8154vf) SplashClickBarBtn.this.f30090p.m48344vf(C8154vf.class)).m36849vf();
                            SplashClickBarBtn.this.f30090p.onClick(SplashClickBarBtn.this);
                        }
                    }
                });
                C8825pw c8825pw = this.f30073cp;
                C7088k c7088k = this.f30093r;
                c8825pw.m41115vf(c7088k != null ? c7088k.m28315n() : 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m29548g();
        post(new Runnable() { // from class: com.byazt.bhf.SplashClickBarBtn.4
            @Override // java.lang.Runnable
            public void run() {
                SplashClickBarBtn.this.m29565vf();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m29565vf() {
        AnimatorSet animatorSet = this.f30084l;
        if (animatorSet != null) {
            animatorSet.start();
        }
        m29562a();
        m29564t();
        m29563dt();
        m29546fo();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8825pw c8825pw = this.f30073cp;
        if (c8825pw != null) {
            C7088k c7088k = this.f30093r;
            c8825pw.m41101a(c7088k != null ? c7088k.m28315n() : 0);
        }
        AnimatorSet animatorSet = this.f30084l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f30092qa;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        SlideUpView slideUpView = this.f30077fo;
        if (slideUpView != null) {
            slideUpView.m29528a();
        }
        LottieAnimationView lottieAnimationView = this.f30081i;
        if (lottieAnimationView != null) {
            lottieAnimationView.m37940w();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29562a() {
        if (this.f30071a.m27695g() != 3) {
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.05f, 1.0f, 1.05f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        scaleAnimation.setInterpolator(new PathInterpolator(0.41f, 0.23f, 0.25f, 1.0f));
        scaleAnimation.setDuration(600L);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setRepeatCount(-1);
        startAnimation(scaleAnimation);
    }

    /* JADX INFO: renamed from: t */
    public void m29564t() {
        RockView rockView;
        if (this.f30071a.m27695g() == 4 && (rockView = this.f30102z) != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rockView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
            postDelayed(new Runnable() { // from class: com.byazt.bhf.SplashClickBarBtn.5
                @Override // java.lang.Runnable
                public void run() {
                    if (SplashClickBarBtn.this.f30102z != null) {
                        SplashClickBarBtn.this.f30102z.m29523vf();
                    }
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m29563dt() {
        if (this.f30071a.m27695g() != 7) {
            return;
        }
        postDelayed(new Runnable() { // from class: com.byazt.bhf.SplashClickBarBtn.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (SplashClickBarBtn.this.f30081i != null) {
                        SplashClickBarBtn.this.f30081i.m37932vf();
                    }
                } catch (Exception unused) {
                }
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: fo */
    private void m29546fo() {
        C7066d c7066d = this.f30071a;
        if (c7066d == null || c7066d.m27695g() != 5) {
            return;
        }
        postDelayed(new Runnable() { // from class: com.byazt.bhf.SplashClickBarBtn.7
            @Override // java.lang.Runnable
            public void run() {
                if (SplashClickBarBtn.this.f30077fo == null) {
                    return;
                }
                SplashClickBarBtn.this.f30077fo.m29529vf();
                final AnimatorSet slideUpAnimatorSet = SplashClickBarBtn.this.f30077fo.getSlideUpAnimatorSet();
                if (slideUpAnimatorSet == null) {
                    return;
                }
                slideUpAnimatorSet.start();
                slideUpAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.byazt.bhf.SplashClickBarBtn.7.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SplashClickBarBtn.this.postDelayed(new Runnable() { // from class: com.byazt.bhf.SplashClickBarBtn.7.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                slideUpAnimatorSet.start();
                            }
                        }, 200L);
                    }
                });
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: vf */
    public void m29567vf(C10012vf c10012vf) {
        this.f30090p = c10012vf;
        if (this.f30071a.m27695g() == 4 || this.f30071a.m27695g() == 7 || this.f30071a.m27695g() == 5 || c10012vf == null) {
            return;
        }
        c10012vf.m48341vf(this);
        setOnClickListener(c10012vf);
        setOnTouchListener(c10012vf);
        setId(2114387633);
    }
}
