package com.kwad.sdk.core.config;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.ksad.annotation.invoker.ForInvoker;
import com.kwad.components.p890ad.feed.p909a.C13106a;
import com.kwad.components.p890ad.fullscreen.p910a.C13137a;
import com.kwad.components.p890ad.interstitial.p922b.C13181a;
import com.kwad.components.p890ad.p907e.C13100a;
import com.kwad.components.p890ad.reward.p938a.C13255a;
import com.kwad.components.p890ad.splashscreen.p967b.C13488a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.config.item.AbstractC14971b;
import com.kwad.sdk.core.config.item.C14973d;
import com.kwad.sdk.core.config.item.C14974e;
import com.kwad.sdk.core.config.item.C14975f;
import com.kwad.sdk.core.config.item.C14976g;
import com.kwad.sdk.core.config.item.C14981l;
import com.kwad.sdk.core.config.item.C14985p;
import com.kwad.sdk.core.config.item.C14988s;
import com.kwad.sdk.core.network.idc.p1124a.C15092b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1118h.C15045a;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15621i;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14969e {
    private static volatile SdkConfigData aQW;
    private static final AtomicBoolean aQV = new AtomicBoolean(false);
    private static final Object mLock = new Object();

    /* JADX INFO: renamed from: Fs */
    public static boolean m68096Fs() {
        return false;
    }

    /* JADX INFO: renamed from: Ju */
    public static boolean m68143Ju() {
        return true;
    }

    /* JADX INFO: renamed from: Jj */
    public static boolean m68132Jj() {
        return C14967c.aNk.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: Jk */
    public static int m68133Jk() {
        return C14967c.aNl.getValue().intValue();
    }

    /* JADX INFO: renamed from: Jl */
    public static int m68134Jl() {
        return C14967c.aNm.getValue().intValue();
    }

    /* JADX INFO: renamed from: Jm */
    public static boolean m68135Jm() {
        return C14967c.aNo.getValue().intValue() > 0;
    }

    /* JADX INFO: renamed from: Jn */
    public static boolean m68136Jn() {
        return C14967c.aNm.getValue().intValue() == 2;
    }

    /* JADX INFO: renamed from: Jo */
    public static int m68137Jo() {
        return C14967c.aNn.getValue().intValue();
    }

    /* JADX INFO: renamed from: Jp */
    public static boolean m68138Jp() {
        return C14967c.aNs.getValue().intValue() > 0;
    }

    /* JADX INFO: renamed from: Jq */
    public static boolean m68139Jq() {
        return C14967c.aNt.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: Jr */
    public static int m68140Jr() {
        return C14967c.aNs.getValue().intValue();
    }

    /* JADX INFO: renamed from: FS */
    public static int m68090FS() {
        if (aQW != null) {
            return aQW.goodIdcThresholdMs;
        }
        return 200;
    }

    @WorkerThread
    /* JADX INFO: renamed from: bN */
    public static synchronized void m68214bN(Context context) {
        AtomicBoolean atomicBoolean = aQV;
        if (atomicBoolean.get()) {
            return;
        }
        C14994c.m68247d("SdkConfigManager", "loadCache");
        C14967c.init();
        m68141Js();
        C14966b.m68075bM(context);
        m68124JS();
        atomicBoolean.set(true);
    }

    public static boolean isLoaded() {
        return aQV.get();
    }

    @ForInvoker(methodId = "initConfigList")
    /* JADX INFO: renamed from: Js */
    private static void m68141Js() {
        C13100a.init();
        C13106a.init();
        C13137a.init();
        C13181a.init();
        C13255a.init();
        C13488a.init();
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m68212b(@NonNull AbstractC14971b<T> abstractC14971b) {
        if (!isLoaded()) {
            final Context contextM70651Ud = ServiceProvider.m70651Ud();
            C14966b.m68070a(contextM70651Ud, abstractC14971b);
            C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.config.e.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14969e.m68214bN(contextM70651Ud);
                }
            });
        }
        T value = abstractC14971b.getValue();
        return value != null ? value : abstractC14971b.m68224Lc();
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m68209a(C14975f c14975f) {
        JSONObject jSONObject = (JSONObject) m68212b(c14975f);
        return jSONObject != null ? jSONObject : c14975f.m68224Lc();
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m68208a(C14974e c14974e) {
        JSONObject jSONObject = (JSONObject) m68212b(c14974e);
        return jSONObject != null ? jSONObject : c14974e.m68224Lc();
    }

    /* JADX INFO: renamed from: cR */
    public static int m68216cR(String str) {
        Integer value = C14967c.aNQ.getValue(str);
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m68205a(C14981l c14981l) {
        Integer numM68224Lc = (Integer) m68212b((AbstractC14971b) c14981l);
        if (numM68224Lc == null) {
            numM68224Lc = c14981l.m68224Lc();
        }
        return numM68224Lc.intValue();
    }

    /* JADX INFO: renamed from: a */
    public static long m68206a(C14985p c14985p) {
        Long lM68224Lc = (Long) m68212b(c14985p);
        if (lM68224Lc == null) {
            lM68224Lc = c14985p.m68224Lc();
        }
        return lM68224Lc.longValue();
    }

    /* JADX INFO: renamed from: a */
    public static double m68204a(C14976g c14976g) {
        Double dM68224Lc = (Double) m68212b(c14976g);
        if (dM68224Lc == null) {
            dM68224Lc = c14976g.m68224Lc();
        }
        return dM68224Lc.doubleValue();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m68210a(C14973d c14973d) {
        Boolean boolM68224Lc = (Boolean) m68212b(c14973d);
        if (boolM68224Lc == null) {
            boolM68224Lc = c14973d.m68224Lc();
        }
        return boolM68224Lc.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m68213b(C14981l c14981l) {
        Integer num = (Integer) m68212b((AbstractC14971b) c14981l);
        return num != null ? num.intValue() > 0 : c14981l.m68224Lc().intValue() > 0;
    }

    /* JADX INFO: renamed from: a */
    public static String m68207a(C14988s c14988s) {
        String str = (String) m68212b(c14988s);
        return str != null ? str : c14988s.m68224Lc();
    }

    /* JADX INFO: renamed from: R */
    public static String m68203R(String str, String str2) {
        if (C15592br.isNullString(str)) {
            return str2;
        }
        JSONObject abConfig = m68124JS().getAbConfig();
        if (abConfig != null && abConfig.has(str)) {
            return abConfig.optString(str);
        }
        JSONObject appConfig = m68124JS().getAppConfig();
        if (appConfig != null && appConfig.has(str)) {
            return appConfig.optString(str);
        }
        JSONObject adxConfig = m68124JS().getAdxConfig();
        return (adxConfig == null || !adxConfig.has(str)) ? str2 : adxConfig.optString(str);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m68218f(String str, boolean z) {
        if (C15592br.isNullString(str)) {
            return z;
        }
        JSONObject abConfig = m68124JS().getAbConfig();
        if (abConfig != null && abConfig.has(str)) {
            return abConfig.optBoolean(str);
        }
        JSONObject appConfig = m68124JS().getAppConfig();
        if (appConfig != null && appConfig.has(str)) {
            return appConfig.optBoolean(str);
        }
        JSONObject adxConfig = m68124JS().getAdxConfig();
        return (adxConfig == null || !adxConfig.has(str)) ? z : adxConfig.optBoolean(str);
    }

    /* JADX INFO: renamed from: FL */
    public static List<String> m68084FL() {
        return C14967c.aNI.getValue();
    }

    /* JADX INFO: renamed from: Jt */
    public static List<String> m68142Jt() {
        return C14967c.aNK.getValue();
    }

    /* JADX INFO: renamed from: Fr */
    public static int m68095Fr() {
        return C14967c.aNa.getValue().intValue();
    }

    @NonNull
    /* JADX INFO: renamed from: Jv */
    public static List<String> m68144Jv() {
        return C14967c.aNJ.getValue();
    }

    /* JADX INFO: renamed from: Jw */
    public static int m68145Jw() {
        return C14967c.aPl.getValue().intValue();
    }

    /* JADX INFO: renamed from: Jx */
    public static int m68146Jx() {
        return C14967c.aPm.getValue().intValue();
    }

    /* JADX INFO: renamed from: Jy */
    public static String m68147Jy() {
        return C14967c.aNE.getValue();
    }

    /* JADX INFO: renamed from: Jz */
    public static String m68148Jz() {
        return C14967c.aNF.getValue();
    }

    /* JADX INFO: renamed from: JA */
    public static boolean m68106JA() {
        return C14967c.aNg.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: JB */
    public static int m68107JB() {
        return C14967c.aNh.getValue().intValue();
    }

    /* JADX INFO: renamed from: JC */
    public static boolean m68108JC() {
        return C14967c.aNi.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: JD */
    public static int m68109JD() {
        return C14967c.aNj.getValue().intValue();
    }

    /* JADX INFO: renamed from: Ft */
    public static boolean m68097Ft() {
        C14513d.m67002f(DevelopMangerComponents.class);
        return C14967c.aNf.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: JE */
    public static int m68110JE() {
        return C14967c.aNT.getValue().intValue();
    }

    /* JADX INFO: renamed from: JF */
    public static int m68111JF() {
        return C14967c.aNU.getValue().intValue();
    }

    /* JADX INFO: renamed from: JG */
    public static int m68112JG() {
        return C14967c.aNV.getValue().intValue();
    }

    /* JADX INFO: renamed from: JH */
    public static long m68113JH() {
        return ((long) C14967c.aNW.getValue().intValue()) * 60000;
    }

    /* JADX INFO: renamed from: FI */
    public static boolean m68081FI() {
        return C14967c.aOb.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: FF */
    public static boolean m68079FF() {
        return C14967c.aOc.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: FH */
    public static boolean m68080FH() {
        return C14967c.aOd.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: ao */
    public static boolean m68211ao(long j) {
        return (j & C14967c.aNz.getValue().longValue()) != 0;
    }

    /* JADX INFO: renamed from: JI */
    public static boolean m68114JI() {
        return C14967c.aOf.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: JJ */
    public static boolean m68115JJ() {
        return C14967c.aOg.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: FJ */
    public static String m68082FJ() {
        return C14967c.aOp.getImei();
    }

    /* JADX INFO: renamed from: FK */
    public static String m68083FK() {
        return C14967c.aOp.getOaid();
    }

    /* JADX INFO: renamed from: JK */
    public static int m68116JK() {
        return C14967c.aOn.getValue().intValue();
    }

    /* JADX INFO: renamed from: JL */
    public static boolean m68117JL() {
        return C14967c.aOo.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: JM */
    public static boolean m68118JM() {
        return C15045a.m68521Oy();
    }

    /* JADX INFO: renamed from: JN */
    public static boolean m68119JN() {
        return m68210a(C14967c.aOu);
    }

    /* JADX INFO: renamed from: JO */
    public static boolean m68120JO() {
        return !C14967c.aOv.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: JP */
    public static boolean m68121JP() {
        return m68210a(C14967c.aOt);
    }

    /* JADX INFO: renamed from: JQ */
    public static boolean m68122JQ() {
        return C14967c.aOx.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: JR */
    public static int m68123JR() {
        return C14967c.aOy.getValue().intValue();
    }

    @NonNull
    /* JADX INFO: renamed from: JS */
    public static SdkConfigData m68124JS() {
        if (aQW != null) {
            return aQW;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C14994c.m68247d("SdkConfigManager", "getSdkConfigData is ui thread");
            aQW = m68125JT();
        } else {
            synchronized (mLock) {
                try {
                    if (aQW == null) {
                        return m68125JT();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return aQW;
    }

    /* JADX INFO: renamed from: JT */
    private static SdkConfigData m68125JT() {
        aQW = new SdkConfigData();
        String strM70940dw = C15554ai.m70940dw(ServiceProvider.m70651Ud());
        if (!TextUtils.isEmpty(strM70940dw)) {
            try {
                aQW.parseJson(new JSONObject(strM70940dw));
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        } else {
            C14994c.m68247d("SdkConfigManager", "configCache is empty");
        }
        return aQW;
    }

    /* JADX INFO: renamed from: f */
    public static void m68217f(@NonNull SdkConfigData sdkConfigData) {
        synchronized (mLock) {
            aQW = sdkConfigData;
        }
    }

    /* JADX INFO: renamed from: JU */
    public static boolean m68126JU() {
        return C14967c.aNu.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: JV */
    public static boolean m68127JV() {
        return C14967c.aNv.getValue().intValue() == 1;
    }

    @Deprecated
    /* JADX INFO: renamed from: Ga */
    public static int m68098Ga() {
        return C14967c.aNx.getValue().intValue();
    }

    /* JADX INFO: renamed from: JW */
    public static boolean m68128JW() {
        return C14967c.aNy.getValue().booleanValue();
    }

    public static String getUserAgent() {
        return C14967c.aOD.getValue();
    }

    /* JADX INFO: renamed from: FM */
    public static boolean m68085FM() {
        return C14967c.aOB.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: FN */
    public static boolean m68086FN() {
        return C14967c.aOC.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: JX */
    public static boolean m68129JX() {
        return C14967c.aPa.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: FO */
    public static boolean m68087FO() {
        return C14967c.aOE.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: JY */
    public static int m68130JY() {
        return C14967c.aNw.getValue().intValue();
    }

    /* JADX INFO: renamed from: JZ */
    public static int m68131JZ() {
        return C14967c.aOG.getValue().intValue();
    }

    /* JADX INFO: renamed from: Ka */
    public static int m68175Ka() {
        return C14967c.aOF.getValue().intValue();
    }

    /* JADX INFO: renamed from: Kb */
    public static boolean m68176Kb() {
        return C14967c.aOH.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: FU */
    public static double m68092FU() {
        return C14967c.aOM.getValue().floatValue();
    }

    /* JADX INFO: renamed from: Kc */
    public static boolean m68177Kc() {
        return C14967c.aOI.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Kd */
    public static float m68178Kd() {
        float fFloatValue = C14967c.aOJ.getValue().floatValue();
        if (fFloatValue <= 0.0f || fFloatValue > 1.0f) {
            return 0.3f;
        }
        return fFloatValue;
    }

    /* JADX INFO: renamed from: Ke */
    public static float m68179Ke() {
        return C14967c.aOL.getValue().floatValue();
    }

    /* JADX INFO: renamed from: Kf */
    public static float m68180Kf() {
        return C14967c.aOK.getValue().floatValue();
    }

    /* JADX INFO: renamed from: Kg */
    public static boolean m68181Kg() {
        return C14967c.aON.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: hO */
    public static boolean m68219hO() {
        return C14967c.aOQ.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Kh */
    public static boolean m68182Kh() {
        return C14967c.aOR.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Ki */
    public static boolean m68183Ki() {
        return C14967c.aOS.getValue().intValue() > 0;
    }

    /* JADX INFO: renamed from: Kj */
    public static boolean m68184Kj() {
        return C14967c.aOZ.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: Kk */
    public static long m68185Kk() {
        return C14967c.aOX.getValue().longValue();
    }

    public static String getLogObiwanData() {
        return C14967c.aOW.getValue();
    }

    /* JADX INFO: renamed from: FQ */
    public static boolean m68088FQ() {
        return C14967c.aPb.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: FR */
    public static boolean m68089FR() {
        return C14967c.aPc.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: FT */
    public static int m68091FT() {
        return C14967c.aPe.getValue().intValue();
    }

    /* JADX INFO: renamed from: Kl */
    public static boolean m68186Kl() {
        return C14967c.aPd.m68232Lh();
    }

    /* JADX INFO: renamed from: Km */
    public static C15092b m68187Km() {
        return C14967c.aPf.getValue();
    }

    /* JADX INFO: renamed from: Kn */
    public static int m68188Kn() {
        return C14967c.aPg.getValue().intValue();
    }

    /* JADX INFO: renamed from: Ko */
    public static long m68189Ko() {
        return C14967c.aPh.getValue().longValue();
    }

    /* JADX INFO: renamed from: Kp */
    public static int m68190Kp() {
        return C14967c.aPi.getValue().intValue();
    }

    /* JADX INFO: renamed from: Kq */
    public static boolean m68191Kq() {
        return C14967c.aPj.getValue().floatValue() == 1.0f;
    }

    /* JADX INFO: renamed from: Kr */
    public static boolean m68192Kr() {
        return C14967c.aPk.m68232Lh();
    }

    /* JADX INFO: renamed from: Ks */
    public static boolean m68193Ks() {
        return C14967c.aPn.m68232Lh();
    }

    /* JADX INFO: renamed from: Kt */
    public static String m68194Kt() {
        return C14967c.aPo.getValue();
    }

    /* JADX INFO: renamed from: Ku */
    public static String m68195Ku() {
        return C14967c.aPp.getValue();
    }

    /* JADX INFO: renamed from: Kv */
    public static String m68196Kv() {
        return C14967c.aPq.getValue();
    }

    /* JADX INFO: renamed from: Dv */
    public static boolean m68078Dv() {
        return C14967c.aPr.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Kw */
    public static boolean m68197Kw() {
        return C14967c.aPs.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Kx */
    public static int m68198Kx() {
        return C14967c.aPt.getValue().intValue();
    }

    /* JADX INFO: renamed from: Ky */
    public static int m68199Ky() {
        return C14967c.aPv.getValue().intValue();
    }

    /* JADX INFO: renamed from: FV */
    public static boolean m68093FV() {
        return C14967c.aPz.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Kz */
    public static boolean m68200Kz() {
        return C14967c.aPB.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: KA */
    public static int m68149KA() {
        return C14967c.aPC.getValue().intValue();
    }

    /* JADX INFO: renamed from: FZ */
    public static boolean m68094FZ() {
        return C14967c.aPP.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Gb */
    public static boolean m68099Gb() {
        return C14967c.aPT.m68232Lh();
    }

    /* JADX INFO: renamed from: KB */
    public static boolean m68150KB() {
        return C14967c.aQb.m68232Lh();
    }

    @NonNull
    public static List<String> getTKPreloadMemCacheTemplates() {
        return C14967c.aPY.getValue();
    }

    public static int getTKErrorDetailCount() {
        return C14967c.aQc.getValue().intValue();
    }

    /* JADX INFO: renamed from: KC */
    public static boolean m68151KC() {
        return C14967c.aQd.m68232Lh();
    }

    /* JADX INFO: renamed from: Gv */
    public static boolean m68105Gv() {
        return C14967c.aQe.m68232Lh();
    }

    /* JADX INFO: renamed from: cQ */
    public static int m68215cQ(String str) {
        return C14967c.aQh.m68234ek(str);
    }

    /* JADX INFO: renamed from: KD */
    public static boolean m68152KD() {
        return C14967c.aQi.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: KE */
    public static int m68153KE() {
        return C14967c.aQk.getValue().intValue();
    }

    /* JADX INFO: renamed from: KF */
    public static int m68154KF() {
        return C14967c.aQj.getValue().intValue();
    }

    /* JADX INFO: renamed from: Gi */
    public static boolean m68100Gi() {
        return C14967c.aQm.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Gj */
    public static int m68101Gj() {
        return C14967c.aQn.getValue().intValue();
    }

    /* JADX INFO: renamed from: KG */
    public static long m68155KG() {
        return C14967c.aNq.getValue().longValue();
    }

    /* JADX INFO: renamed from: KH */
    public static long m68156KH() {
        return C14967c.aNr.getValue().longValue();
    }

    /* JADX INFO: renamed from: KI */
    public static boolean m68157KI() {
        return C14967c.aMY.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: KJ */
    public static Long m68158KJ() {
        return C14967c.aMZ.getValue();
    }

    /* JADX INFO: renamed from: KK */
    public static boolean m68159KK() {
        int iIntValue = C14967c.aQo.getValue().intValue();
        return iIntValue == 1 || iIntValue == 3;
    }

    /* JADX INFO: renamed from: Gk */
    public static boolean m68102Gk() {
        int iIntValue = C14967c.aQo.getValue().intValue();
        return iIntValue == 2 || iIntValue == 3;
    }

    /* JADX INFO: renamed from: KL */
    public static long m68160KL() {
        return C14967c.aQp.getValue().longValue();
    }

    /* JADX INFO: renamed from: KM */
    public static String m68161KM() {
        return C14967c.aQs.getValue();
    }

    /* JADX INFO: renamed from: KN */
    public static String m68162KN() {
        return C14967c.aQD.getValue();
    }

    /* JADX INFO: renamed from: KO */
    public static String m68163KO() {
        return C14967c.aQE.getValue();
    }

    /* JADX INFO: renamed from: KP */
    public static boolean m68164KP() {
        return C14967c.aQF.m68232Lh();
    }

    /* JADX INFO: renamed from: Gl */
    public static int m68103Gl() {
        return C14967c.aQH.getValue().intValue();
    }

    /* JADX INFO: renamed from: KQ */
    public static String m68165KQ() {
        return C14967c.aQI.getValue();
    }

    /* JADX INFO: renamed from: KR */
    public static String m68166KR() {
        return C14967c.aQx.getValue();
    }

    /* JADX INFO: renamed from: KS */
    public static String m68167KS() {
        return C14967c.aQy.getValue();
    }

    /* JADX INFO: renamed from: KT */
    public static boolean m68168KT() {
        return C14967c.aQw.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: KU */
    public static String m68169KU() {
        return C14967c.aQz.getValue();
    }

    /* JADX INFO: renamed from: Gm */
    public static int m68104Gm() {
        return C14967c.aQJ.getValue().intValue();
    }

    /* JADX INFO: renamed from: KV */
    public static int m68170KV() {
        return C14967c.aQK.getValue().intValue();
    }

    /* JADX INFO: renamed from: KW */
    public static String m68171KW() {
        return C14967c.aQL.getValue();
    }

    /* JADX INFO: renamed from: KX */
    public static String m68172KX() {
        return C14967c.aQM.getValue();
    }

    /* JADX INFO: renamed from: KY */
    public static List<String> m68173KY() {
        return C14967c.aQN.getValue();
    }

    /* JADX INFO: renamed from: KZ */
    public static String m68174KZ() {
        return C14967c.aQO.getValue();
    }

    /* JADX INFO: renamed from: La */
    public static boolean m68201La() {
        return C14967c.aQP.getValue().booleanValue();
    }

    public static boolean enableInflaterOptimize() {
        return C14967c.aQQ.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: Lb */
    public static Set<String> m68202Lb() {
        HashSet hashSet = new HashSet();
        hashSet.add("android.widget.View");
        hashSet.add("android.webkit.View");
        hashSet.add("android.app.View");
        return hashSet;
    }
}
