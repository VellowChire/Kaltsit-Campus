package com.byazt.p766xg;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p765xf.InterfaceC10701t;
import com.byazt.p765xf.InterfaceC10702vf;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.lang.reflect.Field;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xg.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, 63})
public class C10714a {

    /* JADX INFO: renamed from: i */
    public static vf f49041i;

    /* JADX INFO: renamed from: w */
    public static volatile String f49044w;

    /* JADX INFO: renamed from: vf */
    public static AtomicBoolean f49043vf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static final Map<String, String> f49039a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: t */
    public static volatile long f49042t = 0;

    /* JADX INFO: renamed from: dt */
    public static final AtomicBoolean f49040dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.byazt.xg.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo36950a(String str);

        /* JADX INFO: renamed from: vf */
        void mo36951vf(String str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52584vf(vf vfVar) {
        f49041i = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public static String m52578vf(InterfaceC9827vf interfaceC9827vf, boolean z, int i, InterfaceC10701t interfaceC10701t) {
        String str;
        Map<String, String> mapM52583vf = m52583vf(false, interfaceC9827vf, z, i, interfaceC10701t);
        if (mapM52583vf == null) {
            str = "";
        } else {
            str = mapM52583vf.get("mac");
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: vf */
    private static Map<String, String> m52582vf(boolean z, InterfaceC9827vf interfaceC9827vf, int i) {
        Enumeration<NetworkInterface> networkInterfaces;
        long jElapsedRealtime = SystemClock.elapsedRealtime() + 300000;
        if (!z) {
            if (f49043vf.get()) {
                f49042t = 0L;
                f49043vf.set(false);
            }
            if (jElapsedRealtime - f49042t < 300000) {
                f49040dt.set(true);
                return f49039a;
            }
        }
        try {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (Throwable unused) {
        }
        if (networkInterfaces == null) {
            f49042t = jElapsedRealtime;
            f49040dt.set(true);
            return null;
        }
        HashMap map = new HashMap();
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            if (networkInterfaceNextElement != null) {
                map.put(networkInterfaceNextElement.getName(), networkInterfaceNextElement);
            }
        }
        m52586vf(map, interfaceC9827vf, i);
        m52585vf(map, interfaceC9827vf);
        f49042t = jElapsedRealtime;
        f49040dt.set(true);
        return f49039a;
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, String> m52583vf(boolean z, InterfaceC9827vf interfaceC9827vf, boolean z2, int i, InterfaceC10701t interfaceC10701t) {
        Map<String, String> mapM52582vf;
        if (!m52587vf(interfaceC9827vf, z2, interfaceC10701t)) {
            return f49039a;
        }
        if (f49040dt.get()) {
            return m52582vf(z, interfaceC9827vf, i);
        }
        synchronized (C10714a.class) {
            mapM52582vf = m52582vf(z, interfaceC9827vf, i);
        }
        return mapM52582vf;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] m52591vf(boolean z, AtomicBoolean atomicBoolean, InterfaceC9827vf interfaceC9827vf, boolean z2, int i, InterfaceC10701t interfaceC10701t) {
        String strDecryptAESWithCBC;
        String strDecryptAESWithCBC2;
        long j;
        String[] strArr = {"", ""};
        String strM52695vf = C10723y.m52695vf(interfaceC9827vf);
        long j2 = 0;
        try {
            InterfaceC9809i interfaceC9809i = (InterfaceC9809i) C9619dt.getService("armor_service");
            if (TextUtils.isEmpty(strM52695vf)) {
                strDecryptAESWithCBC2 = null;
                j = 0;
            } else {
                JSONObject jSONObject = new JSONObject(strM52695vf);
                strDecryptAESWithCBC2 = interfaceC9809i.decryptAESWithCBC(jSONObject.getString("value"));
                try {
                    j = jSONObject.getLong("time");
                } catch (JSONException e) {
                    e = e;
                    strDecryptAESWithCBC = null;
                    j = 0;
                    C8826qa.m41139vf(e);
                    if (strDecryptAESWithCBC2 == null) {
                        strArr[0] = strDecryptAESWithCBC2;
                        strArr[1] = strDecryptAESWithCBC;
                        if (z) {
                        }
                    }
                    if (!atomicBoolean.getAndSet(false)) {
                    }
                }
            }
            try {
                String strM52689a = C10723y.m52689a(interfaceC9827vf);
                if (TextUtils.isEmpty(strM52689a)) {
                    strDecryptAESWithCBC = null;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strM52689a);
                    strDecryptAESWithCBC = interfaceC9809i.decryptAESWithCBC(jSONObject2.getString("value"));
                    try {
                        j2 = jSONObject2.getLong("time");
                    } catch (JSONException e2) {
                        e = e2;
                        C8826qa.m41139vf(e);
                    }
                }
            } catch (JSONException e3) {
                e = e3;
                strDecryptAESWithCBC = null;
            }
        } catch (JSONException e4) {
            e = e4;
            strDecryptAESWithCBC = null;
            strDecryptAESWithCBC2 = null;
        }
        if (strDecryptAESWithCBC2 == null || strDecryptAESWithCBC != null) {
            strArr[0] = strDecryptAESWithCBC2;
            strArr[1] = strDecryptAESWithCBC;
            if (z) {
                return strArr;
            }
        }
        if (!atomicBoolean.getAndSet(false)) {
            String[] strArrM52577t = m52577t(interfaceC9827vf, z2, i, interfaceC10701t);
            if (!TextUtils.isEmpty(strArrM52577t[0]) || !TextUtils.isEmpty(strArrM52577t[1])) {
                return strArrM52577t;
            }
            if (strDecryptAESWithCBC2 == null) {
                strDecryptAESWithCBC2 = "";
            }
            strArrM52577t[0] = strDecryptAESWithCBC2;
            strArrM52577t[1] = strDecryptAESWithCBC != null ? strDecryptAESWithCBC : "";
            return strArrM52577t;
        }
        if (strDecryptAESWithCBC2 != null && System.currentTimeMillis() - j > C12930bg.f54279s) {
            strDecryptAESWithCBC2 = null;
        }
        String str = (strDecryptAESWithCBC == null || System.currentTimeMillis() - j2 <= C12930bg.f54279s) ? strDecryptAESWithCBC : null;
        if (!TextUtils.isEmpty(strDecryptAESWithCBC2) || !TextUtils.isEmpty(str)) {
            strArr[0] = strDecryptAESWithCBC2;
            strArr[1] = str;
            return strArr;
        }
        return m52577t(interfaceC9827vf, z2, i, interfaceC10701t);
    }

    /* JADX INFO: renamed from: t */
    private static String[] m52577t(InterfaceC9827vf interfaceC9827vf, boolean z, int i, InterfaceC10701t interfaceC10701t) {
        String[] strArrM52575a = m52575a(interfaceC9827vf, z, i, interfaceC10701t);
        if (TextUtils.isEmpty(strArrM52575a[0]) && TextUtils.isEmpty(strArrM52575a[1])) {
            C10723y.m52697vf("", interfaceC9827vf, i);
        }
        return strArrM52575a;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m52575a(InterfaceC9827vf interfaceC9827vf, boolean z, int i, InterfaceC10701t interfaceC10701t) {
        return m52576dt(interfaceC9827vf, z, i, interfaceC10701t);
    }

    /* JADX INFO: renamed from: vf */
    private static void m52585vf(Map<String, NetworkInterface> map, InterfaceC9827vf interfaceC9827vf) {
        Iterator<Map.Entry<String, NetworkInterface>> it;
        String str;
        String hostAddress;
        InterfaceC9827vf interfaceC9827vf2 = interfaceC9827vf;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        JSONArray jSONArray = new JSONArray();
        Iterator<Map.Entry<String, NetworkInterface>> it2 = map.entrySet().iterator();
        String str2 = "";
        String strM52579vf = "";
        String strM52579vf2 = strM52579vf;
        String str3 = strM52579vf2;
        while (it2.hasNext()) {
            Map.Entry<String, NetworkInterface> next = it2.next();
            if (next != null) {
                String key = next.getKey();
                NetworkInterface value = next.getValue();
                if (value != null) {
                    try {
                        if (TextUtils.equals(key, "wlan0")) {
                            strM52579vf = m52579vf(value, interfaceC9827vf2);
                        }
                        if (TextUtils.equals(key, "eth0")) {
                            strM52579vf2 = m52579vf(value, interfaceC9827vf2);
                        }
                    } catch (Throwable unused) {
                    }
                    List<InetAddress> listM52581vf = m52581vf(value);
                    if (listM52581vf != null) {
                        for (InetAddress inetAddress : listM52581vf) {
                            String hostAddress2 = inetAddress.getHostAddress();
                            if (TextUtils.equals(key, "wlan0") && (inetAddress instanceof Inet6Address) && inetAddress.isLinkLocalAddress() && (hostAddress = inetAddress.getHostAddress()) != null && hostAddress.startsWith("fe80")) {
                                str3 = hostAddress;
                            }
                            if (TextUtils.isEmpty(hostAddress2) || hostAddress2.indexOf(58) < 0) {
                                it = it2;
                                str = str2;
                            } else {
                                int iIndexOf = hostAddress2.indexOf(37);
                                try {
                                    it = it2;
                                    if ("dummy0".equals(key)) {
                                        try {
                                            JSONObject jSONObject = new JSONObject();
                                            str = str2;
                                            try {
                                                jSONObject.put("type", "client_tun");
                                                jSONObject.put("value", iIndexOf < 0 ? hostAddress2.toUpperCase() : hostAddress2.substring(0, iIndexOf).toUpperCase());
                                                jSONArray.put(jSONObject);
                                            } catch (JSONException unused2) {
                                            }
                                        } catch (JSONException unused3) {
                                            str = str2;
                                        }
                                    } else {
                                        str = str2;
                                        if ("wlan0".equals(key)) {
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put("type", "client_anpi");
                                            jSONObject2.put("value", iIndexOf < 0 ? hostAddress2.toUpperCase() : hostAddress2.substring(0, iIndexOf).toUpperCase());
                                            jSONArray.put(jSONObject2);
                                        }
                                    }
                                } catch (JSONException unused4) {
                                    it = it2;
                                }
                            }
                            if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !TextUtils.isEmpty(hostAddress2)) {
                                if (inetAddress instanceof Inet6Address) {
                                    sb.append(hostAddress2);
                                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                                } else if (inetAddress instanceof Inet4Address) {
                                    sb2.append(hostAddress2);
                                    sb2.append(SymbolExpUtil.SYMBOL_COMMA);
                                }
                            }
                            it2 = it;
                            str2 = str;
                        }
                    }
                    interfaceC9827vf2 = interfaceC9827vf;
                }
            }
            interfaceC9827vf2 = interfaceC9827vf;
            it2 = it2;
            str2 = str2;
        }
        String str4 = str2;
        if (!TextUtils.isEmpty(sb)) {
            sb = sb.delete(sb.length() - 1, sb.length());
        }
        if (!TextUtils.isEmpty(sb2)) {
            sb2 = sb2.delete(sb2.length() - 1, sb2.length());
        }
        Map<String, String> map2 = f49039a;
        map2.put("enc_ipv4", sb2.toString());
        map2.put("enc_ipv6", sb.toString());
        map2.put("register_ipv6", jSONArray.toString());
        if (!TextUtils.isEmpty(strM52579vf)) {
            map2.put("mac", strM52579vf);
        } else {
            map2.put("mac", strM52579vf2);
        }
        map2.put("zaid_ipv6", TextUtils.isEmpty(str3) ? str4 : str3);
    }

    /* JADX INFO: renamed from: vf */
    private static String m52579vf(NetworkInterface networkInterface, InterfaceC9827vf interfaceC9827vf) throws SocketException {
        InterfaceC10702vf customController = interfaceC9827vf.getCustomController();
        if (customController != null && !customController.isCanUseWifiState()) {
            return customController.getMacAddress();
        }
        byte[] hardwareAddress = networkInterface.getHardwareAddress();
        if (hardwareAddress == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : hardwareAddress) {
            sb.append(String.format("%02X:", Byte.valueOf(b)));
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: dt */
    private static String[] m52576dt(InterfaceC9827vf interfaceC9827vf, boolean z, int i, InterfaceC10701t interfaceC10701t) {
        String[] strArr = {"", ""};
        Map<String, String> mapM52583vf = m52583vf(false, interfaceC9827vf, z, i, interfaceC10701t);
        if (mapM52583vf != null) {
            strArr[0] = mapM52583vf.get("local_ipv4");
            strArr[1] = mapM52583vf.get("local_ipv6");
        }
        return strArr;
    }

    /* JADX INFO: renamed from: vf */
    private static void m52586vf(Map<String, NetworkInterface> map, InterfaceC9827vf interfaceC9827vf, int i) {
        String[] strArr = {"", ""};
        Iterator<Map.Entry<String, NetworkInterface>> it = map.entrySet().iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            NetworkInterface value = it.next().getValue();
            if (value != null) {
                for (InetAddress inetAddress : m52581vf(value)) {
                    boolean z3 = inetAddress instanceof Inet4Address;
                    if (!z3 || !z) {
                        if (z3 || !z2) {
                            if (m52590vf(z3, inetAddress, strArr)) {
                                if (!TextUtils.isEmpty(strArr[0]) && !TextUtils.isEmpty(strArr[1])) {
                                    Map<String, String> map2 = f49039a;
                                    map2.put("local_ipv4", strArr[0]);
                                    map2.put("local_ipv6", strArr[1]);
                                    return;
                                }
                            } else {
                                String hostAddress = inetAddress.getHostAddress();
                                if (!TextUtils.isEmpty(hostAddress) && !hostAddress.startsWith("127")) {
                                    if (z3) {
                                        C10723y.m52697vf(((InterfaceC9809i) C9619dt.getService("armor_service")).encryptAESWithCBC(hostAddress), interfaceC9827vf, i);
                                        strArr[0] = hostAddress;
                                        vf vfVar = f49041i;
                                        if (vfVar != null) {
                                            vfVar.mo36951vf(hostAddress);
                                        }
                                        if (z2) {
                                            Map<String, String> map3 = f49039a;
                                            map3.put("local_ipv4", hostAddress);
                                            map3.put("local_ipv6", strArr[1]);
                                            return;
                                        }
                                        z = true;
                                    } else {
                                        int iIndexOf = hostAddress.indexOf(37);
                                        if (iIndexOf >= 0) {
                                            hostAddress = hostAddress.substring(0, iIndexOf);
                                        }
                                        if (m52589vf(hostAddress)) {
                                            C10723y.m52692a(((InterfaceC9809i) C9619dt.getService("armor_service")).encryptAESWithCBC(hostAddress), interfaceC9827vf, i);
                                            strArr[1] = hostAddress;
                                            vf vfVar2 = f49041i;
                                            if (vfVar2 != null) {
                                                vfVar2.mo36950a(hostAddress);
                                            }
                                            if (z) {
                                                Map<String, String> map4 = f49039a;
                                                map4.put("local_ipv4", strArr[0]);
                                                map4.put("local_ipv6", hostAddress);
                                                return;
                                            }
                                            z2 = true;
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static List<InetAddress> m52581vf(NetworkInterface networkInterface) {
        if (networkInterface == null) {
            return Collections.emptyList();
        }
        try {
            Object objM52618vf = C10718i.m52618vf(networkInterface, "java.net.NetworkInterface", "addrs", null);
            if (!(objM52618vf instanceof InetAddress[])) {
                return Collections.list(networkInterface.getInetAddresses());
            }
            return Arrays.asList((InetAddress[]) objM52618vf);
        } catch (Throwable unused) {
            return Collections.list(networkInterface.getInetAddresses());
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m52590vf(boolean z, InetAddress inetAddress, String[] strArr) {
        Field declaredField;
        if (z) {
            try {
                if (!TextUtils.isEmpty(strArr[0])) {
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        if (!z && !TextUtils.isEmpty(strArr[1])) {
            return true;
        }
        if (z) {
            declaredField = InetAddress.class.getDeclaredField("holder");
        } else {
            declaredField = Inet6Address.class.getDeclaredField("holder6");
        }
        declaredField.setAccessible(true);
        Object obj = declaredField.get(inetAddress);
        Class<?> cls = obj.getClass();
        if (z) {
            Field declaredField2 = cls.getDeclaredField("address");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            int iIntValue = obj2 instanceof Integer ? ((Integer) obj2).intValue() : 0;
            byte[] bArr = {(byte) ((iIntValue >>> 24) & 255), (byte) ((iIntValue >>> 16) & 255), (byte) ((iIntValue >>> 8) & 255), (byte) (iIntValue & 255)};
            String strM52574a = m52574a(bArr);
            if (bArr[0] != 127) {
                strArr[0] = strM52574a;
            }
        } else {
            Field declaredField3 = cls.getDeclaredField("ipaddress");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj);
            if (obj3 instanceof byte[]) {
                String strM52580vf = m52580vf((byte[]) obj3);
                if (!m52589vf(strM52580vf)) {
                    return true;
                }
                strArr[1] = strM52580vf;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static String m52580vf(byte[] bArr) {
        StringBuilder sb = new StringBuilder(39);
        for (int i = 0; i < 8; i++) {
            int i2 = i << 1;
            sb.append(Integer.toHexString(((bArr[i2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr[i2 + 1] & 255)));
            if (i < 7) {
                sb.append(SymbolExpUtil.SYMBOL_COLON);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static String m52574a(byte[] bArr) {
        return (bArr[0] & 255) + "." + (bArr[1] & 255) + "." + (bArr[2] & 255) + "." + (bArr[3] & 255);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m52589vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt != '2' && cCharAt != '3' && cCharAt != '5') || str.length() < 2) {
            return false;
        }
        char cCharAt2 = str.charAt(1);
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            return true;
        }
        if (cCharAt2 < 'a' || cCharAt2 > 'f') {
            return cCharAt2 >= 'A' && cCharAt2 <= 'F';
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52587vf(InterfaceC9827vf interfaceC9827vf, boolean z, InterfaceC10701t interfaceC10701t) {
        JSONArray jSONArray;
        int length;
        if (!m52588vf(interfaceC10701t)) {
            return false;
        }
        if (!z) {
            return true;
        }
        try {
            jSONArray = new JSONArray(interfaceC9827vf.getData());
            length = jSONArray.length();
        } catch (JSONException unused) {
        }
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.isNull("name") && "tt_inner_isw".equals(jSONObjectOptJSONObject.optString("name"))) {
                return jSONObjectOptJSONObject.optBoolean("value", true);
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m52588vf(InterfaceC10701t interfaceC10701t) {
        if (!TextUtils.isEmpty(f49044w)) {
            return !TextUtils.equals("0", f49044w);
        }
        Map<String, Object> mapMo40092mj = interfaceC10701t.mo40092mj();
        if (mapMo40092mj != null) {
            Object obj = mapMo40092mj.get("uip");
            if (obj instanceof String) {
                String str = (String) obj;
                f49044w = str;
                return !TextUtils.equals("0", str);
            }
        }
        f49044w = "1";
        return true;
    }
}
