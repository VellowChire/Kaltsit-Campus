package com.smartdigimkt.p1396r1;

import android.view.View;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.sdk.basead.p1406ui.MraidSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.b4 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18585b4 implements InterfaceC18731u3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MraidSplashATView f68541a;

    public C18585b4(MraidSplashATView mraidSplashATView) {
        this.f68541a = mraidSplashATView;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: a */
    public final void mo77552a(String str) {
        MraidSplashATView mraidSplashATView = this.f68541a;
        mraidSplashATView.f69039c.f66780l = str;
        mraidSplashATView.mo77723a(1, 13);
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: b */
    public final void mo77553b() {
        this.f68541a.m77781a(new C17633f(C4691b.f13856k, C4691b.f13834V));
        this.f68541a.mo77742a(5, true);
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: c */
    public final void mo77554c() {
        this.f68541a.mo77722a(106);
        MraidSplashATView mraidSplashATView = this.f68541a;
        int size = mraidSplashATView.f69046j.size();
        for (int i = 0; i < size; i++) {
            View view = (View) mraidSplashATView.f69046j.get(i);
            if (view != null) {
                view.setOnClickListener(mraidSplashATView.f69163P);
            }
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18731u3
    /* JADX INFO: renamed from: a */
    public final void mo77551a() {
        try {
            MraidSplashATView mraidSplashATView = this.f68541a;
            int i = MraidSplashATView.f69321c0;
            if (mraidSplashATView.f69039c.m77085j() && mraidSplashATView.f69322b0 == null) {
                return;
            }
            int i2 = mraidSplashATView.f69038b.f66605r.f66849S;
            if (i2 < 0) {
                i2 = 100;
            }
            mraidSplashATView.m77724a(i2, new RunnableC18593c4(mraidSplashATView));
        } catch (Throwable unused) {
        }
    }
}
