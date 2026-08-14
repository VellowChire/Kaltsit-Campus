package com.byazt.p579pc;

import android.text.TextUtils;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.gmr.AbstractC8004vf;
import com.byazt.gmr.C8000dt;
import com.byazt.p271az.C7083i;
import com.byazt.p500lg.C8785a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p736wb.C10403a;
import com.byazt.p753wt.C10552vf;
import com.byazt.uwb.C10276a;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.pc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 16})
public class C9443vf implements InterfaceC7667t {

    /* JADX INFO: renamed from: vf */
    public final C10276a f42116vf = new C10276a();

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        C10556t.m51582vf(this.f42116vf, c10552vf.m51531t(), map, map2);
        if (!m45099vf(map2)) {
            c10552vf.m51527a(map2, null);
            return true;
        }
        if (new C10403a(m45098vf(map2, AbstractC8004vf.m35774dt(map2)), this.f42116vf.m50279cz()).mo35721vf(map2)) {
            C10556t.m51587vf(map2, C8785a.f38987t);
            c10552vf.m51526a(map2);
        } else {
            c10552vf.m51527a(map2, null);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private AbstractC8004vf m45098vf(Map<String, Object> map, int i) {
        C10276a c10276a = this.f42116vf;
        C8000dt c8000dt = new C8000dt(c10276a, c10276a.getContext(), this.f42116vf.m50290y(), this.f42116vf.m50280fo(), this.f42116vf.m50282h(), this.f42116vf.m50278c(), map, true);
        c8000dt.m35789a(this.f42116vf.m50284ju());
        c8000dt.m35798vf(this.f42116vf.m50285l(), i);
        c8000dt.m35795vf(this.f42116vf.m50281g());
        c8000dt.m35797vf(this.f42116vf.m50286mj());
        c8000dt.m35792vf(this.f42116vf.m50291z());
        c8000dt.m35796vf(this.f42116vf.m50287qa());
        c8000dt.m35793vf(this.f42116vf.mo28414u_());
        return c8000dt;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45099vf(Map<String, Object> map) {
        if (C10556t.m51574vf(this.f42116vf, map) == null || this.f42116vf.getContext() == null) {
            return false;
        }
        if (TextUtils.isEmpty(this.f42116vf.m50282h())) {
            C7083i c7083iMo28284lg = this.f42116vf.mo28284lg();
            if (c7083iMo28284lg != null) {
                this.f42116vf.m50289vf(c7083iMo28284lg.m28034a());
            }
            if (TextUtils.isEmpty(this.f42116vf.m50282h())) {
                return false;
            }
        }
        return (TextUtils.isEmpty(this.f42116vf.m50290y()) || this.f42116vf.m50280fo() == null) ? false : true;
    }
}
