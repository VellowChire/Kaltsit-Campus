package com.byazt.p596px;

import com.byazt.p613qr.InterfaceC9651a;
import com.byazt.p613qr.InterfaceC9654vf;
import com.byazt.p657sn.InterfaceC9952t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.px.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 706, 16})
public class C9537vf implements InterfaceC9651a, InterfaceC9654vf {

    /* JADX INFO: renamed from: a */
    public final boolean f42843a = false;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC9952t f42844vf;

    public C9537vf(InterfaceC9952t interfaceC9952t) {
        this.f42844vf = interfaceC9952t;
    }

    @Override // com.byazt.p613qr.InterfaceC9654vf
    /* JADX INFO: renamed from: vf */
    public Map<String, Object> mo45685vf(File file) {
        if (file.getName().endsWith(".prop")) {
            return new C9533a(this.f42844vf, this.f42843a).mo45685vf(file);
        }
        File file2 = new File(file.getParent(), file.getName() + ".prop");
        if (file2.exists() && file2.length() > 0) {
            return new C9533a(this.f42844vf, this.f42843a).mo45685vf(file2);
        }
        if (file.getName().endsWith("xml")) {
            if (C9535i.m45687vf()) {
                return new C9535i(this.f42844vf, this.f42843a).mo45685vf(file);
            }
            return new C9538w(this.f42844vf, this.f42843a).mo45685vf(file);
        }
        return new ConcurrentHashMap();
    }

    @Override // com.byazt.p613qr.InterfaceC9651a
    /* JADX INFO: renamed from: vf */
    public void mo45686vf(Map<String, Object> map, File file) throws Throwable {
        if (!file.getName().endsWith(".prop")) {
            file = new File(file.getParent(), file.getName() + ".prop");
        }
        file.setReadable(true, false);
        new C9533a(this.f42844vf, this.f42843a).mo45686vf(map, file);
    }
}
