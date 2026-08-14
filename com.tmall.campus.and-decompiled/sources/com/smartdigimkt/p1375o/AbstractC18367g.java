package com.smartdigimkt.p1375o;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.smartdigimkt.o.g */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18367g {
    /* JADX INFO: renamed from: a */
    public static void m77367a(Context context) throws Exception {
        try {
            Intent intent = new Intent("com.bun.msa.action.start.service");
            intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaKlService");
            intent.putExtra("com.bun.msa.param.pkgname", context.getPackageName());
            intent.putExtra("com.bun.msa.param.runinset", true);
            context.startForegroundService(intent);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }
}
