package com.taobao.android.sopatch.utils;

import java.io.Closeable;

/* JADX INFO: loaded from: classes6.dex */
public class CloseableUtils {
    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }
}
