package p007cj.mobile.p013jt.common.utils;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.w */
/* JADX INFO: loaded from: classes.dex */
public final class C2354w implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
    }
}
