package com.smartdigimkt.p1321f;

import android.text.TextUtils;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.InterfaceC17888n;

/* JADX INFO: renamed from: com.smartdigimkt.f.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C17833o implements InterfaceC17888n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f65970a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17839u f65971b;

    public C17833o(C17839u c17839u, C17892r c17892r) {
        this.f65971b = c17839u;
        this.f65970a = c17892r;
    }

    @Override // com.smartdigimkt.p1327g.InterfaceC17888n
    public final void onCallback(C17892r c17892r) {
        if (c17892r != null) {
            C17892r c17892r2 = this.f65970a;
            c17892r2.f66131A = c17892r.f66131A;
            c17892r2.f66132B = c17892r.f66132B;
            c17892r2.f66133C = c17892r.f66133C;
            c17892r2.f66134D = c17892r.f66134D;
            if (TextUtils.isEmpty(c17892r.f66135E)) {
                c17892r.f66135E = "1";
            }
            c17892r2.f66135E = c17892r.f66135E;
            C17892r c17892r3 = this.f65970a;
            c17892r3.f66136F = c17892r.f66136F;
            c17892r3.f66137G = c17892r.f66137G;
            c17892r3.f66161x = c17892r.f66161x;
            c17892r3.f66163z = c17892r.m76858b();
            C17892r c17892r4 = this.f65970a;
            c17892r4.f66145h = c17892r.f66145h;
            c17892r4.f66146i = c17892r.f66146i;
        }
        this.f65971b.m76814c(this.f65970a);
    }
}
