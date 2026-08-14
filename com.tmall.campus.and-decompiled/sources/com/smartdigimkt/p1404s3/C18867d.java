package com.smartdigimkt.p1404s3;

import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.s3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18867d {

    /* JADX INFO: renamed from: b */
    public static volatile C18867d f68891b;

    /* JADX INFO: renamed from: a */
    public final HashMap f68892a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C18867d m77611a() {
        if (f68891b == null) {
            synchronized (C18867d.class) {
                try {
                    if (f68891b == null) {
                        f68891b = new C18867d();
                    }
                } finally {
                }
            }
        }
        return f68891b;
    }
}
