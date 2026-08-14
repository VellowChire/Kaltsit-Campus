package com.tmall.campus.p1481ad;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.anythink.nativead.api.NativeAd;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdLoadState;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.enums.AdProgramType;
import com.tmall.campus.p1481ad.enums.AdShowType;
import com.tmall.campus.p1481ad.enums.AdType;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.manager.AdDialogManager;
import com.tmall.campus.p1481ad.manager.AdResourceManager;
import com.tmall.campus.p1481ad.mapper.AdMapper;
import com.tmall.campus.p1481ad.mixad.AdMixView;
import com.tmall.campus.p1481ad.takuad.feedad.p1482ui.TakuAdDataCacheView;
import com.tmall.campus.p1481ad.takuad.insertad.TakuInsertAdManager;
import com.tmall.campus.p1481ad.ubixad.feedad.p1483ui.AdProgramView;
import com.tmall.campus.p1481ad.ubixad.splashad.track.SplashTracker;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.TimeUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.ubixnow.adtype.nativead.api.UMNNativeAdBean;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusAd.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bb\u0010CJA\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JO\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJM\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\"\u0010#JS\u0010&\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020\u00022\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b)\u0010*J)\u0010.\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00022\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u0002H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u001b2\b\u00103\u001a\u0004\u0018\u00010(¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u000e¢\u0006\u0004\b6\u00107Jc\u00108\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020:2\u0006\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u001b¢\u0006\u0004\bB\u0010CJ\u001d\u0010E\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010D¢\u0006\u0004\bE\u0010FJ!\u0010I\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020\u00022\b\u0010H\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\bI\u0010JJ\u001b\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00020+2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001b\u0010V\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u00107R\"\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020X0W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R\u0016\u0010^\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R\u0016\u0010a\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010_¨\u0006c"}, m86443d2 = {"Lcom/tmall/campus/ad/CampusAd;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "node", "programNode", "adData", "", "location", "getAdid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "nodeId", "getOperateAdid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "showCount", "", "checkPopupDayCounts", "(Ljava/lang/String;I)Z", "", "getPlayDate", "(Ljava/lang/String;)J", "getProgramAdid", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "listener", "showMixAd", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "adid", "Landroidx/fragment/app/FragmentManager;", "manager", "showOperateAdid", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;Landroidx/fragment/app/FragmentManager;Lkotlin/jvm/functions/Function1;)V", "Lcom/anythink/nativead/api/NativeAd;", "takuAdData", "showProgramAdid", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/Integer;Lcom/anythink/nativead/api/NativeAd;)V", "Lcom/tmall/campus/ad/bean/AdResourceCode;", "getAdResourceData", "()Lcom/tmall/campus/ad/bean/AdResourceCode;", "", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "list", "getSplashAdid", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "uriStr", "navigate", "(Landroid/content/Context;Ljava/lang/String;)V", "data", "updateAdData", "(Lcom/tmall/campus/ad/bean/AdResourceCode;)V", "checkPlayAd", "()Z", "show", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/Integer;Landroidx/fragment/app/FragmentManager;Lcom/anythink/nativead/api/NativeAd;Lkotlin/jvm/functions/Function1;)V", "Lcom/tmall/campus/ad/enums/AdShowType;", "getAdShowType", "(Ljava/lang/String;)Lcom/tmall/campus/ad/enums/AdShowType;", "extKey", "getExtension", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getResourceCount", "(Ljava/lang/String;)Ljava/lang/Integer;", "resetGridleProgramAd", "()V", "Lkotlin/Function0;", "setOnAdSkipListener", "(Lkotlin/jvm/functions/Function0;)V", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "getAdLocation", "(Ljava/lang/String;)Ljava/util/List;", "adResource", "Lcom/tmall/campus/ad/bean/AdResourceCode;", "onAdSkipListener", "Lkotlin/jvm/functions/Function0;", "enableShowAd", "Z", "inlistloop$delegate", "Lkotlin/Lazy;", "getInlistloop", "inlistloop", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/tmall/campus/ad/enums/AdLoadState;", "gridleState", "Ljava/util/concurrent/ConcurrentHashMap;", "campusAdDayCounts", "I", "playCounts", "lastPlayDate", "J", "popupCounts", "lastPopupDate", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCampusAd.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusAd.kt\ncom/tmall/campus/ad/CampusAd\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,488:1\n1#2:489\n1855#3:490\n1864#3,3:491\n1864#3,3:494\n1856#3:497\n1855#3,2:498\n1855#3,2:500\n*S KotlinDebug\n*F\n+ 1 CampusAd.kt\ncom/tmall/campus/ad/CampusAd\n*L\n126#1:490\n143#1:491,3\n145#1:494,3\n126#1:497\n374#1:498,2\n388#1:500,2\n*E\n"})
public final class CampusAd implements IConfigListener {

