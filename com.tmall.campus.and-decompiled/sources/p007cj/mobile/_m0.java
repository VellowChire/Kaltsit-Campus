package p007cj.mobile;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.PtgRewardConstant;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.core.net.C1936_a;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _m0 {

    /* JADX INFO: renamed from: _a */
    public static final AtomicBoolean f1845_a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _b */
    public static final AtomicBoolean f1846_b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: cj.mobile._m0$_a */
    public class C1647_a implements _e7 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Handler f1847_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ Runnable f1848_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ _b4 f1849_c;

        /* JADX INFO: renamed from: cj.mobile._m0$_a$_a */
        public class _a implements Runnable {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ int f1850_a;

            /* JADX INFO: renamed from: _b */
            public final /* synthetic */ String f1851_b;

            public _a(int i, String str) {
                this.f1850_a = i;
                this.f1851_b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.f1850_a == 0 || TextUtils.isEmpty(this.f1851_b)) {
                    _b4 _b4Var = C1647_a.this.f1849_c;
                    if (_b4Var != null) {
                        AdErrorImpl adErrorImpl = new AdErrorImpl();
                        PtgRewardConstant.ServerErr serverErr = PtgRewardConstant.ServerErr.ERR_SERVER;
                        adErrorImpl.f2470_a = serverErr.getCode();
                        adErrorImpl.f2471_b = serverErr.getMsg();
                        _b4Var.onError(adErrorImpl);
                        return;
                    }
                    return;
                }
                try {
                    boolean zOptBoolean = new JSONObject(this.f1851_b).optBoolean("isValid", false);
                    _b4 _b4Var2 = C1647_a.this.f1849_c;
                    if (_b4Var2 != null) {
                        _b4Var2.mo369_a(Boolean.valueOf(zOptBoolean));
                    }
                } catch (Exception e) {
                    _b4 _b4Var3 = C1647_a.this.f1849_c;
                    if (_b4Var3 != null) {
                        AdErrorImpl adErrorImpl2 = new AdErrorImpl();
                        PtgRewardConstant.ServerErr serverErr2 = PtgRewardConstant.ServerErr.ERR_PAR;
                        adErrorImpl2.f2470_a = serverErr2.getCode();
                        adErrorImpl2.f2471_b = serverErr2.getMsg() + " : " + e.getMessage();
                        _b4Var3.onError(adErrorImpl2);
                    }
                }
            }
        }

        public C1647_a(Handler handler, _lz _lzVar, _b4 _b4Var) {
            this.f1847_a = handler;
            this.f1848_b = _lzVar;
            this.f1849_c = _b4Var;
        }

        @Override // p007cj.mobile._e7
        /* JADX INFO: renamed from: _a */
        public final void mo597_a(C1936_a c1936_a) {
        }

        @Override // p007cj.mobile._e7
        /* JADX INFO: renamed from: _a */
        public final void mo598_a(C1936_a c1936_a, int i, String str) {
            _m0.f1845_a.set(false);
            this.f1847_a.removeCallbacks(this.f1848_b);
            if (_m0.f1846_b.get()) {
                return;
            }
            C1976_d.m1231_c(new _a(i, str));
        }
    }

    /* JADX INFO: renamed from: _a */
    public static String m919_a(String str, LinkedHashMap linkedHashMap) {
        StringBuilder sb = new StringBuilder(str);
        if (!linkedHashMap.isEmpty()) {
            String str2 = str.contains("?") ? str.endsWith("?") ? "" : "&" : "?";
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                sb.append(str2);
                sb.append(C1973_a.m1218_b((String) entry.getKey()));
                sb.append(C3734a.f5362h);
                sb.append(C1973_a.m1218_b((String) entry.getValue()));
                str2 = "&";
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: _a */
    public static LinkedHashMap m920_a(AdSlot adSlot, String str, int i) {
        String mediaSecret = PtgAdSdk.getConfig().getMediaSecret();
        String mediaId = PtgAdSdk.getConfig().getMediaId();
        String ptgSlotID = adSlot.getPtgSlotID();
        String userID = adSlot.getUserID();
        String strMo1130_l = adSlot.mo1130_l();
        String mediaExtra = adSlot.getMediaExtra();
        String string = mediaSecret + SymbolExpUtil.SYMBOL_COLON + strMo1130_l;
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(string.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            string = sb.toString();
        } catch (Exception unused) {
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(_m2.m938_a("1"), userID);
        linkedHashMap.put(_m2.m938_a("2"), strMo1130_l);
        linkedHashMap.put(_m2.m938_a("3"), str);
        linkedHashMap.put(_m2.m938_a("4"), String.valueOf(i));
        linkedHashMap.put(_m2.m938_a("5"), mediaExtra);
        linkedHashMap.put(_m2.m938_a("6"), string);
        linkedHashMap.put(_m2.m938_a("7"), mediaId);
        linkedHashMap.put(_m2.m938_a("8"), ptgSlotID);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: _a */
    public static void m921_a(String str, AdSlot adSlot, String str2, int i, _b4<Boolean> _b4Var) {
        String strM919_a;
        if (f1845_a.get()) {
            return;
        }
        if (-1 == _gx.m727_b(PtgAdSdk.getContext())) {
            AdErrorImpl adErrorImpl = new AdErrorImpl();
            PtgRewardConstant.ServerErr serverErr = PtgRewardConstant.ServerErr.ERR_NET;
            adErrorImpl.f2470_a = serverErr.getCode();
            adErrorImpl.f2471_b = serverErr.getMsg();
            _b4Var.onError(adErrorImpl);
            return;
        }
        if (!TextUtils.isEmpty(str) && adSlot != null) {
            try {
                strM919_a = m919_a(str, m920_a(adSlot, str2, i));
            } catch (Exception e) {
                AdErrorImpl adErrorImpl2 = new AdErrorImpl();
                PtgRewardConstant.ServerErr serverErr2 = PtgRewardConstant.ServerErr.ERR_PARAMS;
                adErrorImpl2.f2470_a = serverErr2.getCode();
                adErrorImpl2.f2471_b = serverErr2.getMsg() + " : " + e.getMessage();
                _b4Var.onError(adErrorImpl2);
                strM919_a = "";
            }
            if (TextUtils.isEmpty(strM919_a)) {
                return;
            }
            Handler handler = new Handler(Looper.getMainLooper());
            _lz _lzVar = new _lz(new WeakReference(_b4Var));
            handler.postDelayed(_lzVar, C3774b.f5560a);
            f1845_a.set(true);
            C1647_a c1647_a = new C1647_a(handler, _lzVar, _b4Var);
            NetUtils.C1935_f c1935_f = NetUtils.f2476_a;
            C1936_a c1936_a = new C1936_a(strM919_a);
            c1936_a.f2488_d = "GET";
            c1936_a.f2492_h = c1647_a;
            NetUtils.f2477_b.offer(c1936_a);
            return;
        }
        AdErrorImpl adErrorImpl3 = new AdErrorImpl();
        PtgRewardConstant.ServerErr serverErr3 = PtgRewardConstant.ServerErr.ERR_BODY;
        adErrorImpl3.f2470_a = serverErr3.getCode();
        adErrorImpl3.f2471_b = serverErr3.getMsg();
        _b4Var.onError(adErrorImpl3);
    }
}
