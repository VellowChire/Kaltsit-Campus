package com.byazt.p448iu;

import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8966dt;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.iu.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 50})
public class C8441qa implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC8442t> f37148a;

    /* JADX INFO: renamed from: t */
    public final boolean f37149t;

    /* JADX INFO: renamed from: vf */
    public final String f37150vf;

    public C8441qa(String str, List<InterfaceC8442t> list, boolean z) {
        this.f37150vf = str;
        this.f37148a = list;
        this.f37149t = z;
    }

    /* JADX INFO: renamed from: vf */
    public String m38585vf() {
        return this.f37150vf;
    }

    /* JADX INFO: renamed from: a */
    public List<InterfaceC8442t> m38583a() {
        return this.f37148a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m38584t() {
        return this.f37149t;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8966dt(c8318y, abstractC7487t, this, c8317w);
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f37150vf + "' Shapes: " + Arrays.toString(this.f37148a.toArray()) + DinamicTokenizer.TokenRBR;
    }
}
