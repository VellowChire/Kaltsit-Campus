package com.anythink.core.common.p157m.p158a.p159a;

import android.os.Build;
import com.anythink.core.common.p157m.p158a.AbstractC4867k;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.anythink.core.common.m.a.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4854c extends AbstractC4867k {

    /* JADX INFO: renamed from: a */
    private final HttpURLConnection f14875a;

    /* JADX INFO: renamed from: b */
    private final InputStream f14876b;

    public C4854c(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.f14875a = httpURLConnection;
        this.f14876b = inputStream;
    }

    @Override // com.anythink.core.common.p157m.p158a.AbstractC4867k
    /* JADX INFO: renamed from: a */
    public final long mo11562a() {
        try {
            if (this.f14876b == null || Build.VERSION.SDK_INT < 33) {
                return 0L;
            }
            return r0.readAllBytes().length;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.anythink.core.common.p157m.p158a.AbstractC4867k
    /* JADX INFO: renamed from: b */
    public final String mo11563b() {
        return m11561a(false);
    }

    @Override // com.anythink.core.common.p157m.p158a.AbstractC4867k
    /* JADX INFO: renamed from: c */
    public final String mo11564c() {
        return m11561a(true);
    }

    /* JADX INFO: renamed from: a */
    private String m11561a(boolean z) throws Throwable {
        InputStreamReader inputStreamReader;
        if (this.f14876b == null) {
            try {
                HttpURLConnection httpURLConnection = this.f14875a;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    return "";
                }
                return "";
            } catch (Throwable unused) {
                return "";
            }
        }
        BufferedReader bufferedReader = null;
        try {
            inputStreamReader = new InputStreamReader(this.f14876b);
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            sb.append(line);
                            if (z) {
                                sb.append('\n');
                            }
                        } else {
                            try {
                                break;
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    bufferedReader2.close();
                    try {
                        inputStreamReader.close();
                    } catch (Throwable unused3) {
                    }
                    try {
                        InputStream inputStream = this.f14876b;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        HttpURLConnection httpURLConnection2 = this.f14875a;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    } catch (Throwable unused4) {
                    }
                    return sb.toString();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (Throwable unused6) {
                        }
                    }
                    try {
                        InputStream inputStream2 = this.f14876b;
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        HttpURLConnection httpURLConnection3 = this.f14875a;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                            throw th;
                        }
                        throw th;
                    } catch (Throwable unused7) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamReader = null;
        }
    }
}
