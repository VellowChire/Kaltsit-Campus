package com.byazt.p448iu;

import android.graphics.Path;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7358vf;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8975mj;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.iu.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 68})
public class C8439lg implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final Path.FillType f37139a;

    /* JADX INFO: renamed from: dt */
    public final C7358vf f37140dt;

    /* JADX INFO: renamed from: i */
    public final C7349dt f37141i;

    /* JADX INFO: renamed from: t */
    public final String f37142t;

    /* JADX INFO: renamed from: vf */
    public final boolean f37143vf;

    /* JADX INFO: renamed from: w */
    public final boolean f37144w;

    public C8439lg(String str, boolean z, Path.FillType fillType, C7358vf c7358vf, C7349dt c7349dt, boolean z2) {
        this.f37142t = str;
        this.f37143vf = z;
        this.f37139a = fillType;
        this.f37140dt = c7358vf;
        this.f37141i = c7349dt;
        this.f37144w = z2;
    }

    /* JADX INFO: renamed from: vf */
    public String m38582vf() {
        return this.f37142t;
    }

    /* JADX INFO: renamed from: a */
    public C7358vf m38578a() {
        return this.f37140dt;
    }

    /* JADX INFO: renamed from: t */
    public C7349dt m38581t() {
        return this.f37141i;
    }

    /* JADX INFO: renamed from: dt */
    public Path.FillType m38579dt() {
        return this.f37139a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m38580i() {
        return this.f37144w;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8975mj(c8318y, abstractC7487t, this);
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f37143vf + DinamicTokenizer.TokenRBR;
    }
}
