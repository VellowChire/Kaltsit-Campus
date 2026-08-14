package com.kwad.components.p890ad.reward.p953m;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.p931k.AbstractC13218a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p943f.C13289a;
import com.kwad.sdk.utils.C15622j;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.m.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13342e {

    /* JADX INFO: renamed from: CK */
    @Nullable
    private C13289a f56826CK;

    /* JADX INFO: renamed from: CL */
    @Nullable
    private C13341d f56827CL;

    /* JADX INFO: renamed from: CM */
    @Nullable
    private C13339b f56828CM;

    /* JADX INFO: renamed from: CN */
    @NonNull
    private AbstractC13218a f56829CN;

    /* JADX INFO: renamed from: uj */
    private C13290g f56832uj;

    /* JADX INFO: renamed from: CJ */
    private int f56825CJ = 0;

    /* JADX INFO: renamed from: CO */
    private int f56830CO = 0;

    /* JADX INFO: renamed from: CP */
    private List<C14012m> f56831CP = new CopyOnWriteArrayList();

    public C13342e(C13290g c13290g) {
        this.f56832uj = c13290g;
        this.f56829CN = new C13338a(c13290g.mAdTemplate);
    }

    /* JADX INFO: renamed from: a */
    public final void m61280a(int i, AbstractC13218a abstractC13218a) {
        this.f56825CJ = i;
        if (i == 1) {
            this.f56827CL = (C13341d) abstractC13218a;
        } else if (i == 2) {
            this.f56826CK = (C13289a) abstractC13218a;
        } else if (i == 3) {
            this.f56828CM = (C13339b) abstractC13218a;
        }
        this.f56829CN = abstractC13218a;
        Iterator<C14012m> it = this.f56831CP.iterator();
        while (it.hasNext()) {
            this.f56829CN.mo60550b(it.next());
        }
        this.f56831CP.clear();
    }

    /* JADX INFO: renamed from: lr */
    private AbstractC13218a m61279lr() {
        return this.f56829CN;
    }

    /* JADX INFO: renamed from: ls */
    public final boolean m61287ls() {
        return this.f56826CK != null;
    }

    /* JADX INFO: renamed from: a */
    public final void m61281a(@Nullable C14012m c14012m) {
        if (m61279lr().mo60551ln()) {
            this.f56831CP.add(c14012m);
        } else {
            m61279lr().mo60550b(c14012m);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m61283b(@Nullable C14012m c14012m) {
        m61279lr().mo60549a(c14012m);
        if (c14012m != null) {
            this.f56831CP.remove(c14012m);
        }
    }

    /* JADX INFO: renamed from: lp */
    public final void m61286lp() {
        C13341d c13341d = this.f56827CL;
        if (c13341d != null) {
            c13341d.m61278lp();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m61282a(C15622j.a aVar) {
        C13341d c13341d = this.f56827CL;
        if (c13341d != null) {
            c13341d.m61275a(aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m61284b(C15622j.a aVar) {
        C13341d c13341d = this.f56827CL;
        if (c13341d != null) {
            c13341d.m61276b(aVar);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: lt */
    public final C13289a m61288lt() {
        return this.f56826CK;
    }

    @Nullable
    /* JADX INFO: renamed from: lu */
    public final C13339b m61289lu() {
        return this.f56828CM;
    }

    /* JADX INFO: renamed from: lo */
    public final void m61285lo() {
        C13341d c13341d = this.f56827CL;
        if (c13341d != null) {
            c13341d.m61277lo();
        } else {
            C13339b c13339b = this.f56828CM;
            if (c13339b != null) {
                c13339b.m61265lo();
            }
        }
        this.f56832uj.m61084gT();
    }

    public final long getPlayDuration() {
        return m61279lr().getPlayDuration();
    }

    public final void skipToEnd() {
        m61279lr().skipToEnd();
    }

    public final void setAudioEnabled(boolean z, boolean z2) {
        this.f56830CO = z ? 2 : 1;
        m61279lr().setAudioEnabled(z, z2);
    }

    public final void resume() {
        int i;
        m61279lr().resume();
        C13289a c13289a = this.f56826CK;
        if (c13289a == null || (i = this.f56830CO) <= 0) {
            return;
        }
        c13289a.setAudioEnabled(i == 2, false);
    }

    public final void pause() {
        m61279lr().pause();
    }

    public final void release() {
        m61279lr().release();
    }
}
