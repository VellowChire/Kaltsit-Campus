package com.kwad.library.solder.lib.ext;

import android.os.Build;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.ext.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14371c {
    private final int aEM;
    private final String aFa;
    private final String aFb;
    private final String aFc;
    private final String aFd;
    private final String aFe;
    private final String aFf;
    private final String aFg;
    private final boolean aFh;
    private final boolean aFi;
    private final boolean aFj;
    private ExecutorService aFk;
    private String aFl;
    private byte[] aFm;
    private boolean aFn;
    private int aFo;

    public /* synthetic */ C14371c(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, byte[] bArr, boolean z3, boolean z4, ExecutorService executorService, int i2, byte b) {
        this(z, z2, str, str2, str3, str4, str5, str6, str7, i, str8, bArr, z3, z4, executorService, i2);
    }

    private C14371c(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, byte[] bArr, boolean z3, boolean z4, ExecutorService executorService, int i2) {
        this.aEM = i;
        this.aFa = str2;
        this.aFb = str3;
        this.aFc = str4;
        this.aFd = str5;
        this.aFe = str6;
        this.aFf = str7;
        this.aFg = str;
        this.aFh = z;
        this.aFi = z2;
        this.aFl = str8;
        this.aFm = bArr;
        this.aFn = z3;
        this.aFj = z4;
        this.aFk = executorService;
        this.aFo = i2;
    }

    public final int getRetryCount() {
        return this.aEM;
    }

    /* JADX INFO: renamed from: El */
    public final int m66231El() {
        return this.aFo;
    }

    /* JADX INFO: renamed from: Em */
    public final String m66232Em() {
        return this.aFa;
    }

    /* JADX INFO: renamed from: En */
    public final String m66233En() {
        return this.aFb;
    }

    /* JADX INFO: renamed from: Eo */
    public final String m66234Eo() {
        return this.aFc;
    }

    /* JADX INFO: renamed from: Ep */
    public final String m66235Ep() {
        return this.aFd;
    }

    /* JADX INFO: renamed from: Eq */
    public final String m66236Eq() {
        return this.aFe;
    }

    /* JADX INFO: renamed from: Er */
    public final String m66237Er() {
        return this.aFf;
    }

    /* JADX INFO: renamed from: Es */
    public final boolean m66238Es() {
        return this.aFi;
    }

    /* JADX INFO: renamed from: Et */
    public final boolean m66239Et() {
        return this.aFj;
    }

    /* JADX INFO: renamed from: Eu */
    public final ExecutorService m66240Eu() {
        return this.aFk;
    }

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.ext.c$a */
    public static class a {
        private static final String aFp;
        private String aFg;
        private boolean aFj;
        private ExecutorService aFk;
        private String aFl;
        private byte[] aFm;
        private boolean aFn;
        private int aFq;
        private int aEM = 3;
        private String aFa = "sodler";
        private String aFb = "code-cache";
        private String aFc = "lib";
        private String aFd = "temp";
        private String aFf = aFp;
        private String aFe = ".tmp";
        private boolean aFi = false;
        private boolean aFh = false;

        static {
            aFp = m66241Ev() ? "base-1_apk" : "base-1.apk";
        }

        /* JADX INFO: renamed from: Ev */
        private static boolean m66241Ev() {
            int i = Build.VERSION.SDK_INT;
            return i == 30 || i == 31 || i == 32;
        }

        /* JADX INFO: renamed from: cI */
        public final a m66246cI(@NonNull String str) {
            this.aFa = str;
            return this;
        }

        /* JADX INFO: renamed from: di */
        public final a m66247di(int i) {
            if (i > 0) {
                this.aEM = i;
            }
            return this;
        }

        /* JADX INFO: renamed from: bz */
        public final a m66245bz(boolean z) {
            this.aFn = false;
            return this;
        }

        /* JADX INFO: renamed from: bA */
        public final a m66244bA(boolean z) {
            this.aFj = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m66243a(ExecutorService executorService) {
            this.aFk = executorService;
            return this;
        }

        /* JADX INFO: renamed from: dj */
        public final a m66248dj(int i) {
            this.aFq = i;
            return this;
        }

        /* JADX INFO: renamed from: Ew */
        public final C14371c m66242Ew() {
            return new C14371c(this.aFh, this.aFi, this.aFg, this.aFa, this.aFb, this.aFc, this.aFd, this.aFe, this.aFf, this.aEM, this.aFl, this.aFm, this.aFn, this.aFj, this.aFk, this.aFq, (byte) 0);
        }
    }
}
