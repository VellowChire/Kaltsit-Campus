package org.extra.relinker;

import android.os.Build;
import org.extra.relinker.AbstractC25654c;

/* JADX INFO: renamed from: org.extra.relinker.e */
/* JADX INFO: loaded from: classes8.dex */
public final class C25656e implements AbstractC25654c.b {
    @Override // org.extra.relinker.AbstractC25654c.b
    /* JADX INFO: renamed from: a */
    public void mo86651a(String str) {
        System.loadLibrary(str);
    }

    @Override // org.extra.relinker.AbstractC25654c.b
    /* JADX INFO: renamed from: b */
    public String mo86653b(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // org.extra.relinker.AbstractC25654c.b
    /* JADX INFO: renamed from: c */
    public void mo86654c(String str) {
        System.load(str);
    }

    @Override // org.extra.relinker.AbstractC25654c.b
    /* JADX INFO: renamed from: d */
    public String mo86655d(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // org.extra.relinker.AbstractC25654c.b
    /* JADX INFO: renamed from: a */
    public String[] mo86652a() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !AbstractC25670f.m86678a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }
}
