package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.db */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRunnableC6139db implements Runnable {

    /* JADX INFO: renamed from: a */
    protected final String f23545a;

    /* JADX INFO: renamed from: b */
    protected final Context f23546b;

    /* JADX INFO: renamed from: com.beizi.fusion.db$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a extends AbstractC6073b1 {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6628ua
        /* JADX INFO: renamed from: a */
        public void mo19408a(InterfaceC6491pc interfaceC6491pc) {
        }

        @Override // com.beizi.fusion.AbstractC6073b1
        /* JADX INFO: renamed from: a */
        public void mo19409a(InterfaceC6600ta interfaceC6600ta) {
            if (interfaceC6600ta == null || TextUtils.isEmpty(interfaceC6600ta.mo23290b())) {
                return;
            }
            AbstractRunnableC6139db.this.mo20709a(interfaceC6600ta.mo23290b());
        }
    }

    public AbstractRunnableC6139db(Context context, String str) {
        this.f23546b = context.getApplicationContext();
        this.f23545a = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo20709a(String str);

    @Override // java.lang.Runnable
    public void run() {
        C6645v c6645vM21260a = ((C6211g) C6239h.m21589a().m25701b(this.f23546b)).m21260a();
        if (c6645vM21260a != null) {
            ((InterfaceC6683w9) C6451o0.m23453a().m25701b(this.f23546b)).mo23152a(this.f23545a + "?id=" + C6215g3.m21307b(c6645vM21260a.m24822e()), new a());
        }
    }
}
