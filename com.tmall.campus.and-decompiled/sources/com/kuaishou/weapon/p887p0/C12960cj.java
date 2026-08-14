package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import androidx.room.RoomMasterTable;
import com.anythink.core.common.inner.p124b.C4691b;
import com.kuaishou.weapon.p887p0.jni.C12999A;
import com.kuaishou.weapon.p887p0.jni.Engine;
import com.kwad.sdk.p1147e.C15333b;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cj */
/* JADX INFO: loaded from: classes5.dex */
public class C12960cj {

    /* JADX INFO: renamed from: a */
    private Context f54389a;

    /* JADX INFO: renamed from: b */
    private int f54390b;

    /* JADX INFO: renamed from: c */
    private int f54391c;

    public C12960cj(Context context, int i, int i2) {
        this.f54389a = context;
        this.f54390b = i;
        this.f54391c = i2;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58397a() {
        String str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            C12996h c12996hM58591a = C12996h.m58591a(this.f54389a, "re_po_rt");
            boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
            boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            C12906aj c12906aj = new C12906aj(this.f54389a);
            jSONObject.put("0", c12906aj.m58081d());
            jSONObject.put("1", c12906aj.m58078a());
            jSONObject.put("2", c12906aj.m58080c());
            jSONObject.put("3", c12906aj.m58083f());
            jSONObject.put(AgooConstants.REPORT_NOT_ENCRYPT, c12906aj.m58082e());
            jSONObject.put("35", C12898ab.m58048b() ? 1 : 0);
            jSONObject.put("36", C12898ab.m58047a(this.f54389a) ? 1 : 0);
            Object objM58075a = C12905ai.m58075a(this.f54389a);
            if (objM58075a != null) {
                jSONObject.put("4", objM58075a);
            }
            C13015z c13015z = new C13015z();
            JSONArray jSONArrayM58997a = c13015z.m58997a(this.f54389a);
            jSONObject.put("49", jSONArrayM58997a);
            jSONObject.put("146", c13015z.m59001e());
            jSONObject.put("154", c13015z.m58996a());
            jSONObject.put("168", C12985dh.m58525b(jSONArrayM58997a));
            jSONObject.put("169", C12985dh.m58522a(jSONArrayM58997a));
            jSONObject.put("185", c13015z.m59000d());
            jSONObject.put("191", c13015z.m58999c());
            if (c13015z.m58998b() != null) {
                jSONObject.put("161", c13015z.m58998b());
            }
            jSONObject.put(AgooConstants.REPORT_ENCRYPT_FAIL, C12898ab.m58046a());
            C12899ac c12899ac = new C12899ac();
            jSONObject.put("7", c12899ac.m58051a() ? 1 : 0);
            boolean zM58052a = c12899ac.m58052a(this.f54389a);
            jSONObject.put("8", zM58052a ? 1 : 0);
            if (zM58052a) {
                jSONObject.put("61", c12899ac.m58053b(this.f54389a));
            }
            jSONObject.put("181", c12899ac.m58057f(this.f54389a) ? 1 : 0);
            jSONObject.put("9", c12899ac.m58055d(this.f54389a));
            jSONObject.put("10", c12899ac.m58056e(this.f54389a));
            jSONObject.put(AgooConstants.ACK_BODY_NULL, c12899ac.m58054c(this.f54389a));
            C12901ae c12901ae = new C12901ae();
            jSONObject.put("26", c12901ae.m58062a("cpuinfo") ? 1 : 0);
            jSONObject.put("27", c12901ae.m58062a("meminfo") ? 1 : 0);
            jSONObject.put("28", c12901ae.m58065b("/proc/cpuinfo") ? 1 : 0);
            jSONObject.put("29", c12901ae.m58065b("/proc/meminfo") ? 1 : 0);
            jSONObject.put("96", c12901ae.m58061a());
            jSONObject.put("134", c12901ae.m58064b());
            C12910an c12910an = new C12910an();
            Set<String> setM58128b = c12910an.m58128b();
            Set<String> setM58130c = c12910an.m58130c();
            if (setM58130c != null) {
                str = "45";
                jSONObject.put("30", 1);
                jSONObject.put("32", new JSONArray((Collection<?>) setM58130c));
            } else {
                str = "45";
                jSONObject.put("30", 0);
            }
            if (setM58128b != null) {
                jSONObject.put("31", 1);
                jSONObject.put("33", new JSONArray((Collection<?>) setM58128b));
            } else {
                jSONObject.put("31", 0);
            }
            Object objM58125a = c12910an.m58125a();
            if (objM58125a != null) {
                jSONObject.put("34", objM58125a);
                if (setM58128b != null || setM58130c != null) {
                    HashSet hashSet = new HashSet();
                    if (setM58128b != null) {
                        hashSet.add(setM58128b);
                    }
                    if (setM58130c != null) {
                        hashSet.add(setM58130c);
                    }
                    jSONObject.put(AgooConstants.ACK_FLAG_NULL, c12910an.m58124a(this.f54389a, 13, hashSet));
                    jSONObject.put(AgooConstants.ACK_PACK_NOBIND, c12910an.m58124a(this.f54389a, 14, hashSet));
                    jSONObject.put(AgooConstants.ACK_PACK_ERROR, c12910an.m58124a(this.f54389a, 15, hashSet));
                    jSONObject.put("16", c12910an.m58124a(this.f54389a, 16, hashSet));
                    jSONObject.put("17", c12910an.m58124a(this.f54389a, 17, hashSet));
                    jSONObject.put("18", c12910an.m58124a(this.f54389a, 18, hashSet));
                    jSONObject.put("19", c12910an.m58124a(this.f54389a, 19, hashSet));
                    jSONObject.put("20", c12910an.m58124a(this.f54389a, 20, hashSet));
                    jSONObject.put(AgooConstants.REPORT_MESSAGE_NULL, c12910an.m58124a(this.f54389a, 21, hashSet));
                    jSONObject.put("130", c12910an.m58129b(hashSet));
                }
            }
            C12911ao c12911ao = new C12911ao();
            jSONObject.put("65", c12911ao.m58139d() ? 1 : 0);
            boolean zM58137b = c12911ao.m58137b();
            jSONObject.put("66", zM58137b ? 1 : 0);
            if (zM58137b) {
                jSONObject.put("67", c12911ao.m58136a() ? 1 : 0);
            }
            jSONObject.put("68", c12911ao.m58141f() ? 1 : 0);
            jSONObject.put("69", c12911ao.m58140e());
            jSONObject.put("101", c12911ao.m58138c() ? 1 : 0);
            jSONObject.put("102", c12911ao.m58142g() ? 1 : 0);
            jSONObject.put("99", new C12902af().m58066a());
            jSONObject.put("103", new C12900ad().m58060a() ? 1 : 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("03007", C12943bt.m58351a(this.f54389a));
            jSONObject2.put("03014", C12929bf.m58231g(this.f54389a));
            jSONObject2.put("03020", C12943bt.m58352b(this.f54389a));
            jSONObject2.put("03030", C12928be.m58200d(this.f54389a));
            jSONObject.put("51", jSONObject2);
            C12910an c12910an2 = new C12910an();
            jSONObject.put(BiddingConst.ADN_ID.VIVO, c12910an2.m58131d());
            jSONObject.put("155", c12910an2.m58132e());
            jSONObject.put("170", c12910an2.m58134g());
            jSONObject.put("190", c12910an2.m58133f());
            C12904ah c12904ah = new C12904ah();
            jSONObject.put("131", c12904ah.m58073a());
            jSONObject.put("145", c12904ah.m58074a(this.f54389a));
            jSONObject.put("132", C12986di.m58526a());
            jSONObject.put("133", new C12906aj(this.f54389a).m58084g());
            if (c12996hM58591a.m58601b(C12981dd.f54552an, 1) == 1) {
                jSONObject.put("139", C12987dj.m58535c(this.f54389a));
                jSONObject.put("140", C12987dj.m58536d(this.f54389a));
                jSONObject.put("147", C12987dj.m58528a());
                jSONObject.put("148", C12984dg.m58517b());
                jSONObject.put("149", C12984dg.m58519c());
                jSONObject.put("151", C12986di.m58527b());
            }
            if (c12996hM58591a.m58601b(C12981dd.f54541ac, 0) == 1) {
                jSONObject.put("128", C12900ad.m58059b() ? 1 : 0);
            }
            if (Engine.loadSuccess) {
                C12915as c12915as = new C12915as(this.f54389a, 100);
                jSONObject.put("6", c12915as.m58149a("6"));
                JSONArray jSONArrayM58507a = c12915as.m58507a(c12915as.m58150a(), "41");
                if (jSONArrayM58507a != null && jSONArrayM58507a.length() > 0) {
                    JSONArray jSONArrayM58509c = c12915as.m58509c(c12915as.m58150a(), "41");
                    JSONArray jSONArrayM58508b = c12915as.m58508b(c12915as.m58150a(), "41");
                    jSONObject.put(RoomMasterTable.DEFAULT_ID, jSONArrayM58509c);
                    jSONObject.put("43", jSONArrayM58508b);
                    jSONObject.put("41", c12915as.m58506a(c12915as.m58506a(jSONArrayM58507a, jSONArrayM58509c), jSONArrayM58508b));
                }
                jSONObject.put("47", c12915as.m58149a("47"));
                jSONObject.put("48", c12915as.m58149a("48"));
                jSONObject.put(AgooConstants.REPORT_DUPLICATE_FAIL, c12915as.m58149a(AgooConstants.REPORT_DUPLICATE_FAIL));
                jSONObject.put("37", c12915as.m58149a("37"));
                jSONObject.put("38", c12915as.m58149a("38"));
                jSONObject.put("40", c12915as.m58151b("40"));
                String str2 = str;
                jSONObject.put(str2, c12915as.m58151b(str2));
                jSONObject.put("46", c12915as.m58154e("46"));
                jSONObject.put("91", c12915as.m58149a("91"));
                jSONObject.put("62", c12915as.m58152c("62"));
                jSONObject.put("63", c12915as.m58152c("63"));
                jSONObject.put("64", c12915as.m58152c("64"));
                jSONObject.put("85", c12915as.m58153d("85"));
                jSONObject.put("50", c12915as.m58149a("50"));
                jSONObject.put("70", c12915as.m58152c("70"));
                jSONObject.put("39", c12915as.m58149a("39"));
                jSONObject.put("52", c12915as.m58149a("52"));
                jSONObject.put("53", c12915as.m58149a("53"));
                jSONObject.put("54", c12915as.m58149a("54"));
                jSONObject.put("55", c12915as.m58149a("55"));
                jSONObject.put("73", c12915as.m58149a("73"));
                jSONObject.put("74", c12915as.m58149a("74"));
                jSONObject.put("104", c12915as.m58149a("104"));
                c12996hM58591a.m58601b(C12981dd.f54509X, 1);
                jSONObject.put("77", c12915as.m58149a("77"));
                jSONObject.put("78", c12915as.m58149a("78"));
                jSONObject.put("79", c12915as.m58149a("79"));
                jSONObject.put("84", c12915as.m58149a("84"));
                jSONObject.put("80", c12915as.m58149a("80"));
                jSONObject.put("81", c12915as.m58149a("81"));
                jSONObject.put("82", c12915as.m58149a("82"));
                jSONObject.put("83", c12915as.m58149a("83"));
                jSONObject.put("87", c12915as.m58149a("87"));
                jSONObject.put("89", c12915as.m58149a("89"));
                jSONObject.put("90", c12915as.m58153d("90"));
                jSONObject.put("75", c12915as.m58149a("75"));
                jSONObject.put("88", c12915as.m58149a("88"));
                jSONObject.put("92", c12915as.m58149a("92"));
                jSONObject.put("93", c12915as.m58149a("93"));
                jSONObject.put("94", c12915as.m58149a("94"));
                jSONObject.put("95", c12915as.m58149a("95"));
                jSONObject.put("98", c12915as.m58149a("98"));
                jSONObject.put("100", c12915as.m58149a("100"));
                jSONObject.put("105", c12915as.m58149a("105"));
                if (c12996hM58591a.m58601b(C12981dd.f54511Z, 1) == 1) {
                    C12913aq c12913aq = new C12913aq(this.f54389a, 0);
                    jSONObject.put(BiddingConst.ADN_ID.ADMOB, c12913aq.m58145a(BiddingConst.ADN_ID.ADMOB));
                    jSONObject.put(BiddingConst.ADN_ID.MINTEGRAL, c12913aq.m58145a(BiddingConst.ADN_ID.MINTEGRAL));
                    jSONObject.put(BiddingConst.ADN_ID.f2467MM, c12913aq.m58145a(BiddingConst.ADN_ID.f2467MM));
                }
                if (c12996hM58591a.m58601b(C12981dd.f54540ab, 1) == 1) {
                    C12913aq c12913aq2 = new C12913aq(this.f54389a, 1);
                    jSONObject.put(BiddingConst.ADN_ID.f2468QM, c12913aq2.m58146b(BiddingConst.ADN_ID.f2468QM));
                    jSONObject.put("113", c12913aq2.m58145a("113"));
                    jSONObject.put("114", c12913aq2.m58145a("114"));
                    jSONObject.put("115", c12913aq2.m58145a("115"));
                    jSONObject.put("116", c12913aq2.m58145a("116"));
                    jSONObject.put("117", c12913aq2.m58145a("117"));
                    jSONObject.put("120", c12913aq2.m58145a("120"));
                    C12913aq c12913aq3 = new C12913aq(this.f54389a, 4);
                    jSONObject.put("124", c12913aq3.m58145a("124"));
                    jSONObject.put("125", c12913aq3.m58145a("125"));
                    jSONObject.put("126", c12913aq3.m58145a("126"));
                    jSONObject.put("127", c12913aq3.m58145a("127"));
                }
                if (c12996hM58591a.m58601b(C12981dd.f54548aj, 0) == 1) {
                    C12918av c12918av = new C12918av(this.f54389a, 100);
                    jSONObject.put("97", c12918av.m58166a("97"));
                    jSONObject.put("118", c12918av.m58166a("118"));
                    jSONObject.put("119", c12918av.m58166a("119"));
                    jSONObject.put("135", c12918av.m58166a("135"));
                    jSONObject.put("174", c12918av.m58166a("174"));
                    C12918av c12918av2 = new C12918av(this.f54389a, 200);
                    jSONObject.put("173", c12918av2.m58166a("173"));
                    jSONObject.put("182", c12918av2.m58166a("182"));
                }
                if (c12996hM58591a.m58601b(C12981dd.f54510Y, 1) == 1) {
                    jSONObject.put("129", new C12926bc(this.f54389a, 4).m58192a("129"));
                    C12926bc c12926bc = new C12926bc(this.f54389a, 1);
                    jSONObject.put("121", c12926bc.m58507a(c12926bc.m58193a(), "121"));
                    C12926bc c12926bc2 = new C12926bc(this.f54389a, 2);
                    jSONObject.put("137", c12926bc2.m58192a("137"));
                    jSONObject.put("138", c12926bc2.m58192a("138"));
                    jSONObject.put("141", c12926bc2.m58192a("141"));
                    jSONObject.put("142", c12926bc2.m58192a("142"));
                    C12927bd c12927bd = new C12927bd(this.f54389a, 3);
                    JSONArray jSONArrayM58199b = c12927bd.m58199b("150");
                    jSONObject.put("150", jSONArrayM58199b);
                    if (jSONArrayM58199b != null) {
                        jSONObject.put("188", c12927bd.m58197a(jSONArrayM58199b));
                    }
                }
                if (c12996hM58591a.m58601b(C12981dd.f54506U, 1) == 1) {
                    C12922az c12922az = new C12922az(this.f54389a, 100);
                    jSONObject.put("152", c12922az.m58175a("152"));
                    jSONObject.put("153", c12922az.m58175a("153"));
                    jSONObject.put("156", c12922az.m58175a("156"));
                    jSONObject.put("157", c12922az.m58175a("157"));
                    jSONObject.put("163", c12922az.m58175a("163"));
                    jSONObject.put("171", c12922az.m58177a("171", true));
                    jSONObject.put("172", c12922az.m58180b("172"));
                    jSONObject.put("177", new C12922az(this.f54389a, 500).m58182d("177"));
                }
                if ((zM58613e || zM58613e2) && c12996hM58591a.m58601b(C12981dd.f54508W, 0) == 1) {
                    jSONObject.put("158", new C12922az(this.f54389a, 300).m58180b("158"));
                }
                if (c12996hM58591a.m58601b(C12981dd.f54551am, 0) == 1) {
                    C12925bb c12925bb = new C12925bb(this.f54389a);
                    jSONObject.put("162", c12925bb.m58188a("162"));
                    jSONObject.put("160", c12925bb.m58507a(c12925bb.m58190a(), "160"));
                    C12922az c12922az2 = new C12922az(this.f54389a, 400);
                    jSONObject.put("164", c12922az2.m58175a("164"));
                    jSONObject.put("165", c12922az2.m58175a("165"));
                    jSONObject.put("166", c12922az2.m58181c("166"));
                    jSONObject.put("167", c12922az2.m58175a("167"));
                }
                if (c12996hM58591a.m58601b(C12981dd.f54549ak, 1) == 1) {
                    C12920ax c12920ax = new C12920ax(this.f54389a, 600);
                    jSONObject.put("179", c12920ax.m58171a("179"));
                    jSONObject.put("186", c12920ax.m58171a("186"));
                    jSONObject.put("189", c12920ax.m58171a("189"));
                }
            }
            jSONObject.put("60", C12898ab.m58049b(this.f54389a) ? 1 : 0);
            jSONObject.put("11000", Engine.loadSuccess ? 1 : 0);
            jSONObject.put("11002", Engine.soVersion);
            jSONObject.put("11008", c12996hM58591a.m58603b(C12981dd.f54592g, C12938bo.f54297e));
            jSONObject.put("11009", C12940bq.m58336a(this.f54389a.getApplicationContext()));
            try {
                jSONObject.put("11301", C12929bf.m58223c(C15333b.m69903QY().mo69902QX()));
                jSONObject.put("11302", C12929bf.m58223c(C15333b.m69903QY().getSdkVersion()));
                jSONObject.put("11303", C12929bf.m58223c(C15333b.m69903QY().getAppId()));
            } catch (Throwable unused) {
            }
            String strM58604b = c12996hM58591a.m58604b(C12981dd.f54598m, "", true);
            if (!TextUtils.isEmpty(strM58604b)) {
                jSONObject.put("183", strM58604b);
                c12996hM58591a.m58609c(C12981dd.f54598m, "");
            }
            jSONObject.put("11006", zM58613e ? 1 : 0);
            jSONObject.put("11029", zM58613e2 ? 1 : 0);
            jSONObject.put("11028", WeaponHI.sKSSdkver);
            jSONObject.put("20000", this.f54390b);
            jSONObject.put(C4691b.f13849d, this.f54391c);
            try {
                jSONObject.put("02078", C12999A.getE("W_S_V"));
                jSONObject.put("02079", C12999A.getE("W_S_S_V"));
            } catch (Throwable unused2) {
            }
            jSONObject.put("11007", System.currentTimeMillis() - jCurrentTimeMillis);
            jSONObject.put("11017", jSONObject.toString().length());
            return jSONObject;
        } catch (Throwable unused3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58396a(String str) {
        JSONObject jSONObjectM58397a;
        try {
            JSONObject jSONObjectM58402a = new C12961ck(str, C12959ci.f54372j).m58402a(this.f54389a);
            if (jSONObjectM58402a == null || (jSONObjectM58397a = m58397a()) == null) {
                return null;
            }
            jSONObjectM58402a.put("module_section", jSONObjectM58397a);
            return jSONObjectM58402a.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
