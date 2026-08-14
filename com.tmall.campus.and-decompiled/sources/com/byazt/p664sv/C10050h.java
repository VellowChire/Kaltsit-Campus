package com.byazt.p664sv;

import com.byazt.p279bg.C7199dt;
import com.byazt.p279bg.C7201t;
import com.byazt.p279bg.C7202vf;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sv.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 417})
public class C10050h {

    /* JADX INFO: renamed from: vf */
    public final C7202vf<RecyclerView.AbstractC10038p, vf> f45344vf = new C7202vf<>();

    /* JADX INFO: renamed from: a */
    public final C7201t<RecyclerView.AbstractC10038p> f45343a = new C7201t<>();

    /* JADX INFO: renamed from: com.byazt.sv.h$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo48483a(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar, RecyclerView.AbstractC10043w.a aVar2);

        /* JADX INFO: renamed from: t */
        void mo48484t(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar, RecyclerView.AbstractC10043w.a aVar2);

        /* JADX INFO: renamed from: vf */
        void mo48485vf(RecyclerView.AbstractC10038p abstractC10038p);

        /* JADX INFO: renamed from: vf */
        void mo48486vf(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar, RecyclerView.AbstractC10043w.a aVar2);
    }

    /* JADX INFO: renamed from: vf */
    public void m48856vf() {
        this.f45344vf.clear();
        this.f45343a.m29513t();
    }

    /* JADX INFO: renamed from: vf */
    public void m48858vf(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar) {
        vf vfVarM48864vf = this.f45344vf.get(abstractC10038p);
        if (vfVarM48864vf == null) {
            vfVarM48864vf = vf.m48864vf();
            this.f45344vf.put(abstractC10038p, vfVarM48864vf);
        }
        vfVarM48864vf.f45346a = aVar;
        vfVarM48864vf.f45348vf |= 4;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48860vf(RecyclerView.AbstractC10038p abstractC10038p) {
        vf vfVar = this.f45344vf.get(abstractC10038p);
        return (vfVar == null || (vfVar.f45348vf & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public RecyclerView.AbstractC10043w.a m48847a(RecyclerView.AbstractC10038p abstractC10038p) {
        return m48846vf(abstractC10038p, 4);
    }

    /* JADX INFO: renamed from: t */
    public RecyclerView.AbstractC10043w.a m48853t(RecyclerView.AbstractC10038p abstractC10038p) {
        return m48846vf(abstractC10038p, 8);
    }

    /* JADX INFO: renamed from: vf */
    private RecyclerView.AbstractC10043w.a m48846vf(RecyclerView.AbstractC10038p abstractC10038p, int i) {
        vf vfVarM29502a;
        RecyclerView.AbstractC10043w.a aVar;
        int iM29505vf = this.f45344vf.m29505vf(abstractC10038p);
        if (iM29505vf >= 0 && (vfVarM29502a = this.f45344vf.m29502a(iM29505vf)) != null) {
            int i2 = vfVarM29502a.f45348vf;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                vfVarM29502a.f45348vf = i3;
                if (i == 4) {
                    aVar = vfVarM29502a.f45346a;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    aVar = vfVarM29502a.f45347t;
                }
                if ((i3 & 12) == 0) {
                    this.f45344vf.m29503t(iM29505vf);
                    vf.m48865vf(vfVarM29502a);
                }
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m48857vf(long j, RecyclerView.AbstractC10038p abstractC10038p) {
        this.f45343a.m29511a(j, abstractC10038p);
    }

    /* JADX INFO: renamed from: a */
    public void m48849a(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar) {
        vf vfVarM48864vf = this.f45344vf.get(abstractC10038p);
        if (vfVarM48864vf == null) {
            vfVarM48864vf = vf.m48864vf();
            this.f45344vf.put(abstractC10038p, vfVarM48864vf);
        }
        vfVarM48864vf.f45348vf |= 2;
        vfVarM48864vf.f45346a = aVar;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m48850dt(RecyclerView.AbstractC10038p abstractC10038p) {
        vf vfVar = this.f45344vf.get(abstractC10038p);
        return (vfVar == null || (vfVar.f45348vf & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public RecyclerView.AbstractC10038p m48855vf(long j) {
        return this.f45343a.m29515vf(j);
    }

    /* JADX INFO: renamed from: t */
    public void m48854t(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10043w.a aVar) {
        vf vfVarM48864vf = this.f45344vf.get(abstractC10038p);
        if (vfVarM48864vf == null) {
            vfVarM48864vf = vf.m48864vf();
            this.f45344vf.put(abstractC10038p, vfVarM48864vf);
        }
        vfVarM48864vf.f45347t = aVar;
        vfVarM48864vf.f45348vf |= 8;
    }

    /* JADX INFO: renamed from: i */
    public void m48851i(RecyclerView.AbstractC10038p abstractC10038p) {
        vf vfVarM48864vf = this.f45344vf.get(abstractC10038p);
        if (vfVarM48864vf == null) {
            vfVarM48864vf = vf.m48864vf();
            this.f45344vf.put(abstractC10038p, vfVarM48864vf);
        }
        vfVarM48864vf.f45348vf |= 1;
    }

    /* JADX INFO: renamed from: w */
    public void m48861w(RecyclerView.AbstractC10038p abstractC10038p) {
        vf vfVar = this.f45344vf.get(abstractC10038p);
        if (vfVar != null) {
            vfVar.f45348vf &= -2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48859vf(a aVar) {
        for (int size = this.f45344vf.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC10038p abstractC10038pM29507vf = this.f45344vf.m29507vf(size);
            vf vfVarM29503t = this.f45344vf.m29503t(size);
            int i = vfVarM29503t.f45348vf;
            if ((i & 3) == 3) {
                aVar.mo48485vf(abstractC10038pM29507vf);
            } else if ((i & 1) != 0) {
                RecyclerView.AbstractC10043w.a aVar2 = vfVarM29503t.f45346a;
                if (aVar2 == null) {
                    aVar.mo48485vf(abstractC10038pM29507vf);
                } else {
                    aVar.mo48486vf(abstractC10038pM29507vf, aVar2, vfVarM29503t.f45347t);
                }
            } else if ((i & 14) == 14) {
                aVar.mo48483a(abstractC10038pM29507vf, vfVarM29503t.f45346a, vfVarM29503t.f45347t);
            } else if ((i & 12) == 12) {
                aVar.mo48484t(abstractC10038pM29507vf, vfVarM29503t.f45346a, vfVarM29503t.f45347t);
            } else if ((i & 4) != 0) {
                aVar.mo48486vf(abstractC10038pM29507vf, vfVarM29503t.f45346a, null);
            } else if ((i & 8) != 0) {
                aVar.mo48483a(abstractC10038pM29507vf, vfVarM29503t.f45346a, vfVarM29503t.f45347t);
            }
            vf.m48865vf(vfVarM29503t);
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m48852mj(RecyclerView.AbstractC10038p abstractC10038p) {
        int iM29509a = this.f45343a.m29509a() - 1;
        while (true) {
            if (iM29509a < 0) {
                break;
            }
            if (abstractC10038p == this.f45343a.m29512t(iM29509a)) {
                this.f45343a.m29517vf(iM29509a);
                break;
            }
            iM29509a--;
        }
        vf vfVarRemove = this.f45344vf.remove(abstractC10038p);
        if (vfVarRemove != null) {
            vf.m48865vf(vfVarRemove);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48848a() {
        vf.m48863a();
    }

    /* JADX INFO: renamed from: y */
    public void m48862y(RecyclerView.AbstractC10038p abstractC10038p) {
        m48861w(abstractC10038p);
    }

    /* JADX INFO: renamed from: com.byazt.sv.h$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC})
    public static class vf {

        /* JADX INFO: renamed from: dt */
        public static C7199dt.vf<vf> f45345dt = new C7199dt.a(20);

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC10043w.a f45346a;

        /* JADX INFO: renamed from: t */
        public RecyclerView.AbstractC10043w.a f45347t;

        /* JADX INFO: renamed from: vf */
        public int f45348vf;

        private vf() {
        }

        /* JADX INFO: renamed from: vf */
        public static vf m48864vf() {
            vf vfVarMo29496vf = f45345dt.mo29496vf();
            return vfVarMo29496vf == null ? new vf() : vfVarMo29496vf;
        }

        /* JADX INFO: renamed from: vf */
        public static void m48865vf(vf vfVar) {
            vfVar.f45348vf = 0;
            vfVar.f45346a = null;
            vfVar.f45347t = null;
            f45345dt.mo29497vf(vfVar);
        }

        /* JADX INFO: renamed from: a */
        public static void m48863a() {
            while (f45345dt.mo29496vf() != null) {
            }
        }
    }
}
