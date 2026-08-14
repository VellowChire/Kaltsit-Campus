package com.byazt.pny;

import android.os.Handler;
import android.os.Looper;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: renamed from: com.byazt.pny.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME, 63})
public abstract class AbstractC9502a {

    /* JADX INFO: renamed from: a */
    public static volatile long f42500a;

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f42501vf;

    /* JADX INFO: renamed from: dt */
    public Handler f42502dt;

    /* JADX INFO: renamed from: t */
    public final Queue<vf> f42503t = new LinkedList();

    /* JADX INFO: renamed from: a */
    public abstract int mo45445a();

    /* JADX INFO: renamed from: t */
    public abstract long mo45448t();

    /* JADX INFO: renamed from: a */
    private synchronized boolean m45441a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iMo45445a = mo45445a();
        long jMo45448t = mo45448t();
        if (this.f42503t.size() > 0 && this.f42503t.size() >= iMo45445a) {
            long jAbs = Math.abs(jCurrentTimeMillis - this.f42503t.peek().f42506vf);
            if (jAbs <= jMo45448t) {
                m45440a(jMo45448t - jAbs);
                return true;
            }
            this.f42503t.poll();
            this.f42503t.offer(new vf(jCurrentTimeMillis, str));
        } else {
            this.f42503t.offer(new vf(jCurrentTimeMillis, str));
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized boolean m45449vf(String str) {
        try {
            if (m45441a(str)) {
                m45444vf(true);
                m45442vf(f42500a);
            } else {
                m45444vf(false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f42501vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m45442vf(long j) {
        if (this.f42502dt == null) {
            this.f42502dt = new Handler(Looper.getMainLooper());
        }
        this.f42502dt.postDelayed(new Runnable() { // from class: com.byazt.pny.a.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC9502a.this.m45444vf(false);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public synchronized void m45444vf(boolean z) {
        f42501vf = z;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m45446dt() {
        return f42501vf;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m45440a(long j) {
        f42500a = j;
    }

    /* JADX INFO: renamed from: i */
    public synchronized String m45447i() {
        String str;
        try {
            HashMap map = new HashMap();
            for (vf vfVar : this.f42503t) {
                if (map.containsKey(vfVar.f42505a)) {
                    map.put(vfVar.f42505a, Integer.valueOf(((Integer) map.get(vfVar.f42505a)).intValue() + 1));
                } else {
                    map.put(vfVar.f42505a, 1);
                }
            }
            str = "";
            int i = Integer.MIN_VALUE;
            for (String str2 : map.keySet()) {
                int iIntValue = ((Integer) map.get(str2)).intValue();
                if (i < iIntValue) {
                    str = str2;
                    i = iIntValue;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    /* JADX INFO: renamed from: com.byazt.pny.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final String f42505a;

        /* JADX INFO: renamed from: vf */
        public final long f42506vf;

        private vf(long j, String str) {
            this.f42506vf = j;
            this.f42505a = str;
        }
    }
}
