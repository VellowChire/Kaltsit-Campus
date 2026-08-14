package com.alibaba.motu.tbrest.request;

import android.text.TextUtils;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.sign.RestBaseRequestAuthentication;
import com.alibaba.motu.tbrest.utils.LogUtil;
import com.alibaba.motu.tbrest.utils.MD5Utils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes2.dex */
public class UrlWrapper {
    public static int mErrorCode;
    public static RestSslSocketFactory mRestSslSocketFactory;

    static {
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019d  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BizResponse sendRequest(String str, String str2, byte[] bArr) throws Throwable {
        Throwable th;
        DataOutputStream dataOutputStream;
        Exception e;
        SSLHandshakeException e2;
        DataInputStream dataInputStream;
        Throwable th2;
        IOException e3;
        StringBuilder sb = new StringBuilder();
        sb.append("sendRequest use adashx, bytes length : ");
        sb.append(bArr == null ? "0" : Integer.valueOf(bArr.length));
        LogUtil.m1944d(sb.toString());
        BizResponse bizResponse = new BizResponse();
        try {
            URL url = SendService.getInstance().openHttp.booleanValue() ? new URL(str2) : new URL(str2);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                if (mRestSslSocketFactory == null && !TextUtils.isEmpty(url.getHost())) {
                    mRestSslSocketFactory = new RestSslSocketFactory(url.getHost());
                }
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(mRestSslSocketFactory);
            }
            if (httpURLConnection != null) {
                ?? r1 = 1;
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                if (!TextUtils.isEmpty(str)) {
                    httpURLConnection.setRequestProperty("x-k", str);
                }
                try {
                    String str3 = SendService.getInstance().appSecret;
                    if (str3 == null || str3.length() <= 0) {
                        String sign = new RestBaseRequestAuthentication(str, "", false).getSign(MD5Utils.getMd5Hex(bArr));
                        String str4 = "signValue:" + sign;
                        LogUtil.m1944d(str4);
                        httpURLConnection.setRequestProperty("x-s", sign);
                        httpURLConnection.setRequestProperty(HttpHeaderConstant.X_T, "3");
                        r1 = str4;
                    } else {
                        String sign2 = new RestBaseRequestAuthentication(str, str3, true).getSign(MD5Utils.getMd5Hex(bArr));
                        String str5 = "signValue:" + sign2;
                        LogUtil.m1944d(str5);
                        httpURLConnection.setRequestProperty("x-s", sign2);
                        httpURLConnection.setRequestProperty(HttpHeaderConstant.X_T, "3");
                        r1 = str5;
                    }
                } catch (Throwable th3) {
                    LogUtil.m1945e(th3.toString());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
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
                            } catch (SSLHandshakeException e4) {
                                e2 = e4;
                                LogUtil.m1945e(e2.toString());
                                bizResponse.f4414rt = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (dataOutputStream != null) {
                                    try {
                                        dataOutputStream.close();
                                    } catch (IOException e5) {
                                        LogUtil.m1945e(e5.toString());
                                    }
                                }
                                return bizResponse;
                            } catch (Exception e6) {
                                e = e6;
                                LogUtil.m1945e(e.toString());
                                bizResponse.f4414rt = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (dataOutputStream != null) {
                                    try {
                                        dataOutputStream.close();
                                    } catch (IOException e7) {
                                        LogUtil.m1945e(e7.toString());
                                    }
                                }
                                return bizResponse;
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (IOException e8) {
                                LogUtil.m1945e(e8.toString());
                            }
                        }
                        bizResponse.f4414rt = System.currentTimeMillis() - jCurrentTimeMillis;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                                try {
                                    try {
                                        byte[] bArr2 = new byte[2048];
                                        while (true) {
                                            int i = dataInputStream.read(bArr2, 0, 2048);
                                            if (i == -1) {
                                                break;
                                            }
                                            byteArrayOutputStream.write(bArr2, 0, i);
                                        }
                                        dataInputStream.close();
                                    } catch (IOException e9) {
                                        e3 = e9;
                                        LogUtil.m1945e(e3.toString());
                                        if (dataInputStream != null) {
                                            dataInputStream.close();
                                        }
                                        if (byteArrayOutputStream.size() > 0) {
                                        }
                                        return bizResponse;
                                    }
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    if (dataInputStream != null) {
                                        try {
                                            dataInputStream.close();
                                        } catch (Exception e10) {
                                            LogUtil.m1945e(e10.toString());
                                        }
                                    }
                                    throw th2;
                                }
                            } catch (Exception e11) {
                                LogUtil.m1945e(e11.toString());
                            }
                        } catch (IOException e12) {
                            dataInputStream = null;
                            e3 = e12;
                        } catch (Throwable th5) {
                            dataInputStream = null;
                            th2 = th5;
                            if (dataInputStream != null) {
                            }
                            throw th2;
                        }
                        if (byteArrayOutputStream.size() > 0) {
                            int result = BizRequest.parseResult(byteArrayOutputStream.toByteArray());
                            mErrorCode = result;
                            bizResponse.errCode = result;
                            bizResponse.data = BizRequest.mResponseAdditionalData;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        if (r1 != 0) {
                            try {
                                r1.close();
                            } catch (IOException e13) {
                                LogUtil.m1945e(e13.toString());
                            }
                        }
                        throw th;
                    }
                } catch (SSLHandshakeException e14) {
                    dataOutputStream = null;
                    e2 = e14;
                } catch (Exception e15) {
                    dataOutputStream = null;
                    e = e15;
                } catch (Throwable th7) {
                    r1 = 0;
                    th = th7;
                    if (r1 != 0) {
                    }
                    throw th;
                }
            }
        } catch (MalformedURLException | ProtocolException | IOException unused) {
        }
        return bizResponse;
    }

    public static BizResponse sendRequest(String str, byte[] bArr) {
        String str2;
        String str3 = SendService.getInstance().appKey;
        if (SendService.getInstance().openHttp.booleanValue()) {
            str2 = "http://" + str + "/upload";
        } else {
            str2 = "https://" + str + "/upload";
        }
        return sendRequest(str3, str2, bArr);
    }
}
