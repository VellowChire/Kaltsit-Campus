package com.byazt.p799yw;

import com.byazt.p482kj.C8630c;
import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p676th.C10116vf;
import com.byazt.p717ve.InterfaceC10322vf;
import java.util.Deque;

/* JADX INFO: renamed from: com.byazt.yw.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 594, 63})
public class C11013a extends AbstractC11021w {
    @Override // com.byazt.p799yw.AbstractC11021w
    /* JADX INFO: renamed from: vf */
    public int mo53804vf(String str, int i, Deque<InterfaceC10322vf> deque, InterfaceC9137vf interfaceC9137vf) {
        if ('\'' != m53808vf(i, str)) {
            return interfaceC9137vf.mo36533vf(str, i, deque);
        }
        int i2 = i + 1;
        int length = str.length();
        int i3 = i2;
        while (i3 < length && m53808vf(i3, str) != '\'') {
            i3++;
        }
        if (m53808vf(i3, str) != '\'') {
            throw new C10116vf("String expression not surrounded by '", str.substring(i));
        }
        deque.push(new C8630c(str.substring(i2, i3)));
        return i3 + 1;
    }
}
