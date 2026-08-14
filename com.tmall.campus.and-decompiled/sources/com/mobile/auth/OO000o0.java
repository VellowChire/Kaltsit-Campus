package com.mobile.auth;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class OO000o0 {
    private static ConcurrentHashMap<String, HostnameVerifier> O000000o = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a9 A[Catch: all -> 0x01a5, TryCatch #6 {all -> 0x01a5, blocks: (B:99:0x01a1, B:103:0x01a9, B:105:0x01ae, B:107:0x01b3, B:109:0x01b8), top: B:137:0x01a1, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ae A[Catch: all -> 0x01a5, TryCatch #6 {all -> 0x01a5, blocks: (B:99:0x01a1, B:103:0x01a9, B:105:0x01ae, B:107:0x01b3, B:109:0x01b8), top: B:137:0x01a1, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b3 A[Catch: all -> 0x01a5, TryCatch #6 {all -> 0x01a5, blocks: (B:99:0x01a1, B:103:0x01a9, B:105:0x01ae, B:107:0x01b3, B:109:0x01b8), top: B:137:0x01a1, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b8 A[Catch: all -> 0x01a5, TRY_LEAVE, TryCatch #6 {all -> 0x01a5, blocks: (B:99:0x01a1, B:103:0x01a9, B:105:0x01ae, B:107:0x01b3, B:109:0x01b8), top: B:137:0x01a1, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ca A[Catch: all -> 0x01c6, TryCatch #7 {all -> 0x01c6, blocks: (B:114:0x01c2, B:118:0x01ca, B:120:0x01cf, B:122:0x01d4, B:124:0x01d9), top: B:139:0x01c2, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01cf A[Catch: all -> 0x01c6, TryCatch #7 {all -> 0x01c6, blocks: (B:114:0x01c2, B:118:0x01ca, B:120:0x01cf, B:122:0x01d4, B:124:0x01d9), top: B:139:0x01c2, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d4 A[Catch: all -> 0x01c6, TryCatch #7 {all -> 0x01c6, blocks: (B:114:0x01c2, B:118:0x01ca, B:120:0x01cf, B:122:0x01d4, B:124:0x01d9), top: B:139:0x01c2, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d9 A[Catch: all -> 0x01c6, TRY_LEAVE, TryCatch #7 {all -> 0x01c6, blocks: (B:114:0x01c2, B:118:0x01ca, B:120:0x01cf, B:122:0x01d4, B:124:0x01d9), top: B:139:0x01c2, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x017c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[Catch: all -> 0x0147, SYNTHETIC, TRY_LEAVE, TryCatch #8 {all -> 0x0147, blocks: (B:3:0x000f, B:59:0x0143, B:127:0x01e0, B:126:0x01dd, B:95:0x0197, B:111:0x01bc, B:83:0x017c, B:87:0x0184, B:89:0x0189, B:91:0x018e, B:93:0x0193, B:99:0x01a1, B:103:0x01a9, B:105:0x01ae, B:107:0x01b3, B:109:0x01b8, B:114:0x01c2, B:118:0x01ca, B:120:0x01cf, B:122:0x01d4, B:124:0x01d9, B:54:0x0130, B:57:0x0136), top: B:141:0x000f, inners: #0, #6, #7, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0184 A[Catch: all -> 0x0180, TryCatch #0 {all -> 0x0180, blocks: (B:83:0x017c, B:87:0x0184, B:89:0x0189, B:91:0x018e, B:93:0x0193), top: B:133:0x017c, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0189 A[Catch: all -> 0x0180, TryCatch #0 {all -> 0x0180, blocks: (B:83:0x017c, B:87:0x0184, B:89:0x0189, B:91:0x018e, B:93:0x0193), top: B:133:0x017c, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018e A[Catch: all -> 0x0180, TryCatch #0 {all -> 0x0180, blocks: (B:83:0x017c, B:87:0x0184, B:89:0x0189, B:91:0x018e, B:93:0x0193), top: B:133:0x017c, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0193 A[Catch: all -> 0x0180, TRY_LEAVE, TryCatch #0 {all -> 0x0180, blocks: (B:83:0x017c, B:87:0x0184, B:89:0x0189, B:91:0x018e, B:93:0x0193), top: B:133:0x017c, outer: #8 }] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String O000000o(Context context, String str, String str2, int i, int i2, Network network) throws IOException {
        URL url;
        String str3;
        byte[] bytes;
        Throwable th;
        ?? r1;
        ?? r2;
        ?? r3;
        ?? r4;
        ?? r9;
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        ?? r32;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream2;
        InputStreamReader inputStreamReader2;
        ?? r33;
        OutputStream outputStream2;
        HttpURLConnection httpURLConnection2;
        InputStream inputStream3;
        Object obj;
        InputStream inputStream4;
        InputStreamReader inputStreamReader3;
        InputStream inputStream5;
        InputStreamReader inputStreamReader4;
        HttpURLConnection httpURLConnection3;
        HttpURLConnection httpURLConnection4;
        HttpURLConnection httpURLConnection5;
        InputStream inputStream6;
        HttpURLConnection httpURLConnection6;
        int i3 = i;
        int i4 = i2;
        Network network2 = network;
        String str4 = "connect cost:";
        try {
            url = new URL(str);
            str3 = "callApiByOpeator:" + str2;
            com.mobile.auth.gatewayauth.utils.O0000Oo.O000000o(str3);
            bytes = str2.getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th2) {
            try {
                ExceptionProcessor.processException(th2);
                return null;
            } catch (Throwable th3) {
                ExceptionProcessor.processException(th3);
                return null;
            }
        }
        try {
            try {
                HttpURLConnection httpURLConnection7 = (HttpURLConnection) (network2 != null ? network2.openConnection(url) : url.openConnection());
                try {
                    httpURLConnection7.setDoOutput(true);
                    httpURLConnection7.setDoInput(true);
                    httpURLConnection7.setUseCaches(false);
                    httpURLConnection7.setRequestMethod("POST");
                    httpURLConnection7.setConnectTimeout(i3);
                    httpURLConnection7.setReadTimeout(i4);
                    httpURLConnection7.setRequestProperty("Host", url.getHost());
                    httpURLConnection7.setRequestProperty("Content-Type", FastJsonJsonView.DEFAULT_CONTENT_TYPE);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    PrintStream printStream = System.out;
                    printStream.println("connect cost:");
                    httpURLConnection7.connect();
                    printStream.println("connect cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    OutputStream outputStream3 = httpURLConnection7.getOutputStream();
                    try {
                        outputStream3.write(bytes);
                        int responseCode = httpURLConnection7.getResponseCode();
                        if (responseCode == 302) {
                            URL url2 = new URL(httpURLConnection7.getHeaderField("Location"));
                            HttpURLConnection httpURLConnection8 = (HttpURLConnection) (network2 != null ? network2.openConnection(url2) : url2.openConnection());
                            httpURLConnection8.setRequestProperty("accept", "*/*");
                            httpURLConnection8.setRequestMethod("POST");
                            httpURLConnection8.setConnectTimeout(i3);
                            httpURLConnection8.setReadTimeout(i4);
                            httpURLConnection8.setUseCaches(false);
                            httpURLConnection8.addRequestProperty("Accept-Charset", "UTF-8");
                            httpURLConnection8.connect();
                            inputStream6 = null;
                            httpURLConnection6 = httpURLConnection8;
                        } else {
                            inputStream6 = responseCode == 200 ? httpURLConnection7.getInputStream() : httpURLConnection7.getErrorStream();
                            httpURLConnection6 = httpURLConnection7;
                        }
                    } catch (SocketTimeoutException e) {
                        e = e;
                        inputStream5 = null;
                        inputStreamReader4 = null;
                        httpURLConnection5 = httpURLConnection7;
                    } catch (IOException e2) {
                        e = e2;
                        inputStream4 = null;
                        inputStreamReader3 = null;
                        httpURLConnection4 = httpURLConnection7;
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream3 = null;
                        obj = null;
                        httpURLConnection3 = httpURLConnection7;
                    }
                    try {
                        InputStreamReader inputStreamReader5 = new InputStreamReader(inputStream6, SymbolExpUtil.CHARSET_UTF8);
                        try {
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader5);
                            try {
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    stringBuffer.append(line);
                                    ExceptionProcessor.processException(th2);
                                    return null;
                                }
                                String str5 = new String(stringBuffer);
                                if (inputStream6 != null) {
                                    try {
                                        inputStream6.close();
                                    } catch (Throwable th5) {
                                        th5.printStackTrace();
                                    }
                                }
                                inputStreamReader5.close();
                                bufferedReader.close();
                                outputStream3.close();
                                httpURLConnection6.disconnect();
                                return str5;
                            } catch (SocketTimeoutException e3) {
                                e = e3;
                                inputStream2 = inputStream6;
                                inputStreamReader2 = inputStreamReader5;
                                r33 = bufferedReader;
                                outputStream2 = outputStream3;
                                httpURLConnection2 = httpURLConnection6;
                                String stackTraceString = Log.getStackTraceString(e);
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Throwable th6) {
                                        th6.printStackTrace();
                                        return stackTraceString;
                                    }
                                }
                                if (inputStreamReader2 != null) {
                                    inputStreamReader2.close();
                                }
                                if (r33 != 0) {
                                    r33.close();
                                }
                                if (outputStream2 != null) {
                                    outputStream2.close();
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                return stackTraceString;
                            } catch (IOException e4) {
                                e = e4;
                                inputStream = inputStream6;
                                inputStreamReader = inputStreamReader5;
                                r32 = bufferedReader;
                                outputStream = outputStream3;
                                httpURLConnection = httpURLConnection6;
                                String stackTraceString2 = Log.getStackTraceString(e);
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th7) {
                                        th7.printStackTrace();
                                        return stackTraceString2;
                                    }
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (r32 != 0) {
                                    r32.close();
                                }
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                return stackTraceString2;
                            }
                        } catch (SocketTimeoutException e5) {
                            e = e5;
                            r33 = 0;
                            inputStream2 = inputStream6;
                            inputStreamReader2 = inputStreamReader5;
                            outputStream2 = outputStream3;
                            httpURLConnection2 = httpURLConnection6;
                        } catch (IOException e6) {
                            e = e6;
                            r32 = 0;
                            inputStream = inputStream6;
                            inputStreamReader = inputStreamReader5;
                            outputStream = outputStream3;
                            httpURLConnection = httpURLConnection6;
                        } catch (Throwable th8) {
                            th = th8;
                            r3 = 0;
                            r1 = inputStream6;
                            r2 = inputStreamReader5;
                            r4 = outputStream3;
                            r9 = httpURLConnection6;
                            if (r1 != 0) {
                                try {
                                    r1.close();
                                } catch (Throwable th9) {
                                    th9.printStackTrace();
                                    throw th;
                                }
                            }
                            if (r2 != 0) {
                                r2.close();
                            }
                            if (r3 != 0) {
                                r3.close();
                            }
                            if (r4 != 0) {
                                r4.close();
                            }
                            if (r9 != 0) {
                                throw th;
                            }
                            r9.disconnect();
                            throw th;
                        }
                    } catch (SocketTimeoutException e7) {
                        e = e7;
                        inputStreamReader4 = null;
                        inputStream5 = inputStream6;
                        httpURLConnection5 = httpURLConnection6;
                        r33 = inputStreamReader4;
                        inputStream2 = inputStream5;
                        inputStreamReader2 = inputStreamReader4;
                        outputStream2 = outputStream3;
                        httpURLConnection2 = httpURLConnection5;
                        String stackTraceString3 = Log.getStackTraceString(e);
                        if (inputStream2 != null) {
                        }
                        if (inputStreamReader2 != null) {
                        }
                        if (r33 != 0) {
                        }
                        if (outputStream2 != null) {
                        }
                        if (httpURLConnection2 != null) {
                        }
                        return stackTraceString3;
                    } catch (IOException e8) {
                        e = e8;
                        inputStreamReader3 = null;
                        inputStream4 = inputStream6;
                        httpURLConnection4 = httpURLConnection6;
                        r32 = inputStreamReader3;
                        inputStream = inputStream4;
                        inputStreamReader = inputStreamReader3;
                        outputStream = outputStream3;
                        httpURLConnection = httpURLConnection4;
                        String stackTraceString22 = Log.getStackTraceString(e);
                        if (inputStream != null) {
                        }
                        if (inputStreamReader != null) {
                        }
                        if (r32 != 0) {
                        }
                        if (outputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        return stackTraceString22;
                    } catch (Throwable th10) {
                        th = th10;
                        obj = null;
                        inputStream3 = inputStream6;
                        httpURLConnection3 = httpURLConnection6;
                        r3 = obj;
                        r1 = inputStream3;
                        r2 = obj;
                        r4 = outputStream3;
                        r9 = httpURLConnection3;
                        if (r1 != 0) {
                        }
                        if (r2 != 0) {
                        }
                        if (r3 != 0) {
                        }
                        if (r4 != 0) {
                        }
                        if (r9 != 0) {
                        }
                    }
                } catch (SocketTimeoutException e9) {
                    e = e9;
                    inputStream2 = null;
                    inputStreamReader2 = null;
                    r33 = 0;
                    outputStream2 = null;
                    httpURLConnection2 = httpURLConnection7;
                } catch (IOException e10) {
                    e = e10;
                    inputStream = null;
                    inputStreamReader = null;
                    r32 = 0;
                    outputStream = null;
                    httpURLConnection = httpURLConnection7;
                } catch (Throwable th11) {
                    th = th11;
                    r1 = 0;
                    r2 = 0;
                    r3 = 0;
                    r4 = 0;
                    r9 = httpURLConnection7;
                }
            } catch (Throwable th12) {
                th = th12;
                r1 = i3;
                r2 = i4;
                r3 = network2;
                r4 = str4;
                r9 = str3;
            }
        } catch (SocketTimeoutException e11) {
            e = e11;
            inputStream2 = null;
            inputStreamReader2 = null;
            r33 = 0;
            outputStream2 = null;
            httpURLConnection2 = null;
        } catch (IOException e12) {
            e = e12;
            inputStream = null;
            inputStreamReader = null;
            r32 = 0;
            outputStream = null;
            httpURLConnection = null;
        } catch (Throwable th13) {
            th = th13;
            r1 = 0;
            r2 = 0;
            r3 = 0;
            r4 = 0;
            r9 = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a9 A[Catch: all -> 0x01a0, TryCatch #1 {all -> 0x01a0, blocks: (B:94:0x019c, B:98:0x01a4, B:100:0x01a9, B:102:0x01ae, B:104:0x01b3), top: B:130:0x019c, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ae A[Catch: all -> 0x01a0, TryCatch #1 {all -> 0x01a0, blocks: (B:94:0x019c, B:98:0x01a4, B:100:0x01a9, B:102:0x01ae, B:104:0x01b3), top: B:130:0x019c, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b3 A[Catch: all -> 0x01a0, TRY_LEAVE, TryCatch #1 {all -> 0x01a0, blocks: (B:94:0x019c, B:98:0x01a4, B:100:0x01a9, B:102:0x01ae, B:104:0x01b3), top: B:130:0x019c, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c5 A[Catch: all -> 0x01c1, TryCatch #2 {all -> 0x01c1, blocks: (B:109:0x01bd, B:113:0x01c5, B:115:0x01ca, B:117:0x01cf, B:119:0x01d4), top: B:132:0x01bd, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ca A[Catch: all -> 0x01c1, TryCatch #2 {all -> 0x01c1, blocks: (B:109:0x01bd, B:113:0x01c5, B:115:0x01ca, B:117:0x01cf, B:119:0x01d4), top: B:132:0x01bd, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01cf A[Catch: all -> 0x01c1, TryCatch #2 {all -> 0x01c1, blocks: (B:109:0x01bd, B:113:0x01c5, B:115:0x01ca, B:117:0x01cf, B:119:0x01d4), top: B:132:0x01bd, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d4 A[Catch: all -> 0x01c1, TRY_LEAVE, TryCatch #2 {all -> 0x01c1, blocks: (B:109:0x01bd, B:113:0x01c5, B:115:0x01ca, B:117:0x01cf, B:119:0x01d4), top: B:132:0x01bd, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0172 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017a A[Catch: all -> 0x0176, TryCatch #17 {all -> 0x0176, blocks: (B:76:0x0172, B:80:0x017a, B:82:0x017f, B:84:0x0184, B:86:0x0189), top: B:138:0x0172, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017f A[Catch: all -> 0x0176, TryCatch #17 {all -> 0x0176, blocks: (B:76:0x0172, B:80:0x017a, B:82:0x017f, B:84:0x0184, B:86:0x0189), top: B:138:0x0172, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0184 A[Catch: all -> 0x0176, TryCatch #17 {all -> 0x0176, blocks: (B:76:0x0172, B:80:0x017a, B:82:0x017f, B:84:0x0184, B:86:0x0189), top: B:138:0x0172, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0189 A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #17 {all -> 0x0176, blocks: (B:76:0x0172, B:80:0x017a, B:82:0x017f, B:84:0x0184, B:86:0x0189), top: B:138:0x0172, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a4 A[Catch: all -> 0x01a0, TryCatch #1 {all -> 0x01a0, blocks: (B:94:0x019c, B:98:0x01a4, B:100:0x01a9, B:102:0x01ae, B:104:0x01b3), top: B:130:0x019c, outer: #14 }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [int] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r3v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.mobile.auth.OO00OO] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.OutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String O000000o(OO00OO oo00oo, int i, int i2) throws IOException {
        ?? BuildPopRequestParamas;
        HttpsURLConnection httpsURLConnection;
        ?? bytes;
        ?? r8;
        InputStream inputStream;
        ?? r1;
        HttpsURLConnection httpsURLConnection2;
        ?? r3;
        ?? r82;
        InputStream inputStream2;
        ?? r12;
        HttpsURLConnection httpsURLConnection3;
        ?? r32;
        HttpsURLConnection httpsURLConnection4;
        ?? r83;
        ?? r84;
        InputStream inputStream3;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader3;
        BufferedReader bufferedReader2;
        InputStreamReader inputStreamReader4;
        BufferedReader bufferedReader3;
        try {
            BuildPopRequestParamas = oo00oo.buildPopRequestParamas();
            httpsURLConnection = null;
            bytes = new byte[0];
            if (BuildPopRequestParamas != 0) {
                bytes = BuildPopRequestParamas.getBytes(SymbolExpUtil.CHARSET_UTF8);
            }
            try {
                try {
                    URL url = new URL(URLDecoder.decode(URLEncoder.encode(oo00oo.getBaseUrl(), SymbolExpUtil.CHARSET_UTF8), SymbolExpUtil.CHARSET_UTF8));
                    httpsURLConnection4 = (HttpsURLConnection) url.openConnection();
                    try {
                        httpsURLConnection4.setDoOutput(true);
                        httpsURLConnection4.setDoInput(true);
                        httpsURLConnection4.setUseCaches(false);
                        httpsURLConnection4.setHostnameVerifier(O00000Oo(oo00oo.getBaseUrl()));
                        httpsURLConnection4.setRequestMethod(oo00oo.getRequestMethod());
                        httpsURLConnection4.setConnectTimeout(i);
                        httpsURLConnection4.setReadTimeout(i2);
                        httpsURLConnection4.setRequestProperty("host", url.getHost());
                        httpsURLConnection4.setRequestProperty("Accept", "application/json");
                        httpsURLConnection4.setRequestProperty("x-acs-action", oo00oo.getAction());
                        httpsURLConnection4.setRequestProperty("x-sdk-invoke-type", "common");
                        httpsURLConnection4.setRequestProperty("x-sdk-client", "Java/2.0.0");
                        httpsURLConnection4.setRequestProperty("traceparent", UUID.randomUUID().toString());
                        httpsURLConnection4.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                        httpsURLConnection4.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, "AlibabaCloud (Linux; amd64) Java/1.8.0_152-b187 Core/4.5.26 HTTPClient/ApacheHttpClient");
                        httpsURLConnection4.setRequestProperty("x-acs-version", "2017-05-25");
                        httpsURLConnection4.connect();
                        oo00oo = httpsURLConnection4.getOutputStream();
                    } catch (SocketTimeoutException e) {
                        e = e;
                        r84 = 0;
                        inputStream2 = null;
                    } catch (IOException e2) {
                        e = e2;
                        r83 = 0;
                        inputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        oo00oo = 0;
                        i2 = 0;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    oo00oo.write(bytes);
                    inputStream3 = httpsURLConnection4.getResponseCode() == 200 ? httpsURLConnection4.getInputStream() : httpsURLConnection4.getErrorStream();
                    try {
                        inputStreamReader = new InputStreamReader(inputStream3, SymbolExpUtil.CHARSET_UTF8);
                        try {
                            bufferedReader3 = new BufferedReader(inputStreamReader);
                        } catch (SocketTimeoutException e3) {
                            bufferedReader2 = null;
                            inputStreamReader4 = inputStreamReader;
                            inputStream2 = inputStream3;
                            e = e3;
                        } catch (IOException e4) {
                            bufferedReader = null;
                            inputStreamReader3 = inputStreamReader;
                            inputStream = inputStream3;
                            e = e4;
                        } catch (Throwable th3) {
                            bytes = 0;
                            inputStreamReader2 = inputStreamReader;
                            i2 = inputStream3;
                            th = th3;
                        }
                    } catch (SocketTimeoutException e5) {
                        r32 = 0;
                        httpsURLConnection3 = httpsURLConnection4;
                        r12 = 0;
                        inputStream2 = inputStream3;
                        e = e5;
                        r82 = oo00oo;
                    } catch (IOException e6) {
                        r3 = 0;
                        httpsURLConnection2 = httpsURLConnection4;
                        r1 = 0;
                        inputStream = inputStream3;
                        e = e6;
                        r8 = oo00oo;
                    } catch (Throwable th4) {
                        bytes = 0;
                        httpsURLConnection = httpsURLConnection4;
                        BuildPopRequestParamas = 0;
                        i2 = inputStream3;
                        th = th4;
                    }
                } catch (SocketTimeoutException e7) {
                    e = e7;
                    inputStream2 = null;
                    r84 = oo00oo;
                    InputStream inputStream4 = inputStream2;
                    httpsURLConnection3 = httpsURLConnection4;
                    r12 = inputStream4;
                    r32 = inputStream4;
                    r82 = r84;
                    e.printStackTrace();
                    String stackTraceString = Log.getStackTraceString(e);
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Throwable th5) {
                            th5.printStackTrace();
                            return stackTraceString;
                        }
                    }
                    if (r12 != 0) {
                        r12.close();
                    }
                    if (r32 != 0) {
                        r32.close();
                    }
                    if (r82 != 0) {
                        r82.close();
                    }
                    if (httpsURLConnection3 != null) {
                        httpsURLConnection3.disconnect();
                    }
                    return stackTraceString;
                } catch (IOException e8) {
                    e = e8;
                    inputStream = null;
                    r83 = oo00oo;
                    InputStream inputStream5 = inputStream;
                    httpsURLConnection2 = httpsURLConnection4;
                    r1 = inputStream5;
                    r3 = inputStream5;
                    r8 = r83;
                    e.printStackTrace();
                    String stackTraceString2 = Log.getStackTraceString(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                            return stackTraceString2;
                        }
                    }
                    if (r1 != 0) {
                        r1.close();
                    }
                    if (r3 != 0) {
                        r3.close();
                    }
                    if (r8 != 0) {
                        r8.close();
                    }
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                    return stackTraceString2;
                } catch (Throwable th7) {
                    th = th7;
                    i2 = 0;
                    oo00oo = oo00oo;
                    bytes = i2;
                    httpsURLConnection = httpsURLConnection4;
                    BuildPopRequestParamas = bytes;
                    if (i2 != 0) {
                        try {
                            i2.close();
                        } catch (Throwable th8) {
                            th8.printStackTrace();
                            throw th;
                        }
                    }
                    if (BuildPopRequestParamas != 0) {
                        BuildPopRequestParamas.close();
                    }
                    if (bytes != 0) {
                        bytes.close();
                    }
                    if (oo00oo != 0) {
                        oo00oo.close();
                    }
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (SocketTimeoutException e9) {
                e = e9;
                r82 = 0;
                inputStream2 = null;
                r12 = 0;
                httpsURLConnection3 = null;
                r32 = 0;
            } catch (IOException e10) {
                e = e10;
                r8 = 0;
                inputStream = null;
                r1 = 0;
                httpsURLConnection2 = null;
                r3 = 0;
            } catch (Throwable th9) {
                th = th9;
                oo00oo = 0;
                i2 = 0;
                BuildPopRequestParamas = 0;
                httpsURLConnection = null;
                bytes = 0;
            }
        } catch (Throwable th10) {
            try {
                ExceptionProcessor.processException(th10);
                return null;
            } catch (Throwable th11) {
                ExceptionProcessor.processException(th11);
                return null;
            }
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader3.readLine();
                if (line == null) {
                    break;
                }
                stringBuffer.append(line);
                ExceptionProcessor.processException(th10);
                return null;
            }
            String str = new String(stringBuffer);
            if (inputStream3 != null) {
                try {
                    inputStream3.close();
                } catch (Throwable th12) {
                    th12.printStackTrace();
                }
            }
            inputStreamReader.close();
            bufferedReader3.close();
            oo00oo.close();
            httpsURLConnection4.disconnect();
            return str;
        } catch (SocketTimeoutException e11) {
            inputStreamReader4 = inputStreamReader;
            inputStream2 = inputStream3;
            e = e11;
            bufferedReader2 = bufferedReader3;
            httpsURLConnection3 = httpsURLConnection4;
            r12 = inputStreamReader4;
            r32 = bufferedReader2;
            r82 = oo00oo;
            e.printStackTrace();
            String stackTraceString3 = Log.getStackTraceString(e);
            if (inputStream2 != null) {
            }
            if (r12 != 0) {
            }
            if (r32 != 0) {
            }
            if (r82 != 0) {
            }
            if (httpsURLConnection3 != null) {
            }
            return stackTraceString3;
        } catch (IOException e12) {
            inputStreamReader3 = inputStreamReader;
            inputStream = inputStream3;
            e = e12;
            bufferedReader = bufferedReader3;
            httpsURLConnection2 = httpsURLConnection4;
            r1 = inputStreamReader3;
            r3 = bufferedReader;
            r8 = oo00oo;
            e.printStackTrace();
            String stackTraceString22 = Log.getStackTraceString(e);
            if (inputStream != null) {
            }
            if (r1 != 0) {
            }
            if (r3 != 0) {
            }
            if (r8 != 0) {
            }
            if (httpsURLConnection2 != null) {
            }
            return stackTraceString22;
        } catch (Throwable th13) {
            inputStreamReader2 = inputStreamReader;
            i2 = inputStream3;
            th = th13;
            bytes = bufferedReader3;
            httpsURLConnection = httpsURLConnection4;
            BuildPopRequestParamas = inputStreamReader2;
            if (i2 != 0) {
            }
            if (BuildPopRequestParamas != 0) {
            }
            if (bytes != 0) {
            }
            if (oo00oo != 0) {
            }
            if (httpsURLConnection != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143 A[Catch: all -> 0x013f, TryCatch #22 {all -> 0x013f, blocks: (B:104:0x013b, B:108:0x0143, B:110:0x0148, B:112:0x014d, B:114:0x0152), top: B:132:0x013b, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0148 A[Catch: all -> 0x013f, TryCatch #22 {all -> 0x013f, blocks: (B:104:0x013b, B:108:0x0143, B:110:0x0148, B:112:0x014d, B:114:0x0152), top: B:132:0x013b, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d A[Catch: all -> 0x013f, TryCatch #22 {all -> 0x013f, blocks: (B:104:0x013b, B:108:0x0143, B:110:0x0148, B:112:0x014d, B:114:0x0152), top: B:132:0x013b, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0152 A[Catch: all -> 0x013f, TRY_LEAVE, TryCatch #22 {all -> 0x013f, blocks: (B:104:0x013b, B:108:0x0143, B:110:0x0148, B:112:0x014d, B:114:0x0152), top: B:132:0x013b, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00fd A[Catch: all -> 0x00f9, TryCatch #15 {all -> 0x00f9, blocks: (B:73:0x00f5, B:77:0x00fd, B:79:0x0102, B:81:0x0107, B:83:0x010c), top: B:125:0x00f5, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0102 A[Catch: all -> 0x00f9, TryCatch #15 {all -> 0x00f9, blocks: (B:73:0x00f5, B:77:0x00fd, B:79:0x0102, B:81:0x0107, B:83:0x010c), top: B:125:0x00f5, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0107 A[Catch: all -> 0x00f9, TryCatch #15 {all -> 0x00f9, blocks: (B:73:0x00f5, B:77:0x00fd, B:79:0x0102, B:81:0x0107, B:83:0x010c), top: B:125:0x00f5, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010c A[Catch: all -> 0x00f9, TRY_LEAVE, TryCatch #15 {all -> 0x00f9, blocks: (B:73:0x00f5, B:77:0x00fd, B:79:0x0102, B:81:0x0107, B:83:0x010c), top: B:125:0x00f5, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0122 A[Catch: all -> 0x011e, TryCatch #21 {all -> 0x011e, blocks: (B:89:0x011a, B:93:0x0122, B:95:0x0127, B:97:0x012c, B:99:0x0131), top: B:130:0x011a, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0127 A[Catch: all -> 0x011e, TryCatch #21 {all -> 0x011e, blocks: (B:89:0x011a, B:93:0x0122, B:95:0x0127, B:97:0x012c, B:99:0x0131), top: B:130:0x011a, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012c A[Catch: all -> 0x011e, TryCatch #21 {all -> 0x011e, blocks: (B:89:0x011a, B:93:0x0122, B:95:0x0127, B:97:0x012c, B:99:0x0131), top: B:130:0x011a, outer: #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0131 A[Catch: all -> 0x011e, TRY_LEAVE, TryCatch #21 {all -> 0x011e, blocks: (B:89:0x011a, B:93:0x0122, B:95:0x0127, B:97:0x012c, B:99:0x0131), top: B:130:0x011a, outer: #18 }] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.InputStreamReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String O000000o(OO00OO oo00oo, int i, int i2, int i3) throws IOException {
        URL url;
        String strBuildPopRequestParamas;
        byte[] bytes;
        ?? r6;
        ?? r7;
        ?? r8;
        ?? r0;
        ?? r1;
        OutputStream outputStream;
        InputStream inputStream;
        ?? r82;
        ?? r02;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream2;
        InputStream inputStream2;
        ?? r83;
        ?? r03;
        HttpURLConnection httpURLConnection2;
        OutputStream outputStream3;
        InputStream inputStream3;
        OutputStream outputStream4;
        InputStream inputStream4;
        OutputStream outputStream5;
        InputStream inputStream5;
        InputStream inputStream6;
        InputStream inputStream7;
        InputStream inputStream8;
        InputStream inputStream9;
        OutputStream outputStream6;
        InputStream inputStream10;
        OutputStream outputStream7;
        InputStream inputStream11;
        OutputStream outputStream8;
        try {
            url = new URL(oo00oo.getBaseUrl());
            strBuildPopRequestParamas = oo00oo.buildPopRequestParamas();
            bytes = new byte[0];
            if (strBuildPopRequestParamas != null) {
                bytes = strBuildPopRequestParamas.getBytes(SymbolExpUtil.CHARSET_UTF8);
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        try {
            try {
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) url.openConnection();
                try {
                    httpURLConnection3.setDoOutput(true);
                    httpURLConnection3.setDoInput(true);
                    httpURLConnection3.setUseCaches(false);
                    httpURLConnection3.setRequestMethod(oo00oo.getRequestMethod());
                    httpURLConnection3.setConnectTimeout(i);
                    httpURLConnection3.setReadTimeout(i2);
                    httpURLConnection3.setRequestProperty("Host", url.getHost());
                    httpURLConnection3.setRequestProperty("Accept", "text/xml,text/javascript");
                    httpURLConnection3.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, "top-sdk-java");
                    httpURLConnection3.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=utf-8");
                    httpURLConnection3.connect();
                    OutputStream outputStream9 = httpURLConnection3.getOutputStream();
                    try {
                        outputStream9.write(bytes);
                        InputStream inputStream12 = httpURLConnection3.getInputStream();
                        try {
                            InputStreamReader inputStreamReader = new InputStreamReader(inputStream12, SymbolExpUtil.CHARSET_UTF8);
                            try {
                                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                                try {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        stringBuffer.append(line);
                                        ExceptionProcessor.processException(th);
                                        return null;
                                    }
                                    String str = new String(stringBuffer);
                                    if (inputStream12 != null) {
                                        try {
                                            inputStream12.close();
                                        } catch (Throwable th3) {
                                            th3.printStackTrace();
                                        }
                                    }
                                    inputStreamReader.close();
                                    bufferedReader.close();
                                    outputStream9.close();
                                    httpURLConnection3.disconnect();
                                    return str;
                                } catch (SocketTimeoutException e) {
                                    e = e;
                                    r03 = bufferedReader;
                                    httpURLConnection2 = httpURLConnection3;
                                    outputStream2 = outputStream9;
                                    inputStream2 = inputStream12;
                                    r83 = inputStreamReader;
                                    String stackTraceString = Log.getStackTraceString(e);
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Throwable th4) {
                                            th4.printStackTrace();
                                            return stackTraceString;
                                        }
                                    }
                                    if (r83 != 0) {
                                        r83.close();
                                    }
                                    if (r03 != 0) {
                                        r03.close();
                                    }
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                    }
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    return stackTraceString;
                                } catch (IOException e2) {
                                    e = e2;
                                    r02 = bufferedReader;
                                    httpURLConnection = httpURLConnection3;
                                    outputStream = outputStream9;
                                    inputStream = inputStream12;
                                    r82 = inputStreamReader;
                                    String stackTraceString2 = Log.getStackTraceString(e);
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable th5) {
                                            th5.printStackTrace();
                                            return stackTraceString2;
                                        }
                                    }
                                    if (r82 != 0) {
                                        r82.close();
                                    }
                                    if (r02 != 0) {
                                        r02.close();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    return stackTraceString2;
                                }
                            } catch (SocketTimeoutException e3) {
                                e = e3;
                                r03 = 0;
                                httpURLConnection2 = httpURLConnection3;
                                outputStream2 = outputStream9;
                                inputStream2 = inputStream12;
                                r83 = inputStreamReader;
                            } catch (IOException e4) {
                                e = e4;
                                r02 = 0;
                                httpURLConnection = httpURLConnection3;
                                outputStream = outputStream9;
                                inputStream = inputStream12;
                                r82 = inputStreamReader;
                            } catch (Throwable th6) {
                                th = th6;
                                r0 = 0;
                                r1 = httpURLConnection3;
                                r6 = outputStream9;
                                r7 = inputStream12;
                                r8 = inputStreamReader;
                                if (r7 != 0) {
                                    try {
                                        r7.close();
                                    } catch (Throwable th7) {
                                        th7.printStackTrace();
                                        throw th;
                                    }
                                }
                                if (r8 != 0) {
                                    r8.close();
                                }
                                if (r0 != 0) {
                                    r0.close();
                                }
                                if (r6 != 0) {
                                    r6.close();
                                }
                                if (r1 != 0) {
                                    r1.disconnect();
                                }
                                throw th;
                            }
                        } catch (SocketTimeoutException e5) {
                            e = e5;
                            inputStream8 = null;
                            outputStream8 = outputStream9;
                            inputStream11 = inputStream12;
                            r03 = inputStream8;
                            httpURLConnection2 = httpURLConnection3;
                            outputStream2 = outputStream8;
                            inputStream2 = inputStream11;
                            r83 = inputStream8;
                            String stackTraceString3 = Log.getStackTraceString(e);
                            if (inputStream2 != null) {
                            }
                            if (r83 != 0) {
                            }
                            if (r03 != 0) {
                            }
                            if (outputStream2 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            return stackTraceString3;
                        } catch (IOException e6) {
                            e = e6;
                            inputStream7 = null;
                            outputStream7 = outputStream9;
                            inputStream10 = inputStream12;
                            r02 = inputStream7;
                            httpURLConnection = httpURLConnection3;
                            outputStream = outputStream7;
                            inputStream = inputStream10;
                            r82 = inputStream7;
                            String stackTraceString22 = Log.getStackTraceString(e);
                            if (inputStream != null) {
                            }
                            if (r82 != 0) {
                            }
                            if (r02 != 0) {
                            }
                            if (outputStream != null) {
                            }
                            if (httpURLConnection != null) {
                            }
                            return stackTraceString22;
                        } catch (Throwable th8) {
                            th = th8;
                            inputStream6 = null;
                            outputStream6 = outputStream9;
                            inputStream9 = inputStream12;
                            r0 = inputStream6;
                            r1 = httpURLConnection3;
                            r6 = outputStream6;
                            r7 = inputStream9;
                            r8 = inputStream6;
                            if (r7 != 0) {
                            }
                            if (r8 != 0) {
                            }
                            if (r0 != 0) {
                            }
                            if (r6 != 0) {
                            }
                            if (r1 != 0) {
                            }
                            throw th;
                        }
                    } catch (SocketTimeoutException e7) {
                        e = e7;
                        inputStream5 = null;
                        outputStream5 = outputStream9;
                        inputStream8 = inputStream5;
                        outputStream8 = outputStream5;
                        inputStream11 = inputStream5;
                        r03 = inputStream8;
                        httpURLConnection2 = httpURLConnection3;
                        outputStream2 = outputStream8;
                        inputStream2 = inputStream11;
                        r83 = inputStream8;
                        String stackTraceString32 = Log.getStackTraceString(e);
                        if (inputStream2 != null) {
                        }
                        if (r83 != 0) {
                        }
                        if (r03 != 0) {
                        }
                        if (outputStream2 != null) {
                        }
                        if (httpURLConnection2 != null) {
                        }
                        return stackTraceString32;
                    } catch (IOException e8) {
                        e = e8;
                        inputStream4 = null;
                        outputStream4 = outputStream9;
                        inputStream7 = inputStream4;
                        outputStream7 = outputStream4;
                        inputStream10 = inputStream4;
                        r02 = inputStream7;
                        httpURLConnection = httpURLConnection3;
                        outputStream = outputStream7;
                        inputStream = inputStream10;
                        r82 = inputStream7;
                        String stackTraceString222 = Log.getStackTraceString(e);
                        if (inputStream != null) {
                        }
                        if (r82 != 0) {
                        }
                        if (r02 != 0) {
                        }
                        if (outputStream != null) {
                        }
                        if (httpURLConnection != null) {
                        }
                        return stackTraceString222;
                    } catch (Throwable th9) {
                        th = th9;
                        inputStream3 = null;
                        outputStream3 = outputStream9;
                        inputStream6 = inputStream3;
                        outputStream6 = outputStream3;
                        inputStream9 = inputStream3;
                        r0 = inputStream6;
                        r1 = httpURLConnection3;
                        r6 = outputStream6;
                        r7 = inputStream9;
                        r8 = inputStream6;
                        if (r7 != 0) {
                        }
                        if (r8 != 0) {
                        }
                        if (r0 != 0) {
                        }
                        if (r6 != 0) {
                        }
                        if (r1 != 0) {
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException e9) {
                    e = e9;
                    outputStream5 = null;
                    inputStream5 = null;
                } catch (IOException e10) {
                    e = e10;
                    outputStream4 = null;
                    inputStream4 = null;
                } catch (Throwable th10) {
                    th = th10;
                    outputStream3 = null;
                    inputStream3 = null;
                }
            } catch (Throwable th11) {
                th = th11;
                r0 = url;
                r1 = strBuildPopRequestParamas;
                r6 = oo00oo;
                r7 = i;
                r8 = i2;
            }
        } catch (SocketTimeoutException e11) {
            e = e11;
            outputStream2 = null;
            inputStream2 = null;
            r83 = 0;
            r03 = 0;
            httpURLConnection2 = null;
        } catch (IOException e12) {
            e = e12;
            outputStream = null;
            inputStream = null;
            r82 = 0;
            r02 = 0;
            httpURLConnection = null;
        } catch (Throwable th12) {
            th = th12;
            r6 = 0;
            r7 = 0;
            r8 = 0;
            r0 = 0;
            r1 = 0;
        }
    }

    public static String O000000o(String str) {
        try {
            try {
                return new URL(str).getHost();
            } catch (MalformedURLException e) {
                e.printStackTrace();
                return null;
            }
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0162 A[Catch: all -> 0x0154, TryCatch #13 {all -> 0x0154, blocks: (B:93:0x0150, B:97:0x0158, B:99:0x015d, B:101:0x0162, B:103:0x0167), top: B:134:0x0150, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0167 A[Catch: all -> 0x0154, TRY_LEAVE, TryCatch #13 {all -> 0x0154, blocks: (B:93:0x0150, B:97:0x0158, B:99:0x015d, B:101:0x0162, B:103:0x0167), top: B:134:0x0150, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0179 A[Catch: all -> 0x0175, TryCatch #16 {all -> 0x0175, blocks: (B:108:0x0171, B:112:0x0179, B:114:0x017e, B:116:0x0183, B:118:0x0188), top: B:136:0x0171, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017e A[Catch: all -> 0x0175, TryCatch #16 {all -> 0x0175, blocks: (B:108:0x0171, B:112:0x0179, B:114:0x017e, B:116:0x0183, B:118:0x0188), top: B:136:0x0171, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0183 A[Catch: all -> 0x0175, TryCatch #16 {all -> 0x0175, blocks: (B:108:0x0171, B:112:0x0179, B:114:0x017e, B:116:0x0183, B:118:0x0188), top: B:136:0x0171, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0188 A[Catch: all -> 0x0175, TRY_LEAVE, TryCatch #16 {all -> 0x0175, blocks: (B:108:0x0171, B:112:0x0179, B:114:0x017e, B:116:0x0183, B:118:0x0188), top: B:136:0x0171, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131 A[Catch: all -> 0x012d, TryCatch #8 {all -> 0x012d, blocks: (B:75:0x0129, B:79:0x0131, B:81:0x0136, B:83:0x013b, B:85:0x0140), top: B:130:0x0129, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0136 A[Catch: all -> 0x012d, TryCatch #8 {all -> 0x012d, blocks: (B:75:0x0129, B:79:0x0131, B:81:0x0136, B:83:0x013b, B:85:0x0140), top: B:130:0x0129, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013b A[Catch: all -> 0x012d, TryCatch #8 {all -> 0x012d, blocks: (B:75:0x0129, B:79:0x0131, B:81:0x0136, B:83:0x013b, B:85:0x0140), top: B:130:0x0129, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0140 A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #8 {all -> 0x012d, blocks: (B:75:0x0129, B:79:0x0131, B:81:0x0136, B:83:0x013b, B:85:0x0140), top: B:130:0x0129, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0158 A[Catch: all -> 0x0154, TryCatch #13 {all -> 0x0154, blocks: (B:93:0x0150, B:97:0x0158, B:99:0x015d, B:101:0x0162, B:103:0x0167), top: B:134:0x0150, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015d A[Catch: all -> 0x0154, TryCatch #13 {all -> 0x0154, blocks: (B:93:0x0150, B:97:0x0158, B:99:0x015d, B:101:0x0162, B:103:0x0167), top: B:134:0x0150, outer: #15 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String O000000o(String str, String str2, int i, int i2) throws IOException {
        ?? r2;
        URL url;
        byte[] bytes;
        InputStream inputStream;
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        InputStream inputStream2;
        HttpsURLConnection httpsURLConnection2;
        OutputStream outputStream2;
        ?? r22;
        ?? r23;
        ?? r0;
        ?? r02;
        HttpsURLConnection httpsURLConnection3;
        BufferedReader bufferedReader;
        HttpsURLConnection httpsURLConnection4;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader2;
        HttpsURLConnection httpsURLConnection5;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader3;
        HttpsURLConnection httpsURLConnection6;
        BufferedReader bufferedReader4;
        InputStream inputStream3;
        BufferedReader bufferedReader5;
        BufferedReader bufferedReader6;
        ?? r03 = SymbolExpUtil.CHARSET_UTF8;
        try {
            try {
                url = new URL(str);
                com.mobile.auth.gatewayauth.utils.O0000Oo.O000000o("callApiByInternet:" + ((String) str2));
                bytes = str2.getBytes(SymbolExpUtil.CHARSET_UTF8);
                try {
                    httpsURLConnection3 = (HttpsURLConnection) url.openConnection();
                } catch (SocketTimeoutException e) {
                    e = e;
                    inputStream2 = null;
                    httpsURLConnection2 = null;
                    outputStream2 = null;
                } catch (IOException e2) {
                    e = e2;
                    inputStream = null;
                    httpsURLConnection = null;
                    outputStream = null;
                } catch (Throwable th) {
                    th = th;
                    str2 = 0;
                    i = 0;
                    i2 = 0;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                ExceptionProcessor.processException(th3);
                return null;
            } catch (Throwable th4) {
                ExceptionProcessor.processException(th4);
                return null;
            }
        }
        try {
            httpsURLConnection3.setDoOutput(true);
            httpsURLConnection3.setDoInput(true);
            httpsURLConnection3.setUseCaches(false);
            httpsURLConnection3.setRequestMethod("POST");
            httpsURLConnection3.setConnectTimeout(i);
            httpsURLConnection3.setReadTimeout(i2);
            httpsURLConnection3.setRequestProperty("Host", url.getHost());
            httpsURLConnection3.setRequestProperty("Content-Type", FastJsonJsonView.DEFAULT_CONTENT_TYPE);
            httpsURLConnection3.connect();
            OutputStream outputStream3 = httpsURLConnection3.getOutputStream();
            try {
                outputStream3.write(bytes);
                InputStream inputStream4 = httpsURLConnection3.getResponseCode() == 200 ? httpsURLConnection3.getInputStream() : httpsURLConnection3.getErrorStream();
                try {
                    InputStreamReader inputStreamReader3 = new InputStreamReader(inputStream4, SymbolExpUtil.CHARSET_UTF8);
                    try {
                        BufferedReader bufferedReader7 = new BufferedReader(inputStreamReader3);
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                String line = bufferedReader7.readLine();
                                if (line == null) {
                                    break;
                                }
                                stringBuffer.append(line);
                                ExceptionProcessor.processException(th3);
                                return null;
                            }
                            String str3 = new String(stringBuffer);
                            if (inputStream4 != null) {
                                try {
                                    inputStream4.close();
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                }
                            }
                            inputStreamReader3.close();
                            bufferedReader7.close();
                            outputStream3.close();
                            httpsURLConnection3.disconnect();
                            return str3;
                        } catch (SocketTimeoutException e3) {
                            httpsURLConnection6 = httpsURLConnection3;
                            inputStream2 = inputStream4;
                            e = e3;
                            bufferedReader6 = bufferedReader7;
                            inputStreamReader2 = inputStreamReader3;
                            bufferedReader3 = bufferedReader6;
                            outputStream2 = outputStream3;
                            httpsURLConnection2 = httpsURLConnection6;
                            r02 = inputStreamReader2;
                            r23 = bufferedReader3;
                            String stackTraceString = Log.getStackTraceString(e);
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Throwable th6) {
                                    th6.printStackTrace();
                                    return stackTraceString;
                                }
                            }
                            if (r02 != 0) {
                                r02.close();
                            }
                            if (r23 != 0) {
                                r23.close();
                            }
                            if (outputStream2 != null) {
                                outputStream2.close();
                            }
                            if (httpsURLConnection2 != null) {
                                httpsURLConnection2.disconnect();
                            }
                            return stackTraceString;
                        } catch (IOException e4) {
                            httpsURLConnection5 = httpsURLConnection3;
                            inputStream = inputStream4;
                            e = e4;
                            bufferedReader5 = bufferedReader7;
                            inputStreamReader = inputStreamReader3;
                            bufferedReader2 = bufferedReader5;
                            outputStream = outputStream3;
                            httpsURLConnection = httpsURLConnection5;
                            r0 = inputStreamReader;
                            r22 = bufferedReader2;
                            String stackTraceString2 = Log.getStackTraceString(e);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th7) {
                                    th7.printStackTrace();
                                    return stackTraceString2;
                                }
                            }
                            if (r0 != 0) {
                                r0.close();
                            }
                            if (r22 != 0) {
                                r22.close();
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (httpsURLConnection != null) {
                                httpsURLConnection.disconnect();
                            }
                            return stackTraceString2;
                        } catch (Throwable th8) {
                            httpsURLConnection4 = httpsURLConnection3;
                            inputStream3 = inputStream4;
                            th = th8;
                            bufferedReader4 = bufferedReader7;
                            r03 = inputStreamReader3;
                            bufferedReader = bufferedReader4;
                            str2 = inputStream3;
                            i2 = outputStream3;
                            i = httpsURLConnection4;
                            r2 = bufferedReader;
                            if (str2 != 0) {
                                try {
                                    str2.close();
                                } catch (Throwable th9) {
                                    th9.printStackTrace();
                                    throw th;
                                }
                            }
                            if (r03 != 0) {
                                r03.close();
                            }
                            if (r2 != 0) {
                                r2.close();
                            }
                            if (i2 != 0) {
                                i2.close();
                            }
                            if (i != 0) {
                                i.disconnect();
                            }
                            throw th;
                        }
                    } catch (SocketTimeoutException e5) {
                        bufferedReader6 = null;
                        httpsURLConnection6 = httpsURLConnection3;
                        inputStream2 = inputStream4;
                        e = e5;
                    } catch (IOException e6) {
                        bufferedReader5 = null;
                        httpsURLConnection5 = httpsURLConnection3;
                        inputStream = inputStream4;
                        e = e6;
                    } catch (Throwable th10) {
                        bufferedReader4 = null;
                        httpsURLConnection4 = httpsURLConnection3;
                        inputStream3 = inputStream4;
                        th = th10;
                    }
                } catch (SocketTimeoutException e7) {
                    inputStreamReader2 = null;
                    bufferedReader3 = null;
                    httpsURLConnection6 = httpsURLConnection3;
                    inputStream2 = inputStream4;
                    e = e7;
                } catch (IOException e8) {
                    inputStreamReader = null;
                    bufferedReader2 = null;
                    httpsURLConnection5 = httpsURLConnection3;
                    inputStream = inputStream4;
                    e = e8;
                } catch (Throwable th11) {
                    r03 = 0;
                    bufferedReader = null;
                    httpsURLConnection4 = httpsURLConnection3;
                    str2 = inputStream4;
                    th = th11;
                }
            } catch (SocketTimeoutException e9) {
                e = e9;
                outputStream2 = outputStream3;
                r02 = 0;
                r23 = 0;
                httpsURLConnection2 = httpsURLConnection3;
                inputStream2 = null;
            } catch (IOException e10) {
                e = e10;
                outputStream = outputStream3;
                r0 = 0;
                r22 = 0;
                httpsURLConnection = httpsURLConnection3;
                inputStream = null;
            } catch (Throwable th12) {
                th = th12;
                i2 = outputStream3;
                r03 = 0;
                r2 = 0;
                i = httpsURLConnection3;
                str2 = 0;
            }
        } catch (SocketTimeoutException e11) {
            e = e11;
            httpsURLConnection2 = httpsURLConnection3;
            inputStream2 = null;
            outputStream2 = null;
            OutputStream outputStream4 = outputStream2;
            r23 = outputStream4;
            r02 = outputStream4;
            String stackTraceString3 = Log.getStackTraceString(e);
            if (inputStream2 != null) {
            }
            if (r02 != 0) {
            }
            if (r23 != 0) {
            }
            if (outputStream2 != null) {
            }
            if (httpsURLConnection2 != null) {
            }
            return stackTraceString3;
        } catch (IOException e12) {
            e = e12;
            httpsURLConnection = httpsURLConnection3;
            inputStream = null;
            outputStream = null;
            OutputStream outputStream5 = outputStream;
            r22 = outputStream5;
            r0 = outputStream5;
            String stackTraceString22 = Log.getStackTraceString(e);
            if (inputStream != null) {
            }
            if (r0 != 0) {
            }
            if (r22 != 0) {
            }
            if (outputStream != null) {
            }
            if (httpsURLConnection != null) {
            }
            return stackTraceString22;
        } catch (Throwable th13) {
            th = th13;
            i = httpsURLConnection3;
            str2 = 0;
            i2 = 0;
            r03 = i2;
            r2 = r03;
            if (str2 != 0) {
            }
            if (r03 != 0) {
            }
            if (r2 != 0) {
            }
            if (i2 != 0) {
            }
            if (i != 0) {
            }
            throw th;
        }
    }

    private static HostnameVerifier O00000Oo(String str) {
        try {
            String strO000000o = O000000o(str);
            if (O000000o != null && !TextUtils.isEmpty(strO000000o) && O000000o.containsKey(strO000000o)) {
                return O000000o.get(strO000000o);
            }
            HostnameVerifier hostnameVerifier = new HostnameVerifier() { // from class: com.mobile.auth.OO000o0.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str2, SSLSession sSLSession) {
                    try {
                        return HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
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
            if (O000000o == null) {
                O000000o = new ConcurrentHashMap<>();
            }
            O000000o.put(strO000000o, hostnameVerifier);
            return hostnameVerifier;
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
