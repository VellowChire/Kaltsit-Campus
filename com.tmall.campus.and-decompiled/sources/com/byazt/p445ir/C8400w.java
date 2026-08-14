package com.byazt.p445ir;

import android.content.ContentValues;
import android.text.TextUtils;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.p271az.C7125y;
import com.byazt.p399gv.C8075y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubixnow.ooooo.o0O0o;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.ir.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 80})
public class C8400w {

    /* JADX INFO: renamed from: a */
    public static final vf f36981a;

    /* JADX INFO: renamed from: dt */
    public static volatile vf f36982dt;

    /* JADX INFO: renamed from: t */
    public static volatile long f36983t;

    /* JADX INFO: renamed from: vf */
    public static final C8400w f36984vf = new C8400w();

    /* JADX INFO: renamed from: i */
    public final Map<String, a> f36985i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.byazt.ir.w$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM})
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f36991a;

        /* JADX INFO: renamed from: dt */
        public long f36992dt;

        /* JADX INFO: renamed from: i */
        public long f36993i;

        /* JADX INFO: renamed from: mj */
        public boolean f36994mj;

        /* JADX INFO: renamed from: t */
        public String f36995t;

        /* JADX INFO: renamed from: vf */
        public long f36996vf;

        /* JADX INFO: renamed from: w */
        public long f36997w;

        /* JADX INFO: renamed from: y */
        public boolean f36998y;

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.byazt.ir.w$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo38474vf(long j);

        /* JADX INFO: renamed from: vf */
        void mo38475vf(ContentValues contentValues);
    }

    static {
        vf vfVar = new vf() { // from class: com.byazt.ir.w.1
            @Override // com.byazt.p445ir.C8400w.vf
            /* JADX INFO: renamed from: vf */
            public void mo38475vf(ContentValues contentValues) {
                C8397i.m38460vf(contentValues);
            }

            @Override // com.byazt.p445ir.C8400w.vf
            /* JADX INFO: renamed from: vf */
            public void mo38474vf(long j) {
                C8397i.m38457vf(j);
            }
        };
        f36981a = vfVar;
        f36983t = -1L;
        f36982dt = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public static C8400w m38465vf() {
        return f36984vf;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38473vf(int i) {
        C7125y.t tVarM29028vf = C7125y.m29028vf(i);
        if (tVarM29028vf == null || tVarM29028vf.m29079cz() == null) {
            return false;
        }
        return tVarM29028vf.m29079cz().m29054a();
    }

    /* JADX INFO: renamed from: vf */
    public void m38471vf(String str, int i, String str2, long j) {
        a aVarPutIfAbsent;
        if (!m38473vf(i) || TextUtils.isEmpty(str)) {
            return;
        }
        a aVar = this.f36985i.get(str);
        if (aVar == null && (aVarPutIfAbsent = this.f36985i.putIfAbsent(str, (aVar = new a()))) != null) {
            aVar = aVarPutIfAbsent;
        }
        synchronized (aVar) {
            if (j <= 0) {
                j = System.currentTimeMillis();
                aVar.f36996vf = j;
                aVar.f36991a = i;
                aVar.f36995t = str2;
                aVar.f36992dt = 0L;
                aVar.f36993i = 0L;
                aVar.f36997w = 0L;
                aVar.f36994mj = false;
                aVar.f36998y = false;
            } else {
                aVar.f36996vf = j;
                aVar.f36991a = i;
                aVar.f36995t = str2;
                aVar.f36992dt = 0L;
                aVar.f36993i = 0L;
                aVar.f36997w = 0L;
                aVar.f36994mj = false;
                aVar.f36998y = false;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38472vf(String str, long j) {
        a aVar;
        if (TextUtils.isEmpty(str) || (aVar = this.f36985i.get(str)) == null) {
            return;
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        synchronized (aVar) {
            try {
                if (aVar.f36996vf <= 0) {
                    aVar.f36996vf = j;
                }
                if (aVar.f36992dt <= 0) {
                    aVar.f36992dt = Math.max(0L, j - aVar.f36996vf);
                }
                aVar.f36998y = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38468a(final String str, final long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C8075y.m36204vf(new AbstractRunnableC10183mj("tmax_record_on_cached") { // from class: com.byazt.ir.w.2
            @Override // java.lang.Runnable
            public void run() {
                a aVar = (a) C8400w.this.f36985i.get(str);
                if (aVar == null) {
                    return;
                }
                long jCurrentTimeMillis = j;
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                synchronized (aVar) {
                    try {
                        long j2 = aVar.f36996vf;
                        if (j2 <= 0) {
                            return;
                        }
                        if (aVar.f36993i <= 0) {
                            aVar.f36993i = Math.max(0L, jCurrentTimeMillis - j2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m38470t(String str, long j) {
        a aVar;
        if (TextUtils.isEmpty(str) || (aVar = this.f36985i.get(str)) == null) {
            return;
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        synchronized (aVar) {
            try {
                if (aVar.f36994mj) {
                    return;
                }
                aVar.f36994mj = true;
                if (aVar.f36996vf <= 0) {
                    aVar.f36996vf = j;
                }
                aVar.f36997w = Math.max(0L, j - aVar.f36996vf);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m38469dt(String str, long j) {
        a aVar;
        if (TextUtils.isEmpty(str) || (aVar = this.f36985i.get(str)) == null) {
            return;
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        synchronized (aVar) {
            try {
                if (aVar.f36998y) {
                    if (aVar.f36996vf <= 0) {
                        aVar.f36996vf = j;
                    }
                    ContentValues contentValuesM38464vf = m38464vf(str, aVar, j);
                    this.f36985i.remove(str);
                    m38467vf(contentValuesM38464vf);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private ContentValues m38464vf(String str, a aVar, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("load_id", str);
        contentValues.put("ad_slot_type", Integer.valueOf(aVar.f36991a));
        contentValues.put(o0O0o.o0OoO0o, aVar.f36995t);
        contentValues.put("loaded_duration", Long.valueOf(aVar.f36992dt));
        contentValues.put("cached_duration", Long.valueOf(aVar.f36993i));
        contentValues.put("shown_duration", Long.valueOf(aVar.f36997w));
        contentValues.put("is_shown", Integer.valueOf(aVar.f36994mj ? 1 : 0));
        contentValues.put(C5255e.a.f18115i, Long.valueOf(j));
        return contentValues;
    }

    /* JADX INFO: renamed from: vf */
    private void m38467vf(ContentValues contentValues) {
        f36982dt.mo38475vf(contentValues);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f36983t > 86400000) {
            f36983t = jCurrentTimeMillis;
            final long j = jCurrentTimeMillis - 604800000;
            if (j > 0) {
                C8075y.m36204vf(new AbstractRunnableC10183mj("tmax_record_cleanup") { // from class: com.byazt.ir.w.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C8400w.f36982dt.mo38474vf(j);
                    }
                });
            }
        }
    }
}
