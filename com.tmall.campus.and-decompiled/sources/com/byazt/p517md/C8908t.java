package com.byazt.p517md;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.hpr.C8149vf;
import com.byazt.p291bw.C7300dt;
import com.byazt.p291bw.C7303vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p551nt.C9236mg;
import com.byazt.p567om.C9314dt;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p750wq.C10501i;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.md.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VIDEO_INFO_CODE, 15})
public class C8908t {

    /* JADX INFO: renamed from: a */
    public static Comparator<AbstractC10288t> f39478a = null;

    /* JADX INFO: renamed from: dt */
    public static String f39479dt = "KEY_LOAD_SEQ_TIME";

    /* JADX INFO: renamed from: t */
    public static String f39480t = "KEY_LOAD_SEQ";

    /* JADX INFO: renamed from: vf */
    public static Comparator<AbstractC10288t> f39481vf;

    /* JADX INFO: renamed from: a */
    public static boolean m41590a(String str) {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static Comparator<AbstractC10288t> m41598vf() {
        Comparator<AbstractC10288t> comparator = f39481vf;
        return comparator != null ? comparator : m41594t();
    }

    /* JADX INFO: renamed from: a */
    public static Comparator<AbstractC10288t> m41589a() {
        Comparator<AbstractC10288t> comparator = f39478a;
        return comparator != null ? comparator : m41592dt();
    }

    /* JADX INFO: renamed from: t */
    public static Comparator<AbstractC10288t> m41594t() {
        Comparator<AbstractC10288t> comparator = new Comparator<AbstractC10288t>() { // from class: com.byazt.md.t.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(AbstractC10288t abstractC10288t, AbstractC10288t abstractC10288t2) {
                if (abstractC10288t.getCpm() > abstractC10288t2.getCpm()) {
                    return -1;
                }
                if (abstractC10288t.getCpm() < abstractC10288t2.getCpm()) {
                    return 1;
                }
                return (abstractC10288t.getCpm() == abstractC10288t2.getCpm() && abstractC10288t.getAdNetworkPlatformId() == 1) ? -1 : 0;
            }
        };
        f39481vf = comparator;
        return comparator;
    }

