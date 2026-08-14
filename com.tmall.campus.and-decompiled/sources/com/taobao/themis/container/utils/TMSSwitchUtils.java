package com.taobao.themis.container.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.TMSABTestUtils;
import com.taobao.themis.kernel.utils.TMSAppUtils;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.utils.TMSCommonUtils;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSSwitchUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0017\u001a\u00020\u000eH\u0003J\b\u0010\u0018\u001a\u00020\u000eH\u0003J\b\u0010\u0019\u001a\u00020\u000eH\u0003J\b\u0010\u001a\u001a\u00020\u000eH\u0003J\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0004J\b\u0010\u001d\u001a\u00020\u000eH\u0007J\u0018\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 H\u0007J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/taobao/themis/container/utils/TMSSwitchUtils;", "", "()V", "FLAG_DEV_JS_FRAMEWORK", "", "FLAG_QKING", "FLAG_TMS", "FLAG_TRIVER", "FLAG_V8", "INNER_SWITCH_LIST", "", "LOCAL_PATH", "TAG", "downgradeOn32", "", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "enableEnterTMSH5AFC", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "enableEnterTMSWeexAFC", "enableEnterUniApp", "isEnterTMS", "isFullSwitchToQking", "isFullSwitchToTMS", "isFullSwitchToTriver", "isFullSwitchToV8", "isHighPerformanceGame", "appId", "useDevJSFramework", "useThemisWidget", "startParams", "Lcom/alibaba/fastjson/JSONObject;", "useV8Runtime", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSSwitchUtils {

    @NotNull
    private static final String FLAG_DEV_JS_FRAMEWORK = ".switchtoDevJsFramework";

    @NotNull
    private static final String FLAG_QKING = ".switchToQking";

    @NotNull
    private static final String FLAG_TMS = ".switchToThemis";

    @NotNull
    private static final String FLAG_TRIVER = ".switchToTriver";

    @NotNull
    private static final String FLAG_V8 = ".switchToV8";

    @NotNull
    private static final String LOCAL_PATH = "/data/local/tmp/.themis_local_switch/";

    @NotNull
    private static final String TAG = "TMSSwitchUtils";

    @NotNull
    public static final TMSSwitchUtils INSTANCE = new TMSSwitchUtils();

    @NotNull
    private static final List<String> INNER_SWITCH_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"3000000106525574", "3000000050566565", "3000000005168953", "3000000028714301", "3000000108495875", "1000003", "1000004", "1000410", "1000413", "1000414", "1000415", "1000416", "1000437", "1000474", "1000476", "10703953", "1159349", "12044118", "12303126", "12721076", "13417847", "17588434", "19433716", "19760947", "19905101", "20012401", "20133772", "22129413", "3000000026238431", "3000000026855752", "3000000027280761", "3000000027490524", "3000000027610902", "3000000028555582", "3000000029462362", "3000000035930451", "3000000036299515", "3000000041273562", "3000000042315414", "3000000047286294", "3000000050106724", "3000000052571421", "3000000055944572", "3000000056086413", "3000000057060663", "3000000059869791", "3000000060129722", "3000000060917022", "3000000062695594", "3000000064426654", "3000000066607081", "3000000070496171", "3000000070975124", "3000000073987945", "3000000074911405", "3000000078644662", "3000000079494892", "3000000081492872", "3000000082511381", "3000000083212031", "3000000083541514", "3000000083741174", "3000000083994175", "3000000084652842", "3000000085107245", "3000000085349091", "3000000086587283", "3000000086736082", "3000000087948954", "3000000088744373", "3000000088746171", "3000000088770721", "3000000089053801", "3000000089144025", "3000000089437432", "3000000090196802", "3000000090438101", "3000000090474045", "3000000090756462", "3000000091808351", "3000000091811391", "3000000091825373", "3000000091987794", "3000000091992743", "3000000092259091", "3000000092576361", "3000000092670541", "3000000093000831", "3000000093210663", "3000000093231824", "3000000093510282", "3000000093709391", "3000000093832684", "3000000093854812", "3000000094040673", "3000000094232113", "3000000094280644", "3000000094311515", "3000000094337401", "3000000094352082", "3000000094568574", "3000000094625664", "3000000094774333", "3000000094776154", "3000000095219882", "3000000095496142", "3000000097410125", "3000000098640642", "3000000099752931", "3000000101663741", "3000000101891044", "3000000102026985", "3000000103156613", "3000000103461192", "3000000105138882", "3000000105361054", "3000000106876185", "3000000106895985", "3000000107577405", "3000000108058665", "3000000108838293", "3000000108841962", "3000000109566362", "3000000110389174", "3000000110389744", "3000000110390273", "3000000110390602", "3000000110390931", "3000000112592904", "3000000114819352", "3000000116425325", "5972516", "6158543", "6296385", "6365528", "6483140", "6528465", "6579080", "6639583", "8536719", "8697302"});

    private TMSSwitchUtils() {
    }

    @JvmStatic
    public static final boolean isEnterTMS(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        TMSABTestUtils.makeBucketId(context);
        TMSLogger.m78603e(TAG, Intrinsics.stringPlus("bucketId: $", Integer.valueOf(TMSABTestUtils.getBucketId())));
        if (isFullSwitchToTriver()) {
            TMSLogger.m78603e(TAG, "Local switch to triver");
            return false;
        }
        if (isFullSwitchToTMS()) {
            TMSLogger.m78603e(TAG, "Local switch to tms");
            return true;
        }
        if (enableEnterUniApp(uri)) {
            TMSLogger.m78603e(TAG, "Enter UniApp");
            return true;
        }
        if (TMSCommonUtils.isApkDebug(context) && uri.getQueryParameter("isThemis") != null) {
            TMSLogger.m78603e(TAG, "Debug app switch to tms by isThemis");
            return TMSAppUtils.isTMSUrl(uri);
        }
        String queryParameter = uri.getQueryParameter("_ariver_appid");
        if (queryParameter == null) {
            return false;
        }
        TMSLogger.m78603e(TAG, Intrinsics.stringPlus("appId: ", queryParameter));
        if (!TextUtils.isEmpty(TMSConfigUtils.afcEnterTMSBlackList()) && StringsKt__StringsKt.contains$default((CharSequence) TMSConfigUtils.afcEnterTMSBlackList(), (CharSequence) queryParameter, false, 2, (Object) null)) {
            TMSLogger.m78603e(TAG, "Tms blackList");
            return false;
        }
        if (INNER_SWITCH_LIST.contains(queryParameter)) {
            TMSLogger.m78603e(TAG, "Switch tms inner switch list");
            return true;
        }
        TMSSolutionType type = TMSSolutionType.getType(uri);
        TMSLogger.m78603e(TAG, Intrinsics.stringPlus("solutionType: ", type));
        if (type == TMSSolutionType.MINIGAME) {
            TMSLogger.m78603e(TAG, "MiniGame switch tms");
            return true;
        }
        if (!TMSABTestUtils.isTMSBucket(queryParameter)) {
            return false;
        }
        TMSLogger.m78603e(TAG, "Switch tms by bucketId");
        return true;
    }

    @JvmStatic
    private static final boolean isFullSwitchToTriver() {
        return new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_TRIVER)).exists() && !new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_TMS)).exists();
    }

    @JvmStatic
    private static final boolean isFullSwitchToTMS() {
        return !new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_TRIVER)).exists() && new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_TMS)).exists();
    }

    @JvmStatic
    public static final boolean enableEnterTMSH5AFC(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return TMSSolutionType.getType(uri) == TMSSolutionType.WEB_SINGLE_PAGE && TMSAppUtils.isNav2H5(context, uri);
    }

    @JvmStatic
    public static final boolean enableEnterTMSWeexAFC(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return TMSSolutionType.getType(uri) == TMSSolutionType.WEEX && TMSConfigUtils.enableOptimizedWeex();
    }

    @JvmStatic
    public static final boolean enableEnterUniApp(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return TMSUniAppUtils.isUniApp(uri);
    }

    @JvmStatic
    public static final boolean downgradeOn32(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return !Process.is64Bit() && TextUtils.equals(uri.getQueryParameter("downgradeOn32"), "true");
    }

    @JvmStatic
    public static final boolean useThemisWidget(@NotNull Context context, @NotNull JSONObject startParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        TMSABTestUtils.makeBucketId(context);
        String string = startParams.getString("widgetId");
        if (string == null) {
            return false;
        }
        JSONObject jSONObject = startParams.getJSONObject("sceneParams");
        String string2 = jSONObject == null ? null : jSONObject.getString("sellerId");
        JSONObject jSONObject2 = startParams.getJSONObject("sceneParams");
        String string3 = jSONObject2 != null ? jSONObject2.getString("sceneId") : null;
        if (string3 == null) {
            return false;
        }
        return TMSABTestUtils.switchToThemisWidget(string3, string2, string);
    }

    @JvmStatic
    public static final boolean useV8Runtime(@NotNull String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (isFullSwitchToQking()) {
            return false;
        }
        if (isFullSwitchToV8()) {
            return true;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) TMSConfigUtils.getGameV8BlackList(), (CharSequence) appId, false, 2, (Object) null)) {
            return false;
        }
        return TMSConfigUtils.enableV8JSRuntime() || StringsKt__StringsKt.contains$default((CharSequence) TMSConfigUtils.getGameV8WhiteList(), (CharSequence) appId, false, 2, (Object) null);
    }

    public final boolean isHighPerformanceGame(@NotNull String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (StringsKt__StringsKt.split$default((CharSequence) TMSConfigUtils.INSTANCE.highPerformanceGameList(), new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null).contains(appId)) {
            return true;
        }
        JSONArray webGameABList = TMSABTestUtils.INSTANCE.getWebGameABList();
        return webGameABList != null && webGameABList.contains(appId);
    }

    @JvmStatic
    private static final boolean isFullSwitchToV8() {
        return new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_V8)).exists() && !new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_QKING)).exists();
    }

    @JvmStatic
    private static final boolean isFullSwitchToQking() {
        return !new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_V8)).exists() && new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_QKING)).exists();
    }

    @JvmStatic
    public static final boolean useDevJSFramework() {
        return new File(Intrinsics.stringPlus(LOCAL_PATH, FLAG_DEV_JS_FRAMEWORK)).exists();
    }
}
