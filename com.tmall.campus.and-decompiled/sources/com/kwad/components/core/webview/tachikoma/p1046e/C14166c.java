package com.kwad.components.core.webview.tachikoma.p1046e;

import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.e.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14166c {
    private final Set<AbstractC14174g> avc;

    public /* synthetic */ C14166c(byte b) {
        this();
    }

    private C14166c() {
        this.avc = new CopyOnWriteArraySet();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.e.c$a */
    public static class a {
        private static final C14166c avi = new C14166c(0);
    }

    /* JADX INFO: renamed from: zG */
    public static C14166c m65255zG() {
        return a.avi;
    }

    /* JADX INFO: renamed from: a */
    public final void m65256a(AbstractC14174g abstractC14174g) {
        if (abstractC14174g != null) {
            this.avc.add(abstractC14174g);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m65257b(AbstractC14174g abstractC14174g) {
        this.avc.remove(abstractC14174g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m65254u(String str, String str2) {
        if (this.avc.size() == 0) {
            return;
        }
        Iterator it = new HashSet(this.avc).iterator();
        while (it.hasNext()) {
            ((AbstractC14174g) it.next()).mo60054x(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m65253b(String str, long j, long j2, long j3) {
        if (this.avc.size() == 0) {
            return;
        }
        Iterator it = new HashSet(this.avc).iterator();
        while (it.hasNext()) {
            ((AbstractC14174g) it.next()).mo60053a(str, j, j2, j3);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m65259x(final String str, final String str2) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.e.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14166c.this.m65254u(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m65258c(final String str, final long j, final long j2, final long j3) {
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.e.c.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14166c.this.m65253b(str, j, j2, j3);
            }
        });
    }

    /* JADX INFO: renamed from: zH */
    public final void m65260zH() {
        this.avc.clear();
    }
}
