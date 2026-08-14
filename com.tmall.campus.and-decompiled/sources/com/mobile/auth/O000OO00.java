package com.mobile.auth;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C13009t;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes5.dex */
public class O000OO00 {
    private static final String O000000o = "O000OO00";

    public static O000O0o O000000o(Context context, HttpURLConnection httpURLConnection) {
        String str;
        try {
            O000O0o o000O0o = new O000O0o();
            try {
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                List<String> list = headerFields.get("Log-Level");
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < list.size(); i++) {
                        String str2 = list.get(0);
                        if (!TextUtils.isEmpty(str2)) {
                            O0000Oo.O00000Oo(context, str2);
                        }
                    }
                }
                List<String> list2 = headerFields.get(C13009t.f54761v);
                if (list2 != null && !list2.isEmpty() && (str = list2.get(0)) != null && (str.equals("1") || str.equals("2"))) {
                    String strO0000OOo = O000OO.O0000OOo(context);
                    if (!TextUtils.isEmpty(strO0000OOo) && !strO0000OOo.equals(str)) {
                        o000O0o.O00000Oo = true;
                    }
                }
                List<String> list3 = headerFields.get("p-ikgx");
                if (list3 != null && !list3.isEmpty()) {
                    String str3 = list3.get(0);
                    if (!TextUtils.isEmpty(str3)) {
                        o000O0o.O000000o = str3;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return o000O0o;
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
                return null;
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b6 A[Catch: all -> 0x02eb, TRY_ENTER, TryCatch #7 {all -> 0x02eb, blocks: (B:113:0x01b6, B:115:0x01bb, B:143:0x02a2, B:121:0x0201, B:119:0x01fc, B:127:0x0245, B:148:0x02e3, B:150:0x02e8), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bb A[Catch: all -> 0x02eb, TRY_LEAVE, TryCatch #7 {all -> 0x02eb, blocks: (B:113:0x01b6, B:115:0x01bb, B:143:0x02a2, B:121:0x0201, B:119:0x01fc, B:127:0x0245, B:148:0x02e3, B:150:0x02e8), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fc A[Catch: all -> 0x02eb, TRY_ENTER, TryCatch #7 {all -> 0x02eb, blocks: (B:113:0x01b6, B:115:0x01bb, B:143:0x02a2, B:121:0x0201, B:119:0x01fc, B:127:0x0245, B:148:0x02e3, B:150:0x02e8), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0201 A[Catch: all -> 0x02eb, PHI: r2
  0x0201: PHI (r2v18 java.io.InputStream) = (r2v11 java.io.InputStream), (r2v12 java.io.InputStream), (r2v19 java.io.InputStream) binds: [B:120:0x01ff, B:128:0x0248, B:144:0x02a5] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #7 {all -> 0x02eb, blocks: (B:113:0x01b6, B:115:0x01bb, B:143:0x02a2, B:121:0x0201, B:119:0x01fc, B:127:0x0245, B:148:0x02e3, B:150:0x02e8), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0245 A[Catch: all -> 0x02eb, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x02eb, blocks: (B:113:0x01b6, B:115:0x01bb, B:143:0x02a2, B:121:0x0201, B:119:0x01fc, B:127:0x0245, B:148:0x02e3, B:150:0x02e8), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024d A[Catch: all -> 0x0206, TRY_ENTER, TryCatch #3 {all -> 0x0206, blocks: (B:131:0x024d, B:132:0x0287, B:134:0x028d, B:137:0x0294, B:136:0x0291, B:117:0x01c0, B:125:0x0209), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028d A[Catch: all -> 0x0206, TryCatch #3 {all -> 0x0206, blocks: (B:131:0x024d, B:132:0x0287, B:134:0x028d, B:137:0x0294, B:136:0x0291, B:117:0x01c0, B:125:0x0209), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0291 A[Catch: all -> 0x0206, TryCatch #3 {all -> 0x0206, blocks: (B:131:0x024d, B:132:0x0287, B:134:0x028d, B:137:0x0294, B:136:0x0291, B:117:0x01c0, B:125:0x0209), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x029d A[Catch: all -> 0x02a0, TRY_LEAVE, TryCatch #0 {all -> 0x02a0, blocks: (B:139:0x0298, B:141:0x029d), top: B:169:0x0298 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02a2 A[Catch: all -> 0x02eb, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x02eb, blocks: (B:113:0x01b6, B:115:0x01bb, B:143:0x02a2, B:121:0x0201, B:119:0x01fc, B:127:0x0245, B:148:0x02e3, B:150:0x02e8), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e3 A[Catch: all -> 0x02eb, TRY_ENTER, TryCatch #7 {all -> 0x02eb, blocks: (B:113:0x01b6, B:115:0x01bb, B:143:0x02a2, B:121:0x0201, B:119:0x01fc, B:127:0x0245, B:148:0x02e3, B:150:0x02e8), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e8 A[Catch: all -> 0x02eb, TRY_LEAVE, TryCatch #7 {all -> 0x02eb, blocks: (B:113:0x01b6, B:115:0x01bb, B:143:0x02a2, B:121:0x0201, B:119:0x01fc, B:127:0x0245, B:148:0x02e3, B:150:0x02e8), top: B:173:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02f5 A[Catch: all -> 0x02f8, TRY_LEAVE, TryCatch #14 {all -> 0x02f8, blocks: (B:155:0x02f0, B:157:0x02f5), top: B:181:0x02f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0298 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.net.Network] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.BufferedReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static O000OOo O000000o(Context context, String str, String str2, Network network, String str3, String str4, boolean z) {
        InputStream inputStream;
        String str5;
        ?? r2;
        InputStream inputStream2;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        ?? r22;
        ?? r23;
        HttpsURLConnection httpsURLConnection;
        String str6;
        int responseCode;
        StringBuilder sb;
        BufferedReader bufferedReader4;
        InputStream inputStream3;
        BufferedReader bufferedReader5;
        ?? r24 = network;
        ?? r6 = "accept";
        try {
            O000OOo o000OOo = new O000OOo();
            int i = O000000o.O00000o0;
            if (i <= 0) {
                i = 3000;
            }
            int i2 = O000000o.O00000o;
            int i3 = i2 > 0 ? i2 : 3000;
            try {
                try {
                    try {
                        try {
                            try {
                                URL url = new URL(str);
                                httpsURLConnection = (HttpsURLConnection) (r24 != 0 ? r24.openConnection(url) : url.openConnection());
                                httpsURLConnection.setRequestProperty("accept", "*/*");
                                httpsURLConnection.setRequestMethod("POST");
                                httpsURLConnection.setDoOutput(true);
                                httpsURLConnection.setDoInput(true);
                                httpsURLConnection.setConnectTimeout(i);
                                httpsURLConnection.setReadTimeout(i3);
                                httpsURLConnection.setUseCaches(false);
                                httpsURLConnection.setHostnameVerifier(O000000o());
                                httpsURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
                                try {
                                    httpsURLConnection.addRequestProperty("deviceId", str3);
                                    httpsURLConnection.addRequestProperty("reqId", str4);
                                    try {
                                        if (TextUtils.isEmpty(str2)) {
                                            str6 = "2";
                                            httpsURLConnection.connect();
                                        } else {
                                            try {
                                                str6 = "2";
                                                DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(httpsURLConnection.getOutputStream()));
                                                dataOutputStream.write(str2.getBytes("UTF-8"));
                                                dataOutputStream.flush();
                                                dataOutputStream.close();
                                            } catch (UnknownHostException e) {
                                                e = e;
                                                str5 = "2";
                                                inputStream = null;
                                                bufferedReader3 = null;
                                                if (!z) {
                                                }
                                                if (str.contains("card.e.189.cn")) {
                                                }
                                                o000OOo.O00000o = true;
                                                if (bufferedReader3 != null) {
                                                }
                                                if (inputStream != null) {
                                                }
                                                if (bufferedReader3 != null) {
                                                }
                                                if (inputStream != null) {
                                                }
                                                return o000OOo;
                                            }
                                        }
                                        responseCode = httpsURLConnection.getResponseCode();
                                    } catch (UnknownHostException e2) {
                                        e = e2;
                                    }
                                } catch (SocketTimeoutException e3) {
                                    e = e3;
                                    r2 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (r6 != 0) {
                                    try {
                                        r6.close();
                                    } catch (Throwable unused) {
                                        throw th;
                                    }
                                }
                                if (r24 != 0) {
                                    r24.close();
                                }
                                throw th;
                            }
                        } catch (SocketTimeoutException e4) {
                            e = e4;
                            r2 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (UnknownHostException e5) {
                    e = e5;
                    str5 = "2";
                }
            } catch (IOException e6) {
                e = e6;
                inputStream = null;
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
            if (responseCode == 302) {
                URL url2 = new URL(httpsURLConnection.getHeaderField("Location"));
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) (r24 != 0 ? r24.openConnection(url2) : url2.openConnection());
                httpsURLConnection2.setRequestProperty("accept", "*/*");
                httpsURLConnection2.setRequestMethod("GET");
                httpsURLConnection2.setConnectTimeout(i);
                httpsURLConnection2.setReadTimeout(i3);
                httpsURLConnection2.setUseCaches(false);
                httpsURLConnection2.addRequestProperty("Accept-Charset", "UTF-8");
                httpsURLConnection2.connect();
            } else {
                r2 = 200;
                if (responseCode == 200) {
                    inputStream = httpsURLConnection.getInputStream();
                    try {
                        sb = new StringBuilder();
                        bufferedReader4 = new BufferedReader(new InputStreamReader(inputStream));
                    } catch (SocketTimeoutException e7) {
                        e = e7;
                        inputStream2 = inputStream;
                        r22 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                        r6 = 0;
                        r23 = r22;
                        try {
                            o000OOo.O00000Oo = r23;
                            O000000o.O000000o(O000000o, "sendRequest SocketTimeoutException-preauth-" + e.getMessage(), e);
                            O0000Oo.O000000o(str4).O0000OOo("doPost SocketTimeoutException -- " + e.getMessage());
                            if (r6 != 0) {
                            }
                            if (inputStream2 != null) {
                            }
                            return o000OOo;
                        } catch (Throwable th3) {
                            th = th3;
                            r24 = inputStream2;
                            if (r6 != 0) {
                            }
                            if (r24 != 0) {
                            }
                            throw th;
                        }
                    } catch (UnknownHostException e8) {
                        e = e8;
                        str5 = str6;
                        bufferedReader3 = null;
                    } catch (IOException e9) {
                        e = e9;
                        bufferedReader2 = null;
                        o000OOo.O00000Oo = "{\"result\":80007,\"msg\":\"IO异常\"}";
                        O000000o.O000000o(O000000o, "sendRequest IOException-preauth-" + e.getMessage(), e);
                        O0000Oo.O000000o(str4).O0000OOo("doPost IOException -- " + e.getMessage());
                        if (bufferedReader2 != null) {
                        }
                        if (inputStream != null) {
                        }
                        return o000OOo;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                        o000OOo.O00000Oo = "{\"result\":80001,\"msg\":\"请求异常\"}";
                        O000000o.O000000o(O000000o, "sendRequest Throwable-preauth-" + th.getMessage(), th);
                        O0000Oo.O000000o(str4).O0000OOo("doPost Throwable -- " + th.getMessage());
                        if (bufferedReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        return o000OOo;
                    }
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader4.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                                sb.append("\n");
                            } catch (UnknownHostException e10) {
                                e = e10;
                                str5 = str6;
                                bufferedReader3 = bufferedReader4;
                            }
                        } catch (SocketTimeoutException e11) {
                            e = e11;
                            inputStream2 = inputStream;
                            r23 = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                            r6 = bufferedReader4;
                            o000OOo.O00000Oo = r23;
                            O000000o.O000000o(O000000o, "sendRequest SocketTimeoutException-preauth-" + e.getMessage(), e);
                            O0000Oo.O000000o(str4).O0000OOo("doPost SocketTimeoutException -- " + e.getMessage());
                            if (r6 != 0) {
                            }
                            if (inputStream2 != null) {
                            }
                        } catch (IOException e12) {
                            e = e12;
                            bufferedReader2 = bufferedReader4;
                            o000OOo.O00000Oo = "{\"result\":80007,\"msg\":\"IO异常\"}";
                            O000000o.O000000o(O000000o, "sendRequest IOException-preauth-" + e.getMessage(), e);
                            O0000Oo.O000000o(str4).O0000OOo("doPost IOException -- " + e.getMessage());
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                            if (inputStream != null) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedReader = bufferedReader4;
                            o000OOo.O00000Oo = "{\"result\":80001,\"msg\":\"请求异常\"}";
                            O000000o.O000000o(O000000o, "sendRequest Throwable-preauth-" + th.getMessage(), th);
                            O0000Oo.O000000o(str4).O0000OOo("doPost Throwable -- " + th.getMessage());
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (inputStream != null) {
                            }
                        }
                        if (!z) {
                            o000OOo.O00000Oo = "{\"result\":80006,\"msg\":\"域名解析异常\"}";
                            O000000o.O000000o(O000000o, "sendRequest UnknownHostException-preauth-" + e.getMessage(), e);
                            O0000Oo.O000000o(str4).O0000OOo("doPost UnknownHostException -- " + e.getMessage());
                        }
                        if (str.contains("card.e.189.cn")) {
                            o000OOo.O00000oO = str5;
                        } else {
                            o000OOo.O00000oO = "1";
                        }
                        o000OOo.O00000o = true;
                        if (bufferedReader3 != null) {
                            try {
                                bufferedReader3.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (bufferedReader3 != null) {
                            bufferedReader3.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return o000OOo;
                    }
                    o000OOo.O00000Oo = sb.toString();
                    O000O0o o000O0oO000000o = O000000o(context, httpsURLConnection);
                    if (o000O0oO000000o.O00000Oo && z) {
                        if (str.contains("card.e.189.cn")) {
                            o000OOo.O00000oO = "1";
                            str5 = str6;
                        } else {
                            str5 = str6;
                            try {
                                o000OOo.O00000oO = str5;
                            } catch (UnknownHostException e13) {
                                e = e13;
                                bufferedReader3 = bufferedReader4;
                                if (!z) {
                                }
                                if (str.contains("card.e.189.cn")) {
                                }
                                o000OOo.O00000o = true;
                                if (bufferedReader3 != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (bufferedReader3 != null) {
                                }
                                if (inputStream != null) {
                                }
                            }
                        }
                        o000OOo.O00000o = true;
                    } else {
                        str5 = str6;
                    }
                    O0000Oo.O000000o(str4).O0000O0o(o000O0oO000000o.O000000o);
                    if (!z) {
                        if (str.contains("id6.me")) {
                            O000OO.O000000o(context, 0L);
                        } else {
                            O000OO.O000000o(context, str5);
                            O000OO.O000000o(context, System.currentTimeMillis());
                        }
                    }
                    inputStream3 = inputStream;
                    bufferedReader5 = bufferedReader4;
                    if (bufferedReader5 != null) {
                        bufferedReader5.close();
                    }
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                    return o000OOo;
                }
                str5 = str6;
                try {
                    try {
                        if (!z) {
                            O000OO.O000000o(context, 0L);
                            o000OOo.O00000Oo = "{\"result\":80005,\"msg\":\"Socket超时异常\"}";
                            return o000OOo;
                        }
                        if (str.contains("card.e.189.cn")) {
                            o000OOo.O00000oO = "1";
                        } else {
                            o000OOo.O00000oO = str5;
                        }
                        o000OOo.O00000o = true;
                    } catch (SocketTimeoutException e14) {
                        e = e14;
                        inputStream2 = null;
                        r22 = r2;
                        r6 = 0;
                        r23 = r22;
                        o000OOo.O00000Oo = r23;
                        O000000o.O000000o(O000000o, "sendRequest SocketTimeoutException-preauth-" + e.getMessage(), e);
                        O0000Oo.O000000o(str4).O0000OOo("doPost SocketTimeoutException -- " + e.getMessage());
                        if (r6 != 0) {
                            r6.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                    }
                } catch (UnknownHostException e15) {
                    e = e15;
                    inputStream = null;
                    bufferedReader3 = null;
                    if (!z) {
                    }
                    if (str.contains("card.e.189.cn")) {
                    }
                    o000OOo.O00000o = true;
                    if (bufferedReader3 != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (bufferedReader3 != null) {
                    }
                    if (inputStream != null) {
                    }
                }
            }
            bufferedReader5 = null;
            inputStream3 = null;
            if (bufferedReader5 != null) {
            }
            if (inputStream3 != null) {
            }
            return o000OOo;
        } catch (Throwable th6) {
            try {
                ExceptionProcessor.processException(th6);
                return null;
            } catch (Throwable th7) {
                ExceptionProcessor.processException(th7);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb A[Catch: all -> 0x00d7, Exception -> 0x00f7, TryCatch #5 {all -> 0x00d7, blocks: (B:3:0x0010, B:6:0x0019, B:44:0x00d3, B:50:0x00dd, B:52:0x00e2, B:54:0x00e6, B:58:0x00f3, B:62:0x00fb, B:64:0x0100, B:69:0x0108, B:73:0x0110, B:75:0x0115, B:78:0x011c, B:77:0x0119, B:56:0x00ea), top: B:95:0x0010, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0100 A[Catch: all -> 0x00d7, Exception -> 0x00f7, TRY_LEAVE, TryCatch #5 {all -> 0x00d7, blocks: (B:3:0x0010, B:6:0x0019, B:44:0x00d3, B:50:0x00dd, B:52:0x00e2, B:54:0x00e6, B:58:0x00f3, B:62:0x00fb, B:64:0x0100, B:69:0x0108, B:73:0x0110, B:75:0x0115, B:78:0x011c, B:77:0x0119, B:56:0x00ea), top: B:95:0x0010, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String O000000o(Context context, String str, Network network) {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        try {
            String str2 = "";
            int i = O000000o.O00000o0;
            if (i <= 0) {
                i = 3000;
            }
            int i2 = O000000o.O00000o;
            int i3 = i2 > 0 ? i2 : 3000;
            try {
                URL url = new URL(str);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) (network != null ? network.openConnection(url) : url.openConnection());
                httpsURLConnection.setRequestProperty("accept", "*/*");
                httpsURLConnection.setRequestProperty(MUSConnectionModule.NAME, "Keep-Alive");
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setDoOutput(false);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setConnectTimeout(i);
                httpsURLConnection.setReadTimeout(i3);
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 302) {
                    URL url2 = new URL(httpsURLConnection.getHeaderField("Location"));
                    httpsURLConnection = (HttpsURLConnection) (network != null ? network.openConnection(url2) : url2.openConnection());
                    httpsURLConnection.setRequestProperty("accept", "*/*");
                    httpsURLConnection.setRequestProperty(MUSConnectionModule.NAME, "Keep-Alive");
                    httpsURLConnection.setRequestMethod("GET");
                    httpsURLConnection.setDoOutput(false);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setConnectTimeout(i);
                    httpsURLConnection.setReadTimeout(i3);
                    httpsURLConnection.setUseCaches(false);
                    httpsURLConnection.addRequestProperty("Accept-Charset", "UTF-8");
                    httpsURLConnection.connect();
                }
                if (httpsURLConnection.getResponseCode() == 200) {
                    inputStream = httpsURLConnection.getInputStream();
                    try {
                        inputStreamReader = new InputStreamReader(inputStream);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    str2 = str2 + line;
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        O000000o.O000000o(O000000o, "doGet error", th);
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (Exception e) {
                                                e = e;
                                                e.printStackTrace();
                                            }
                                        }
                                        if (inputStreamReader != null) {
                                            inputStreamReader.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        return str2;
                                    } finally {
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = null;
                            O000000o.O000000o(O000000o, "doGet error", th);
                            if (bufferedReader != null) {
                            }
                            if (inputStreamReader != null) {
                            }
                            if (inputStream != null) {
                            }
                            return str2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                        bufferedReader = null;
                        O000000o.O000000o(O000000o, "doGet error", th);
                        if (bufferedReader != null) {
                        }
                        if (inputStreamReader != null) {
                        }
                        if (inputStream != null) {
                        }
                        return str2;
                    }
                } else {
                    inputStream = null;
                    inputStreamReader = null;
                    bufferedReader = null;
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
            }
            return str2;
        } catch (Throwable th5) {
            try {
                ExceptionProcessor.processException(th5);
                return null;
            } catch (Throwable th6) {
                ExceptionProcessor.processException(th6);
                return null;
            }
        }
    }

    public static final HostnameVerifier O000000o() {
        try {
            return new HostnameVerifier() { // from class: com.mobile.auth.O000OO00.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    try {
                        HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
                        if (!defaultHostnameVerifier.verify("id6.me", sSLSession)) {
                            if (!defaultHostnameVerifier.verify("card.e.189.cn", sSLSession)) {
                                return false;
                            }
                        }
                        return true;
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
            };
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
}
