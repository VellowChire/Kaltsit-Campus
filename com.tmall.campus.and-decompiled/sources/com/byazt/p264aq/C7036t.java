package com.byazt.p264aq;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p693ua.C10196a;
import com.byazt.p693ua.C10197t;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aq.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1840, 15})
public class C7036t {
    /* JADX INFO: renamed from: a */
    private static boolean m27067a(int i) {
        return i == 3 || i == 4 || i == 5 || i == 6 || i == 7 || i == 8 || i == 9;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m27076vf(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    /* JADX INFO: renamed from: vf */
    public static void m27075vf(String str, String str2, String str3) {
        if (C8155a.m36855a().m41487jr() != null) {
            C10197t.m49818vf().insert(str, str2, str3, "show");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m27066a(String str, String str2, String str3) {
        if (C8155a.m36855a().m41487jr() != null) {
            C10197t.m49818vf().insert(str, str2, str3, "send");
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m27068t(String str, String str2, String str3) {
        if (C8155a.m36855a().m41487jr() != null) {
            C10197t.m49818vf().insert(str, str2, str3, AtomString.ATOM_EXT_fill);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m27074vf(String str, int i) {
        if (C8155a.m36855a().m41487jr() == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (i * BaseConstants.Time.HOUR));
        C8651a.m40000a("TMe", "---预缓存优化删除存储的过期数据 primeRit = " + str + " startTime = " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(jCurrentTimeMillis)));
        C10197t.m49818vf().m49819vf(str, jCurrentTimeMillis);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01bb  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9709a m27070vf(C10105a c10105a, C9709a c9709a) {
        C9709a c9709a2;
        HashMap map;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        Iterator<C9711fo> it;
        C7037vf c7037vf;
        C7037vf c7037vf2;
        double d;
        C7035a c7035aM41487jr = C8155a.m36855a().m41487jr();
        C8651a.m40000a("TMe", "----预缓存优化判断是否可以发起预缓存开始");
        if (c10105a == null) {
            return null;
        }
        C8651a.m40000a("TMe", "待检测的 behaviorState = " + c10105a.mo49234y());
        int iM27069vf = m27069vf(c9709a, c7035aM41487jr, c10105a.mo49234y());
        HashSet hashSet = new HashSet();
        if (iM27069vf == 200) {
            List<C9711fo> listM46663yq = c9709a.m46663yq();
            HashSet<String> hashSet2 = new HashSet();
            Iterator<C9711fo> it2 = listM46663yq.iterator();
            while (true) {
                str = " adnrit = ";
                str2 = "adnName = ";
                if (!it2.hasNext()) {
                    break;
                }
                C9711fo next = it2.next();
                C8651a.m40000a("TMe", "adnName = " + next.m46680cz() + " adnrit = " + next.m46698jq());
                hashSet2.add(next.m46680cz());
            }
            LinkedList linkedList = new LinkedList();
            HashMap map2 = new HashMap();
            Iterator<C9711fo> it3 = listM46663yq.iterator();
            while (it3.hasNext()) {
                C9711fo next2 = it3.next();
                if (next2 != null) {
                    C7037vf c7037vf3 = (C7037vf) map2.get(next2.m46680cz());
                    if (c7037vf3 == null) {
                        String strM46680cz = next2.m46680cz();
                        String strM46629po = c9709a.m46629po();
                        int iM46578b = c9709a.m46578b();
                        double dM27061vf = c7035aM41487jr.m27061vf(strM46680cz, strM46629po);
                        double dM27055a = c7035aM41487jr.m27055a(strM46680cz, strM46629po);
                        it = it3;
                        if (dM27061vf == 0.0d && dM27055a == 0.0d) {
                            C8651a.m40000a("TMe", "没有配置规则，直接添加到adn list中 adnName = " + next2.m46680cz() + " adnRit " + next2.m46698jq());
                            linkedList.add(next2);
                            it3 = it;
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            c7037vf = c7037vf3;
                            List<C10196a> listQuery = C10197t.m49818vf().query(strM46680cz, strM46629po, jCurrentTimeMillis - ((long) (iM46578b * BaseConstants.Time.HOUR)), jCurrentTimeMillis);
                            if (listQuery != null && listQuery.size() != 0) {
                                Iterator<C10196a> it4 = listQuery.iterator();
                                int i2 = 0;
                                int i3 = 0;
                                int i4 = 0;
                                while (it4.hasNext()) {
                                    C10196a next3 = it4.next();
                                    Iterator<C10196a> it5 = it4;
                                    if (TextUtils.equals(next3.m49815vf(), "send")) {
                                        i4++;
                                    } else if (TextUtils.equals(next3.m49815vf(), AtomString.ATOM_EXT_fill)) {
                                        i2++;
                                    } else if (TextUtils.equals(next3.m49815vf(), "show")) {
                                        i3++;
                                    }
                                    it4 = it5;
                                }
                                str3 = str;
                                if (i2 != 0) {
                                    str4 = str2;
                                    d = ((double) i3) / ((double) i2);
                                } else {
                                    str4 = str2;
                                    d = 0.0d;
                                }
                                C7037vf c7037vf4 = new C7037vf(d, i4 != 0 ? ((double) i2) / ((double) i4) : 0.0d, dM27061vf, dM27055a, c7035aM41487jr.m27062vf(), c7035aM41487jr.m27065w());
                                c7037vf4.m27083a(i2);
                                c7037vf4.m27087vf(i4);
                                c7037vf4.m27086t(i3);
                                map2.put(next2.m46680cz(), c7037vf4);
                                c7037vf2 = c7037vf4;
                                if (c7037vf2 != null) {
                                    c7037vf2.m27088vf(next2.m46680cz());
                                    c7037vf2.m27084a(next2.m46698jq());
                                    C8651a.m40000a("TMe", "compareData ".concat(String.valueOf(c7037vf2)));
                                }
                                if (c7037vf2 != null && c7037vf2.m27089vf()) {
                                    linkedList.add(next2);
                                }
                            } else {
                                str3 = str;
                                str4 = str2;
                                C8651a.m40000a("TMe", "数据库里没有查询到数据，直接添加到adn list中 adnName = " + next2.m46680cz() + " adnRit " + next2.m46698jq());
                                linkedList.add(next2);
                            }
                        }
                    } else {
                        str3 = str;
                        str4 = str2;
                        it = it3;
                        c7037vf = c7037vf3;
                    }
                    c7037vf2 = c7037vf;
                    if (c7037vf2 != null) {
                    }
                    if (c7037vf2 != null) {
                        linkedList.add(next2);
                    }
                } else {
                    str3 = str;
                    str4 = str2;
                    it = it3;
                }
                str = str3;
                it3 = it;
                str2 = str4;
            }
            String str5 = str;
            String str6 = str2;
            C8651a.m40000a("TMe", "筛选掉代码位 后留下的代码位 ------- ");
            HashSet hashSet3 = new HashSet();
            for (C9711fo c9711fo : linkedList) {
                C8651a.m40000a("TMe", str6 + c9711fo.m46680cz() + str5 + c9711fo.m46698jq());
                hashSet3.add(c9711fo.m46680cz());
            }
            for (String str7 : hashSet2) {
                if (!hashSet3.contains(str7)) {
                    hashSet.add(str7);
                }
            }
            int i5 = listM46663yq.size() == linkedList.size() ? 11 : 10;
            C9709a c9709aClone = c9709a.clone();
            c9709aClone.m46651vf(linkedList);
            if (c9709aClone.m46601h()) {
                c9709aClone.m46575a(linkedList);
            } else {
                c9709aClone.m46651vf(linkedList);
            }
            i = i5;
            c9709a2 = c9709aClone;
            map = map2;
        } else {
            c9709a2 = null;
            map = null;
            i = iM27069vf;
        }
        if (c9709a2 == null) {
            m27073vf(c10105a, c9709a, c7035aM41487jr, i, hashSet, map);
        } else {
            m27073vf(c10105a, c9709a2, c7035aM41487jr, i, hashSet, map);
        }
        if (c9709a != null) {
            m27074vf(c10105a.mo49178c(), c9709a.m46578b());
        }
        return c9709a2;
    }

    /* JADX INFO: renamed from: vf */
    private static int m27069vf(C9709a c9709a, C7035a c7035a, int i) {
        if (!C8155a.m36855a().m41475em()) {
            return 0;
        }
        if (c7035a == null || c7035a.m27058i() == null) {
            return 1;
        }
        if (!c7035a.m27063vf(i)) {
            return 2;
        }
        if (c7035a.m27056a() == 0) {
            return 3;
        }
        if (c7035a.m27062vf() == 0) {
            return 4;
        }
        if (!c7035a.m27059mj()) {
            return 5;
        }
        if (c9709a == null || !c7035a.m27064vf(c9709a.m46629po())) {
            return 6;
        }
        if (c9709a.m46578b() == 0) {
            return 7;
        }
        if (m27078vf(c9709a, c7035a)) {
            return m27077vf(c9709a) ? 9 : 200;
        }
        return 8;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m27078vf(C9709a c9709a, C7035a c7035a) {
        if (c9709a == null || c9709a.m46663yq() == null || c7035a == null) {
            return false;
        }
        for (C9711fo c9711fo : c9709a.m46663yq()) {
            double dM27061vf = c7035a.m27061vf(c9711fo.m46680cz(), c9709a.m46629po());
            double dM27055a = c7035a.m27055a(c9711fo.m46680cz(), c9709a.m46629po());
            if (dM27061vf != 0.0d || dM27055a != 0.0d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m27077vf(C9709a c9709a) {
        if (c9709a == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<C10196a> listQuery = C10197t.m49818vf().query("", c9709a.m46629po(), jCurrentTimeMillis - (((long) c9709a.m46578b()) * C12930bg.f54279s), jCurrentTimeMillis);
        return listQuery == null || listQuery.isEmpty();
    }

    /* JADX INFO: renamed from: vf */
    private static void m27073vf(C10105a c10105a, C9709a c9709a, C7035a c7035a, int i, Set<String> set, Map<String, C7037vf> map) {
        if (c10105a.mo49189g() != null) {
            C8651a.m40000a("TMe", "预缓存优化存在埋点数据 无需重新存储");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i);
            if (m27076vf(i)) {
                c10105a.mo49228vf(jSONObject);
                return;
            }
            jSONObject.put("perform", m27072vf(i, c7035a, map));
            if (m27067a(i)) {
                c10105a.mo49228vf(jSONObject);
                return;
            }
            jSONObject.put("behavior_state", m27071vf(c7035a));
            jSONObject.put("condition", c7035a.m27056a());
            if (c9709a != null) {
                try {
                    jSONObject.put("behavior_ttl", c9709a.m46578b());
                } catch (JSONException unused) {
                }
            }
            if (set != null && set.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("filtered_adn", jSONArray);
            }
            c10105a.mo49228vf(jSONObject);
        } catch (JSONException unused2) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private static JSONArray m27071vf(C7035a c7035a) {
        List<Integer> list;
        JSONArray jSONArray = new JSONArray();
        if (c7035a != null && (list = c7035a.f28549vf) != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    private static JSONObject m27072vf(int i, C7035a c7035a, Map<String, C7037vf> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(C4576a.a.f12003o, c7035a.m27060t());
        jSONObject.put("rule_timestamp", c7035a.m27057dt());
        if (m27067a(i)) {
            return jSONObject;
        }
        jSONObject.put("condition", c7035a.m27062vf());
        jSONObject.put("rule_inuse", (i == 10 || i == 11) ? 1 : 0);
        if (map != null) {
            try {
                DecimalFormat decimalFormat = new DecimalFormat("#0.000");
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                for (Map.Entry<String, C7037vf> entry : map.entrySet()) {
                    C7037vf value = entry.getValue();
                    if (value != null) {
                        jSONObject3.put(entry.getKey(), decimalFormat.format(value.m27082a()));
                        jSONObject4.put(entry.getKey(), decimalFormat.format(value.m27085t()));
                    }
                }
                jSONObject2.put("ssr", jSONObject3);
                jSONObject2.put("srr", jSONObject4);
                jSONObject.put(Constants.SEND_TYPE_RES, jSONObject2);
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }
}
