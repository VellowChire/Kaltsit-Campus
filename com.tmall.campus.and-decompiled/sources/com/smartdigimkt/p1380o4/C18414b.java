package com.smartdigimkt.p1380o4;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.smartdigimkt.o4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18414b extends AbstractC18416d {

    /* JADX INFO: renamed from: c */
    public final String f68114c;

    /* JADX INFO: renamed from: d */
    public final int f68115d;

    public C18414b(String str, int i) {
        this.f68115d = 8;
        this.f68114c = str;
        if (i == 1000) {
            this.f68115d = 8;
        } else if (i == 1001) {
            this.f68115d = 2;
        }
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: a */
    public final int mo77395a() {
        return this.f68115d;
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: a */
    public final void mo77396a(int i, String str, String str2) {
    }

    @Override // com.smartdigimkt.p1380o4.AbstractC18416d
    /* JADX INFO: renamed from: b */
    public final byte[] mo77397b() {
        return !TextUtils.isEmpty(this.f68114c) ? AbstractC18416d.m77401a(this.f68114c) : new byte[0];
    }
}
