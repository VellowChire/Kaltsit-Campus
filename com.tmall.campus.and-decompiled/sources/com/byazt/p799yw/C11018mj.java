package com.byazt.p799yw;

import com.byazt.p482kj.C8641lg;
import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p578pa.C9438vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10370t;
import java.util.Deque;

/* JADX INFO: renamed from: com.byazt.yw.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 594, 120})
public class C11018mj extends AbstractC11021w {
    /* JADX INFO: renamed from: vf */
    private boolean m53805vf(String str, int i, Deque<InterfaceC10322vf> deque) {
        if ('-' == m53808vf(i, str)) {
            if (deque.peek() != null && !EnumC10370t.m50626vf(deque.peek().mo39987vf())) {
                return false;
            }
            if (C9438vf.m45089t(m53808vf(i + 1, str))) {
                return true;
            }
            throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i));
        }
        return C9438vf.m45089t(m53808vf(i, str));
    }

    @Override // com.byazt.p799yw.AbstractC11021w
    /* JADX INFO: renamed from: vf */
    public int mo53804vf(String str, int i, Deque<InterfaceC10322vf> deque, InterfaceC9137vf interfaceC9137vf) {
        char cM53808vf;
        if (!m53805vf(str, i, deque)) {
            return interfaceC9137vf.mo36533vf(str, i, deque);
        }
        int i2 = m53808vf(i, str) == '-' ? i + 1 : i;
        boolean z = false;
        while (true) {
            cM53808vf = m53808vf(i2, str);
            if (!C9438vf.m45089t(cM53808vf) && (z || cM53808vf != '.')) {
                break;
            }
            i2++;
            if (cM53808vf == '.') {
                z = true;
            }
        }
        if (cM53808vf == '.') {
            throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i, i2));
        }
        deque.push(new C8641lg(str.substring(i, i2)));
        return i2;
    }
}
