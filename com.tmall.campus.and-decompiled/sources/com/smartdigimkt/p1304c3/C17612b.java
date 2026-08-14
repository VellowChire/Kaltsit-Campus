package com.smartdigimkt.p1304c3;

import android.content.Context;

/* JADX INFO: renamed from: com.smartdigimkt.c3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17612b extends AbstractC17611a {

    /* JADX INFO: renamed from: f */
    public static volatile C17612b f65297f;

    public C17612b(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17611a m76581a(Context context) {
        if (f65297f == null) {
            synchronized (AbstractC17611a.class) {
                try {
                    if (f65297f == null) {
                        f65297f = new C17612b(context);
                    }
                } finally {
                }
            }
        }
        return f65297f;
    }

    @Override // com.smartdigimkt.p1304c3.AbstractC17611a
    /* JADX INFO: renamed from: a */
    public final int mo76576a() {
        return 2;
    }
}
