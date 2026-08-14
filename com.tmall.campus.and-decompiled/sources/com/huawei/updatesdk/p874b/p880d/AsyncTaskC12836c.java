package com.huawei.updatesdk.p874b.p880d;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12800d;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p860a.p869b.p871b.C12812b;
import com.huawei.updatesdk.p874b.p882f.C12847c;
import com.huawei.updatesdk.p874b.p883g.C12849b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.d.c */
/* JADX INFO: loaded from: classes5.dex */
public class AsyncTaskC12836c extends AsyncTask<Void, Void, Void> {

    /* JADX INFO: renamed from: a */
    private String f54048a;

    /* JADX INFO: renamed from: b */
    private HttpURLConnection f54049b;

    /* JADX INFO: renamed from: d */
    private C12835b f54051d;

    /* JADX INFO: renamed from: c */
    private boolean f54050c = false;

    /* JADX INFO: renamed from: e */
    private Handler f54052e = new b(null);

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.d.c$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AsyncTaskC12836c.this.f54049b != null) {
                AsyncTaskC12836c.this.f54050c = true;
                AsyncTaskC12836c.this.f54049b.disconnect();
            }
            AbstractC12800d.m57653a(new File(AsyncTaskC12836c.m57840e()));
        }
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.d.c$b */
    public static class b extends Handler {
        private b() {
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Object obj = message.obj;
            if (obj instanceof C12835b) {
                C12835b c12835b = (C12835b) obj;
                Intent intent = new Intent();
                C12812b c12812bM57721a = C12812b.m57721a(intent);
                int i = message.what;
                if (i == 2) {
                    intent.putExtra("download_apk_size", c12835b.m57831e());
                    intent.putExtra("download_apk_already", c12835b.m57824a());
                    C12847c.m57870b().m57871a(c12812bM57721a);
                    return;
                }
                if (i != 3) {
                    if (i == 4) {
                        C12838e.m57848a(C12810a.m57717c().m57718a(), AsyncTaskC12836c.m57840e() + "/appmarket.apk", c12835b.m57829c());
                    } else if (i != 5) {
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putInt("download_status_param", message.what);
                intent.putExtras(bundle);
                C12847c.m57870b().m57872b(c12812bM57721a);
            }
        }
    }

    public AsyncTaskC12836c(C12835b c12835b) {
        this.f54051d = c12835b;
        if (TextUtils.isEmpty(c12835b.m57829c())) {
            return;
        }
        this.f54048a = c12835b.m57829c();
    }

    /* JADX INFO: renamed from: a */
    private void m57833a(int i, long j, String str, int i2) {
        C12835b c12835b = new C12835b();
        c12835b.m57825a(i);
        c12835b.m57826a(j);
        c12835b.m57827a(str);
        Handler handler = this.f54052e;
        if (handler == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(i2, c12835b));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:36:0x008f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: a */
    private void m57834a(com.huawei.updatesdk.p874b.p880d.C12835b r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "Close FileOutputStream failed!"
            java.lang.String r1 = "DownloadMarketTask"
            if (r6 == 0) goto L9d
            java.lang.String r2 = r6.m57828b()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L12
            goto L9d
        L12:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r7)
            java.lang.String r7 = "/appmarket.apk"
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            java.io.File r2 = new java.io.File
            r2.<init>(r7)
            r3 = 0
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52 java.io.FileNotFoundException -> L54
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L52 java.io.FileNotFoundException -> L54
            boolean r6 = r5.m57836a(r6, r4, r7)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L46
            if (r6 != 0) goto L48
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L46
            java.lang.String r7 = m57840e()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L46
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L46
            com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12800d.m57653a(r6)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44 java.io.FileNotFoundException -> L46
            goto L48
        L41:
            r6 = move-exception
            r3 = r4
            goto L93
        L44:
            r6 = move-exception
            goto L4c
        L46:
            r6 = move-exception
            goto L4e
        L48:
            r4.close()     // Catch: java.io.IOException -> L8f
            goto L92
        L4c:
            r3 = r4
            goto L56
        L4e:
            r3 = r4
            goto L74
        L50:
            r6 = move-exception
            goto L93
        L52:
            r6 = move-exception
            goto L56
        L54:
            r6 = move-exception
            goto L74
        L56:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50
            r7.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = "DOWNLOAD market package Exception error:"
            r7.append(r2)     // Catch: java.lang.Throwable -> L50
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L50
            r7.append(r6)     // Catch: java.lang.Throwable -> L50
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L50
            com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a.m57642b(r1, r6)     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L92
        L70:
            r3.close()     // Catch: java.io.IOException -> L8f
            goto L92
        L74:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L50
            r7.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = "DOWNLOAD market package FileNotFoundException error:"
            r7.append(r2)     // Catch: java.lang.Throwable -> L50
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L50
            r7.append(r6)     // Catch: java.lang.Throwable -> L50
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L50
            com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a.m57642b(r1, r6)     // Catch: java.lang.Throwable -> L50
            if (r3 == 0) goto L92
            goto L70
        L8f:
            com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a.m57642b(r1, r0)
        L92:
            return
        L93:
            if (r3 == 0) goto L9c
            r3.close()     // Catch: java.io.IOException -> L99
            goto L9c
        L99:
            com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a.m57642b(r1, r0)
        L9c:
            throw r6
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.p874b.p880d.AsyncTaskC12836c.m57834a(com.huawei.updatesdk.b.d.b, java.lang.String):void");
    }

    /* JADX INFO: renamed from: a */
    private void m57835a(InputStream inputStream, OutputStream outputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                C12796a.m57642b("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e.toString());
            }
        }
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                C12796a.m57642b("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e2.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0123  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m57836a(C12835b c12835b, OutputStream outputStream, String str) throws Throwable {
        InputStream bufferedInputStream;
        boolean z;
        long jM57831e;
        int i;
        HttpURLConnection httpURLConnectionM57846a;
        BufferedOutputStream bufferedOutputStream;
        int i2;
        boolean z2;
        int i3;
        String str2;
        int i4;
        OutputStream outputStream2 = null;
        long j = -1;
        int i5 = 0;
        boolean z3 = false;
        try {
            httpURLConnectionM57846a = C12837d.m57844a().m57846a(c12835b.m57828b());
            this.f54049b = httpURLConnectionM57846a;
        } catch (Exception e) {
            e = e;
            bufferedInputStream = null;
            z = false;
        } catch (Throwable th) {
            th = th;
            bufferedInputStream = null;
        }
        if (httpURLConnectionM57846a != null) {
            httpURLConnectionM57846a.connect();
            int responseCode = this.f54049b.getResponseCode();
            if (200 == responseCode || 206 == responseCode) {
                jM57831e = c12835b.m57831e();
                try {
                    bufferedInputStream = new BufferedInputStream(this.f54049b.getInputStream(), 8192);
                    try {
                        bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
                        try {
                            byte[] bArr = new byte[8192];
                            i = 0;
                            long j2 = 0;
                            while (true) {
                                try {
                                    int i6 = bufferedInputStream.read(bArr);
                                    if (i6 == -1) {
                                        try {
                                            break;
                                        } catch (Exception e2) {
                                            e = e2;
                                            outputStream2 = bufferedOutputStream;
                                            i5 = i;
                                            z = false;
                                            j = jM57831e;
                                            C12796a.m57642b("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e.toString());
                                            if (!z) {
                                            }
                                            m57835a(bufferedInputStream, outputStream2);
                                            C12849b.m57876a().remove(this);
                                            m57839d();
                                            return false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            outputStream2 = bufferedOutputStream;
                                            i5 = i;
                                            j = jM57831e;
                                            if (!z3) {
                                            }
                                            m57835a(bufferedInputStream, outputStream2);
                                            C12849b.m57876a().remove(this);
                                            m57839d();
                                            throw th;
                                        }
                                    }
                                    try {
                                        bufferedOutputStream.write(bArr, 0, i6);
                                        i += i6;
                                        if (Math.abs(System.currentTimeMillis() - j2) > 1000) {
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            if (i != jM57831e) {
                                                i2 = i;
                                                try {
                                                    m57833a(i, jM57831e, this.f54048a, 2);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i5 = i2;
                                                    try {
                                                        m57835a(bufferedInputStream, bufferedOutputStream);
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        i = i5;
                                                        outputStream2 = bufferedOutputStream;
                                                        i5 = i;
                                                        z = false;
                                                        j = jM57831e;
                                                        C12796a.m57642b("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e.toString());
                                                        if (!z) {
                                                        }
                                                        m57835a(bufferedInputStream, outputStream2);
                                                        C12849b.m57876a().remove(this);
                                                        m57839d();
                                                        return false;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        i = i5;
                                                        outputStream2 = bufferedOutputStream;
                                                        i5 = i;
                                                        j = jM57831e;
                                                        if (!z3) {
                                                        }
                                                        m57835a(bufferedInputStream, outputStream2);
                                                        C12849b.m57876a().remove(this);
                                                        m57839d();
                                                        throw th;
                                                    }
                                                    try {
                                                        throw th;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        i = i5;
                                                        bufferedInputStream = null;
                                                        i5 = i;
                                                        z = false;
                                                        j = jM57831e;
                                                        C12796a.m57642b("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e.toString());
                                                        if (!z) {
                                                        }
                                                        m57835a(bufferedInputStream, outputStream2);
                                                        C12849b.m57876a().remove(this);
                                                        m57839d();
                                                        return false;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        i = i5;
                                                        bufferedInputStream = null;
                                                        i5 = i;
                                                        j = jM57831e;
                                                        if (!z3) {
                                                        }
                                                        m57835a(bufferedInputStream, outputStream2);
                                                        C12849b.m57876a().remove(this);
                                                        m57839d();
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                i2 = i;
                                            }
                                            j2 = jCurrentTimeMillis;
                                            i = i2;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        i5 = i;
                                        m57835a(bufferedInputStream, bufferedOutputStream);
                                        throw th;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    i2 = i;
                                }
                            }
                            m57835a(bufferedInputStream, bufferedOutputStream);
                            if (i != jM57831e || jM57831e <= 0) {
                                z2 = false;
                                if (z2) {
                                    i3 = i;
                                } else {
                                    try {
                                        i3 = i;
                                        try {
                                            m57833a(i, jM57831e, this.f54048a, 4);
                                        } catch (Exception e5) {
                                            e = e5;
                                            j = jM57831e;
                                            z = z2;
                                            i5 = i3;
                                            bufferedInputStream = null;
                                            C12796a.m57642b("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e.toString());
                                            if (!z) {
                                            }
                                            m57835a(bufferedInputStream, outputStream2);
                                            C12849b.m57876a().remove(this);
                                            m57839d();
                                            return false;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            z3 = z2;
                                            i = i3;
                                            bufferedInputStream = null;
                                            i5 = i;
                                            j = jM57831e;
                                            if (!z3) {
                                            }
                                            m57835a(bufferedInputStream, outputStream2);
                                            C12849b.m57876a().remove(this);
                                            m57839d();
                                            throw th;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        i3 = i;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        z3 = z2;
                                    }
                                }
                                if (!z2) {
                                    m57833a(i3, jM57831e, this.f54048a, this.f54050c ? 3 : 5);
                                }
                                m57835a((InputStream) null, (OutputStream) null);
                                C12849b.m57876a().remove(this);
                                m57839d();
                                return z2;
                            }
                            try {
                                if (!TextUtils.isEmpty(c12835b.m57830d())) {
                                    if (c12835b.m57830d().equalsIgnoreCase(AbstractC12800d.m57651a(str, "SHA-256"))) {
                                        z2 = true;
                                    }
                                    if (z2) {
                                    }
                                    if (!z2) {
                                    }
                                    m57835a((InputStream) null, (OutputStream) null);
                                    C12849b.m57876a().remove(this);
                                    m57839d();
                                    return z2;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                i5 = i;
                                bufferedInputStream = null;
                                z = false;
                                j = jM57831e;
                            } catch (Throwable th10) {
                                th = th10;
                                i5 = i;
                                bufferedInputStream = null;
                                j = jM57831e;
                                if (!z3) {
                                }
                                m57835a(bufferedInputStream, outputStream2);
                                C12849b.m57876a().remove(this);
                                m57839d();
                                throw th;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        bufferedOutputStream = null;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    bufferedInputStream = null;
                    bufferedOutputStream = null;
                }
                if (!z3) {
                    m57833a(i5, j, this.f54048a, this.f54050c ? 3 : 5);
                }
                m57835a(bufferedInputStream, outputStream2);
                C12849b.m57876a().remove(this);
                m57839d();
                throw th;
            }
            boolean z4 = this.f54050c;
            str2 = this.f54048a;
            if (z4) {
                i4 = 3;
            } else {
                j = -1;
                i4 = 5;
                i5 = 0;
            }
            try {
                C12796a.m57642b("DownloadMarketTask", "downloadUrlToStream(String urlString,OutputStream outputStream) " + e.toString());
                if (!z) {
                    m57833a(i5, j, this.f54048a, this.f54050c ? 3 : 5);
                }
                m57835a(bufferedInputStream, outputStream2);
                C12849b.m57876a().remove(this);
                m57839d();
                return false;
            } catch (Throwable th14) {
                th = th14;
                z3 = z;
                i = i5;
                jM57831e = j;
                i5 = i;
                j = jM57831e;
                if (!z3) {
                }
                m57835a(bufferedInputStream, outputStream2);
                C12849b.m57876a().remove(this);
                m57839d();
                throw th;
            }
        }
        boolean z5 = this.f54050c;
        str2 = this.f54048a;
        j = -1;
        i4 = z5 ? 3 : 5;
        i5 = 0;
        m57833a(i5, j, str2, i4);
        m57835a((InputStream) null, (OutputStream) null);
        C12849b.m57876a().remove(this);
        m57839d();
        return false;
    }

    /* JADX INFO: renamed from: d */
    private void m57839d() {
        HttpURLConnection httpURLConnection = this.f54049b;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static String m57840e() {
        String strM57719b = C12810a.m57717c().m57719b();
        if (TextUtils.isEmpty(strM57719b)) {
            return "";
        }
        String str = strM57719b + "/updatesdk";
        File file = new File(str);
        return (file.exists() || file.mkdirs()) ? str : "";
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) throws Throwable {
        C12849b.m57877a(this);
        m57834a(this.f54051d, m57840e());
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m57842a() {
        new Thread(new a()).start();
    }

    /* JADX INFO: renamed from: b */
    public void m57843b() {
        this.f54052e = null;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        m57842a();
    }
}
