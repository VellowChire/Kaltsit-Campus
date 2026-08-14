package com.p1274qq.p1275e.comm.managers.devtool;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class DevTools {

    /* JADX INFO: renamed from: a */
    public String f64810a;

    public String getDemoGameUrl() {
        String str = this.f64810a;
        this.f64810a = null;
        return str;
    }

    public void testDemoGame(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context.getPackageName().equals("com.qq.e.union.demo.union")) {
            this.f64810a = str;
        }
    }
}
