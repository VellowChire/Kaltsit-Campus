package com.byazt.p314cw;

import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p432ie.C8271fo;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p498ld.C8782a;
import com.byazt.p532mx.Downloader;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p757wx.InterfaceC10586t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.cw.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 56, 71})
public class C7436dt {

    /* JADX INFO: renamed from: vf */
    public static C7436dt f31317vf;

    /* JADX INFO: renamed from: a */
    public List<InterfaceC7441mj> f31318a;

    /* JADX INFO: renamed from: vf */
    public static C7436dt m31357vf() {
        if (f31317vf == null) {
            synchronized (C7446z.class) {
                try {
                    if (f31317vf == null) {
                        f31317vf = new C7436dt();
                    }
                } finally {
                }
            }
        }
        return f31317vf;
    }

    private C7436dt() {
        ArrayList arrayList = new ArrayList();
        this.f31318a = arrayList;
        arrayList.add(new C7439i());
        this.f31318a.add(new C7435a());
        this.f31318a.add(new C7442t());
    }

    /* JADX INFO: renamed from: vf */
    public void m31358vf(C8782a c8782a, int i, InterfaceC7445y interfaceC7445y, InterfaceC10586t interfaceC10586t) {
        DownloadInfo downloadInfoM37739a;
        List<InterfaceC7441mj> list = this.f31318a;
        if (list == null || list.size() == 0 || c8782a == null) {
            interfaceC7445y.mo30781vf(c8782a);
        }
        if (!TextUtils.isEmpty(c8782a.m40866x())) {
            downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37746vf(c8782a.m40866x(), null, true);
        } else {
            downloadInfoM37739a = C8271fo.m37735vf(C7321l.getContext()).m37739a(c8782a.mo40694vf());
        }
        if (downloadInfoM37739a == null) {
            downloadInfoM37739a = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(c8782a.mo40693tn());
        }
        if (downloadInfoM37739a == null || !AdBaseConstants.MIME_APK.equals(downloadInfoM37739a.getMimeType())) {
            interfaceC7445y.mo30781vf(c8782a);
            return;
        }
        if (new C7437fo().mo31361vf(c8782a, i, interfaceC7445y)) {
            return;
        }
        Iterator<InterfaceC7441mj> it = this.f31318a.iterator();
        while (it.hasNext()) {
            if (it.next().mo31356vf(c8782a, i, interfaceC7445y, interfaceC10586t)) {
                return;
            }
        }
        interfaceC7445y.mo30781vf(c8782a);
    }
}
