package com.octopus.p1218ad.p1232d.p1256b;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.octopus.ad.d.b.d */
/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17175d {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108 A[Catch: Exception -> 0x00d9, TRY_ENTER, TRY_LEAVE, TryCatch #16 {Exception -> 0x00d9, blocks: (B:78:0x0108, B:95:0x012c, B:57:0x00d5), top: B:130:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012c A[Catch: Exception -> 0x00d9, TRY_ENTER, TRY_LEAVE, TryCatch #16 {Exception -> 0x00d9, blocks: (B:78:0x0108, B:95:0x012c, B:57:0x00d5), top: B:130:0x0005 }] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.net.HttpURLConnection] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m74447a(String str, byte[] bArr) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        HttpURLConnection httpURLConnection2;
        ?? r6;
        HttpURLConnection httpURLConnection3;
        ?? r5;
        ?? r4;
        HttpURLConnection httpURLConnection4;
        HttpURLConnection httpURLConnection5;
        OutputStream outputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        OutputStream outputStream2;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader2;
        OutputStream outputStream3;
        BufferedReader bufferedReader3;
        BufferedReader bufferedReader4;
        try {
            try {
                try {
                    httpURLConnection5 = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        httpURLConnection5.setRequestMethod("POST");
                        httpURLConnection5.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(bArr.length));
                        httpURLConnection5.setRequestProperty("Content-Type", "application/json");
                        httpURLConnection5.setConnectTimeout(5000);
                        httpURLConnection5.setReadTimeout(5000);
                        httpURLConnection5.setDoOutput(true);
                        httpURLConnection5.setDoInput(true);
                        httpURLConnection5.connect();
                        if (bArr.length > 0) {
                            outputStream = httpURLConnection5.getOutputStream();
                            try {
                                outputStream.write(bArr);
                            } catch (Exception e) {
                                e = e;
                                r5 = 0;
                                r6 = 0;
                                r4 = outputStream;
                                inputStream = null;
                                httpURLConnection4 = httpURLConnection5;
                                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                                str = httpURLConnection4;
                                if (inputStream != null) {
                                }
                                if (r4 != 0) {
                                }
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                r5 = 0;
                                r6 = 0;
                                r4 = outputStream;
                                inputStream = null;
                                httpURLConnection3 = httpURLConnection5;
                                C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
                                str = httpURLConnection3;
                                if (inputStream != null) {
                                }
                                if (r4 != 0) {
                                }
                                return null;
                            }
                        } else {
                            outputStream = null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        inputStream = null;
                        httpURLConnection2 = httpURLConnection5;
                        InputStream inputStream2 = inputStream;
                        InputStream inputStream3 = inputStream2;
                        r6 = inputStream3;
                        r4 = inputStream2;
                        r5 = inputStream3;
                        httpURLConnection4 = httpURLConnection2;
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                        str = httpURLConnection4;
                        if (inputStream != null) {
                        }
                        if (r4 != 0) {
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                        httpURLConnection = httpURLConnection5;
                        InputStream inputStream4 = inputStream;
                        InputStream inputStream5 = inputStream4;
                        r6 = inputStream5;
                        r4 = inputStream4;
                        r5 = inputStream5;
                        httpURLConnection3 = httpURLConnection;
                        C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
                        str = httpURLConnection3;
                        if (inputStream != null) {
                        }
                        if (r4 != 0) {
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            if (r5 != 0) {
                                r5.close();
                            }
                            if (r6 != 0) {
                                r6.close();
                            }
                            str.disconnect();
                        } catch (Exception e3) {
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e3);
                        }
                    }
                    if (r4 != 0) {
                        try {
                            r4.close();
                        } catch (Exception e4) {
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e4);
                        }
                    }
                    throw th3;
                }
            } catch (Exception e5) {
                e = e5;
                httpURLConnection2 = null;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                inputStream = null;
            }
        } catch (Exception e6) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e6);
        }
        if (httpURLConnection5.getResponseCode() != 200) {
            if (outputStream != null) {
                outputStream.close();
            }
            return null;
        }
        InputStream inputStream6 = httpURLConnection5.getInputStream();
        try {
            InputStreamReader inputStreamReader3 = new InputStreamReader(inputStream6);
            try {
                BufferedReader bufferedReader5 = new BufferedReader(inputStreamReader3);
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader5.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    String string = sb.toString();
                    if (inputStream6 != null) {
                        try {
                            inputStream6.close();
                            inputStreamReader3.close();
                            bufferedReader5.close();
                            httpURLConnection5.disconnect();
                        } catch (Exception e7) {
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e7);
                        }
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Exception e8) {
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e8);
                        }
                    }
                    return string;
                } catch (Exception e9) {
                    outputStream3 = outputStream;
                    inputStream = inputStream6;
                    e = e9;
                    bufferedReader4 = bufferedReader5;
                    inputStreamReader2 = inputStreamReader3;
                    bufferedReader2 = bufferedReader4;
                    r4 = outputStream3;
                    r5 = inputStreamReader2;
                    r6 = bufferedReader2;
                    httpURLConnection4 = httpURLConnection5;
                    C17177f.m74450a("OctopusAd", "An Exception Caught", e);
                    str = httpURLConnection4;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            if (r5 != 0) {
                                r5.close();
                            }
                            if (r6 != 0) {
                                r6.close();
                            }
                            httpURLConnection4.disconnect();
                            str = httpURLConnection4;
                        } catch (Exception e10) {
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e10);
                            str = e10;
                        }
                    }
                    if (r4 != 0) {
                        r4.close();
                    }
                    return null;
                } catch (Throwable th5) {
                    outputStream2 = outputStream;
                    inputStream = inputStream6;
                    th = th5;
                    bufferedReader3 = bufferedReader5;
                    inputStreamReader = inputStreamReader3;
                    bufferedReader = bufferedReader3;
                    r4 = outputStream2;
                    r5 = inputStreamReader;
                    r6 = bufferedReader;
                    httpURLConnection3 = httpURLConnection5;
                    C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
                    str = httpURLConnection3;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                            if (r5 != 0) {
                                r5.close();
                            }
                            if (r6 != 0) {
                                r6.close();
                            }
                            httpURLConnection3.disconnect();
                            str = httpURLConnection3;
                        } catch (Exception e11) {
                            C17177f.m74450a("OctopusAd", "An Exception Caught", e11);
                            str = e11;
                        }
                    }
                    if (r4 != 0) {
                        r4.close();
                    }
                    return null;
                }
            } catch (Exception e12) {
                bufferedReader4 = null;
                outputStream3 = outputStream;
                inputStream = inputStream6;
                e = e12;
            } catch (Throwable th6) {
                bufferedReader3 = null;
                outputStream2 = outputStream;
                inputStream = inputStream6;
                th = th6;
            }
        } catch (Exception e13) {
            inputStreamReader2 = null;
            bufferedReader2 = null;
            outputStream3 = outputStream;
            inputStream = inputStream6;
            e = e13;
        } catch (Throwable th7) {
            inputStreamReader = null;
            bufferedReader = null;
            outputStream2 = outputStream;
            inputStream = inputStream6;
            th = th7;
        }
    }
}
