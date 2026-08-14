package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.C24176am;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.xiaomi.push.gr */
/* JADX INFO: loaded from: classes8.dex */
public final class C24336gr extends C24176am.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76845a;

    public C24336gr(Context context) {
        this.f76845a = context;
    }

    @Override // com.xiaomi.push.C24176am.b
    /* JADX INFO: renamed from: b */
    public void mo84055b() {
        ArrayList arrayList;
        synchronized (C24335gq.f76836a) {
            arrayList = new ArrayList(C24335gq.f76838a);
            C24335gq.f76838a.clear();
        }
        C24335gq.m85071b(this.f76845a, arrayList);
    }
}
