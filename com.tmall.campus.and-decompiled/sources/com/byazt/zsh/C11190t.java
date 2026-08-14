package com.byazt.zsh;

import com.byazt.p649se.AbstractC9906vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.zsh.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 756, 15})
public class C11190t extends AbstractC9906vf {

    /* JADX INFO: renamed from: a */
    public final String f51302a;

    /* JADX INFO: renamed from: vf */
    public final int f51303vf;

    public C11190t(int i, String str) {
        this.f51303vf = i;
        this.f51302a = str;
    }

    @Override // com.byazt.p649se.AbstractC9906vf
    public int getCode() {
        return this.f51303vf;
    }

    @Override // com.byazt.p649se.AbstractC9906vf
    public String getMsg() {
        return this.f51302a;
    }
}
