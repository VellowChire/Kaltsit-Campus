package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.byazt.kw.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public final class C8741l {

    /* JADX INFO: renamed from: vf */
    public static final Logger f38785vf = Logger.getLogger(C8741l.class.getName());

    private C8741l() {
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8738i m40578vf(InterfaceC8747tn interfaceC8747tn) {
        return new C8737h(interfaceC8747tn);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8734dt m40577vf(InterfaceC8739jq interfaceC8739jq) {
        return new C8740ju(interfaceC8739jq);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8739jq m40580vf(OutputStream outputStream) {
        return m40581vf(outputStream, new C8732c());
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC8739jq m40581vf(final OutputStream outputStream, final C8732c c8732c) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (c8732c == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new InterfaceC8739jq() { // from class: com.byazt.kw.l.1
            @Override // com.byazt.p492kw.InterfaceC8739jq
            /* JADX INFO: renamed from: a_ */
            public void mo26979a_(C8746t c8746t, long j) throws IOException {
                try {
                    C8744ot.m40598vf(c8746t.f38803a, 0L, j);
                    while (j > 0) {
                        c8732c.mo40510mj();
                        C8742lg c8742lg = c8746t.f38804vf;
                        int iMin = (int) Math.min(j, c8742lg.f38795t - c8742lg.f38791a);
                        outputStream.write(c8742lg.f38796vf, c8742lg.f38791a, iMin);
                        int i = c8742lg.f38791a + iMin;
                        c8742lg.f38791a = i;
                        long j2 = iMin;
                        j -= j2;
                        c8746t.f38803a -= j2;
                        if (i == c8742lg.f38795t) {
                            c8746t.f38804vf = c8742lg.m40589a();
                            C8745qa.m40602vf(c8742lg);
                        }
                    }
                } catch (IOException | Exception unused) {
                }
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
            public void flush() throws IOException {
                outputStream.flush();
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                outputStream.close();
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq
            /* JADX INFO: renamed from: vf */
            public C8732c mo40572vf() {
                return c8732c;
            }

            public String toString() {
                return "sink(" + outputStream + ")";
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8739jq m40582vf(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        C8748vf c8748vfM40576t = m40576t(socket);
        return c8748vfM40576t.m40639vf(m40581vf(socket.getOutputStream(), c8748vfM40576t));
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8747tn m40584vf(InputStream inputStream) {
        return m40585vf(inputStream, new C8732c());
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceC8747tn m40585vf(final InputStream inputStream, final C8732c c8732c) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (c8732c == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new InterfaceC8747tn() { // from class: com.byazt.kw.l.2
            @Override // com.byazt.p492kw.InterfaceC8747tn
            /* JADX INFO: renamed from: vf */
            public long mo35050vf(C8746t c8746t, long j) throws IOException {
                if (j < 0) {
                    throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
                }
                if (j == 0) {
                    return 0L;
                }
                try {
                    c8732c.mo40510mj();
                    C8742lg c8742lgM40615i = c8746t.m40615i(1);
                    int i = inputStream.read(c8742lgM40615i.f38796vf, c8742lgM40615i.f38795t, (int) Math.min(j, 8192 - c8742lgM40615i.f38795t));
                    if (i == -1) {
                        return -1L;
                    }
                    c8742lgM40615i.f38795t += i;
                    long j2 = i;
                    c8746t.f38803a += j2;
                    return j2;
                } catch (AssertionError e) {
                    if (C8741l.m40586vf(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                } catch (Throwable th) {
                    throw new IOException(th.getMessage());
                }
            }

            @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                inputStream.close();
            }

            @Override // com.byazt.p492kw.InterfaceC8747tn
            /* JADX INFO: renamed from: vf */
            public C8732c mo35051vf() {
                return c8732c;
            }

            public String toString() {
                return "source(" + inputStream + ")";
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8747tn m40583vf(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return m40584vf(new FileInputStream(file));
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8739jq m40573a(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return m40580vf(new FileOutputStream(file));
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC8739jq m40575t(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return m40580vf(new FileOutputStream(file, true));
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8739jq m40579vf() {
        return new InterfaceC8739jq() { // from class: com.byazt.kw.l.3
            @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
            public void flush() throws IOException {
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq
            /* JADX INFO: renamed from: a_ */
            public void mo26979a_(C8746t c8746t, long j) throws IOException {
                c8746t.mo40570y(j);
            }

            @Override // com.byazt.p492kw.InterfaceC8739jq
            /* JADX INFO: renamed from: vf */
            public C8732c mo40572vf() {
                return C8732c.f38766t;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8747tn m40574a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        C8748vf c8748vfM40576t = m40576t(socket);
        return c8748vfM40576t.m40640vf(m40585vf(socket.getInputStream(), c8748vfM40576t));
    }

    /* JADX INFO: renamed from: t */
    private static C8748vf m40576t(final Socket socket) {
        return new C8748vf() { // from class: com.byazt.kw.l.4
            @Override // com.byazt.p492kw.C8748vf
            /* JADX INFO: renamed from: a */
            public IOException mo40587a(IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // com.byazt.p492kw.C8748vf
            /* JADX INFO: renamed from: m_ */
            public void mo40588m_() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (C8741l.m40586vf(e)) {
                        C8741l.f38785vf.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    C8741l.f38785vf.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40586vf(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
