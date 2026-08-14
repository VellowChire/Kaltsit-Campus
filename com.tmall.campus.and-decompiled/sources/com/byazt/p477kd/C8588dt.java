package com.byazt.p477kd;

import com.byazt.p459jg.C8520vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.kd.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 322, 71})
public class C8588dt {

    /* JADX INFO: renamed from: com.byazt.kd.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 322, 111})
    public static class vf extends IOException {
        public vf() {
            super("APNG Format error");
        }
    }

    /* JADX INFO: renamed from: vf */
    public static List<C8591i> m39749vf(C8520vf c8520vf) throws IOException {
        if (!c8520vf.m39038vf("\u0089PNG") || !c8520vf.m39038vf("\r\n\u001a\n")) {
            throw new vf();
        }
        ArrayList arrayList = new ArrayList();
        while (c8520vf.mo39029dt() > 0) {
            arrayList.add(m39748a(c8520vf));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static C8591i m39748a(C8520vf c8520vf) throws IOException {
        C8591i c8591i;
        int iMo39031t = c8520vf.mo39031t();
        int iM39035a = c8520vf.m39035a();
        int iM39037b_ = c8520vf.m39037b_();
        if (iM39037b_ == C8596vf.f38127vf) {
            c8591i = new C8596vf();
        } else if (iM39037b_ == C8597w.f38130vf) {
            c8591i = new C8597w();
        } else if (iM39037b_ == C8594mj.f38116vf) {
            c8591i = new C8594mj();
        } else if (iM39037b_ == C8589fo.f38066vf) {
            c8591i = new C8589fo();
        } else if (iM39037b_ == C8599z.f38148vf) {
            c8591i = new C8599z();
        } else if (iM39037b_ == C8593l.f38112vf) {
            c8591i = new C8593l();
        } else {
            c8591i = new C8591i();
        }
        c8591i.f38109mj = iMo39031t;
        c8591i.f38108i = iM39037b_;
        c8591i.f38107dt = iM39035a;
        c8591i.m39790a(c8520vf);
        c8591i.f38110w = c8520vf.m39035a();
        return c8591i;
    }
}
