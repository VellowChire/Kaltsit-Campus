package com.byazt.p576oz;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p517md.C8907a;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9710dt;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9715t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.oz.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 848, 15})
public class C9426t {
    /* JADX INFO: renamed from: vf */
    public static List<C9711fo> m45016vf(C9709a c9709a, String str) {
        return m45017vf(c9709a, str, 0.0d, 0.0d);
    }

    /* JADX INFO: renamed from: vf */
    public static List<C9711fo> m45017vf(C9709a c9709a, String str, double d, double d2) {
        int i;
        double dM45032vf;
        if (c9709a == null || TextUtils.isEmpty(str)) {
            return null;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        C9710dt c9710dtM41483i = C8155a.m36855a().m41483i(str);
        if (c9710dtM41483i != null) {
            double dM46672vf = c9710dtM41483i.m46672vf();
            double dM46668a = c9710dtM41483i.m46668a();
            int iM46671t = c9710dtM41483i.m46671t();
            if (c9709a.m46597g() == 3 || c9709a.m46597g() == 4) {
                i = 1;
                double[] dArrM45039vf = C9423a.m44984dt().m45039vf(c9709a.m46597g(), d, d2, c9709a.m46659xj(), str);
                double d3 = dArrM45039vf[0];
                c9709a.m46660y().put("price_from", Integer.valueOf((int) dArrM45039vf[1]));
                dM45032vf = d3;
            } else if (c9709a.m46597g() == 2) {
                dM45032vf = C9423a.m44984dt().m45032vf(3, str, iM46671t);
                i = 1;
            } else {
                i = 1;
                dM45032vf = 0.0d;
            }
            if (!c9710dtM41483i.m46670i() && dM45032vf > 0.0d) {
                if (c9710dtM41483i.getType() == i) {
                    m45015a(dM45032vf, dM46672vf, dM46668a, c9709a, copyOnWriteArrayList);
                } else if (c9710dtM41483i.getType() == 2) {
                    m45018vf(dM45032vf, dM46672vf, dM46668a, c9709a, copyOnWriteArrayList);
                }
                List<C9715t> listM41534w = C8155a.m36855a().m41534w(String.valueOf(c9709a.m46577ab()));
                if (listM41534w != null) {
                    Iterator<C9715t> it = listM41534w.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C9715t next = it.next();
                        if (dM45032vf > next.m46775w() && dM45032vf <= next.m46772i()) {
                            c9709a.m46660y().put("user_label_value", next);
                            break;
                        }
                    }
                }
            }
            c9709a.m46660y().put(C4576a.a.f12003o, c9710dtM41483i.m46669dt());
            c9709a.m46660y().put("ecpm", Double.valueOf(dM45032vf));
            c9709a.m46660y().put("rule_in_use", Integer.valueOf(copyOnWriteArrayList.size() == 0 ? 0 : i));
            c9709a.m46660y().put("group_type", Integer.valueOf(c9709a.m46597g()));
        }
        if (C8651a.m40002a()) {
            if (copyOnWriteArrayList.size() != 0) {
                for (int i2 = 0; i2 < copyOnWriteArrayList.size(); i2++) {
                    C8651a.m40009vf("DynamicRuleCalculate", "rit：" + ((C9711fo) copyOnWriteArrayList.get(i2)).m46698jq() + ",level：" + ((C9711fo) copyOnWriteArrayList.get(i2)).m46732ww());
                }
            } else {
                C8651a.m40009vf("DynamicRuleCalculate", "走原waterfall，inUse ： 不生效");
            }
        }
        return copyOnWriteArrayList.size() != 0 ? copyOnWriteArrayList : c9709a.m46663yq();
    }

