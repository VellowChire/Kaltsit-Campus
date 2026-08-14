package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.InterfaceC14332x;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.a */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14253a {

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.a$a */
    public interface a {
        /* JADX INFO: renamed from: AP */
        InterfaceC14253a mo65591AP();

        /* JADX INFO: renamed from: AQ */
        InterfaceC14332x.a mo65592AQ();

        /* JADX INFO: renamed from: AR */
        int mo65593AR();

        /* JADX INFO: renamed from: AS */
        void mo65594AS();

        /* JADX INFO: renamed from: AT */
        boolean mo65595AT();

        /* JADX INFO: renamed from: AU */
        void mo65596AU();

        /* JADX INFO: renamed from: AV */
        void mo65597AV();

        /* JADX INFO: renamed from: AW */
        boolean mo65598AW();

        /* JADX INFO: renamed from: cq */
        boolean mo65599cq(int i);

        void free();

        boolean isOver();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.a$b */
    public interface b {
        /* JADX INFO: renamed from: AX */
        int mo65600AX();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.a$c */
    public interface c {
        /* JADX INFO: renamed from: AY */
        void mo65601AY();

        void onBegin();
    }

    /* JADX INFO: renamed from: AA */
    int mo65562AA();

    /* JADX INFO: renamed from: AB */
    boolean mo65563AB();

    /* JADX INFO: renamed from: AC */
    AbstractC14297i mo65564AC();

    /* JADX INFO: renamed from: AD */
    int mo65565AD();

    /* JADX INFO: renamed from: AE */
    long mo65566AE();

    /* JADX INFO: renamed from: AF */
    int mo65567AF();

    /* JADX INFO: renamed from: AG */
    long mo65568AG();

    /* JADX INFO: renamed from: AH */
    byte mo65569AH();

    /* JADX INFO: renamed from: AI */
    boolean mo65570AI();

    /* JADX INFO: renamed from: AJ */
    Throwable mo65571AJ();

    /* JADX INFO: renamed from: AK */
    int mo65572AK();

    /* JADX INFO: renamed from: AL */
    int mo65573AL();

    /* JADX INFO: renamed from: AM */
    boolean mo65574AM();

    /* JADX INFO: renamed from: AN */
    boolean mo65575AN();

    /* JADX INFO: renamed from: AO */
    boolean mo65576AO();

    /* JADX INFO: renamed from: Aw */
    b mo65577Aw();

    /* JADX INFO: renamed from: Ax */
    boolean mo65578Ax();

    /* JADX INFO: renamed from: Ay */
    boolean mo65579Ay();

    /* JADX INFO: renamed from: Az */
    int mo65580Az();

    /* JADX INFO: renamed from: a */
    InterfaceC14253a mo65581a(AbstractC14297i abstractC14297i);

    /* JADX INFO: renamed from: bT */
    InterfaceC14253a mo65582bT(String str);

    /* JADX INFO: renamed from: bU */
    InterfaceC14253a mo65583bU(String str);

    /* JADX INFO: renamed from: bs */
    InterfaceC14253a mo65584bs(boolean z);

    /* JADX INFO: renamed from: bt */
    InterfaceC14253a mo65585bt(boolean z);

    /* JADX INFO: renamed from: bu */
    InterfaceC14253a mo65586bu(boolean z);

    /* JADX INFO: renamed from: c */
    InterfaceC14253a mo65587c(String str, boolean z);

    boolean cancel();

    /* JADX INFO: renamed from: cp */
    InterfaceC14253a mo65588cp(int i);

    String getFilename();

    int getId();

    String getPath();

    int getSmallFileSoFarBytes();

    int getSmallFileTotalBytes();

    int getSpeed();

    long getStatusUpdateTime();

    Object getTag();

    String getTargetFilePath();

    String getUrl();

    /* JADX INFO: renamed from: i */
    InterfaceC14253a mo65589i(Object obj);

    boolean isRunning();

    boolean pause();

    int start();

    /* JADX INFO: renamed from: y */
    InterfaceC14253a mo65590y(String str, String str2);
}
