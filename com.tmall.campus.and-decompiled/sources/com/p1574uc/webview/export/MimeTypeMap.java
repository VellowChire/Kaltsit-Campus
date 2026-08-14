package com.p1574uc.webview.export;

import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.C23763b;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.interfaces.IMimeTypeMap;
import java.util.HashMap;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class MimeTypeMap {
    private static HashMap<Integer, MimeTypeMap> sInstances;
    private IMimeTypeMap mMimeTypeMap;

    private MimeTypeMap(IMimeTypeMap iMimeTypeMap) {
        this.mMimeTypeMap = iMimeTypeMap;
    }

    public static String getFileExtensionFromUrl(String str) {
        return getSingleton().mMimeTypeMap.getFileExtensionFromUrlEx(str);
    }

    public boolean hasMimeType(String str) {
        return this.mMimeTypeMap.hasMimeType(str);
    }

    public String getMimeTypeFromExtension(String str) {
        return this.mMimeTypeMap.getMimeTypeFromExtension(str);
    }

    public boolean hasExtension(String str) {
        return this.mMimeTypeMap.hasExtension(str);
    }

    public String getExtensionFromMimeType(String str) {
        return this.mMimeTypeMap.getExtensionFromMimeType(str);
    }

    public static MimeTypeMap getSingleton() throws RuntimeException {
        return getInstance(C23766e.m81795a());
    }

    public static MimeTypeMap getSingleton(WebView webView) throws RuntimeException {
        return getInstance(webView.getCurrentViewCoreType());
    }

    private static synchronized MimeTypeMap getInstance(int i) throws RuntimeException {
        MimeTypeMap mimeTypeMap;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            mimeTypeMap = sInstances.get(Integer.valueOf(i));
            if (mimeTypeMap == null) {
                mimeTypeMap = new MimeTypeMap(C23763b.m81786e(i));
                sInstances.put(Integer.valueOf(i), mimeTypeMap);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mimeTypeMap;
    }

    public String toString() {
        return "MimeTypeMap@" + hashCode() + "[" + this.mMimeTypeMap + "]";
    }
}
