package com.byazt.p799yw;

import com.alibaba.fastjson.parser.JSONLexer;
import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p578pa.C9438vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import java.util.Deque;

/* JADX INFO: renamed from: com.byazt.yw.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 594, 80})
public abstract class AbstractC11021w {
    /* JADX INFO: renamed from: vf */
    public abstract int mo53804vf(String str, int i, Deque<InterfaceC10322vf> deque, InterfaceC9137vf interfaceC9137vf);

    /* JADX INFO: renamed from: vf */
    public char m53808vf(int i, String str) {
        return i >= str.length() ? JSONLexer.EOI : str.charAt(i);
    }

    /* JADX INFO: renamed from: a */
    public int m53807a(int i, String str) {
        while (C9438vf.m45090vf(m53808vf(i, str))) {
            i++;
        }
        return i;
    }

    public int getIdentifier(int i, String str) {
        int i2 = 0;
        while (true) {
            int i3 = i2 + i;
            char cM53808vf = m53808vf(i3, str);
            if (!C9438vf.m45087a(cM53808vf) && !C9438vf.m45089t(cM53808vf)) {
                return i3;
            }
            i2++;
        }
    }
}
