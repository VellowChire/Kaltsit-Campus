package p007cj.mobile;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public final class _il {

    /* JADX INFO: renamed from: _a */
    public static final ConcurrentHashMap<String, Long> f1406_a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: _a */
    public static long m794_a(C1522_f c1522_f, AdSlot adSlot) {
        long j;
        long countdownTime = adSlot != null ? adSlot.getCountdownTime() : 0L;
        if (c1522_f != null) {
            _ba _baVar = c1522_f.f875_G;
            j = _baVar != null ? _baVar.f352_c : 5L;
        } else {
            j = 0;
        }
        if (countdownTime <= 0) {
            countdownTime = j > 0 ? j : 5L;
        }
        return (countdownTime > 3 ? Math.min(countdownTime, 15L) : 3L) * 1000;
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m795_a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return f1406_a.containsKey(str);
    }
}
