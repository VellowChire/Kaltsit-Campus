package com.alibaba.analytics.utils;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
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
public final class HttpUtils {

    public static class HttpResponse {
        public int httpResponseCode = -1;
        public byte[] data = null;

        /* JADX INFO: renamed from: rt */
        public long f4337rt = 0;
    }

    static {
        System.setProperty("http.keepAlive", "true");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01d3 A[Catch: all -> 0x01d7, IOException -> 0x01da, LOOP:0: B:110:0x01cc->B:112:0x01d3, LOOP_END, TRY_LEAVE, TryCatch #1 {IOException -> 0x01da, blocks: (B:109:0x01ca, B:110:0x01cc, B:112:0x01d3), top: B:163:0x01ca }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01dc A[EDGE_INSN: B:176:0x01dc->B:118:0x01dc BREAK  A[LOOP:0: B:110:0x01cc->B:112:0x01d3], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpResponse sendRequest(int i, String str, Map<String, Object> map, boolean z) throws Throwable {
        byte[] byteArray;
        Throwable th;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2;
        InputStream gZIPInputStream;
        Throwable th2;
        InputStream inputStream;
        byte[] bArr;
        int i2;
        HttpResponse httpResponse = new HttpResponse();
        if (TextUtils.isEmpty(str)) {
            return httpResponse;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (httpURLConnection != null) {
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
                        if (map == null || map.size() <= 0) {
                            byteArray = null;
                        } else {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            Set<String> setKeySet = map.keySet();
                            String[] strArr = new String[setKeySet.size()];
                            setKeySet.toArray(strArr);
                            for (String str2 : KeyArraySorter.getInstance().sortResourcesList(strArr, true)) {
                                if (i == 2) {
                                    byte[] bArr2 = (byte[]) map.get(str2);
                                    if (bArr2 != null) {
                                        try {
                                            byteArrayOutputStream.write(String.format("--GJircTeP\r\nContent-Disposition: form-data; name=\"%s\"; filename=\"%s\"\r\nContent-Type: application/octet-stream \r\n\r\n", str2, str2).getBytes());
                                            byteArrayOutputStream.write(bArr2);
                                            byteArrayOutputStream.write(HTTP.CRLF.getBytes());
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                        }
                                    }
                                } else if (i == 3) {
                                    String str3 = (String) map.get(str2);
                                    if (byteArrayOutputStream.size() > 0) {
                                        try {
                                            byteArrayOutputStream.write(("&" + str2 + "=" + str3).getBytes());
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                        }
                                    } else {
                                        try {
                                            byteArrayOutputStream.write((str2 + "=" + str3).getBytes());
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                }
                            }
                            if (i == 2) {
                                try {
                                    byteArrayOutputStream.write("--GJircTeP--\r\n".getBytes());
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                        }
                        httpURLConnection.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(byteArray != null ? byteArray.length : 0));
                    } else {
                        byteArray = null;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        httpURLConnection.connect();
                        if ((i == 2 || i == 3) && byteArray != null && byteArray.length > 0) {
                            dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                            try {
                                try {
                                    dataOutputStream2.write(byteArray);
                                    dataOutputStream2.flush();
                                } catch (Exception e5) {
                                    e = e5;
                                    e.printStackTrace();
                                    httpResponse.f4337rt = System.currentTimeMillis() - jCurrentTimeMillis;
                                    if (dataOutputStream2 != null) {
                                        try {
                                            dataOutputStream2.close();
                                        } catch (IOException e6) {
                                            e6.printStackTrace();
                                        }
                                    }
                                    return httpResponse;
                                }
                            } catch (Throwable th3) {
                                dataOutputStream = dataOutputStream2;
                                th = th3;
                                if (dataOutputStream == null) {
                                    try {
                                        dataOutputStream.close();
                                        throw th;
                                    } catch (IOException e7) {
                                        e7.printStackTrace();
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } else {
                            dataOutputStream2 = null;
                        }
                        if (dataOutputStream2 != null) {
                            try {
                                dataOutputStream2.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        try {
                            httpResponse.httpResponseCode = httpURLConnection.getResponseCode();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                        httpResponse.f4337rt = System.currentTimeMillis() - jCurrentTimeMillis;
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            try {
                                if (z) {
                                    try {
                                        if ("gzip".equals(httpURLConnection.getContentEncoding())) {
                                            gZIPInputStream = new GZIPInputStream(httpURLConnection.getInputStream());
                                        }
                                        inputStream = gZIPInputStream;
                                        bArr = new byte[2048];
                                        while (true) {
                                            i2 = inputStream.read(bArr, 0, 2048);
                                            if (i2 == -1) {
                                                byteArrayOutputStream2.write(bArr, 0, i2);
                                            } else {
                                                try {
                                                    break;
                                                } catch (Exception e10) {
                                                    e10.printStackTrace();
                                                }
                                            }
                                        }
                                        inputStream.close();
                                        if (byteArrayOutputStream2.size() > 0) {
                                            httpResponse.data = byteArrayOutputStream2.toByteArray();
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                        inputStream = null;
                                        e.printStackTrace();
                                        if (inputStream != null) {
                                        }
                                        return httpResponse;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        inputStream = null;
                                        if (inputStream == null) {
                                        }
                                    }
                                }
                                bArr = new byte[2048];
                                while (true) {
                                    i2 = inputStream.read(bArr, 0, 2048);
                                    if (i2 == -1) {
                                    }
                                    byteArrayOutputStream2.write(bArr, 0, i2);
                                }
                                inputStream.close();
                                if (byteArrayOutputStream2.size() > 0) {
                                }
                            } catch (IOException e12) {
                                e = e12;
                                e.printStackTrace();
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                return httpResponse;
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            if (inputStream == null) {
                                try {
                                    inputStream.close();
                                    throw th2;
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                    throw th2;
                                }
                            }
                            throw th2;
                        }
                        gZIPInputStream = new DataInputStream(httpURLConnection.getInputStream());
                        inputStream = gZIPInputStream;
                    } catch (Exception e15) {
                        e = e15;
                        dataOutputStream2 = null;
                    } catch (Throwable th6) {
                        th = th6;
                        dataOutputStream = null;
                        if (dataOutputStream == null) {
                        }
                    }
                } catch (ProtocolException e16) {
                    e16.printStackTrace();
                }
            }
            return httpResponse;
        } catch (MalformedURLException e17) {
            e17.printStackTrace();
            return httpResponse;
        } catch (IOException e18) {
            e18.printStackTrace();
            return httpResponse;
        }
    }
}
