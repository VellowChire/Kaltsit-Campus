package com.byazt.p538nc;

import android.text.TextUtils;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.nc.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9115l {

    /* JADX INFO: renamed from: vf */
    public static final String f40415vf = "TTMediationSDK_" + C9115l.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public Map<String, Long> f40416a;

    private C9115l() {
        this.f40416a = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: vf */
    public static C9115l m42801vf() {
        return vf.f40420vf;
    }

    /* JADX INFO: renamed from: com.byazt.nc.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 258, 846})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9115l f40420vf = new C9115l();
    }

    /* JADX INFO: renamed from: vf */
    public long m42808vf(String str, String str2) {
        Long l = this.f40416a.get(str + "_" + str2);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    /* JADX INFO: renamed from: a */
    public void m42805a(final String str, final String str2) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.nc.l.1
            @Override // java.lang.Runnable
            public void run() {
                C8651a.m40009vf(C9115l.f40415vf, "adn updateShowPacingTime ritId = " + str + " adnSlotId = " + str2);
                C9111g c9111gM42806dt = C9115l.this.m42806dt(str, str2);
                if (c9111gM42806dt == null || !c9111gM42806dt.mo42748y()) {
                    return;
                }
                Date date = new Date();
                C8651a.m40009vf(C9115l.f40415vf, "adn updateShowPacingTime save time = " + C9119w.m42824a(date.getTime()));
                C9115l.this.m42803vf(str, str2, date.getTime());
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public boolean m42807t(String str, String str2) {
        String str3 = f40415vf;
        C8651a.m40009vf(str3, "adn checkPacing ritId = " + str + " adnSlotId = " + str2);
        C9111g c9111gM42806dt = m42806dt(str, str2);
        if (c9111gM42806dt != null && c9111gM42806dt.mo42748y() && c9111gM42806dt.m42760l()) {
            long time = new Date().getTime();
            long jM42762z = c9111gM42806dt.m42762z();
            long jM42762z2 = c9111gM42806dt.m42762z() + c9111gM42806dt.m42759g();
            C8651a.m40009vf(str3, "adn checkPacing currentTime = " + C9119w.m42824a(time) + " showTime = " + C9119w.m42824a(jM42762z) + " pacingBean.getPacing() = " + c9111gM42806dt.m42759g() + " pacingTime = " + C9119w.m42824a(jM42762z2));
            if (time <= jM42762z2) {
                this.f40416a.put(str + "_" + str2, Long.valueOf(time - jM42762z));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42809vf(C9111g c9111g) {
        if (c9111g == null) {
            return false;
        }
        C9111g c9111gM42806dt = m42806dt(c9111g.m42741a(), c9111g.m42745t());
        if (c9111gM42806dt == null) {
            C8651a.m40009vf(f40415vf, "adn pacing 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(c9111g.m42758fo())) {
            C8651a.m40009vf(f40415vf, "adn pacing ruleId 为空 清空本地数据 ");
            delete(c9111g.m42741a(), c9111g.m42745t());
            return false;
        }
        if (TextUtils.equals(c9111gM42806dt.m42758fo(), c9111g.m42758fo())) {
            C8651a.m40009vf(f40415vf, "adn pacing ruleId 一致 ruleId = " + c9111gM42806dt.m42758fo() + " 无需处理");
            return false;
        }
        C8651a.m40009vf(f40415vf, "adn pacing ruleId不一致，缓存新规则 old ruleId = " + c9111gM42806dt.m42758fo() + "  new ruleId = " + c9111g.m42758fo());
        delete(c9111g.m42741a(), c9111g.m42745t());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m42804a(C9111g c9111g) {
        C9110fo.m42749vf().m42752vf(c9111g);
    }

    public void delete(String str, String str2) {
        C9110fo.m42749vf().m42755vf(str, str2);
    }

    /* JADX INFO: renamed from: dt */
    public C9111g m42806dt(String str, String str2) {
        return C9110fo.m42749vf().m42751a(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42803vf(String str, String str2, long j) {
        C9110fo.m42749vf().m42756vf(str, str2, j);
    }
}
