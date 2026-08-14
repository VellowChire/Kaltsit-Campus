package com.taobao.android.sopatch.model;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SoPatchGroup {
    private final Map<String, SoPatch> map = new HashMap();
    private final String mode;
    private final int patchVersion;

    public SoPatchGroup(int i, String str) {
        this.patchVersion = i;
        this.mode = str;
    }

    public int patchVersion() {
        return this.patchVersion;
    }

    public void addPatch(SoPatch soPatch) {
        if (soPatch != null) {
            this.map.put(soPatch.libName(), soPatch);
        }
    }

    public SoPatch getPatch(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.map.get(str);
    }

    public Map<String, SoPatch> getSoPatches() {
        return this.map;
    }

    public void clearAllPatch() {
        this.map.clear();
    }

    public String mode() {
        return this.mode;
    }

    public int size() {
        return this.map.size();
    }

    public String toString() {
        return this.map.keySet().toString();
    }
}
