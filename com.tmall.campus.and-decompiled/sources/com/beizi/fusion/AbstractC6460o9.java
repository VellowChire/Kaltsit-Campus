package com.beizi.fusion;

import android.content.Context;
import android.os.Debug;
import android.text.TextUtils;
import com.anythink.core.p215e.C5273l;
import com.beizi.fusion.model.DevInfo;
import com.beizi.fusion.model.EnvInfo;
import com.beizi.fusion.model.RequestInfo;
import com.huawei.hms.adapter.internal.CommonCode;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import mtopsdk.network.util.Constants;
import org.json.HTTP;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.o9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6460o9 {

    /* JADX INFO: renamed from: a */
    private static String f25561a = "HttpUtil";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c8 A[Catch: IOException -> 0x00c4, DONT_GENERATE, TryCatch #9 {IOException -> 0x00c4, blocks: (B:47:0x00c0, B:51:0x00c8, B:53:0x00cd), top: B:91:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd A[Catch: IOException -> 0x00c4, DONT_GENERATE, TRY_LEAVE, TryCatch #9 {IOException -> 0x00c4, blocks: (B:47:0x00c0, B:51:0x00c8, B:53:0x00cd), top: B:91:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m23493a(String e, String str) {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        HttpURLConnection httpURLConnection2;
        InputStream inputStream2;
        BufferedReader bufferedReader;
        Throwable th;
        Exception e2;
        HttpURLConnection httpURLConnection3;
        int responseCode;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                httpURLConnection3 = (HttpURLConnection) new URL(e).openConnection();
                try {
                    httpURLConnection3.setRequestMethod("GET");
                    httpURLConnection3.setConnectTimeout(10000);
                    httpURLConnection3.setReadTimeout(5000);
                    httpURLConnection3.setUseCaches(false);
                    if (!TextUtils.isEmpty(str)) {
                        httpURLConnection3.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, str);
                    }
                    httpURLConnection3.setChunkedStreamingMode(0);
                    httpURLConnection3.setRequestProperty("Connection", "close");
                    httpURLConnection3.setDoInput(true);
                    httpURLConnection3.connect();
                    responseCode = httpURLConnection3.getResponseCode();
                    AbstractC6396mh.m23008a(f25561a, "get code:" + responseCode);
                } catch (Exception e3) {
                    e = e3;
                    inputStream2 = null;
                    httpURLConnection2 = httpURLConnection3;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = null;
                    httpURLConnection = httpURLConnection3;
                }
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                if (str != 0) {
                    str.close();
                }
                if (e != 0) {
                    e.disconnect();
                }
            }
        } catch (Exception e5) {
            e = e5;
            httpURLConnection2 = null;
            inputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            inputStream = null;
        }
        if (responseCode != 200) {
            try {
                httpURLConnection3.disconnect();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            return null;
        }
        InputStream inputStream3 = httpURLConnection3.getInputStream();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream3));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuffer.append(line);
                } catch (Exception e7) {
                    e2 = e7;
                    e = httpURLConnection3;
                    str = inputStream3;
                } catch (Throwable th4) {
                    th = th4;
                    e = httpURLConnection3;
                    str = inputStream3;
                    th.printStackTrace();
                    return null;
                }
            }
            String string = stringBuffer.toString();
            try {
                bufferedReader.close();
                if (inputStream3 != null) {
                    inputStream3.close();
                }
                httpURLConnection3.disconnect();
                return string;
            } catch (IOException e8) {
                e8.printStackTrace();
                return string;
            }
        } catch (Exception e9) {
            inputStream2 = inputStream3;
            e = e9;
            httpURLConnection2 = httpURLConnection3;
            bufferedReader = null;
            InputStream inputStream4 = inputStream2;
            e2 = e;
            str = inputStream4;
            e = httpURLConnection2;
        } catch (Throwable th5) {
            inputStream = inputStream3;
            th = th5;
            httpURLConnection = httpURLConnection3;
            bufferedReader = null;
            InputStream inputStream5 = inputStream;
            th = th;
            str = inputStream5;
            e = httpURLConnection;
            th.printStackTrace();
            return null;
        }
        bufferedReader = null;
        InputStream inputStream42 = inputStream2;
        e2 = e;
        str = inputStream42;
        e = httpURLConnection2;
        e2.printStackTrace();
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e10) {
                e = e10;
                e.printStackTrace();
            }
        }
        if (str != 0) {
            str.close();
        }
        if (e != 0) {
            e.disconnect();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m23496b(Context context, String str) {
        try {
            RequestInfo requestInfo = RequestInfo.getInstance(context);
            if (!requestInfo.isInit) {
                requestInfo.init();
            }
            DevInfo devInfo = requestInfo.getDevInfo();
            EnvInfo envInfo = requestInfo.getEnvInfo();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", "5.5.0.3");
            jSONObject.put("srcType", 1);
            jSONObject.put("timeStamp", System.currentTimeMillis());
            jSONObject.put("appid", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sdkUID", devInfo.getSdkUID());
            jSONObject2.put("sdkUIDOrig", devInfo.getSdkUIDOrig());
            jSONObject2.put("os", devInfo.getOs());
            jSONObject2.put("platform", 2);
            jSONObject2.put("devType", Integer.valueOf(devInfo.getDevType()));
            jSONObject2.put("brand", devInfo.getBrand());
            jSONObject2.put("model", devInfo.getModel());
            jSONObject2.put(CommonCode.MapKey.HAS_RESOLUTION, devInfo.getResolution());
            jSONObject2.put("screenSize", devInfo.getScreenSize());
            jSONObject2.put("language", devInfo.getLanguage());
            jSONObject2.put("density", devInfo.getDensity());
            jSONObject2.put(ProtocolConst.KEY_ROOT, devInfo.getRoot());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("net", Integer.valueOf(envInfo.getNet()));
            jSONObject3.put("isp", Integer.valueOf(envInfo.getIsp()));
            jSONObject.putOpt("devInfo", jSONObject2);
            jSONObject.putOpt("envInfo", jSONObject3);
            String strM22200b = AbstractC6297j2.m22200b(AbstractC6606tg.m24640b(), jSONObject.toString());
            if (TextUtils.isEmpty(strM22200b)) {
                return null;
            }
            return strM22200b.getBytes();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b8, code lost:
    
        if (r1 != null) goto L117;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x010d A[EXC_TOP_SPLITTER, PHI: r1 r2 r3 r7 r8
  0x010d: PHI (r1v11 java.io.OutputStream) = (r1v9 java.io.OutputStream), (r1v12 java.io.OutputStream), (r1v28 java.io.OutputStream) binds: [B:73:0x00e5, B:90:0x010b, B:54:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r2v9 ??) = (r2v7 ??), (r2v10 ??), (r2v15 ??) binds: [B:73:0x00e5, B:90:0x010b, B:54:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r3v5 java.io.BufferedReader) = (r3v3 java.io.BufferedReader), (r3v6 java.io.BufferedReader) binds: [B:73:0x00e5, B:90:0x010b] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r7v14 'e' ??) = (r7v12 'e' ??), (r7v18 'e' ??), (r7v20 'e' ??) binds: [B:73:0x00e5, B:90:0x010b, B:54:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r8v12 ??) = (r8v10 ??), (r8v13 ??), (r8v18 ??) binds: [B:73:0x00e5, B:90:0x010b, B:54:0x00b8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v18, types: [int] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m23494a(String e, byte[] bArr) {
        ?? r7;
        OutputStream outputStream;
        ?? r72;
        OutputStream outputStream2;
        OutputStream outputStream3;
        OutputStream outputStream4;
        ?? r73;
        Object obj;
        Throwable th;
        BufferedReader bufferedReader;
        OutputStream outputStream5;
        ?? r2;
        ?? r74;
        Object obj2;
        Exception e2;
        ?? r75;
        ?? r76;
        InputStreamReader inputStreamReader;
        try {
            try {
                e = (HttpURLConnection) new URL(e).openConnection();
                try {
                    e.setRequestMethod("POST");
                    e.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(bArr.length));
                    e.setRequestProperty("Content-Type", "application/json");
                    e.setConnectTimeout(20000);
                    e.setReadTimeout(20000);
                    e.setDoOutput(true);
                    e.setDoInput(true);
                    e.connect();
                    if (bArr.length > 0) {
                        outputStream5 = e.getOutputStream();
                        try {
                            outputStream5.write((byte[]) bArr);
                            outputStream5 = outputStream5;
                        } catch (Exception e3) {
                            e = e3;
                            outputStream4 = outputStream5;
                            obj2 = null;
                            r74 = e;
                            e2 = e;
                            bufferedReader = null;
                            bArr = obj2;
                            outputStream5 = outputStream4;
                            r2 = 0;
                            r76 = r74;
                            e2.printStackTrace();
                            e = r76;
                            if (bArr != 0) {
                            }
                            if (outputStream5 != null) {
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream3 = outputStream5;
                            obj = null;
                            r73 = e;
                            th = th;
                            bufferedReader = null;
                            bArr = obj;
                            outputStream5 = outputStream3;
                            r2 = 0;
                            r75 = r73;
                            th.printStackTrace();
                            e = r75;
                            if (bArr != 0) {
                            }
                            if (outputStream5 != null) {
                            }
                            return null;
                        }
                    } else {
                        outputStream5 = null;
                    }
                    bArr = e.getResponseCode();
                    r2 = 200;
                    if (bArr == 200) {
                        InputStream inputStream = e.getInputStream();
                        try {
                            inputStreamReader = new InputStreamReader(inputStream);
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                            } catch (Exception e4) {
                                e2 = e4;
                                bufferedReader = null;
                                outputStream5 = outputStream5;
                                r2 = inputStreamReader;
                                r76 = e;
                                bArr = inputStream;
                            } catch (Throwable th3) {
                                th = th3;
                                bufferedReader = null;
                                outputStream5 = outputStream5;
                                r2 = inputStreamReader;
                                r75 = e;
                                bArr = inputStream;
                            }
                        } catch (Exception e5) {
                            OutputStream outputStream6 = outputStream5;
                            obj2 = inputStream;
                            e = e5;
                            outputStream4 = outputStream6;
                            r74 = e;
                            e2 = e;
                            bufferedReader = null;
                            bArr = obj2;
                            outputStream5 = outputStream4;
                            r2 = 0;
                            r76 = r74;
                            e2.printStackTrace();
                            e = r76;
                            if (bArr != 0) {
                            }
                            if (outputStream5 != null) {
                            }
                            return null;
                        } catch (Throwable th4) {
                            OutputStream outputStream7 = outputStream5;
                            obj = inputStream;
                            th = th4;
                            outputStream3 = outputStream7;
                            r73 = e;
                            th = th;
                            bufferedReader = null;
                            bArr = obj;
                            outputStream5 = outputStream3;
                            r2 = 0;
                            r75 = r73;
                            th.printStackTrace();
                            e = r75;
                            if (bArr != 0) {
                            }
                            if (outputStream5 != null) {
                            }
                            return null;
                        }
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                stringBuffer.append(line);
                            }
                            String string = stringBuffer.toString();
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    inputStreamReader.close();
                                    bufferedReader.close();
                                    e.disconnect();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            if (outputStream5 != null) {
                                try {
                                    outputStream5.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                            }
                            return string;
                        } catch (Exception e8) {
                            e2 = e8;
                            outputStream5 = outputStream5;
                            r2 = inputStreamReader;
                            r76 = e;
                            bArr = inputStream;
                            e2.printStackTrace();
                            e = r76;
                            if (bArr != 0) {
                            }
                            if (outputStream5 != null) {
                            }
                            return null;
                        } catch (Throwable th5) {
                            th = th5;
                            outputStream5 = outputStream5;
                            r2 = inputStreamReader;
                            r75 = e;
                            bArr = inputStream;
                            th.printStackTrace();
                            e = r75;
                            if (bArr != 0) {
                            }
                            if (outputStream5 != null) {
                            }
                            return null;
                        }
                    }
                } catch (Exception e9) {
                    e = e9;
                    outputStream2 = null;
                    r72 = e;
                    outputStream4 = outputStream2;
                    obj2 = outputStream2;
                    r74 = r72;
                    e2 = e;
                    bufferedReader = null;
                    bArr = obj2;
                    outputStream5 = outputStream4;
                    r2 = 0;
                    r76 = r74;
                    e2.printStackTrace();
                    e = r76;
                    if (bArr != 0) {
                        try {
                            bArr.close();
                            if (r2 != 0) {
                                r2.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            r76.disconnect();
                            e = r76;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            e = e10;
                        }
                    }
                    if (outputStream5 != null) {
                        try {
                            outputStream5.close();
                        } catch (IOException e11) {
                            e = e11;
                            e.printStackTrace();
                        }
                    }
                    return null;
                } catch (Throwable th6) {
                    th = th6;
                    outputStream = null;
                    r7 = e;
                    outputStream3 = outputStream;
                    obj = outputStream;
                    r73 = r7;
                    th = th;
                    bufferedReader = null;
                    bArr = obj;
                    outputStream5 = outputStream3;
                    r2 = 0;
                    r75 = r73;
                    th.printStackTrace();
                    e = r75;
                    if (bArr != 0) {
                        try {
                            bArr.close();
                            if (r2 != 0) {
                                r2.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            r75.disconnect();
                            e = r75;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            e = e12;
                        }
                    }
                    if (outputStream5 != null) {
                    }
                    return null;
                }
            } catch (Throwable th7) {
                if (bArr != 0) {
                    try {
                        bArr.close();
                        if (r2 != 0) {
                            r2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        e.disconnect();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                if (outputStream5 != null) {
                    try {
                        outputStream5.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th7;
            }
        } catch (Exception e15) {
            e = e15;
            r72 = 0;
            outputStream2 = null;
        } catch (Throwable th8) {
            th = th8;
            r7 = 0;
            outputStream = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(15:14|143|15|149|16|145|17|(2:18|(1:20)(0))|36|133|37|(2:125|42)|(2:117|47)|(2:135|52)|56)(1:35)|141|36|133|37|(0)|(0)|(0)|56) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x011f, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0120, code lost:
    
        r2.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m23492a(String str, File file) {
        Throwable th;
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        DataOutputStream dataOutputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream2;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader2;
        FileInputStream fileInputStream;
        byte[] bArr;
        StringBuffer stringBuffer = new StringBuffer();
        DataOutputStream dataOutputStream2 = null;
        BufferedReader bufferedReader3 = null;
        InputStream inputStream3 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
            dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            try {
                dataOutputStream.writeBytes("--*****" + HTTP.CRLF);
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\";filename=\"" + file.getName() + "\"" + HTTP.CRLF);
                dataOutputStream.writeBytes(HTTP.CRLF);
                fileInputStream = new FileInputStream(file);
                bArr = new byte[1024];
            } catch (Exception e) {
                e = e;
                inputStream2 = null;
                inputStreamReader2 = null;
                bufferedReader2 = null;
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader = null;
                bufferedReader = null;
            }
        } catch (Exception e2) {
            e = e2;
            inputStream = null;
            inputStreamReader = null;
            bufferedReader = null;
            dataOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            inputStreamReader = null;
            bufferedReader = null;
            dataOutputStream = dataOutputStream2;
            bufferedReader3 = bufferedReader;
            if (dataOutputStream != null) {
            }
            if (bufferedReader3 != null) {
            }
            if (inputStreamReader != null) {
            }
            if (inputStream == null) {
            }
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                break;
            }
            dataOutputStream.write(bArr, 0, i);
            BufferedReader bufferedReader4 = bufferedReader2;
            e = e;
            inputStream = inputStream2;
            inputStreamReader = inputStreamReader2;
            bufferedReader = bufferedReader4;
            try {
                e.printStackTrace();
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
                dataOutputStream2 = dataOutputStream;
                dataOutputStream = dataOutputStream2;
                bufferedReader3 = bufferedReader;
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                }
                if (inputStream == null) {
                    try {
                        inputStream.close();
                        throw th;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                        throw th;
                    }
                }
                throw th;
            }
        }
        dataOutputStream.writeBytes(HTTP.CRLF);
        fileInputStream.close();
        dataOutputStream.writeBytes("--*****--" + HTTP.CRLF);
        dataOutputStream.flush();
        try {
            if (httpURLConnection.getResponseCode() == 200) {
                inputStream = httpURLConnection.getInputStream();
                try {
                    inputStreamReader = new InputStreamReader(inputStream);
                } catch (Exception e11) {
                    inputStreamReader2 = null;
                    bufferedReader2 = null;
                    inputStream2 = inputStream;
                    e = e11;
                } catch (Throwable th5) {
                    bufferedReader = null;
                    inputStream3 = inputStream;
                    th = th5;
                    inputStreamReader = null;
                    th = th;
                    inputStream = inputStream3;
                    bufferedReader3 = bufferedReader;
                    if (dataOutputStream != null) {
                    }
                    if (bufferedReader3 != null) {
                    }
                    if (inputStreamReader != null) {
                    }
                    if (inputStream == null) {
                    }
                }
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        stringBuffer = new StringBuffer();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                stringBuffer.append(line);
                                stringBuffer.append("\n");
                            }
                        }
                        String string = stringBuffer.toString();
                        dataOutputStream.close();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        return string;
                    } catch (Exception e15) {
                        e = e15;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader3 = bufferedReader;
                        if (dataOutputStream != null) {
                        }
                        if (bufferedReader3 != null) {
                        }
                        if (inputStreamReader != null) {
                        }
                        if (inputStream == null) {
                        }
                    }
                } catch (Exception e16) {
                    e = e16;
                    bufferedReader = null;
                } catch (Throwable th7) {
                    th = th7;
                    if (dataOutputStream != null) {
                    }
                    if (bufferedReader3 != null) {
                    }
                    if (inputStreamReader != null) {
                    }
                    if (inputStream == null) {
                    }
                }
            } else {
                inputStream = null;
                inputStreamReader = null;
                bufferedReader = null;
            }
            String string2 = stringBuffer.toString();
            dataOutputStream.close();
            if (bufferedReader != null) {
            }
            if (inputStreamReader != null) {
            }
            if (inputStream != null) {
            }
            return string2;
        } catch (Exception e17) {
            InputStreamReader inputStreamReader3 = inputStreamReader;
            inputStream2 = inputStream;
            e = e17;
            bufferedReader2 = bufferedReader;
            inputStreamReader2 = inputStreamReader3;
        } catch (Throwable th8) {
            inputStream3 = inputStream;
            th = th8;
            th = th;
            inputStream = inputStream3;
            bufferedReader3 = bufferedReader;
            if (dataOutputStream != null) {
            }
            if (bufferedReader3 != null) {
            }
            if (inputStreamReader != null) {
            }
            if (inputStream == null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125 A[EXC_TOP_SPLITTER, PHI: r7
  0x0125: PHI (r7v7 java.io.OutputStream) = (r7v6 java.io.OutputStream), (r7v8 java.io.OutputStream), (r7v24 java.io.OutputStream) binds: [B:64:0x00e9, B:85:0x0123, B:52:0x00c2] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m23491a(Context context, String str, String str2, Boolean bool) {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        InputStream inputStream2;
        HttpURLConnection httpURLConnection2;
        OutputStream outputStream2;
        Throwable th;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        if (context != null && str != null && str2 != null) {
            byte[] bArrM23496b = bool.booleanValue() ? m23496b(context, str2) : m23495a(context, str2);
            if (bArrM23496b == null) {
                return null;
            }
            try {
                httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(bArrM23496b.length));
                    httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setReadTimeout(5000);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.connect();
                    if (bArrM23496b.length > 0) {
                        outputStream2 = httpURLConnection2.getOutputStream();
                        try {
                            outputStream2.write(bArrM23496b);
                        } catch (Exception unused) {
                            inputStream2 = null;
                            inputStreamReader = null;
                            bufferedReader = null;
                            if (inputStream2 != null) {
                            }
                            if (outputStream2 != null) {
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = outputStream2;
                            httpURLConnection = httpURLConnection2;
                            inputStream = null;
                            th = th;
                            inputStream2 = inputStream;
                            httpURLConnection2 = httpURLConnection;
                            outputStream2 = outputStream;
                            inputStreamReader = null;
                            bufferedReader = null;
                            try {
                                th.printStackTrace();
                                if (inputStream2 != null) {
                                }
                                if (outputStream2 != null) {
                                }
                                return null;
                            } finally {
                            }
                        }
                    } else {
                        outputStream2 = null;
                    }
                } catch (Exception unused2) {
                    inputStream2 = null;
                    outputStream2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    inputStream = null;
                    outputStream = null;
                }
            } catch (Exception unused3) {
                inputStream2 = null;
                httpURLConnection2 = null;
                outputStream2 = null;
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                httpURLConnection = null;
                outputStream = null;
            }
            if (httpURLConnection2.getResponseCode() == 200) {
                inputStream2 = httpURLConnection2.getInputStream();
                try {
                    inputStreamReader = new InputStreamReader(inputStream2);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                        try {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                stringBuffer.append(line);
                            }
                            String string = stringBuffer.toString();
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                    inputStreamReader.close();
                                    bufferedReader.close();
                                    httpURLConnection2.disconnect();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            if (outputStream2 != null) {
                                try {
                                    outputStream2.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            return string;
                        } catch (Exception unused4) {
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                    inputStreamReader.close();
                                    bufferedReader.close();
                                    httpURLConnection2.disconnect();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (outputStream2 != null) {
                            }
                            return null;
                        } catch (Throwable th5) {
                            th = th5;
                            th.printStackTrace();
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                    inputStreamReader.close();
                                    bufferedReader.close();
                                    httpURLConnection2.disconnect();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (outputStream2 != null) {
                            }
                            return null;
                        }
                    } catch (Exception unused5) {
                        bufferedReader = null;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = null;
                    }
                } catch (Exception unused6) {
                    inputStreamReader = null;
                    bufferedReader = null;
                    if (inputStream2 != null) {
                    }
                    if (outputStream2 != null) {
                    }
                    return null;
                } catch (Throwable th7) {
                    inputStream = inputStream2;
                    th = th7;
                    outputStream = outputStream2;
                    httpURLConnection = httpURLConnection2;
                    th = th;
                    inputStream2 = inputStream;
                    httpURLConnection2 = httpURLConnection;
                    outputStream2 = outputStream;
                    inputStreamReader = null;
                    bufferedReader = null;
                    th.printStackTrace();
                    if (inputStream2 != null) {
                    }
                    if (outputStream2 != null) {
                    }
                    return null;
                }
            } else if (outputStream2 != null) {
                try {
                    outputStream2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m23495a(Context context, String str) {
        try {
            RequestInfo requestInfo = RequestInfo.getInstance(context);
            if (!requestInfo.isInit) {
                requestInfo.init();
            }
            DevInfo devInfo = requestInfo.getDevInfo();
            EnvInfo envInfo = requestInfo.getEnvInfo();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", str);
            jSONObject.put("packageName", AbstractC6670vo.m25110d(context));
            jSONObject.put("installTime", String.valueOf(AbstractC6670vo.m25104b(context)));
            jSONObject.put(C5273l.a.f18687ac, String.valueOf(AbstractC6670vo.m25107c(context)));
            jSONObject.put("uploadTime", String.valueOf(System.currentTimeMillis()));
            jSONObject.put("appVersion", AbstractC6670vo.m25118l(context));
            jSONObject.put("sdkVersion", "5.5.0.3");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sdkUID", devInfo.getSdkUID());
            jSONObject2.put("sdkUIDOrig", devInfo.getSdkUIDOrig());
            if (!TextUtils.isEmpty(devInfo.getOaid())) {
                jSONObject2.put("oaid", devInfo.getOaid());
            } else if (!TextUtils.isEmpty(requestInfo.getCustomOaid())) {
                jSONObject2.put("oaid", requestInfo.getCustomOaid());
            }
            if (!TextUtils.isEmpty(devInfo.getHonorOaid())) {
                jSONObject2.put("honorOaid", devInfo.getHonorOaid());
            }
            jSONObject2.put("gaid", devInfo.getGaid());
            jSONObject2.put("os", devInfo.getOs());
            jSONObject2.put("platform", "2");
            jSONObject2.put("devType", devInfo.getDevType());
            jSONObject2.put("brand", devInfo.getBrand());
            jSONObject2.put("model", devInfo.getModel());
            jSONObject2.put(CommonCode.MapKey.HAS_RESOLUTION, devInfo.getResolution());
            jSONObject2.put("screenSize", devInfo.getScreenSize());
            jSONObject2.put("language", devInfo.getLanguage());
            jSONObject2.put("density", devInfo.getDensity());
            jSONObject2.put(ProtocolConst.KEY_ROOT, devInfo.getRoot());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("net", envInfo.getNet());
            jSONObject3.put("isp", envInfo.getIsp());
            jSONObject3.put("developerMode", AbstractC6670vo.m25120n(context));
            jSONObject3.put("isDebugApk", AbstractC6670vo.m25119m(context));
            jSONObject3.put("isDebugConnected", Debug.isDebuggerConnected());
            jSONObject3.put("isWifiProxy", AbstractC6670vo.m25122p(context));
            jSONObject3.put("isVpn", AbstractC6670vo.m25109c());
            jSONObject3.put("isSimulator", C6302j7.m22403h().m22404a(context));
            jSONObject.putOpt("devInfo", jSONObject2);
            jSONObject.putOpt("envInfo", jSONObject3);
            String strM21595a = AbstractC6242h2.m21595a(jSONObject.toString(), AbstractC6606tg.m24639a());
            if (TextUtils.isEmpty(strM21595a)) {
                return null;
            }
            return strM21595a.getBytes();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
