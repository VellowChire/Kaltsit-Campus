package p007cj.mobile;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class _kx implements Comparator<String> {
    @Override // java.util.Comparator
    public final int compare(String str, String str2) {
        return Integer.compare(Integer.parseInt(str), Integer.parseInt(str2));
    }
}
