package com.anythink.core.common.p119f;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.anythink.core.common.f.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4578c<T> {

    /* JADX INFO: renamed from: e */
    protected AbstractC4579d f12020e;

    public C4578c(AbstractC4579d abstractC4579d) {
        this.f12020e = abstractC4579d;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized SQLiteDatabase m8498c() {
        return this.f12020e.m8500a();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized SQLiteDatabase m8499d() {
        return this.f12020e.m8503b();
    }
}
