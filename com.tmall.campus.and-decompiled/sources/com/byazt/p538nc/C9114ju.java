package com.byazt.p538nc;

import android.text.TextUtils;
import android.util.Pair;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.nc.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 3})
public class C9114ju {

    /* JADX INFO: renamed from: a */
    public Map<String, Pair<String, String>> f40408a;

    /* JADX INFO: renamed from: vf */
    public Map<String, Long> f40409vf;

    private C9114ju() {
        m42783a();
    }

    /* JADX INFO: renamed from: vf */
    public static C9114ju m42779vf() {
        return vf.f40414vf;
    }

    /* JADX INFO: renamed from: com.byazt.nc.ju$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9114ju f40414vf = new C9114ju();
    }

    /* JADX INFO: renamed from: a */
    public void m42783a() {
        this.f40408a = new ConcurrentHashMap();
        this.f40409vf = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: vf */
    public long m42793vf(String str) {
        Long l = this.f40409vf.get(str);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    /* JADX INFO: renamed from: a */
    public void m42786a(final String str) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.nc.ju.1
            @Override // java.lang.Runnable
            public void run() {
                C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "updateShowPacingTime ritId = " + str);
                C9111g c9111gM42790i = C9114ju.this.m42790i(str);
                if (c9111gM42790i == null || !c9111gM42790i.mo42748y()) {
                    return;
                }
                Date date = new Date();
                C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "updateShowPacingTime save time = " + C9119w.m42824a(date.getTime()));
                C9114ju.this.m42794vf(str, date.getTime());
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public boolean m42792t(String str) {
        C9111g c9111gM42790i = m42790i(str);
        if (c9111gM42790i != null && c9111gM42790i.mo42748y() && c9111gM42790i.m42760l()) {
            long time = new Date().getTime();
            long jM42762z = c9111gM42790i.m42762z();
            long jM42762z2 = c9111gM42790i.m42762z() + c9111gM42790i.m42759g();
            C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "checkPacing currentTime = " + C9119w.m42824a(time) + " showTime = " + C9119w.m42824a(jM42762z) + " pacingBean.getPacing() = " + c9111gM42790i.m42759g() + " pacingTime = " + C9119w.m42824a(jM42762z2));
            if (time <= jM42762z2) {
                this.f40409vf.put(str, Long.valueOf(time - jM42762z));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42795vf(C9111g c9111g) {
        if (c9111g == null) {
            return false;
        }
        C9111g c9111gM42790i = m42790i(c9111g.m42741a());
        if (c9111gM42790i == null) {
            C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "pacing 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(c9111g.m42758fo())) {
            C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "pacing ruleId 为空 清空本地数据 ");
            m42787dt(c9111g.m42742dt());
            return false;
        }
        if (TextUtils.equals(c9111gM42790i.m42758fo(), c9111g.m42758fo())) {
            C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "pacing ruleId 一致 ruleId = " + c9111gM42790i.m42758fo() + " 无需处理");
            return false;
        }
        C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "pacing ruleId不一致，缓存新规则 old ruleId = " + c9111gM42790i.m42758fo() + "  new ruleId = " + c9111g.m42758fo());
        StringBuilder sb = new StringBuilder("pacing 删除 ritId = ");
        sb.append(c9111g.m42742dt());
        C8651a.m40009vf("TTMediationSDK_IntervalShowControl", sb.toString());
        m42787dt(c9111g.m42742dt());
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m42794vf(String str, long j) {
        C9110fo.m42749vf().m42754vf(str, j);
    }

    /* JADX INFO: renamed from: dt */
    public void m42787dt(String str) {
        C9110fo.m42749vf().m42753vf(str);
    }

    /* JADX INFO: renamed from: a */
    public void m42784a(C9111g c9111g) {
        C9110fo.m42749vf().m42752vf(c9111g);
    }

    /* JADX INFO: renamed from: i */
    public C9111g m42790i(String str) {
        return C9110fo.m42749vf().m42750a(str);
    }

    /* JADX INFO: renamed from: w */
    public Pair<String, String> m42797w(String str) {
        return this.f40408a.get(str);
    }

    /* JADX INFO: renamed from: mj */
    public void m42791mj(final String str) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.nc.ju.2
            @Override // java.lang.Runnable
            public void run() {
                C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "addShowFreqctlCount ritId = " + str);
                C9116mj c9116mjM42788fo = C9114ju.this.m42788fo(str);
                if (c9116mjM42788fo == null || !c9116mjM42788fo.mo42748y()) {
                    return;
                }
                for (C9113i c9113i : c9116mjM42788fo.m42815z()) {
                    if (c9113i.m42772i() < c9113i.m42774vf()) {
                        C9114ju.this.m42781vf(c9116mjM42788fo, c9113i.m42773t(), c9113i.m42772i() + 1);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public boolean m42798y(String str) {
        C9116mj c9116mjM42788fo = m42788fo(str);
        if (c9116mjM42788fo == null || !c9116mjM42788fo.mo42748y()) {
            return true;
        }
        for (C9113i c9113i : c9116mjM42788fo.m42815z()) {
            Date date = new Date();
            C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "checkFreqctl date = " + date.getTime() + " item.getEffectiveTime() = " + c9113i.m42771dt());
            if (date.getTime() <= c9113i.m42771dt()) {
                if (c9113i.m42772i() >= c9113i.m42774vf()) {
                    C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "checkFreqctl 到了上线不可以展示 ruleId = " + c9113i.m42773t() + " count = " + c9113i.m42772i());
                    Map<String, Pair<String, String>> map = this.f40408a;
                    String strM42773t = c9113i.m42773t();
                    StringBuilder sb = new StringBuilder();
                    sb.append(c9113i.m42772i());
                    map.put(str, new Pair<>(strM42773t, sb.toString()));
                    return false;
                }
                C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "checkFreqctl 未到上线可以展示 ruleId = " + c9113i.m42773t() + " count = " + c9113i.m42772i());
            } else {
                m42781vf(c9116mjM42788fo, c9113i.m42773t(), 0);
                m42782vf(c9116mjM42788fo, c9113i.m42773t(), C9119w.m42825vf(c9113i.m42768a()));
                C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "checkFreqctl 有效期外计数需要清0，过期时间需要更新 = " + c9113i.m42773t());
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42796vf(C9116mj c9116mj) {
        if (c9116mj == null) {
            return false;
        }
        C9116mj c9116mjM42788fo = m42788fo(c9116mj.m42741a());
        if (c9116mjM42788fo == null) {
            C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "freqctl 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(c9116mj.m42743i())) {
            C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "freqctl version 为空 清空本地数据 ");
            m42789g(c9116mjM42788fo.m42741a());
            return false;
        }
        if (TextUtils.equals(c9116mjM42788fo.m42743i(), c9116mj.m42743i())) {
            C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "freqctl version 一致 version = " + c9116mjM42788fo.m42743i() + "无需处理");
            return false;
        }
        C8651a.m40009vf("TTMediationSDK_IntervalShowControl", "freqctl version不一致，缓存新规则 old version = " + c9116mjM42788fo.m42743i() + "  new version " + c9116mj.m42743i());
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m42789g(String str) {
        C9120y.m42827vf().m42834vf(str);
    }

    /* JADX INFO: renamed from: a */
    public void m42785a(C9116mj c9116mj) {
        C9120y.m42827vf().m42831vf(c9116mj);
    }

    /* JADX INFO: renamed from: fo */
    public C9116mj m42788fo(String str) {
        return C9120y.m42827vf().m42828a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42781vf(C9116mj c9116mj, String str, int i) {
        C9120y.m42827vf().m42832vf(c9116mj, str, i);
    }

    /* JADX INFO: renamed from: vf */
    private void m42782vf(C9116mj c9116mj, String str, long j) {
        C9120y.m42827vf().m42833vf(c9116mj, str, j);
    }
}
