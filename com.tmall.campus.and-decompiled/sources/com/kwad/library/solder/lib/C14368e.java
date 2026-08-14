package com.kwad.library.solder.lib;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.library.solder.lib.ext.C14369a;
import com.kwad.library.solder.lib.ext.C14371c;
import com.kwad.library.solder.lib.p1075a.AbstractC14355e;
import com.kwad.library.solder.lib.p1075a.InterfaceC14352b;
import com.kwad.library.solder.lib.p1075a.InterfaceC14353c;
import com.kwad.library.solder.lib.p1075a.InterfaceC14354d;
import com.kwad.library.solder.lib.p1075a.InterfaceC14356f;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14368e implements InterfaceC14354d {
    private final C14371c aEj;
    private final InterfaceC14353c aEl;
    private final InterfaceC14356f aEm;
    private final InterfaceC14352b aEn;
    private final C14369a aEo;
    private Map<String, b> aEp;

    public C14368e(InterfaceC14353c interfaceC14353c, InterfaceC14356f interfaceC14356f, InterfaceC14352b interfaceC14352b, C14371c c14371c, C14369a c14369a) {
        this.aEl = interfaceC14353c;
        this.aEm = interfaceC14356f;
        this.aEn = interfaceC14352b;
        this.aEj = c14371c;
        this.aEo = c14369a;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC14355e m66216a(@NonNull AbstractC14355e abstractC14355e, @NonNull a aVar) {
        if (abstractC14355e.m66164DX() == null) {
            abstractC14355e.m66178a(this);
        }
        abstractC14355e.m66168Eb();
        abstractC14355e.m66165DY();
        aVar.mo66221j(abstractC14355e);
        return abstractC14355e;
    }

    /* JADX INFO: renamed from: a */
    public final b m66217a(@NonNull AbstractC14355e abstractC14355e, @NonNull int i) {
        return m66213b(abstractC14355e, a.m66220a(this, 16));
    }

    /* JADX INFO: renamed from: b */
    private b m66213b(@NonNull final AbstractC14355e abstractC14355e, @NonNull final a aVar) {
        b bVarM66214cz = m66214cz(abstractC14355e.m66168Eb());
        if (bVarM66214cz != null) {
            bVarM66214cz.cancel();
        }
        abstractC14355e.m66178a(this);
        b bVar = new b(abstractC14355e, this.aEj.m66240Eu().submit(new Callable<AbstractC14355e>() { // from class: com.kwad.library.solder.lib.e.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: DP, reason: merged with bridge method [inline-methods] */
            public AbstractC14355e call() {
                return C14368e.this.m66216a(abstractC14355e, aVar);
            }
        }));
        m66212a(abstractC14355e.m66168Eb(), bVar);
        return bVar;
    }

    /* JADX INFO: renamed from: i */
    public final void m66218i(@NonNull AbstractC14355e abstractC14355e) {
        b bVarM66214cz = m66214cz(abstractC14355e.m66168Eb());
        if (bVarM66214cz != null) {
            bVarM66214cz.cancel();
        }
        m66212a(abstractC14355e.m66168Eb(), (b) null);
    }

    @Nullable
    /* JADX INFO: renamed from: cz */
    private synchronized b m66214cz(String str) {
        Map<String, b> mapM66215e = m66215e(this.aEp);
        this.aEp = mapM66215e;
        if (str == null) {
            return null;
        }
        return mapM66215e.get(str);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m66212a(String str, b bVar) {
        Map<String, b> mapM66215e = m66215e(this.aEp);
        this.aEp = mapM66215e;
        if (str != null) {
            mapM66215e.put(str, bVar);
        }
    }

    /* JADX INFO: renamed from: e */
    private static Map<String, b> m66215e(Map<String, b> map) {
        return (map == null || map == Collections.EMPTY_MAP) ? new HashMap() : map;
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14354d
    /* JADX INFO: renamed from: DK */
    public final C14371c mo66158DK() {
        return this.aEj;
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14354d
    /* JADX INFO: renamed from: DL */
    public final InterfaceC14353c mo66159DL() {
        return this.aEl;
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14354d
    /* JADX INFO: renamed from: DM */
    public final InterfaceC14356f mo66160DM() {
        return this.aEm;
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14354d
    /* JADX INFO: renamed from: DN */
    public final InterfaceC14352b mo66161DN() {
        return this.aEn;
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14354d
    /* JADX INFO: renamed from: DO */
    public final C14369a mo66162DO() {
        return this.aEo;
    }

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.e$a */
    public static abstract class a {
        final InterfaceC14354d aEt;

        /* JADX INFO: renamed from: j */
        public abstract void mo66221j(AbstractC14355e abstractC14355e);

        /* JADX INFO: renamed from: a */
        public static a m66220a(InterfaceC14354d interfaceC14354d, int i) {
            if (i == 1) {
                return new b(interfaceC14354d);
            }
            return new C26159a(interfaceC14354d);
        }

        public a(InterfaceC14354d interfaceC14354d) {
            this.aEt = interfaceC14354d;
        }

        /* JADX INFO: renamed from: com.kwad.library.solder.lib.e$a$b */
        public static class b extends a {
            public b(InterfaceC14354d interfaceC14354d) {
                super(interfaceC14354d);
            }

            @Override // com.kwad.library.solder.lib.C14368e.a
            /* JADX INFO: renamed from: j */
            public final void mo66221j(AbstractC14355e abstractC14355e) {
                this.aEt.mo66160DM().mo66190k(abstractC14355e);
            }
        }

        /* JADX INFO: renamed from: com.kwad.library.solder.lib.e$a$a, reason: collision with other inner class name */
        public static class C26159a extends a {
            public C26159a(InterfaceC14354d interfaceC14354d) {
                super(interfaceC14354d);
            }

            @Override // com.kwad.library.solder.lib.C14368e.a
            /* JADX INFO: renamed from: j */
            public final void mo66221j(AbstractC14355e abstractC14355e) {
                this.aEt.mo66159DL().mo66157g(abstractC14355e);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.library.solder.lib.e$b */
    public static class b {
        private final AbstractC14355e aEu;
        private final Future<AbstractC14355e> aEv;

        public b(AbstractC14355e abstractC14355e, Future<AbstractC14355e> future) {
            this.aEu = abstractC14355e;
            this.aEv = future;
        }

        public final void cancel() {
            this.aEu.cancel();
            this.aEv.cancel(true);
        }
    }
}
