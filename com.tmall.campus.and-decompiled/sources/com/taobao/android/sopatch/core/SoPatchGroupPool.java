package com.taobao.android.sopatch.core;

import android.text.TextUtils;
import com.taobao.android.sopatch.model.SoPatchGroup;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SoPatchGroupPool {
    private final Map<String, SoPatchGroup> map;

    private SoPatchGroupPool() {
        this.map = new HashMap();
    }

    public static SoPatchGroupPool instance() {
        return Holder.INSTANCE;
    }

    public void putPatchGroup(SoPatchGroup soPatchGroup) {
        if (soPatchGroup != null) {
            synchronized (this.map) {
                try {
                    for (String str : soPatchGroup.getSoPatches().keySet()) {
                        SoPatchGroup soPatchGroup2 = this.map.get(str);
                        if (soPatchGroup2 != null) {
                            if (soPatchGroup.patchVersion() >= soPatchGroup2.patchVersion()) {
                                this.map.put(str, soPatchGroup);
                            }
                        } else {
                            this.map.put(str, soPatchGroup);
                        }
                    }
                } finally {
                }
            }
        }
    }

    public SoPatchGroup getPatchGroup(String str) {
        SoPatchGroup soPatchGroup;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.map) {
            soPatchGroup = this.map.get(str);
        }
        return soPatchGroup;
    }

    public void clearAllPatchGroup() {
        synchronized (this.map) {
            this.map.clear();
        }
    }

    public static class Holder {
        private static final SoPatchGroupPool INSTANCE = new SoPatchGroupPool();

        private Holder() {
        }
    }
}
