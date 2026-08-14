package com.anythink.core.common.p205w.p211b;

import android.content.Context;
import com.anythink.core.api.ATSDK;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5273l;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.anythink.core.common.w.b.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5234f {
    /* JADX INFO: renamed from: a */
    private static void m14814a(Context context, String str, C5273l c5273l, InterfaceC5230b interfaceC5230b) {
        if (context != null && !ATSDK.isCnSDK() && C5202p.m14652a(context)) {
            C5236h c5236h = new C5236h(context, str, c5273l, interfaceC5230b);
            new C5235g(new ArrayList(1), c5236h, 0).mo14812a(c5236h);
        } else if (interfaceC5230b != null) {
            interfaceC5230b.mo8466a();
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m14815b(Context context, String str, C5273l c5273l, InterfaceC5230b interfaceC5230b) {
        C5236h c5236h = new C5236h(context, str, c5273l, interfaceC5230b);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new C5233e());
        new C5235g(arrayList, c5236h, 0).mo14812a(c5236h);
    }
}
