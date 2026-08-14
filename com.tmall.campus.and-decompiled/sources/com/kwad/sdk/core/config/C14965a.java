package com.kwad.sdk.core.config;

import android.text.TextUtils;
import java.net.URI;
import java.util.Iterator;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14965a {
    private static final String[] aMV = {"gifshow.com", "kuaishou.com", "static.yximgs.com"};

    /* JADX INFO: renamed from: cP */
    public static boolean m68066cP(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String host = new URI(str).getHost();
            if (m68067eg(host)) {
                return true;
            }
            return m68068eh(host);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: eg */
    private static boolean m68067eg(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : aMV) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: eh */
    private static boolean m68068eh(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = C14969e.m68144Jv().iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }
}
