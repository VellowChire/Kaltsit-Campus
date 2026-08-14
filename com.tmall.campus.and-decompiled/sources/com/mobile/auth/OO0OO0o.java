package com.mobile.auth;

import android.content.Context;
import android.content.SharedPreferences;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class OO0OO0o {
    private static final String O000000o = "OO0OO0o";
    private static Boolean O00000Oo = Boolean.TRUE;

    private static String O000000o() {
        Enumeration<NetworkInterface> networkInterfaces;
        try {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (SocketException unused) {
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
        while (networkInterfaces.hasMoreElements()) {
            Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                    return inetAddressNextElement.getHostAddress();
                }
                return null;
            }
        }
        return null;
    }

    public static String O000000o(Context context, String str, String str2) {
        try {
            String strO00000Oo = O00000Oo(context, str, str2);
            if (OOO0o0.O000000o(strO00000Oo).booleanValue()) {
                return OO0OOo0.O000000o(context, strO00000Oo);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
        return null;
    }

    public static void O000000o(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("cuAuthCacheName", 0);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (String str : sharedPreferences.getAll().keySet()) {
                if (str.startsWith("accessCode")) {
                    editorEdit.remove(str);
                }
            }
            editorEdit.commit();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static boolean O000000o(Context context, String str, String str2, String str3) {
        try {
            if (OOO0o0.O000000o(str3).booleanValue()) {
                String strO00000Oo = O00000Oo(context, str, str2);
                if (OOO0o0.O000000o(strO00000Oo).booleanValue()) {
                    return OO0OOo0.O000000o(context, strO00000Oo, str3);
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    private static String O00000Oo(Context context, String str, String str2) {
        try {
            String strO000000o = OOO0o00.O000000o(context);
            String strO000000o2 = O000000o();
            if (!OOO0o0.O000000o(strO000000o2).booleanValue()) {
                return null;
            }
            return "accessCode" + strO000000o + strO000000o2 + str + str2;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}
