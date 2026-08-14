package com.byazt.p477kd;

import android.text.TextUtils;
import com.byazt.p459jg.C8520vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.kd.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 322, 73})
public class C8591i {

    /* JADX INFO: renamed from: dt */
    public int f38107dt;

    /* JADX INFO: renamed from: i */
    public int f38108i;

    /* JADX INFO: renamed from: mj */
    public int f38109mj;

    /* JADX INFO: renamed from: w */
    public int f38110w;

    /* JADX INFO: renamed from: vf */
    public void mo39791vf(C8520vf c8520vf) throws IOException {
    }

    /* JADX INFO: renamed from: vf */
    public static int m39789vf(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }

    /* JADX INFO: renamed from: a */
    public void m39790a(C8520vf c8520vf) throws IOException {
        int iMo39029dt = c8520vf.mo39029dt();
        mo39791vf(c8520vf);
        int iMo39029dt2 = iMo39029dt - c8520vf.mo39029dt();
        int i = this.f38107dt;
        if (iMo39029dt2 > i) {
            throw new IOException("Out of chunk area");
        }
        if (iMo39029dt2 < i) {
            c8520vf.mo39033vf(i - iMo39029dt2);
        }
    }
}
