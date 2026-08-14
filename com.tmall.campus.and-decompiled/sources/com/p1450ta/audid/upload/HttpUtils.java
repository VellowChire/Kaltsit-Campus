package com.p1450ta.audid.upload;

import android.text.TextUtils;
import com.anythink.core.common.p120g.C4598c;
import com.p1450ta.audid.Variables;
import com.p1450ta.audid.utils.MD5Utils;
import com.p1450ta.audid.utils.UtdidLogger;
import com.p1450ta.utdid2.android.utils.Base64;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes6.dex */
public class HttpUtils {
    static {
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r9v5, types: [long] */
    public static HttpResponse sendRequest(String str, String str2, boolean z) throws Throwable {
        DataOutputStream dataOutputStream;
        Throwable th;
        ?? r6;
        DataInputStream dataInputStream;
        HttpResponse httpResponse = new HttpResponse();
        if (TextUtils.isEmpty(str)) {
            return httpResponse;
        }
        try {
            URL url = new URL(str);
            if (TextUtils.isEmpty(url.getHost())) {
                return httpResponse;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            if (httpURLConnection != null) {
                httpURLConnection.setDoInput(true);
                if (z) {
                    httpURLConnection.setDoOutput(true);
                    try {
                        httpURLConnection.setRequestMethod("POST");
                    } catch (ProtocolException e) {
                        UtdidLogger.m78450e("", e, new Object[0]);
                        return httpResponse;
                    }
                } else {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                    } catch (ProtocolException e2) {
                        UtdidLogger.m78450e("", e2, new Object[0]);
                    }
                }
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                StringBuilder sb = new StringBuilder();
                httpURLConnection.setRequestProperty("x-audid-appkey", "");
                String packageName = Variables.getInstance().getContext().getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    try {
                        httpURLConnection.setRequestProperty("x-audid-appname", URLEncoder.encode(packageName, "UTF-8"));
                        sb.append(packageName);
                    } catch (Exception unused) {
                    }
                }
                httpURLConnection.setRequestProperty("x-audid-sdk", "2.3.5.4-compliance");
                sb.append("2.3.5.4-compliance");
                String currentTimeMillisString = Variables.getInstance().getCurrentTimeMillisString();
                httpURLConnection.setRequestProperty("x-audid-timestamp", currentTimeMillisString);
                UtdidLogger.m78449d("", "timestamp:" + currentTimeMillisString);
                sb.append(currentTimeMillisString);
                sb.append(str2);
                httpURLConnection.setRequestProperty(ProtocolConst.KEY_SIGNATURE, Base64.encodeToString(MD5Utils.getHmacMd5Hex(sb.toString()).getBytes(), 2));
                ?? CurrentTimeMillis = System.currentTimeMillis();
                DataOutputStream dataOutputStream2 = null;
                dataInputStream = null;
                DataInputStream dataInputStream2 = null;
                try {
                    httpURLConnection.connect();
                    if (str2 == null || str2.length() <= 0) {
                        dataOutputStream = null;
                    } else {
                        dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        try {
                            dataOutputStream.writeBytes(str2);
                            dataOutputStream.flush();
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream2 = dataOutputStream;
                            try {
                                UtdidLogger.m78449d("", th);
                                httpResponse.f71158rt = System.currentTimeMillis() - CurrentTimeMillis;
                                if (dataOutputStream2 != null) {
                                    try {
                                        dataOutputStream2.close();
                                    } catch (IOException e3) {
                                        UtdidLogger.m78449d("", e3);
                                    }
                                }
                                return httpResponse;
                            } finally {
                            }
                        }
                    }
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException e4) {
                            UtdidLogger.m78449d("", e4);
                        }
                    }
                    try {
                        httpResponse.httpResponseCode = httpURLConnection.getResponseCode();
                        httpResponse.signature = httpURLConnection.getHeaderField(ProtocolConst.KEY_SIGNATURE);
                    } catch (Exception e5) {
                        UtdidLogger.m78449d("", e5);
                    }
                    try {
                        httpResponse.timestamp = Long.parseLong(httpURLConnection.getHeaderField("x-audid-timestamp"));
                        UtdidLogger.m78449d("", "repsonse.timestamp:" + httpResponse.timestamp);
                        long currentTimeMillis = Variables.getInstance().getCurrentTimeMillis();
                        long j = httpResponse.timestamp;
                        if (j > 0 && (j > currentTimeMillis + C4598c.f12292a || j < currentTimeMillis - C4598c.f12292a)) {
                            Variables.getInstance().setSystemTime(httpResponse.timestamp);
                        }
                    } catch (Exception unused2) {
                    }
                    httpResponse.f71158rt = System.currentTimeMillis() - CurrentTimeMillis;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            try {
                                dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                            } catch (IOException e6) {
                                e = e6;
                            }
                            try {
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int i = dataInputStream.read(bArr, 0, 2048);
                                    if (i != -1) {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    } else {
                                        try {
                                            break;
                                        } catch (Exception e7) {
                                            UtdidLogger.m78449d("", e7);
                                        }
                                    }
                                }
                                dataInputStream.close();
                            } catch (IOException e8) {
                                e = e8;
                                dataInputStream2 = dataInputStream;
                                UtdidLogger.m78449d("", e);
                                try {
                                    DataInputStream dataInputStream3 = new DataInputStream(httpURLConnection.getErrorStream());
                                    try {
                                        byte[] bArr2 = new byte[2048];
                                        while (true) {
                                            int i2 = dataInputStream3.read(bArr2, 0, 2048);
                                            if (i2 != -1) {
                                                byteArrayOutputStream.write(bArr2, 0, i2);
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e9) {
                                                    UtdidLogger.m78449d("", e9);
                                                }
                                            }
                                        }
                                        dataInputStream3.close();
                                    } catch (Exception e10) {
                                        e = e10;
                                        dataInputStream2 = dataInputStream3;
                                        UtdidLogger.m78449d("", e);
                                        if (dataInputStream2 != null) {
                                            try {
                                                dataInputStream2.close();
                                            } catch (Exception e11) {
                                                UtdidLogger.m78449d("", e11);
                                            }
                                        }
                                        return httpResponse;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                }
                            }
                            if (byteArrayOutputStream.size() > 0) {
                                httpResponse.data = byteArrayOutputStream.toByteArray();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r6 = dataInputStream2;
                            if (r6 == 0) {
                                throw th;
                            }
                            try {
                                r6.close();
                                throw th;
                            } catch (Exception e13) {
                                UtdidLogger.m78449d("", e13);
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r6 = CurrentTimeMillis;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            return httpResponse;
        } catch (MalformedURLException e14) {
            UtdidLogger.m78450e("", e14, new Object[0]);
            return httpResponse;
        } catch (IOException e15) {
            UtdidLogger.m78450e("", e15, new Object[0]);
            return httpResponse;
        } catch (Throwable th6) {
            UtdidLogger.m78450e("", th6, new Object[0]);
            return httpResponse;
        }
    }
}
