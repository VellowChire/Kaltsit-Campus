package com.alibaba.android.umbrella.link;

import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMUserData;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkLogExtData {
    public final Map<String, Object> extMap = new HashMap();

    public boolean isEmpty() {
        return this.extMap.isEmpty();
    }

    public static LinkLogExtData fromUserData(@Nullable UMUserData uMUserData) {
        LinkLogExtData linkLogExtData = new LinkLogExtData();
        if (uMUserData == null) {
            linkLogExtData.putKV("userData", "");
            return linkLogExtData;
        }
        linkLogExtData.putKV("userData", uMUserData.toUserData());
        return linkLogExtData;
    }

    public LinkLogExtData putKV(@Nullable String str, @Nullable Object obj) {
        if (UMStringUtils.isEmpty(str) || obj == null) {
            return this;
        }
        this.extMap.put(str, obj);
        return this;
    }

    public Map<String, Object> getExtMap() {
        return this.extMap;
    }

    public Map<String, Object> toClipExtMap() {
        Object obj;
        if (this.extMap.containsKey("responseString") && (obj = this.extMap.get("responseString")) != null) {
            String strValueOf = String.valueOf(obj);
            if (strValueOf.length() > 25600) {
                this.extMap.put("responseString", strValueOf.substring(0, 25600));
            }
        }
        return this.extMap;
    }
}
