package p007cj.mobile;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _lr implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Collection f1813_a;

    public _lr(Collection collection) {
        this.f1813_a = collection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Pattern patternCompile;
        try {
            for (String str : this.f1813_a) {
                try {
                    String strM1220_c = C1973_a.m1220_c(str);
                    ConcurrentHashMap concurrentHashMap = _lq.f1810_a;
                    if (!concurrentHashMap.containsKey(strM1220_c) && (patternCompile = Pattern.compile(str)) != null) {
                        concurrentHashMap.put(strM1220_c, patternCompile);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
