package com.byazt.p664sv;

import com.byazt.p308cq.C7413vf;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.byazt.sv.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 71})
public final class RunnableC10047dt implements Runnable {

    /* JADX INFO: renamed from: dt */
    public long f45328dt;

    /* JADX INFO: renamed from: t */
    public long f45329t;

    /* JADX INFO: renamed from: vf */
    public static final ThreadLocal<RunnableC10047dt> f45326vf = new ThreadLocal<>();

    /* JADX INFO: renamed from: i */
    public static Comparator<a> f45325i = new Comparator<a>() { // from class: com.byazt.sv.dt.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            RecyclerView recyclerView = aVar.f45332dt;
            if ((recyclerView == null) != (aVar2.f45332dt == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = aVar.f45335vf;
            if (z != aVar2.f45335vf) {
                return z ? -1 : 1;
            }
            int i = aVar2.f45331a - aVar.f45331a;
            if (i != 0) {
                return i;
            }
            int i2 = aVar.f45334t - aVar2.f45334t;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };

    /* JADX INFO: renamed from: a */
    public ArrayList<RecyclerView> f45327a = new ArrayList<>();

    /* JADX INFO: renamed from: w */
    public ArrayList<a> f45330w = new ArrayList<>();

    /* JADX INFO: renamed from: vf */
    public void m48824vf(RecyclerView recyclerView) {
        this.f45327a.add(recyclerView);
    }

    /* JADX INFO: renamed from: a */
    public void m48822a(RecyclerView recyclerView) {
        this.f45327a.remove(recyclerView);
    }

    /* JADX INFO: renamed from: vf */
    public void m48825vf(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.f45329t == 0) {
            this.f45329t = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f45202yz.m48829vf(i, i2);
    }

    /* JADX INFO: renamed from: vf */
    private void m48818vf() {
        a aVar;
        int size = this.f45327a.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.f45327a.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f45202yz.m48830vf(recyclerView, false);
                i += recyclerView.f45202yz.f45337dt;
            }
        }
        this.f45330w.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.f45327a.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                vf vfVar = recyclerView2.f45202yz;
                int iAbs = Math.abs(vfVar.f45339vf) + Math.abs(vfVar.f45336a);
                for (int i5 = 0; i5 < vfVar.f45337dt * 2; i5 += 2) {
                    if (i3 >= this.f45330w.size()) {
                        aVar = new a();
                        this.f45330w.add(aVar);
                    } else {
                        aVar = this.f45330w.get(i3);
                    }
                    int[] iArr = vfVar.f45338t;
                    int i6 = iArr[i5 + 1];
                    aVar.f45335vf = i6 <= iAbs;
                    aVar.f45331a = iAbs;
                    aVar.f45334t = i6;
                    aVar.f45332dt = recyclerView2;
                    aVar.f45333i = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.f45330w, f45325i);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m48821vf(RecyclerView recyclerView, int i) {
        int iM48799t = recyclerView.f45168mj.m48799t();
        for (int i2 = 0; i2 < iM48799t; i2++) {
            RecyclerView.AbstractC10038p abstractC10038pM48375i = RecyclerView.m48375i(recyclerView.f45168mj.m48795dt(i2));
            if (abstractC10038pM48375i.f45278t == i && !abstractC10038pM48375i.m48672h()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private RecyclerView.AbstractC10038p m48817vf(RecyclerView recyclerView, int i, long j) {
        if (m48821vf(recyclerView, i)) {
            return null;
        }
        RecyclerView.C10039qa c10039qa = recyclerView.f45157i;
        try {
            recyclerView.m48433l();
            RecyclerView.AbstractC10038p abstractC10038pM48720vf = c10039qa.m48720vf(i, false, j);
            if (abstractC10038pM48720vf != null) {
                if (abstractC10038pM48720vf.m48682qa() && !abstractC10038pM48720vf.m48672h()) {
                    c10039qa.m48726vf(abstractC10038pM48720vf.f45280vf);
                } else {
                    c10039qa.m48729vf(abstractC10038pM48720vf, false);
                }
            }
            recyclerView.m48411a(false);
            return abstractC10038pM48720vf;
        } catch (Throwable th) {
            recyclerView.m48411a(false);
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48819vf(RecyclerView recyclerView, long j) {
        if (recyclerView != null) {
            if (recyclerView.f45177p && recyclerView.f45168mj.m48799t() != 0) {
                recyclerView.m48445t();
            }
            vf vfVar = recyclerView.f45202yz;
            vfVar.m48830vf(recyclerView, true);
            if (vfVar.f45337dt != 0) {
                try {
                    C7413vf.m31204vf("RV Nested Prefetch");
                    recyclerView.f45167mg.m48511vf(recyclerView.f45161ju);
                    for (int i = 0; i < vfVar.f45337dt * 2; i += 2) {
                        m48817vf(recyclerView, vfVar.f45338t[i], j);
                    }
                } finally {
                    C7413vf.m31203vf();
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48820vf(a aVar, long j) {
        RecyclerView.AbstractC10038p abstractC10038pM48817vf = m48817vf(aVar.f45332dt, aVar.f45333i, aVar.f45335vf ? LongCompanionObject.MAX_VALUE : j);
        if (abstractC10038pM48817vf == null || abstractC10038pM48817vf.f45266a == null || !abstractC10038pM48817vf.m48682qa() || abstractC10038pM48817vf.m48672h()) {
            return;
        }
        m48819vf(abstractC10038pM48817vf.f45266a.get(), j);
    }

    /* JADX INFO: renamed from: a */
    private void m48816a(long j) {
        for (int i = 0; i < this.f45330w.size(); i++) {
            a aVar = this.f45330w.get(i);
            if (aVar.f45332dt == null) {
                return;
            }
            m48820vf(aVar, j);
            aVar.m48827vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48823vf(long j) {
        m48818vf();
        m48816a(j);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C7413vf.m31204vf("RV Prefetch");
            if (!this.f45327a.isEmpty()) {
                int size = this.f45327a.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.f45327a.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m48823vf(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f45328dt);
                }
            }
        } finally {
            this.f45329t = 0L;
            C7413vf.m31203vf();
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 111})
    public static class vf implements RecyclerView.AbstractC10029g.vf {

        /* JADX INFO: renamed from: a */
        public int f45336a;

        /* JADX INFO: renamed from: dt */
        public int f45337dt;

        /* JADX INFO: renamed from: t */
        public int[] f45338t;

        /* JADX INFO: renamed from: vf */
        public int f45339vf;

        /* JADX INFO: renamed from: vf */
        public void m48829vf(int i, int i2) {
            this.f45339vf = i;
            this.f45336a = i2;
        }

        /* JADX INFO: renamed from: vf */
        public void m48830vf(RecyclerView recyclerView, boolean z) {
            this.f45337dt = 0;
            int[] iArr = this.f45338t;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC10029g abstractC10029g = recyclerView.f45155h;
            if (recyclerView.f45161ju == null || abstractC10029g == null || !abstractC10029g.m48566h()) {
                return;
            }
            if (z) {
                if (!recyclerView.f45191w.m48974dt()) {
                    abstractC10029g.mo48599vf(recyclerView.f45161ju.mo43765vf(), this);
                }
            } else if (!recyclerView.m48440ot()) {
                abstractC10029g.mo48598vf(this.f45339vf, this.f45336a, recyclerView.f45167mg, this);
            }
            int i = this.f45337dt;
            if (i > abstractC10029g.f45249qa) {
                abstractC10029g.f45249qa = i;
                abstractC10029g.f45238cz = z;
                recyclerView.f45157i.m48702a();
            }
        }

        @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g.vf
        /* JADX INFO: renamed from: a */
        public void mo48639a(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.f45337dt;
            int i4 = i3 * 2;
            int[] iArr = this.f45338t;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f45338t = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[i3 * 4];
                this.f45338t = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f45338t;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.f45337dt++;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48831vf(int i) {
            if (this.f45338t != null) {
                int i2 = this.f45337dt * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.f45338t[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: vf */
        public void m48828vf() {
            int[] iArr = this.f45338t;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f45337dt = 0;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 494})
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f45331a;

        /* JADX INFO: renamed from: dt */
        public RecyclerView f45332dt;

        /* JADX INFO: renamed from: i */
        public int f45333i;

        /* JADX INFO: renamed from: t */
        public int f45334t;

        /* JADX INFO: renamed from: vf */
        public boolean f45335vf;

        /* JADX INFO: renamed from: vf */
        public void m48827vf() {
            this.f45335vf = false;
            this.f45331a = 0;
            this.f45334t = 0;
            this.f45332dt = null;
            this.f45333i = 0;
        }
    }
}