    @NotNull
    public static final CampusAd INSTANCE;

    @Nullable
    public static AdResourceCode adResource;
    public static int campusAdDayCounts;
    public static boolean enableShowAd;

    @NotNull
    public static ConcurrentHashMap<String, AdLoadState> gridleState;

    /* JADX INFO: renamed from: inlistloop$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy inlistloop;
    public static long lastPlayDate;
    public static long lastPopupDate;

    @Nullable
    public static Function0<Unit> onAdSkipListener;
    public static int playCounts;
    public static int popupCounts;

    static {
        CampusAd campusAd = new CampusAd();
        INSTANCE = campusAd;
        enableShowAd = true;
        inlistloop = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.tmall.campus.ad.CampusAd$inlistloop$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                Boolean booleanStrictOrNull;
                String extension = CampusAd.INSTANCE.getExtension(AdNode.INLIST.getNode(), "inlistLoop");
                return Boolean.valueOf((extension == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(extension)) == null) ? false : booleanStrictOrNull.booleanValue());
            }
        });
        gridleState = new ConcurrentHashMap<>();
        adResource = campusAd.getAdResourceData();
    }

    public final void updateAdData(@Nullable AdResourceCode data) {
        adResource = data;
    }

    public final boolean checkPlayAd() {
        campusAdDayCounts = ConfigUtils.readIntConfig("show_campusad_splash_daycounts", 2);
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        lastPlayDate = ((Number) kVPreferences.get("campus_ad_play_date", Long.valueOf(System.currentTimeMillis()))).longValue();
        playCounts = ((Number) kVPreferences.get("campus_ad_play_counts", 0)).intValue();
        if (!kVPreferences.containsKey("campus_ad_play_date")) {
            kVPreferences.put("campus_ad_play_date", Long.valueOf(System.currentTimeMillis()));
        }
        if (!TimeUtils.INSTANCE.isToday(lastPlayDate)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            lastPlayDate = jCurrentTimeMillis;
            playCounts = 0;
            kVPreferences.put("campus_ad_play_date", Long.valueOf(jCurrentTimeMillis));
            kVPreferences.put("campus_ad_play_counts", Integer.valueOf(playCounts));
        }
        return playCounts < campusAdDayCounts;
    }

    public static /* synthetic */ String getAdid$default(String str, String str2, String str3, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        return getAdid(str, str2, str3, num);
    }

    @JvmStatic
    @Nullable
    public static final String getAdid(@Nullable String node, @Nullable String programNode, @Nullable String adData, @Nullable Integer location) {
        String operateAdid;
        if (node != null && !StringsKt__StringsJVMKt.isBlank(node) && (operateAdid = INSTANCE.getOperateAdid(node, adData, location)) != null && !StringsKt__StringsJVMKt.isBlank(operateAdid)) {
            return operateAdid;
        }
        if (programNode == null || StringsKt__StringsJVMKt.isBlank(programNode) || !ProgramConfigUtils.INSTANCE.checkProgramAd(programNode, location)) {
            return null;
        }
        return INSTANCE.getProgramAdid(programNode);
    }

