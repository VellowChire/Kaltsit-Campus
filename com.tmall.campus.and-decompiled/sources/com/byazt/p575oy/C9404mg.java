package com.byazt.p575oy;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.bhf.C7231w;
import com.byazt.dvn.C7576vf;
import com.byazt.evl.C7715vf;
import com.byazt.kql.C8684a;
import com.byazt.kql.C8685dt;
import com.byazt.kql.C8687mj;
import com.byazt.p364fe.C7762a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p509ls.C8865vf;
import com.byazt.p565ok.C9311vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.C10182i;
import com.byazt.p744wk.C10460dt;
import com.byazt.p744wk.C10461g;
import com.byazt.p744wk.C10462i;
import com.byazt.p744wk.C10463mj;
import com.byazt.p744wk.C10464t;
import com.byazt.p744wk.C10466w;
import com.byazt.p744wk.C10467y;
import com.byazt.p817zn.C11149yz;
import com.byazt.qrv.C9655a;
import com.byazt.qrv.C9656dt;
import com.byazt.qrv.C9657i;
import com.byazt.qrv.C9658mj;
import com.byazt.qrv.C9659t;
import com.byazt.qrv.C9660vf;
import com.byazt.qrv.C9661w;
import com.byazt.tby.C10099vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.oy.mg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 1719})
public class C9404mg implements Function<SparseArray<Object>, Object> {
    public static final String GET_CONFIG_TIME_OUT_MSG = "配置未加载完成，请稍后2-5秒请求广告（修改建议：适当将请求非开屏类型广告的时机往后移）";
    public static final String NOT_INIT_TIPS_MSG = "please exec TTAdSdk.init and TTAdSdk.start before load ad";
    public static final String UNKNOWN_ERR_MSG = "未知异常";

    /* JADX INFO: renamed from: vf */
    public volatile Context f41854vf;

    public C9404mg(Context context) {
        this.f41854vf = (context == null ? C9390c.getContext() : context).getApplicationContext();
    }

    public void loadFeedAd(C7762a c7762a, C9659t c9659t) {
        C7576vf.m32415dt().m36801vf(5, c7762a, c9659t);
    }

    public void loadStream(C7762a c7762a, C9659t c9659t) {
        C9311vf.m43991dt().m36801vf(6, c7762a, c9659t);
    }

    public void loadDrawFeedAd(C7762a c7762a, C9655a c9655a) {
        C10099vf.m49121dt().m36801vf(9, c7762a, c9655a);
    }

    public void loadNativeAd(int i, C7762a c7762a, C9657i c9657i) {
        C8865vf.m41264dt().m36801vf(i, c7762a, c9657i);
    }

    public void loadSplashAd(C7762a c7762a, C9660vf c9660vf, int i) {
        C7231w.m29746vf(getContext()).m29803vf(c7762a, c9660vf, i);
    }

    public void loadRewardVideoAd(C7762a c7762a, C9658mj c9658mj) {
        C8687mj.m40272vf().m40285vf(c7762a, new C8685dt(c9658mj));
    }

    public void loadFullScreenVideoAd(C7762a c7762a, C9656dt c9656dt) {
        C8684a.m40251vf().m40285vf(c7762a, new C8685dt(c9656dt));
    }

    public void loadNativeExpressAd(C7762a c7762a, C9661w c9661w) {
        C7576vf.m32415dt().m36800vf(5, c7762a, c9661w);
    }

    public void loadExpressDrawFeedAd(C7762a c7762a, C9661w c9661w) {
        C10099vf.m49121dt().m36800vf(9, c7762a, c9661w);
    }

    public void loadBannerExpressAd(C7762a c7762a, C9661w c9661w) {
        C8865vf.m41264dt().m36800vf(1, c7762a, c9661w);
    }

    public static boolean checkExpressAdParamValid(C7762a c7762a, boolean z) {
        if (c7762a == null) {
            return false;
        }
        return (z && !C9390c.m44357a().m52271g(c7762a.mo28810dt())) || c7762a.mo28830y() > 0.0f;
    }

    public static boolean canMultiThreadLoad() {
        return AdSdkInitializerHolder.isSdkInitSuccess();
    }

    public static void execLoadAd(AbstractRunnableC10183mj abstractRunnableC10183mj, int i) {
        if (canMultiThreadLoad()) {
            C10182i.m49722dt(abstractRunnableC10183mj);
        } else {
            C10181g.f45999a.m49697l().execute(abstractRunnableC10183mj);
        }
    }

    private Context getContext() {
        if (this.f41854vf == null) {
            this.f41854vf = C9390c.getContext();
        }
        return this.f41854vf;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            C8826qa.m41126t("apply->load with null ->SparseArray");
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999982);
        Function<SparseArray<Object>, Object> function = (Function) pluginValueSetM33673a.objectValue(1, Function.class);
        if (function == null) {
            C8826qa.m41126t("apply->load with null callback");
            return null;
        }
        loadAdByType(iIntValue, pluginValueSetM33673a, function);
        return null;
    }

    public void loadAdByType(int i, PluginValueSet pluginValueSet, Function<SparseArray<Object>, Object> function) {
        C7715vf c7715vfM33672vf = C7715vf.m33672vf(pluginValueSet);
        c7715vfM33672vf.m33676vf(1, 0);
        PluginValueSet pluginValueSetM33673a = c7715vfM33672vf.m33673a();
        if (i == 1) {
            boolean zBooleanValue = pluginValueSetM33673a.booleanValue(2);
            C7762a c7762aM54698vf = C11149yz.m54698vf(i, pluginValueSetM33673a);
            if (zBooleanValue) {
                loadBannerExpressAd(c7762aM54698vf, new C10467y(function));
                return;
            } else {
                loadNativeAd(i, c7762aM54698vf, new C10463mj(function));
                return;
            }
        }
        if (i == 3) {
            loadSplashAd(C11149yz.m54698vf(3, pluginValueSetM33673a), new C10464t(function), pluginValueSetM33673a.intValue(3));
            return;
        }
        switch (i) {
            case 5:
                boolean zBooleanValue2 = pluginValueSetM33673a.booleanValue(2);
                C7762a c7762aM54698vf2 = C11149yz.m54698vf(i, pluginValueSetM33673a);
                if (zBooleanValue2) {
                    loadNativeExpressAd(c7762aM54698vf2, new C10467y(function));
                } else {
                    loadFeedAd(c7762aM54698vf2, new C10462i(function));
                }
                break;
            case 6:
                loadStream(C11149yz.m54698vf(6, pluginValueSetM33673a), new C10462i(function));
                break;
            case 7:
                loadRewardVideoAd(C11149yz.m54698vf(7, pluginValueSetM33673a), new C10461g(function));
                break;
            case 8:
                loadFullScreenVideoAd(C11149yz.m54698vf(8, pluginValueSetM33673a), new C10466w(function));
                break;
            case 9:
                boolean zBooleanValue3 = pluginValueSetM33673a.booleanValue(2);
                C7762a c7762aM54698vf3 = C11149yz.m54698vf(9, pluginValueSetM33673a);
                if (zBooleanValue3) {
                    loadExpressDrawFeedAd(c7762aM54698vf3, new C10467y(function));
                } else {
                    loadDrawFeedAd(c7762aM54698vf3, new C10460dt(function));
                }
                break;
        }
    }
}
