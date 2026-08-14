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

/* JADX INFO: renamed from: com.byazt.nc.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9121z {

    /* JADX INFO: renamed from: vf */
    public static final String f40441vf = "TTMediationSDK_" + C9121z.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public Map<String, Pair<String, String>> f40442a;

    private C9121z() {
        this.f40442a = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: vf */
    public static C9121z m42840vf() {
        return vf.f40446vf;
    }

    /* JADX INFO: renamed from: com.byazt.nc.z$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9121z f40446vf = new C9121z();
    }

    /* JADX INFO: renamed from: vf */
    public Pair<String, String> m42847vf(String str, String str2) {
        return this.f40442a.get(str + "_" + str2);
    }

    /* JADX INFO: renamed from: a */
    public void m42845a(final String str, final String str2) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.nc.z.1
            @Override // java.lang.Runnable
            public void run() {
                C8651a.m40009vf(C9121z.f40441vf, "adn addShowFreqctlCount ritId = " + str + " adnSlotId = " + str2);
                C9116mj c9116mjM42838dt = C9121z.this.m42838dt(str, str2);
                if (c9116mjM42838dt == null || !c9116mjM42838dt.mo42748y()) {
                    return;
                }
                for (C9113i c9113i : c9116mjM42838dt.m42815z()) {
                    if (c9113i.m42772i() < c9113i.m42774vf()) {
                        C9121z.this.m42841vf(c9116mjM42838dt, c9113i.m42773t(), c9113i.m42772i() + 1);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public boolean m42846t(String str, String str2) {
        C8651a.m40009vf(f40441vf, "adn checkFreqctl ritId = " + str + " adnSlotId = " + str2);
        C9116mj c9116mjM42838dt = m42838dt(str, str2);
        if (c9116mjM42838dt == null || !c9116mjM42838dt.mo42748y()) {
            return true;
        }
        for (C9113i c9113i : c9116mjM42838dt.m42815z()) {
            Date date = new Date();
            String str3 = f40441vf;
            C8651a.m40009vf(str3, "adn checkFreqctl ritId = " + str + " adnSlotId = " + str2 + "  date = " + date.getTime() + " item.getEffectiveTime() = " + c9113i.m42771dt());
            if (date.getTime() <= c9113i.m42771dt()) {
                if (c9113i.m42772i() >= c9113i.m42774vf()) {
                    C8651a.m40009vf(str3, "adn checkFreqctl 到了上线不可以展示 ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + c9113i.m42773t() + " count = " + c9113i.m42772i());
                    Map<String, Pair<String, String>> map = this.f40442a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("_");
                    sb.append(str2);
                    String string = sb.toString();
                    String strM42773t = c9113i.m42773t();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(c9113i.m42772i());
                    map.put(string, new Pair<>(strM42773t, sb2.toString()));
                    return false;
                }
                C8651a.m40009vf(str3, "adn checkFreqctl 未到上线可以展示 ritId = " + str + " adnSlotId = " + str2 + " ruleId = " + c9113i.m42773t() + " count = " + c9113i.m42772i());
            } else {
                m42841vf(c9116mjM42838dt, c9113i.m42773t(), 0);
                m42842vf(c9116mjM42838dt, c9113i.m42773t(), C9119w.m42825vf(c9113i.m42768a()));
                C8651a.m40009vf(str3, "adn checkFreqctl 有效期外计数需要清0，过期时间需要更新 = " + c9113i.m42773t());
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42848vf(C9116mj c9116mj) {
        if (c9116mj == null) {
            return false;
        }
        C9116mj c9116mjM42838dt = m42838dt(c9116mj.m42741a(), c9116mj.m42745t());
        if (c9116mjM42838dt == null) {
            C8651a.m40009vf(f40441vf, "adn freqctl 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(c9116mj.m42747w())) {
            C8651a.m40009vf(f40441vf, "adn freqctl version 为空 清空本地数据 ");
            delete(c9116mjM42838dt.m42741a(), c9116mjM42838dt.m42745t());
            return false;
        }
        if (TextUtils.equals(c9116mjM42838dt.m42747w(), c9116mj.m42747w())) {
            C8651a.m40009vf(f40441vf, "adn freqctl version 一致 version = " + c9116mjM42838dt.m42747w() + " 无需处理");
            return false;
        }
        C8651a.m40009vf(f40441vf, "adn freqctl version不一致，缓存新规则 old version = " + c9116mjM42838dt.m42747w() + "  new version " + c9116mj.m42747w());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m42844a(C9116mj c9116mj) {
        C9114ju.m42779vf().m42785a(c9116mj);
    }

    public void delete(String str, String str2) {
        C9120y.m42827vf().m42835vf(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public C9116mj m42838dt(String str, String str2) {
        return C9120y.m42827vf().m42829a(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42841vf(C9116mj c9116mj, String str, int i) {
        C9120y.m42827vf().m42832vf(c9116mj, str, i);
    }

    /* JADX INFO: renamed from: vf */
    private void m42842vf(C9116mj c9116mj, String str, long j) {
        C9120y.m42827vf().m42833vf(c9116mj, str, j);
    }
}
