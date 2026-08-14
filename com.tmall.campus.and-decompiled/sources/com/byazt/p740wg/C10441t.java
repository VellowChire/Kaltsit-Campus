package com.byazt.p740wg;

import android.util.SparseArray;
import com.byazt.p420hs.C8157vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.wg.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1187, 15})
public final class C10441t {

    /* JADX INFO: renamed from: a */
    public final String f47493a;

    /* JADX INFO: renamed from: dt */
    public final int f47494dt;

    /* JADX INFO: renamed from: i */
    public final String f47495i;

    /* JADX INFO: renamed from: t */
    public final int f47496t;

    /* JADX INFO: renamed from: vf */
    public final String f47497vf;

    public C10441t(String str, String str2, int i, int i2, String str3) {
        this.f47497vf = str;
        this.f47493a = str2;
        this.f47496t = i;
        this.f47494dt = i2;
        this.f47495i = str3;
    }

    /* JADX INFO: renamed from: vf */
    public SparseArray<Object> m50976vf() {
        C9289dt c9289dtM43885vf = C9289dt.m43885vf();
        c9289dtM43885vf.m43889vf(8003, this.f47497vf);
        c9289dtM43885vf.m43889vf(2, this.f47493a);
        c9289dtM43885vf.m43889vf(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes, Integer.valueOf(this.f47496t));
        c9289dtM43885vf.m43889vf(8094, Integer.valueOf(this.f47494dt));
        c9289dtM43885vf.m43889vf(8547, this.f47495i);
        if (C8157vf.m36867l().m36901po() != null) {
            HashMap map = new HashMap();
            map.put("live_ad_custom_config", C8157vf.m36867l().m36901po());
            c9289dtM43885vf.m43889vf(8075, map);
        }
        return c9289dtM43885vf.m43887a();
    }

    /* JADX INFO: renamed from: a */
    public int m50975a() {
        return this.f47496t;
    }
}
