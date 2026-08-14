package com.byazt.p314cw;

import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p295cb.C7322lg;
import com.byazt.p432ie.C8271fo;
import com.byazt.p498ld.C8782a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p757wx.InterfaceC10586t;

/* JADX INFO: renamed from: com.byazt.cw.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 56, 73})
public class C7439i implements InterfaceC7441mj {
    @Override // com.byazt.p314cw.InterfaceC7441mj
    /* JADX INFO: renamed from: vf */
    public boolean mo31356vf(C8782a c8782a, int i, InterfaceC7445y interfaceC7445y, InterfaceC10586t interfaceC10586t) {
        DownloadInfo downloadInfoM37739a;
        if (c8782a == null) {
            return false;
        }
        if (!TextUtils.isEmpty(c8782a.m40866x())) {
            downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37746vf(c8782a.m40866x(), null, true);
        } else {
            downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37739a(c8782a.mo40694vf());
        }
        return C7322lg.m30842vf(c8782a, downloadInfoM37739a, i, interfaceC7445y, true, interfaceC10586t);
    }
}
