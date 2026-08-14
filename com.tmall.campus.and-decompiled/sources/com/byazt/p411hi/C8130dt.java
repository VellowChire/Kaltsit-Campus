package com.byazt.p411hi;

import com.byazt.p505ln.C8834y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.yhc.C10908a;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.hi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 788, 71})
public class C8130dt extends C10908a {
    public C8130dt(int i, int i2) {
        super(i, i2);
    }

    @Override // com.byazt.yhc.C10908a, com.byazt.yhc.AbstractC10909vf
    /* JADX INFO: renamed from: vf */
    public void mo36563vf(List<File> list) {
        int size = list.size();
        if (mo53218vf(0L, size)) {
            return;
        }
        for (File file : list) {
            C8834y.m41185t(file);
            size--;
            if (mo53219vf(file, 0L, size)) {
                return;
            }
        }
    }
}
