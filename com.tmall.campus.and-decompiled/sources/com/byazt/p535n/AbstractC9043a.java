package com.byazt.p535n;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.n.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 48, 63})
public abstract class AbstractC9043a implements InterfaceC9045cp {

    /* JADX INFO: renamed from: vf */
    public boolean f40193vf = false;

    @Override // com.byazt.p535n.InterfaceC9045cp
    /* JADX INFO: renamed from: vf */
    public void mo33445vf(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f40193vf = true;
    }

    @Override // com.byazt.p535n.InterfaceC9045cp
    /* JADX INFO: renamed from: vf */
    public boolean mo33446vf() {
        return this.f40193vf;
    }
}
