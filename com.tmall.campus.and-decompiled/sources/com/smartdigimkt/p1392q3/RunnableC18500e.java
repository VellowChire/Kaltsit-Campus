package com.smartdigimkt.p1392q3;

import android.text.TextUtils;
import com.smartdigimkt.p1443z.C19277m;

/* JADX INFO: renamed from: com.smartdigimkt.q3.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18500e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68355a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19277m f68356b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f68357c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f68358d;

    public RunnableC18500e(String str, C19277m c19277m, String str2, long j) {
        this.f68355a = str;
        this.f68356b = c19277m;
        this.f68357c = str2;
        this.f68358d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (TextUtils.isEmpty(this.f68355a)) {
            this.f68356b.m78373a(3, this.f68357c, "H5Template load fail:h5TemplateFilePath is empty");
            return;
        }
        this.f68356b.m78374a(this.f68358d, this.f68357c, this.f68355a);
    }
}
