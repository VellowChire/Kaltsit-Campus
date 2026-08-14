package com.mobile.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class OOO00o {
    public static boolean O000000o(Context context, String str) {
        try {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    return false;
                }
                NetworkInfo.State state = connectivityManager.getNetworkInfo(5).getState();
                OOO0OO0.O00000o0("TYPE_MOBILE_HIPRI network state: ".concat(String.valueOf(state)));
                if (state.compareTo(NetworkInfo.State.CONNECTED) != 0 && state.compareTo(NetworkInfo.State.CONNECTING) != 0) {
                    Method method = ConnectivityManager.class.getMethod("startUsingNetworkFeature", Integer.TYPE, String.class);
                    method.setAccessible(true);
                    int iIntValue = ((Integer) method.invoke(connectivityManager, 0, "enableHIPRI")).intValue();
                    OOO0OO0.O00000o0("startUsingNetworkFeature for enableHIPRI result: ".concat(String.valueOf(iIntValue)));
                    if (-1 == iIntValue) {
                        OOO0OO0.O00000o0("Wrong result of startUsingNetworkFeature, maybe problems");
                        return false;
                    }
                    if (iIntValue == 0) {
                        OOO0OO0.O00000o0("No need to perform additional network settings");
                        return true;
                    }
                    int iO00000Oo = OOO0o00.O00000Oo(str);
                    if (-1 == iO00000Oo) {
                        OOO0OO0.O00000o0("Wrong host address transformation, result was -1");
                        return false;
                    }
                    for (int i = 0; i < 5; i++) {
                        try {
                            if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                                break;
                            }
                            Thread.sleep(500L);
                        } catch (InterruptedException unused) {
                            OOO0OO0.O00000Oo();
                            return false;
                        }
                    }
                    Class cls = Integer.TYPE;
                    Method method2 = ConnectivityManager.class.getMethod("requestRouteToHost", cls, cls);
                    method2.setAccessible(true);
                    boolean zBooleanValue = ((Boolean) method2.invoke(connectivityManager, 5, Integer.valueOf(iO00000Oo))).booleanValue();
                    OOO0OO0.O00000o0("requestRouteToHost result: ".concat(String.valueOf(zBooleanValue)));
                    return zBooleanValue;
                }
                return true;
            } catch (Exception unused2) {
                OOO0OO0.O00000Oo();
                return false;
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }
}
