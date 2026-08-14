package com.ubixnow.ooooo;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: TrackTaskManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO0O000o {
    private static oO0O000o OooO00o;
    private boolean OooO0O0 = true;
    private final LinkedBlockingQueue<Runnable> OooO0OO = new LinkedBlockingQueue<>();
    private final LinkedBlockingQueue<Runnable> OooO0Oo = new LinkedBlockingQueue<>();

    /* JADX INFO: compiled from: TrackTaskManager.java */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: compiled from: TrackTaskManager.java */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    private oO0O000o() {
    }

    public static synchronized oO0O000o OooO00o() {
        try {
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
        if (OooO00o == null) {
            OooO00o = new oO0O000o();
        }
        return OooO00o;
    }

    public void OooO0O0(Runnable runnable) {
        try {
            if (this.OooO0OO.size() < 50) {
                this.OooO0OO.put(runnable);
            }
        } catch (InterruptedException e) {
            oOo0000O.OooO00o(e);
        }
    }

    public Runnable OooO0OO() {
        try {
            return this.OooO0O0 ? this.OooO0OO.poll() : this.OooO0Oo.poll();
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
            return null;
        }
    }

    public Runnable OooO0Oo() {
        try {
            return this.OooO0O0 ? this.OooO0OO.take() : this.OooO0Oo.take();
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
            return null;
        }
    }

    public boolean OooO0O0() {
        return this.OooO0OO.isEmpty();
    }

    public void OooO00o(Runnable runnable) {
        try {
            if (this.OooO0O0) {
                this.OooO0OO.put(runnable);
            } else {
                this.OooO0Oo.put(runnable);
            }
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    public void OooO00o(boolean z) {
        this.OooO0O0 = z;
        try {
            if (z) {
                this.OooO0Oo.put(new OooO00o());
            } else {
                this.OooO0OO.put(new OooO0O0());
            }
        } catch (InterruptedException e) {
            oOo0000O.OooO00o(e);
        }
    }
}
