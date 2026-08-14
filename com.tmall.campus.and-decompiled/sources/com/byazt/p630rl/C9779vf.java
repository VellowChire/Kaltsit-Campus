package com.byazt.p630rl;

import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7104ox;
import com.byazt.p370fm.C7843ww;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8070l;
import com.byazt.p427hz.C8196w;
import com.byazt.p443ip.C8391vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p557nz.C9262a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11147xj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.template.p1454db.DXFileDataBaseEntry;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.rl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, 16})
public class C9779vf extends C9262a {

    /* JADX INFO: renamed from: w */
    public boolean f44012w;

    public C9779vf(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, String str, boolean z, boolean z2) {
        super(tTBaseVideoActivity, c7088k, str, z, z2);
    }

    @Override // com.byazt.p557nz.C9262a
    /* JADX INFO: renamed from: vf */
    public void mo43708vf(NativeExpressView nativeExpressView) {
        Map<String, Object> mapM35933vf = this.f41102vf.m35933vf(this.f41089a);
        if (nativeExpressView.getDynamicShowType() == 0) {
            C7843ww.m34633vf(mapM35933vf, this.f41089a, nativeExpressView);
        } else {
            mapM35933vf.put("dynamic_show_type", Integer.valueOf(nativeExpressView.getDynamicShowType()));
            byte showDLFactorsEventParams = nativeExpressView.getShowDLFactorsEventParams();
            if (showDLFactorsEventParams != -1) {
                mapM35933vf.put(DXFileDataBaseEntry.Columns.BIZ_TYPE, Byte.valueOf(showDLFactorsEventParams));
            }
        }
        C7094mg c7094mgM28276kw = this.f41089a.m28276kw();
        Double dM35872bp = null;
        if (c7094mgM28276kw != null) {
            mapM35933vf.put("refresh_num", Integer.valueOf(c7094mgM28276kw.m28583t()));
            if (this.f44012w) {
                dM35872bp = this.f41102vf.m35872bp();
            }
        }
        C8567dt.m39500vf(this.f41089a, this.f41101t, mapM35933vf, dM35872bp);
        nativeExpressView.getAdShowTime().m39584vf(1.0f, 11);
        C8391vf.m38418vf().m38421dt();
        C11147xj.m54692vf(this.f41089a.m28315n());
    }

    /* JADX INFO: renamed from: t */
    public void m47136t(boolean z) {
        this.f44012w = z;
    }

    @Override // com.byazt.p557nz.C9262a
    /* JADX INFO: renamed from: fo */
    public C8196w mo43699fo() {
        C8196w c8196wM28724vf = C7104ox.m28724vf(1, this.f41089a);
        c8196wM28724vf.setCid(this.f41089a.mo28171dt());
        c8196wM28724vf.setWidth(100);
        c8196wM28724vf.setHeight(100);
        c8196wM28724vf.setLogExtra(this.f41089a.mo28488w_());
        c8196wM28724vf.setQuiet(this.f41091dt);
        if (C8070l.m36175vf(this.f41089a)) {
            c8196wM28724vf.setAudio(true);
        }
        return c8196wM28724vf;
    }
}
