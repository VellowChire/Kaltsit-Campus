package com.smartdigimkt.p1335h1;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1341i1.AbstractC18055t;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.C18180q;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.h1.e */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC18008e {
    /* JADX INFO: renamed from: a */
    View mo77018a(Context context);

    /* JADX INFO: renamed from: a */
    AbstractC18055t mo77019a(Context context, AbstractC18079h abstractC18079h, C18016a c18016a, boolean z);

    /* JADX INFO: renamed from: a */
    void mo77020a(Activity activity, Map map, String str, String str2, String str3);

    /* JADX INFO: renamed from: a */
    void mo77021a(ViewGroup viewGroup, Map map, boolean z);

    /* JADX INFO: renamed from: a */
    void mo77022a(C18180q c18180q);

    /* JADX INFO: renamed from: b */
    void mo77023b(Activity activity, Map map, String str, String str2, String str3);

    void destroy();

    boolean isAdReady();
}