    public final String getOperateAdid(String nodeId, String adData, Integer location) {
        List<AdResourceCode.AdData> resourceFrameList;
        List<AdResourceCode.ResourceData> resources;
        Integer intOrNull;
        boolean boolConfig = ConfigUtils.readBoolConfig("enable_campus_advertisement", true);
        enableShowAd = boolConfig;
        if (!boolConfig) {
            return null;
        }
        if (adData != null) {
            adResource = (AdResourceCode) JSON.parseObject(adData, AdResourceCode.class);
        }
        AdResourceCode adResourceCode = adResource;
        if (adResourceCode != null && (resourceFrameList = adResourceCode.getResourceFrameList()) != null) {
            for (AdResourceCode.AdData adData2 : resourceFrameList) {
                AdResourceCode.AdResource planData = adData2 != null ? adData2.getPlanData() : null;
                if (Intrinsics.areEqual(planData != null ? planData.getNode() : null, nodeId)) {
                    try {
                        if (Intrinsics.areEqual(nodeId, AdNode.INLIST.getNode())) {
                            if (location == null) {
                                return null;
                            }
                            return nodeId + '_' + location.intValue();
                        }
                        if (Intrinsics.areEqual(nodeId, AdNode.SPLASH.getNode())) {
                            if (UserCenter.INSTANCE.isSVip()) {
                                return null;
                            }
                            CampusAd campusAd = INSTANCE;
                            if (campusAd.checkPlayAd() && (resources = planData.getResources()) != null) {
                                return campusAd.getSplashAdid(nodeId, resources);
                            }
                            return null;
                        }
                        if (Intrinsics.areEqual(planData.getType(), AdType.POPUP.getType())) {
                            CampusAd campusAd2 = INSTANCE;
                            String extension = campusAd2.getExtension(nodeId, "showCount");
                            int iIntValue = (extension == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(extension)) == null) ? 0 : intOrNull.intValue();
                            if (iIntValue <= 0 || !campusAd2.checkPopupDayCounts(nodeId, iIntValue)) {
                                return null;
                            }
                            List<AdResourceCode.ResourceData> resources2 = planData.getResources();
                            if (resources2 != null) {
                                Iterator<T> it = resources2.iterator();
                                if (it.hasNext()) {
                                    return nodeId + "_0";
                                }
                            } else {
                                continue;
                            }
                        } else {
                            List<AdResourceCode.ResourceData> resources3 = planData.getResources();
                            if (resources3 != null) {
                                Iterator<T> it2 = resources3.iterator();
                                if (it2.hasNext()) {
                                    return nodeId + "_0";
                                }
                            } else {
                                continue;
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return null;
    }

    public final boolean checkPopupDayCounts(String nodeId, int showCount) {
        lastPopupDate = getPlayDate(nodeId);
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        popupCounts = ((Number) kVPreferences.get("campus_ad_popup_counts" + nodeId, 0)).intValue();
        if (!TimeUtils.INSTANCE.isToday(lastPopupDate)) {
            lastPopupDate = System.currentTimeMillis();
            popupCounts = 0;
            kVPreferences.put("campus_ad_popup_counts" + nodeId, Integer.valueOf(popupCounts));
            kVPreferences.put("campus_ad_popup_date" + nodeId, Long.valueOf(lastPopupDate));
        }
        return popupCounts < showCount;
    }

    public final long getPlayDate(String nodeId) {
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        if (!kVPreferences.containsKey("campus_ad_popup_date" + nodeId)) {
            kVPreferences.put("campus_ad_popup_date" + nodeId, Long.valueOf(System.currentTimeMillis()));
        }
        return ((Number) kVPreferences.get("campus_ad_popup_date" + nodeId, Long.valueOf(System.currentTimeMillis()))).longValue();
    }

    public final String getProgramAdid(String nodeId) {
        String programType = AdConfigManager.INSTANCE.getProgramType(nodeId);
        if (Intrinsics.areEqual(nodeId, AdConfigNode.INDEX_ITEM.getProgramNode())) {
            return nodeId + '_' + AdProgramType.INLIST.getType();
        }
        if (programType == null || StringsKt__StringsJVMKt.isBlank(programType)) {
            return null;
        }
        return nodeId + '_' + programType;
    }

    public final void show(@NotNull Context context, @Nullable ViewGroup parent, @NotNull String adid, @Nullable Integer location, @Nullable FragmentManager manager, @Nullable NativeAd takuAdData, @Nullable Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adid, "adid");
        try {
            if (StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfterLast$default(adid, "_", (String) null, 2, (Object) null)) != null) {
                showOperateAdid(context, parent, adid, manager, listener);
            } else {
                showProgramAdid(context, parent, adid, listener, location, takuAdData);
            }
        } catch (Exception e) {
            e.printStackTrace();
            SplashTracker.INSTANCE.showCampusAdError("CampusAd.show：" + e.getMessage());
        }
    }

    @JvmStatic
    public static final void showMixAd(@NotNull final Context context, @NotNull ViewGroup parent, @Nullable String node, @Nullable String programNode, @Nullable Function1<? super Boolean, Unit> listener) {
        AdResourceCode.AdResource adResource2;
        List<AdResourceCode.AdData> listEmptyList;
        AdResourceCode.AdResource planData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            String adid$default = getAdid$default(node, null, null, null, 14, null);
            String adid$default2 = getAdid$default(null, programNode, null, null, 13, null);
            if (adid$default == null || StringsKt__StringsJVMKt.isBlank(adid$default)) {
                if (adid$default2 == null) {
                    return;
                }
                if (StringsKt__StringsJVMKt.isBlank(adid$default2)) {
                    return;
                }
            }
            if (adid$default == null || StringsKt__StringsJVMKt.isBlank(adid$default)) {
                adResource2 = null;
            } else {
                AdResourceCode adResourceCode = adResource;
                if (adResourceCode == null || (listEmptyList = adResourceCode.getResourceFrameList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                adResource2 = null;
                for (AdResourceCode.AdData adData : listEmptyList) {
                    if (adData != null && (planData = adData.getPlanData()) != null && Intrinsics.areEqual(planData.getNode(), node)) {
                        adResource2 = planData;
                    }
                }
            }
            new AdMixView(context, parent, adResource2, adid$default2 == null ? null : programNode, listener).setOnCustomClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.ad.CampusAd$showMixAd$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    CampusAd.INSTANCE.navigate(context, it);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void showOperateAdid(final Context context, ViewGroup parent, String adid, FragmentManager manager, Function1<? super Boolean, Unit> listener) {
        List<AdResourceCode.AdData> listEmptyList;
        AdResourceCode.AdResource planData;
        try {
            String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(adid, "_", (String) null, 2, (Object) null);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfterLast$default(adid, "_", (String) null, 2, (Object) null));
            AdResourceCode adResourceCode = adResource;
            if (adResourceCode == null || (listEmptyList = adResourceCode.getResourceFrameList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            for (AdResourceCode.AdData adData : listEmptyList) {
                if (adData != null && (planData = adData.getPlanData()) != null && Intrinsics.areEqual(planData.getNode(), strSubstringBeforeLast$default)) {
                    String type = planData.getType();
                    if (Intrinsics.areEqual(type, AdType.SPLASH.getType())) {
                        if (intOrNull != null) {
                            int iIntValue = intOrNull.intValue();
                            if (parent != null) {
                                AdSplashView adSplashView = new AdSplashView(context, parent, planData, iIntValue);
                                adSplashView.setOnAdSkipClickListener(onAdSkipListener);
                                adSplashView.setOnSplashClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.ad.CampusAd$showOperateAdid$1$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                        invoke2(str);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(@NotNull String uri) {
                                        Intrinsics.checkNotNullParameter(uri, "uri");
                                        CampusAd.INSTANCE.navigate(context, uri);
                                    }
                                });
                            }
                        }
                        KVPreferences kVPreferences = KVPreferences.INSTANCE;
                        int i = playCounts + 1;
                        playCounts = i;
                        kVPreferences.put("campus_ad_play_counts", Integer.valueOf(i));
                        if (intOrNull != null) {
                            kVPreferences.put("ad_resource_splash_position", Integer.valueOf(intOrNull.intValue()));
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(type, AdType.POPUP.getType())) {
                        KVPreferences kVPreferences2 = KVPreferences.INSTANCE;
                        kVPreferences2.put("campus_ad_popup_counts" + strSubstringBeforeLast$default, Integer.valueOf(((Number) kVPreferences2.get("campus_ad_popup_counts" + strSubstringBeforeLast$default, 0)).intValue() + 1));
                        if (manager != null) {
                            AdDialogManager.INSTANCE.showDialog(manager, planData, strSubstringBeforeLast$default, listener, new Function1<String, Unit>() { // from class: com.tmall.campus.ad.CampusAd$showOperateAdid$1$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                    invoke2(str);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull String url) {
                                    Intrinsics.checkNotNullParameter(url, "url");
                                    CampusAd.INSTANCE.navigate(context, url);
                                }
                            });
                        }
                    } else if (Intrinsics.areEqual(strSubstringBeforeLast$default, AdNode.INLIST.getNode())) {
                        if (parent != null) {
                            new AdCustomView(context, parent, planData, intOrNull).setOnCustomClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.ad.CampusAd$showOperateAdid$1$4$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                    invoke2(str);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    CampusAd.INSTANCE.navigate(context, it);
                                }
                            });
                            return;
                        }
                        return;
                    } else {
                        if (parent != null) {
                            new AdCustomView(context, parent, planData, null, 8, null).setOnCustomClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.ad.CampusAd$showOperateAdid$1$5$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                    invoke2(str);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull String it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    CampusAd.INSTANCE.navigate(context, it);
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            SplashTracker.INSTANCE.showCampusAdError("CampusAd.showOperateAdid：" + e.getMessage());
        }
    }

    public final void showProgramAdid(Context context, ViewGroup parent, String adid, Function1<? super Boolean, Unit> listener, Integer location, NativeAd takuAdData) {
        try {
            final String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(adid, "_", (String) null, 2, (Object) null);
            String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(adid, "_", (String) null, 2, (Object) null);
            if (Intrinsics.areEqual(strSubstringAfterLast$default, AdProgramType.INLIST.getType())) {
                if (location == null || takuAdData == null || parent == null) {
                    return;
                }
                new TakuAdDataCacheView(context, parent, adid, takuAdData, listener);
                return;
            }
            if (Intrinsics.areEqual(strSubstringAfterLast$default, AdProgramType.BANNER.getType())) {
                if (!Intrinsics.areEqual(strSubstringBeforeLast$default, AdConfigNode.INDEX_GIRDLE.getProgramNode())) {
                    if (parent != null) {
                        new AdProgramView(context, parent, adid, listener, null, false, null, null, 240, null);
                        return;
                    }
                    return;
                }
                if (gridleState.containsKey(strSubstringBeforeLast$default) && (gridleState.get(strSubstringBeforeLast$default) == AdLoadState.LOADING || gridleState.get(strSubstringBeforeLast$default) == AdLoadState.LOADSUCCESS)) {
                    return;
                }
                gridleState.put(strSubstringBeforeLast$default, AdLoadState.LOADING);
                if (parent != null) {
                    new AdProgramView(context, parent, adid, listener, null, false, null, new Function1<UMNNativeAdBean, Unit>() { // from class: com.tmall.campus.ad.CampusAd$showProgramAdid$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(UMNNativeAdBean uMNNativeAdBean) {
                            invoke2(uMNNativeAdBean);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@Nullable UMNNativeAdBean uMNNativeAdBean) {
                            if (uMNNativeAdBean != null) {
                                CampusAd.gridleState.put(strSubstringBeforeLast$default, AdLoadState.LOADSUCCESS);
                            } else {
                                CampusAd.gridleState.put(strSubstringBeforeLast$default, AdLoadState.LOADFAIL);
                            }
                        }
                    }, 112, null);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(strSubstringAfterLast$default, AdProgramType.INSERT.getType())) {
                TakuInsertAdManager.INSTANCE.loadNativeInsertAd(strSubstringBeforeLast$default, context);
            }
        } catch (Exception e) {
            e.printStackTrace();
            SplashTracker.INSTANCE.showCampusAdError("CampusAd.showProgramAdid：" + e.getMessage());
        }
    }

    @NotNull
    public final AdShowType getAdShowType(@NotNull String adid) {
        AdShowType adShowType;
        Intrinsics.checkNotNullParameter(adid, "adid");
        try {
            if (StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfterLast$default(adid, "_", (String) null, 2, (Object) null)) != null) {
                adShowType = AdShowType.OPERATE;
            } else {
                adShowType = AdShowType.PROGRAM;
            }
            return adShowType;
        } catch (Exception unused) {
            return AdShowType.OPERATE;
        }
    }

    @Nullable
    public final String getExtension(@NotNull String nodeId, @NotNull String extKey) {
        List<AdResourceCode.AdData> resourceFrameList;
        AdResourceCode.AdResource planData;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(extKey, "extKey");
        AdResourceCode adResourceCode = adResource;
        if (adResourceCode == null || (resourceFrameList = adResourceCode.getResourceFrameList()) == null) {
            return null;
        }
        for (AdResourceCode.AdData adData : resourceFrameList) {
            if (adData != null && (planData = adData.getPlanData()) != null && Intrinsics.areEqual(planData.getNode(), nodeId)) {
                JSONObject ext = planData.getExt();
                if (ext != null) {
                    return ext.getString(extKey);
                }
                return null;
            }
        }
        return null;
    }

    @Nullable
    public final Integer getResourceCount(@NotNull String nodeId) {
        List<AdResourceCode.AdData> resourceFrameList;
        AdResourceCode.AdResource planData;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        AdResourceCode adResourceCode = adResource;
        if (adResourceCode == null || (resourceFrameList = adResourceCode.getResourceFrameList()) == null) {
            return null;
        }
        for (AdResourceCode.AdData adData : resourceFrameList) {
            if (Intrinsics.areEqual((adData == null || (planData = adData.getPlanData()) == null) ? null : planData.getNode(), nodeId)) {
                List<AdResourceCode.ResourceData> resources = adData.getPlanData().getResources();
                if (resources != null) {
                    return Integer.valueOf(resources.size());
                }
                return null;
            }
        }
        return null;
    }

    public final AdResourceCode getAdResourceData() {
        String str = (String) KVPreferences.INSTANCE.get("ad_resource_list", "");
        if (!StringsKt__StringsJVMKt.isBlank(str)) {
            return (AdResourceCode) JSON.parseObject(str, AdResourceCode.class);
        }
        return null;
    }

    public final void resetGridleProgramAd() {
        gridleState.clear();
    }

    public final String getSplashAdid(String nodeId, List<AdResourceCode.ResourceData> list) {
        try {
            AdResourceManager adResourceManager = AdResourceManager.INSTANCE;
            AdMapper adMapper = AdMapper.INSTANCE;
            if (!adResourceManager.checkAtLeastOneResource(adMapper.getResourceUrlList(list)) || !adMapper.splashResourceExist(adResource)) {
                return null;
            }
            int size = list.size();
            int iIntValue = (((Number) KVPreferences.INSTANCE.get("ad_resource_splash_position", -1)).intValue() + 1) % size;
            int i = 0;
            while (iIntValue >= 0 && iIntValue < size && i < size) {
                i++;
                AdResourceCode.ResourceData resourceData = list.get(iIntValue);
                String url = resourceData != null ? resourceData.getUrl() : null;
                if (url == null || StringsKt__StringsJVMKt.isBlank(url)) {
                    iIntValue = (iIntValue + 1) % size;
                } else {
                    AdResourceManager adResourceManager2 = AdResourceManager.INSTANCE;
                    if (adResourceManager2.checkResource(url, adResourceManager2.getAD_BASE_PATH())) {
                        return nodeId + '_' + iIntValue;
                    }
                    iIntValue = (iIntValue + 1) % size;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public final void setOnAdSkipListener(@Nullable Function0<Unit> listener) {
        onAdSkipListener = listener;
    }

    public final void navigate(Context context, String uriStr) {
        try {
            Uri uri = Uri.parse(uriStr);
            INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            if (iNavigator != null) {
                Intrinsics.checkNotNull(uri);
                iNavigator.openPage(context, uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "show_campusad_splash_daycounts")) {
            campusAdDayCounts = (value == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value)) == null) ? 2 : intOrNull.intValue();
        }
    }

    @NotNull
    public final List<String> getAdLocation(@NotNull String node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return Intrinsics.areEqual(node, AdNode.INLIST.getNode()) ? AdMapper.INSTANCE.getOperateFeedAdLcation(adResource) : Intrinsics.areEqual(node, AdConfigNode.INDEX_ITEM.getProgramNode()) ? AdMapper.INSTANCE.getProgramFeedAdLocation() : CollectionsKt__CollectionsKt.emptyList();
    }
}
