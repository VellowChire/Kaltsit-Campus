package com.byazt.cdi;

import android.text.TextUtils;
import com.byazt.ajc.C6988dt;
import com.byazt.ajc.C6991t;
import com.byazt.aju.C6995a;
import com.byazt.eyk.C7723a;
import com.byazt.gvs.C8078t;
import com.byazt.njz.C9150vf;
import com.byazt.p403ha.C8099t;
import com.byazt.p427hz.C8196w;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.byazt.cdi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1548, 16})
public final class C7334vf {

    /* JADX INFO: renamed from: vf */
    public static final boolean f31006vf = C7723a.m33723a();

    /* JADX INFO: renamed from: a */
    public HashMap<String, Boolean> f31007a;

    /* JADX INFO: renamed from: t */
    public vf f31008t;

    private C7334vf() {
        this.f31007a = new HashMap<>();
        m30963a();
    }

    /* JADX INFO: renamed from: vf */
    public static C7334vf m30962vf() {
        return a.f31009vf;
    }

    /* JADX INFO: renamed from: com.byazt.cdi.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1548, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a {

        /* JADX INFO: renamed from: vf */
        public static final C7334vf f31009vf = new C7334vf();
    }

    /* JADX INFO: renamed from: a */
    public boolean m30963a() {
        if (this.f31008t != null) {
            return true;
        }
        C8078t c8078tM30961t = m30961t();
        if (c8078tM30961t == null) {
            return false;
        }
        C6988dt.m26841vf(true);
        C6988dt.m26839vf(1);
        try {
            vf vfVar = new vf();
            this.f31008t = vfVar;
            vfVar.setName("csj_v_c_preloader");
            this.f31008t.start();
            C6988dt.m26840vf(c8078tM30961t, C6995a.getContext());
            C6991t.m26849vf();
            C6991t.m26849vf().m26852vf(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m30964vf(C8196w c8196w) {
        if (!m30963a()) {
            return false;
        }
        this.f31008t.m30971vf(c8196w);
        return true;
    }

    /* JADX INFO: renamed from: t */
    private static C8078t m30961t() {
        C8078t c8078t;
        C8078t c8078t2 = null;
        File file = new File(C8821mj.m41055a(C6995a.getContext(), false, null), "proxy_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            c8078t = new C8078t(file);
        } catch (IOException e) {
            e = e;
        }
        try {
            c8078t.m36235vf(104857600L);
            return c8078t;
        } catch (IOException e2) {
            e = e2;
            c8078t2 = c8078t;
            C8826qa.m41139vf(e);
            return c8078t2;
        }
    }

    /* JADX INFO: renamed from: com.byazt.cdi.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1548, 303})
    public class vf extends C8099t {

        /* JADX INFO: renamed from: a */
        public Queue<C25967vf> f31010a;

        /* JADX INFO: renamed from: dt */
        public final Queue<C25967vf> f31011dt;

        /* JADX INFO: renamed from: i */
        public Queue<C25967vf> f31012i;

        /* JADX INFO: renamed from: t */
        public boolean f31013t;

        public vf() {
            super("VideoCachePreloader$PreLoadThread");
            this.f31011dt = new ArrayBlockingQueue(10);
            this.f31010a = new LinkedBlockingQueue();
            this.f31013t = true;
            this.f31012i = new LinkedBlockingQueue();
        }

        /* JADX INFO: renamed from: vf */
        private C25967vf m30968vf(int i, C8196w c8196w) {
            this.f31011dt.size();
            C25967vf c25967vfPoll = this.f31011dt.poll();
            if (c25967vfPoll == null) {
                c25967vfPoll = new C25967vf();
            }
            c25967vfPoll.f31020vf = i;
            c25967vfPoll.f31021w = c8196w;
            return c25967vfPoll;
        }

        /* JADX INFO: renamed from: vf */
        private void m30970vf(C25967vf c25967vf) {
            c25967vf.f31019t = null;
            c25967vf.f31015a = null;
            c25967vf.f31020vf = -1;
            c25967vf.f31021w = null;
            this.f31011dt.offer(c25967vf);
        }

        /* JADX INFO: renamed from: a */
        private synchronized void m30966a(C25967vf c25967vf) {
            this.f31012i.add(c25967vf);
            notify();
        }

        /* JADX INFO: renamed from: t */
        private void m30967t(C25967vf c25967vf) {
            if (c25967vf == null) {
                return;
            }
            this.f31010a.offer(c25967vf);
            notify();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f31013t) {
                synchronized (this) {
                    try {
                        if (!this.f31012i.isEmpty()) {
                            m30969vf();
                        }
                        while (!this.f31010a.isEmpty()) {
                            C25967vf c25967vfPoll = this.f31010a.poll();
                            if (c25967vfPoll != null) {
                                int i = c25967vfPoll.f31020vf;
                                if (i == 0) {
                                    String[] strArr = c25967vfPoll.f31019t;
                                    if (strArr != null && strArr.length > 0) {
                                        ArrayList arrayList = new ArrayList();
                                        for (String str : c25967vfPoll.f31019t) {
                                            if (C9150vf.m42941vf(str)) {
                                                arrayList.add(str);
                                            }
                                        }
                                        C6991t.m26849vf().m26857vf(false, !TextUtils.isEmpty(c25967vfPoll.f31017i), c25967vfPoll.f31016dt, c25967vfPoll.f31015a, (String[]) arrayList.toArray(new String[arrayList.size()]));
                                    }
                                } else if (i == 1) {
                                    C6991t.m26849vf().m26855vf(c25967vfPoll.f31015a);
                                } else if (i == 2) {
                                    C6991t.m26849vf().m26851a();
                                } else if (i == 3) {
                                    C6991t.m26849vf().m26851a();
                                    if (C6988dt.m26836a() != null) {
                                        C6988dt.m26836a().m36225vf();
                                    }
                                    if (C6988dt.m26838vf() != null) {
                                        C6988dt.m26838vf().m36234vf();
                                    }
                                } else if (i == 4) {
                                    C6991t.m26849vf().m26851a();
                                    this.f31013t = false;
                                }
                                m30970vf(c25967vfPoll);
                            }
                        }
                        try {
                            wait();
                        } catch (InterruptedException e) {
                            C8826qa.m41139vf(e);
                        }
                    } finally {
                    }
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m30969vf() {
            while (true) {
                C25967vf c25967vfPoll = this.f31012i.poll();
                if (c25967vfPoll == null) {
                    return;
                }
                c25967vfPoll.f31015a = c25967vfPoll.f31021w.getUrl();
                c25967vfPoll.f31019t = new String[]{c25967vfPoll.f31021w.getUrl()};
                int pitayaCacheSize = c25967vfPoll.f31021w.getPitayaCacheSize();
                if (pitayaCacheSize <= 0) {
                    pitayaCacheSize = c25967vfPoll.f31021w.getPreloadSize();
                }
                c25967vfPoll.f31016dt = pitayaCacheSize;
                c25967vfPoll.f31017i = c25967vfPoll.f31021w.getFileNameKey();
                if (!TextUtils.isEmpty(c25967vfPoll.f31021w.getFileNameKey())) {
                    c25967vfPoll.f31015a = c25967vfPoll.f31021w.getFileNameKey();
                }
                c25967vfPoll.f31021w = null;
                m30967t(c25967vfPoll);
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m30971vf(C8196w c8196w) {
            m30966a(m30968vf(0, c8196w));
        }

        /* JADX INFO: renamed from: com.byazt.cdi.vf$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 1548, 608})
        public class C25967vf {

            /* JADX INFO: renamed from: a */
            public String f31015a;

            /* JADX INFO: renamed from: dt */
            public int f31016dt;

            /* JADX INFO: renamed from: i */
            public String f31017i;

            /* JADX INFO: renamed from: t */
            public String[] f31019t;

            /* JADX INFO: renamed from: vf */
            public int f31020vf;

            /* JADX INFO: renamed from: w */
            public C8196w f31021w;

            public C25967vf() {
            }
        }
    }
}
