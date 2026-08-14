package com.kwad.framework.filedownloader.services;

import android.text.TextUtils;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14294f;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14320b implements C14291c.d {
    @Override // com.kwad.framework.filedownloader.p1068f.C14291c.d
    /* JADX INFO: renamed from: f */
    public final int mo65873f(String str, String str2, boolean z) {
        return mo65874g(str, str2, z);
    }

    @Override // com.kwad.framework.filedownloader.p1068f.C14291c.d
    /* JADX INFO: renamed from: g */
    public final int mo65874g(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            if (z) {
                return C14294f.md5(C14294f.m65906c("%sp%s@dir", str, str2)).hashCode();
            }
            return C14294f.md5(C14294f.m65906c("%sp%s", str, str2)).hashCode();
        } catch (Throwable unused) {
            return str.hashCode();
        }
    }
}
