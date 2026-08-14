package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.x9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6756x9 {

    /* JADX INFO: renamed from: a */
    private volatile Object f27572a;

    /* JADX INFO: renamed from: a */
    public abstract Object mo19472a(Context context);

    /* JADX INFO: renamed from: b */
    public Object m25701b(Context context) {
        if (this.f27572a == null) {
            synchronized (this) {
                try {
                    if (this.f27572a == null) {
                        this.f27572a = mo19472a(context);
                    }
                } finally {
                }
            }
        }
        return this.f27572a;
    }
}
