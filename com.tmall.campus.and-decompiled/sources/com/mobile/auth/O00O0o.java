package com.mobile.auth;

import android.annotation.TargetApi;
import android.text.TextUtils;
import com.cmic.sso.sdk.C11513a;
import com.cmic.sso.sdk.C11514b;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class O00O0o implements O00OO0O {
    private static O00Ooo00 O000000o;

    private String O000000o() {
        return C11514b.f52459a[0] + "." + C11514b.f52459a[2] + "." + C11514b.f52459a[4] + "." + C11514b.f52459a[6];
    }

    private void O000000o(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized SSLSocketFactory O000000o(O00OoO0o o00OoO0o, C11513a c11513a) {
        if (o00OoO0o instanceof O00Oo0o0) {
            O00Ooo00 o00Ooo00 = new O00Ooo00(HttpsURLConnection.getDefaultSSLSocketFactory(), c11513a);
            if (O000000o == null) {
                O000000o = o00Ooo00;
            }
            return o00Ooo00;
        }
        if (O000000o == null) {
            O000000o = new O00Ooo00(HttpsURLConnection.getDefaultSSLSocketFactory(), c11513a);
        }
        return O000000o;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0234 A[Catch: all -> 0x0193, TryCatch #3 {all -> 0x0193, blocks: (B:92:0x01ff, B:97:0x0230, B:99:0x0234, B:101:0x023c, B:103:0x0244, B:67:0x017d, B:68:0x017f, B:70:0x0185, B:75:0x0198), top: B:136:0x002f }] */
    @Override // com.mobile.auth.O00OO0O
    @TargetApi(21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void O000000o(O00o00 o00o00, O0O00oO o0O00oO, C11513a c11513a) throws Throwable {
        String str;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        int responseCode;
        Closeable closeable;
        InputStream inputStream;
        boolean z;
        URLConnection uRLConnectionOpenConnection;
        String str2 = "";
        O0O0O.O00000Oo("ConnectionInterceptor", "请求地址: " + o00o00.O000000o());
        StringBuilder sb = new StringBuilder();
        try {
            try {
                String strO000000o = o00o00.O000000o();
                URL url = new URL(strO000000o);
                final String host = url.getHost();
                O00OoO0o o00OoO0oO0000Oo = o00o00.O0000Oo();
                if ((o00OoO0oO0000Oo instanceof O00OoOO0) || (o00OoO0oO0000Oo instanceof O00Oo0o0)) {
                    String strM55689b = c11513a.m55689b("remote_ip");
                    if (TextUtils.isEmpty(strM55689b)) {
                        z = false;
                    } else {
                        url = new URL(strO000000o.replaceFirst(host, strM55689b));
                        z = true;
                    }
                    if (o00o00.O0000O0o() != null) {
                        O0O0O.O00000Oo("ConnectionInterceptor", "开始wifi下取号");
                        uRLConnectionOpenConnection = o00o00.O0000O0o().openConnection(url);
                    } else {
                        O0O0O.O00000Oo("ConnectionInterceptor", "使用当前网络环境发送请求");
                        uRLConnectionOpenConnection = url.openConnection();
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    try {
                        Map<String, String> mapO00000o0 = o00o00.O00000o0();
                        if (mapO00000o0 != null) {
                            for (String str3 : mapO00000o0.keySet()) {
                                str = str2;
                                try {
                                    httpURLConnection.addRequestProperty(str3, mapO00000o0.get(str3));
                                    str2 = str;
                                } catch (Exception e) {
                                    e = e;
                                    outputStream = null;
                                    inputStream = null;
                                    e.printStackTrace();
                                    O0O0O.O000000o("ConnectionInterceptor", "请求失败: " + o00o00.O000000o());
                                    c11513a.m55677a().O000000o.add(e);
                                    responseCode = e instanceof EOFException ? 200050 : 102102;
                                    if (e instanceof UnknownHostException) {
                                        c11513a.m55682a("remote_ip", O000000o());
                                    }
                                    O000000o(outputStream);
                                    O000000o(inputStream);
                                    if (httpURLConnection != null) {
                                    }
                                    O0O0O.O00000Oo("ConnectionInterceptor", "responseCode: " + responseCode);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("responseResult: ");
                                    sb2.append(TextUtils.isEmpty(sb) ? str : sb.toString());
                                    O0O0O.O00000Oo("ConnectionInterceptor", sb2.toString());
                                    if (responseCode != 200) {
                                    }
                                    o0O00oO.O000000o((ooooooo) null);
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    outputStream = null;
                                    closeable = null;
                                    responseCode = -1;
                                    O000000o(outputStream);
                                    O000000o(closeable);
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    O0O0O.O00000Oo("ConnectionInterceptor", "responseCode: " + responseCode);
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("responseResult: ");
                                    sb3.append(TextUtils.isEmpty(sb) ? str : sb.toString());
                                    O0O0O.O00000Oo("ConnectionInterceptor", sb3.toString());
                                    if (responseCode == 200 || responseCode == 301 || responseCode == 302) {
                                        o0O00oO.O000000o((ooooooo) null);
                                    } else {
                                        o0O00oO.O000000o(O00o.O000000o(responseCode));
                                    }
                                    throw th;
                                }
                            }
                        }
                        str = str2;
                        if ((httpURLConnection instanceof HttpsURLConnection) && ((o00OoO0oO0000Oo instanceof O00OoOO0) || (o00OoO0oO0000Oo instanceof O00Oo0o0))) {
                            if (z) {
                                O0O0O.O00000Oo("ConnectionInterceptor", "host = " + host);
                                httpURLConnection.setRequestProperty("Host", host);
                                O0O0O.O00000Oo("ConnectionInterceptor", "need sni handle");
                                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(new O00oo000((HttpsURLConnection) httpURLConnection, o00o00.O0000O0o(), c11513a));
                                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new HostnameVerifier() { // from class: com.mobile.auth.O00O0o.1
                                    @Override // javax.net.ssl.HostnameVerifier
                                    public boolean verify(String str4, SSLSession sSLSession) {
                                        return HttpsURLConnection.getDefaultHostnameVerifier().verify(host, sSLSession);
                                    }
                                });
                            } else {
                                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(O000000o(o00OoO0oO0000Oo, c11513a));
                            }
                        }
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setInstanceFollowRedirects(false);
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.setReadTimeout(5000);
                        httpURLConnection.setDefaultUseCaches(false);
                        String strO00000oO = o00o00.O00000oO();
                        httpURLConnection.setRequestMethod(strO00000oO);
                        httpURLConnection.setDoOutput(true);
                        if (o00o00 instanceof O00o000) {
                            httpURLConnection.connect();
                            ((O00o000) o00o00).O000000o(c11513a);
                        }
                        if (strO00000oO.endsWith("POST")) {
                            outputStream = httpURLConnection.getOutputStream();
                            try {
                                outputStream.write(o00o00.O00000o().getBytes(SymbolExpUtil.CHARSET_UTF8));
                                outputStream.flush();
                            } catch (Exception e2) {
                                e = e2;
                                inputStream = null;
                                e.printStackTrace();
                                O0O0O.O000000o("ConnectionInterceptor", "请求失败: " + o00o00.O000000o());
                                c11513a.m55677a().O000000o.add(e);
                                responseCode = e instanceof EOFException ? 200050 : 102102;
                                if (e instanceof UnknownHostException) {
                                }
                                O000000o(outputStream);
                                O000000o(inputStream);
                                if (httpURLConnection != null) {
                                }
                                O0O0O.O00000Oo("ConnectionInterceptor", "responseCode: " + responseCode);
                                StringBuilder sb22 = new StringBuilder();
                                sb22.append("responseResult: ");
                                sb22.append(TextUtils.isEmpty(sb) ? str : sb.toString());
                                O0O0O.O00000Oo("ConnectionInterceptor", sb22.toString());
                                if (responseCode != 200) {
                                }
                                o0O00oO.O000000o((ooooooo) null);
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                closeable = null;
                                responseCode = -1;
                                O000000o(outputStream);
                                O000000o(closeable);
                                if (httpURLConnection != null) {
                                }
                                O0O0O.O00000Oo("ConnectionInterceptor", "responseCode: " + responseCode);
                                StringBuilder sb32 = new StringBuilder();
                                sb32.append("responseResult: ");
                                sb32.append(TextUtils.isEmpty(sb) ? str : sb.toString());
                                O0O0O.O00000Oo("ConnectionInterceptor", sb32.toString());
                                if (responseCode == 200) {
                                    o0O00oO.O000000o((ooooooo) null);
                                }
                                throw th;
                            }
                        } else {
                            outputStream = null;
                        }
                        responseCode = httpURLConnection.getResponseCode();
                        try {
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i <= 0) {
                                        break;
                                    } else {
                                        sb.append(new String(bArr, 0, i, SymbolExpUtil.CHARSET_UTF8));
                                    }
                                }
                                ooooooo oooooooVar = new ooooooo(responseCode, httpURLConnection.getHeaderFields(), sb.toString());
                                O000000o(outputStream);
                                O000000o(inputStream);
                                httpURLConnection.disconnect();
                                O0O0O.O00000Oo("ConnectionInterceptor", "responseCode: " + responseCode);
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append("responseResult: ");
                                sb4.append(TextUtils.isEmpty(sb) ? str : sb.toString());
                                O0O0O.O00000Oo("ConnectionInterceptor", sb4.toString());
                                if (responseCode == 200 || responseCode == 301 || responseCode == 302) {
                                    o0O00oO.O000000o(oooooooVar);
                                    return;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                O0O0O.O000000o("ConnectionInterceptor", "请求失败: " + o00o00.O000000o());
                                c11513a.m55677a().O000000o.add(e);
                                responseCode = e instanceof EOFException ? 200050 : 102102;
                                if ((e instanceof UnknownHostException) && ((o00o00.O0000Oo() instanceof O00OoOO0) || (o00o00.O0000Oo() instanceof O00Oo0o0))) {
                                    c11513a.m55682a("remote_ip", O000000o());
                                }
                                O000000o(outputStream);
                                O000000o(inputStream);
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                O0O0O.O00000Oo("ConnectionInterceptor", "responseCode: " + responseCode);
                                StringBuilder sb222 = new StringBuilder();
                                sb222.append("responseResult: ");
                                sb222.append(TextUtils.isEmpty(sb) ? str : sb.toString());
                                O0O0O.O00000Oo("ConnectionInterceptor", sb222.toString());
                                if (responseCode != 200 || responseCode == 301 || responseCode == 302) {
                                    o0O00oO.O000000o((ooooooo) null);
                                    return;
                                }
                            }
                        } catch (Exception e4) {
                            e = e4;
                            inputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            closeable = null;
                            O000000o(outputStream);
                            O000000o(closeable);
                            if (httpURLConnection != null) {
                            }
                            O0O0O.O00000Oo("ConnectionInterceptor", "responseCode: " + responseCode);
                            StringBuilder sb322 = new StringBuilder();
                            sb322.append("responseResult: ");
                            sb322.append(TextUtils.isEmpty(sb) ? str : sb.toString());
                            O0O0O.O00000Oo("ConnectionInterceptor", sb322.toString());
                            if (responseCode == 200) {
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        str = str2;
                    } catch (Throwable th4) {
                        th = th4;
                        str = str2;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e6) {
            e = e6;
            str = "";
            outputStream = null;
            httpURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
            str = "";
            outputStream = null;
            httpURLConnection = null;
        }
        o0O00oO.O000000o(O00o.O000000o(responseCode));
    }
}
