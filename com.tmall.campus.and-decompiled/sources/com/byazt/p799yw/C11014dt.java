package com.byazt.p799yw;

import com.byazt.p482kj.C8643ot;
import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10368dt;
import java.util.Deque;

/* JADX INFO: renamed from: com.byazt.yw.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 594, 71})
public class C11014dt extends AbstractC11021w {
    @Override // com.byazt.p799yw.AbstractC11021w
    /* JADX INFO: renamed from: vf */
    public int mo53804vf(String str, int i, Deque<InterfaceC10322vf> deque, InterfaceC9137vf interfaceC9137vf) {
        if ('(' != m53808vf(i, str)) {
            return interfaceC9137vf.mo36533vf(str, i, deque);
        }
        deque.push(new C8643ot(EnumC10368dt.LEFT_PAREN));
        return i + 1;
    }
}
