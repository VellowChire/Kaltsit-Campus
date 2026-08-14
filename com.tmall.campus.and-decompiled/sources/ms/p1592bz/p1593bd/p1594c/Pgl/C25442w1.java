package ms.p1592bz.p1593bd.p1594c.Pgl;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import kotlin.p1590io.encoding.Base64;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblx;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.w1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25442w1 extends pbly {

    /* JADX INFO: renamed from: vf */
    private SSLSocketFactory f78436vf;

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(12:111|3|4|(5:104|6|(3:8|2b|16)|21|(1:23))|24|100|25|(1:29)|(1:33)|34|(4:36|37|109|38)(1:39)|40)|(9:42|113|(1:44)(1:47)|48|(4:49|(1:51)(1:115)|84|85)|52|(1:54)(1:55)|56|57)(1:59)|60|96|61|64|84|85|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0237, code lost:
    
        com.volcengine.mobsecBiz.matrix.pgla.m83695a(16777217, 0, 0, "d95470", new byte[]{102, com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode.MAX_COUNT, 69, kotlin.jvm.internal.ByteCompanionObject.MAX_VALUE, 0, 54, 53});
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x027d A[Catch: all -> 0x029f, TryCatch #11 {all -> 0x029f, blocks: (B:72:0x0261, B:74:0x027d, B:78:0x02a3), top: B:107:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object[] m86600vf(String str, byte[] bArr, String str2, String str3, String str4, boolean z) throws Throwable {
        BufferedInputStream bufferedInputStream;
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream;
        byte[] byteArray;
        OutputStream fileOutputStream;
        byte[] bArr2;
        pblx.pgla pglaVar = new pblx.pgla();
        int responseCode = -1;
        DataOutputStream dataOutputStream2 = null;
        BufferedInputStream bufferedInputStream2 = null;
        BufferedInputStream bufferedInputStream3 = null;
        dataOutputStream2 = null;
        bArr = null;
        bArr = null;
        byte[] bArr3 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (httpURLConnection instanceof HttpsURLConnection) {
                try {
                    try {
                        if (this.f78436vf == null) {
                            synchronized (C25442w1.class) {
                                try {
                                    if (this.f78436vf == null) {
                                        SSLContext sSLContext = SSLContext.getInstance((String) pgla.m83695a(16777217, 0, 0L, "3d8e82", new byte[]{22, 74, 120}));
                                        sSLContext.init(null, null, null);
                                        this.f78436vf = sSLContext.getSocketFactory();
                                    }
                                } finally {
                                }
                            }
                        }
                        SSLSocketFactory sSLSocketFactory = this.f78436vf;
                        if (sSLSocketFactory != null) {
                            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
                        }
                    } catch (Exception unused) {
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = null;
                    dataOutputStream = dataOutputStream2;
                    bufferedInputStream3 = bufferedInputStream;
                    pbly.m86562vf(bufferedInputStream3);
                    pbly.m86563vf(dataOutputStream);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception unused2) {
                            pgla.m83695a(16777217, 0, 0L, "bf19a6", new byte[]{96, 108, 65, 114, 86, 48, DXNanoExpressionOPCode.MAX_COUNT});
                        }
                    }
                    throw th;
                }
            }
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setRequestProperty((String) pgla.m83695a(16777217, 0, 0L, "673040", new byte[]{6, 54, 67, 65, 27, DXNanoExpressionOPCode.MAX_COUNT}), (String) pgla.m83695a(16777217, 0, 0L, "8ba241", new byte[]{99, 47, 88}));
                httpURLConnection.setRequestProperty((String) pgla.m83695a(16777217, 0, 0L, "464301", new byte[]{6, 59, 73, 73, 10, 37, 35, 30, 106, 109}), (String) pgla.m83695a(16777217, 0, 0L, "cf5d70", new byte[]{89, 97, 67, 0, 69, 6, 108, 78, 114, DXNanoExpressionOPCode.OP_LOAD}));
                httpURLConnection.setRequestProperty((String) pgla.m83695a(16777217, 0, 0L, "9af031", new byte[]{29, 112, 16, 86, 65, 7, Base64.padSymbol, 69, 57, 116}), (String) pgla.m83695a(16777217, 0, 0L, "f1782b", new byte[]{85, 42, 80, 73, 41, 116, 107, 19, 99, 37, 90, 0, 119, 104, 38}));
                httpURLConnection.setRequestProperty((String) pgla.m83695a(16777217, 0, 0L, "123594", new byte[]{3, InterfaceC5106c.f17082c, 78, 85, 3, 45, 38, 94, 86, 124, 48, 53}), (String) pgla.m83695a(16777217, 0, 0L, "47690f", new byte[]{36, 37, 85, 65, 6, 114, 54, 2, 110, 102, 43, 122, 74, 78, 27, 116, 35, 91, 116, 125, 55, 48, 68, InterfaceC5106c.f17081b}));
                if (str2 != null && str2.trim().length() > 0) {
                    httpURLConnection.setRequestProperty((String) pgla.m83695a(16777217, 0, 0L, "fa93c9", new byte[]{84, 108, 69, 76, 85, 43}), String.format((String) pgla.m83695a(16777217, 0, 0L, "5eeea1", new byte[]{55, 98, 5, 2, 87, 41, 56, 77, 48, 104, 97, 116}), str2));
                }
                if (str3 != null && str3.trim().length() > 0) {
                    httpURLConnection.setRequestProperty((String) pgla.m83695a(16777217, 0, 0L, "1f6231", new byte[]{56, 41, 81, 82, 65, 52, 55, 86, 114, 103, DXNanoExpressionOPCode.MAX_COUNT, 112, 8, 82, 13, 33}), str3);
                }
                pglaVar.m86560vf(str);
                if (z) {
                    httpURLConnection.setRequestMethod((String) pgla.m83695a(16777217, 0, 0L, "8ddb8e", new byte[]{25, 73, 36, 34}));
                    httpURLConnection.setDoOutput(true);
                    dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    try {
                        dataOutputStream.write(bArr);
                        dataOutputStream.flush();
                    } catch (Exception unused3) {
                        bufferedInputStream = null;
                        try {
                            pgla.m83695a(16777217, 0, 0L, "eaf1ba", new byte[]{103, 107, 22, 122, 85, 103});
                            pglaVar.m86559a(httpURLConnection != null ? httpURLConnection.getHeaderField((String) pgla.m83695a(16777217, 0, 0L, "04f947", new byte[]{57, 123, 1, 89, 70, 44, 60, 18, 62, 109})) : null, responseCode);
                            pbly.m86562vf(bufferedInputStream);
                            pbly.m86563vf(dataOutputStream);
                            if (httpURLConnection != null) {
                            }
                            return new Object[]{String.valueOf(responseCode), bArr3};
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream2 = dataOutputStream;
                            dataOutputStream = dataOutputStream2;
                            bufferedInputStream3 = bufferedInputStream;
                            pbly.m86562vf(bufferedInputStream3);
                            pbly.m86563vf(dataOutputStream);
                            if (httpURLConnection != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        pbly.m86562vf(bufferedInputStream3);
                        pbly.m86563vf(dataOutputStream);
                        if (httpURLConnection != null) {
                        }
                        throw th;
                    }
                } else {
                    dataOutputStream = null;
                }
                responseCode = httpURLConnection.getResponseCode();
                pglaVar.m86561vf(httpURLConnection.getHeaderField((String) pgla.m83695a(16777217, 0, 0L, "3f5d7e", new byte[]{58, 41, 82, 4, 69, 126, InterfaceC5106c.f17082c, InterfaceC5106c.f17081b, 109, 48})), responseCode);
            } catch (Exception unused4) {
                dataOutputStream = null;
                bufferedInputStream = null;
                pgla.m83695a(16777217, 0, 0L, "eaf1ba", new byte[]{103, 107, 22, 122, 85, 103});
                pglaVar.m86559a(httpURLConnection != null ? httpURLConnection.getHeaderField((String) pgla.m83695a(16777217, 0, 0L, "04f947", new byte[]{57, 123, 1, 89, 70, 44, 60, 18, 62, 109})) : null, responseCode);
                pbly.m86562vf(bufferedInputStream);
                pbly.m86563vf(dataOutputStream);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception unused5) {
                        pgla.m83695a(16777217, 0, 0L, "9d8303", new byte[]{59, 110, 72, 120, 7, 53, 104});
                    }
                }
                return new Object[]{String.valueOf(responseCode), bArr3};
            }
        } catch (Exception unused6) {
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
            httpURLConnection = null;
        }
        if (responseCode == 200) {
            bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                fileOutputStream = str4 != null ? new FileOutputStream(str4) : new ByteArrayOutputStream();
                bArr2 = new byte[256];
            } catch (Exception unused7) {
                pgla.m83695a(16777217, 0, 0L, "eaf1ba", new byte[]{103, 107, 22, 122, 85, 103});
                pglaVar.m86559a(httpURLConnection != null ? httpURLConnection.getHeaderField((String) pgla.m83695a(16777217, 0, 0L, "04f947", new byte[]{57, 123, 1, 89, 70, 44, 60, 18, 62, 109})) : null, responseCode);
                pbly.m86562vf(bufferedInputStream);
                pbly.m86563vf(dataOutputStream);
                if (httpURLConnection != null) {
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream3 = bufferedInputStream;
                pbly.m86562vf(bufferedInputStream3);
                pbly.m86563vf(dataOutputStream);
                if (httpURLConnection != null) {
                }
                throw th;
            }
            while (true) {
                int i = bufferedInputStream.read(bArr2);
                if (i <= 0) {
                    break;
                }
                fileOutputStream.write(bArr2, 0, i);
                return new Object[]{String.valueOf(responseCode), bArr3};
            }
            fileOutputStream.flush();
            byteArray = fileOutputStream instanceof ByteArrayOutputStream ? ((ByteArrayOutputStream) fileOutputStream).toByteArray() : null;
            fileOutputStream.close();
            bufferedInputStream2 = bufferedInputStream;
        } else {
            byteArray = null;
        }
        pbly.m86562vf(bufferedInputStream2);
        pbly.m86563vf(dataOutputStream);
        httpURLConnection.disconnect();
        bArr3 = byteArray;
        return new Object[]{String.valueOf(responseCode), bArr3};
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.pbly
    /* JADX INFO: renamed from: a */
    public final Object[] mo86564a(String str, String str2, String str3) {
        return m86600vf(str, null, null, str3, str2, false);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.pbly
    /* JADX INFO: renamed from: vf */
    public final Object[] mo86565vf(String str, String str2, String str3) {
        return m86600vf(str, null, str2, str3, null, false);
    }

    @Override // ms.p1592bz.p1593bd.p1594c.Pgl.pbly
    /* JADX INFO: renamed from: vf */
    public final Object[] mo86566vf(String str, byte[] bArr, String str2, String str3) {
        pgla.m83695a(16777217, 0, 0L, "060d54", new byte[]{18, 45, 80, 4, 15, 46, 27, 3, 117, 36, 2, 56, 74, 21, 4, 55, 115, 2, 115, 56, 97, 121, 14, 93, 74});
        return m86600vf(str, bArr, str2, str3, null, true);
    }
}
