package com.kwad.components.core.proxy.launchdialog;

import androidx.lifecycle.Lifecycle;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.components.core.proxy.launchdialog.g */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC13929g {

    /* JADX INFO: renamed from: com.kwad.components.core.proxy.launchdialog.g$b */
    public static class b implements InterfaceC13929g {
        private Lifecycle.Event ajg;

        public b(Lifecycle.Event event) {
            this.ajg = event;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m64586b(Lifecycle.Event event) {
            return this.ajg.equals(event);
        }

        public final String toString() {
            return "PageEventItem{mEvent=" + this.ajg + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.proxy.launchdialog.g$a */
    public static class a implements InterfaceC13929g {
        private long ajn;

        public a(long j) {
            this.ajn = j;
        }

        /* JADX INFO: renamed from: Q */
        public final boolean m64585Q(long j) {
            return this.ajn > 0 && System.currentTimeMillis() - j >= this.ajn;
        }

        public final String toString() {
            return "DurationMoreThanItem{mDuration=" + this.ajn + DinamicTokenizer.TokenRBR;
        }
    }
}
