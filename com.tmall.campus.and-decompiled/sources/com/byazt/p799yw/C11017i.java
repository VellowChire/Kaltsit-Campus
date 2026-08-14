package com.byazt.p799yw;

import com.byazt.p482kj.C8634fo;
import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p578pa.C9438vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import java.util.Deque;

/* JADX INFO: renamed from: com.byazt.yw.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 594, 73})
public class C11017i extends AbstractC11021w {
    @Override // com.byazt.p799yw.AbstractC11021w
    /* JADX INFO: renamed from: vf */
    public int mo53804vf(String str, int i, Deque<InterfaceC10322vf> deque, InterfaceC9137vf interfaceC9137vf) {
        char cM53808vf;
        int i2 = i;
        while (true) {
            cM53808vf = m53808vf(i2, str);
            if (!C9438vf.m45087a(cM53808vf) && !C9438vf.m45089t(cM53808vf)) {
                break;
            }
            i2++;
        }
        if (cM53808vf != '(') {
            return interfaceC9137vf.mo36533vf(str, i, deque);
        }
        deque.push(new C8634fo(str.substring(i, i2)));
        return i2 + 1;
    }
}
