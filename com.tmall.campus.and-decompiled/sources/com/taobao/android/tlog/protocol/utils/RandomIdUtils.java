package com.taobao.android.tlog.protocol.utils;

import android.util.Log;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class RandomIdUtils {
    public static String getRandomId() {
        try {
            return UUID.randomUUID().toString().replace("-", "");
        } catch (Exception e) {
            Log.w("randomIdCreater", "get random num failure", e);
            return null;
        }
    }
}
