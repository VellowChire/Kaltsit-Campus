package com.kwai.adclient.kscommerciallogger.snapshot;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.qrcode.data.QrCodeData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public enum SegmentManager {
    Instance;

    private static final int expiredThresholds = 900000;
    private long lastAutoClearTime;
    private LruCache<String, Set<C15681c>> mSnapshots;
    private boolean isDebug = false;
    private boolean hasInit = false;

    SegmentManager() {
    }

    public final synchronized void init(int i, boolean z) {
        try {
            if (!this.hasInit) {
                this.isDebug = z;
                if (i > 0) {
                    this.mSnapshots = new LruCache<String, Set<C15681c>>(i) { // from class: com.kwai.adclient.kscommerciallogger.snapshot.SegmentManager.1
                        @Override // android.util.LruCache
                        public final /* synthetic */ int sizeOf(String str, Set<C15681c> set) {
                            return m71635f(set);
                        }

                        /* JADX INFO: renamed from: f */
                        private static int m71635f(Set<C15681c> set) {
                            return set.size();
                        }
                    };
                }
                this.hasInit = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final C15681c loadSegment(@NonNull String str, @NonNull String str2, int i) {
        if (this.mSnapshots == null) {
            if (!this.hasInit && this.isDebug) {
                throw new IllegalStateException("you need init first");
            }
            return new C15679a(DXRecyclerLayout.LOAD_MORE_EMPTY);
        }
        synchronized (this) {
            try {
                Set<C15681c> set = this.mSnapshots.get(str);
                if (set != null) {
                    for (C15681c c15681c : set) {
                        if (c15681c.getName().equals(str2)) {
                            return c15681c;
                        }
                    }
                }
                C15681c c15681c2 = new C15681c(str2, i);
                if (set != null) {
                    this.mSnapshots.remove(str);
                    set.add(c15681c2);
                    this.mSnapshots.put(str, set);
                } else {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    linkedHashSet.add(c15681c2);
                    this.mSnapshots.put(str, linkedHashSet);
                }
                autoClear();
                return c15681c2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C15681c loadSegment(@NonNull String str, @NonNull String str2) {
        return loadSegment(str, str2, 10);
    }

    public final C15682d loadSpan(@NonNull String str, @NonNull String str2) {
        return loadSpan(str, str2, AtomString.ATOM_EXT_span);
    }

    public final C15682d loadSpan(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return loadSegment(str, str2).mo71637iM(str3);
    }

    public final void clearBySessionId(String str) {
        if (TextUtils.isEmpty(str) || this.mSnapshots == null) {
            return;
        }
        synchronized (this) {
            this.mSnapshots.remove(str);
            autoClear();
        }
    }

    @Deprecated
    public final void clearBySegment(String str) {
        if (TextUtils.isEmpty(str) || this.mSnapshots == null) {
            return;
        }
        synchronized (this) {
            try {
                Iterator<Map.Entry<String, Set<C15681c>>> it = this.mSnapshots.snapshot().entrySet().iterator();
                while (it.hasNext()) {
                    clearBySegment(it.next().getKey(), str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void clearBySegment(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.mSnapshots == null) {
            return;
        }
        synchronized (this) {
            try {
                Set<C15681c> set = this.mSnapshots.get(str);
                C15681c c15681c = new C15681c(str2);
                if (set != null && set.contains(c15681c)) {
                    this.mSnapshots.remove(str);
                    set.remove(c15681c);
                    if (set.size() > 0) {
                        this.mSnapshots.put(str, set);
                    }
                }
                autoClear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void autoClear() {
        LruCache<String, Set<C15681c>> lruCache = this.mSnapshots;
        if (lruCache == null || lruCache.size() == 0 || System.currentTimeMillis() - this.lastAutoClearTime < QrCodeData.QR_CODE_VALID_PERIOD) {
            return;
        }
        this.lastAutoClearTime = System.currentTimeMillis();
        for (Map.Entry<String, Set<C15681c>> entry : this.mSnapshots.snapshot().entrySet()) {
            String key = entry.getKey();
            Set<C15681c> value = entry.getValue();
            if (value != null) {
                Iterator<C15681c> it = value.iterator();
                this.mSnapshots.remove(key);
                while (it.hasNext()) {
                    if (this.lastAutoClearTime - it.next().m71640Ys() >= QrCodeData.QR_CODE_VALID_PERIOD) {
                        it.remove();
                    }
                }
                if (value.size() > 0) {
                    this.mSnapshots.put(key, value);
                }
            }
        }
    }

    public final JSONArray loadInfoBySessionId(String str) {
        JSONArray jSONArray = new JSONArray();
        LruCache<String, Set<C15681c>> lruCache = this.mSnapshots;
        if (lruCache == null || lruCache.size() == 0) {
            return jSONArray;
        }
        synchronized (this) {
            try {
                Set<C15681c> set = this.mSnapshots.get(str);
                if (set != null) {
                    Iterator<C15681c> it = set.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().mo71638iN(str));
                    }
                    this.mSnapshots.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONArray;
    }

    public final JSONArray justLoadInfoBySessionId(String str) {
        JSONArray jSONArray = new JSONArray();
        LruCache<String, Set<C15681c>> lruCache = this.mSnapshots;
        if (lruCache == null || lruCache.size() == 0) {
            return jSONArray;
        }
        synchronized (this) {
            try {
                Set<C15681c> set = this.mSnapshots.get(str);
                if (set != null) {
                    Iterator<C15681c> it = set.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().mo71638iN(str));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONArray;
    }

    public final synchronized int size() {
        LruCache<String, Set<C15681c>> lruCache = this.mSnapshots;
        if (lruCache == null) {
            return 0;
        }
        return lruCache.snapshot().size();
    }

    public final synchronized int segmentSize() {
        LruCache<String, Set<C15681c>> lruCache = this.mSnapshots;
        if (lruCache == null) {
            return 0;
        }
        return lruCache.size();
    }

    public final String loadSessionId() {
        return UUID.randomUUID().toString();
    }

    public final int cacheLimit() {
        LruCache<String, Set<C15681c>> lruCache = this.mSnapshots;
        if (lruCache == null) {
            return 0;
        }
        return lruCache.maxSize();
    }

    public final synchronized boolean isOverThreshold() {
        if (cacheLimit() > 0 && segmentSize() != 0) {
            return BigDecimal.valueOf((double) (((float) segmentSize()) / ((float) cacheLimit()))).setScale(2, RoundingMode.HALF_UP).doubleValue() >= 0.7d;
        }
        return false;
    }

    public final synchronized Map.Entry<String, Integer> mostUsedSegmentInfo() {
        HashMap map;
        try {
            map = new HashMap();
            Iterator<Map.Entry<String, Set<C15681c>>> it = this.mSnapshots.snapshot().entrySet().iterator();
            while (it.hasNext()) {
                for (C15681c c15681c : it.next().getValue()) {
                    Integer num = (Integer) map.get(c15681c.getName());
                    if (num == null) {
                        map.put(c15681c.getName(), 1);
                    } else {
                        map.put(c15681c.getName(), Integer.valueOf(num.intValue() + 1));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map.Entry) Collections.max(new ArrayList(map.entrySet()), new Comparator<Map.Entry<String, Integer>>() { // from class: com.kwai.adclient.kscommerciallogger.snapshot.SegmentManager.2
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
                return m71636a(entry, entry2);
            }

            /* JADX INFO: renamed from: a */
            private static int m71636a(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
                return entry.getValue().compareTo(entry2.getValue());
            }
        });
    }
}
