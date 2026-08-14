package com.byazt.p664sv;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sv.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public abstract class AbstractC10053l extends RecyclerView.AbstractC10034l {

    /* JADX INFO: renamed from: a */
    public Scroller f45395a;

    /* JADX INFO: renamed from: t */
    public final RecyclerView.AbstractC10030h f45396t = new RecyclerView.AbstractC10030h() { // from class: com.byazt.sv.l.1

        /* JADX INFO: renamed from: vf */
        public boolean f45399vf = false;

        @Override // com.byazt.p664sv.RecyclerView.AbstractC10030h
        /* JADX INFO: renamed from: vf */
        public void mo47183vf(RecyclerView recyclerView, int i) {
            super.mo47183vf(recyclerView, i);
            if (i == 0 && this.f45399vf) {
                this.f45399vf = false;
                AbstractC10053l.this.m48940vf();
            }
        }

        @Override // com.byazt.p664sv.RecyclerView.AbstractC10030h
        /* JADX INFO: renamed from: vf */
        public void mo47184vf(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f45399vf = true;
        }
    };

    /* JADX INFO: renamed from: vf */
    public RecyclerView f45397vf;

    /* JADX INFO: renamed from: vf */
    public abstract int mo48841vf(RecyclerView.AbstractC10029g abstractC10029g, int i, int i2);

    /* JADX INFO: renamed from: vf */
    public abstract View mo48842vf(RecyclerView.AbstractC10029g abstractC10029g);

    /* JADX INFO: renamed from: vf */
    public abstract int[] mo48843vf(RecyclerView.AbstractC10029g abstractC10029g, View view);

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10034l
    /* JADX INFO: renamed from: vf */
    public boolean mo48645vf(int i, int i2) {
        RecyclerView.AbstractC10029g layoutManager = this.f45397vf.getLayoutManager();
        if (layoutManager == null || this.f45397vf.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f45397vf.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && m48937a(layoutManager, i, i2);
    }

    /* JADX INFO: renamed from: vf */
    public void m48941vf(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f45397vf;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                m48938t();
            }
            this.f45397vf = recyclerView;
            if (recyclerView != null) {
                m48936a();
                this.f45395a = new Scroller(this.f45397vf.getContext(), new DecelerateInterpolator());
                m48940vf();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48936a() throws IllegalStateException {
        if (this.f45397vf.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f45397vf.m48460vf(this.f45396t);
        this.f45397vf.setOnFlingListener(this);
    }

    /* JADX INFO: renamed from: t */
    private void m48938t() {
        this.f45397vf.m48409a(this.f45396t);
        this.f45397vf.setOnFlingListener(null);
    }

    /* JADX INFO: renamed from: a */
    private boolean m48937a(RecyclerView.AbstractC10029g abstractC10029g, int i, int i2) {
        RecyclerView.AbstractC10041tn abstractC10041tnM48939t;
        int iMo48841vf;
        if (!(abstractC10029g instanceof RecyclerView.AbstractC10041tn.a) || (abstractC10041tnM48939t = m48939t(abstractC10029g)) == null || (iMo48841vf = mo48841vf(abstractC10029g, i, i2)) == -1) {
            return false;
        }
        abstractC10041tnM48939t.m48741t(iMo48841vf);
        abstractC10029g.m48613vf(abstractC10041tnM48939t);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m48940vf() {
        RecyclerView.AbstractC10029g layoutManager;
        View viewMo48842vf;
        RecyclerView recyclerView = this.f45397vf;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo48842vf = mo48842vf(layoutManager)) == null) {
            return;
        }
        int[] iArrMo48843vf = mo48843vf(layoutManager, viewMo48842vf);
        int i = iArrMo48843vf[0];
        if (i == 0 && iArrMo48843vf[1] == 0) {
            return;
        }
        this.f45397vf.m48454vf(i, iArrMo48843vf[1]);
    }

    /* JADX INFO: renamed from: t */
    public RecyclerView.AbstractC10041tn m48939t(RecyclerView.AbstractC10029g abstractC10029g) {
        return mo48840a(abstractC10029g);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public C10057w mo48840a(RecyclerView.AbstractC10029g abstractC10029g) {
        if (abstractC10029g instanceof RecyclerView.AbstractC10041tn.a) {
            return new C10057w(this.f45397vf.getContext()) { // from class: com.byazt.sv.l.2
                @Override // com.byazt.p664sv.C10057w, com.byazt.p664sv.RecyclerView.AbstractC10041tn
                /* JADX INFO: renamed from: vf */
                public void mo48747vf(View view, RecyclerView.C10024c c10024c, RecyclerView.AbstractC10041tn.vf vfVar) {
                    AbstractC10053l abstractC10053l = AbstractC10053l.this;
                    RecyclerView recyclerView = abstractC10053l.f45397vf;
                    if (recyclerView != null) {
                        int[] iArrMo48843vf = abstractC10053l.mo48843vf(recyclerView.getLayoutManager(), view);
                        int i = iArrMo48843vf[0];
                        int i2 = iArrMo48843vf[1];
                        int iM48990vf = m48990vf(Math.max(Math.abs(i), Math.abs(i2)));
                        if (iM48990vf > 0) {
                            vfVar.update(i, i2, iM48990vf, ((C10057w) this).f45465a);
                        }
                    }
                }

                @Override // com.byazt.p664sv.C10057w
                /* JADX INFO: renamed from: vf */
                public float mo48845vf(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }
}
