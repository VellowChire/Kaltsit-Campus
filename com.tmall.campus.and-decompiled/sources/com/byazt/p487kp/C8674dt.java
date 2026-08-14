package com.byazt.p487kp;

import android.view.View;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p271az.C7088k;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p557nz.C9265t;
import com.byazt.p557nz.C9266vf;
import com.byazt.p557nz.RewardDrawRecyclerView;
import com.byazt.p557nz.RewardGuideSlideUp;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.kp.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, 71})
public class C8674dt extends C8673a {

    /* JADX INFO: renamed from: c */
    public float f38365c;

    /* JADX INFO: renamed from: cp */
    public boolean f38366cp;

    /* JADX INFO: renamed from: cz */
    public C9266vf f38367cz;

    /* JADX INFO: renamed from: h */
    public boolean f38368h;

    /* JADX INFO: renamed from: jq */
    public C9265t f38369jq;

    /* JADX INFO: renamed from: lg */
    public RewardGuideSlideUp f38370lg;

    /* JADX INFO: renamed from: ot */
    public boolean f38371ot;

    /* JADX INFO: renamed from: qa */
    public RewardDrawRecyclerView f38372qa;

    /* JADX INFO: renamed from: tn */
    public float f38373tn;

    public C8674dt(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z) {
        super(tTBaseVideoActivity, c7088k, z);
        this.f38371ot = true;
    }

    /* JADX INFO: renamed from: vf */
    public void m40154vf(float[] fArr) {
        this.f38373tn = fArr[0];
        this.f38365c = fArr[1];
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        super.mo40138vf();
        this.f38372qa = (RewardDrawRecyclerView) this.f38358mj.findViewById(2114387885);
        C9265t c9265t = new C9265t(this.f38351a, 0, false);
        this.f38369jq = c9265t;
        this.f38372qa.setLayoutManager(c9265t);
        C9266vf c9266vf = new C9266vf(this.f38351a, this.f38373tn, this.f38365c);
        this.f38367cz = c9266vf;
        this.f38372qa.setAdapter(c9266vf);
        if (this.f38368h) {
            RewardGuideSlideUp rewardGuideSlideUp = (RewardGuideSlideUp) this.f38358mj.findViewById(2114387966);
            this.f38370lg = rewardGuideSlideUp;
            rewardGuideSlideUp.m43691vf();
        }
    }

    /* JADX INFO: renamed from: a */
    public RecyclerView m40149a() {
        return this.f38372qa;
    }

    /* JADX INFO: renamed from: t */
    public C9266vf m40152t() {
        return this.f38367cz;
    }

    /* JADX INFO: renamed from: dt */
    public C9265t m40150dt() {
        return this.f38369jq;
    }

    /* JADX INFO: renamed from: i */
    public void m40151i() {
        if (this.f38368h && this.f38371ot) {
            this.f38358mj.postDelayed(new Runnable() { // from class: com.byazt.kp.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C8674dt.this.f38368h && C8674dt.this.f38371ot) {
                        C8674dt.this.f38371ot = false;
                        C11112ab.m54270vf((View) C8674dt.this.f38370lg, 0);
                        C8674dt.this.f38370lg.getSlideUpAnimatorSet().start();
                        C8674dt.this.f38366cp = true;
                        C8674dt.this.f38358mj.postDelayed(new Runnable() { // from class: com.byazt.kp.dt.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C8674dt.this.m40155w();
                            }
                        }, C3774b.f5560a);
                    }
                }
            }, 0L);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m40155w() {
        if (this.f38368h) {
            this.f38371ot = false;
            if (this.f38366cp) {
                C11112ab.m54270vf((View) this.f38370lg, 8);
                RewardGuideSlideUp rewardGuideSlideUp = this.f38370lg;
                if (rewardGuideSlideUp != null) {
                    rewardGuideSlideUp.m43690a();
                }
                this.f38366cp = false;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40153vf(boolean z) {
        C9265t c9265t = this.f38369jq;
        if (c9265t == null) {
            return;
        }
        c9265t.m43754a(false);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: fo */
    public void mo40129fo() {
        super.mo40129fo();
        m40155w();
    }
}
