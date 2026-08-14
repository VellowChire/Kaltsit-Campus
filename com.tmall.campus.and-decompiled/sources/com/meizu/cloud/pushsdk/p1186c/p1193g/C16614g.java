package com.meizu.cloud.pushsdk.p1186c.p1193g;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C16614g {

    /* JADX INFO: renamed from: a */
    public static final Logger f61840a = Logger.getLogger(C16614g.class.getName());

    /* JADX INFO: renamed from: a */
    public static InterfaceC16610c m72749a(InterfaceC16619l interfaceC16619l) {
        if (interfaceC16619l != null) {
            return new C16615h(interfaceC16619l);
        }
        throw new IllegalArgumentException("sink == null");
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16611d m72750a(InterfaceC16620m interfaceC16620m) {
        if (interfaceC16620m != null) {
            return new C16616i(interfaceC16620m);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16619l m72751a(OutputStream outputStream) {
        return m72752a(outputStream, new C16621n());
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16619l m72752a(final OutputStream outputStream, final C16621n c16621n) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (c16621n != null) {
            return new InterfaceC16619l() { // from class: com.meizu.cloud.pushsdk.c.g.g.1
                @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l
                /* JADX INFO: renamed from: a */
                public void mo72698a(C16609b c16609b, long j) throws IOException {
                    C16622o.m72768a(c16609b.f61832b, 0L, j);
                    while (j > 0) {
                        c16621n.mo72767a();
                        C16617j c16617j = c16609b.f61831a;
                        int iMin = (int) Math.min(j, c16617j.f61854c - c16617j.f61853b);
                        outputStream.write(c16617j.f61852a, c16617j.f61853b, iMin);
                        int i = c16617j.f61853b + iMin;
                        c16617j.f61853b = i;
                        long j2 = iMin;
                        j -= j2;
                        c16609b.f61832b -= j2;
                        if (i == c16617j.f61854c) {
                            c16609b.f61831a = c16617j.m72760a();
                            C16618k.m72766a(c16617j);
                        }
                    }
                }

                @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l, java.io.Closeable, java.lang.AutoCloseable, com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m
                public void close() throws IOException {
                    outputStream.close();
                }

                @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l, java.io.Flushable
                public void flush() throws IOException {
                    outputStream.flush();
                }

                public String toString() {
                    return "sink(" + outputStream + ")";
                }
            };
        }
        throw new IllegalArgumentException("timeout == null");
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16620m m72753a(File file) throws FileNotFoundException {
        if (file != null) {
            return m72754a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16620m m72754a(InputStream inputStream) {
        return m72755a(inputStream, new C16621n());
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16620m m72755a(final InputStream inputStream, final C16621n c16621n) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (c16621n != null) {
            return new InterfaceC16620m() { // from class: com.meizu.cloud.pushsdk.c.g.g.2
                @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m
                /* JADX INFO: renamed from: b */
                public long mo72714b(C16609b c16609b, long j) throws IOException {
                    if (j < 0) {
                        throw new IllegalArgumentException("byteCount < 0: " + j);
                    }
                    if (j == 0) {
                        return 0L;
                    }
                    c16621n.mo72767a();
                    C16617j c16617jM72725c = c16609b.m72725c(1);
                    int i = inputStream.read(c16617jM72725c.f61852a, c16617jM72725c.f61854c, (int) Math.min(j, 2048 - c16617jM72725c.f61854c));
                    if (i == -1) {
                        return -1L;
                    }
                    c16617jM72725c.f61854c += i;
                    long j2 = i;
                    c16609b.f61832b += j2;
                    return j2;
                }

                @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m, java.lang.AutoCloseable
                public void close() throws IOException {
                    inputStream.close();
                }

                public String toString() {
                    return "source(" + inputStream + ")";
                }
            };
        }
        throw new IllegalArgumentException("timeout == null");
    }
}
