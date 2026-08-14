package com.mobile.auth;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes5.dex */
public class O000OO0o {
    private static final String O000000o = "O000OO0o";
    private O000000o O00000oO;
    private boolean O00000Oo = false;
    private ConnectivityManager O00000o0 = null;
    private ConnectivityManager.NetworkCallback O00000o = null;
    private long O00000oo = 0;
    private long O0000O0o = 0;

    public interface O000000o {
        void O000000o();

        void O000000o(int i, String str, long j);

        void O000000o(Network network, long j);
    }

    public static int O000000o(String str) {
        try {
            try {
                byte[] address = InetAddress.getByName(str).getAddress();
                return (address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8);
            } catch (Throwable th) {
                com.mobile.auth.O000000o.O000000o(O000000o, "When InetAddress.getByName(),throws exception", th);
                return -1;
            }
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
                return -1;
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
                return -1;
            }
        }
    }

    public static /* synthetic */ long O000000o(O000OO0o o000OO0o, long j) {
        try {
            o000OO0o.O00000oo = j;
            return j;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1L;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1L;
            }
        }
    }

    public static /* synthetic */ ConnectivityManager O000000o(O000OO0o o000OO0o, ConnectivityManager connectivityManager) {
        try {
            o000OO0o.O00000o0 = connectivityManager;
            return connectivityManager;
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

    public static /* synthetic */ String O000000o() {
        try {
            return O000000o;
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

    @TargetApi(21)
    private void O000000o(Context context) {
        try {
            this.O00000oo = 0L;
            this.O00000o0 = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            this.O0000O0o = System.currentTimeMillis();
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.mobile.auth.O000OO0o.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        O000OO0o o000OO0o = O000OO0o.this;
                        O000OO0o.O000000o(o000OO0o, jCurrentTimeMillis - O000OO0o.O00000o(o000OO0o));
                        O000OO0o.O000000o(O000OO0o.this, true);
                        if (O000OO0o.O00000Oo(O000OO0o.this) != null) {
                            O000OO0o.O00000Oo(O000OO0o.this).O000000o(network, O000OO0o.O00000oO(O000OO0o.this));
                        }
                        if (O000OO0o.O00000oo(O000OO0o.this) != null) {
                            try {
                                O000OO0o.O00000oo(O000OO0o.this).unregisterNetworkCallback(this);
                                O000OO0o.O000000o(O000OO0o.this, (ConnectivityManager) null);
                            } catch (Throwable th) {
                                com.mobile.auth.O000000o.O000000o(O000OO0o.O000000o(), "switchToMobileForAboveL", th);
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            ExceptionProcessor.processException(th2);
                        } catch (Throwable th3) {
                            ExceptionProcessor.processException(th3);
                        }
                    }
                }
            };
            this.O00000o = networkCallback;
            this.O00000o0.requestNetwork(networkRequestBuild, networkCallback);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ boolean O000000o(O000OO0o o000OO0o) {
        try {
            return o000OO0o.O00000Oo;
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

    public static /* synthetic */ boolean O000000o(O000OO0o o000OO0o, boolean z) {
        try {
            o000OO0o.O00000Oo = z;
            return z;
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

    public static /* synthetic */ O000000o O00000Oo(O000OO0o o000OO0o) {
        try {
            return o000OO0o.O00000oO;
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

    public static String O00000Oo(String str) {
        try {
            int iIndexOf = str.indexOf("://");
            if (iIndexOf > 0) {
                str = str.substring(iIndexOf + 3);
            }
            int iIndexOf2 = str.indexOf(58);
            if (iIndexOf2 >= 0) {
                str = str.substring(0, iIndexOf2);
            }
            int iIndexOf3 = str.indexOf(47);
            if (iIndexOf3 >= 0) {
                str = str.substring(0, iIndexOf3);
            }
            int iIndexOf4 = str.indexOf(63);
            return iIndexOf4 >= 0 ? str.substring(0, iIndexOf4) : str;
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

    private void O00000Oo() {
        ConnectivityManager.NetworkCallback networkCallback;
        try {
            ConnectivityManager connectivityManager = this.O00000o0;
            if (connectivityManager == null || (networkCallback = this.O00000o) == null) {
                return;
            }
            try {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            } catch (Throwable th) {
                com.mobile.auth.O000000o.O000000o(O000000o, "unregisterNetworkCallback", th);
            }
            this.O00000o0 = null;
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
            }
        }
    }

    private boolean O00000Oo(Context context, String str) {
        boolean z;
        try {
            Class<?> cls = Class.forName("android.net.ConnectivityManager");
            this.O00000oo = 0L;
            this.O0000O0o = System.currentTimeMillis();
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            this.O00000o0 = connectivityManager;
            if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) != 0) {
                cls.getMethod("startUsingNetworkFeature", Integer.TYPE, String.class).invoke(this.O00000o0, 0, "enableHIPRI");
                for (int i = 0; i < 5; i++) {
                    try {
                        if (this.O00000o0.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            break;
                        }
                        Thread.sleep(500L);
                    } catch (Throwable th) {
                        com.mobile.auth.O000000o.O000000o(O000000o, "switchToMobileForUnderL", th);
                    }
                }
            }
            int iO000000o = O000000o(O00000Oo(str));
            Class<?> cls2 = Integer.TYPE;
            boolean zBooleanValue = ((Boolean) cls.getMethod("requestRouteToHost", cls2, cls2).invoke(this.O00000o0, 5, Integer.valueOf(iO000000o))).booleanValue();
            try {
                this.O00000oo = System.currentTimeMillis() - this.O0000O0o;
                com.mobile.auth.O000000o.O000000o(O000000o, "Switch network result ： " + zBooleanValue + " (4.x) , expendTime ：" + this.O00000oo);
                return zBooleanValue;
            } catch (Throwable th2) {
                z = zBooleanValue;
                th = th2;
                try {
                    com.mobile.auth.O000000o.O000000o(O000000o, "4.x网络切换异常", th);
                    return z;
                } catch (Throwable th3) {
                    try {
                        ExceptionProcessor.processException(th3);
                        return false;
                    } catch (Throwable th4) {
                        ExceptionProcessor.processException(th4);
                        return false;
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            z = false;
        }
    }

    public static /* synthetic */ long O00000o(O000OO0o o000OO0o) {
        try {
            return o000OO0o.O0000O0o;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1L;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1L;
            }
        }
    }

    public static /* synthetic */ void O00000o0(O000OO0o o000OO0o) {
        try {
            o000OO0o.O00000Oo();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ long O00000oO(O000OO0o o000OO0o) {
        try {
            return o000OO0o.O00000oo;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1L;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1L;
            }
        }
    }

    public static /* synthetic */ ConnectivityManager O00000oo(O000OO0o o000OO0o) {
        try {
            return o000OO0o.O00000o0;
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

    public void O000000o(final int i) {
        try {
            O000o00.O000000o().O000000o(new Runnable() { // from class: com.mobile.auth.O000OO0o.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (i > 2500) {
                            try {
                                Thread.sleep(2500L);
                            } catch (Throwable th) {
                                com.mobile.auth.O000000o.O000000o(O000OO0o.O000000o(), "timeoutCheckRunnable exception!", th);
                            }
                            if (!O000OO0o.O000000o(O000OO0o.this)) {
                                if (O000OO0o.O00000Oo(O000OO0o.this) != null) {
                                    O000OO0o.O00000Oo(O000OO0o.this).O000000o(80800, "WIFI切换超时", 2500L);
                                }
                                com.mobile.auth.O000000o.O000000o(O000OO0o.O000000o(), "切换网络超时(L)");
                                O000OO0o.O00000o0(O000OO0o.this);
                                return;
                            }
                        }
                        try {
                            int i2 = i;
                            if (i2 > 2500) {
                                i2 -= 2500;
                            }
                            Thread.sleep(i2);
                        } catch (Throwable th2) {
                            com.mobile.auth.O000000o.O000000o(O000OO0o.O000000o(), "timeoutCheckRunnable exception!", th2);
                        }
                        if (O000OO0o.O00000Oo(O000OO0o.this) != null) {
                            if (O000OO0o.O000000o(O000OO0o.this)) {
                                O000OO0o.O00000Oo(O000OO0o.this).O000000o();
                            } else {
                                O000OO0o.O00000Oo(O000OO0o.this).O000000o(80800, "WIFI切换超时", 2500L);
                                O000OO0o.O00000o0(O000OO0o.this);
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            ExceptionProcessor.processException(th3);
                        } catch (Throwable th4) {
                            ExceptionProcessor.processException(th4);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public void O000000o(Context context, O000000o o000000o) {
        try {
            this.O00000oO = o000000o;
            try {
                O000000o(context);
            } catch (Throwable th) {
                com.mobile.auth.O000000o.O000000o(O000000o, "switchToMobileForAboveL", th);
                if (this.O00000oO != null) {
                    this.O00000oO.O000000o(80801, "WIFI切换异常", -1L);
                }
            }
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
            }
        }
    }

    public boolean O000000o(Context context, String str) {
        try {
            return O00000Oo(context, str);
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
