package com.byazt.p734w;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.HTTP;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.w.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 80, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public final class C10386g {

    /* JADX INFO: renamed from: a */
    public int f47151a;

    /* JADX INFO: renamed from: dt */
    public final AtomicLong f47152dt;

    /* JADX INFO: renamed from: i */
    public volatile long f47153i;

    /* JADX INFO: renamed from: mj */
    public int f47154mj;

    /* JADX INFO: renamed from: t */
    public final long f47155t;

    /* JADX INFO: renamed from: vf */
    public volatile RunnableC10389ju f47156vf;

    /* JADX INFO: renamed from: w */
    public long f47157w;

    /* JADX INFO: renamed from: y */
    public JSONObject f47158y;

    public C10386g(long j, long j2) {
        AtomicLong atomicLong = new AtomicLong();
        this.f47152dt = atomicLong;
        this.f47151a = 0;
        this.f47155t = j;
        atomicLong.set(j);
        this.f47153i = j;
        if (j2 >= j) {
            this.f47157w = j2;
        } else {
            this.f47157w = -1L;
        }
    }

    public C10386g(C10386g c10386g) {
        AtomicLong atomicLong = new AtomicLong();
        this.f47152dt = atomicLong;
        this.f47151a = 0;
        this.f47155t = c10386g.f47155t;
        this.f47157w = c10386g.f47157w;
        atomicLong.set(c10386g.f47152dt.get());
        this.f47153i = atomicLong.get();
        this.f47154mj = c10386g.f47154mj;
    }

    public C10386g(JSONObject jSONObject) {
        this.f47152dt = new AtomicLong();
        this.f47151a = 0;
        this.f47155t = jSONObject.optLong("st");
        m50659t(jSONObject.optLong("en"));
        m50662vf(jSONObject.optLong("cu"));
        m50653dt(m50652dt());
    }

    /* JADX INFO: renamed from: vf */
    public long m50660vf() {
        return this.f47152dt.get() - this.f47155t;
    }

    /* JADX INFO: renamed from: a */
    public long m50649a() {
        long j = this.f47157w;
        if (j >= this.f47155t) {
            return (j - m50656i()) + 1;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: t */
    public long m50658t() {
        return this.f47155t;
    }

    /* JADX INFO: renamed from: dt */
    public long m50652dt() {
        long j = this.f47152dt.get();
        long j2 = this.f47157w;
        if (j2 > 0) {
            long j3 = j2 + 1;
            if (j > j3) {
                return j3;
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: i */
    public long m50656i() {
        RunnableC10389ju runnableC10389ju = this.f47156vf;
        if (runnableC10389ju != null) {
            long jM50701dt = runnableC10389ju.m50701dt();
            if (jM50701dt > this.f47153i) {
                return jM50701dt;
            }
        }
        return this.f47153i;
    }

    /* JADX INFO: renamed from: vf */
    public void m50662vf(long j) {
        long j2 = this.f47155t;
        if (j < j2) {
            j = j2;
        }
        long j3 = this.f47157w;
        if (j3 > 0) {
            long j4 = j3 + 1;
            if (j > j4) {
                j = j4;
            }
        }
        this.f47152dt.set(j);
    }

    /* JADX INFO: renamed from: a */
    public void m50651a(long j) {
        this.f47152dt.addAndGet(j);
    }

    /* JADX INFO: renamed from: w */
    public long m50663w() {
        return this.f47157w;
    }

    /* JADX INFO: renamed from: t */
    public void m50659t(long j) {
        if (j >= this.f47155t) {
            this.f47157w = j;
            return;
        }
        C8826qa.m41121a("Segment", "setEndOffset: endOffset = " + j + ", segment = " + this);
        if (j == -1) {
            this.f47157w = j;
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m50653dt(long j) {
        if (j >= this.f47152dt.get()) {
            this.f47153i = j;
        }
    }

    /* JADX INFO: renamed from: mj */
    public int m50657mj() {
        return this.f47154mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m50661vf(int i) {
        this.f47154mj = i;
    }

    /* JADX INFO: renamed from: y */
    public void m50664y() {
        this.f47151a++;
    }

    /* JADX INFO: renamed from: g */
    public void m50655g() {
        this.f47151a--;
    }

    /* JADX INFO: renamed from: fo */
    public int m50654fo() {
        return this.f47151a;
    }

    /* JADX INFO: renamed from: a */
    public void m50650a(int i) {
        this.f47151a = i;
    }

    public String toString() {
        return "Segment{startOffset=" + this.f47155t + ",\t currentOffset=" + this.f47152dt + ",\t currentOffsetRead=" + m50656i() + ",\t endOffset=" + this.f47157w + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: vf */
    public static String m50648vf(List<C10386g> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        Collections.sort(list, new Comparator<C10386g>() { // from class: com.byazt.w.g.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(C10386g c10386g, C10386g c10386g2) {
                return (int) (c10386g.m50658t() - c10386g2.m50658t());
            }
        });
        StringBuilder sb = new StringBuilder();
        Iterator<C10386g> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(HTTP.CRLF);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: z */
    public JSONObject m50665z() throws JSONException {
        JSONObject jSONObject = this.f47158y;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
            this.f47158y = jSONObject;
        }
        jSONObject.put("st", m50658t());
        jSONObject.put("cu", m50652dt());
        jSONObject.put("en", m50663w());
        return jSONObject;
    }
}
