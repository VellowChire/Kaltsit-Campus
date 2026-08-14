package com.kwad.sdk.crash.p1143b;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.crash.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15264b {
    private Set<String> beo = new HashSet();
    private Set<String> bep = new HashSet();

    /* JADX INFO: renamed from: a */
    public final synchronized void m69630a(String[] strArr, String[] strArr2) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str)) {
                            this.beo.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (strArr2 != null && strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (!TextUtils.isEmpty(str2)) {
                    this.bep.add(str2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Qq */
    public final synchronized String[] m69629Qq() {
        Set<String> set;
        set = this.beo;
        return (String[]) set.toArray(new String[set.size()]);
    }

    /* JADX INFO: renamed from: Qf */
    public final synchronized String[] m69628Qf() {
        Set<String> set;
        set = this.bep;
        return (String[]) set.toArray(new String[set.size()]);
    }
}
