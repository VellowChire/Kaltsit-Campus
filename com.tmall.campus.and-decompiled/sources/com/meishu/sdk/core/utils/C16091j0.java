package com.meishu.sdk.core.utils;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.j0 */
/* JADX INFO: compiled from: MemoryUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16091j0 {
    /* JADX INFO: renamed from: a */
    public static int m71921a() {
        return ((int) (Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()))) / 2;
    }
}
