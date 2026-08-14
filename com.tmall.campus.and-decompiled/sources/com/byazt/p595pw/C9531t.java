package com.byazt.p595pw;

import android.graphics.Bitmap;
import com.byazt.p575oy.C9405mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p794yq.C10944h;
import com.byazt.yly.C10935a;

/* JADX INFO: renamed from: com.byazt.pw.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 34, 15})
public class C9531t implements InterfaceC10782e<Bitmap> {

    /* JADX INFO: renamed from: a */
    public C10935a f42809a;

    /* JADX INFO: renamed from: vf */
    public boolean f42810vf;

    /* JADX INFO: renamed from: vf */
    public void m45679vf(String str) {
        C10935a c10935a;
        if (!this.f42810vf || (c10935a = this.f42809a) == null) {
            return;
        }
        c10935a.m53393t(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m45678vf(int i) {
        C10935a c10935a;
        if (!this.f42810vf || (c10935a = this.f42809a) == null) {
            return;
        }
        c10935a.m53395vf(i);
    }

    /* JADX INFO: renamed from: a */
    public void m45675a(String str) {
        C10935a c10935a;
        if (!this.f42810vf || (c10935a = this.f42809a) == null) {
            return;
        }
        c10935a.m53399w(str);
    }

    /* JADX INFO: renamed from: t */
    public void m45677t(String str) {
        C10935a c10935a;
        if (!this.f42810vf || (c10935a = this.f42809a) == null) {
            return;
        }
        c10935a.m53379dt(str);
    }

    /* JADX INFO: renamed from: dt */
    public void m45676dt(String str) {
        C10935a c10935a;
        if (!this.f42810vf || (c10935a = this.f42809a) == null) {
            return;
        }
        c10935a.m53401y(str);
    }

    public C9531t(boolean z) {
        this.f42810vf = z;
        if (z) {
            this.f42809a = C10935a.m53374a();
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10782e
    public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
        if (!this.f42810vf || this.f42809a == null) {
            return;
        }
        if (interfaceC10800qa == null || interfaceC10800qa.getResult() == null) {
            this.f42809a.m53377a(202).m53390mj(C9405mj.m44681vf(202));
            C10944h.m53426vf().m53479vf(this.f42809a);
        }
    }

    @Override // com.byazt.p772xn.InterfaceC10782e
    public void onFailed(int i, String str, Throwable th) {
        C10935a c10935a;
        if (!this.f42810vf || (c10935a = this.f42809a) == null) {
            return;
        }
        c10935a.m53377a(201).m53390mj(C9405mj.m44681vf(201));
        C10944h.m53426vf().m53479vf(this.f42809a);
    }
}
