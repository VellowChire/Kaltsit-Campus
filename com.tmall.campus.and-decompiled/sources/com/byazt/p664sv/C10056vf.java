package com.byazt.p664sv;

import com.beizi.fusion.widget.ScrollClickView;
import com.byazt.p279bg.C7199dt;
import com.byazt.p664sv.C10054mj;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.sv.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 16})
public class C10056vf implements C10054mj.vf {

    /* JADX INFO: renamed from: a */
    public final ArrayList<a> f45453a;

    /* JADX INFO: renamed from: dt */
    public Runnable f45454dt;

    /* JADX INFO: renamed from: i */
    public final boolean f45455i;

    /* JADX INFO: renamed from: mj */
    public C7199dt.vf<a> f45456mj;

    /* JADX INFO: renamed from: t */
    public final vf f45457t;

    /* JADX INFO: renamed from: vf */
    public final ArrayList<a> f45458vf;

    /* JADX INFO: renamed from: w */
    public final C10054mj f45459w;

    /* JADX INFO: renamed from: y */
    public int f45460y;

    /* JADX INFO: renamed from: com.byazt.sv.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo48498a(int i, int i2);

        /* JADX INFO: renamed from: dt */
        void mo48499dt(int i, int i2);

        /* JADX INFO: renamed from: t */
        void mo48500t(int i, int i2);

        /* JADX INFO: renamed from: vf */
        RecyclerView.AbstractC10038p mo48501vf(int i);

        /* JADX INFO: renamed from: vf */
        void mo48502vf(int i, int i2);

