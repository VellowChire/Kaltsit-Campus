package com.byazt.p629rj;

import com.byazt.p254ad.C6963vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.rj.vf */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1001, 16})
public abstract class AbstractC9768vf {
    /* JADX INFO: renamed from: a */
    public abstract List<InterfaceC7873a> mo38745a(int i, InterfaceC7873a interfaceC7873a, boolean z, List<String> list, String str);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo38747a(int i, String str, InterfaceC7873a interfaceC7873a);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo38743vf(InterfaceC7873a interfaceC7873a);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo38750vf(String str);

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> m47086vf(int i, InterfaceC7873a interfaceC7873a, boolean z, List<String> list, String str) {
        if (C6963vf.m26575vf(i)) {
            return mo38745a(i, interfaceC7873a, z, list, str);
        }
        if (mo38743vf(interfaceC7873a)) {
            return mo38745a(i, interfaceC7873a, z, list, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m47087vf(int i, String str, InterfaceC7873a interfaceC7873a) {
        if (C6963vf.m26575vf(i)) {
            return mo38750vf(str);
        }
        if (mo38743vf(interfaceC7873a)) {
            return mo38747a(i, str, interfaceC7873a);
        }
        return false;
    }
}
