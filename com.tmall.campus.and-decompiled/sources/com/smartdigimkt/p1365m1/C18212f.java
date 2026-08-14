package com.smartdigimkt.p1365m1;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.smartdigimkt.p1396r1.C18696p3;
import com.smartdigimkt.p1438y0.InterfaceC19215b;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.m1.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18212f implements InterfaceC19215b {

    /* JADX INFO: renamed from: a */
    public AbstractC18213g f67639a;

    /* JADX INFO: renamed from: b */
    public DialogC18220n f67640b;

    /* JADX INFO: renamed from: c */
    public WeakReference f67641c;

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77278a(String str) {
        AbstractC18213g abstractC18213g = this.f67639a;
        if (abstractC18213g != null) {
            ((C18696p3) abstractC18213g).mo77278a(str);
        }
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77280a(boolean z) {
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    public final void close() {
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77277a() {
        close();
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77279a(String str, boolean z) {
        Context context;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference weakReference = this.f67641c;
            if (weakReference == null || (context = (Context) weakReference.get()) == null) {
                return;
            }
            DialogC18220n dialogC18220n = this.f67640b;
            if (dialogC18220n == null || !dialogC18220n.isShowing()) {
                DialogC18220n dialogC18220n2 = new DialogC18220n(context, bundle, this.f67639a);
                this.f67640b = dialogC18220n2;
                dialogC18220n2.show();
            }
        } catch (Throwable unused) {
        }
    }
}
