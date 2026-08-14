package com.taobao.downloader.util;

/* JADX INFO: loaded from: classes6.dex */
public class IdGenerator {

    /* JADX INFO: renamed from: id */
    public static int f71288id;

    public static synchronized int nextId() {
        int i;
        try {
            if (f71288id >= Integer.MAX_VALUE) {
                f71288id = 0;
            }
            i = f71288id;
            f71288id = i + 1;
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }
}
