package com.p1574uc.webview.base.zip;

import android.content.Context;
import android.text.TextUtils;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.base.cyclone.Z7Dec;
import com.p1574uc.webview.base.p1576io.C23700d;
import java.io.File;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public final class MultiThreadSevenZip {
    public static final int SZ_ERROR_LIBC_ENOSPC = 28;
    public static final int SZ_OK = 0;
    private static final String TAG = "7zmt";
    private static volatile boolean sNativeReady = false;
    private final String mCheckFile;

    public MultiThreadSevenZip() {
        this(null);
    }

    public MultiThreadSevenZip(String str) {
        this.mCheckFile = str;
    }

    public final int deccompress(Context context, String str, String str2) {
        return deccompress(context, str, str2, "");
    }

    public final int deccompress(Context context, String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iDec = Z7Dec.dec(str, str2);
        Log.m81515d(TAG, "dec7z file:" + str + ", out:" + str2 + ", ret:" + iDec + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        checkFileIfNeed(iDec, str2);
        return iDec;
    }

    private void checkFileIfNeed(int i, String str) {
        if (i == 0) {
            try {
                if (TextUtils.isEmpty(this.mCheckFile)) {
                    return;
                }
                File file = new File(this.mCheckFile);
                if (file.exists() && file.length() > 0) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("dec failed:\n");
                C23700d.m81639a(sb, new File(str));
                Log.m81521w(TAG, sb.toString());
            } catch (Throwable th) {
                Log.m81522w(TAG, "maybe dec failed", th);
            }
        }
    }
}
