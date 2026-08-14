package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.InterfaceC14318s;
import com.kwad.framework.filedownloader.message.MessageSnapshot;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.x */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14332x extends InterfaceC14318s.a {

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.x$a */
    public interface a {
        /* JADX INFO: renamed from: Bf */
        InterfaceC14328t mo65696Bf();

        /* JADX INFO: renamed from: a */
        boolean mo65699a(MessageSnapshot messageSnapshot);

        /* JADX INFO: renamed from: b */
        boolean mo65700b(MessageSnapshot messageSnapshot);

        /* JADX INFO: renamed from: c */
        boolean mo65701c(MessageSnapshot messageSnapshot);

        /* JADX INFO: renamed from: d */
        boolean mo65702d(MessageSnapshot messageSnapshot);

        /* JADX INFO: renamed from: n */
        MessageSnapshot mo65703n(Throwable th);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.x$b */
    public interface b {
        void start();
    }

    /* JADX INFO: renamed from: AH */
    byte mo65692AH();

    /* JADX INFO: renamed from: AJ */
    Throwable mo65693AJ();

    /* JADX INFO: renamed from: AL */
    int mo65694AL();

    /* JADX INFO: renamed from: AN */
    boolean mo65695AN();

    /* JADX INFO: renamed from: Bg */
    void mo65697Bg();

    /* JADX INFO: renamed from: Bh */
    long mo65698Bh();

    void free();

    long getStatusUpdateTime();

    long getTotalBytes();

    boolean pause();

    void reset();
}
