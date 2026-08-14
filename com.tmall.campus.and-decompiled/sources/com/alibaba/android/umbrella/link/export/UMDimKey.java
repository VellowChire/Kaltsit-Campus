package com.alibaba.android.umbrella.link.export;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.UMStringUtils;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public enum UMDimKey {
    DIM_1("umb21"),
    DIM_2("umb22"),
    DIM_3("umb23"),
    DIM_4("umb24"),
    DIM_5("umb25"),
    DIM_6("umb26"),
    DIM_7("umb27"),
    DIM_8("umb28"),
    DIM_9("umb29"),
    DIM_10("umb30"),
    TAG_1("umb31"),
    TAG_2("umb32"),
    TAG_3("umb33"),
    TAG_4("umb34"),
    TAG_5("umb35");

    private static volatile Map<String, UMDimKey> sDimKeyMap;
    private final String key;

    UMDimKey(String str) {
        this.key = str;
    }

    public String getUmbName() {
        return this.key;
    }

    @Nullable
    public static UMDimKey findDimKey(String str) {
        return getDimKeyMap().get(str);
    }

    @Nullable
    public static Map<UMDimKey, Object> convertRawMap(@Nullable Map<String, Object> map) {
        UMDimKey uMDimKeyFindDimKey;
        if (map == null || map.isEmpty()) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                if (!UMStringUtils.isEmpty(key) && (uMDimKeyFindDimKey = findDimKey(key)) != null) {
                    Object value = entry.getValue();
                    if (value == null) {
                        value = DXRecyclerLayout.LOAD_MORE_EMPTY;
                    }
                    map2.put(uMDimKeyFindDimKey, value);
                }
            }
        }
        return map2;
    }

    @NonNull
    private static Map<String, UMDimKey> getDimKeyMap() {
        if (sDimKeyMap == null) {
            synchronized (UMDimKey.class) {
                try {
                    if (sDimKeyMap == null) {
                        sDimKeyMap = new ConcurrentHashMap();
                        for (UMDimKey uMDimKey : values()) {
                            sDimKeyMap.put(uMDimKey.getUmbName(), uMDimKey);
                        }
                    }
                } finally {
                }
            }
        }
        return sDimKeyMap;
    }
}
