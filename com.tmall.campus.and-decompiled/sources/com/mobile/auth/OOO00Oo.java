package com.mobile.auth;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes5.dex */
public class OOO00Oo {
    private static OOO00Oo O00000oo;
    private Network O000000o = null;
    private ConnectivityManager.NetworkCallback O00000Oo = null;
    private ConnectivityManager O00000o0 = null;
    private List<O000000o> O00000o = new ArrayList();
    private Timer O00000oO = null;

    /* JADX INFO: renamed from: com.mobile.auth.OOO00Oo$2 */
    public class C168012 extends TimerTask {
        public C168012() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            try {
                OOO00Oo.O000000o(OOO00Oo.this, false, null);
            } catch (Throwable th) {
                ExceptionProcessor.processException(th);
            }
        }
    }

    public interface O000000o {
        void O000000o(boolean z, Object obj);
    }

    private OOO00Oo() {
    }

    public static /* synthetic */ Network O000000o(OOO00Oo oOO00Oo) {
        try {
            return oOO00Oo.O000000o;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static /* synthetic */ Network O000000o(OOO00Oo oOO00Oo, Network network) {
        try {
            oOO00Oo.O000000o = network;
            return network;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static OOO00Oo O000000o() {
        try {
            if (O00000oo == null) {
                synchronized (OOO00Oo.class) {
                    try {
                        if (O00000oo == null) {
                            O00000oo = new OOO00Oo();
                        }
                    } finally {
                    }
                }
            }
            return O00000oo;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    private synchronized void O000000o(O000000o o000000o) {
        try {
            try {
                this.O00000o.add(o000000o);
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static /* synthetic */ void O000000o(OOO00Oo oOO00Oo, boolean z, Network network) {
        try {
            oOO00Oo.O000000o(z, network);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    private synchronized void O000000o(boolean z, Network network) {
        try {
            try {
                Timer timer = this.O00000oO;
                if (timer != null) {
                    timer.cancel();
                    this.O00000oO = null;
                }
                Iterator<O000000o> it = this.O00000o.iterator();
                while (it.hasNext()) {
                    it.next().O000000o(z, network);
                }
                this.O00000o.clear();
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static /* synthetic */ ConnectivityManager O00000Oo(OOO00Oo oOO00Oo) {
        try {
            return oOO00Oo.O00000o0;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    @TargetApi(21)
    public final synchronized void O000000o(Context context, O000000o o000000o) {
        try {
            Network network = this.O000000o;
            if (network != null) {
                o000000o.O000000o(true, network);
                return;
            }
            O000000o(o000000o);
            if (this.O00000Oo != null && this.O00000o.size() >= 2) {
                return;
            }
            try {
                this.O00000o0 = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addTransportType(0);
                builder.addCapability(12);
                NetworkRequest networkRequestBuild = builder.build();
                this.O00000Oo = new ConnectivityManager.NetworkCallback() { // from class: com.mobile.auth.OOO00Oo.1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onAvailable(Network network2) {
                        try {
                            super.onAvailable(network2);
                            OOO0OO0.O00000o0("Network onAvailable");
                            OOO00Oo.O000000o(OOO00Oo.this, network2);
                            OOO00Oo.O000000o(OOO00Oo.this, true, network2);
                            try {
                                String extraInfo = OOO00Oo.O00000Oo(OOO00Oo.this).getNetworkInfo(OOO00Oo.O000000o(OOO00Oo.this)).getExtraInfo();
                                if (TextUtils.isEmpty(extraInfo)) {
                                    return;
                                }
                                OOO0oO.O00000o(extraInfo);
                            } catch (Exception unused) {
                                OOO0OO0.O00000Oo();
                            }
                        } catch (Throwable th) {
                            ExceptionProcessor.processException(th);
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onLost(Network network2) {
                        try {
                            super.onLost(network2);
                            OOO0OO0.O00000o0("Network onLost");
                            OOO00Oo.this.O00000Oo();
                        } catch (Throwable th) {
                            ExceptionProcessor.processException(th);
                        }
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public final void onUnavailable() {
                        try {
                            super.onUnavailable();
                            OOO0OO0.O00000o0("Network onUnavailable");
                            OOO00Oo.O000000o(OOO00Oo.this, false, null);
                            OOO00Oo.this.O00000Oo();
                        } catch (Throwable th) {
                            ExceptionProcessor.processException(th);
                        }
                    }
                };
                int i = 3000;
                if (OOO0oO.O0000O0o() < 3000) {
                    i = 2000;
                }
                this.O00000o0.requestNetwork(networkRequestBuild, this.O00000Oo, i);
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
                O000000o(false, (Network) null);
            }
        } finally {
        }
    }

    public final synchronized void O00000Oo() {
        ConnectivityManager.NetworkCallback networkCallback;
        try {
            try {
                Timer timer = this.O00000oO;
                if (timer != null) {
                    timer.cancel();
                    this.O00000oO = null;
                }
                ConnectivityManager connectivityManager = this.O00000o0;
                if (connectivityManager != null && (networkCallback = this.O00000Oo) != null) {
                    connectivityManager.unregisterNetworkCallback(networkCallback);
                }
                this.O00000o0 = null;
                this.O00000Oo = null;
                this.O000000o = null;
                this.O00000o.clear();
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }
}
