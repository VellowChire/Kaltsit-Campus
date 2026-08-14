package com.anythink.core.common.p164n.p179c;

import com.anythink.core.common.p164n.p179c.C5035a.AnonymousClass1;
import com.anythink.core.common.p164n.p179c.C5035a.AnonymousClass2;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5048n {

    /* JADX INFO: renamed from: a */
    static final Logger f16624a = Logger.getLogger(C5048n.class.getName());

    private C5048n() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5039e m13228a(InterfaceC5057w interfaceC5057w) {
        return new C5052r(interfaceC5057w);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5038d m13227a(InterfaceC5056v interfaceC5056v) {
        return new C5051q(interfaceC5056v);
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC5056v m13230a(OutputStream outputStream) {
        return m13231a(outputStream, new C5058x());
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC5056v m13231a(final OutputStream outputStream, final C5058x c5058x) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (c5058x == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new InterfaceC5056v() { // from class: com.anythink.core.common.n.c.n.1
            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
            /* JADX INFO: renamed from: a */
            public final void mo11955a(C5037c c5037c, long j) throws IOException {
                C5059y.m13265a(c5037c.f16580c, 0L, j);
                while (j > 0) {
                    c5058x.mo13216g();
                    C5053s c5053s = c5037c.f16579b;
                    int iMin = (int) Math.min(j, c5053s.f16650e - c5053s.f16649d);
                    outputStream.write(c5053s.f16648c, c5053s.f16649d, iMin);
                    int i = c5053s.f16649d + iMin;
                    c5053s.f16649d = i;
                    long j2 = iMin;
                    j -= j2;
                    c5037c.f16580c -= j2;
                    if (i == c5053s.f16650e) {
                        c5037c.f16579b = c5053s.m13252c();
                        C5054t.m13255a(c5053s);
                    }
                }
            }

            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
            public final void flush() throws IOException {
                outputStream.flush();
            }

            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                outputStream.close();
            }

            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
            /* JADX INFO: renamed from: a */
            public final C5058x mo12194a() {
                return c5058x;
            }

            public final String toString() {
                return "sink(" + outputStream + ")";
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5056v m13232a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        C5035a c5035aM13241c = m13241c(socket);
        return c5035aM13241c.new AnonymousClass1(m13231a(socket.getOutputStream(), c5035aM13241c));
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5057w m13234a(InputStream inputStream) {
        return m13235a(inputStream, new C5058x());
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC5057w m13235a(final InputStream inputStream, final C5058x c5058x) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (c5058x == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new InterfaceC5057w() { // from class: com.anythink.core.common.n.c.n.2
            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
            /* JADX INFO: renamed from: a_ */
            public final long mo11903a_(C5037c c5037c, long j) throws IOException {
                if (j < 0) {
                    throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
                }
                if (j == 0) {
                    return 0L;
                }
                try {
                    c5058x.mo13216g();
                    C5053s c5053sM13109g = c5037c.m13109g(1);
                    int i = inputStream.read(c5053sM13109g.f16648c, c5053sM13109g.f16650e, (int) Math.min(j, 8192 - c5053sM13109g.f16650e));
                    if (i == -1) {
                        return -1L;
                    }
                    c5053sM13109g.f16650e += i;
                    long j2 = i;
                    c5037c.f16580c += j2;
                    return j2;
                } catch (AssertionError e) {
                    if (C5048n.m13237a(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            }

            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                inputStream.close();
            }

            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
            /* JADX INFO: renamed from: a */
            public final C5058x mo11902a() {
                return c5058x;
            }

            public final String toString() {
                return "source(" + inputStream + ")";
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5057w m13233a(File file) {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return m13234a(new FileInputStream(file));
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC5057w m13236a(Path path, OpenOption... openOptionArr) {
        if (path == null) {
            throw new IllegalArgumentException("path == null");
        }
        return m13234a(Files.newInputStream(path, openOptionArr));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5056v m13238b(File file) {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return m13230a(new FileOutputStream(file));
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5056v m13242c(File file) {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return m13230a(new FileOutputStream(file, true));
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC5056v m13239b(Path path, OpenOption... openOptionArr) {
        if (path == null) {
            throw new IllegalArgumentException("path == null");
        }
        return m13230a(Files.newOutputStream(path, openOptionArr));
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5056v m13229a() {
        return new InterfaceC5056v() { // from class: com.anythink.core.common.n.c.n.3
            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
            public final void flush() {
            }

            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
            /* JADX INFO: renamed from: a */
            public final void mo11955a(C5037c c5037c, long j) throws EOFException {
                c5037c.mo13117i(j);
            }

            @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
            /* JADX INFO: renamed from: a */
            public final C5058x mo12194a() {
                return C5058x.f16660c;
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5057w m13240b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        C5035a c5035aM13241c = m13241c(socket);
        return c5035aM13241c.new AnonymousClass2(m13235a(socket.getInputStream(), c5035aM13241c));
    }

    /* JADX INFO: renamed from: c */
    private static C5035a m13241c(final Socket socket) {
        return new C5035a() { // from class: com.anythink.core.common.n.c.n.4
            @Override // com.anythink.core.common.p164n.p179c.C5035a
            /* JADX INFO: renamed from: a */
            public final IOException mo12340a(IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // com.anythink.core.common.p164n.p179c.C5035a
            /* JADX INFO: renamed from: a */
            public final void mo12064a() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (C5048n.m13237a(e)) {
                        C5048n.f16624a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    C5048n.f16624a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13237a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
