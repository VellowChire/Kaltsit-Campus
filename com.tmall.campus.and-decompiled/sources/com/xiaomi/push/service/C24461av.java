package com.xiaomi.push.service;

import android.text.TextUtils;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.ali.user.mobile.rpc.ApiConstants;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24321gc;
import com.xiaomi.push.C24230cp;
import com.xiaomi.push.C24234ct;
import com.xiaomi.push.C24244dc;
import com.xiaomi.push.C24292fa;
import com.xiaomi.push.C24304fm;
import com.xiaomi.push.C24317fz;
import com.xiaomi.push.C24319ga;
import com.xiaomi.push.C24320gb;
import com.xiaomi.push.C24335gq;
import com.xiaomi.push.C24344gz;
import com.xiaomi.push.EnumC24287ew;
import com.xiaomi.push.du$b;
import com.xiaomi.push.du$d;
import com.xiaomi.push.du$g;
import com.xiaomi.push.du$h;
import com.xiaomi.push.du$i;
import com.xiaomi.push.du$j;
import com.xiaomi.push.du$k;
import com.xiaomi.push.service.C24462aw;
import java.util.Date;

/* JADX INFO: renamed from: com.xiaomi.push.service.av */
/* JADX INFO: loaded from: classes8.dex */
public class C24461av {

    /* JADX INFO: renamed from: a */
    public XMPushService f77940a;

    public C24461av(XMPushService xMPushService) {
        this.f77940a = xMPushService;
    }

