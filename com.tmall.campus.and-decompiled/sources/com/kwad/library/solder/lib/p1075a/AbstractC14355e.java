package com.kwad.library.solder.lib.p1075a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1077c.C14362a;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.a.e */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14355e<P extends AbstractC14351a> {
    protected String aDT;
    protected int aEM;
    protected String aEO;
    protected String aEP;
    protected boolean aEQ;
    protected P aER;
    protected InterfaceC14370b aES;
    protected Throwable aET;
    protected String aEU;
    protected boolean aEV;
    protected long aEW;
    protected String aEX;
    protected List<C14362a> aEY;
    protected C14363b aEZ;
    protected InterfaceC14354d aEt;
    protected String mDownloadUrl;
    protected String mVersion;
    protected int mState = -1;
    protected int aEL = 0;
    private final byte[] aEI = new byte[0];
    protected StringBuffer aEN = new StringBuffer(String.valueOf(-1));

    /* JADX INFO: renamed from: cH */
    public abstract P mo66185cH(String str);

    public AbstractC14355e(C14363b c14363b) {
        this.aEZ = c14363b;
        this.aDT = c14363b.aFr;
        this.mVersion = c14363b.version;
        this.aEX = c14363b.aFu;
        this.aEV = c14363b.aEV;
        this.aEU = c14363b.aEU;
        this.aEW = c14363b.aFt;
        this.mDownloadUrl = c14363b.aFs;
    }

    public final String getVersion() {
        return this.mVersion;
    }

    /* JADX INFO: renamed from: cB */
    public final void m66181cB(String str) {
        this.mVersion = str;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC14355e m66178a(InterfaceC14354d interfaceC14354d) {
        this.aEt = interfaceC14354d;
        return this;
    }

    /* JADX INFO: renamed from: DX */
    public final InterfaceC14354d m66164DX() {
        return this.aEt;
    }

    public final int getState() {
        int i;
        synchronized (this.aEI) {
            i = this.mState;
        }
        return i;
    }

    /* JADX INFO: renamed from: DY */
    public final String m66165DY() {
        return this.aEN.toString();
    }

    /* JADX INFO: renamed from: dg */
    public final AbstractC14355e m66186dg(int i) {
        synchronized (this.aEI) {
            this.mState = i;
        }
        return m66182cE(String.valueOf(i));
    }

    public final void cancel() {
        synchronized (this.aEI) {
            m66186dg(0);
        }
    }

    public final boolean isCanceled() {
        return this.mState == 0;
    }

    /* JADX INFO: renamed from: cE */
    public final AbstractC14355e m66182cE(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.aEN;
            stringBuffer.append(" --> ");
            stringBuffer.append(str);
        }
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: DZ */
    public final Throwable m66166DZ() {
        return this.aET;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC14355e m66188q(@NonNull Throwable th) {
        this.aET = th;
        return m66182cE(th.getLocalizedMessage());
    }

    /* JADX INFO: renamed from: Ea */
    public final boolean m66167Ea() {
        m66186dg(-1);
        this.aEY = null;
        int i = this.aEL + 1;
        this.aEL = i;
        return i <= this.aEM;
    }

    /* JADX INFO: renamed from: dh */
    public final void m66187dh(int i) {
        if (i > 0) {
            this.aEM = i;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: Eb */
    public final String m66168Eb() {
        return this.aDT;
    }

    /* JADX INFO: renamed from: Ec */
    public final boolean m66169Ec() {
        return this.aEQ;
    }

    /* JADX INFO: renamed from: Ed */
    public final int m66170Ed() {
        return this.aEL;
    }

    @Nullable
    /* JADX INFO: renamed from: Ee */
    public final String m66171Ee() {
        if (!TextUtils.isEmpty(this.aEO)) {
            return this.aEO;
        }
        return this.aEP;
    }

    /* JADX INFO: renamed from: cF */
    public final void m66183cF(String str) {
        this.aEO = str;
    }

    /* JADX INFO: renamed from: cG */
    public final void m66184cG(String str) {
        this.aEP = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m66180c(P p) {
        this.aER = p;
    }

    @Nullable
    /* JADX INFO: renamed from: Ef */
    public final InterfaceC14370b m66172Ef() {
        return this.aES;
    }

    /* JADX INFO: renamed from: a */
    public final void m66179a(InterfaceC14370b interfaceC14370b) {
        this.aES = interfaceC14370b;
    }

    /* JADX INFO: renamed from: Eg */
    public final boolean m66173Eg() {
        return this.aEV;
    }

    /* JADX INFO: renamed from: Eh */
    public final String m66174Eh() {
        return this.aEU;
    }

    /* JADX INFO: renamed from: Ei */
    public final String m66175Ei() {
        return this.aEX;
    }

    @Nullable
    public final String getDownloadUrl() {
        return this.mDownloadUrl;
    }

    /* JADX INFO: renamed from: Ej */
    public final C14363b m66176Ej() {
        return this.aEZ;
    }

    /* JADX INFO: renamed from: Ek */
    public final List<C14362a> m66177Ek() {
        String strM66168Eb = m66168Eb();
        if (!TextUtils.isEmpty(strM66168Eb) && this.aEY == null) {
            this.aEY = m66163b(strM66168Eb, getVersion(), m66175Ei());
        }
        return this.aEY;
    }

    /* JADX INFO: renamed from: b */
    private List<C14362a> m66163b(String str, String str2, String str3) {
        String[] list;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(this.aEt.mo66161DN().mo66154cx(str));
            if (file.exists() && (list = file.list()) != null && list.length != 0) {
                for (String str4 : list) {
                    if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str2) && str2.equals(str4)) {
                        if (this.aEt.mo66161DN().mo66151a(str, str4, str3)) {
                            C14362a c14362a = new C14362a();
                            c14362a.aFr = str;
                            c14362a.version = str4;
                            c14362a.f59555un = true;
                            arrayList.add(c14362a);
                        } else {
                            this.aEt.mo66161DN().mo66149G(str, str4);
                        }
                    } else {
                        this.aEt.mo66161DN().mo66149G(str, str4);
                    }
                }
                Collections.sort(arrayList);
            }
        }
        return arrayList;
    }

    @NonNull
    public String toString() {
        return "PluginRequest{mId='" + this.aDT + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
