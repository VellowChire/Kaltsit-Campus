package com.p1574uc.webview.internal.setup.component;

import com.anythink.core.common.p157m.C4913q;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.internal.setup.component.C23774d;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.g */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
interface InterfaceC23777g {

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.g$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo81916a(int i, int i2, int i3);

        /* JADX INFO: renamed from: a */
        void mo81871a(int i, C23774d.h hVar);

        /* JADX INFO: renamed from: a */
        void mo81917a(ICoreVersion iCoreVersion);

        /* JADX INFO: renamed from: b */
        void mo81873b(int i);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.g$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b implements a {
        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public final void mo81916a(int i, int i2, int i3) {
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public void mo81871a(int i, C23774d.h hVar) {
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public final void mo81917a(ICoreVersion iCoreVersion) {
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: b */
        public void mo81873b(int i) {
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.g$c */
    /* JADX INFO: compiled from: U4Source */
    public static abstract class c implements a {

        /* JADX INFO: renamed from: a */
        protected final String f74444a;

        /* JADX INFO: renamed from: b */
        protected int f74445b = C4913q.f15306l;

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public void mo81916a(int i, int i2, int i3) {
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public void mo81917a(ICoreVersion iCoreVersion) {
        }

        public c(String str) {
            this.f74444a = str;
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: b */
        public final void mo81873b(int i) {
            mo81871a(i, null);
        }

        @Override // com.p1574uc.webview.internal.setup.component.InterfaceC23777g.a
        /* JADX INFO: renamed from: a */
        public void mo81871a(int i, C23774d.h hVar) {
            C23774d.m81897a(this.f74444a, i, hVar);
            this.f74445b = i;
        }
    }
}
