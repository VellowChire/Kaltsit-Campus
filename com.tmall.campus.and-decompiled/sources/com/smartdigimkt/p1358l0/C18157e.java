package com.smartdigimkt.p1358l0;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.smartdigimkt.l0.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18157e {

    /* JADX INFO: renamed from: a */
    public final String f67538a;

    /* JADX INFO: renamed from: b */
    public final boolean f67539b;

    public C18157e(String str, boolean z) {
        this.f67538a = str;
        this.f67539b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != C18157e.class) {
            return false;
        }
        C18157e c18157e = (C18157e) obj;
        return TextUtils.equals(this.f67538a, c18157e.f67538a) && this.f67539b == c18157e.f67539b;
    }

    public final int hashCode() {
        String str = this.f67538a;
        return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.f67539b ? 1231 : 1237);
    }
}
