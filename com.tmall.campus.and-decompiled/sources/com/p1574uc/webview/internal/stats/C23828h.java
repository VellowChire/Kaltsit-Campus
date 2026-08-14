package com.p1574uc.webview.internal.stats;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.h */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23828h extends ArrayList<AbstractC23823c> {

    /* JADX INFO: renamed from: a */
    final String f74846a;

    public C23828h(String str) {
        this.f74846a = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m82346a() {
        if (isEmpty()) {
            return;
        }
        for (AbstractC23823c abstractC23823c : this) {
            C23825e.m82340a(abstractC23823c.m82333g(), abstractC23823c.mo82331e());
        }
        clear();
    }
}
