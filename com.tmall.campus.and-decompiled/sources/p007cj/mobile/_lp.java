package p007cj.mobile;

/* JADX INFO: loaded from: classes.dex */
public final class _lp {
    /* JADX INFO: renamed from: _a */
    public static boolean m897_a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
