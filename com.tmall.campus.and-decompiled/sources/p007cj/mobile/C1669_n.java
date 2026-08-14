package p007cj.mobile;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: renamed from: cj.mobile._n */
/* JADX INFO: loaded from: classes.dex */
public final class C1669_n {
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ad  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m987_a(InterfaceC1646_m interfaceC1646_m, _ok _okVar) {
        _nb _nbVar;
        C1687_p c1687_pM1002_a;
        _cf _cfVar;
        boolean z;
        HashSet hashSet;
        HashSet hashSet2;
        StringBuilder sb;
        String str;
        if (interfaceC1646_m == null || (c1687_pM1002_a = (_nbVar = (_nb) interfaceC1646_m).m1002_a()) == null) {
            return true;
        }
        String str2 = c1687_pM1002_a.f2311_a;
        String str3 = c1687_pM1002_a.f2313_c;
        String str4 = c1687_pM1002_a.f2314_d;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || (_cfVar = _ic.f1384_f.f1386_b) == null) {
            return true;
        }
        _cg _cgVar = _cfVar.f491_c;
        List<_ci> listEmptyList = _cgVar == null ? null : (List) _cgVar.f494_a.get(str2);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        for (_ci _ciVar : listEmptyList) {
            if (_ciVar != null && str4.equals(_ciVar.f529_c) && str3.equals(_ciVar.m515_e())) {
                HashSet<String> hashSet3 = _ciVar.f519_M;
                HashSet<String> hashSet4 = _ciVar.f520_N;
                if (hashSet3 == null || hashSet3.isEmpty()) {
                    z = true;
                } else {
                    C1687_p c1687_pM1002_a2 = _nbVar.m1002_a();
                    if (hashSet3.size() > 0 && c1687_pM1002_a2 != null) {
                        for (String str5 : hashSet3) {
                            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(c1687_pM1002_a2.f2323_m) && str5.equalsIgnoreCase(c1687_pM1002_a2.f2323_m)) {
                                StringBuilder sbM779_a = _ib.m779_a(" [Filter] Be intercepted ，because the packageName is ");
                                sbM779_a.append(c1687_pM1002_a2.f2323_m);
                                Logger.m1205e(sbM779_a.toString());
                                Logger.m1205e("ad（" + str4 + SymbolExpUtil.SYMBOL_COLON + str3 + ") is intercepted [app black list]");
                                _okVar.f2277_t.m1036_g(2);
                                _okVar.f2277_t.m1039_h("blackAppList");
                                z = false;
                                break;
                            }
                        }
                        z = true;
                    }
                }
                if (z && hashSet4 != null && !hashSet4.isEmpty()) {
                    C1687_p c1687_pM1002_a3 = _nbVar.m1002_a();
                    if (hashSet4.size() > 0 && c1687_pM1002_a3 != null) {
                        loop2: for (String str6 : hashSet4) {
                            if (!TextUtils.isEmpty(str6)) {
                                if (!TextUtils.isEmpty(c1687_pM1002_a3.f2316_f) && c1687_pM1002_a3.f2316_f.contains(str6)) {
                                    sb = new StringBuilder();
                                    str = " [Filter] Be intercepted ，because the title contains keywords ";
                                } else if (TextUtils.isEmpty(c1687_pM1002_a3.f2317_g) || !c1687_pM1002_a3.f2317_g.contains(str6)) {
                                    try {
                                        if (_nb.f2099_c.matcher(str6).find()) {
                                            List<String> list = c1687_pM1002_a3.f2315_e;
                                            if (list != null && !list.isEmpty()) {
                                                for (String str7 : c1687_pM1002_a3.f2315_e) {
                                                    if (str7 != null && TextUtils.equals(str7, str6)) {
                                                        sb = new StringBuilder();
                                                        str = " [Filter] Be intercepted ，because the image url contains keywords ";
                                                        break loop2;
                                                    }
                                                }
                                                if (TextUtils.isEmpty(c1687_pM1002_a3.f2320_j)) {
                                                    if (TextUtils.isEmpty(c1687_pM1002_a3.f2319_i)) {
                                                        if (!TextUtils.isEmpty(c1687_pM1002_a3.f2322_l)) {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } else if (TextUtils.isEmpty(c1687_pM1002_a3.f2320_j) && c1687_pM1002_a3.f2320_j.contains(str6)) {
                                                sb = new StringBuilder();
                                                str = " [Filter] Be intercepted ，because the deep link contains keywords ";
                                            } else if (TextUtils.isEmpty(c1687_pM1002_a3.f2319_i) && c1687_pM1002_a3.f2319_i.contains(str6)) {
                                                sb = new StringBuilder();
                                                str = " [Filter] Be intercepted ，because the page url contains keywords ";
                                            } else if (!TextUtils.isEmpty(c1687_pM1002_a3.f2322_l) && c1687_pM1002_a3.f2322_l.contains(str6)) {
                                                sb = new StringBuilder();
                                                str = " [Filter] Be intercepted ，because the download url contains keywords ";
                                            }
                                        } else {
                                            continue;
                                        }
                                    } catch (Exception unused) {
                                        continue;
                                    }
                                } else {
                                    sb = new StringBuilder();
                                    str = " [Filter] Be intercepted ，because the description contains keywords ";
                                }
                                sb.append(str);
                                sb.append(str6);
                                Logger.m1205e(sb.toString());
                                Logger.m1205e("ad（" + str4 + SymbolExpUtil.SYMBOL_COLON + str3 + ") is intercepted [keyword black list]");
                                _okVar.f2277_t.m1036_g(2);
                                _okVar.f2277_t.m1039_h("blackKeywordList");
                                z = false;
                                break;
                            }
                        }
                    }
                }
                if (z && (hashSet2 = _ciVar.f517_K) != null && !hashSet2.isEmpty()) {
                    C1684_o c1684_oM1001_a = _nbVar.m1001_a(hashSet2, 1);
                    if (c1684_oM1001_a.f2209_a) {
                        Logger.m1205e("ad（" + str4 + SymbolExpUtil.SYMBOL_COLON + str3 + ") is intercepted [app white list]");
                        _okVar.f2277_t.m1036_g(1);
                        _okVar.f2277_t.m1039_h(c1684_oM1001_a.f2210_b);
                        return true;
                    }
                }
                if (z && (hashSet = _ciVar.f518_L) != null && !hashSet.isEmpty()) {
                    C1684_o c1684_oM1001_a2 = _nbVar.m1001_a(hashSet, 2);
                    if (c1684_oM1001_a2.f2209_a) {
                        Logger.m1205e("ad（" + str4 + SymbolExpUtil.SYMBOL_COLON + str3 + ") is intercepted [app block packet list]");
                        _okVar.f2277_t.m1036_g(2);
                        _okVar.f2277_t.m1039_h(c1684_oM1001_a2.f2210_b);
                        return false;
                    }
                }
                return z;
            }
        }
        return true;
    }
}
