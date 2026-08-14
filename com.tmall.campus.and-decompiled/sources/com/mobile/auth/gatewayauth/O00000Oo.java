package com.mobile.auth.gatewayauth;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class O00000Oo {
    private Runnable O000000o;
    private AtomicBoolean O00000Oo;
    private long O00000o;
    private Handler O00000o0;
    private Runnable O00000oO;
    private volatile boolean O00000oo;

    public O00000Oo(long j, Runnable runnable) {
        this(j, runnable, Looper.getMainLooper());
    }

    public O00000Oo(long j, Runnable runnable, Looper looper) {
        this.O00000Oo = new AtomicBoolean(false);
        this.O00000oo = false;
        this.O00000o = j;
        this.O00000oO = runnable;
        this.O00000o0 = new Handler(looper);
    }

    public static /* synthetic */ boolean O000000o(O00000Oo o00000Oo) {
        try {
            return o00000Oo.O00000oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static /* synthetic */ AtomicBoolean O00000Oo(O00000Oo o00000Oo) {
        try {
            return o00000Oo.O00000Oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ Runnable O00000o0(O00000Oo o00000Oo) {
        try {
            return o00000Oo.O00000oO;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void O000000o() {
        try {
            if (this.O00000oO == null || this.O00000o <= 0) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: com.mobile.auth.gatewayauth.O00000Oo.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (O00000Oo.this) {
                            try {
                                if (!O00000Oo.O000000o(O00000Oo.this)) {
                                    O00000Oo.O00000Oo(O00000Oo.this).set(true);
                                    O00000Oo.O00000o0(O00000Oo.this).run();
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            ExceptionProcessor.processException(th);
                        } catch (Throwable th2) {
                            ExceptionProcessor.processException(th2);
                        }
                    }
                }
            };
            this.O000000o = runnable;
            this.O00000o0.postDelayed(runnable, this.O00000o);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public synchronized void O00000Oo() {
        try {
            this.O00000oo = true;
            Runnable runnable = this.O000000o;
            if (runnable != null) {
                this.O00000o0.removeCallbacks(runnable);
            }
            this.O00000oO = null;
            this.O000000o = null;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public synchronized boolean O00000o() {
        boolean zO00000o0;
        try {
            zO00000o0 = O00000o0();
            O00000Oo();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
        return !zO00000o0;
    }

    public boolean O00000o0() {
        try {
            return this.O00000Oo.get();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }
}
