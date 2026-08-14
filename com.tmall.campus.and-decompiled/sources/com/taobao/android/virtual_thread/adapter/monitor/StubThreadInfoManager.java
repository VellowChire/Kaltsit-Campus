package com.taobao.android.virtual_thread.adapter.monitor;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class StubThreadInfoManager {
    private static final ArrayList<String> factoryNames = new ArrayList<>();

    public static void addFactoryName(String str) {
        synchronized (StubThreadInfoManager.class) {
            try {
                ArrayList<String> arrayList = factoryNames;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String factoryNameToString() {
        String string;
        synchronized (StubThreadInfoManager.class) {
            string = factoryNames.toString();
        }
        return string;
    }
}
