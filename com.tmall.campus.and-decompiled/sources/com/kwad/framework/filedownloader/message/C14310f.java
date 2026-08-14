package com.kwad.framework.filedownloader.message;

import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.download.C14279d;
import com.kwad.framework.filedownloader.message.AbstractC14308d;
import com.kwad.framework.filedownloader.message.AbstractC14312h;
import com.kwad.framework.filedownloader.message.InterfaceC14305a;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.f */
/* JADX INFO: loaded from: classes5.dex */
public class C14310f {
    /* JADX INFO: renamed from: a */
    public static MessageSnapshot m65983a(int i, File file, boolean z) {
        long length = file.length();
        if (length > 2147483647L) {
            if (z) {
                return new AbstractC14308d.a(i, true, length);
            }
            return new AbstractC14308d.b(i, true, length);
        }
        if (z) {
            return new AbstractC14312h.a(i, true, (int) length);
        }
        return new AbstractC14312h.b(i, true, (int) length);
    }

    /* JADX INFO: renamed from: a */
    public static MessageSnapshot m65981a(int i, long j, long j2, boolean z) {
        if (j2 > 2147483647L) {
            if (z) {
                return new AbstractC14308d.i(i, j, j2);
            }
            return new AbstractC14308d.j(i, j, j2);
        }
        if (z) {
            return new AbstractC14312h.i(i, (int) j, (int) j2);
        }
        return new AbstractC14312h.j(i, (int) j, (int) j2);
    }

    /* JADX INFO: renamed from: a */
    public static MessageSnapshot m65982a(int i, long j, Throwable th) {
        if (j > 2147483647L) {
            return new AbstractC14308d.d(i, j, th);
        }
        return new AbstractC14312h.d(i, (int) j, th);
    }

    /* JADX INFO: renamed from: e */
    public static MessageSnapshot m65984e(InterfaceC14253a interfaceC14253a) {
        if (interfaceC14253a.mo65575AN()) {
            return new AbstractC14308d.e(interfaceC14253a.getId(), interfaceC14253a.mo65566AE(), interfaceC14253a.mo65568AG());
        }
        return new AbstractC14312h.e(interfaceC14253a.getId(), interfaceC14253a.getSmallFileSoFarBytes(), interfaceC14253a.getSmallFileTotalBytes());
    }

    /* JADX INFO: renamed from: t */
    public static MessageSnapshot m65985t(MessageSnapshot messageSnapshot) {
        if (messageSnapshot.mo65974AH() != -3) {
            throw new IllegalStateException(C14294f.m65906c("take block completed snapshot, must has already be completed. %d %d", Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.mo65974AH())));
        }
        return new InterfaceC14305a.a(messageSnapshot);
    }

    /* JADX INFO: renamed from: a */
    public static MessageSnapshot m65980a(byte b, C14272c c14272c, C14279d.a aVar) {
        MessageSnapshot bVar;
        IllegalStateException illegalStateException;
        int id = c14272c.getId();
        if (b == -4) {
            throw new IllegalStateException(C14294f.m65906c("please use #catchWarn instead %d", Integer.valueOf(id)));
        }
        if (b != -3) {
            if (b != -1) {
                if (b == 1) {
                    if (c14272c.m65718AN()) {
                        return new AbstractC14308d.f(id, c14272c.m65720CX(), c14272c.getTotal());
                    }
                    return new AbstractC14312h.f(id, (int) c14272c.m65720CX(), (int) c14272c.getTotal());
                }
                if (b == 2) {
                    String filename = c14272c.m65716AB() ? c14272c.getFilename() : null;
                    if (c14272c.m65718AN()) {
                        return new AbstractC14308d.c(id, aVar.m65830CC(), c14272c.getTotal(), c14272c.m65721CY(), filename);
                    }
                    return new AbstractC14312h.c(id, aVar.m65830CC(), (int) c14272c.getTotal(), c14272c.m65721CY(), filename);
                }
                if (b == 3) {
                    if (c14272c.m65718AN()) {
                        return new AbstractC14308d.g(id, c14272c.m65720CX());
                    }
                    return new AbstractC14312h.g(id, (int) c14272c.m65720CX());
                }
                if (b != 5) {
                    if (b == 6) {
                        return new MessageSnapshot.C14304b(id);
                    }
                    String strM65906c = C14294f.m65906c("it can't takes a snapshot for the task(%s) when its status is %d,", c14272c, Byte.valueOf(b));
                    C14292d.m65881d(C14310f.class, "it can't takes a snapshot for the task(%s) when its status is %d,", c14272c, Byte.valueOf(b));
                    if (aVar.getException() != null) {
                        illegalStateException = new IllegalStateException(strM65906c, aVar.getException());
                    } else {
                        illegalStateException = new IllegalStateException(strM65906c);
                    }
                    if (c14272c.m65718AN()) {
                        return new AbstractC14308d.d(id, c14272c.m65720CX(), illegalStateException);
                    }
                    return new AbstractC14312h.d(id, (int) c14272c.m65720CX(), illegalStateException);
                }
                if (c14272c.m65718AN()) {
                    bVar = new AbstractC14308d.h(id, c14272c.m65720CX(), aVar.getException(), aVar.m65829AL());
                } else {
                    bVar = new AbstractC14312h.h(id, (int) c14272c.m65720CX(), aVar.getException(), aVar.m65829AL());
                }
            } else if (c14272c.m65718AN()) {
                bVar = new AbstractC14308d.d(id, c14272c.m65720CX(), aVar.getException());
            } else {
                bVar = new AbstractC14312h.d(id, (int) c14272c.m65720CX(), aVar.getException());
            }
        } else if (c14272c.m65718AN()) {
            bVar = new AbstractC14308d.b(id, false, c14272c.getTotal());
        } else {
            bVar = new AbstractC14312h.b(id, false, (int) c14272c.getTotal());
        }
        return bVar;
    }
}
