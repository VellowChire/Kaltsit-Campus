package com.smartdigimkt.p1327g;

import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedInputStream;
import java.io.RandomAccessFile;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: renamed from: com.smartdigimkt.g.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C17896v extends AbstractRunnableC17894t {

    /* JADX INFO: renamed from: a */
    public final int f66166a;

    /* JADX INFO: renamed from: b */
    public final String f66167b;

    /* JADX INFO: renamed from: c */
    public final String f66168c;

    /* JADX INFO: renamed from: d */
    public final String f66169d;

    /* JADX INFO: renamed from: e */
    public long f66170e;

    /* JADX INFO: renamed from: f */
    public final int f66171f;

    /* JADX INFO: renamed from: g */
    public final int f66172g;

    /* JADX INFO: renamed from: h */
    public final int f66173h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC17897w f66174i;

    /* JADX INFO: renamed from: j */
    public final C17900z f66175j;

    public C17896v(int i, String str, String str2, String str3, long j, int i2, int i3, int i4, C17899y c17899y, C17900z c17900z) {
        this.f66166a = i;
        this.f66167b = str;
        this.f66168c = str2;
        this.f66169d = str3;
        this.f66170e = j;
        this.f66171f = i2;
        this.f66172g = i3;
        this.f66173h = i4;
        this.f66174i = c17899y;
        this.f66175j = c17900z;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m76861b() {
        int i = this.f66175j.f66197i;
        if (i == 5) {
            C17899y c17899y = (C17899y) this.f66174i;
            c17899y.getClass();
            if (c17899y.f66178b.incrementAndGet() == 1) {
                C17876c0 c17876c0 = c17899y.f66187k.f66198j;
                if (c17876c0 != null) {
                    c17876c0.m76843a(5);
                }
                c17899y.m76866b();
            }
            return true;
        }
        if (i != 4) {
            return false;
        }
        C17899y c17899y2 = (C17899y) this.f66174i;
        c17899y2.getClass();
        if (c17899y2.f66177a.incrementAndGet() == 1) {
            C17876c0 c17876c02 = c17899y2.f66187k.f66198j;
            if (c17876c02 != null) {
                c17876c02.m76843a(4);
            }
            c17899y2.m76866b();
        }
        return true;
    }

    @Override // com.smartdigimkt.p1327g.AbstractRunnableC17894t, java.lang.Runnable
    public final void run() {
        InterfaceC17897w interfaceC17897w;
        int i;
        HttpURLConnection httpURLConnection;
        super.run();
        if (this.f66175j == null || (interfaceC17897w = this.f66174i) == null) {
            return;
        }
        int i2 = this.f66172g;
        if ((i2 > 0 && this.f66171f == i2) || ((i = this.f66173h) > 0 && i2 == i)) {
            ((C17899y) interfaceC17897w).m76863a(this.f66173h);
            ((C17899y) this.f66174i).m76862a();
            return;
        }
        ((C17899y) interfaceC17897w).m76863a(i);
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(this.f66167b).openConnection();
                } catch (Throwable th) {
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Throwable th2) {
                            th2.getMessage();
                        }
                    }
                    throw th;
                }
            } catch (OutOfMemoryError e) {
                e = e;
            } catch (StackOverflowError e2) {
                e = e2;
            } catch (Error e3) {
                e = e3;
            } catch (ConnectException e4) {
                e = e4;
            } catch (SocketTimeoutException e5) {
                e = e5;
            } catch (ConnectTimeoutException e6) {
                e = e6;
            } catch (Exception e7) {
                e = e7;
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                httpURLConnection.setInstanceFollowRedirects(false);
                if (TextUtils.isEmpty(this.f66169d)) {
                    httpURLConnection.addRequestProperty(RequestParamsUtils.USER_AGENT_KEY, this.f66169d);
                }
                String str = "bytes=" + this.f66171f + "-";
                if (this.f66172g > 0) {
                    str = "bytes=" + this.f66171f + "-" + this.f66172g;
                }
                httpURLConnection.setRequestProperty("Range", str);
                if (m76861b()) {
                    try {
                        httpURLConnection.disconnect();
                        return;
                    } catch (Throwable th4) {
                        th4.getMessage();
                        return;
                    }
                }
                long j = 0;
                if (this.f66170e <= 0) {
                    this.f66170e = 60000L;
                }
                httpURLConnection.setConnectTimeout((int) this.f66170e);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200 && responseCode != 206) {
                    ((C17899y) this.f66174i).m76865a(1, "statusCode=" + responseCode + TextNode.PADDING_TEXT + httpURLConnection.getResponseMessage());
                    try {
                        httpURLConnection.disconnect();
                        return;
                    } catch (Throwable th5) {
                        th5.getMessage();
                        return;
                    }
                }
                if (!m76861b()) {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.f66168c, "rws");
                    randomAccessFile.seek(this.f66173h);
                    byte[] bArr = new byte[1048576];
                    while (true) {
                        int i3 = bufferedInputStream.read(bArr, 0, 1048576);
                        if (i3 == -1) {
                            randomAccessFile.close();
                            bufferedInputStream.close();
                            ((C17899y) this.f66174i).m76862a();
                            httpURLConnection.disconnect();
                            break;
                        }
                        if (m76861b()) {
                            try {
                                httpURLConnection.disconnect();
                                return;
                            } catch (Throwable th6) {
                                th6.getMessage();
                                return;
                            }
                        }
                        randomAccessFile.write(bArr, 0, i3);
                        j += (long) i3;
                        ((C17899y) this.f66174i).m76864a(this.f66166a, this.f66173h, j);
                    }
                } else {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th7) {
                        th7.getMessage();
                    }
                }
            } catch (OutOfMemoryError e8) {
                e = e8;
                httpURLConnection2 = httpURLConnection;
                ((C17899y) this.f66174i).m76865a(3, "OutOfMemoryError: " + e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (StackOverflowError e9) {
                e = e9;
                httpURLConnection2 = httpURLConnection;
                ((C17899y) this.f66174i).m76865a(3, "StackOverflowError: " + e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Error e10) {
                e = e10;
                httpURLConnection2 = httpURLConnection;
                ((C17899y) this.f66174i).m76865a(3, "Error: " + e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (ConnectException e11) {
                e = e11;
                httpURLConnection2 = httpURLConnection;
                ((C17899y) this.f66174i).m76865a(4, "ConnectException: " + e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (SocketTimeoutException e12) {
                e = e12;
                httpURLConnection2 = httpURLConnection;
                ((C17899y) this.f66174i).m76865a(2, "SocketTimeoutException: " + e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (ConnectTimeoutException e13) {
                e = e13;
                httpURLConnection2 = httpURLConnection;
                ((C17899y) this.f66174i).m76865a(2, "ConnectTimeoutException: " + e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Exception e14) {
                e = e14;
                httpURLConnection2 = httpURLConnection;
                ((C17899y) this.f66174i).m76865a(3, "Exception: " + e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Throwable th8) {
                th = th8;
                httpURLConnection2 = httpURLConnection;
                ((C17899y) this.f66174i).m76865a(3, "Throwable: " + th.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            }
        } catch (Throwable th9) {
            th9.getMessage();
        }
    }
}
