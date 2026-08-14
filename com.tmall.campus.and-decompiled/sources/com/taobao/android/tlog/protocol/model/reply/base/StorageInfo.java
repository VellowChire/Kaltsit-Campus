package com.taobao.android.tlog.protocol.model.reply.base;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class StorageInfo extends LinkedHashMap<String, String> {
    private static final long serialVersionUID = 1;

    public StorageInfo set(String str, String str2) {
        put(str, str2);
        return this;
    }
}