        /* JADX INFO: renamed from: vf */
        void mo48503vf(int i, int i2, Object obj);
    }

    public C10056vf(vf vfVar) {
        this(vfVar, false);
    }

    public C10056vf(vf vfVar, boolean z) {
        this.f45456mj = new C7199dt.a(30);
        this.f45458vf = new ArrayList<>();
        this.f45453a = new ArrayList<>();
        this.f45460y = 0;
        this.f45457t = vfVar;
        this.f45455i = z;
        this.f45459w = new C10054mj(this);
    }

    /* JADX INFO: renamed from: vf */
    public void m48979vf() {
        m48981vf(this.f45458vf);
        m48981vf(this.f45453a);
        this.f45460y = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m48973a() {
        this.f45459w.m48946vf(this.f45458vf);
        int size = this.f45458vf.size();
        for (int i = 0; i < size; i++) {
            a aVar = this.f45458vf.get(i);
            int i2 = aVar.f45464vf;
            if (i2 == 1) {
                m48971w(aVar);
            } else if (i2 == 2) {
                m48970t(aVar);
            } else if (i2 == 4) {
                m48966dt(aVar);
            } else if (i2 == 8) {
                m48965a(aVar);
            }
            Runnable runnable = this.f45454dt;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f45458vf.clear();
    }

    /* JADX INFO: renamed from: t */
    public void m48977t() {
        int size = this.f45453a.size();
        for (int i = 0; i < size; i++) {
            this.f45453a.get(i);
        }
        m48981vf(this.f45453a);
        this.f45460y = 0;
    }

    /* JADX INFO: renamed from: a */
    private void m48965a(a aVar) {
        m48969mj(aVar);
    }

    /* JADX INFO: renamed from: t */
    private void m48970t(a aVar) {
        boolean z;
        byte b;
        int i = aVar.f45461a;
        int i2 = aVar.f45462dt + i;
        byte b2 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.f45457t.mo48501vf(i3) != null || m48967dt(i3)) {
                if (b2 == 0) {
                    m48968i(mo48948vf(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 1;
            } else {
                if (b2 == 1) {
                    m48969mj(mo48948vf(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b2 = b;
        }
        if (i4 != aVar.f45462dt) {
            mo48949vf(aVar);
            aVar = mo48948vf(2, i, i4, null);
        }
        if (b2 == 0) {
            m48968i(aVar);
        } else {
            m48969mj(aVar);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m48966dt(a aVar) {
        int i = aVar.f45461a;
        int i2 = aVar.f45462dt + i;
        int i3 = 0;
        byte b = -1;
        int i4 = i;
        while (i < i2) {
            if (this.f45457t.mo48501vf(i) != null || m48967dt(i)) {
                if (b == 0) {
                    m48968i(mo48948vf(4, i4, i3, aVar.f45463t));
                    i4 = i;
                    i3 = 0;
                }
                b = 1;
            } else {
                if (b == 1) {
                    m48969mj(mo48948vf(4, i4, i3, aVar.f45463t));
                    i4 = i;
                    i3 = 0;
                }
                b = 0;
            }
            i3++;
            i++;
        }
        if (i3 != aVar.f45462dt) {
            Object obj = aVar.f45463t;
            mo48949vf(aVar);
            aVar = mo48948vf(4, i4, i3, obj);
        }
        if (b == 0) {
            m48968i(aVar);
        } else {
            m48969mj(aVar);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m48968i(a aVar) {
        int i;
        int i2 = aVar.f45464vf;
        if (i2 != 1 && i2 != 8) {
            int iM48964a = m48964a(aVar.f45461a, i2);
            int i3 = aVar.f45461a;
            int i4 = aVar.f45464vf;
            if (i4 == 2) {
                i = 0;
            } else {
                if (i4 != 4) {
                    throw new IllegalArgumentException("op should be remove or update.".concat(String.valueOf(aVar)));
                }
                i = 1;
            }
            int i5 = 1;
            for (int i6 = 1; i6 < aVar.f45462dt; i6++) {
                int iM48964a2 = m48964a(aVar.f45461a + (i * i6), aVar.f45464vf);
                int i7 = aVar.f45464vf;
                if (i7 == 2 ? iM48964a2 != iM48964a : !(i7 == 4 && iM48964a2 == iM48964a + 1)) {
                    a aVarMo48948vf = mo48948vf(i7, iM48964a, i5, aVar.f45463t);
                    m48980vf(aVarMo48948vf, i3);
                    mo48949vf(aVarMo48948vf);
                    if (aVar.f45464vf == 4) {
                        i3 += i5;
                    }
                    i5 = 1;
                    iM48964a = iM48964a2;
                } else {
                    i5++;
                }
            }
            Object obj = aVar.f45463t;
            mo48949vf(aVar);
            if (i5 > 0) {
                a aVarMo48948vf2 = mo48948vf(aVar.f45464vf, iM48964a, i5, obj);
                m48980vf(aVarMo48948vf2, i3);
                mo48949vf(aVarMo48948vf2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    /* JADX INFO: renamed from: vf */
    public void m48980vf(a aVar, int i) {
        int i2 = aVar.f45464vf;
        if (i2 == 2) {
            this.f45457t.mo48502vf(i, aVar.f45462dt);
        } else {
            if (i2 == 4) {
                this.f45457t.mo48503vf(i, aVar.f45462dt, aVar.f45463t);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* JADX INFO: renamed from: a */
    private int m48964a(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f45453a.size() - 1; size >= 0; size--) {
            a aVar = this.f45453a.get(size);
            int i5 = aVar.f45464vf;
            if (i5 == 8) {
                int i6 = aVar.f45461a;
                int i7 = aVar.f45462dt;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            aVar.f45461a = i6 + 1;
                            aVar.f45462dt = i7 + 1;
                        } else if (i2 == 2) {
                            aVar.f45461a = i6 - 1;
                            aVar.f45462dt = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        aVar.f45462dt = i7 + 1;
                    } else if (i2 == 2) {
                        aVar.f45462dt = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        aVar.f45461a = i6 + 1;
                    } else if (i2 == 2) {
                        aVar.f45461a = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = aVar.f45461a;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= aVar.f45462dt;
                    } else if (i5 == 2) {
                        i += aVar.f45462dt;
                    }
                } else if (i2 == 1) {
                    aVar.f45461a = i8 + 1;
                } else if (i2 == 2) {
                    aVar.f45461a = i8 - 1;
                }
            }
        }
        for (int size2 = this.f45453a.size() - 1; size2 >= 0; size2--) {
            a aVar2 = this.f45453a.get(size2);
            if (aVar2.f45464vf == 8) {
                int i9 = aVar2.f45462dt;
                if (i9 == aVar2.f45461a || i9 < 0) {
                    this.f45453a.remove(size2);
                    mo48949vf(aVar2);
                }
            } else if (aVar2.f45462dt <= 0) {
                this.f45453a.remove(size2);
                mo48949vf(aVar2);
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: dt */
    private boolean m48967dt(int i) {
        int size = this.f45453a.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = this.f45453a.get(i2);
            int i3 = aVar.f45464vf;
            if (i3 == 8) {
                if (m48978vf(aVar.f45462dt, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = aVar.f45461a;
                int i5 = aVar.f45462dt + i4;
                while (i4 < i5) {
                    if (m48978vf(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    private void m48971w(a aVar) {
        m48969mj(aVar);
    }

    /* JADX INFO: renamed from: mj */
    private void m48969mj(a aVar) {
        this.f45453a.add(aVar);
        int i = aVar.f45464vf;
        if (i == 1) {
            this.f45457t.mo48500t(aVar.f45461a, aVar.f45462dt);
            return;
        }
        if (i == 2) {
            this.f45457t.mo48498a(aVar.f45461a, aVar.f45462dt);
        } else if (i == 4) {
            this.f45457t.mo48503vf(aVar.f45461a, aVar.f45462dt, aVar.f45463t);
        } else {
            if (i != 8) {
                throw new IllegalArgumentException("Unknown update op type for ".concat(String.valueOf(aVar)));
            }
            this.f45457t.mo48499dt(aVar.f45461a, aVar.f45462dt);
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m48974dt() {
        return this.f45458vf.size() > 0;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48982vf(int i) {
        return (i & this.f45460y) != 0;
    }

    /* JADX INFO: renamed from: a */
    public int m48972a(int i) {
        return m48978vf(i, 0);
    }

    /* JADX INFO: renamed from: vf */
    public int m48978vf(int i, int i2) {
        int size = this.f45453a.size();
        while (i2 < size) {
            a aVar = this.f45453a.get(i2);
            int i3 = aVar.f45464vf;
            if (i3 == 8) {
                int i4 = aVar.f45461a;
                if (i4 == i) {
                    i = aVar.f45462dt;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (aVar.f45462dt <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = aVar.f45461a;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = aVar.f45462dt;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += aVar.f45462dt;
                }
            }
            i2++;
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48983vf(int i, int i2, Object obj) {
        if (i2 <= 0) {
            return false;
        }
        this.f45458vf.add(mo48948vf(4, i, i2, obj));
        this.f45460y |= 4;
        return this.f45458vf.size() == 1;
    }

    /* JADX INFO: renamed from: i */
    public void m48975i() {
        m48977t();
        int size = this.f45458vf.size();
        for (int i = 0; i < size; i++) {
            a aVar = this.f45458vf.get(i);
            int i2 = aVar.f45464vf;
            if (i2 == 1) {
                this.f45457t.mo48500t(aVar.f45461a, aVar.f45462dt);
            } else if (i2 == 2) {
                this.f45457t.mo48502vf(aVar.f45461a, aVar.f45462dt);
            } else if (i2 == 4) {
                this.f45457t.mo48503vf(aVar.f45461a, aVar.f45462dt, aVar.f45463t);
            } else if (i2 == 8) {
                this.f45457t.mo48499dt(aVar.f45461a, aVar.f45462dt);
            }
            Runnable runnable = this.f45454dt;
            if (runnable != null) {
                runnable.run();
            }
        }
        m48981vf(this.f45458vf);
        this.f45460y = 0;
    }

    /* JADX INFO: renamed from: t */
    public int m48976t(int i) {
        int size = this.f45458vf.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = this.f45458vf.get(i2);
            int i3 = aVar.f45464vf;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = aVar.f45461a;
                    if (i4 <= i) {
                        int i5 = aVar.f45462dt;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = aVar.f45461a;
                    if (i6 == i) {
                        i = aVar.f45462dt;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (aVar.f45462dt <= i) {
                            i++;
                        }
                    }
                }
            } else if (aVar.f45461a <= i) {
                i += aVar.f45462dt;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: w */
    public boolean m48984w() {
        return (this.f45453a.isEmpty() || this.f45458vf.isEmpty()) ? false : true;
    }

    @Override // com.byazt.p664sv.C10054mj.vf
    /* JADX INFO: renamed from: vf */
    public a mo48948vf(int i, int i2, int i3, Object obj) {
        a aVarMo29496vf = this.f45456mj.mo29496vf();
        if (aVarMo29496vf == null) {
            return new a(i, i2, i3, obj);
        }
        aVarMo29496vf.f45464vf = i;
        aVarMo29496vf.f45461a = i2;
        aVarMo29496vf.f45462dt = i3;
        aVarMo29496vf.f45463t = obj;
        return aVarMo29496vf;
    }

    @Override // com.byazt.p664sv.C10054mj.vf
    /* JADX INFO: renamed from: vf */
    public void mo48949vf(a aVar) {
        if (this.f45455i) {
            return;
        }
        aVar.f45463t = null;
        this.f45456mj.mo29497vf(aVar);
    }

    /* JADX INFO: renamed from: vf */
    public void m48981vf(List<a> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo48949vf(list.get(i));
        }
        list.clear();
    }

    /* JADX INFO: renamed from: com.byazt.sv.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f45461a;

        /* JADX INFO: renamed from: dt */
        public int f45462dt;

        /* JADX INFO: renamed from: t */
        public Object f45463t;

        /* JADX INFO: renamed from: vf */
        public int f45464vf;

        public a(int i, int i2, int i3, Object obj) {
            this.f45464vf = i;
            this.f45461a = i2;
            this.f45462dt = i3;
            this.f45463t = obj;
        }

        /* JADX INFO: renamed from: vf */
        public String m48985vf() {
            int i = this.f45464vf;
            if (i == 1) {
                return AtomString.ATOM_add;
            }
            if (i == 2) {
                return C13009t.f54762w;
            }
            if (i == 4) {
                return ScrollClickView.DIR_UP;
            }
            if (i != 8) {
                return "??";
            }
            return "mv";
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m48985vf() + ",s:" + this.f45461a + "c:" + this.f45462dt + ",p:" + this.f45463t + "]";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            int i = this.f45464vf;
            if (i != aVar.f45464vf) {
                return false;
            }
            if (i == 8 && Math.abs(this.f45462dt - this.f45461a) == 1 && this.f45462dt == aVar.f45461a && this.f45461a == aVar.f45462dt) {
                return true;
            }
            if (this.f45462dt != aVar.f45462dt || this.f45461a != aVar.f45461a) {
                return false;
            }
            Object obj2 = this.f45463t;
            if (obj2 != null) {
                if (!obj2.equals(aVar.f45463t)) {
                    return false;
                }
            } else if (aVar.f45463t != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f45464vf * 31) + this.f45461a) * 31) + this.f45462dt;
        }
    }
}
