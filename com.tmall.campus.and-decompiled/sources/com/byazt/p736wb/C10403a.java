package com.byazt.p736wb;

import com.byazt.fal.InterfaceC7747a;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.wb.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 834, 63})
public class C10403a implements InterfaceC9607vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC9607vf f47311a;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7747a f47312vf;

    public C10403a(InterfaceC9607vf interfaceC9607vf, InterfaceC7747a interfaceC7747a) {
        this.f47311a = interfaceC9607vf;
        this.f47312vf = interfaceC7747a;
    }

    public C10403a(InterfaceC7747a interfaceC7747a) {
        this.f47312vf = interfaceC7747a;
    }

    @Override // com.byazt.p608qk.InterfaceC9607vf
    /* JADX INFO: renamed from: vf */
    public boolean mo35721vf(Map<String, Object> map) {
        InterfaceC7747a interfaceC7747a = this.f47312vf;
        if (interfaceC7747a == null) {
            return this.f47311a.mo35721vf(map);
        }
        if (interfaceC7747a.mo30538vf()) {
            return true;
        }
        InterfaceC9607vf interfaceC9607vf = this.f47311a;
        if (interfaceC9607vf == null) {
            return false;
        }
        return interfaceC9607vf.mo35721vf(map);
    }
}
