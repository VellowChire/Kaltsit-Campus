package com.smartdigimkt.p1442y4;

/* JADX INFO: renamed from: com.smartdigimkt.y4.a0 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19235a0 {
    /* JADX INFO: renamed from: a */
    public static String m78242a(String str) {
        byte[] bytes = str.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] - 3);
        }
        return new String(bytes);
    }
}
