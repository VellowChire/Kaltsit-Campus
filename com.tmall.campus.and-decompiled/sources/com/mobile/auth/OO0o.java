package com.mobile.auth;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Iterator;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class OO0o {
    public static boolean O000000o = false;
    public static boolean O00000Oo = false;

    public class O000000o implements HostnameVerifier {
        public O000000o() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            try {
                if (!TextUtils.isEmpty(str) && sSLSession != null) {
                    try {
                        return OOO0oO.O000000o(str, ((X509Certificate) sSLSession.getPeerCertificates()[0]).getSubjectDN().getName());
                    } catch (SSLPeerUnverifiedException unused) {
                        OOO0OO0.O00000Oo();
                        return false;
                    }
                }
                return false;
            } catch (Throwable th) {
                ExceptionProcessor.processException(th);
                return false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004a A[Catch: Exception -> 0x004d, TRY_LEAVE, TryCatch #1 {Exception -> 0x004d, blocks: (B:29:0x0045, B:31:0x004a), top: B:37:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String O000000o(InputStream inputStream) throws Throwable {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                        String str = new String(byteArrayOutputStream.toByteArray());
                        try {
                            byteArrayOutputStream.close();
                            inputStream.close();
                        } catch (Exception unused) {
                        }
                        return str;
                    } catch (Exception unused2) {
                        OOO0OO0.O00000Oo();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused3) {
                                return null;
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Exception unused4) {
                            throw th;
                        }
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Exception unused5) {
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                }
                if (inputStream != null) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ExceptionProcessor.processException(th4);
        }
    }

    private static String O000000o(String str) {
        try {
            if (!str.contains(SymbolExpUtil.SYMBOL_COLON)) {
                return str;
            }
            return "[" + str + "]";
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public final String O000000o(Context context, String str, HashMap<String, String> map, Object obj) {
        HttpsURLConnection httpsURLConnection;
        String queryParameter;
        String strReplaceFirst = str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String host = "";
            try {
                host = new URL(strReplaceFirst).getHost();
            } catch (MalformedURLException unused) {
                OOO0OO0.O00000Oo();
            }
            if (host.contains(oOo00.O00000o()) && O00000Oo && O000000o) {
                if (!TextUtils.isEmpty(OOO0oO.O000000o)) {
                    strReplaceFirst = strReplaceFirst.replaceFirst(oOo00.O00000o(), O000000o(OOO0oO.O000000o));
                }
                O00000Oo = false;
            }
            String strReplaceFirst2 = strReplaceFirst;
            try {
                try {
                    URL url = new URL(strReplaceFirst2);
                    httpsURLConnection = (HttpsURLConnection) (obj != null ? ((Network) obj).openConnection(url) : url.openConnection());
                } catch (Exception e) {
                    e = e;
                    httpsURLConnection = null;
                }
                try {
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setDoOutput(false);
                    httpsURLConnection.setUseCaches(false);
                    httpsURLConnection.setInstanceFollowRedirects(false);
                    httpsURLConnection.setReadTimeout(10000);
                    httpsURLConnection.setConnectTimeout(10000);
                    httpsURLConnection.setRequestMethod("GET");
                    httpsURLConnection.setHostnameVerifier(new O000000o());
                    OOO00O0.O000000o();
                    httpsURLConnection.setInstanceFollowRedirects(true);
                    HttpURLConnection.setFollowRedirects(true);
                    if (map != null) {
                        for (Iterator<String> it = map.keySet().iterator(); it.hasNext(); it = it) {
                            String next = it.next();
                            httpsURLConnection.setRequestProperty(next, map.get(next));
                        }
                    }
                    httpsURLConnection.addRequestProperty("Connection", "close");
                    OOO0OO0.O00000o0("TAG\thttpsURLConnection.connect();\n");
                    httpsURLConnection.connect();
                    OOO0OO0.O00000o0("connect cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    int responseCode = httpsURLConnection.getResponseCode();
                    OOO0OO0.O00000o0("response cost:" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                    String string = httpsURLConnection.getURL().toString();
                    if (string.contains("ret_url")) {
                        queryParameter = Uri.parse(new String(Base64.decode(Uri.parse(string).getQueryParameter("ret_url"), 0))).getQueryParameter("seq");
                        OOO0OO0.O00000o0("seq = " + queryParameter + "\nstatusCode = " + responseCode);
                    } else {
                        queryParameter = "seqAndroidEmpty";
                    }
                    if (responseCode == 200) {
                        InputStream inputStream = httpsURLConnection.getInputStream();
                        String str2 = new String(O000000o(inputStream));
                        httpsURLConnection.disconnect();
                        inputStream.close();
                        if (!TextUtils.isEmpty(str2)) {
                            JSONObject jSONObject = new JSONObject(str2);
                            if (TextUtils.isEmpty(jSONObject.optString("seq"))) {
                                jSONObject.put("seq", queryParameter);
                            }
                            return jSONObject.toString();
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("code", 410012);
                        jSONObject2.put("msg", "outputStr isEmpty");
                        jSONObject2.put("seq", queryParameter);
                        jSONObject2.put("data", "requestUrl:".concat(String.valueOf(strReplaceFirst2)));
                        return jSONObject2.toString();
                    }
                    if (responseCode != 302) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("code", 410010);
                        jSONObject3.put("msg", "https statusCode NOK ".concat(String.valueOf(responseCode)));
                        jSONObject3.put("data", "requestUrl:".concat(String.valueOf(strReplaceFirst2)));
                        return jSONObject3.toString();
                    }
                    String str3 = new String(httpsURLConnection.getHeaderField("Location"));
                    OOO0OO0.O00000o0("statusCode == 302, redirectUrl is \n".concat(str3));
                    OOO0OO0.O00000o0("System.currentTimeMillis() is  \n" + System.currentTimeMillis());
                    httpsURLConnection.getInputStream().close();
                    httpsURLConnection.disconnect();
                    if (TextUtils.isEmpty(str3)) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("code", 410013);
                        jSONObject4.put("msg", "无跳转地址");
                        jSONObject4.put("data", host);
                        return jSONObject4.toString();
                    }
                    if (str3.startsWith("https")) {
                        return O000000o(context, str3, map, obj);
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("code", 410013);
                    jSONObject5.put("msg", "无法跳转HTTP地址");
                    jSONObject5.put("data", host);
                    return jSONObject5.toString();
                } catch (Exception e2) {
                    e = e2;
                    try {
                        httpsURLConnection.getInputStream().close();
                        httpsURLConnection.disconnect();
                    } catch (Exception unused2) {
                    }
                    int iO00000oO = OOO0o00.O00000oO();
                    OOO0OO0.O00000o0("\n■★■★■★■★■★■★■★■★■★■\n iRetry = >" + iO00000oO + " \n   e-->" + e + "\n ■★■★■★■★■★■★■★■★■★■\n");
                    OOO0OO0.O00000Oo();
                    String message = e.getMessage();
                    if (message == null || iO00000oO >= OOO0o00.O00000o()) {
                        try {
                            OOO0OO0.O00000o0("catch (Exception e) is  ".concat(String.valueOf(e)));
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("code", 410011);
                            jSONObject6.put("msg", "https异常 : ".concat(String.valueOf(message)));
                            jSONObject6.put("data", "requestUrl->".concat(String.valueOf(strReplaceFirst2)));
                            return jSONObject6.toString();
                        } catch (Exception unused3) {
                            return null;
                        }
                    }
                    int iO00000oo = OOO0o00.O00000oo();
                    if (message.contains("resolve host") && (host.contains(oOo00.O00000o()) || host.contains(oOo00.O00000oO()))) {
                        OOO0OO0.O00000o0("resolve host error: retry->" + iO00000oo + " times \ne_getMessage=" + message);
                        if (O00000Oo && O000000o && !TextUtils.isEmpty(OOO0oO.O000000o)) {
                            strReplaceFirst2 = strReplaceFirst2.replaceFirst(oOo00.O00000o(), O000000o(OOO0oO.O000000o));
                        }
                        return O000000o(context, strReplaceFirst2, map, obj);
                    }
                    if (message.contains("Failed to connect")) {
                        OOO0OO0.O00000o0("Failed to connect error: retry->" + iO00000oo + " times \ne_getMessage=" + message);
                        return O000000o(context, strReplaceFirst2, map, obj);
                    }
                    OOO0OO0.O00000o0("other  error: retry->" + iO00000oo + " times \ne_getMessage=" + message);
                    return O000000o(context, strReplaceFirst2, map, obj);
                }
            } finally {
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}
