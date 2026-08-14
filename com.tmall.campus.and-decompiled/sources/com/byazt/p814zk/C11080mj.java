package com.byazt.p814zk;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7125y;
import com.byazt.p334dt.C7555a;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.offline.api.explore.model.ExploreConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zk.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1663, 120})
public class C11080mj {

    /* JADX INFO: renamed from: t */
    public static final Map<String, AtomicBoolean> f50805t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final InterfaceC11077a f50806a;

    /* JADX INFO: renamed from: vf */
    public vf f50807vf;

    public C11080mj(int i) {
        vf vfVarM54056a = m54056a(i);
        this.f50807vf = vfVarM54056a;
        if (vfVarM54056a.f50821w == 1) {
            this.f50806a = new C11078dt();
        } else {
            this.f50806a = new C11081t();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54067vf(String str, a aVar, boolean z, long j, int i) {
        try {
            InterfaceC11082vf interfaceC11082vf = C9390c.m44357a().m52299ja() ? new InterfaceC11082vf() { // from class: com.byazt.zk.mj.1
                @Override // com.byazt.p814zk.InterfaceC11082vf
                /* JADX INFO: renamed from: vf */
                public void mo54070vf(a aVar2) {
                    try {
                        C7088k c7088kM44827vf = C9416vf.m44827vf(new JSONObject(C8831vf.m41161t(aVar2.f50813t)));
                        c7088kM44827vf.m28192fa().m27613dt(3);
                        C8567dt.m39466t(c7088kM44827vf, C7555a.AD_TAG_FEED);
                    } catch (Exception unused) {
                    }
                }
            } : null;
            synchronized (m54057i(str)) {
                C11083w c11083w = new C11083w();
                c11083w.f50831vf = z;
                c11083w.f50829a = (int) j;
                c11083w.f50830t = i;
                this.f50806a.mo54032vf(str, aVar, c11083w, this.f50807vf, interfaceC11082vf);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public a m54062vf(String str, boolean z, long j) {
        a aVarMo54029vf;
        try {
            synchronized (m54057i(str)) {
                try {
                    aVarMo54029vf = this.f50806a.mo54029vf(str, this.f50807vf, j, null);
                    if (aVarMo54029vf != null && aVarMo54029vf.m54071vf() && z) {
                        this.f50806a.mo54035vf(str, aVarMo54029vf.f50812i, true);
                    }
                } finally {
                }
            }
            return aVarMo54029vf;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public List<a> m54063vf(String str, boolean z, long j, int i, double d) {
        ArrayList<a> arrayList = new ArrayList();
        try {
            synchronized (m54057i(str)) {
                try {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < i; i2++) {
                        a aVarMo54029vf = this.f50806a.mo54029vf(str, this.f50807vf, j, arrayList2);
                        if (aVarMo54029vf == null || !aVarMo54029vf.m54071vf()) {
                            break;
                        }
                        arrayList2.add(aVarMo54029vf.f50812i);
                        arrayList.add(aVarMo54029vf);
                    }
                    if (d > 0.0d) {
                        int iFloor = (int) Math.floor(((double) i) * d);
                        arrayList.size();
                        if (arrayList.size() < iFloor) {
                            return Collections.emptyList();
                        }
                    }
                    for (a aVar : arrayList) {
                        if (z) {
                            this.f50806a.mo54035vf(str, aVar.f50812i, true);
                        }
                    }
                    return arrayList;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: vf */
    public a m54061vf(String str, long j, List<String> list) {
        a aVarMo54029vf;
        try {
            synchronized (m54057i(str)) {
                try {
                    System.currentTimeMillis();
                    aVarMo54029vf = this.f50806a.mo54029vf(str, this.f50807vf, j, list);
                    if (aVarMo54029vf != null && aVarMo54029vf.m54071vf()) {
                        System.currentTimeMillis();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVarMo54029vf;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54064vf() {
        try {
            this.f50806a.mo54030vf(this.f50807vf);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54066vf(String str) {
        try {
            this.f50806a.mo54031vf(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m54058a(String str) {
        InterfaceC11082vf interfaceC11082vf = C9390c.m44357a().m52390te() ? new InterfaceC11082vf() { // from class: com.byazt.zk.mj.2
            @Override // com.byazt.p814zk.InterfaceC11082vf
            /* JADX INFO: renamed from: vf */
            public void mo54070vf(a aVar) {
                try {
                    C7088k c7088kM44827vf = C9416vf.m44827vf(new JSONObject(C8831vf.m41161t(aVar.f50813t)));
                    c7088kM44827vf.m28192fa().m27613dt(2);
                    C8567dt.m39466t(c7088kM44827vf, C7555a.AD_TAG_FEED);
                } catch (Exception unused) {
                }
            }
        } : null;
        try {
            C8826qa.m41125dt("cache_tag", "广告类型 " + this.f50807vf.f50815a + " ---缓存清理中--- rit: " + str);
            this.f50806a.mo54033vf(str, this.f50807vf, interfaceC11082vf);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public void m54060t(String str) {
        try {
            if (m54057i(str).compareAndSet(false, true)) {
                System.currentTimeMillis();
                this.f50806a.mo54028a(str);
                System.currentTimeMillis();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54069vf(String str, String str2, boolean z) {
        try {
            synchronized (m54057i(str)) {
                this.f50806a.mo54035vf(str, str2, z);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54068vf(String str, String str2) {
        try {
            synchronized (m54057i(str)) {
                this.f50806a.mo54034vf(str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m54059dt(String str) {
        boolean zMo54036vf;
        try {
            synchronized (m54057i(str)) {
                zMo54036vf = this.f50806a.mo54036vf(str, this.f50807vf);
            }
            return zMo54036vf;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.byazt.zk.mj$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1663, 1158})
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f50810a;

        /* JADX INFO: renamed from: dt */
        public int f50811dt = 7611;

        /* JADX INFO: renamed from: i */
        public String f50812i;

        /* JADX INFO: renamed from: t */
        public String f50813t;

        /* JADX INFO: renamed from: vf */
        public long f50814vf;

        public a(String str, long j, long j2, String str2) {
            this.f50814vf = j;
            this.f50810a = j2;
            this.f50813t = str;
            this.f50812i = str2;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m54071vf() {
            return (TextUtils.isEmpty(this.f50813t) || this.f50814vf == 0) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.byazt.zk.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1663, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final int f50815a;

        /* JADX INFO: renamed from: dt */
        public final boolean f50816dt;

        /* JADX INFO: renamed from: i */
        public final int f50817i;

        /* JADX INFO: renamed from: mj */
        public final int f50818mj;

        /* JADX INFO: renamed from: t */
        public final int f50819t;

        /* JADX INFO: renamed from: vf */
        public final String f50820vf;

        /* JADX INFO: renamed from: w */
        public final int f50821w;

        private vf(C26073vf c26073vf) {
            this.f50820vf = c26073vf.f50827vf;
            this.f50815a = c26073vf.f50822a;
            this.f50819t = c26073vf.f50826t;
            this.f50816dt = c26073vf.f50823dt;
            this.f50821w = c26073vf.f50828w;
            this.f50818mj = c26073vf.f50825mj;
            this.f50817i = c26073vf.f50824i;
        }

        /* JADX INFO: renamed from: vf */
        public String m54078vf() {
            return this.f50820vf;
        }

        /* JADX INFO: renamed from: a */
        public int m54074a() {
            return this.f50815a;
        }

        /* JADX INFO: renamed from: t */
        public boolean m54077t() {
            return this.f50816dt;
        }

        /* JADX INFO: renamed from: dt */
        public int m54075dt() {
            return this.f50817i;
        }

        /* JADX INFO: renamed from: i */
        public int m54076i() {
            return this.f50818mj;
        }

        /* JADX INFO: renamed from: com.byazt.zk.mj$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 1663, 1766})
        public static class C26073vf {

            /* JADX INFO: renamed from: a */
            public int f50822a;

            /* JADX INFO: renamed from: t */
            public int f50826t;

            /* JADX INFO: renamed from: vf */
            public String f50827vf = "Default";

            /* JADX INFO: renamed from: dt */
            public boolean f50823dt = true;

            /* JADX INFO: renamed from: i */
            public int f50824i = 1;

            /* JADX INFO: renamed from: w */
            public int f50828w = 0;

            /* JADX INFO: renamed from: mj */
            public int f50825mj = 1;

            /* JADX INFO: renamed from: vf */
            public C26073vf m54090vf(String str) {
                this.f50827vf = str;
                return this;
            }

            /* JADX INFO: renamed from: vf */
            public C26073vf m54089vf(int i) {
                this.f50822a = i;
                return this;
            }

            /* JADX INFO: renamed from: vf */
            public C26073vf m54091vf(boolean z) {
                this.f50823dt = z;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public C26073vf m54086a(int i) {
                this.f50828w = i;
                return this;
            }

            /* JADX INFO: renamed from: t */
            public C26073vf m54088t(int i) {
                this.f50825mj = i;
                return this;
            }

            /* JADX INFO: renamed from: dt */
            public C26073vf m54087dt(int i) {
                this.f50824i = i;
                return this;
            }

            /* JADX INFO: renamed from: vf */
            public vf m54092vf() {
                return new vf(this);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private vf m54056a(int i) {
        String str;
        C7125y.t tVarM29028vf = C7125y.m29028vf(i);
        switch (i) {
            case 1:
                str = C4559i.o.f11462c;
                break;
            case 2:
            default:
                str = "Default";
                break;
            case 3:
            case 4:
                str = "Splash";
                break;
            case 5:
                str = ExploreConstants.SCENE_FEED;
                break;
            case 6:
                str = "Stream";
                break;
            case 7:
                str = ExploreConstants.SCENE_REWARD;
                break;
            case 8:
                str = ExploreConstants.SCENE_FULL;
                break;
            case 9:
                str = "Draw";
                break;
        }
        if (tVarM29028vf == null) {
            return new vf.C26073vf().m54092vf();
        }
        return new vf.C26073vf().m54090vf(str).m54089vf(i).m54091vf(tVarM29028vf.m29094y()).m54086a(tVarM29028vf.m29084i()).m54088t(tVarM29028vf.m29078a()).m54087dt(tVarM29028vf.m29090t()).m54092vf();
    }

    /* JADX INFO: renamed from: i */
    private AtomicBoolean m54057i(String str) {
        Map<String, AtomicBoolean> map = f50805t;
        if (!map.containsKey(str)) {
            map.put(str, new AtomicBoolean(false));
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m54065vf(int i) {
        this.f50807vf = m54056a(i);
    }
}
