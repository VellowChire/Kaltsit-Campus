package com.byazt.gmr;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p285bo.AbstractC7258dt;
import com.byazt.p285bo.AbstractC7261vf;
import com.byazt.p480kh.C8613t;
import com.byazt.p516mc.InterfaceC8899i;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p736wb.C10404vf;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11139r;
import com.byazt.rzt.C9870t;
import com.byazt.uwb.InterfaceC10281mj;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.gmr.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, 71})
public class C8000dt extends AbstractC8004vf {

    /* JADX INFO: renamed from: l */
    public final boolean f34531l;

    public C8000dt(InterfaceC10281mj interfaceC10281mj, Context context, String str, C8613t c8613t, String str2, boolean z, Map<String, Object> map, boolean z2) {
        this.f34591vf = interfaceC10281mj;
        this.f34590t = context;
        this.f34581dt = str;
        this.f34585i = c8613t;
        this.f34592w = str2;
        this.f34594z = z;
        this.f34580a = map;
        this.f34531l = z2;
    }

    @Override // com.byazt.gmr.AbstractC8004vf
    /* JADX INFO: renamed from: i */
    public AbstractC7261vf mo35724i(final Map<String, Object> map) {
        final int iM35774dt = AbstractC8004vf.m35774dt(map);
        String str = this.f34581dt;
        C9870t.m47432vf(str, str, this.f34591vf.mo28351q_(), iM35774dt);
        map.put("action_type_button", 2);
        InterfaceC10281mj interfaceC10281mj = this.f34591vf;
        if (interfaceC10281mj != null && !TextUtils.isEmpty(interfaceC10281mj.mo28171dt())) {
            map.put("id", Long.valueOf(Double.valueOf(this.f34591vf.mo28171dt()).longValue()));
        }
        if (!mo35725t(iM35774dt)) {
            m35791t(map);
            return null;
        }
        AbstractC7261vf abstractC7261vf = new AbstractC7261vf() { // from class: com.byazt.gmr.dt.1
            @Override // com.byazt.p756ww.IDownloadButtonClickListener
            public void handleComplianceDialog(boolean z) {
            }

            @Override // com.byazt.p756ww.IDownloadButtonClickListener
            public void handleMarketFailedComplianceDialog() {
                if (map == null) {
                    return;
                }
                C9870t.m47425vf(0, iM35774dt);
                C8000dt c8000dt = C8000dt.this;
                c8000dt.f34585i.m39926vf(c8000dt.m35788a(iM35774dt));
                map.remove("downloadButtonClickListener");
                if (C8000dt.this.m35800vf((C7071dt) null, (AbstractC7261vf) null, map)) {
                    return;
                }
                C8000dt.this.m35791t(map);
            }
        };
        C9870t.m47434vf(map, abstractC7261vf);
        return abstractC7261vf;
    }

    @Override // com.byazt.gmr.AbstractC8004vf
    /* JADX INFO: renamed from: t */
    public boolean mo35725t(int i) {
        Function<SparseArray<Object>, Object> function = this.f34582fo;
        return function != null && C9870t.m47423vf(function, i) == 2;
    }

    @Override // com.byazt.gmr.AbstractC8004vf
    /* JADX INFO: renamed from: vf */
    public AbstractC7258dt mo35726vf(Map<String, Object> map, final C11139r<String, Object> c11139r) {
        final int iM35774dt = AbstractC8004vf.m35774dt(c11139r);
        return new AbstractC7258dt() { // from class: com.byazt.gmr.dt.2
            @Override // com.byazt.p285bo.AbstractC7258dt
            public void onItemClick() {
                if (!C8000dt.this.f34593y && !C8000dt.this.f34591vf.mo28500x_()) {
                    if (C8000dt.this.f34531l) {
                        C7088k c7088kM35787a = C8000dt.this.m35787a();
                        C8000dt c8000dt = C8000dt.this;
                        C10556t.m51578vf(c7088kM35787a, c8000dt.f34590t, c8000dt.f34581dt, (Map<String, Object>) null, (InterfaceC8899i) null);
                        return;
                    }
                    C8000dt c8000dt2 = C8000dt.this;
                    InterfaceC10281mj interfaceC10281mj = c8000dt2.f34591vf;
                    if (interfaceC10281mj instanceof C7088k) {
                        Context context = c8000dt2.f34590t;
                        String str = c8000dt2.f34581dt;
                        new C10404vf((C7088k) interfaceC10281mj, context, str, C11136po.m54487dt(str), new HashMap(), null, null).mo35721vf(new HashMap());
                        return;
                    }
                    return;
                }
                C9870t.m47421a(1, iM35774dt);
                c11139r.remove("itemClickListener");
                C8000dt.this.f34582fo.apply(C9289dt.m43885vf().m43888vf(17).m43890vf(Void.class).m43889vf(0, c11139r).m43887a());
            }
        };
    }
}
