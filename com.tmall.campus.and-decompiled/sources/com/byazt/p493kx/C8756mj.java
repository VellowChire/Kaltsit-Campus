package com.byazt.p493kx;

import com.alibaba.fastjson.asm.Opcodes;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kx.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, 120})
public class C8756mj {

    /* JADX INFO: renamed from: a */
    public int f38854a;

    /* JADX INFO: renamed from: t */
    public String f38855t;

    /* JADX INFO: renamed from: vf */
    public int f38856vf;

    public C8756mj(int i) {
        this(i, 0, null);
    }

    public C8756mj(int i, int i2) {
        this(i, i2, null);
    }

    public C8756mj(int i, String str) {
        this(i, 0, str);
    }

    public C8756mj(int i, int i2, String str) {
        this.f38856vf = i;
        this.f38854a = i2;
        this.f38855t = str;
    }

    public int getType() {
        return this.f38856vf;
    }

    /* JADX INFO: renamed from: vf */
    public int m40699vf() {
        return this.f38854a;
    }

    /* JADX INFO: renamed from: a */
    public String m40698a() {
        return this.f38855t;
    }
}
