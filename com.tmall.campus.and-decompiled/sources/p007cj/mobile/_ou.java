package p007cj.mobile;

import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _ou {

    /* JADX INFO: renamed from: _d */
    public static ScheduledFuture<?> f2295_d;

    /* JADX INFO: renamed from: _a */
    public static final AtomicBoolean f2292_a = new AtomicBoolean(true);

    /* JADX INFO: renamed from: _b */
    public static final AtomicBoolean f2293_b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _c */
    public static final ScheduledExecutorService f2294_c = Executors.newScheduledThreadPool(1);

    /* JADX INFO: renamed from: _e */
    public static final CopyOnWriteArraySet f2296_e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: _f */
    public static final CopyOnWriteArraySet f2297_f = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: _g */
    public static final ConcurrentHashMap<String, String> f2298_g = new ConcurrentHashMap<>(4);

    /* JADX INFO: renamed from: _a */
    public static boolean m1063_a(boolean z) {
        if (!z) {
            return false;
        }
        long detectRuleInterval = PtgAdSdk.getConfig().getDetectRuleInterval();
        if (detectRuleInterval < 1) {
            detectRuleInterval = 60;
        }
        long jM846_b = _kj.m846_b(PtgAdSdk.getContext(), "ru_la_bu_ti");
        if (jM846_b <= 0) {
            jM846_b = System.currentTimeMillis();
            _kj.m840_a(PtgAdSdk.getContext(), "ru_la_bu_ti", jM846_b);
        }
        return System.currentTimeMillis() - jM846_b >= detectRuleInterval * 60000;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX INFO: renamed from: _b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1064_b(boolean z) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList;
        if (f2292_a.compareAndSet(true, false)) {
            ArrayList arrayList2 = null;
            if (f2296_e.isEmpty()) {
                String strM849_d = _kj.m849_d(PtgAdSdk.getContext(), "ru_hi_de_to");
                if (!TextUtils.isEmpty(strM849_d)) {
                    StringBuilder sbM779_a = _ib.m779_a("(?<!\\\\)");
                    sbM779_a.append(Pattern.quote(DinamicConstant.DINAMIC_PREFIX_AT));
                    String[] strArrSplit = strM849_d.split(sbM779_a.toString());
                    if (strArrSplit.length > 0) {
                        arrayList = new ArrayList();
                        for (String str : strArrSplit) {
                            if (!str.isEmpty()) {
                                arrayList.add(str.replace("\\@", DinamicConstant.DINAMIC_PREFIX_AT));
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        f2296_e.addAll(arrayList);
                    }
                }
            }
            if (f2297_f.isEmpty()) {
                String strM849_d2 = _kj.m849_d(PtgAdSdk.getContext(), "ru_hi_de_li");
                if (!TextUtils.isEmpty(strM849_d2)) {
                    StringBuilder sbM779_a2 = _ib.m779_a("(?<!\\\\)");
                    sbM779_a2.append(Pattern.quote(DinamicConstant.DINAMIC_PREFIX_AT));
                    String[] strArrSplit2 = strM849_d2.split(sbM779_a2.toString());
                    if (strArrSplit2.length > 0) {
                        arrayList2 = new ArrayList();
                        for (String str2 : strArrSplit2) {
                            if (!str2.isEmpty()) {
                                arrayList2.add(str2.replace("\\@", DinamicConstant.DINAMIC_PREFIX_AT));
                            }
                        }
                    }
                }
                if (TextUtil.isNotEmpty(arrayList2)) {
                    f2297_f.addAll(arrayList2);
                }
            }
        }
        if (z) {
            f2296_e.clear();
            _kj.m840_a(PtgAdSdk.getContext(), "ru_la_bu_ti", System.currentTimeMillis());
        }
        try {
            String detectRule = PtgAdSdk.getConfig().getDetectRule();
            if (!TextUtils.isEmpty(detectRule)) {
                JSONArray jSONArray = new JSONArray(detectRule);
                int iMin = Math.min(jSONArray.length(), 100);
                for (int i = 0; i < iMin; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject.optString("tagId");
                    if (!TextUtils.isEmpty(strOptString) && !f2296_e.contains(strOptString) && !f2298_g.containsValue(strOptString) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("packageName")) != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            String string = jSONArrayOptJSONArray.getString(i2);
                            if (!TextUtils.isEmpty(string)) {
                                f2298_g.put(string, strOptString);
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (PtgAdSdk.getConfig().getFdRule() != 2) {
            try {
                if (f2293_b.compareAndSet(false, true)) {
                    ScheduledFuture<?> scheduledFuture = f2295_d;
                    if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                        f2295_d.cancel(false);
                    }
                    if (f2298_g.isEmpty()) {
                        return;
                    }
                    f2295_d = f2294_c.scheduleWithFixedDelay(new _ot(new CopyOnWriteArraySet(), z), 0L, 1000L, TimeUnit.MILLISECONDS);
                    return;
                }
                return;
            } catch (Exception e) {
                StringBuilder sbM779_a3 = _ib.m779_a("ru_err: ");
                sbM779_a3.append(e.getMessage());
                Logger.m1205e(sbM779_a3.toString());
                return;
            }
        }
        ConcurrentHashMap<String, String> concurrentHashMap = f2298_g;
        if (!TextUtil.isEmpty(concurrentHashMap) && f2293_b.compareAndSet(false, true)) {
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            try {
                for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtil.isEmpty(key) && !TextUtil.isEmpty(value)) {
                        f2296_e.add(value);
                        if (_c9.m493_a(PtgAdSdk.getContext(), key)) {
                            copyOnWriteArraySet.add(value);
                        }
                    }
                }
                if (z) {
                    f2297_f.clear();
                }
                f2297_f.addAll(copyOnWriteArraySet);
                m1062_a();
                StringBuilder sb = new StringBuilder();
                for (String str3 : f2296_e) {
                    if (!TextUtils.isEmpty(str3)) {
                        sb.append(str3);
                        sb.append(DinamicConstant.DINAMIC_PREFIX_AT);
                    }
                }
                _kj.m841_a(PtgAdSdk.getContext(), "ru_hi_de_to", sb.toString());
            } catch (Exception unused2) {
            } catch (Throwable th) {
                f2293_b.set(false);
                f2298_g.clear();
                copyOnWriteArraySet.clear();
                throw th;
            }
            f2293_b.set(false);
            f2298_g.clear();
            copyOnWriteArraySet.clear();
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1062_a() {
        StringBuilder sb = new StringBuilder();
        for (String str : f2297_f) {
            if (!TextUtils.isEmpty(str)) {
                sb.append(str);
                sb.append(DinamicConstant.DINAMIC_PREFIX_AT);
            }
        }
        _kj.m841_a(PtgAdSdk.getContext(), "ru_hi_de_li", sb.toString());
    }
}