    /* JADX INFO: renamed from: vf */
    private static void m45018vf(double d, double d2, double d3, C9709a c9709a, List<C9711fo> list) {
        if (c9709a == null || d2 == 0.0d || d < c9709a.m46641td()) {
            return;
        }
        if (d > c9709a.m46658ww() && d3 <= 0.0d) {
            list.addAll(c9709a.m46663yq());
        } else {
            m45019vf(c9709a, d, d2, d3, list);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45019vf(C9709a c9709a, double d, double d2, double d3, List<C9711fo> list) {
        Map<Integer, List<C9711fo>> mapM46635sh = c9709a.m46635sh();
        if (mapM46635sh != null) {
            ArrayList arrayList = new ArrayList(mapM46635sh.keySet());
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((Integer) arrayList.get(i2)).intValue() > 0) {
                    arrayList2.add(arrayList.get(i2));
                } else {
                    List<C9711fo> list2 = mapM46635sh.get(arrayList.get(i2));
                    if (list2 != null) {
                        list.addAll(list2);
                    }
                }
            }
            C8907a.m41587vf(arrayList2);
            int size = arrayList2.size();
            if (size <= 0) {
                return;
            }
            int iMax = -1;
            int iMin = size;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                double d4 = i3;
                List<C9711fo> list3 = mapM46635sh.get(arrayList2.get(i3));
                if (list3 != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= list3.size()) {
                            break;
                        }
                        C9711fo c9711fo = list3.get(i4);
                        if (c9711fo != null && c9711fo.m46720tn() == 0) {
                            double dDoubleValue = BigDecimal.valueOf(c9711fo.m46684e()).setScale(2, RoundingMode.HALF_UP).doubleValue();
                            if (d == dDoubleValue) {
                                if (iMax < 0) {
                                    iMax = Math.max((int) (d4 - d2), 0);
                                }
                                if (iMin == size || d == dDoubleValue) {
                                    if (d3 > 0.0d) {
                                        iMin = Math.min((int) (d4 + d3), size - 1);
                                    }
                                }
                            } else if (d > dDoubleValue) {
                                if (iMax < 0) {
                                    iMax = Math.max((int) Math.ceil(((d4 + (d4 - 1.0d)) / 2.0d) - d2), 0);
                                }
                                if (iMin == size) {
                                    if (d3 > 0.0d) {
                                        iMin = Math.min((int) Math.floor(((d4 + (d4 - 1.0d)) / 2.0d) + d3), size - 1);
                                    }
                                }
                            }
                        }
                        i4++;
                    }
                    iMin = size - 1;
                }
            }
            if (iMax < 0) {
                iMax = 0;
            }
            if (iMin >= size) {
                iMin = size - 1;
            }
            int i5 = iMax;
            double d5 = -1.0d;
            double dM46684e = -1.0d;
            double dM46684e2 = -1.0d;
            while (i5 <= iMin) {
                List<C9711fo> list4 = mapM46635sh.get(arrayList2.get(i5));
                if (list4 != null && list4.size() != 0) {
                    while (i < list4.size()) {
                        C9711fo c9711fo2 = list4.get(i);
                        if (c9711fo2 != null) {
                            if (dM46684e < c9711fo2.m46684e() || dM46684e == -1.0d) {
                                dM46684e = c9711fo2.m46684e();
                            }
                            if (dM46684e2 > c9711fo2.m46684e() || dM46684e2 == -1.0d) {
                                dM46684e2 = c9711fo2.m46684e();
                            }
                            list.add(c9711fo2);
                            if (i5 == iMax) {
                                d5 = dM46684e;
                            }
                        }
                        i++;
                    }
                }
                i5++;
                i = 0;
            }
            c9709a.m46660y().put("upper_cpm_x", Double.valueOf(d5));
            c9709a.m46660y().put("max_ecpm", Double.valueOf(dM46684e));
            c9709a.m46660y().put("min_ecpm", Double.valueOf(dM46684e2));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45015a(double d, double d2, double d3, C9709a c9709a, List<C9711fo> list) {
        if (d2 < d3 || d2 <= 0.0d || d < c9709a.m46641td()) {
            return;
        }
        if (d > c9709a.m46658ww() && d3 <= 0.0d) {
            list.addAll(c9709a.m46663yq());
            return;
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d * d2);
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        double dDoubleValue = bigDecimalValueOf.setScale(2, roundingMode).doubleValue();
        double dDoubleValue2 = BigDecimal.valueOf(d * d3).setScale(2, roundingMode).doubleValue();
        List<C9711fo> listM46663yq = c9709a.m46663yq();
        double dM46684e = -1.0d;
        double dM46684e2 = -1.0d;
        for (int i = 0; i < listM46663yq.size(); i++) {
            C9711fo c9711fo = listM46663yq.get(i);
            if (c9711fo.m46720tn() == 0) {
                double dDoubleValue3 = BigDecimal.valueOf(c9711fo.m46684e()).setScale(2, RoundingMode.HALF_UP).doubleValue();
                if (dDoubleValue3 <= dDoubleValue && dDoubleValue3 >= dDoubleValue2) {
                    if (dM46684e == -1.0d || dM46684e < c9711fo.m46684e()) {
                        dM46684e = c9711fo.m46684e();
                    }
                    if (dM46684e2 == -1.0d || dM46684e2 > c9711fo.m46684e()) {
                        dM46684e2 = c9711fo.m46684e();
                    }
                    list.add(c9711fo);
                }
            } else {
                list.add(c9711fo);
            }
        }
        c9709a.m46660y().put("max_ecpm", Double.valueOf(dM46684e));
        c9709a.m46660y().put("min_ecpm", Double.valueOf(dM46684e2));
        c9709a.m46660y().put("upper_cpm_x", Double.valueOf(dDoubleValue));
    }
}
