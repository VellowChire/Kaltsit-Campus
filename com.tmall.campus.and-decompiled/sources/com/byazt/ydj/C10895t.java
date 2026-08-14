package com.byazt.ydj;

import android.text.TextUtils;
import com.byazt.mfl.C8927a;
import com.byazt.mfl.C8929vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.ydj.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, 15})
public class C10895t {
    /* JADX INFO: renamed from: vf */
    public static String[] m53189vf(File file) {
        String[] strArrM41744vf = C8927a.m41744vf(file);
        return TextUtils.isEmpty(strArrM41744vf[0]) ? C8929vf.m41755vf(file) : strArrM41744vf;
    }
}
