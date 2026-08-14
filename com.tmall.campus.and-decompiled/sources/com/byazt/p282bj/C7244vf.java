package com.byazt.p282bj;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11112ab;
import com.byazt.p823zt.C11192a;
import com.byazt.p823zt.C11201y;
import com.byazt.sto.C10008a;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.byazt.bj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1402, 16})
public class C7244vf {

    /* JADX INFO: renamed from: a */
    public final C7088k f30368a;

    /* JADX INFO: renamed from: dt */
    public ViewGroup f30369dt;

    /* JADX INFO: renamed from: fo */
    public final InterfaceC7747a f30370fo;

    /* JADX INFO: renamed from: g */
    public ObjectAnimator f30371g;

    /* JADX INFO: renamed from: i */
    public View f30372i;

    /* JADX INFO: renamed from: mj */
    public TextView f30373mj;

    /* JADX INFO: renamed from: t */
    public ImageView f30374t;

    /* JADX INFO: renamed from: vf */
    public final TTBaseVideoActivity f30375vf;

    /* JADX INFO: renamed from: w */
    public LinearLayout f30376w;

    /* JADX INFO: renamed from: y */
    public ObjectAnimator f30377y;

    public C7244vf(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, InterfaceC7747a interfaceC7747a) {
        this.f30375vf = tTBaseVideoActivity;
        this.f30368a = c7088k;
        this.f30370fo = interfaceC7747a;
    }

    /* JADX INFO: renamed from: vf */
    public void m29928vf(ViewGroup viewGroup, View view) {
        this.f30369dt = viewGroup;
        this.f30372i = view;
        this.f30374t = new ImageView(this.f30375vf);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C11112ab.m54256t(this.f30375vf, 76.0f));
        layoutParams.gravity = 80;
        this.f30374t.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f30369dt.addView(this.f30374t, layoutParams);
    }

    /* JADX INFO: renamed from: vf */
    public void m29925vf() {
        int iM54250lg;
        LinearLayout linearLayout = new LinearLayout(this.f30375vf);
        this.f30376w = linearLayout;
        linearLayout.setGravity(1);
        this.f30376w.setPadding(0, C11112ab.m54256t(this.f30375vf, 16.0f), 0, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C11112ab.m54256t(this.f30375vf, 76.0f));
        TextView textView = new TextView(this.f30375vf);
        this.f30373mj = textView;
        textView.setTextSize(12.0f);
        this.f30373mj.setTextColor(-1);
        this.f30373mj.setSingleLine();
        this.f30373mj.setEllipsize(TextUtils.TruncateAt.START);
        this.f30373mj.setGravity(5);
        this.f30373mj.setMaxWidth(C11112ab.m54256t(this.f30375vf, 260.0f));
        this.f30376w.addView(this.f30373mj);
        TextView textView2 = new TextView(this.f30375vf);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        textView2.setGravity(17);
        textView2.setSingleLine();
        textView2.setText("取消");
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.bj.vf.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7244vf.this.m29923dt();
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = C11112ab.m54256t(this.f30375vf, 10.0f);
        this.f30376w.addView(textView2, layoutParams2);
        m29926vf(25, C7104ox.m28709a(this.f30368a));
        int iM54256t = C11112ab.m54256t(this.f30375vf, 76.0f);
        this.f30369dt.addView(this.f30376w, layoutParams);
        try {
            int iM54950a = C11201y.m54950a(this.f30375vf);
            if (C11112ab.m54237dt((Activity) this.f30375vf)) {
                iM54250lg = (C11201y.m54955t(this.f30375vf) - iM54950a) - m29922a();
            } else {
                iM54250lg = C11112ab.m54250lg(this.f30375vf);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f30376w, "translationY", iM54950a, (iM54950a - iM54256t) + iM54250lg);
            this.f30377y = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(300L);
            this.f30377y.start();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f30372i, "translationY", 0.0f, -iM54256t);
            this.f30371g = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(300L);
            this.f30371g.start();
        } catch (Throwable th) {
            C8826qa.m41125dt(DinamicConstant.DEFAULT_TEMPLATE_TYPE, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public int m29922a() {
        int identifier = this.f30375vf.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return this.f30375vf.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m29926vf(final int i, String str) {
        C8661a.m40084vf(str).type(2).config(Bitmap.Config.ARGB_8888).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.bj.vf.2
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i2, String str2, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                try {
                    Bitmap result = interfaceC10800qa.getResult();
                    if (result == null) {
                        return;
                    }
                    if (result.getConfig() == Bitmap.Config.RGB_565) {
                        result = result.copy(Bitmap.Config.ARGB_8888, true);
                    }
                    Bitmap bitmapM54927vf = C11192a.m54927vf(C7244vf.this.f30375vf, result, i);
                    if (bitmapM54927vf == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(C7244vf.this.f30375vf.getResources(), bitmapM54927vf);
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.bj.vf.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C7244vf.this.f30376w != null) {
                                C7244vf.this.f30376w.setBackgroundColor(Color.parseColor("#66000000"));
                            }
                            if (C7244vf.this.f30374t != null) {
                                C7244vf.this.f30374t.setImageDrawable(bitmapDrawable);
                            }
                        }
                    });
                } catch (Throwable th) {
                    C8826qa.m41125dt(DinamicConstant.DEFAULT_TEMPLATE_TYPE, th.getMessage());
                }
            }
        }, 4);
    }

    /* JADX INFO: renamed from: t */
    public void m29924t() {
        m29923dt();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f30372i, "alpha", 1.0f, 0.3f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.bj.vf.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C7244vf.this.f30372i.setAlpha(1.0f);
                C7244vf.this.f30370fo.mo30533g();
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: vf */
    public void m29929vf(C10008a c10008a) {
        C7076fo c7076fo = new C7076fo();
        c7076fo.m27886t(true);
        if (c10008a != null) {
            c10008a.m48342vf(c7076fo);
            c10008a.mo30494vf(null, c7076fo);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m29923dt() {
        ObjectAnimator objectAnimator = this.f30377y;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f30377y.cancel();
            this.f30377y = null;
        }
        ObjectAnimator objectAnimator2 = this.f30371g;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            this.f30371g.cancel();
            this.f30371g = null;
        }
        LinearLayout linearLayout = this.f30376w;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        View view = this.f30372i;
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        ImageView imageView = this.f30374t;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        this.f30370fo.mo30540y();
    }

    /* JADX INFO: renamed from: vf */
    public void m29927vf(long j) {
        TextView textView = this.f30373mj;
        if (textView != null) {
            textView.setText("已为您加载更多详情，" + j + "秒后拉起展示");
        }
    }
}
