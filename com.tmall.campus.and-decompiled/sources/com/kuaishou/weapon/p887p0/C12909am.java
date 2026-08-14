package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import com.anythink.core.api.ErrorCode;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.am */
/* JADX INFO: loaded from: classes5.dex */
public class C12909am {

    /* JADX INFO: renamed from: a */
    private static final String f54217a = "tun";

    /* JADX INFO: renamed from: b */
    private static final String f54218b = "ppp";

    /* JADX INFO: renamed from: c */
    private static int f54219c;

    /* JADX INFO: renamed from: a */
    public static boolean m58116a(Context context) {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                if (networkCapabilities.hasTransport(4)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(6:43|3|41|4|37|5)|(5:6|(2:8|(4:47|12|50|48)(2:49|48))(1:45)|33|19|28)|13|(2:16|14)|35|18|33|19|28|(1:(0))) */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONArray m58115a() {
        BufferedReader bufferedReader;
        DataInputStream dataInputStream;
        HashSet hashSet;
        JSONArray jSONArray = new JSONArray();
        DataInputStream dataInputStream2 = null;
        try {
            dataInputStream = new DataInputStream(Runtime.getRuntime().exec("cat /proc/net/route").getInputStream());
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream));
                try {
                    hashSet = new HashSet();
                } catch (Throwable unused) {
                    dataInputStream2 = dataInputStream;
                    if (dataInputStream2 != null) {
                        try {
                            dataInputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (bufferedReader != null) {
                    }
                    return jSONArray;
                }
            } catch (Throwable unused3) {
                bufferedReader = null;
            }
        } catch (Throwable unused4) {
            bufferedReader = null;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            String strM58329a = C12936bm.m58329a(line);
            if (strM58329a.contains(f54217a) || strM58329a.contains(f54218b)) {
                hashSet.add(strM58329a.split("\t")[0]);
            }
            bufferedReader.close();
            return jSONArray;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        dataInputStream.close();
        bufferedReader.close();
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public static String m58118b(Context context) {
        JSONArray jSONArrayM58115a;
        try {
            jSONArrayM58115a = m58115a();
        } catch (Throwable unused) {
        }
        if (jSONArrayM58115a != null) {
            return jSONArrayM58115a.toString();
        }
        if (!m58116a(context)) {
            return "";
        }
        return "[\"con\"]";
    }

    /* JADX INFO: renamed from: b */
    public static String m58117b() {
        String property = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(property) ? "" : property;
    }

    /* JADX INFO: renamed from: c */
    public static int m58119c() {
        return f54219c;
    }

    /* JADX INFO: renamed from: d */
    public static String m58120d() {
        StringBuilder sb = new StringBuilder();
        try {
            f54219c = 0;
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            if (keyStore != null) {
                keyStore.load(null, null);
                Enumeration<String> enumerationAliases = keyStore.aliases();
                while (enumerationAliases.hasMoreElements()) {
                    f54219c++;
                    X509Certificate x509Certificate = (X509Certificate) keyStore.getCertificate(enumerationAliases.nextElement());
                    if (x509Certificate.getIssuerDN().getName().contains(ErrorCode.adSourceLoadCappingError) || x509Certificate.getIssuerDN().getName().contains(ErrorCode.loadCappingError_Global) || x509Certificate.getIssuerDN().getName().contains("HttpCanary") || x509Certificate.getIssuerDN().getName().contains("macbook") || x509Certificate.getIssuerDN().getName().contains(AtomString.ATOM_proxy) || x509Certificate.getIssuerDN().getName().contains(AtomString.ATOM_Proxy) || x509Certificate.getIssuerDN().getName().contains("local") || x509Certificate.getIssuerDN().getName().contains("github")) {
                        sb.append(x509Certificate.getIssuerDN().getName());
                        sb.append("|");
                    }
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
