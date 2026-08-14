package com.byazt.p799yw;

import com.byazt.p482kj.C8631cp;
import com.byazt.p482kj.C8642mj;
import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p578pa.C9438vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10371vf;
import java.util.Deque;

/* JADX INFO: renamed from: com.byazt.yw.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 594, 15})
public class C11019t extends AbstractC11021w {
    @Override // com.byazt.p799yw.AbstractC11021w
    /* JADX INFO: renamed from: vf */
    public int mo53804vf(String str, int i, Deque<InterfaceC10322vf> deque, InterfaceC9137vf interfaceC9137vf) {
        char cM53808vf = m53808vf(i, str);
        if (!C9438vf.m45087a(cM53808vf) && cM53808vf != '$') {
            return interfaceC9137vf.mo36533vf(str, i, deque);
        }
        return m53806vf(str, i, deque);
    }

    /* JADX INFO: renamed from: vf */
    private int m53806vf(String str, int i, Deque<InterfaceC10322vf> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char cM53808vf = m53808vf(i2, str);
            if (!C9438vf.m45087a(cM53808vf) && !C9438vf.m45089t(cM53808vf) && '.' != cM53808vf && '[' != cM53808vf && ']' != cM53808vf && '_' != cM53808vf && '$' != cM53808vf) {
                break;
            }
            i3++;
        }
        String strSubstring = str.substring(i, i2);
        if (EnumC10371vf.m50629vf(strSubstring) != null) {
            deque.push(new C8642mj(strSubstring));
        } else {
            deque.push(new C8631cp(strSubstring));
        }
        return i2;
    }
}
