package com.byazt.p314cw;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8271fo;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p498ld.C8782a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.cw.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 56, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7446z {

    /* JADX INFO: renamed from: vf */
    public static C7446z f31341vf;

    /* JADX INFO: renamed from: a */
    public List<InterfaceC7438g> f31342a;

    /* JADX INFO: renamed from: vf */
    public static C7446z m31378vf() {
        if (f31341vf == null) {
            synchronized (C7446z.class) {
                try {
                    if (f31341vf == null) {
                        f31341vf = new C7446z();
                    }
                } finally {
                }
            }
        }
        return f31341vf;
    }

    private C7446z() {
        ArrayList arrayList = new ArrayList();
        this.f31342a = arrayList;
        arrayList.add(new C7437fo());
        this.f31342a.add(new C7440l());
        this.f31342a.add(new C7444w());
        this.f31342a.add(new C7443vf());
    }

    /* JADX INFO: renamed from: vf */
    public void m31379vf(C8782a c8782a, int i, InterfaceC7445y interfaceC7445y) {
        DownloadInfo downloadInfoM37739a;
        List<InterfaceC7438g> list = this.f31342a;
        if (list == null || list.size() == 0 || c8782a == null) {
            interfaceC7445y.mo30781vf(c8782a);
            return;
        }
        if (!TextUtils.isEmpty(c8782a.m40866x())) {
            downloadInfoM37739a = C8271fo.m37735vf((Context) null).m37746vf(c8782a.m40866x(), null, true);
        } else {
            downloadInfoM37739a = C8271fo.m37735vf((Context) null).m37739a(c8782a.mo40694vf());
        }
        if (downloadInfoM37739a == null || !AdBaseConstants.MIME_APK.equals(downloadInfoM37739a.getMimeType())) {
            interfaceC7445y.mo30781vf(c8782a);
            return;
        }
        boolean z = C8187vf.m37102vf(c8782a.mo40693tn()).m37116vf("pause_optimise_switch", 0) == 1;
        for (InterfaceC7438g interfaceC7438g : this.f31342a) {
            if (z || (interfaceC7438g instanceof C7440l)) {
                if (interfaceC7438g.mo31361vf(c8782a, i, interfaceC7445y)) {
                    return;
                }
            }
        }
        interfaceC7445y.mo30781vf(c8782a);
    }
}
