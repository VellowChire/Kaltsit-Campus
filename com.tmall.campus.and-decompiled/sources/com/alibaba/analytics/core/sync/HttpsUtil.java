package com.alibaba.analytics.core.sync;

import android.text.TextUtils;
import com.alibaba.analytics.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class HttpsUtil {

    public static class HttpsResponse {
        public int responseCode = -1;
        public byte[] data = null;

        /* JADX INFO: renamed from: rt */
        public long f4334rt = 0;
    }

    static {
        System.setProperty("http.keepAlive", "true");
    }

    public HttpsResponse sendGetRequest(String str) throws Throwable {
        DataInputStream dataInputStream;
        HttpsResponse httpsResponse = new HttpsResponse();
        if (TextUtils.isEmpty(str)) {
            return httpsResponse;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (httpURLConnection != null) {
                httpURLConnection.setDoOutput(false);
                httpURLConnection.setDoInput(true);
                try {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(60000);
                    httpURLConnection.setRequestProperty("Connection", "close");
                    httpURLConnection.setInstanceFollowRedirects(true);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        httpURLConnection.connect();
                        try {
                            httpsResponse.responseCode = httpURLConnection.getResponseCode();
                        } catch (IOException e) {
                            Logger.m1865d("HttpsUtil", e);
                        }
                        httpsResponse.f4334rt = System.currentTimeMillis() - jCurrentTimeMillis;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        DataInputStream dataInputStream2 = null;
                        try {
                            try {
                                dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                        }
                        try {
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i = dataInputStream.read(bArr, 0, 2048);
                                if (i == -1) {
                                    try {
                                        break;
                                    } catch (Exception e3) {
                                        Logger.m1865d("HttpsUtil", e3);
                                    }
                                } else {
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                            }
                            dataInputStream.close();
                            if (byteArrayOutputStream.size() > 0) {
                                httpsResponse.data = byteArrayOutputStream.toByteArray();
                            }
                        } catch (IOException e4) {
                            e = e4;
                            dataInputStream2 = dataInputStream;
                            Logger.m1867e("HttpsUtil", e, new Object[0]);
                            if (dataInputStream2 != null) {
                                try {
                                    dataInputStream2.close();
                                } catch (Exception e5) {
                                    Logger.m1865d("HttpsUtil", e5);
                                }
                            }
                            return httpsResponse;
                        } catch (Throwable th2) {
                            th = th2;
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                try {
                                    dataInputStream2.close();
                                } catch (Exception e6) {
                                    Logger.m1865d("HttpsUtil", e6);
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e7) {
                        Logger.m1867e("HttpsUtil", e7, new Object[0]);
                        httpsResponse.f4334rt = System.currentTimeMillis() - jCurrentTimeMillis;
                        return httpsResponse;
                    }
                } catch (ProtocolException e8) {
                    Logger.m1867e("HttpsUtil", e8, new Object[0]);
                }
            }
            return httpsResponse;
        } catch (MalformedURLException e9) {
            Logger.m1867e("HttpsUtil", e9, new Object[0]);
            return httpsResponse;
        } catch (IOException e10) {
            Logger.m1867e("HttpsUtil", e10, new Object[0]);
            return httpsResponse;
        }
    }
}
