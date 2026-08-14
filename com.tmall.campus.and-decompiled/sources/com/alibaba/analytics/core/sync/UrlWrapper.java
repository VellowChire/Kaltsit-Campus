package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.XmoduleConfigListener;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.MD5Utils;
import com.p1580ut.mini.core.sign.IUTRequestAuthentication;
import com.p1580ut.mini.core.sign.UTBaseRequestAuthentication;
import com.p1580ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.p1580ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLHandshakeException;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes2.dex */
public class UrlWrapper {
    public static int mErrorCode;

    static {
        System.setProperty("http.keepAlive", "true");
        mErrorCode = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.InputStream] */
    public static BizResponse sendRequest(byte[] bArr) {
        DataOutputStream dataOutputStream;
        DataInputStream dataInputStream;
        int i;
        HashMap<String, String> securityFactorsImpl;
        ?? size = "";
        Logger.m1863d();
        BizResponse bizResponse = new BizResponse();
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(HttpsHostPortMgr.getInstance().getHttpsUrl()).openConnection();
            if (httpURLConnection != null) {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                try {
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(60000);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    httpURLConnection.setRequestProperty("Charset", "UTF-8");
                    String appkey = Variables.getInstance().getAppkey();
                    if (!TextUtils.isEmpty(appkey)) {
                        httpURLConnection.setRequestProperty("x-k", appkey);
                    }
                    try {
                        IUTRequestAuthentication requestAuthenticationInstance = Variables.getInstance().getRequestAuthenticationInstance();
                        if (requestAuthenticationInstance != null) {
                            String sign = requestAuthenticationInstance.getSign(MD5Utils.getMd5Hex(bArr));
                            Logger.m1865d("", "signValue", sign);
                            httpURLConnection.setRequestProperty("x-s", sign);
                            if (requestAuthenticationInstance instanceof UTBaseRequestAuthentication) {
                                if (((UTBaseRequestAuthentication) requestAuthenticationInstance).isEncode()) {
                                    httpURLConnection.setRequestProperty(HttpHeaderConstant.X_T, "2");
                                    Logger.m1865d("", HttpHeaderConstant.X_T, 2);
                                } else {
                                    httpURLConnection.setRequestProperty(HttpHeaderConstant.X_T, "3");
                                    Logger.m1865d("", HttpHeaderConstant.X_T, 3);
                                }
                            } else if ((requestAuthenticationInstance instanceof UTSecuritySDKRequestAuthentication) || (requestAuthenticationInstance instanceof UTSecurityThridRequestAuthentication)) {
                                httpURLConnection.setRequestProperty(HttpHeaderConstant.X_T, "1");
                                Logger.m1865d("", HttpHeaderConstant.X_T, 1);
                            }
                        }
                    } catch (Throwable th) {
                        Logger.m1867e("", th, new Object[0]);
                    }
                    if (XmoduleConfigListener.isEnable() && (securityFactorsImpl = UnifiedSecuritySDK2.getInstance().getSecurityFactorsImpl()) != null && !securityFactorsImpl.isEmpty()) {
                        for (Map.Entry<String, String> entry : securityFactorsImpl.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (value == null || value.isEmpty()) {
                                value = "";
                            }
                            httpURLConnection.setRequestProperty(key, value);
                        }
                    }
                    if (Logger.isDebug()) {
                        Logger.m1865d("UrlWrapper", httpURLConnection.getRequestProperties());
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    DataOutputStream dataOutputStream2 = null;
                    DataInputStream dataInputStream2 = null;
                    ?? r6 = 0;
                    DataOutputStream dataOutputStream3 = null;
                    DataOutputStream dataOutputStream4 = null;
                    try {
                        try {
                            httpURLConnection.connect();
                            if (bArr == null || bArr.length <= 0) {
                                dataOutputStream = null;
                            } else {
                                dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    dataOutputStream.write(bArr);
                                    dataOutputStream.flush();
                                } catch (SSLHandshakeException e) {
                                    e = e;
                                    dataOutputStream4 = dataOutputStream;
                                    Logger.m1865d("", e);
                                    bizResponse.f4333rt = System.currentTimeMillis() - jCurrentTimeMillis;
                                    if (dataOutputStream4 != null) {
                                        try {
                                            dataOutputStream4.close();
                                        } catch (IOException e2) {
                                            Logger.m1865d("", e2);
                                        }
                                    }
                                    return bizResponse;
                                } catch (Exception e3) {
                                    e = e3;
                                    dataOutputStream2 = dataOutputStream;
                                    Logger.m1865d("", e);
                                    bizResponse.f4333rt = System.currentTimeMillis() - jCurrentTimeMillis;
                                    if (dataOutputStream2 != null) {
                                        try {
                                            dataOutputStream2.close();
                                        } catch (IOException e4) {
                                            Logger.m1865d("", e4);
                                        }
                                    }
                                    return bizResponse;
                                } catch (Throwable th2) {
                                    th = th2;
                                    dataOutputStream3 = dataOutputStream;
                                    if (dataOutputStream3 != null) {
                                        try {
                                            dataOutputStream3.close();
                                        } catch (IOException e5) {
                                            Logger.m1865d("", e5);
                                        }
                                    }
                                    throw th;
                                }
                            }
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e6) {
                                    Logger.m1865d("", e6);
                                }
                            }
                            bizResponse.f4333rt = System.currentTimeMillis() - jCurrentTimeMillis;
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                try {
                                    dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (IOException e7) {
                                e = e7;
                            }
                            try {
                                byte[] bArr2 = new byte[2048];
                                while (true) {
                                    i = dataInputStream.read(bArr2, 0, 2048);
                                    if (i != -1) {
                                        byteArrayOutputStream.write(bArr2, 0, i);
                                    } else {
                                        try {
                                            break;
                                        } catch (Exception e8) {
                                            Logger.m1865d("", e8);
                                            r6 = i;
                                        }
                                    }
                                }
                                dataInputStream.close();
                                r6 = i;
                            } catch (IOException e9) {
                                e = e9;
                                dataInputStream2 = dataInputStream;
                                Logger.m1865d("", e);
                                r6 = dataInputStream2;
                                if (dataInputStream2 != null) {
                                    try {
                                        dataInputStream2.close();
                                        r6 = dataInputStream2;
                                    } catch (Exception e10) {
                                        Logger.m1865d("", e10);
                                        r6 = dataInputStream2;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                r6 = dataInputStream;
                                if (r6 != 0) {
                                    try {
                                        r6.close();
                                    } catch (Exception e11) {
                                        Logger.m1865d((String) size, e11);
                                    }
                                }
                                throw th;
                            }
                            size = byteArrayOutputStream.size();
                            if (size > 0) {
                                int result = BizRequest.parseResult(byteArrayOutputStream.toByteArray());
                                mErrorCode = result;
                                bizResponse.errCode = result;
                                bizResponse.data = BizRequest.mResponseAdditionalData;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (SSLHandshakeException e12) {
                        e = e12;
                    } catch (Exception e13) {
                        e = e13;
                    }
                } catch (ProtocolException e14) {
                    Logger.m1867e("", e14, new Object[0]);
                }
            }
            return bizResponse;
        } catch (MalformedURLException e15) {
            Logger.m1867e("", e15, new Object[0]);
            return bizResponse;
        } catch (IOException e16) {
            Logger.m1867e("", e16, new Object[0]);
            return bizResponse;
        }
    }
}
