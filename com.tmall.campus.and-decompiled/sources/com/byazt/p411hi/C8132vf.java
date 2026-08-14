package com.byazt.p411hi;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.byazt.fal.AbstractC7748vf;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p271az.C7073em;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7115tn;
import com.byazt.p399gv.C8070l;
import com.byazt.p427hz.C8196w;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: renamed from: com.byazt.hi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 788, 16})
public class C8132vf implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public final Context f35153a;

    /* JADX INFO: renamed from: h */
    public final InterfaceC7747a f35157h;

    /* JADX INFO: renamed from: i */
    public final int f35158i;

    /* JADX INFO: renamed from: mj */
    public PlayableVideoContainer f35161mj;

    /* JADX INFO: renamed from: t */
    public final C7088k f35162t;

    /* JADX INFO: renamed from: vf */
    public final String f35163vf;

    /* JADX INFO: renamed from: w */
    public FrameLayout f35164w;

    /* JADX INFO: renamed from: y */
    public C8131t f35165y;

    /* JADX INFO: renamed from: z */
    public boolean f35166z;

    /* JADX INFO: renamed from: dt */
    public final HandlerC8813gn f35154dt = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: g */
    public boolean f35156g = false;

    /* JADX INFO: renamed from: fo */
    public boolean f35155fo = true;

    /* JADX INFO: renamed from: l */
    public boolean f35160l = false;

    /* JADX INFO: renamed from: ju */
    public boolean f35159ju = false;

    public C8132vf(String str, Activity activity, C7088k c7088k, int i, InterfaceC7747a interfaceC7747a, FrameLayout frameLayout) {
        this.f35163vf = str;
        this.f35153a = activity;
        this.f35162t = c7088k;
        this.f35158i = i;
        if (!C7115tn.m28849dt(c7088k)) {
            this.f35164w = frameLayout;
        }
        m36571i();
        this.f35157h = interfaceC7747a;
    }

    /* JADX INFO: renamed from: i */
    private void m36571i() {
        if (this.f35164w == null) {
            return;
        }
        if (C7073em.m27822a(this.f35162t) == 1) {
            PlayableVideoContainer playableVideoContainer = new PlayableVideoContainer(this.f35153a);
            playableVideoContainer.setBackgroundColor(0);
            playableVideoContainer.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C11112ab.m54256t(this.f35153a, 156.0f), C11112ab.m54256t(this.f35153a, 87.0f));
            layoutParams.gravity = BadgeDrawable.TOP_END;
            layoutParams.topMargin = C11112ab.m54256t(this.f35153a, 55.0f);
            layoutParams.rightMargin = C11112ab.m54256t(this.f35153a, 20.0f);
            this.f35164w.addView(playableVideoContainer, layoutParams);
            this.f35161mj = playableVideoContainer;
            return;
        }
        PlayableVideoContainer playableVideoContainer2 = new PlayableVideoContainer(this.f35153a);
        playableVideoContainer2.setBackgroundColor(0);
        playableVideoContainer2.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C11112ab.m54256t(this.f35153a, 73.0f), C11112ab.m54256t(this.f35153a, 130.0f));
        layoutParams2.gravity = BadgeDrawable.TOP_END;
        layoutParams2.topMargin = C11112ab.m54256t(this.f35153a, 55.0f);
        layoutParams2.rightMargin = C11112ab.m54256t(this.f35153a, 30.0f);
        this.f35164w.addView(playableVideoContainer2, layoutParams2);
        this.f35161mj = playableVideoContainer2;
    }

    /* JADX INFO: renamed from: vf */
    public void m36584vf(long j, boolean z) {
        PlayableVideoContainer playableVideoContainer;
        this.f35159ju = true;
        this.f35155fo = z;
        m36575vf(j);
        if (this.f35156g) {
            if (this.f35157h != null && (playableVideoContainer = this.f35161mj) != null) {
                playableVideoContainer.postDelayed(new Runnable() { // from class: com.byazt.hi.vf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8132vf.this.m36568fo();
                    }
                }, 500L);
                this.f35161mj.setCustomClickListener(new View.OnClickListener() { // from class: com.byazt.hi.vf.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (C8132vf.this.f35164w != null) {
                            C8132vf.this.m36583vf();
                            C8132vf.this.f35157h.mo30530a();
                        }
                    }
                });
            } else if (C8070l.m36175vf(this.f35162t)) {
                m36578w();
            } else {
                m36572mj();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36583vf() {
        this.f35159ju = false;
        m36581dt();
        m36578w();
    }

    /* JADX INFO: renamed from: w */
    private void m36578w() {
        C11112ab.m54270vf((View) this.f35164w, 8);
        C11112ab.m54270vf((View) this.f35161mj, 8);
    }

    /* JADX INFO: renamed from: mj */
    private void m36572mj() {
        C11112ab.m54270vf((View) this.f35164w, 0);
        C11112ab.m54270vf((View) this.f35161mj, 0);
    }

    /* JADX INFO: renamed from: vf */
    private void m36575vf(long j) {
        if (this.f35161mj == null) {
            return;
        }
        if (this.f35157h != null || C8070l.m36175vf(this.f35162t)) {
            if (this.f35156g) {
                C8131t c8131t = this.f35165y;
                if (c8131t != null) {
                    c8131t.mo33175a(j);
                    this.f35165y.mo34031vf(j);
                    return;
                }
                return;
            }
            this.f35156g = true;
            C8196w c8196wM28724vf = C7104ox.m28724vf(1, this.f35162t);
            c8196wM28724vf.setCid(this.f35162t.mo28171dt());
            c8196wM28724vf.setWidth(this.f35161mj.getWidth());
            c8196wM28724vf.setHeight(this.f35161mj.getHeight());
            c8196wM28724vf.setLogExtra(this.f35162t.mo28488w_());
            c8196wM28724vf.setCurrent(j);
            c8196wM28724vf.setQuiet(this.f35155fo);
            if (C8070l.m36175vf(this.f35162t)) {
                c8196wM28724vf.setAudio(true);
            }
            C8131t c8131t2 = new C8131t(this.f35153a, this.f35161mj.getVideoContainer(), this.f35162t, null);
            this.f35165y = c8131t2;
            c8131t2.m34033vf(new AbstractC7748vf.vf() { // from class: com.byazt.hi.vf.3
                @Override // com.byazt.fal.AbstractC7748vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo34051vf() {
                    if (C8132vf.this.f35157h == null) {
                        if (!C8070l.m36175vf(C8132vf.this.f35162t) || C8132vf.this.f35165y == null || C8132vf.this.f35165y.mo33191i()) {
                            return;
                        }
                        C8132vf.this.m36583vf();
                        return;
                    }
                    C8132vf.this.m36583vf();
                    C8132vf.this.f35157h.mo30536t();
                }

                @Override // com.byazt.fal.AbstractC7748vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo34052vf(int i, String str) {
                    if (i == 308) {
                        return;
                    }
                    C8132vf.this.f35161mj.m36546vf(true);
                }

                @Override // com.byazt.fal.AbstractC7748vf.vf
                /* JADX INFO: renamed from: a */
                public void mo34049a() {
                    C8132vf.this.f35161mj.m36546vf(true);
                    if (C8132vf.this.f35157h != null) {
                        C8132vf.this.f35157h.mo30532fo();
                    }
                }

                @Override // com.byazt.fal.AbstractC7748vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo34053vf(long j2, long j3) {
                    C8132vf.this.f35161mj.m36546vf(false);
                    if (C8132vf.this.f35157h != null) {
                        C8132vf.this.f35157h.mo30537vf(j2, j3);
                    }
                }

                @Override // com.byazt.fal.AbstractC7748vf.vf
                /* JADX INFO: renamed from: t */
                public void mo34050t() {
                    C8132vf.this.m36579y();
                }
            });
            this.f35165y.mo33175a(j);
            this.f35165y.mo34044vf(c8196wM28724vf);
            if (this.f35157h != null) {
                this.f35165y.m36564e();
                this.f35165y.m36565mj(false);
                this.f35161mj.m36544vf();
            } else {
                if (C8070l.m36175vf(this.f35162t)) {
                    this.f35165y.m36565mj(true);
                }
                m36569g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m36579y() {
        this.f35160l = true;
        if (this.f35166z) {
            this.f35166z = false;
            m36580a();
        }
        m36585vf(this.f35155fo);
    }

    /* JADX INFO: renamed from: a */
    public void m36580a() {
        if (this.f35159ju && this.f35156g && this.f35165y != null) {
            this.f35154dt.removeMessages(1);
            if (this.f35160l) {
                this.f35165y.mo34045w();
            } else {
                this.f35166z = true;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m36582t() {
        if (this.f35159ju && this.f35156g && this.f35165y != null) {
            this.f35166z = false;
            this.f35154dt.sendEmptyMessageDelayed(1, 2000L);
            if (this.f35165y.m34026sh()) {
                return;
            }
            this.f35165y.mo34047y();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m36581dt() {
        C8131t c8131t = this.f35165y;
        if (c8131t == null) {
            return;
        }
        c8131t.mo34011fo();
        this.f35165y = null;
        this.f35156g = false;
        this.f35166z = false;
        this.f35160l = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m36585vf(boolean z) {
        C8131t c8131t = this.f35165y;
        if (c8131t == null) {
            return;
        }
        this.f35155fo = z;
        c8131t.mo33180a(z);
    }

    /* JADX INFO: renamed from: g */
    private void m36569g() {
        PlayableVideoContainer playableVideoContainer = this.f35161mj;
        if (playableVideoContainer == null) {
            return;
        }
        playableVideoContainer.m36543a(true);
        this.f35154dt.sendEmptyMessageDelayed(1, 2000L);
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        PlayableVideoContainer playableVideoContainer = this.f35161mj;
        if (playableVideoContainer == null) {
            return;
        }
        playableVideoContainer.m36543a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fo */
    public void m36568fo() {
        if (this.f35161mj == null || this.f35164w == null) {
            return;
        }
        m36572mj();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f35161mj, "translationX", -C11112ab.m54256t(this.f35153a, 150.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f35161mj, "translationY", -C11112ab.m54256t(this.f35153a, 100.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f35161mj, "alpha", 0.1f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(500L);
        animatorSet.start();
    }
}
