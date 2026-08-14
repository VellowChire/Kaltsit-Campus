package com.byazt.p389gj;

import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.C7892fo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.byazt.gj.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 57, 120})
public class C7980mj extends AbstractC7890cz {

    /* JADX INFO: renamed from: a */
    public InputStream f34486a;

    /* JADX INFO: renamed from: vf */
    public HttpURLConnection f34487vf;

    public C7980mj(HttpURLConnection httpURLConnection) throws IOException {
        this.f34487vf = httpURLConnection;
        this.f34486a = new C7979i(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: vf */
    public long mo34899vf() {
        try {
            return this.f34487vf.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: a */
    public String mo34895a() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f34486a));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    stringBuffer.append(line + "\n");
                } else {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.byazt.p378fv.AbstractC7890cz, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f34486a.close();
            this.f34487vf.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: t */
    public InputStream mo34898t() {
        return this.f34486a;
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: dt */
    public byte[] mo34896dt() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (true) {
                try {
                    int i = this.f34486a.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, i);
                } catch (Exception unused) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return new byte[0];
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th;
                }
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (Throwable unused4) {
            }
            return byteArray;
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: i */
    public C7892fo mo34897i() {
        if (this.f34487vf.getContentType() != null) {
            return C7892fo.m34904vf(this.f34487vf.getContentType());
        }
        return null;
    }
}
