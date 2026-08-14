package com.byazt.p797yu;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8822n;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicImageFlipSlide;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1104})
public class ImageFlipSlideGroup extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public BookPageView f50253a;

    /* JADX INFO: renamed from: dt */
    public float f50254dt;

    /* JADX INFO: renamed from: fo */
    public String f50255fo;

    /* JADX INFO: renamed from: g */
    public String f50256g;

    /* JADX INFO: renamed from: i */
    public ObjectAnimator f50257i;

    /* JADX INFO: renamed from: ju */
    public List<String> f50258ju;

    /* JADX INFO: renamed from: l */
    public String f50259l;

    /* JADX INFO: renamed from: mj */
    public boolean f50260mj;

    /* JADX INFO: renamed from: t */
    public ImageView f50261t;

    /* JADX INFO: renamed from: vf */
    public FrameLayout f50262vf;

    /* JADX INFO: renamed from: w */
    public boolean f50263w;

    /* JADX INFO: renamed from: y */
    public ImageFlipSlide f50264y;

    /* JADX INFO: renamed from: z */
    public String f50265z;

    public ImageFlipSlideGroup(Context context, boolean z) {
        super(context);
        this.f50254dt = 0.0f;
        this.f50260mj = z;
        m53651dt();
        setVisibility(4);
        post(new Runnable() { // from class: com.byazt.yu.ImageFlipSlideGroup.1
            @Override // java.lang.Runnable
            public void run() {
                ImageFlipSlideGroup.this.setVisibility(0);
            }
        });
    }

    public float getRatio() {
        return this.f50254dt;
    }

    public void setRatio(float f) {
        this.f50254dt = f;
        post(new Runnable() { // from class: com.byazt.yu.ImageFlipSlideGroup.2
            @Override // java.lang.Runnable
            public void run() {
                ImageFlipSlideGroup imageFlipSlideGroup = ImageFlipSlideGroup.this;
                if (imageFlipSlideGroup.f50260mj) {
                    imageFlipSlideGroup.f50264y.m53648vf(ImageFlipSlideGroup.this.f50254dt);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ImageFlipSlideGroup.this.f50262vf.getLayoutParams();
                    layoutParams.leftMargin = (int) (((1.0f - ImageFlipSlideGroup.this.f50254dt) - 0.5f) * r1.getWidth() * 2);
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    ImageFlipSlideGroup.this.f50262vf.setLayoutParams(layoutParams);
                    return;
                }
                Point point = new Point();
                float width = ImageFlipSlideGroup.this.getWidth();
                float width2 = ImageFlipSlideGroup.this.getWidth();
                ImageFlipSlideGroup imageFlipSlideGroup2 = ImageFlipSlideGroup.this;
                point.x = ((int) (width - (width2 * imageFlipSlideGroup2.f50254dt))) - 100;
                float height = imageFlipSlideGroup2.getHeight();
                float width3 = ImageFlipSlideGroup.this.getWidth();
                ImageFlipSlideGroup imageFlipSlideGroup3 = ImageFlipSlideGroup.this;
                float f2 = imageFlipSlideGroup3.f50254dt;
                point.y = ((int) (height - (width3 * f2))) - 100;
                if (f2 > 0.3f) {
                    double d = point.x;
                    double width4 = imageFlipSlideGroup3.getWidth() * 2;
                    ImageFlipSlideGroup imageFlipSlideGroup4 = ImageFlipSlideGroup.this;
                    point.x = (int) (d - (width4 * (((double) imageFlipSlideGroup4.f50254dt) - 0.3d)));
                    point.y = (int) (((double) point.y) + (((double) (imageFlipSlideGroup4.getHeight() / 2)) * (((double) ImageFlipSlideGroup.this.f50254dt) - 0.3d)));
                }
                ImageFlipSlideGroup.this.f50253a.m53578vf(point);
                ImageFlipSlideGroup imageFlipSlideGroup5 = ImageFlipSlideGroup.this;
                imageFlipSlideGroup5.f50253a.setAlpha(1.0f - (imageFlipSlideGroup5.f50254dt - 0.3f));
                ImageFlipSlideGroup.this.f50264y.m53649vf(ImageFlipSlideGroup.this.f50253a.getFilterAreaPath());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m53657vf(final DynamicImageFlipSlide.InterfaceC10611vf interfaceC10611vf) {
        if (this.f50263w) {
            if (interfaceC10611vf != null) {
                interfaceC10611vf.mo51711vf();
                return;
            }
            return;
        }
        this.f50263w = true;
        this.f50257i.cancel();
        if (this.f50261t != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setFillAfter(true);
            this.f50261t.setAnimation(alphaAnimation);
            alphaAnimation.start();
        }
        float[] fArr = new float[2];
        fArr[0] = this.f50254dt;
        fArr[1] = this.f50260mj ? 1.1f : 1.3f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "ratio", fArr);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.yu.ImageFlipSlideGroup.3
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
                ImageFlipSlideGroup.this.f50262vf.setVisibility(8);
                DynamicImageFlipSlide.InterfaceC10611vf interfaceC10611vf2 = interfaceC10611vf;
                if (interfaceC10611vf2 != null) {
                    interfaceC10611vf2.mo51711vf();
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: dt */
    private void m53651dt() {
        ImageFlipSlide imageFlipSlide = new ImageFlipSlide(getContext(), this.f50260mj);
        this.f50264y = imageFlipSlide;
        addView(imageFlipSlide);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f50262vf = frameLayout;
        addView(frameLayout);
        if (this.f50260mj) {
            View view = new View(getContext());
            view.setBackgroundColor(-1);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C8822n.m41060vf(getContext(), 2.0f), -1);
            layoutParams.gravity = 17;
            this.f50262vf.addView(view, layoutParams);
            ImageView imageView = new ImageView(getContext());
            C8819lg.m41042vf(getContext(), "tt_im_fs_handle", imageView, 320);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C8822n.m41060vf(getContext(), 44.0f), C8822n.m41060vf(getContext(), 44.0f));
            layoutParams2.gravity = 17;
            this.f50262vf.addView(imageView, layoutParams2);
            this.f50261t = new ImageView(getContext());
            C8819lg.m41042vf(getContext(), "tt_im_fs_tip", this.f50261t, 320);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(C8822n.m41060vf(getContext(), 196.0f), C8822n.m41060vf(getContext(), 300.0f));
            layoutParams3.gravity = 17;
            layoutParams3.topMargin = C8822n.m41060vf(getContext(), 6.0f);
            this.f50262vf.addView(this.f50261t, layoutParams3);
            return;
        }
        BookPageView bookPageView = new BookPageView(getContext());
        this.f50253a = bookPageView;
        this.f50262vf.addView(bookPageView);
    }

    /* JADX INFO: renamed from: vf */
    public void m53656vf() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "ratio", 0.15f, 0.25f);
        this.f50257i = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(700L);
        this.f50257i.setInterpolator(new LinearInterpolator());
        this.f50257i.setRepeatCount(-1);
        this.f50257i.setRepeatMode(2);
        this.f50257i.start();
    }

    /* JADX INFO: renamed from: a */
    public void m53653a() {
        ObjectAnimator objectAnimator = this.f50257i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m53658vf(String str, String str2) {
        this.f50256g = str;
        this.f50265z = str2;
    }

    /* JADX INFO: renamed from: a */
    public void m53654a(String str, String str2) {
        this.f50255fo = str;
        this.f50259l = str2;
    }

    public void setFilterColors(List<String> list) {
        this.f50258ju = list;
    }

    /* JADX INFO: renamed from: t */
    public void m53655t() {
        if (!TextUtils.isEmpty(this.f50255fo)) {
            this.f50264y.m53650vf(this.f50255fo, this.f50259l, (List<String>) null);
        } else {
            this.f50264y.m53650vf(this.f50256g, this.f50265z, this.f50258ju);
        }
    }
}
