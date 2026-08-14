package com.smartdigimkt.dlopt.api;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1321f.C17824f;
import com.smartdigimkt.p1321f.C17839u;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: loaded from: classes6.dex */
public class ATDownloadHandler {
    public static ATApkManager getATApkManager(Context context) {
        if (!(context instanceof Activity)) {
            Log.e("sdm", "Context must be Activity.");
            return null;
        }
        if (!TextUtils.isEmpty(C19229g.m78213f().m78214a())) {
            return new C17824f(context, C17839u.m76803a(context));
        }
        Log.e("sdm", "getATApkManager() failed. You should init SDK first.");
        return null;
    }
}
