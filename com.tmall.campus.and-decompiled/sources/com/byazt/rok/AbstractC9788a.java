package com.byazt.rok;

import android.graphics.Rect;
import android.view.View;
import com.byazt.p664sv.C10051i;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rok.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1021, 63})
public abstract class AbstractC9788a extends RecyclerView.AbstractC10030h {

    /* JADX INFO: renamed from: a */
    public C9792vf f44030a;

    /* JADX INFO: renamed from: t */
    public int f44031t;

    /* JADX INFO: renamed from: vf */
    public boolean f44032vf = false;

    /* JADX INFO: renamed from: a */
    public abstract void mo47179a(RecyclerView recyclerView, int i);

    /* JADX INFO: renamed from: vf */
    public abstract void mo47180vf();

    /* JADX INFO: renamed from: vf */
    public abstract void mo47181vf(int i, int i2);

    /* JADX INFO: renamed from: vf */
    public abstract void mo47182vf(int i, View view);

    public AbstractC9788a(C9792vf c9792vf) {
        this.f44030a = c9792vf;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10030h
    /* JADX INFO: renamed from: vf */
    public void mo47183vf(RecyclerView recyclerView, int i) {
        super.mo47183vf(recyclerView, i);
        C10051i c10051i = (C10051i) recyclerView.getLayoutManager();
        if (i == 0) {
            int iM48913z = c10051i.m48913z();
            if (!m47178vf(c10051i.mo48538a(iM48913z), 50)) {
                iM48913z--;
            }
            int iMax = Math.max(0, Math.max(iM48913z, this.f44031t));
            for (int iMin = Math.min(this.f44031t, iM48913z); iMin <= iMax; iMin++) {
                mo47182vf(iMin, c10051i.mo48538a(iMin));
            }
            this.f44031t = iM48913z;
            int iM48576mg = c10051i.m48576mg();
            this.f44030a.m47215vf(recyclerView);
            if ((iM48913z == iM48576mg - 1 && this.f44032vf) || iM48576mg == 1) {
                mo47180vf();
            }
        }
        mo47179a(recyclerView, i);
    }

    /* JADX INFO: renamed from: vf */
    private int m47177vf(View view) {
        Rect rect = new Rect();
        if (!view.getLocalVisibleRect(rect) || view.getMeasuredHeight() <= 0) {
            return -1;
        }
        return (rect.height() * 100) / view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m47178vf(View view, int i) {
        return view != null && view.getLocalVisibleRect(new Rect()) && view.getVisibility() == 0 && m47177vf(view) >= i;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10030h
    /* JADX INFO: renamed from: vf */
    public void mo47184vf(RecyclerView recyclerView, int i, int i2) {
        super.mo47184vf(recyclerView, i, i2);
        if (i2 == 0) {
            C10051i c10051i = (C10051i) recyclerView.getLayoutManager();
            this.f44031t = c10051i.m48897fo();
            int iM48913z = c10051i.m48913z();
            if (!m47178vf(c10051i.mo48538a(iM48913z), 50)) {
                iM48913z--;
            }
            int iMax = Math.max(0, Math.max(iM48913z, this.f44031t));
            for (int i3 = this.f44031t; i3 <= iMax; i3++) {
                mo47182vf(i3, c10051i.mo48538a(i3));
            }
        }
        this.f44032vf = i2 > 0;
        this.f44030a.m47216vf();
        mo47181vf(i, i2);
    }
}
