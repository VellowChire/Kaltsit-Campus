package com.taobao.themis.kernel.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleKt$$ExternalSyntheticBackportWithForwarding0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.ut.abtest.Variation;
import com.alibaba.ut.abtest.VariationSet;
import com.p1580ut.device.UTDevice;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.adapter.IABTestAdapter;
import com.taobao.themis.kernel.adapter.IConfigAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSABTestUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010 \u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b \u0010!JQ\u0010'\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\r2\b\b\u0002\u0010$\u001a\u00020\r2\b\b\u0002\u0010%\u001a\u00020\r2\b\b\u0002\u0010&\u001a\u00020\rH\u0007¢\u0006\u0004\b'\u0010(J!\u0010)\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b)\u0010*J)\u0010)\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0007¢\u0006\u0004\b)\u0010+J!\u0010,\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b,\u0010*J)\u0010.\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010-\u001a\u00020\rH\u0007¢\u0006\u0004\b.\u0010+J)\u0010,\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010+J\u0019\u0010/\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b/\u0010\tJ\u0017\u00100\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b0\u0010\tJ\u0017\u00101\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b1\u0010\tJ\u0017\u00102\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b2\u0010\tJ)\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a05042\u0006\u00103\u001a\u00020\rH\u0002¢\u0006\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020:8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010<R\u0014\u0010>\u001a\u00020:8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010?\u001a\u00020:8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010<R\u0014\u0010@\u001a\u00020:8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u0010<R\u0014\u0010A\u001a\u00020:8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010<R\u0014\u0010C\u001a\u00020B8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00070E8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070E8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bH\u0010G¨\u0006K"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSABTestUtils;", "", "Lcom/alibaba/fastjson/JSONArray;", "getWebGameABList", "()Lcom/alibaba/fastjson/JSONArray;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/taobao/themis/kernel/utils/ExperimentGroupDetail;", "getPreLoadWeexSoFeature", "(Landroid/content/Context;)Lcom/taobao/themis/kernel/utils/ExperimentGroupDetail;", "", "isWeexCart", "()Z", "", "featureName", "", "getWhiteMap", "(Ljava/lang/String;)Ljava/util/Map;", "appId", "isTMSBucket", "(Ljava/lang/String;)Z", WeexContainerFragment.KEY_CONFIG, "(Ljava/lang/String;Ljava/lang/String;)Z", "", "makeBucketId", "(Landroid/content/Context;)V", "", "getBucketId", "()I", "sceneId", "sellerId", "widgetId", "switchToThemisWidget", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "defaultExpConfig", "defaultCtrlConfig", "expConfig", "ctrlConfig", "bucketName", "getExperimentGroupDetailV3", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/taobao/themis/kernel/utils/ExperimentGroupDetail;", "getExperimentGroupDetailV2", "(Landroid/content/Context;Ljava/lang/String;)Lcom/taobao/themis/kernel/utils/ExperimentGroupDetail;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/taobao/themis/kernel/utils/ExperimentGroupDetail;", "getExperimentGroupDetail", "defaultConfig", "getExperimentGroupDetailWithDefaultConfig", "getWriteChunkAsyncAB", "getDelayPreCreateWebViewToHomeSecondRefreshEndAB", "getPreCreateWebViewAB", "getEnableTMSLaunchNG", "str", "", "Lkotlin/Pair;", "parsePair", "(Ljava/lang/String;)Ljava/util/List;", "sBucketId", "I", "Ljava/util/concurrent/atomic/AtomicLong;", "sTMSEarlyInitTime", "Ljava/util/concurrent/atomic/AtomicLong;", "sTMSNecessaryInitTime", "sTMSIDLEInitTime", "sTMSFORGROUNDTime", "sTMSRESUMEDTime", "sTMSTBHomeSecondRefreshEndTime", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sTMSAfcMiniKernel", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicReference;", "sPreloadWeexSoFeature", "Ljava/util/concurrent/atomic/AtomicReference;", "sEnableInstanceLaunchNG", "<init>", "()V", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSABTestUtils {

    @NotNull
    public static final TMSABTestUtils INSTANCE = new TMSABTestUtils();
    public static int sBucketId = -1;

    @JvmField
    @NotNull
    public static final AtomicLong sTMSEarlyInitTime = new AtomicLong(-1);

    @JvmField
    @NotNull
    public static final AtomicLong sTMSNecessaryInitTime = new AtomicLong(-1);

    @JvmField
    @NotNull
    public static final AtomicLong sTMSIDLEInitTime = new AtomicLong(-1);

    @JvmField
    @NotNull
    public static final AtomicLong sTMSFORGROUNDTime = new AtomicLong(-1);

    @JvmField
    @NotNull
    public static final AtomicLong sTMSRESUMEDTime = new AtomicLong(-1);

    @JvmField
    @NotNull
    public static final AtomicLong sTMSTBHomeSecondRefreshEndTime = new AtomicLong(-1);

    @JvmField
    @NotNull
    public static final AtomicBoolean sTMSAfcMiniKernel = new AtomicBoolean(false);

    @JvmField
    @NotNull
    public static final AtomicReference<ExperimentGroupDetail> sPreloadWeexSoFeature = new AtomicReference<>(new ExperimentGroupDetail("preloadWeexSoFeature_DEFAULT", false, -1));

    @JvmField
    @NotNull
    public static final AtomicReference<ExperimentGroupDetail> sEnableInstanceLaunchNG = new AtomicReference<>();

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getPreLoadWeexSoFeature(@Nullable Context context) {
        AtomicReference<ExperimentGroupDetail> atomicReference = sPreloadWeexSoFeature;
        if (atomicReference.get().getIndex() < 0) {
            atomicReference.set(getExperimentGroupDetailV2(context, "preloadWeexSoFeature"));
        }
        TMSLogger.m78603e("TMSABTestUtils", "PreloadWeexSoFeature: isExperimentGroup is " + atomicReference.get().getIsExperimentGroup() + ", groupName is " + atomicReference.get().getGroupName() + ", index is " + atomicReference.get().getIndex());
        ExperimentGroupDetail experimentGroupDetail = atomicReference.get();
        Intrinsics.checkNotNullExpressionValue(experimentGroupDetail, "sPreloadWeexSoFeature.get()");
        return experimentGroupDetail;
    }

    @JvmStatic
    public static final boolean isWeexCart() {
        try {
            Class<?> cls = Class.forName("com.taobao.android.icart.weex.utils.OrangeUtil");
            Intrinsics.checkNotNullExpressionValue(cls, "forName(\"com.taobao.andr…t.weex.utils.OrangeUtil\")");
            Method method = cls.getMethod("isWeexCart", new Class[0]);
            Intrinsics.checkNotNullExpressionValue(method, "orangeUtilClass.getMethod(\"isWeexCart\")");
            Object objInvoke = method.invoke(null, new Object[0]);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Throwable th) {
            TMSLogger.m78605e("TMSABTestUtils", th);
            return false;
        }
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> getWhiteMap(@NotNull String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        HashMap map = new HashMap();
        try {
            Object object = JSON.parseObject(TMSConfigUtils.getStringConfigLocal("themis_common_config", featureName, ""), (Type) Map.class, new Feature[0]);
            Intrinsics.checkNotNullExpressionValue(object, "parseObject<Map<String, …igLocal, Map::class.java)");
            return (Map) object;
        } catch (Exception e) {
            TMSLogger.m78603e("getWhiteMap", e.getLocalizedMessage());
            return map;
        }
    }

    @JvmStatic
    public static final boolean isTMSBucket(@NotNull String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        try {
            String ret = ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndNameFromLocal("ariver_common_config", "tms_white_list", "");
            TMSABTestUtils tMSABTestUtils = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(ret, "ret");
            return tMSABTestUtils.isTMSBucket(ret, appId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean isTMSBucket(String config, String appId) {
        JSONObject object;
        try {
            if (sBucketId < 0) {
                return false;
            }
            if (TextUtils.isEmpty(config)) {
                object = new JSONObject();
            } else {
                object = JSON.parseObject(config);
            }
            if (object != null && object.containsKey(appId)) {
                if (sBucketId < object.getIntValue(appId)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @JvmStatic
    public static final void makeBucketId(@Nullable Context context) {
        try {
            if (sBucketId >= 0) {
                return;
            }
            if (TextUtils.isEmpty(UTDevice.getUtdid(context))) {
                return;
            }
            int iAbs = (int) Math.abs((r3.hashCode() % 49993) % 100);
            sBucketId = iAbs;
            TMSLogger.m78603e("TMSBucket", Intrinsics.stringPlus("BucketId: ", Integer.valueOf(iAbs)));
        } catch (Throwable th) {
            TMSLogger.m78603e("TMSBucket", th.getLocalizedMessage());
        }
    }

    @JvmStatic
    public static final int getBucketId() {
        return sBucketId;
    }

    @JvmStatic
    public static final boolean switchToThemisWidget(@Nullable String sceneId, @Nullable String sellerId, @Nullable String widgetId) {
        try {
            if (sBucketId < 0 || !Intrinsics.areEqual("true", TMSConfigUtils.getStringConfig("widget_common_config", "enableThemisWidget", "true"))) {
                return false;
            }
            String stringConfig = TMSConfigUtils.getStringConfig("widget_common_config", "themisWidgetIdBlackList", "");
            Intrinsics.checkNotNull(widgetId);
            if (StringsKt__StringsKt.contains$default((CharSequence) stringConfig, (CharSequence) widgetId, false, 2, (Object) null)) {
                return false;
            }
            String stringConfig2 = TMSConfigUtils.getStringConfig("widget_common_config", "themisWidgetSceneIdList", "20");
            Intrinsics.checkNotNull(sceneId);
            if (!StringsKt__StringsKt.contains$default((CharSequence) stringConfig2, (CharSequence) sceneId, false, 2, (Object) null)) {
                return false;
            }
            int intConfigLocal = TMSConfigUtils.getIntConfigLocal("widget_common_config", "themisFullSwitchRate", 0);
            if (intConfigLocal > 0) {
                return (sellerId == null || !JSON.parseObject(TMSConfigUtils.getStringConfig("widget_common_config", "themisWidgetSellerIdBlackList", "{}")).containsKey(sellerId)) && sBucketId <= intConfigLocal;
            }
            JSONObject object = JSON.parseObject(TMSConfigUtils.getStringConfig("widget_common_config", "themisWidgetSellerIdListV2", "{}"));
            if (sellerId == null || !object.containsKey(sellerId)) {
                return false;
            }
            return sBucketId <= object.getIntValue(sellerId);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static /* synthetic */ ExperimentGroupDetail getExperimentGroupDetailV3$default(Context context, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        String str7 = (i & 4) != 0 ? "" : str2;
        String str8 = (i & 8) == 0 ? str3 : "";
        return getExperimentGroupDetailV3(context, str, str7, str8, (i & 16) != 0 ? TMSConfigUtils.getStringConfigLocal("themis_common_config", Intrinsics.stringPlus(str, "_EXP"), str7) : str4, (i & 32) != 0 ? TMSConfigUtils.getStringConfigLocal("themis_common_config", Intrinsics.stringPlus(str, "_CTRL"), str8) : str5, (i & 64) != 0 ? str : str6);
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getExperimentGroupDetailV3(@NotNull Context context, @NotNull String featureName, @NotNull String defaultExpConfig, @NotNull String defaultCtrlConfig, @NotNull String expConfig, @NotNull String ctrlConfig, @NotNull String bucketName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(defaultExpConfig, "defaultExpConfig");
        Intrinsics.checkNotNullParameter(defaultCtrlConfig, "defaultCtrlConfig");
        Intrinsics.checkNotNullParameter(expConfig, "expConfig");
        Intrinsics.checkNotNullParameter(ctrlConfig, "ctrlConfig");
        Intrinsics.checkNotNullParameter(bucketName, "bucketName");
        try {
            int bucketId = TMSABBucketGenerator.INSTANCE.getBucketId(context, bucketName);
            if (bucketId >= 0) {
                TMSABTestUtils tMSABTestUtils = INSTANCE;
                int length = expConfig.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = Intrinsics.compare((int) expConfig.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                int i2 = 0;
                for (Pair<Integer, Integer> pair : tMSABTestUtils.parsePair(expConfig.subSequence(i, length + 1).toString())) {
                    int iIntValue = pair.component1().intValue();
                    int iIntValue2 = pair.component2().intValue();
                    if (iIntValue <= bucketId && bucketId <= iIntValue2) {
                        return new ExperimentGroupDetail(featureName + "_EXP_" + i2, true, i2);
                    }
                    i2++;
                }
                TMSABTestUtils tMSABTestUtils2 = INSTANCE;
                int length2 = ctrlConfig.length() - 1;
                int i3 = 0;
                boolean z3 = false;
                while (i3 <= length2) {
                    boolean z4 = Intrinsics.compare((int) ctrlConfig.charAt(!z3 ? i3 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        }
                        length2--;
                    } else if (z4) {
                        i3++;
                    } else {
                        z3 = true;
                    }
                }
                int i4 = 0;
                for (Pair<Integer, Integer> pair2 : tMSABTestUtils2.parsePair(ctrlConfig.subSequence(i3, length2 + 1).toString())) {
                    int iIntValue3 = pair2.component1().intValue();
                    int iIntValue4 = pair2.component2().intValue();
                    if (iIntValue3 <= bucketId && bucketId <= iIntValue4) {
                        return new ExperimentGroupDetail(featureName + "_CTRL_" + i4, false, i4);
                    }
                    i4++;
                }
            }
        } catch (Exception e) {
            TMSLogger.m78604e("TMSABTestUtils", e.getLocalizedMessage(), e);
        }
        return new ExperimentGroupDetail(Intrinsics.stringPlus(featureName, "_DEFAULT"), false, 0);
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getExperimentGroupDetailV2(@Nullable Context context, @NotNull String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return getExperimentGroupDetailV2(context, featureName, TMSConfigUtils.getStringConfigLocal("themis_common_config", featureName, ""));
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getExperimentGroupDetailV2(@Nullable Context context, @NotNull String featureName, @NotNull String config) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            makeBucketId(context);
            if (sBucketId >= 0) {
                TMSABTestUtils tMSABTestUtils = INSTANCE;
                int length = config.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = Intrinsics.compare((int) config.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                int i2 = 0;
                for (Pair<Integer, Integer> pair : tMSABTestUtils.parsePair(config.subSequence(i, length + 1).toString())) {
                    int iIntValue = pair.component1().intValue();
                    int iIntValue2 = pair.component2().intValue();
                    int i3 = sBucketId;
                    if (i3 >= iIntValue && i3 <= iIntValue2) {
                        return new ExperimentGroupDetail(featureName + "_EXP_" + i2, true, i2);
                    }
                    i2++;
                }
            }
        } catch (Exception e) {
            TMSLogger.m78603e("TMSABTestUtils", e.getLocalizedMessage());
        }
        return new ExperimentGroupDetail(Intrinsics.stringPlus(featureName, "_DEFAULT"), false, -1);
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getExperimentGroupDetail(@Nullable Context context, @NotNull String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return INSTANCE.getExperimentGroupDetail(context, featureName, TMSConfigUtils.getStringConfigLocal("themis_common_config", featureName, ""));
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getExperimentGroupDetailWithDefaultConfig(@Nullable Context context, @NotNull String featureName, @NotNull String defaultConfig) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        return INSTANCE.getExperimentGroupDetail(context, featureName, TMSConfigUtils.getStringConfigLocal("themis_common_config", featureName, defaultConfig));
    }

    public final ExperimentGroupDetail getExperimentGroupDetail(Context context, String featureName, String config) {
        try {
            if (sBucketId >= 0) {
                int length = config.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = Intrinsics.compare((int) config.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                List<Pair<Integer, Integer>> pair = parsePair(config.subSequence(i, length + 1).toString());
                if (pair.size() == 2) {
                    if (sBucketId >= pair.get(0).getFirst().intValue() && sBucketId <= pair.get(0).getSecond().intValue()) {
                        return new ExperimentGroupDetail(Intrinsics.stringPlus(featureName, "_EXP"), true, 0);
                    }
                    if (sBucketId >= pair.get(1).getFirst().intValue() && sBucketId <= pair.get(1).getSecond().intValue()) {
                        return new ExperimentGroupDetail(Intrinsics.stringPlus(featureName, "_CTRL"), false, 0);
                    }
                }
            }
        } catch (Exception e) {
            TMSLogger.m78603e("TMSABTestUtils", e.getLocalizedMessage());
        }
        return new ExperimentGroupDetail(Intrinsics.stringPlus(featureName, "_DEFAULT"), false, 0);
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getWriteChunkAsyncAB(@Nullable Context context) {
        return getExperimentGroupDetailWithDefaultConfig(context, "getWriteChunkAsyncAB", "[-1,-1],[-1,-1]");
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getDelayPreCreateWebViewToHomeSecondRefreshEndAB(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TMSConfigUtils.enableUseABTest()) {
            return getExperimentGroupDetailV3$default(context, "DelayPreCreateWebViewToHomeSecondRefreshEnd", "[-1,-1]", "[-1,-1]", null, null, null, 112, null);
        }
        IABTestAdapter iABTestAdapter = (IABTestAdapter) TMSAdapterManager.get(IABTestAdapter.class);
        VariationSet experimentBySwitch = iABTestAdapter == null ? null : iABTestAdapter.getExperimentBySwitch(context, "DelayPreCreateWebViewToHomeSecondRefreshEnd");
        if (experimentBySwitch == null) {
            return new ExperimentGroupDetail(Intrinsics.stringPlus("DelayPreCreateWebViewToHomeSecondRefreshEnd", "_DEFAULT"), false, 0);
        }
        Variation variation = experimentBySwitch.getVariation("DelayPreCreateWebViewToHomeSecondRefreshEnd");
        String valueAsString = variation != null ? variation.getValueAsString("") : null;
        if (Intrinsics.areEqual(valueAsString, "true")) {
            return new ExperimentGroupDetail("DelayPreCreateWebViewToHomeSecondRefreshEnd_EXP_" + experimentBySwitch.getExperimentBucketId(), true, 0);
        }
        if (Intrinsics.areEqual(valueAsString, "false")) {
            return new ExperimentGroupDetail("DelayPreCreateWebViewToHomeSecondRefreshEnd_CTRL_" + experimentBySwitch.getExperimentBucketId(), false, 0);
        }
        return new ExperimentGroupDetail("DelayPreCreateWebViewToHomeSecondRefreshEnd_DEFAULT_" + experimentBySwitch.getExperimentBucketId(), false, 0);
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getPreCreateWebViewAB(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TMSConfigUtils.enableUseABTest()) {
            return getExperimentGroupDetailV3$default(context, "PreCreateWebViewABV2", "[-1,-1]", "[-1,-1]", null, null, null, 112, null);
        }
        IABTestAdapter iABTestAdapter = (IABTestAdapter) TMSAdapterManager.get(IABTestAdapter.class);
        VariationSet experimentBySwitch = iABTestAdapter == null ? null : iABTestAdapter.getExperimentBySwitch(context, "PreCreateWebViewABV3");
        if (experimentBySwitch == null) {
            return new ExperimentGroupDetail(Intrinsics.stringPlus("PreCreateWebViewABV3", "_DEFAULT"), false, 0);
        }
        Variation variation = experimentBySwitch.getVariation("PreCreateWebViewABV3");
        String valueAsString = variation != null ? variation.getValueAsString("") : null;
        if (Intrinsics.areEqual(valueAsString, "true")) {
            return new ExperimentGroupDetail("PreCreateWebViewABV3_EXP_" + experimentBySwitch.getExperimentBucketId(), true, 0);
        }
        if (Intrinsics.areEqual(valueAsString, "false")) {
            return new ExperimentGroupDetail("PreCreateWebViewABV3_CTRL_" + experimentBySwitch.getExperimentBucketId(), false, 0);
        }
        return new ExperimentGroupDetail("PreCreateWebViewABV3_DEFAULT_" + experimentBySwitch.getExperimentBucketId(), false, 0);
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getEnableTMSLaunchNG(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AtomicReference<ExperimentGroupDetail> atomicReference = sEnableInstanceLaunchNG;
        if (atomicReference.get() != null) {
            ExperimentGroupDetail experimentGroupDetail = atomicReference.get();
            Intrinsics.checkNotNull(experimentGroupDetail);
            return experimentGroupDetail;
        }
        ExperimentGroupDetail experimentGroupDetailV3$default = getExperimentGroupDetailV3$default(context, "EnableTMSLaunchNG", "[-1,-1]", "[-1,-1]", null, null, null, 112, null);
        if (LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m320m(atomicReference, null, experimentGroupDetailV3$default)) {
            return experimentGroupDetailV3$default;
        }
        ExperimentGroupDetail experimentGroupDetail2 = atomicReference.get();
        Intrinsics.checkNotNull(experimentGroupDetail2);
        return experimentGroupDetail2;
    }

    @Nullable
    public final JSONArray getWebGameABList() {
        String valueAsString;
        IABTestAdapter iABTestAdapter = (IABTestAdapter) TMSAdapterManager.get(IABTestAdapter.class);
        VariationSet experimentByModule = iABTestAdapter == null ? null : iABTestAdapter.getExperimentByModule("MINIGAME_", "highPerformanceMode");
        if (experimentByModule == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Variation variation = experimentByModule.getVariation("appIds");
            if (variation != null && (valueAsString = variation.getValueAsString("[]")) != null) {
                TMSLogger.m78602d("TMSABTestUtils", Intrinsics.stringPlus("appIds: ", valueAsString));
                return JSON.parseArray(valueAsString);
            }
            Result.m87511constructorimpl(null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m87511constructorimpl(ResultKt.createFailure(th));
        }
        return null;
    }

    public final List<Pair<Integer, Integer>> parsePair(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str.length()) {
            if (str.charAt(i) == '[') {
                int i2 = i + 1;
                StringBuilder sb = new StringBuilder();
                while (str.charAt(i2) != ',') {
                    sb.append(str.charAt(i2));
                    i2++;
                }
                i = i2 + 1;
                StringBuilder sb2 = new StringBuilder();
                while (str.charAt(i) != ']') {
                    sb2.append(str.charAt(i));
                    i++;
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "key.toString()");
                Integer numValueOf = Integer.valueOf(Integer.parseInt(string));
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "value.toString()");
                arrayList.add(new Pair(numValueOf, Integer.valueOf(Integer.parseInt(string2))));
            }
            i++;
        }
        return arrayList;
    }
}
