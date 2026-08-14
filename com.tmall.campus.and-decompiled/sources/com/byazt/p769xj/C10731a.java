package com.byazt.p769xj;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.xj.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1282, 63})
public class C10731a implements InterfaceC10733t {

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC10732dt> f49143vf = new CopyOnWriteArrayList();

    @Override // com.byazt.p769xj.InterfaceC10733t
    /* JADX INFO: renamed from: vf */
    public void mo52720vf(InterfaceC10732dt interfaceC10732dt) {
        this.f49143vf.add(interfaceC10732dt);
    }

    @Override // com.byazt.p769xj.InterfaceC10733t
    /* JADX INFO: renamed from: vf */
    public void mo52721vf(String str) {
        if (this.f49143vf.isEmpty()) {
            return;
        }
        Iterator<InterfaceC10732dt> it = this.f49143vf.iterator();
        while (it.hasNext()) {
            it.next().mo52722vf(str);
        }
    }
}
