package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.anythink.core.common.p157m.C4902f;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.kuaishou.weapon.p887p0.C13014y;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cu */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC12971cu implements Runnable {

    /* JADX INFO: renamed from: a */
    private Context f54442a;

    public RunnableC12971cu(Context context) {
        this.f54442a = context;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            String str = C12969cs.f54424a + C12969cs.f54427d;
            String strM58450a = C12970ct.m58450a(this.f54442a);
            if (!TextUtils.isEmpty(strM58450a)) {
                str = str + "?" + strM58450a;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectM58454b = C12970ct.m58454b(this.f54442a);
            if (jSONObjectM58454b != null) {
                jSONObject.put("data", new C12935bl(this.f54442a).m58325c(jSONObjectM58454b.toString()));
            }
            C13001l c13001lM58629a = C13001l.m58629a(this.f54442a);
            C13002m c13002m = new C13002m(str, jSONObject);
            c13002m.m58641a(WeaponHI.cookieData);
            c13002m.m58643b(WeaponHI.encryENV);
            c13001lM58629a.m58639b(c13002m, new InterfaceC12998j() { // from class: com.kuaishou.weapon.p0.cu.1
                @Override // com.kuaishou.weapon.p887p0.InterfaceC12998j
                /* JADX INFO: renamed from: b */
                public void mo58389b(String str2) {
                }

                @Override // com.kuaishou.weapon.p887p0.InterfaceC12998j
                /* JADX INFO: renamed from: a */
                public void mo58388a(String str2) {
                    try {
                        RunnableC12971cu.this.m58458a(str2);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m58458a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result", 0) == 1) {
                String strM58322a = new C12935bl(this.f54442a).m58322a(jSONObject.getString("antispamPluginRsp"));
                if (TextUtils.isEmpty(strM58322a)) {
                    return;
                }
                C13014y c13014yM58457b = m58457b(strM58322a);
                if (c13014yM58457b != null) {
                    C12981dd.m58492a(this.f54442a).m58497a(str, c13014yM58457b);
                } else {
                    C12981dd.m58492a(this.f54442a).m58499b(System.currentTimeMillis());
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX INFO: renamed from: b */
    private C13014y m58457b(String str) {
        String str2;
        String str3;
        JSONObject jSONObject;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject2;
        try {
            C13014y c13014y = new C13014y();
            JSONObject jSONObject3 = new JSONObject(str);
            c13014y.m58778e(jSONObject3.optInt("status", 1));
            if (c13014y.m58811z() != 1) {
                return null;
            }
            c13014y.m58781f(jSONObject3.optInt("bwc", 0));
            c13014y.m58784g(jSONObject3.optInt("blpc", 1));
            c13014y.m58787h(jSONObject3.optInt("scc", 0));
            c13014y.m58792j(jSONObject3.optString("dpver"));
            c13014y.m58794k(jSONObject3.optString("bver"));
            c13014y.m58775d(jSONObject3.optInt("dpd", 12));
            c13014y.m58769b(jSONObject3.optInt("aar", 30));
            c13014y.m58779e(jSONObject3.optString("dir"));
            c13014y.m58782f(jSONObject3.optString("is"));
            c13014y.m58758a(jSONObject3.optInt("ii"));
            c13014y.m58772c(jSONObject3.optInt("act", 0));
            try {
                c13014y.m58788h(jSONObject3.optString("aver"));
                jSONObject2 = jSONObject3.getJSONObject("a");
            } catch (Exception unused) {
            }
            if (jSONObject2 != null) {
                C13014y.a aVar = new C13014y.a();
                str2 = "btm";
                str3 = "ic";
                try {
                    aVar.m58817c(jSONObject2.optInt("as", 0));
                    aVar.m58819d(jSONObject2.optInt("ac", 3));
                    aVar.m58821e(jSONObject2.optInt("ai", 8));
                    aVar.m58815b(jSONObject2.optInt("ab", 0));
                    aVar.m58813a(jSONObject2.optInt("am", 0));
                    c13014y.m58759a(aVar);
                } catch (Exception unused2) {
                }
            } else {
                str2 = "btm";
                str3 = "ic";
            }
            try {
                c13014y.m58770b(jSONObject3.optString("acver"));
                JSONObject jSONObject4 = jSONObject3.getJSONObject("ac");
                if (jSONObject4 != null) {
                    C13014y.b bVar = new C13014y.b();
                    bVar.m58823a(jSONObject4.optInt("acs", 1));
                    bVar.m58825b(jSONObject4.optInt("acc", 3));
                    bVar.m58827c(jSONObject4.optInt("aci", 8));
                    c13014y.m58760a(bVar);
                }
            } catch (Exception unused3) {
            }
            try {
                c13014y.m58767a(jSONObject3.optString("rver"));
                C13014y.g gVar = new C13014y.g();
                JSONObject jSONObject5 = jSONObject3.getJSONObject(C13009t.f54750k);
                if (jSONObject5 != null) {
                    gVar.m58952b(jSONObject5.optInt("rs", 1));
                    gVar.m58954c(jSONObject5.optInt("rc", 6));
                    gVar.m58956d(jSONObject5.optInt("ri", 4));
                    gVar.m58958e(jSONObject5.optInt("ro", 5));
                    gVar.m58949a(jSONObject5.optInt("rb", 0));
                    JSONObject jSONObject6 = jSONObject5.getJSONObject("rcl");
                    C13014y.g.a aVar2 = new C13014y.g.a();
                    aVar2.m58983l(jSONObject6.optInt("da", 1));
                    aVar2.m58963b(jSONObject6.optInt(AtomString.ATOM_EXT_em, 1));
                    aVar2.m58985m(jSONObject6.optInt(AppIconSetting.LARGE_ICON_URL, 1));
                    aVar2.m58971f(jSONObject6.optInt("rcd", 1));
                    aVar2.m58973g(jSONObject6.optInt("dv", 1));
                    aVar2.m58975h(jSONObject6.optInt("re", 1));
                    aVar2.m58965c(jSONObject6.optInt("fr", 1));
                    aVar2.m58961a(jSONObject6.optInt("hk", 0));
                    aVar2.m58981k(jSONObject6.optInt("vp", 0));
                    aVar2.m58977i(jSONObject6.optInt("mc", 0));
                    aVar2.m58969e(jSONObject6.optInt("sc", 1));
                    aVar2.m58967d(jSONObject6.optInt("ud", 1));
                    aVar2.m58979j(jSONObject6.optInt("xp", 1));
                    aVar2.m58987n(jSONObject6.optInt("vl", 0));
                    gVar.m58950a(aVar2);
                    c13014y.m58765a(gVar);
                }
            } catch (Exception unused4) {
            }
            try {
                C13014y.c cVar = new C13014y.c();
                JSONObject jSONObject7 = jSONObject3.getJSONObject("b");
                cVar.m58833b(jSONObject7.optInt("bc", 2));
                cVar.m58835c(jSONObject7.optInt(NotificationStyle.BANNER_IMAGE_URL, 12));
                cVar.m58829a(jSONObject7.optInt("bs", 1));
                try {
                    JSONObject jSONObject8 = jSONObject7.getJSONObject("pry");
                    C13014y.c.b bVar2 = new C13014y.c.b();
                    jSONObject = jSONObject3;
                    try {
                        bVar2.m58883e(jSONObject8.optInt("gifa", 1));
                        bVar2.m58881d(jSONObject8.optInt("gnci", 1));
                        bVar2.m58885f(jSONObject8.optInt("gsl", 1));
                        bVar2.m58879c(jSONObject8.optInt("gso", 1));
                        bVar2.m58875a(jSONObject8.optInt("gno", 1));
                        bVar2.m58877b(jSONObject8.optInt("gnon", 1));
                        bVar2.m58887g(jSONObject8.optInt("rl", 1));
                        bVar2.m58891i(jSONObject8.optInt("grs", 1));
                        bVar2.m58889h(jSONObject8.optInt("grt", 1));
                        cVar.m58831a(bVar2);
                    } catch (Exception unused5) {
                    }
                } catch (Exception unused6) {
                    jSONObject = jSONObject3;
                }
                try {
                    JSONObject jSONObject9 = jSONObject7.getJSONObject("bcl");
                    C13014y.c.a aVar3 = new C13014y.c.a();
                    aVar3.m58839a(jSONObject9.optInt("a", 1));
                    aVar3.m58855i(jSONObject9.optInt(C13009t.f54750k, 1));
                    aVar3.m58841b(jSONObject9.optInt("c", 1));
                    aVar3.m58857j(jSONObject9.optInt("s", 1));
                    aVar3.m58845d(jSONObject9.optInt("d", 1));
                    aVar3.m58859k(jSONObject9.optInt(C13009t.f54748i, 1));
                    aVar3.m58863m(jSONObject9.optInt("w", 0));
                    aVar3.m58849f(jSONObject9.optInt("n", 0));
                    aVar3.m58869p(jSONObject9.optInt("ie", 1));
                    aVar3.m58847e(jSONObject9.optInt("is", 0));
                    str6 = str3;
                    try {
                        aVar3.m58865n(jSONObject9.optInt(str6, 1));
                        str5 = str2;
                        try {
                            aVar3.m58867o(jSONObject9.optInt(str5, 1));
                            aVar3.m58861l(jSONObject9.optInt("mc", 1));
                            aVar3.m58871q(jSONObject9.optInt("rp", 1));
                            aVar3.m58851g(jSONObject9.optInt("tc", 1));
                            aVar3.m58843c(jSONObject9.optInt("il", 1));
                            str4 = "p";
                            try {
                                aVar3.m58853h(jSONObject9.optInt(str4, 1));
                                aVar3.m58873r(jSONObject9.optInt("l", 1));
                                cVar.m58830a(aVar3);
                                c13014y.m58761a(cVar);
                            } catch (Exception unused7) {
                            }
                        } catch (Exception unused8) {
                            str4 = "p";
                        }
                    } catch (Exception unused9) {
                        str4 = "p";
                        str5 = str2;
                    }
                } catch (Exception unused10) {
                    str4 = "p";
                    str5 = str2;
                    str6 = str3;
                }
            } catch (Exception unused11) {
                jSONObject = jSONObject3;
            }
            JSONObject jSONObject10 = jSONObject;
            try {
                c13014y.m58785g(jSONObject10.optString("cver"));
                C13014y.d dVar = new C13014y.d();
                JSONObject jSONObject11 = jSONObject10.getJSONObject("c");
                dVar.m58896b(jSONObject11.optInt("cc", 2));
                dVar.m58898c(jSONObject11.optInt("ci", 12));
                dVar.m58893a(jSONObject11.optInt("cs", 1));
                dVar.m58900d(jSONObject11.optInt("cb", 0));
                JSONObject jSONObject12 = jSONObject11.getJSONObject("ccl");
                C13014y.d.a aVar4 = new C13014y.d.a();
                aVar4.m58903a(jSONObject12.optInt("d", 1));
                aVar4.m58905b(jSONObject12.optInt("mc", 1));
                aVar4.m58907c(jSONObject12.optInt("w", 0));
                aVar4.m58909d(jSONObject12.optInt("is", 1));
                aVar4.m58911e(jSONObject12.optInt(str6, 1));
                aVar4.m58913f(jSONObject12.optInt(str5, 1));
                aVar4.m58915g(jSONObject12.optInt("ie", 1));
                aVar4.m58917h(jSONObject12.optInt("n", 0));
                dVar.m58894a(aVar4);
                c13014y.m58762a(dVar);
            } catch (Exception unused12) {
            }
            try {
                c13014y.m58790i(jSONObject10.optString("pgver"));
                JSONObject jSONObjectOptJSONObject = jSONObject10.optJSONObject(str4);
                if (jSONObjectOptJSONObject != null) {
                    C13014y.f fVar = new C13014y.f();
                    fVar.m58931a(jSONObjectOptJSONObject.optInt(C4902f.f15209bf, 1));
                    fVar.m58934b(jSONObjectOptJSONObject.optInt(C13009t.f54763x, 2));
                    fVar.m58936c(jSONObjectOptJSONObject.optInt("pi", 12));
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("pcl");
                    if (jSONObjectOptJSONObject2 != null) {
                        C13014y.f.a aVar5 = new C13014y.f.a();
                        aVar5.m58945d(jSONObjectOptJSONObject2.optInt(C3719b.f5133m, 1));
                        aVar5.m58943c(jSONObjectOptJSONObject2.optInt("gc", 1));
                        aVar5.m58941b(jSONObjectOptJSONObject2.optInt("pke", 1));
                        aVar5.m58947e(jSONObjectOptJSONObject2.optInt("pds", 1));
                        aVar5.m58939a(jSONObjectOptJSONObject2.optInt("pam", 1));
                        fVar.m58932a(aVar5);
                    }
                    c13014y.m58764a(fVar);
                }
            } catch (Exception unused13) {
            }
            try {
                c13014y.m58798m(jSONObject10.optString("socver"));
                JSONObject jSONObjectOptJSONObject3 = jSONObject10.optJSONObject("soc");
                if (jSONObjectOptJSONObject3 != null) {
                    C13014y.h hVar = new C13014y.h();
                    hVar.m58993c(jSONObjectOptJSONObject3.optInt("socs", 0));
                    hVar.m58995d(jSONObjectOptJSONObject3.optInt("socc", 2));
                    hVar.m58991b(jSONObjectOptJSONObject3.optInt("soci", 12));
                    hVar.m58989a(jSONObjectOptJSONObject3.optInt("snack", 0));
                    c13014y.m58766a(hVar);
                }
            } catch (Exception unused14) {
            }
            try {
                c13014y.m58776d(jSONObject10.optString("hver"));
                JSONObject jSONObjectOptJSONObject4 = jSONObject10.optJSONObject(IAdInterListener.AdReqParam.HEIGHT);
                if (jSONObjectOptJSONObject4 != null) {
                    C13014y.e eVar = new C13014y.e();
                    eVar.m58922b(jSONObjectOptJSONObject4.optInt("hs", 1));
                    eVar.m58924c(jSONObjectOptJSONObject4.optInt("hc", 2));
                    eVar.m58919a(jSONObjectOptJSONObject4.optInt("hi", 12));
                    eVar.m58926d(jSONObjectOptJSONObject4.optInt("hsdc", 1));
                    eVar.m58928e(jSONObjectOptJSONObject4.optInt("hlbr", 1));
                    eVar.m58920a(jSONObjectOptJSONObject4.optString("pr"));
                    c13014y.m58763a(eVar);
                }
            } catch (Exception unused15) {
            }
            return c13014y;
        } catch (Exception unused16) {
            return null;
        }
    }
}
