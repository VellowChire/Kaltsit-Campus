package com.kwad.library.solder.lib.p1075a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.C14377i;
import com.kwad.library.solder.lib.ext.C14371c;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.a.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14351a {
    protected File aEE;
    protected String aEF;
    protected String aEG;
    private final String aEJ;
    protected C14363b aEK;
    protected String mVersion;
    private final byte[] aEI = new byte[0];
    private boolean aEH = false;
    protected C14371c aEj = C14377i.m66273DQ().m66280DK();

    /* JADX INFO: renamed from: l */
    public abstract void mo66075l(Context context, String str);

    public AbstractC14351a(String str) {
        this.aEJ = str;
        this.aEF = str;
    }

    public String toString() {
        return "Plugin{, ApkPath = '" + this.aEJ + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC14351a m66143a(@NonNull C14363b c14363b) {
        this.aEK = c14363b;
        return this;
    }

    public final String getVersion() {
        return this.mVersion;
    }

    /* JADX INFO: renamed from: cB */
    public final void m66144cB(String str) {
        this.mVersion = str;
    }

    public final boolean isLoaded() {
        boolean z;
        if (this.aEH) {
            return true;
        }
        synchronized (this.aEI) {
            z = this.aEH;
        }
        return z;
    }

    public final String getId() {
        return this.aEG;
    }

    /* JADX INFO: renamed from: cC */
    public final void m66145cC(String str) {
        this.aEG = str;
    }

    /* JADX INFO: renamed from: DU */
    private void m66140DU() {
        if (this.aEH) {
            return;
        }
        synchronized (this.aEI) {
            this.aEH = true;
        }
    }

    /* JADX INFO: renamed from: DV */
    public final String m66141DV() {
        return this.aEJ;
    }

    /* JADX INFO: renamed from: cD */
    public final void m66146cD(String str) {
        this.aEF = str;
    }

    /* JADX INFO: renamed from: DW */
    public final String m66142DW() {
        C14363b c14363b = this.aEK;
        if (c14363b != null) {
            return c14363b.aFu;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final void m66147q(Context context, String str) {
        mo66075l(context, str);
        m66140DU();
    }
}