    /* JADX INFO: renamed from: dt */
    public static Comparator<AbstractC10288t> m41592dt() {
        Comparator<AbstractC10288t> comparator = new Comparator<AbstractC10288t>() { // from class: com.byazt.md.t.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(AbstractC10288t abstractC10288t, AbstractC10288t abstractC10288t2) {
                if (abstractC10288t.getStrategyCpm() > abstractC10288t2.getStrategyCpm()) {
                    return -1;
                }
                if (abstractC10288t.getStrategyCpm() < abstractC10288t2.getStrategyCpm()) {
                    return 1;
                }
                return (abstractC10288t.getStrategyCpm() == abstractC10288t2.getStrategyCpm() && abstractC10288t.getAdNetworkPlatformId() == 1) ? -1 : 0;
            }
        };
        f39478a = comparator;
        return comparator;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41602vf(List<AbstractC10288t> list, Comparator<AbstractC10288t> comparator) {
        if (comparator == null) {
            C9236mg.m43544vf(list);
        } else {
            C9236mg.m43545vf(list, comparator);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m41597vf(String str, String str2, String str3) {
        return "com.bytedance.msdk.adapter." + C10289vf.m50333vf(str2) + "." + String.format(str, str2, str3);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m41603vf(C9711fo c9711fo) {
        if (c9711fo != null && TextUtils.equals(c9711fo.m46702lg(), MediationConstant.ADN_PANGLE)) {
            return true;
        }
        if (c9711fo != null && C10501i.m51424vf(c9711fo.m46702lg())) {
            return true;
        }
        if (c9711fo == null) {
            return false;
        }
        Function<SparseArray<Object>, Object> functionM36830w = C8149vf.m36815vf().m36830w();
        if (functionM36830w != null) {
            String strM41588a = m41588a(c9711fo);
            String adaperManagerName = C9314dt.getAdaperManagerName(c9711fo.m46702lg());
            if (TextUtils.isEmpty(strM41588a)) {
                return false;
            }
            C7715vf c7715vfM33669vf = C7715vf.m33669vf();
            c7715vfM33669vf.m33678vf(AVMDLDataLoader.KeyIsLiveMobileUploadAllow, strM41588a);
            c7715vfM33669vf.m33678vf(8560, adaperManagerName);
            c7715vfM33669vf.m33676vf(-99999987, 8229);
            c7715vfM33669vf.m33677vf(-99999985, Boolean.class);
            return ((Boolean) functionM36830w.apply(c7715vfM33669vf.m33673a().sparseArray())).booleanValue();
        }
        C8651a.m40000a(MediationConstant.TAG, "load ad check class loader is null ");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m41588a(C9711fo c9711fo) {
        String str;
        String str2 = "";
        if (c9711fo == null) {
            return "";
        }
        String strM46702lg = c9711fo.m46702lg();
        strM46702lg.hashCode();
        switch (strM46702lg) {
            case "klevin":
                str = "com.bytedance.msdk.adapter.klevin.Klevin";
                break;
            case "pangle":
                str = "com.bytedance.msdk.adapter.pangle_csjm.Pangle";
                break;
            case "sigmob":
                str = "com.bytedance.msdk.adapter.sigmob.Sigmob";
                break;
            case "xiaomi":
                str = "com.bytedance.msdk.adapter.xiaomi.Xiaomi";
                break;
            case "ks":
                str = "com.bytedance.msdk.adapter.ks.Ks";
                break;
            case "gdt":
                str = "com.bytedance.msdk.adapter.gdt.Gdt";
                break;
            case "baidu":
                str = "com.bytedance.msdk.adapter.baidu.Baidu";
                break;
            case "unity":
                str = "com.bytedance.msdk.adapter.unity.Unity";
                break;
            case "mintegral":
                str = "com.bytedance.msdk.adapter.mintegral.Mintegral";
                break;
            default:
                str = "";
                break;
        }
        int iM46729w = c9711fo.m46729w();
        switch (c9711fo.m46699ju()) {
            case 1:
                str2 = "BannerLoader";
                break;
            case 2:
                str2 = "InterstitialLoader";
                break;
            case 3:
                str2 = "SplashLoader";
                break;
            case 5:
                str2 = "NativeLoader";
                if (iM46729w != 4) {
                    if (iM46729w == 5) {
                        str2 = "DrawLoader";
                        break;
                    } else if (iM46729w == 3) {
                    }
                }
                break;
            case 7:
                str2 = "RewardLoader";
                if (iM46729w != 6) {
                    if (iM46729w == 7) {
                        str2 = "FullVideoLoader";
                    } else if (iM46729w == 8) {
                        str2 = "InterstitialLoader";
                    }
                }
                break;
            case 8:
                str2 = "FullVideoLoader";
                break;
            case 10:
                if (iM46729w == 1) {
                    str2 = "InterstitialLoader";
                } else if (iM46729w == 2) {
                    str2 = "FullVideoLoader";
                }
                break;
        }
        return str + str2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m41596vf(String str) {
        return !TextUtils.isEmpty(str) ? str.substring(0, 1).toUpperCase().concat(str.substring(1).toLowerCase()) : str;
    }

    /* JADX INFO: renamed from: i */
    public static String m41593i() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: vf */
    public static C9711fo m41595vf(String str, String str2, int i, int i2) {
        C9711fo c9711fo = new C9711fo();
        c9711fo.m46718t(str2);
        c9711fo.m46697i(str);
        c9711fo.m46688fo(0);
        c9711fo.m46706mj("0");
        c9711fo.m46676a("1");
        c9711fo.m46739z(i);
        c9711fo.m46701l(i2);
        c9711fo.m46691g(3);
        c9711fo.m46727vf("%1$s%2$sAdapter");
        return c9711fo;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m41604vf(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    /* JADX INFO: renamed from: w */
    public static int m41605w() {
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(C8157vf.m36867l().m36892ju(), "gm_tt_ad_mediation_sdk_sp");
        long j = interfaceC10751tM52709vf.getLong(f39479dt, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM41604vf = m41604vf(new Date(j), new Date(jCurrentTimeMillis));
        interfaceC10751tM52709vf.put(f39479dt, jCurrentTimeMillis);
        int i = (zM41604vf ? interfaceC10751tM52709vf.getInt(f39480t, 0) : 0) + 1;
        interfaceC10751tM52709vf.put(f39480t, i);
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m41599vf(C7303vf c7303vf, C9711fo c9711fo) {
        if (!C8155a.m36855a().m41462b() || c7303vf == null || c9711fo == null) {
            return;
        }
        if (820001 == c7303vf.f30746vf) {
            C7300dt.m30557vf(C8155a.getContext(), String.format("error_adn:%1$s no ads，please check ad network", c9711fo.m46680cz()));
        } else {
            C7300dt.m30557vf(C8155a.getContext(), String.format("test error_adn:%1$s  error_slot_id: %2$s  error_code:%3$d  error_message:%4$s", c9711fo.m46680cz(), c9711fo.m46698jq(), Integer.valueOf(c7303vf.f30745t), c7303vf.f30743dt));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41600vf(String str, C9711fo c9711fo, AbstractC10288t abstractC10288t) {
        if (C8155a.m36855a().m41462b() && c9711fo != null && m41591a(str, abstractC10288t)) {
            C7300dt.m30557vf(C8155a.getContext(), String.format("fill_suceess ,test_adn:%1$s,slot_id : %2$s", c9711fo.m46702lg(), Integer.valueOf(c9711fo.m46720tn())));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m41601vf(String str, AbstractC10288t abstractC10288t) {
        if (C8155a.m36855a().m41462b() && abstractC10288t != null && m41591a(str, abstractC10288t)) {
            C7300dt.m30557vf(C8155a.getContext(), String.format("test_suceess ,test_adn:%1$s,slot_id : %2$s", C10289vf.m50330vf(abstractC10288t.getAdNetworkPlatformId()), abstractC10288t.getAdNetworkSlotId()));
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m41591a(String str, AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null) {
            return false;
        }
        C9709a c9709aM41518vf = C8155a.m36855a().m41518vf(str, abstractC10288t.getAdType(), 101);
        return C8155a.m36855a().m41459a(str, abstractC10288t.getAdType()) && c9709aM41518vf != null && c9709aM41518vf.m46594fj() != null && c9709aM41518vf.m46594fj().size() > 0 && c9709aM41518vf.m46664yz() != null && c9709aM41518vf.m46664yz().size() > 0;
    }
}
