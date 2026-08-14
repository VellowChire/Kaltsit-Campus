package com.byazt.p664sv;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sv.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10049g extends AbstractC10053l {

    /* JADX INFO: renamed from: a */
    public AbstractC10058y f45340a;

    /* JADX INFO: renamed from: t */
    public AbstractC10058y f45341t;

    @Override // com.byazt.p664sv.AbstractC10053l
    /* JADX INFO: renamed from: vf */
    public int[] mo48843vf(RecyclerView.AbstractC10029g abstractC10029g, View view) {
        int[] iArr = new int[2];
        if (abstractC10029g.mo48592t()) {
            iArr[0] = m48838vf(abstractC10029g, view, m48837i(abstractC10029g));
        } else {
            iArr[0] = 0;
        }
        if (abstractC10029g.mo48557dt()) {
            iArr[1] = m48838vf(abstractC10029g, view, m48836dt(abstractC10029g));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // com.byazt.p664sv.AbstractC10053l
    /* JADX INFO: renamed from: vf */
    public View mo48842vf(RecyclerView.AbstractC10029g abstractC10029g) {
        if (abstractC10029g.mo48557dt()) {
            return m48839vf(abstractC10029g, m48836dt(abstractC10029g));
        }
        if (abstractC10029g.mo48592t()) {
            return m48839vf(abstractC10029g, m48837i(abstractC10029g));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.p664sv.AbstractC10053l
    /* JADX INFO: renamed from: vf */
    public int mo48841vf(RecyclerView.AbstractC10029g abstractC10029g, int i, int i2) {
        View viewM48835a;
        int iM48551dt;
        PointF pointFMo48751t;
        int iM48576mg = abstractC10029g.m48576mg();
        if (iM48576mg == 0) {
            return -1;
        }
        if (abstractC10029g.mo48557dt()) {
            viewM48835a = m48835a(abstractC10029g, m48836dt(abstractC10029g));
        } else {
            viewM48835a = abstractC10029g.mo48592t() ? m48835a(abstractC10029g, m48837i(abstractC10029g)) : null;
        }
        if (viewM48835a == null || (iM48551dt = abstractC10029g.m48551dt(viewM48835a)) == -1) {
            return -1;
        }
        boolean z = false;
        if (!abstractC10029g.mo48592t() ? i2 > 0 : i > 0) {
            z = true;
        }
        return (!(abstractC10029g instanceof RecyclerView.AbstractC10041tn.a) || (pointFMo48751t = ((RecyclerView.AbstractC10041tn.a) abstractC10029g).mo48751t(iM48576mg - 1)) == null || (pointFMo48751t.x >= 0.0f && pointFMo48751t.y >= 0.0f)) ? z ? iM48551dt + 1 : iM48551dt : z ? iM48551dt - 1 : iM48551dt;
    }

    @Override // com.byazt.p664sv.AbstractC10053l
    /* JADX INFO: renamed from: a */
    public C10057w mo48840a(RecyclerView.AbstractC10029g abstractC10029g) {
        if (abstractC10029g instanceof RecyclerView.AbstractC10041tn.a) {
            return new C10057w(this.f45397vf.getContext()) { // from class: com.byazt.sv.g.1
                @Override // com.byazt.p664sv.C10057w, com.byazt.p664sv.RecyclerView.AbstractC10041tn
                /* JADX INFO: renamed from: vf */
                public void mo48747vf(View view, RecyclerView.C10024c c10024c, RecyclerView.AbstractC10041tn.vf vfVar) {
                    C10049g c10049g = C10049g.this;
                    int[] iArrMo48843vf = c10049g.mo48843vf(c10049g.f45397vf.getLayoutManager(), view);
                    int i = iArrMo48843vf[0];
                    int i2 = iArrMo48843vf[1];
                    int iM48990vf = m48990vf(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iM48990vf > 0) {
                        vfVar.update(i, i2, iM48990vf, ((C10057w) this).f45465a);
                    }
                }

                @Override // com.byazt.p664sv.C10057w
                /* JADX INFO: renamed from: vf */
                public float mo48845vf(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }

                @Override // com.byazt.p664sv.C10057w
                /* JADX INFO: renamed from: a */
                public int mo48844a(int i) {
                    return Math.min(100, super.mo48844a(i));
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private int m48838vf(RecyclerView.AbstractC10029g abstractC10029g, View view, AbstractC10058y abstractC10058y) {
        int iMo49001i;
        int iMo49006vf = abstractC10058y.mo49006vf(view) + (abstractC10058y.mo49002i(view) / 2);
        if (abstractC10029g.m48575lg()) {
            iMo49001i = abstractC10058y.mo49004t() + (abstractC10058y.mo49009w() / 2);
        } else {
            iMo49001i = abstractC10058y.mo49001i() / 2;
        }
        return iMo49006vf - iMo49001i;
    }

    /* JADX INFO: renamed from: vf */
    private View m48839vf(RecyclerView.AbstractC10029g abstractC10029g, AbstractC10058y abstractC10058y) {
        int iMo49001i;
        int iM48594tn = abstractC10029g.m48594tn();
        View view = null;
        if (iM48594tn == 0) {
            return null;
        }
        if (abstractC10029g.m48575lg()) {
            iMo49001i = abstractC10058y.mo49004t() + (abstractC10058y.mo49009w() / 2);
        } else {
            iMo49001i = abstractC10058y.mo49001i() / 2;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iM48594tn; i2++) {
            View viewM48631y = abstractC10029g.m48631y(i2);
            int iAbs = Math.abs((abstractC10058y.mo49006vf(viewM48631y) + (abstractC10058y.mo49002i(viewM48631y) / 2)) - iMo49001i);
            if (iAbs < i) {
                view = viewM48631y;
                i = iAbs;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: a */
    private View m48835a(RecyclerView.AbstractC10029g abstractC10029g, AbstractC10058y abstractC10058y) {
        int iM48594tn = abstractC10029g.m48594tn();
        View view = null;
        if (iM48594tn == 0) {
            return null;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iM48594tn; i2++) {
            View viewM48631y = abstractC10029g.m48631y(i2);
            int iMo49006vf = abstractC10058y.mo49006vf(viewM48631y);
            if (iMo49006vf < i) {
                view = viewM48631y;
                i = iMo49006vf;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: dt */
    private AbstractC10058y m48836dt(RecyclerView.AbstractC10029g abstractC10029g) {
        AbstractC10058y abstractC10058y = this.f45340a;
        if (abstractC10058y == null || abstractC10058y.f45473vf != abstractC10029g) {
            this.f45340a = AbstractC10058y.m48994a(abstractC10029g);
        }
        return this.f45340a;
    }

    /* JADX INFO: renamed from: i */
    private AbstractC10058y m48837i(RecyclerView.AbstractC10029g abstractC10029g) {
        AbstractC10058y abstractC10058y = this.f45341t;
        if (abstractC10058y == null || abstractC10058y.f45473vf != abstractC10029g) {
            this.f45341t = AbstractC10058y.m48995vf(abstractC10029g);
        }
        return this.f45341t;
    }
}
