package com.beizi.fusion;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.t6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6596t6 implements InterfaceC6391mc {

    /* JADX INFO: renamed from: a */
    private Application f26422a;

    /* JADX INFO: renamed from: b */
    private String f26423b;

    /* JADX INFO: renamed from: com.beizi.fusion.t6$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        static final C6596t6 f26424a = new C6596t6();
    }

    /* JADX INFO: renamed from: a */
    public static void m24577a(Application application) {
        if (application == null) {
            return;
        }
        C6596t6 c6596t6 = b.f26424a;
        c6596t6.f26422a = application;
        m24578a(application, c6596t6);
    }

    @Override // com.beizi.fusion.InterfaceC6391mc
    /* JADX INFO: renamed from: a */
    public void mo23004a(Exception exc) {
    }

    private C6596t6() {
    }

    /* JADX INFO: renamed from: a */
    public static void m24578a(Context context, InterfaceC6391mc interfaceC6391mc) {
        AbstractC6794yj.m26171a(context).mo19515a(interfaceC6391mc);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24579a(Context context) {
        return AbstractC6794yj.m26171a(context).mo19516a();
    }

    @Override // com.beizi.fusion.InterfaceC6391mc
    /* JADX INFO: renamed from: a */
    public void mo23005a(String str) {
        if (TextUtils.isEmpty(str)) {
            mo23004a(new C6738wj("OAID is empty"));
        } else {
            this.f26423b = str;
        }
    }
}
