package com.alibaba.motu.tbrest.rest;

import com.alibaba.motu.tbrest.utils.LogUtil;
import com.alibaba.motu.tbrest.utils.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import mtopsdk.network.util.Constants;
import org.json.HTTP;

/* JADX INFO: loaded from: classes2.dex */
public class RestHttpUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b0 A[Catch: all -> 0x01a9, IOException -> 0x01ad, TRY_LEAVE, TryCatch #22 {IOException -> 0x01ad, all -> 0x01a9, blocks: (B:97:0x0192, B:99:0x019e, B:105:0x01b0), top: B:199:0x0192 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0159 A[PHI: r2
  0x0159: PHI (r2v7 ??) = (r2v25 ??), (r2v19 ??) binds: [B:72:0x0154, B:74:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017f A[PHI: r2
  0x017f: PHI (r2v18 ??) = (r2v7 ??), (r2v7 ??), (r2v20 ?? I:??[int, float, short, byte, char]) binds: [B:75:0x0159, B:77:0x015c, B:74:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] sendRequest(int i, String str, Map<String, Object> map, boolean z) throws Throwable {
        byte[] bArr;
        byte[] byteArray;
        Object obj;
        Throwable th;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2;
        ?? r2;
        Throwable th2;
        ?? r6;
        InputStream gZIPInputStream;
        InputStream inputStream;
        Map<String, Object> map2 = map;
        String str2 = "connection error!";
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        try {
            try {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    if (httpURLConnection == null) {
                        return null;
                    }
                    int i2 = 3;
                    if (i == 2 || i == 3) {
                        httpURLConnection.setDoOutput(true);
                    }
                    httpURLConnection.setDoInput(true);
                    try {
                        if (i == 2 || i == 3) {
                            httpURLConnection.setRequestMethod("POST");
                        } else {
                            httpURLConnection.setRequestMethod("GET");
                        }
                        str2 = null;
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(60000);
                        httpURLConnection.setRequestProperty("Connection", "close");
                        if (z) {
                            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip,deflate");
                        }
                        httpURLConnection.setInstanceFollowRedirects(true);
                        if (i == 2 || i == 3) {
                            if (i == 2) {
                                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=GJircTeP");
                            } else if (i == 3) {
                                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            }
                            if (map2 == null || map.size() <= 0) {
                                byteArray = null;
                            } else {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                Set<String> setKeySet = map.keySet();
                                String[] strArr = new String[setKeySet.size()];
                                setKeySet.toArray(strArr);
                                String[] strArrSortResourcesList = RestKeyArraySorter.getInstance().sortResourcesList(strArr, true);
                                int length = strArrSortResourcesList.length;
                                int i3 = 0;
                                while (i3 < length) {
                                    String str3 = strArrSortResourcesList[i3];
                                    if (i == 2) {
                                        byte[] bArr2 = (byte[]) map2.get(str3);
                                        if (bArr2 != null) {
                                            try {
                                                byteArrayOutputStream.write(String.format("--GJircTeP\r\nContent-Disposition: form-data; name=\"%s\"; filename=\"%s\"\r\nContent-Type: application/octet-stream \r\n\r\n", str3, str3).getBytes());
                                                byteArrayOutputStream.write(bArr2);
                                                byteArrayOutputStream.write(HTTP.CRLF.getBytes());
                                            } catch (IOException e) {
                                                LogUtil.m1946e("write lBaos error!", e);
                                            }
                                        }
                                    } else if (i == i2) {
                                        String str4 = (String) map2.get(str3);
                                        if (byteArrayOutputStream.size() > 0) {
                                            try {
                                                byteArrayOutputStream.write(("&" + str3 + "=" + str4).getBytes());
                                            } catch (IOException e2) {
                                                LogUtil.m1946e("write lBaos error!", e2);
                                            }
                                        } else {
                                            try {
                                                byteArrayOutputStream.write((str3 + "=" + str4).getBytes());
                                            } catch (IOException e3) {
                                                LogUtil.m1946e("write lBaos error!", e3);
                                            }
                                        }
                                    }
                                    i3++;
                                    i2 = 3;
                                }
                                if (i == 2) {
                                    try {
                                        byteArrayOutputStream.write("--GJircTeP--\r\n".getBytes());
                                    } catch (IOException e4) {
                                        LogUtil.m1946e("write lBaos error!", e4);
                                    }
                                }
                                byteArray = byteArrayOutputStream.toByteArray();
                            }
                            String strValueOf = String.valueOf(byteArray != null ? byteArray.length : 0);
                            httpURLConnection.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, strValueOf);
                            obj = strValueOf;
                        } else {
                            byteArray = null;
                            obj = map2;
                        }
                        try {
                            httpURLConnection.connect();
                            ?? r22 = obj;
                            if (i != 2) {
                                r22 = 3;
                                r22 = 3;
                                if (i == 3) {
                                    if (byteArray == null || byteArray.length <= 0) {
                                        dataOutputStream2 = null;
                                        r2 = r22;
                                    } else {
                                        OutputStream outputStream = httpURLConnection.getOutputStream();
                                        dataOutputStream2 = new DataOutputStream(outputStream);
                                        try {
                                            try {
                                                dataOutputStream2.write(byteArray);
                                                dataOutputStream2.flush();
                                                r2 = outputStream;
                                            } catch (Exception e5) {
                                                e = e5;
                                                LogUtil.m1946e("write out error!", e);
                                                if (dataOutputStream2 == null) {
                                                    return null;
                                                }
                                                try {
                                                    dataOutputStream2.close();
                                                    return null;
                                                } catch (IOException e6) {
                                                    LogUtil.m1946e("out close error!", e6);
                                                    return null;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            dataOutputStream = dataOutputStream2;
                                            th = th3;
                                            if (dataOutputStream == null) {
                                                try {
                                                    dataOutputStream.close();
                                                    throw th;
                                                } catch (IOException e7) {
                                                    LogUtil.m1946e("out close error!", e7);
                                                    throw th;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            }
                            if (dataOutputStream2 != null) {
                                try {
                                    dataOutputStream2.close();
                                } catch (IOException e8) {
                                    LogUtil.m1946e("out close error!", e8);
                                }
                            }
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                if (z) {
                                    try {
                                        if ("gzip".equals(httpURLConnection.getContentEncoding())) {
                                            gZIPInputStream = new GZIPInputStream(httpURLConnection.getInputStream());
                                        } else {
                                            gZIPInputStream = new DataInputStream(httpURLConnection.getInputStream());
                                        }
                                        inputStream = gZIPInputStream;
                                        try {
                                            byte[] bArr3 = new byte[2048];
                                            while (true) {
                                                int i4 = inputStream.read(bArr3, 0, 2048);
                                                if (i4 != -1) {
                                                    byteArrayOutputStream2.write(bArr3, 0, i4);
                                                } else {
                                                    try {
                                                        break;
                                                    } catch (Exception e9) {
                                                        LogUtil.m1946e("out close error!", e9);
                                                    }
                                                }
                                            }
                                            inputStream.close();
                                            if (byteArrayOutputStream2.size() > 0) {
                                                return byteArrayOutputStream2.toByteArray();
                                            }
                                            return null;
                                        } catch (IOException e10) {
                                            e = e10;
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                        inputStream = null;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        r6 = 0;
                                        if (r6 != 0) {
                                            try {
                                                r6.close();
                                                throw th2;
                                            } catch (Exception e12) {
                                                LogUtil.m1946e("out close error!", e12);
                                                throw th2;
                                            }
                                        }
                                        throw th2;
                                    }
                                }
                                LogUtil.m1946e("write out error!", e);
                                if (inputStream == null) {
                                    return null;
                                }
                                try {
                                    inputStream.close();
                                    return null;
                                } catch (Exception e13) {
                                    LogUtil.m1946e("out close error!", e13);
                                    return null;
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                                r6 = r2;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            dataOutputStream2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            dataOutputStream = null;
                            if (dataOutputStream == null) {
                            }
                        }
                    } catch (ProtocolException e15) {
                        LogUtil.m1946e(str2, e15);
                        return null;
                    }
                } catch (MalformedURLException e16) {
                    e = e16;
                    bArr = null;
                    LogUtil.m1946e("connection error!", e);
                    return bArr;
                }
            } catch (IOException e17) {
                LogUtil.m1946e("connection error!", e17);
                return null;
            }
        } catch (MalformedURLException e18) {
            e = e18;
            bArr = null;
        }
    }
}
