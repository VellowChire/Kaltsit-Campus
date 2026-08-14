package com.kwad.library.solder.lib;

import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14350a {
    /* JADX INFO: renamed from: e */
    public static void m66137e(String str, String str2) {
        Log.e("Sodler", m66136F(str, str2));
    }

    /* JADX INFO: renamed from: e */
    public static void m66139e(String str, Throwable th) {
        Log.e("Sodler", m66136F(str, ""), th);
    }

    /* JADX INFO: renamed from: e */
    public static void m66138e(String str, String str2, Throwable th) {
        Log.e("Sodler", m66136F(str, str2), th);
    }

    /* JADX INFO: renamed from: F */
    private static String m66136F(String str, String str2) {
        return "[" + str + "]: " + str2 + TextNode.PADDING_TEXT + m66135DH();
    }

    /* JADX INFO: renamed from: DH */
    private static String m66135DH() {
        return "";
    }
}
