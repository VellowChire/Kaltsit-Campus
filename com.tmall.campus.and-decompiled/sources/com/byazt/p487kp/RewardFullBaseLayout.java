package com.byazt.p487kp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.ali.user.open.jsbridge.ResultCode;
import com.byazt.bvr.AbstractC7295vf;
import com.byazt.ivl.C8456i;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, ResultCode.UCC_ERROR_USER_TOKEN_IS_NULL})
public class RewardFullBaseLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public TTProgressBar f38333a;

    /* JADX INFO: renamed from: cz */
    public int f38334cz;

    /* JADX INFO: renamed from: dt */
    public long f38335dt;

    /* JADX INFO: renamed from: fo */
    public FrameLayout f38336fo;

    /* JADX INFO: renamed from: g */
    public FrameLayout f38337g;

    /* JADX INFO: renamed from: h */
    public int f38338h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8672vf f38339i;

    /* JADX INFO: renamed from: ju */
    public FrameLayout f38340ju;

    /* JADX INFO: renamed from: l */
    public FrameLayout f38341l;

    /* JADX INFO: renamed from: lg */
    public int f38342lg;

    /* JADX INFO: renamed from: mj */
    public FrameLayout f38343mj;

    /* JADX INFO: renamed from: qa */
    public int f38344qa;

    /* JADX INFO: renamed from: t */
    public float f38345t;

    /* JADX INFO: renamed from: vf */
    public TTProgressBar f38346vf;

    /* JADX INFO: renamed from: w */
    public FrameLayout f38347w;

    /* JADX INFO: renamed from: y */
    public FrameLayout f38348y;

    /* JADX INFO: renamed from: z */
    public FrameLayout f38349z;

    /* JADX INFO: renamed from: com.byazt.kp.RewardFullBaseLayout$vf */
    public interface InterfaceC8672vf {
        /* JADX INFO: renamed from: vf */
        void mo40124vf();
    }

    public RewardFullBaseLayout(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m40122vf(AbstractC7295vf abstractC7295vf) {
        FrameLayout frameLayoutM40116i = m40116i();
        this.f38347w = frameLayoutM40116i;
        frameLayoutM40116i.setPadding(this.f38338h, this.f38342lg, this.f38344qa, this.f38334cz);
        this.f38347w.setClipChildren(false);
        this.f38347w.addView(m40114a());
        this.f38347w.addView(m40117t());
        this.f38347w.addView(m40115dt());
        addView(this.f38347w);
        this.f38343mj.addView(abstractC7295vf.mo30339g());
        this.f38337g.addView(abstractC7295vf.mo30377fo());
        this.f38336fo.addView(abstractC7295vf.m30473z());
    }

    /* JADX INFO: renamed from: a */
    private FrameLayout m40114a() {
        this.f38340ju = m40116i();
        FrameLayout frameLayoutM40116i = m40116i();
        this.f38341l = frameLayoutM40116i;
        this.f38340ju.addView(frameLayoutM40116i);
        FrameLayout frameLayoutM40116i2 = m40116i();
        this.f38343mj = frameLayoutM40116i2;
        frameLayoutM40116i2.setVisibility(8);
        this.f38341l.addView(this.f38343mj);
        FrameLayout frameLayoutM40116i3 = m40116i();
        this.f38348y = frameLayoutM40116i3;
        frameLayoutM40116i3.setVisibility(8);
        this.f38341l.addView(this.f38348y);
        this.f38349z = m40116i();
        return this.f38340ju;
    }

    /* JADX INFO: renamed from: t */
    private FrameLayout m40117t() {
        FrameLayout frameLayoutM40116i = m40116i();
        this.f38337g = frameLayoutM40116i;
        return frameLayoutM40116i;
    }

    /* JADX INFO: renamed from: dt */
    private FrameLayout m40115dt() {
        FrameLayout frameLayoutM40116i = m40116i();
        this.f38336fo = frameLayoutM40116i;
        return frameLayoutM40116i;
    }

    /* JADX INFO: renamed from: i */
    private FrameLayout m40116i() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    public FrameLayout getExpressFrameContainer() {
        return this.f38348y;
    }

    public FrameLayout getEndCardFrameContainer() {
        return this.f38337g;
    }

    public FrameLayout getWidgetFrameContainer() {
        return this.f38343mj;
    }

    public FrameLayout getTopFrameContainer() {
        return this.f38336fo;
    }

    public FrameLayout getSceneFrame() {
        return this.f38341l;
    }

    public FrameLayout getSceneFrameContainer() {
        return this.f38340ju;
    }

    public FrameLayout getEasyPlayableContainer() {
        return this.f38349z;
    }

    /* JADX INFO: renamed from: vf */
    public void m40119vf(int i) {
        if (this.f38346vf == null) {
            this.f38346vf = new TTProgressBar(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.f38346vf.setLayoutParams(layoutParams);
            try {
                C8819lg.m41043vf(getContext(), "tt_normalscreen_loading", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.kp.RewardFullBaseLayout.1
                    @Override // com.byazt.p743wj.InterfaceC10458vf
                    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo26956vf(Bitmap bitmap) {
                        RewardFullBaseLayout.this.f38346vf.setIndeterminateDrawable(C8456i.m38669vf(RewardFullBaseLayout.this.getContext(), new BitmapDrawable(RewardFullBaseLayout.this.getContext().getResources(), bitmap), 0, 360, 0.5f, 0.5f));
                    }
                }, 320);
            } catch (Throwable unused) {
            }
            addView(this.f38346vf);
        }
        this.f38346vf.setVisibility(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m40121vf(int i, TTProgressBar tTProgressBar) {
        TTProgressBar tTProgressBar2 = this.f38333a;
        if (tTProgressBar2 != null) {
            tTProgressBar2.setVisibility(8);
            removeView(this.f38333a);
        }
        if (tTProgressBar == null) {
            return;
        }
        this.f38333a = tTProgressBar;
        addView(tTProgressBar);
        this.f38333a.setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f38339i == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f38345t = motionEvent.getY();
            this.f38335dt = System.currentTimeMillis();
        } else if (action == 1) {
            float y = motionEvent.getY();
            float f = this.f38345t;
            if (y < f && Math.abs(y - f) > C11112ab.m54256t(getContext(), 30.0f)) {
                this.f38339i.mo40124vf();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    public void m40123vf(InterfaceC8672vf interfaceC8672vf) {
        this.f38339i = interfaceC8672vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m40118vf() {
        this.f38339i = null;
    }

    /* JADX INFO: renamed from: vf */
    public void m40120vf(int i, int i2, int i3, int i4) {
        this.f38338h = i;
        this.f38342lg = i2;
        this.f38344qa = i3;
        this.f38334cz = i4;
    }
}
