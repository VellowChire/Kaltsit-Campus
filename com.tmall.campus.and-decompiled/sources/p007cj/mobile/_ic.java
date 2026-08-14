package p007cj.mobile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p007cj.mobile.adsdk.lib.utils.C1974_b;

/* JADX INFO: loaded from: classes.dex */
public final class _ic {

    /* JADX INFO: renamed from: _f */
    public static final _ic f1384_f = new _ic();

    /* JADX INFO: renamed from: _a */
    public String f1385_a;

    /* JADX INFO: renamed from: _b */
    public _cf f1386_b;

    /* JADX INFO: renamed from: _c */
    public final HashSet f1387_c = new HashSet();

    /* JADX INFO: renamed from: _d */
    public final HashSet f1388_d = new HashSet();

    /* JADX INFO: renamed from: _e */
    public final List<String> f1389_e;

    public _ic() {
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.f1389_e = listSynchronizedList;
        try {
            this.f1385_a = _mx.m983_a(C1974_b.m1228_b() ? "00979F7BC04A154091C9422161B0C669F65A3EE17B4B755BF795818C7702F4D93772635CA5E9987004F19EFC9263B4F8" : "F686689BB8B16AAB6A337783476ECBDD00E9789D51E7E6DCAAD57E6D172A201155FFAB147B9200601406D3C5EB67127B");
            listSynchronizedList.add(_mx.m983_a("CF16D7C409442D5043CAAB5E482AF347"));
            listSynchronizedList.add(_mx.m983_a("917D546F1EEFC5756AE36A48E447EC12"));
            listSynchronizedList.add(_mx.m983_a("D380B4E678C59CE14E8147F8750731CD30470B1E1FE7878DE8D29CF374BFF540"));
            listSynchronizedList.add(_mx.m983_a("90E3E72B49807255FD1B01716CB6BB9C3680F706561F9D3D2ED991B4A54916D6"));
        } catch (Exception unused) {
        }
    }
}
