package com.taobao.rxm.produce;

/* JADX INFO: loaded from: classes6.dex */
public class ProduceType {
    public static String toString(int i) {
        if (i == 1) {
            return "PART_IN";
        }
        if (i == 2) {
            return "ALL_IN";
        }
        return "SKIP";
    }
}
