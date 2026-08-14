package com.byazt.p664sv;

import android.view.View;
import android.view.ViewGroup;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.sv.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 63})
public class C10046a {

    /* JADX INFO: renamed from: a */
    public final vf f45320a = new vf();

    /* JADX INFO: renamed from: t */
    public final List<View> f45321t = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public final a f45322vf;

    /* JADX INFO: renamed from: com.byazt.sv.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        View mo48487a(int i);

        /* JADX INFO: renamed from: a */
        RecyclerView.AbstractC10038p mo48488a(View view);

        /* JADX INFO: renamed from: a */
        void mo48489a();

        /* JADX INFO: renamed from: dt */
        void mo48490dt(View view);

        /* JADX INFO: renamed from: t */
        void mo48491t(int i);

        /* JADX INFO: renamed from: t */
        void mo48492t(View view);

        /* JADX INFO: renamed from: vf */
        int mo48493vf();

        /* JADX INFO: renamed from: vf */
        int mo48494vf(View view);

        /* JADX INFO: renamed from: vf */
        void mo48495vf(int i);

        /* JADX INFO: renamed from: vf */
        void mo48496vf(View view, int i);

        /* JADX INFO: renamed from: vf */
        void mo48497vf(View view, int i, ViewGroup.LayoutParams layoutParams);
    }

    public C10046a(a aVar) {
        this.f45322vf = aVar;
    }

    /* JADX INFO: renamed from: mj */
    private void m48789mj(View view) {
        this.f45321t.add(view);
        this.f45322vf.mo48492t(view);
    }

    /* JADX INFO: renamed from: y */
    private boolean m48791y(View view) {
        if (!this.f45321t.remove(view)) {
            return false;
        }
        this.f45322vf.mo48490dt(view);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m48807vf(View view, boolean z) {
        m48806vf(view, -1, z);
    }

    /* JADX INFO: renamed from: vf */
    public void m48806vf(View view, int i, boolean z) {
        int iM48790w;
        if (i < 0) {
            iM48790w = this.f45322vf.mo48493vf();
        } else {
            iM48790w = m48790w(i);
        }
        this.f45320a.insert(iM48790w, z);
        if (z) {
            m48789mj(view);
        }
        this.f45322vf.mo48496vf(view, iM48790w);
    }

    /* JADX INFO: renamed from: w */
    private int m48790w(int i) {
        if (i < 0) {
            return -1;
        }
        int iMo48493vf = this.f45322vf.mo48493vf();
        int i2 = i;
        while (i2 < iMo48493vf) {
            int iM48812i = i - (i2 - this.f45320a.m48812i(i2));
            if (iM48812i == 0) {
                while (this.f45320a.m48813t(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iM48812i;
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public void m48804vf(View view) {
        int iMo48494vf = this.f45322vf.mo48494vf(view);
        if (iMo48494vf >= 0) {
            if (this.f45320a.m48811dt(iMo48494vf)) {
                m48791y(view);
            }
            this.f45322vf.mo48495vf(iMo48494vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48803vf(int i) {
        int iM48790w = m48790w(i);
        View viewMo48487a = this.f45322vf.mo48487a(iM48790w);
        if (viewMo48487a != null) {
            if (this.f45320a.m48811dt(iM48790w)) {
                m48791y(viewMo48487a);
            }
            this.f45322vf.mo48495vf(iM48790w);
        }
    }

    /* JADX INFO: renamed from: a */
    public View m48794a(int i) {
        return this.f45322vf.mo48487a(m48790w(i));
    }

    /* JADX INFO: renamed from: vf */
    public void m48802vf() {
        this.f45320a.m48814vf();
        for (int size = this.f45321t.size() - 1; size >= 0; size--) {
            this.f45322vf.mo48490dt(this.f45321t.get(size));
            this.f45321t.remove(size);
        }
        this.f45322vf.mo48489a();
    }

    /* JADX INFO: renamed from: t */
    public View m48800t(int i) {
        int size = this.f45321t.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f45321t.get(i2);
            RecyclerView.AbstractC10038p abstractC10038pMo48488a = this.f45322vf.mo48488a(view);
            if (abstractC10038pMo48488a.m48668dt() == i && !abstractC10038pMo48488a.m48672h() && !abstractC10038pMo48488a.m48667cz()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m48805vf(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iM48790w;
        if (i < 0) {
            iM48790w = this.f45322vf.mo48493vf();
        } else {
            iM48790w = m48790w(i);
        }
        this.f45320a.insert(iM48790w, z);
        if (z) {
            m48789mj(view);
        }
        this.f45322vf.mo48497vf(view, iM48790w, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    public int m48792a() {
        return this.f45322vf.mo48493vf() - this.f45321t.size();
    }

    /* JADX INFO: renamed from: t */
    public int m48799t() {
        return this.f45322vf.mo48493vf();
    }

    /* JADX INFO: renamed from: dt */
    public View m48795dt(int i) {
        return this.f45322vf.mo48487a(i);
    }

    /* JADX INFO: renamed from: i */
    public void m48797i(int i) {
        int iM48790w = m48790w(i);
        this.f45320a.m48811dt(iM48790w);
        this.f45322vf.mo48491t(iM48790w);
    }

    /* JADX INFO: renamed from: a */
    public int m48793a(View view) {
        int iMo48494vf = this.f45322vf.mo48494vf(view);
        if (iMo48494vf == -1 || this.f45320a.m48813t(iMo48494vf)) {
            return -1;
        }
        return iMo48494vf - this.f45320a.m48812i(iMo48494vf);
    }

    /* JADX INFO: renamed from: t */
    public boolean m48801t(View view) {
        return this.f45321t.contains(view);
    }

    /* JADX INFO: renamed from: dt */
    public void m48796dt(View view) {
        int iMo48494vf = this.f45322vf.mo48494vf(view);
        if (iMo48494vf < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide ".concat(String.valueOf(view)));
        }
        this.f45320a.m48815vf(iMo48494vf);
        m48789mj(view);
    }

    /* JADX INFO: renamed from: i */
    public void m48798i(View view) {
        int iMo48494vf = this.f45322vf.mo48494vf(view);
        if (iMo48494vf < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide ".concat(String.valueOf(view)));
        }
        if (!this.f45320a.m48813t(iMo48494vf)) {
            throw new RuntimeException("trying to unhide a view that was not hidden".concat(String.valueOf(view)));
        }
        this.f45320a.m48810a(iMo48494vf);
        m48791y(view);
    }

    public String toString() {
        return this.f45320a.toString() + ", hidden list:" + this.f45321t.size();
    }

    /* JADX INFO: renamed from: w */
    public boolean m48808w(View view) {
        int iMo48494vf = this.f45322vf.mo48494vf(view);
        if (iMo48494vf == -1) {
            m48791y(view);
            return true;
        }
        if (!this.f45320a.m48813t(iMo48494vf)) {
            return false;
        }
        this.f45320a.m48811dt(iMo48494vf);
        m48791y(view);
        this.f45322vf.mo48495vf(iMo48494vf);
        return true;
    }

    /* JADX INFO: renamed from: com.byazt.sv.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public vf f45323a;

        /* JADX INFO: renamed from: vf */
        public long f45324vf = 0;

        /* JADX INFO: renamed from: vf */
        public void m48815vf(int i) {
            if (i >= 64) {
                m48809a();
                this.f45323a.m48815vf(i - 64);
            } else {
                this.f45324vf |= 1 << i;
            }
        }

        /* JADX INFO: renamed from: a */
        private void m48809a() {
            if (this.f45323a == null) {
                this.f45323a = new vf();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48810a(int i) {
            if (i >= 64) {
                vf vfVar = this.f45323a;
                if (vfVar != null) {
                    vfVar.m48810a(i - 64);
                    return;
                }
                return;
            }
            this.f45324vf &= ~(1 << i);
        }

        /* JADX INFO: renamed from: t */
        public boolean m48813t(int i) {
            if (i < 64) {
                return (this.f45324vf & (1 << i)) != 0;
            }
            m48809a();
            return this.f45323a.m48813t(i - 64);
        }

        /* JADX INFO: renamed from: vf */
        public void m48814vf() {
            this.f45324vf = 0L;
            vf vfVar = this.f45323a;
            if (vfVar != null) {
                vfVar.m48814vf();
            }
        }

        public void insert(int i, boolean z) {
            if (i >= 64) {
                m48809a();
                this.f45323a.insert(i - 64, z);
                return;
            }
            long j = this.f45324vf;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f45324vf = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                m48815vf(i);
            } else {
                m48810a(i);
            }
            if (z2 || this.f45323a != null) {
                m48809a();
                this.f45323a.insert(0, z2);
            }
        }

        /* JADX INFO: renamed from: dt */
        public boolean m48811dt(int i) {
            if (i >= 64) {
                m48809a();
                return this.f45323a.m48811dt(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f45324vf;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.f45324vf = j3;
            long j4 = j - 1;
            this.f45324vf = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            vf vfVar = this.f45323a;
            if (vfVar != null) {
                if (vfVar.m48813t(0)) {
                    m48815vf(63);
                }
                this.f45323a.m48811dt(0);
            }
            return z;
        }

        /* JADX INFO: renamed from: i */
        public int m48812i(int i) {
            vf vfVar = this.f45323a;
            return vfVar == null ? i >= 64 ? Long.bitCount(this.f45324vf) : Long.bitCount(this.f45324vf & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.f45324vf & ((1 << i) - 1)) : vfVar.m48812i(i - 64) + Long.bitCount(this.f45324vf);
        }

        public String toString() {
            if (this.f45323a == null) {
                return Long.toBinaryString(this.f45324vf);
            }
            return this.f45323a.toString() + "xx" + Long.toBinaryString(this.f45324vf);
        }
    }
}
