package com.p1574uc.webview.internal.setup.component;

import com.p1574uc.webview.base.C23695h;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.C23788r;
import com.p1574uc.webview.internal.setup.component.InterfaceC23775e;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.v */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23792v extends C23788r {

    /* JADX INFO: renamed from: c */
    private final StringBuilder f74566c;

    public C23792v(String str, int i, int i2) {
        super(str, i, i2);
        this.f74566c = new StringBuilder();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001b  */
    @Override // com.p1574uc.webview.internal.setup.component.C23788r
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo82008a(int i, C23788r.a aVar) {
        super.mo82008a(i, aVar);
        if (InterfaceC23775e.a.m81905c(i)) {
            if (i == -162 || i == -143 || i == -136) {
                this.f74566c.setLength(0);
            } else {
                switch (i) {
                }
            }
            if (this.f74566c.length() > 0) {
                this.f74566c.append(DinamicTokenizer.TokenCMA);
            }
            this.f74566c.append(i);
            if (aVar instanceof C23774d.f) {
                C23774d.f fVar = (C23774d.f) aVar;
                StringBuilder sb = this.f74566c;
                sb.append(':');
                sb.append(fVar.f74418a.f74528b);
                if (fVar.f74419b != null) {
                    StringBuilder sb2 = this.f74566c;
                    sb2.append(':');
                    sb2.append(fVar.f74419b.m81915d());
                    if (!C23784n.m81994d(fVar.f74418a.f74528b)) {
                        StringBuilder sb3 = this.f74566c;
                        sb3.append('-');
                        sb3.append(fVar.f74419b.m81913b());
                    }
                }
            }
            if (this.f74566c.length() > 300) {
                String string = this.f74566c.toString();
                this.f74566c.setLength(0);
                this.f74566c.append(string.substring(50));
            }
            C23695h.m81582c("u4upgrade_events", this.f74566c.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m82032a() {
        String strM81579b = C23695h.m81579b("u4upgrade_events", "");
        C23695h.m81582c("u4upgrade_events", "");
        return strM81579b;
    }
}
