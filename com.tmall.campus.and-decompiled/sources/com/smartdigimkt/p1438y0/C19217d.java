package com.smartdigimkt.p1438y0;

import android.content.Context;
import android.media.AudioManager;
import com.smartdigimkt.p1365m1.C18227u;

/* JADX INFO: renamed from: com.smartdigimkt.y0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C19217d {

    /* JADX INFO: renamed from: a */
    public final Context f70804a;

    /* JADX INFO: renamed from: b */
    public final AudioManager f70805b;

    /* JADX INFO: renamed from: c */
    public boolean f70806c = false;

    /* JADX INFO: renamed from: d */
    public C18227u f70807d;

    /* JADX INFO: renamed from: e */
    public C19216c f70808e;

    public C19217d(Context context) {
        this.f70804a = context;
        this.f70805b = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }
}
