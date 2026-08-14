package com.kwad.library.solder.lib.p1077c;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14362a implements Comparable<C14362a> {
    public String aFr;

    /* JADX INFO: renamed from: un */
    public boolean f59555un;
    public String version;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull C14362a c14362a) {
        return c14362a.version.compareTo(this.version);
    }
}
