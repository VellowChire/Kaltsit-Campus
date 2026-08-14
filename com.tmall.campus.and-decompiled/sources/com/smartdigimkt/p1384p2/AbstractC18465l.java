package com.smartdigimkt.p1384p2;

/* JADX INFO: renamed from: com.smartdigimkt.p2.l */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18465l {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f68260a = 0;

    /* JADX INFO: renamed from: a */
    public static boolean m77435a(CharSequence charSequence) {
        int length;
        if (charSequence != null && (length = charSequence.length()) != 0) {
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(charSequence.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }
}
