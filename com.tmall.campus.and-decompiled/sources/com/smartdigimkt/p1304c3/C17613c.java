package com.smartdigimkt.p1304c3;

import android.content.Context;

/* JADX INFO: renamed from: com.smartdigimkt.c3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17613c extends AbstractC17611a {

    /* JADX INFO: renamed from: f */
    public static volatile C17613c f65298f;

    public C17613c(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public static C17613c m76582a(Context context) {
        if (f65298f == null) {
            synchronized (C17613c.class) {
                try {
                    if (f65298f == null) {
                        f65298f = new C17613c(context);
                    }
                } finally {
                }
            }
        }
        return f65298f;
    }

    @Override // com.smartdigimkt.p1304c3.AbstractC17611a
    /* JADX INFO: renamed from: a */
    public final int mo76576a() {
        return 1;
    }
}
