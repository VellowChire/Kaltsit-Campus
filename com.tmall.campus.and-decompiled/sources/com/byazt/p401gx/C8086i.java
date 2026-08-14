package com.byazt.p401gx;

import com.byazt.p433if.C8306i;
import com.byazt.p433if.InterfaceC8319z;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.gx.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, 73})
public class C8086i implements InterfaceC8319z {

    /* JADX INFO: renamed from: vf */
    public static final Set<String> f34938vf = new HashSet();

    @Override // com.byazt.p433if.InterfaceC8319z
    /* JADX INFO: renamed from: vf */
    public void mo36294vf(String str) {
        mo36295vf(str, null);
    }

    @Override // com.byazt.p433if.InterfaceC8319z
    /* JADX INFO: renamed from: vf */
    public void mo36295vf(String str, Throwable th) {
        Set<String> set = f34938vf;
        if (set.contains(str)) {
            return;
        }
        C8826qa.m41122a("LOTTIE", str, th);
        set.add(str);
    }

    @Override // com.byazt.p433if.InterfaceC8319z
    /* JADX INFO: renamed from: a */
    public void mo36293a(String str, Throwable th) {
        boolean z = C8306i.f36588vf;
    }
}
