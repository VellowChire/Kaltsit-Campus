package com.amap.api.col.p0933l;

import android.os.SystemClock;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.ji */
/* JADX INFO: compiled from: CellCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4055ji {

    /* JADX INFO: renamed from: a */
    public AbstractC4082ki f7501a;

    /* JADX INFO: renamed from: b */
    public AbstractC4082ki f7502b;

    /* JADX INFO: renamed from: c */
    public C4088ko f7503c;

    /* JADX INFO: renamed from: d */
    public a f7504d = new a();

    /* JADX INFO: renamed from: e */
    public final List<AbstractC4082ki> f7505e = new ArrayList(3);

    /* JADX INFO: renamed from: a */
    public final a m5174a(C4088ko c4088ko, boolean z, byte b, String str, List<AbstractC4082ki> list) {
        if (z) {
            this.f7504d.m5179a();
            return null;
        }
        this.f7504d.m5180a(b, str, list);
        if (this.f7504d.f7508c == null) {
            return null;
        }
        if (this.f7503c != null && !m5177a(c4088ko) && a.m5178a(this.f7504d.f7509d, this.f7501a) && a.m5178a(this.f7504d.f7510e, this.f7502b)) {
            return null;
        }
        a aVar = this.f7504d;
        this.f7501a = aVar.f7509d;
        this.f7502b = aVar.f7510e;
        this.f7503c = c4088ko;
        C4078ke.m5342a(aVar.f7511f);
        m5175a(this.f7504d);
        return this.f7504d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5177a(C4088ko c4088ko) {
        float f = c4088ko.f7621g;
        return c4088ko.m5374a(this.f7503c) > ((double) ((f > 10.0f ? 1 : (f == 10.0f ? 0 : -1)) > 0 ? 2000.0f : (f > 2.0f ? 1 : (f == 2.0f ? 0 : -1)) > 0 ? 500.0f : 100.0f));
    }

    /* JADX INFO: renamed from: a */
    public final void m5175a(a aVar) {
        synchronized (this.f7505e) {
            try {
                for (AbstractC4082ki abstractC4082ki : aVar.f7511f) {
                    if (abstractC4082ki != null && abstractC4082ki.f7593h) {
                        AbstractC4082ki abstractC4082kiClone = abstractC4082ki.clone();
                        abstractC4082kiClone.f7590e = SystemClock.elapsedRealtime();
                        m5176a(abstractC4082kiClone);
                    }
                }
                this.f7504d.f7512g.clear();
                this.f7504d.f7512g.addAll(this.f7505e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5176a(AbstractC4082ki abstractC4082ki) {
        if (abstractC4082ki == null) {
            return;
        }
        int size = this.f7505e.size();
        if (size == 0) {
            this.f7505e.add(abstractC4082ki);
            return;
        }
        int i = -1;
        long jMin = LongCompanionObject.MAX_VALUE;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 >= size) {
                i = i3;
                break;
            }
            AbstractC4082ki abstractC4082ki2 = this.f7505e.get(i2);
            if (abstractC4082ki.equals(abstractC4082ki2)) {
                int i4 = abstractC4082ki.f7588c;
                if (i4 != abstractC4082ki2.f7588c) {
                    abstractC4082ki2.f7590e = i4;
                    abstractC4082ki2.f7588c = i4;
                }
            } else {
                jMin = Math.min(jMin, abstractC4082ki2.f7590e);
                if (jMin == abstractC4082ki2.f7590e) {
                    i3 = i2;
                }
                i2++;
            }
        }
        if (i >= 0) {
            if (size < 3) {
                this.f7505e.add(abstractC4082ki);
            } else {
                if (abstractC4082ki.f7590e <= jMin || i >= size) {
                    return;
                }
                this.f7505e.remove(i);
                this.f7505e.add(abstractC4082ki);
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ji$a */
    /* JADX INFO: compiled from: CellCollector.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public byte f7506a;

        /* JADX INFO: renamed from: b */
        public String f7507b;

        /* JADX INFO: renamed from: c */
        public AbstractC4082ki f7508c;

        /* JADX INFO: renamed from: d */
        public AbstractC4082ki f7509d;

        /* JADX INFO: renamed from: e */
        public AbstractC4082ki f7510e;

        /* JADX INFO: renamed from: f */
        public List<AbstractC4082ki> f7511f = new ArrayList();

        /* JADX INFO: renamed from: g */
        public List<AbstractC4082ki> f7512g = new ArrayList();

        /* JADX INFO: renamed from: a */
        public final void m5179a() {
            this.f7506a = (byte) 0;
            this.f7507b = "";
            this.f7508c = null;
            this.f7509d = null;
            this.f7510e = null;
            this.f7511f.clear();
            this.f7512g.clear();
        }

        /* JADX INFO: renamed from: a */
        public final void m5180a(byte b, String str, List<AbstractC4082ki> list) {
            m5179a();
            this.f7506a = b;
            this.f7507b = str;
            if (list != null) {
                this.f7511f.addAll(list);
                for (AbstractC4082ki abstractC4082ki : this.f7511f) {
                    boolean z = abstractC4082ki.f7594i;
                    if (!z && abstractC4082ki.f7593h) {
                        this.f7509d = abstractC4082ki;
                    } else if (z && abstractC4082ki.f7593h) {
                        this.f7510e = abstractC4082ki;
                    }
                }
            }
            AbstractC4082ki abstractC4082ki2 = this.f7509d;
            if (abstractC4082ki2 == null) {
                abstractC4082ki2 = this.f7510e;
            }
            this.f7508c = abstractC4082ki2;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m5178a(AbstractC4082ki abstractC4082ki, AbstractC4082ki abstractC4082ki2) {
            if (abstractC4082ki == null || abstractC4082ki2 == null) {
                return (abstractC4082ki == null) == (abstractC4082ki2 == null);
            }
            if ((abstractC4082ki instanceof C4084kk) && (abstractC4082ki2 instanceof C4084kk)) {
                C4084kk c4084kk = (C4084kk) abstractC4082ki;
                C4084kk c4084kk2 = (C4084kk) abstractC4082ki2;
                return c4084kk.f7600j == c4084kk2.f7600j && c4084kk.f7601k == c4084kk2.f7601k;
            }
            if ((abstractC4082ki instanceof C4083kj) && (abstractC4082ki2 instanceof C4083kj)) {
                C4083kj c4083kj = (C4083kj) abstractC4082ki;
                C4083kj c4083kj2 = (C4083kj) abstractC4082ki2;
                return c4083kj.f7597l == c4083kj2.f7597l && c4083kj.f7596k == c4083kj2.f7596k && c4083kj.f7595j == c4083kj2.f7595j;
            }
            if ((abstractC4082ki instanceof C4085kl) && (abstractC4082ki2 instanceof C4085kl)) {
                C4085kl c4085kl = (C4085kl) abstractC4082ki;
                C4085kl c4085kl2 = (C4085kl) abstractC4082ki2;
                return c4085kl.f7606j == c4085kl2.f7606j && c4085kl.f7607k == c4085kl2.f7607k;
            }
            if ((abstractC4082ki instanceof C4086km) && (abstractC4082ki2 instanceof C4086km)) {
                C4086km c4086km = (C4086km) abstractC4082ki;
                C4086km c4086km2 = (C4086km) abstractC4082ki2;
                if (c4086km.f7611j == c4086km2.f7611j && c4086km.f7612k == c4086km2.f7612k) {
                    return true;
                }
            }
            return false;
        }

        public final String toString() {
            return "CellInfo{radio=" + ((int) this.f7506a) + ", operator='" + this.f7507b + DinamicTokenizer.TokenSQ + ", mainCell=" + this.f7508c + ", mainOldInterCell=" + this.f7509d + ", mainNewInterCell=" + this.f7510e + ", cells=" + this.f7511f + ", historyMainCellList=" + this.f7512g + DinamicTokenizer.TokenRBR;
        }
    }
}
