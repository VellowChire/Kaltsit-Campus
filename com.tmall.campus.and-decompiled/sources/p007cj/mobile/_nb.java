package p007cj.mobile;

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class _nb<T> implements InterfaceC1646_m {

    /* JADX INFO: renamed from: _b */
    public static final WeakHashMap<Object, C1687_p> f2098_b = new WeakHashMap<>();

    /* JADX INFO: renamed from: _c */
    public static final Pattern f2099_c = Pattern.compile("^[a-zA-Z][0-9a-zA-Z+_\\\\-\\\\.]*:((//[#0-9a-zA-Z;/?:@&=+$\\\\.\\\\-_!~*'()%]+)|([#0-9a-zA-Z;?:@&=+$\\\\.\\\\-_!~*'()%]+[#0-9a-zA-Z/;?:@&=+$\\\\.\\\\-_!~*'()%]*)|(/[#0-9a-zA-Z;?:@&=+$\\\\.\\\\-_!~*'()%]+[#0-9a-zA-Z/;?:@&=+$\\\\.\\\\-_!~*'()%]*))");

    /* JADX INFO: renamed from: _a */
    public T f2100_a;

    public _nb(T t) {
        this.f2100_a = t;
    }

    /* JADX INFO: renamed from: _a */
    public final C1687_p m1002_a() {
        C1687_p c1687_p;
        String str;
        String str2;
        C1687_p c1687_p2 = null;
        if (this.f2100_a == null) {
            return null;
        }
        WeakHashMap<Object, C1687_p> weakHashMap = f2098_b;
        synchronized (weakHashMap) {
            c1687_p = weakHashMap.get(this.f2100_a);
        }
        if (c1687_p != null) {
            return c1687_p;
        }
        _im _imVar = (_im) this;
        C1522_f c1522_f = (C1522_f) this.f2100_a;
        try {
            ArrayList arrayList = new ArrayList();
            String name = "";
            String package_name = "";
            AppInfo appInfo = c1522_f.f894_c;
            if (appInfo != null) {
                name = appInfo.getName() == null ? "" : c1522_f.f894_c.getName();
                package_name = c1522_f.f894_c.getPackage_name() == null ? "" : c1522_f.f894_c.getPackage_name();
                if (c1522_f.f894_c.getIcon_url() != null) {
                    c1522_f.f894_c.getIcon_url();
                }
            }
            String str3 = name;
            String str4 = package_name;
            if (c1522_f.f892_a == 0) {
                str2 = c1522_f.f900_i;
                str = "";
            } else {
                str = c1522_f.f900_i;
                str2 = "";
            }
            String str5 = c1522_f.f895_d;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = str5;
            _kv _kvVarM649_m = c1522_f.m649_m();
            if (_kvVarM649_m != null) {
                arrayList.add(_kvVarM649_m.f1716_a);
            }
            List<_jw> listM644_h = c1522_f.m644_h();
            if (listM644_h != null) {
                Iterator<_jw> it = listM644_h.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().f1547_a);
                }
            }
            String strM640_d = c1522_f.m640_d() == null ? "" : c1522_f.m640_d();
            c1687_p2 = new C1687_p(_imVar.f1407_d.mo1137_t().f2265_h, c1522_f.f893_b, _imVar.f1407_d.getPtgSlotID(), _imVar.f1407_d.mo1140_w(), _imVar.f1407_d.getCodeId(), arrayList, c1522_f.m648_l() == null ? "" : c1522_f.m648_l(), strM640_d, str, str6, str3, str2, str4);
        } catch (Exception unused) {
        }
        if (c1687_p2 != null) {
            WeakHashMap<Object, C1687_p> weakHashMap2 = f2098_b;
            synchronized (weakHashMap2) {
                weakHashMap2.put(this.f2100_a, c1687_p2);
            }
        }
        return c1687_p2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:77:0x0152. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e5  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1684_o m1001_a(HashSet hashSet, int i) {
        Iterator it;
        _aw _awVar;
        HashMap map;
        Iterator it2;
        String str;
        String str2;
        String str3;
        String str4;
        byte b;
        ArrayList arrayList;
        C1687_p c1687_pM1002_a = m1002_a();
        if (hashSet.size() > 0 && c1687_pM1002_a != null) {
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                _aw _awVar2 = (_aw) it3.next();
                if (_awVar2.m425_a()) {
                    ArrayList arrayList2 = _awVar2.f321_a;
                    HashMap map2 = new HashMap();
                    try {
                        Collections.emptyList();
                        it2 = arrayList2.iterator();
                    } catch (Exception e) {
                        e = e;
                        it = it3;
                        _awVar = _awVar2;
                        map = map2;
                    }
                    while (it2.hasNext()) {
                        String str5 = (String) it2.next();
                        Iterator it4 = it2;
                        it = it3;
                        _awVar = _awVar2;
                        HashMap map3 = map2;
                        C1687_p c1687_p = c1687_pM1002_a;
                        String str6 = "appDownloadUrl";
                        switch (str5.hashCode()) {
                            case -1086538152:
                                str = "source";
                                str2 = "desc";
                                str3 = "slotType";
                                str4 = "slotId";
                                b = str5.equals(str3) ? (byte) 3 : (byte) -1;
                                break;
                            case -899454023:
                                str = "source";
                                str2 = "desc";
                                if (str5.equals("slotId")) {
                                    b = 2;
                                    str4 = "slotId";
                                    str3 = "slotType";
                                } else {
                                    str4 = "slotId";
                                    str3 = "slotType";
                                }
                                break;
                            case -896505829:
                                str = "source";
                                if (str5.equals(str)) {
                                    b = 12;
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                str2 = "desc";
                                str3 = "slotType";
                                str4 = "slotId";
                                break;
                            case -841439820:
                                if (str5.equals("consumerAdId")) {
                                    str = "source";
                                    b = 1;
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case -840852400:
                                if (str5.equals("consumerType")) {
                                    b = 5;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case -794136500:
                                if (str5.equals("appName")) {
                                    b = 13;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case -645952689:
                                if (str5.equals("consumerSlotId")) {
                                    b = 4;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case -441921776:
                                if (str5.equals("appPackageName")) {
                                    b = 14;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 2988190:
                                if (str5.equals("adId")) {
                                    str = "source";
                                    b = 0;
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 3079825:
                                if (str5.equals("desc")) {
                                    b = 7;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 110371416:
                                if (str5.equals("title")) {
                                    b = 6;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 122999369:
                                if (str5.equals("landingPageUrl")) {
                                    b = 10;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 629233382:
                                if (str5.equals("deeplink")) {
                                    b = 11;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 940773407:
                                if (str5.equals("mediaId")) {
                                    b = 16;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 1733138150:
                                if (str5.equals("appDownloadUrl")) {
                                    b = 15;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 1916674817:
                                if (str5.equals("imgList")) {
                                    b = 8;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            case 1938508697:
                                if (str5.equals("industryId")) {
                                    b = 9;
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                } else {
                                    str = "source";
                                    str2 = "desc";
                                    str3 = "slotType";
                                    str4 = "slotId";
                                }
                                break;
                            default:
                                str = "source";
                                str2 = "desc";
                                str3 = "slotType";
                                str4 = "slotId";
                                break;
                        }
                        try {
                            switch (b) {
                                case 0:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    str6 = "adId";
                                    map = map3;
                                    try {
                                        map.put(str6, arrayList);
                                        map2 = map;
                                        it2 = it4;
                                        it3 = it;
                                        _awVar2 = _awVar;
                                    } catch (Exception e2) {
                                        e = e2;
                                        e.printStackTrace();
                                        if (!map.isEmpty()) {
                                        }
                                        it3 = it;
                                    }
                                    break;
                                case 1:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str7 = c1687_pM1002_a.f2325_o;
                                    if (str7 != null) {
                                        arrayList.add(str7);
                                    }
                                    str6 = "consumerAdId";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 2:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str8 = c1687_pM1002_a.f2311_a;
                                    if (str8 != null) {
                                        arrayList.add(str8);
                                    }
                                    map = map3;
                                    str6 = str4;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 3:
                                    c1687_pM1002_a = c1687_p;
                                    ArrayList arrayList3 = new ArrayList();
                                    arrayList3.add(String.valueOf(c1687_pM1002_a.f2312_b));
                                    str6 = str3;
                                    arrayList = arrayList3;
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 4:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str9 = c1687_pM1002_a.f2313_c;
                                    if (str9 != null) {
                                        arrayList.add(str9);
                                    }
                                    str6 = "consumerSlotId";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 5:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str10 = c1687_pM1002_a.f2314_d;
                                    if (str10 != null) {
                                        arrayList.add(str10);
                                    }
                                    str6 = "consumerType";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 6:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str11 = c1687_pM1002_a.f2316_f;
                                    if (str11 != null) {
                                        arrayList.add(str11);
                                    }
                                    str6 = "title";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 7:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str12 = c1687_pM1002_a.f2317_g;
                                    if (str12 != null) {
                                        arrayList.add(str12);
                                    }
                                    map = map3;
                                    str6 = str2;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 8:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    List<String> list = c1687_pM1002_a.f2315_e;
                                    if (list != null && !list.isEmpty()) {
                                        for (String str13 : c1687_pM1002_a.f2315_e) {
                                            if (!TextUtils.isEmpty(str13)) {
                                                arrayList.add(str13);
                                            }
                                        }
                                    }
                                    str6 = "imgList";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 9:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str14 = c1687_pM1002_a.f2324_n;
                                    if (str14 != null) {
                                        arrayList.add(str14);
                                    }
                                    str6 = "industryId";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 10:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str15 = c1687_pM1002_a.f2319_i;
                                    if (str15 != null) {
                                        arrayList.add(str15);
                                    }
                                    str6 = "landingPageUrl";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 11:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str16 = c1687_pM1002_a.f2320_j;
                                    if (str16 != null) {
                                        arrayList.add(str16);
                                    }
                                    str6 = "deeplink";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 12:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str17 = c1687_pM1002_a.f2318_h;
                                    if (str17 != null) {
                                        arrayList.add(str17);
                                    }
                                    str6 = str;
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 13:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str18 = c1687_pM1002_a.f2321_k;
                                    if (str18 != null) {
                                        arrayList.add(str18);
                                    }
                                    str6 = "appName";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 14:
                                    c1687_pM1002_a = c1687_p;
                                    arrayList = new ArrayList();
                                    String str19 = c1687_pM1002_a.f2323_m;
                                    if (str19 != null) {
                                        arrayList.add(str19);
                                    }
                                    str6 = "appPackageName";
                                    map = map3;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                case 15:
                                    try {
                                        arrayList = new ArrayList();
                                        c1687_pM1002_a = c1687_p;
                                    } catch (Exception e3) {
                                        e = e3;
                                        c1687_pM1002_a = c1687_p;
                                    }
                                    try {
                                        String str20 = c1687_pM1002_a.f2322_l;
                                        if (str20 != null) {
                                            arrayList.add(str20);
                                        }
                                        map = map3;
                                        map.put(str6, arrayList);
                                        map2 = map;
                                        it2 = it4;
                                        it3 = it;
                                        _awVar2 = _awVar;
                                    } catch (Exception e4) {
                                        e = e4;
                                        map = map3;
                                        e.printStackTrace();
                                        if (!map.isEmpty()) {
                                        }
                                        it3 = it;
                                    }
                                    break;
                                case 16:
                                    arrayList = new ArrayList();
                                    if (PtgAdSdk.getConfig() != null && PtgAdSdk.getConfig().getMediaId() != null) {
                                        arrayList.add(PtgAdSdk.getConfig().getMediaId());
                                    }
                                    str6 = "mediaId";
                                    map = map3;
                                    c1687_pM1002_a = c1687_p;
                                    map.put(str6, arrayList);
                                    map2 = map;
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    break;
                                default:
                                    it2 = it4;
                                    it3 = it;
                                    _awVar2 = _awVar;
                                    map2 = map3;
                                    c1687_pM1002_a = c1687_p;
                                    break;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            map = map3;
                            c1687_pM1002_a = c1687_p;
                        }
                        if (!map.isEmpty()) {
                            _aw _awVar3 = _awVar;
                            Pair pairM898_a = _lq.m898_a(map, _awVar3.f323_c, c1687_pM1002_a, i);
                            if (pairM898_a != null) {
                                StringBuilder sbM779_a = _ib.m779_a(" [Filter] Be intercepted ，because the key contains rule ");
                                sbM779_a.append(_awVar3.f323_c);
                                Logger.m1205e(sbM779_a.toString());
                                return new C1684_o(true, (String) pairM898_a.first);
                            }
                        }
                        it3 = it;
                    }
                    it = it3;
                    _awVar = _awVar2;
                    map = map2;
                    if (!map.isEmpty()) {
                    }
                    it3 = it;
                }
            }
        }
        return new C1684_o(false, null);
    }
}
