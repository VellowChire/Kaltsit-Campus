package com.byazt.p620r;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.byazt.p293c.JumpUnknownSourceActivity;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: renamed from: com.byazt.r.mj */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 120})
public class C9695mj {

    /* JADX INFO: renamed from: a */
    public boolean f43545a;

    /* JADX INFO: renamed from: dt */
    public long f43546dt;

    /* JADX INFO: renamed from: i */
    public SoftReference<JumpUnknownSourceActivity> f43547i;

    /* JADX INFO: renamed from: mj */
    public Runnable f43548mj;

    /* JADX INFO: renamed from: t */
    public long f43549t;

    /* JADX INFO: renamed from: vf */
    public final Queue<Integer> f43550vf;

    /* JADX INFO: renamed from: w */
    public Handler f43551w;

    private C9695mj() {
        this.f43550vf = new ArrayDeque();
        this.f43545a = false;
        this.f43551w = new Handler(Looper.getMainLooper());
        this.f43548mj = new Runnable() { // from class: com.byazt.r.mj.1
            @Override // java.lang.Runnable
            public void run() {
                C9695mj.this.m46438t();
            }
        };
        C10300vf.m50370vf().m50379vf(new C10300vf.vf() { // from class: com.byazt.r.mj.2
            @Override // com.byazt.p712v.C10300vf.vf
            /* JADX INFO: renamed from: t */
            public void mo32769t() {
            }

            @Override // com.byazt.p712v.C10300vf.vf
            /* JADX INFO: renamed from: a */
            public void mo32766a() {
                if (C9695mj.this.f43550vf.isEmpty()) {
                    return;
                }
                long jM37117vf = C8187vf.m37100t().m37117vf("install_on_resume_install_interval", C4559i.l.f11441c);
                long jCurrentTimeMillis = System.currentTimeMillis() - C9695mj.this.f43546dt;
                if (jCurrentTimeMillis < jM37117vf) {
                    if (C9695mj.this.f43551w.hasCallbacks(C9695mj.this.f43548mj)) {
                        return;
                    }
                    C9695mj.this.f43551w.postDelayed(C9695mj.this.f43548mj, jM37117vf - jCurrentTimeMillis);
                } else {
                    C9695mj.this.f43546dt = System.currentTimeMillis();
                    C9695mj.this.m46438t();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m46438t() {
        final Integer numPoll;
        if (Build.VERSION.SDK_INT < 29 || C10300vf.m50370vf().m50375a()) {
            synchronized (this.f43550vf) {
                numPoll = this.f43550vf.poll();
            }
            this.f43551w.removeCallbacks(this.f43548mj);
            if (numPoll != null) {
                final Context contextM42238k = C9018t.m42238k();
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    this.f43551w.post(new Runnable() { // from class: com.byazt.r.mj.3
                        @Override // java.lang.Runnable
                        public void run() {
                            C9695mj.this.m46432a(contextM42238k, numPoll.intValue(), false);
                        }
                    });
                } else {
                    m46432a(contextM42238k, numPoll.intValue(), false);
                }
                this.f43551w.postDelayed(this.f43548mj, 20000L);
                return;
            }
            this.f43545a = false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m46446vf(DownloadInfo downloadInfo, String str) {
        if (downloadInfo == null || TextUtils.isEmpty(str)) {
            return;
        }
        m46438t();
    }

    /* JADX INFO: renamed from: com.byazt.r.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 474, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C9695mj f43561vf = new C9695mj();
    }

    /* JADX INFO: renamed from: vf */
    public static C9695mj m46441vf() {
        return vf.f43561vf;
    }

    /* JADX INFO: renamed from: vf */
    public int m46444vf(final Context context, final int i, final boolean z) {
        if (z) {
            return m46432a(context, i, z);
        }
        if (m46435dt()) {
            this.f43551w.postDelayed(new Runnable() { // from class: com.byazt.r.mj.4
                @Override // java.lang.Runnable
                public void run() {
                    C9695mj.this.m46444vf(context, i, z);
                }
            }, 1000L);
            return 1;
        }
        if (C10300vf.m50370vf().m50375a()) {
            C8763vf.m40739t("leaves", "on Foreground");
            return m46432a(context, i, z);
        }
        if (C9692a.m46268vf()) {
            return 1;
        }
        boolean z2 = Build.VERSION.SDK_INT < 29;
        if (this.f43550vf.isEmpty() && !this.f43545a && z2) {
            return m46432a(context, i, z);
        }
        int iM37116vf = C8187vf.m37100t().m37116vf("install_queue_size", 3);
        synchronized (this.f43550vf) {
            while (this.f43550vf.size() > iM37116vf) {
                try {
                    this.f43550vf.poll();
                } finally {
                }
            }
        }
        if (z2) {
            this.f43551w.removeCallbacks(this.f43548mj);
            this.f43551w.postDelayed(this.f43548mj, C8187vf.m37102vf(i).m37117vf("install_queue_timeout", 20000L));
        }
        synchronized (this.f43550vf) {
            try {
                if (!this.f43550vf.contains(Integer.valueOf(i))) {
                    this.f43550vf.offer(Integer.valueOf(i));
                }
            } finally {
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: dt */
    private boolean m46435dt() {
        return System.currentTimeMillis() - this.f43549t < 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m46432a(Context context, int i, boolean z) {
        int iM46450a = C9696t.m46450a(context, i, z);
        if (iM46450a == 1) {
            this.f43545a = true;
        }
        this.f43549t = System.currentTimeMillis();
        return iM46450a;
    }

    /* JADX INFO: renamed from: vf */
    public void m46445vf(JumpUnknownSourceActivity jumpUnknownSourceActivity) {
        this.f43547i = new SoftReference<>(jumpUnknownSourceActivity);
    }

    /* JADX INFO: renamed from: a */
    public JumpUnknownSourceActivity m46443a() {
        SoftReference<JumpUnknownSourceActivity> softReference = this.f43547i;
        JumpUnknownSourceActivity jumpUnknownSourceActivity = softReference == null ? null : softReference.get();
        this.f43547i = null;
        return jumpUnknownSourceActivity;
    }
}
