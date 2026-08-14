package p007cj.mobile;

import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import p007cj.mobile.adsdk.lib.PtgAdSdk;

/* JADX INFO: loaded from: classes.dex */
public final class _ot implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Set f2290_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ boolean f2291_b;

    public _ot(CopyOnWriteArraySet copyOnWriteArraySet, boolean z) {
        this.f2290_a = copyOnWriteArraySet;
        this.f2291_b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Map.Entry<String, String> next;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = _ou.f2298_g;
            if (!concurrentHashMap.isEmpty()) {
                Set<Map.Entry<String, String>> setEntrySet = concurrentHashMap.entrySet();
                if (!setEntrySet.isEmpty()) {
                    Iterator<Map.Entry<String, String>> it = setEntrySet.iterator();
                    next = it.hasNext() ? it.next() : null;
                }
            }
            if (next == null) {
                ScheduledFuture<?> scheduledFuture = _ou.f2295_d;
                if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                    return;
                }
                _ou.f2295_d.cancel(false);
                if (this.f2291_b) {
                    CopyOnWriteArraySet copyOnWriteArraySet = _ou.f2297_f;
                    copyOnWriteArraySet.clear();
                    copyOnWriteArraySet.addAll(this.f2290_a);
                    _ou.m1062_a();
                }
                this.f2290_a.clear();
                return;
            }
            String key = next.getKey();
            String value = next.getValue();
            concurrentHashMap.remove(key);
            boolean zM493_a = _c9.m493_a(PtgAdSdk.getContext(), key);
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = _ou.f2296_e;
            copyOnWriteArraySet2.add(value);
            if (zM493_a) {
                _ou.f2297_f.add(value);
                this.f2290_a.add(value);
            }
            _ou.m1062_a();
            StringBuilder sb = new StringBuilder();
            for (String str : copyOnWriteArraySet2) {
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    sb.append(DinamicConstant.DINAMIC_PREFIX_AT);
                }
            }
            _kj.m841_a(PtgAdSdk.getContext(), "ru_hi_de_to", sb.toString());
        } catch (Exception unused) {
        }
    }
}