    /* JADX INFO: renamed from: a */
    public void m86118a(C24292fa c24292fa) {
        if (5 != c24292fa.m84820a()) {
            m86123c(c24292fa);
        }
        try {
            m86121b(c24292fa);
        } catch (Exception e) {
            AbstractC24090b.m83712a("handle Blob chid = " + c24292fa.m84820a() + " cmd = " + c24292fa.m84821a() + " packetid = " + c24292fa.m84839e() + " failure ", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m86119a(C24317fz c24317fz) {
        String strM84957c = c24317fz.m84957c();
        if (TextUtils.isEmpty(strM84957c)) {
            return;
        }
        String[] strArrSplit = strM84957c.split(";");
        C24230cp c24230cpM84352a = C24234ct.m84345a().m84352a(C24304fm.m84916a(), false);
        if (c24230cpM84352a == null || strArrSplit.length <= 0) {
            return;
        }
        c24230cpM84352a.m84324a(strArrSplit);
        this.f77940a.m85904a(20, (Exception) null);
        this.f77940a.m85917a(true);
    }

    /* JADX INFO: renamed from: a */
    public void m86120a(AbstractC24321gc abstractC24321gc) {
        if (!"5".equals(abstractC24321gc.m85014k())) {
            m86122b(abstractC24321gc);
        }
        String strM85014k = abstractC24321gc.m85014k();
        if (TextUtils.isEmpty(strM85014k)) {
            strM85014k = "1";
            abstractC24321gc.m85017l("1");
        }
        if (strM85014k.equals("0")) {
            AbstractC24090b.m83710a("Received wrong packet with chid = 0 : " + abstractC24321gc.mo84978a());
        }
        if (abstractC24321gc instanceof C24319ga) {
            C24317fz c24317fzM85005a = abstractC24321gc.m85005a("kick");
            if (c24317fzM85005a != null) {
                String strM85016l = abstractC24321gc.m85016l();
                String strM84954a = c24317fzM85005a.m84954a("type");
                String strM84954a2 = c24317fzM85005a.m84954a("reason");
                AbstractC24090b.m83710a("kicked by server, chid=" + strM85014k + " res=" + C24462aw.b.m86142a(strM85016l) + " type=" + strM84954a + " reason=" + strM84954a2);
                if (!"wait".equals(strM84954a)) {
                    this.f77940a.m85915a(strM85014k, strM85016l, 3, strM84954a2, strM84954a);
                    C24462aw.m86124a().m86137a(strM85014k, strM85016l);
                    return;
                }
                C24462aw.b bVarM86126a = C24462aw.m86124a().m86126a(strM85014k, strM85016l);
                if (bVarM86126a != null) {
                    this.f77940a.m85913a(bVarM86126a);
                    bVarM86126a.m86151a(C24462aw.c.unbind, 3, 0, strM84954a2, strM84954a);
                    return;
                }
                return;
            }
        } else if (abstractC24321gc instanceof C24320gb) {
            C24320gb c24320gb = (C24320gb) abstractC24321gc;
            if ("redir".equals(c24320gb.m84986b())) {
                C24317fz c24317fzM85005a2 = c24320gb.m85005a("hosts");
                if (c24317fzM85005a2 != null) {
                    m86119a(c24317fzM85005a2);
                    return;
                }
                return;
            }
        }
        this.f77940a.m85925b().m86232a(this.f77940a, strM85014k, abstractC24321gc);
    }

    /* JADX INFO: renamed from: b */
    public void m86121b(C24292fa c24292fa) {
        StringBuilder sb;
        String strM84612a;
        String string;
        C24462aw.c cVar;
        int i;
        String strM84821a = c24292fa.m84821a();
        if (c24292fa.m84820a() != 0) {
            String string2 = Integer.toString(c24292fa.m84820a());
            if (!"SECMSG".equals(c24292fa.m84821a())) {
                if (!"BIND".equals(strM84821a)) {
                    if ("KICK".equals(strM84821a)) {
                        du$g du_gM84599a = du$g.m84599a(c24292fa.m84831a());
                        String strM84841g = c24292fa.m84841g();
                        String strM84601a = du_gM84599a.m84601a();
                        String strM84604b = du_gM84599a.m84604b();
                        AbstractC24090b.m83710a("kicked by server, chid=" + string2 + " res= " + C24462aw.b.m86142a(strM84841g) + " type=" + strM84601a + " reason=" + strM84604b);
                        if (!"wait".equals(strM84601a)) {
                            this.f77940a.m85915a(string2, strM84841g, 3, strM84604b, strM84601a);
                            C24462aw.m86124a().m86137a(string2, strM84841g);
                            return;
                        }
                        C24462aw.b bVarM86126a = C24462aw.m86124a().m86126a(string2, strM84841g);
                        if (bVarM86126a != null) {
                            this.f77940a.m85913a(bVarM86126a);
                            bVarM86126a.m86151a(C24462aw.c.unbind, 3, 0, strM84604b, strM84601a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                du$d du_dM84546a = du$d.m84546a(c24292fa.m84831a());
                String strM84841g2 = c24292fa.m84841g();
                C24462aw.b bVarM86126a2 = C24462aw.m86124a().m86126a(string2, strM84841g2);
                if (bVarM86126a2 == null) {
                    return;
                }
                if (du_dM84546a.m84550a()) {
                    AbstractC24090b.m83710a("SMACK: channel bind succeeded, chid=" + c24292fa.m84820a());
                    bVarM86126a2.m86151a(C24462aw.c.binded, 1, 0, (String) null, (String) null);
                    return;
                }
                String strM84549a = du_dM84546a.m84549a();
                if ("auth".equals(strM84549a)) {
                    if ("invalid-sig".equals(du_dM84546a.m84552b())) {
                        AbstractC24090b.m83710a("SMACK: bind error invalid-sig token = " + bVarM86126a2.f77959c + " sec = " + bVarM86126a2.f77964h);
                        C24344gz.m85103a(0, EnumC24287ew.BIND_INVALID_SIG.m84774a(), 1, null, 0);
                    }
                    cVar = C24462aw.c.unbind;
                    i = 5;
                } else {
                    if (!EventBusEnum.ResultType.RESULT_CANCEL.equals(strM84549a)) {
                        if ("wait".equals(strM84549a)) {
                            this.f77940a.m85913a(bVarM86126a2);
                            bVarM86126a2.m86151a(C24462aw.c.unbind, 1, 7, du_dM84546a.m84552b(), strM84549a);
                        }
                        string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + du_dM84546a.m84552b();
                        AbstractC24090b.m83710a(string);
                    }
                    cVar = C24462aw.c.unbind;
                    i = 7;
                }
                bVarM86126a2.m86151a(cVar, 1, i, du_dM84546a.m84552b(), strM84549a);
                C24462aw.m86124a().m86137a(string2, strM84841g2);
                string = "SMACK: channel bind failed, chid=" + string2 + " reason=" + du_dM84546a.m84552b();
                AbstractC24090b.m83710a(string);
            }
            if (!c24292fa.m84830a()) {
                this.f77940a.m85925b().m86231a(this.f77940a, string2, c24292fa);
                return;
            }
            sb = new StringBuilder();
            sb.append("Recv SECMSG errCode = ");
            sb.append(c24292fa.m84833b());
            sb.append(" errStr = ");
            strM84612a = c24292fa.m84837c();
        } else {
            if ("PING".equals(strM84821a)) {
                byte[] bArrM84831a = c24292fa.m84831a();
                if (bArrM84831a != null && bArrM84831a.length > 0) {
                    du$j du_jM84620a = du$j.m84620a(bArrM84831a);
                    if (du_jM84620a.m84626b()) {
                        C24478bl.m86182a().m86189a(du_jM84620a.m84622a());
                    }
                }
                if (!"com.xiaomi.xmsf".equals(this.f77940a.getPackageName())) {
                    this.f77940a.m85902a();
                }
                if ("1".equals(c24292fa.m84839e())) {
                    AbstractC24090b.m83710a("received a server ping");
                } else {
                    C24344gz.m85109b();
                }
                this.f77940a.m85927b();
                return;
            }
            if ("SYNC".equals(strM84821a)) {
                if ("CONF".equals(c24292fa.m84834b())) {
                    C24478bl.m86182a().m86189a(du$b.m84515a(c24292fa.m84831a()));
                    return;
                }
                if (TextUtils.equals("U", c24292fa.m84834b())) {
                    du$k du_kM84627a = du$k.m84627a(c24292fa.m84831a());
                    C24244dc.m84411a(this.f77940a).m84417a(du_kM84627a.m84633a(), du_kM84627a.m84638b(), new Date(du_kM84627a.m84628a()), new Date(du_kM84627a.m84635b()), du_kM84627a.m84640c() * 1024, du_kM84627a.m84643e());
                    C24292fa c24292fa2 = new C24292fa();
                    c24292fa2.m84824a(0);
                    c24292fa2.m84827a(c24292fa.m84821a(), "UCA");
                    c24292fa2.m84826a(c24292fa.m84839e());
                    XMPushService xMPushService = this.f77940a;
                    xMPushService.m85909a(new C24476bj(xMPushService, c24292fa2));
                    return;
                }
                if (!TextUtils.equals("P", c24292fa.m84834b())) {
                    return;
                }
                du$i du_iM84616a = du$i.m84616a(c24292fa.m84831a());
                C24292fa c24292fa3 = new C24292fa();
                c24292fa3.m84824a(0);
                c24292fa3.m84827a(c24292fa.m84821a(), "PCA");
                c24292fa3.m84826a(c24292fa.m84839e());
                du$i du_i = new du$i();
                if (du_iM84616a.m84619a()) {
                    du_i.m84618a(du_iM84616a.m84617a());
                }
                c24292fa3.m84829a(du_i.m84675a(), (String) null);
                XMPushService xMPushService2 = this.f77940a;
                xMPushService2.m85909a(new C24476bj(xMPushService2, c24292fa3));
                sb = new StringBuilder();
                sb.append("ACK msgP: id = ");
                strM84612a = c24292fa.m84839e();
            } else {
                if (!ApiConstants.ResultActionType.NOTIFY.equals(c24292fa.m84821a())) {
                    return;
                }
                du$h du_hM84609a = du$h.m84609a(c24292fa.m84831a());
                sb = new StringBuilder();
                sb.append("notify by server err = ");
                sb.append(du_hM84609a.m84615c());
                sb.append(" desc = ");
                strM84612a = du_hM84609a.m84612a();
            }
        }
        sb.append(strM84612a);
        string = sb.toString();
        AbstractC24090b.m83710a(string);
    }

    /* JADX INFO: renamed from: b */
    public final void m86122b(AbstractC24321gc abstractC24321gc) {
        C24462aw.b bVarM86126a;
        String strM85016l = abstractC24321gc.m85016l();
        String strM85014k = abstractC24321gc.m85014k();
        if (TextUtils.isEmpty(strM85016l) || TextUtils.isEmpty(strM85014k) || (bVarM86126a = C24462aw.m86124a().m86126a(strM85014k, strM85016l)) == null) {
            return;
        }
        C24335gq.m85066a(this.f77940a, bVarM86126a.f77953a, C24335gq.m85058a(abstractC24321gc.mo84978a()), true, true, System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: c */
    public final void m86123c(C24292fa c24292fa) {
        C24462aw.b bVarM86126a;
        String strM84841g = c24292fa.m84841g();
        String string = Integer.toString(c24292fa.m84820a());
        if (TextUtils.isEmpty(strM84841g) || TextUtils.isEmpty(string) || (bVarM86126a = C24462aw.m86124a().m86126a(string, strM84841g)) == null) {
            return;
        }
        C24335gq.m85066a(this.f77940a, bVarM86126a.f77953a, c24292fa.mo84836c(), true, true, System.currentTimeMillis());
    }
}
