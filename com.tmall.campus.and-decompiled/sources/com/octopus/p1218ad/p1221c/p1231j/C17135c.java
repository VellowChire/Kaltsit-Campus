package com.octopus.p1218ad.p1221c.p1231j;

import android.database.ContentObserver;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: renamed from: com.octopus.ad.c.j.c */
/* JADX INFO: compiled from: IdentifierIdObserver.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17135c extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private String f62950a;

    /* JADX INFO: renamed from: b */
    private int f62951b;

    /* JADX INFO: renamed from: c */
    private C17134b f62952c;

    public C17135c(C17134b c17134b, int i, String str) {
        super(null);
        this.f62952c = c17134b;
        this.f62951b = i;
        this.f62950a = str;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        C17134b c17134b = this.f62952c;
        if (c17134b != null) {
            c17134b.m74268b(this.f62951b, this.f62950a);
        } else {
            C17177f.m74453d("VMS_SDK_Observer", "mIdentifierIdClient is null");
        }
    }
}
