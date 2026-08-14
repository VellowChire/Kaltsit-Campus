package p007cj.mobile;

import java.util.Calendar;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class _e6 implements _ht {
    @Override // p007cj.mobile._ht
    /* JADX INFO: renamed from: _a */
    public final boolean mo591_a(_ci _ciVar) {
        HashSet hashSet = _ciVar.f537_k;
        if (hashSet == null || hashSet.size() == 0) {
            return true;
        }
        return _ciVar.f537_k.contains(Long.valueOf(Calendar.getInstance().get(11)));
    }

    @Override // p007cj.mobile._ht
    public final boolean start() {
        return true;
    }
}
