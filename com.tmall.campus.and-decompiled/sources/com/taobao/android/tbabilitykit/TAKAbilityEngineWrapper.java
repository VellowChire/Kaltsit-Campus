package com.taobao.android.tbabilitykit;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.ability.builder.AbilityBuilder;
import com.meishu.sdk.core.view.DownloadView;
import com.taobao.android.TAKAbilityToolsImpl;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityGlobalInitConfig;
import com.taobao.android.abilitykit.AKDefaultAbilityBuilder;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.abilitykit.mega.Mega2AKBuilder;
import com.taobao.android.abilitykit.mega.MegaHubBuilder;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.AbilityUtils;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;
import com.taobao.android.nsmap.DxWidgetNsMap;
import com.taobao.android.tbabilitykit.locaition.TAKAbilityCheckLocationService;
import com.taobao.android.tbabilitykit.locaition.TAKAbilityStartLocationService;
import com.taobao.android.tbabilitykit.p1464dx.DXExposureAbility;
import com.taobao.android.tbabilitykit.p1464dx.DXPartialUpdateTemplateAbility;
import com.taobao.android.tbabilitykit.p1464dx.DXRefreshTemplateAbility;
import com.taobao.android.tbabilitykit.p1464dx.DXUpdateTemplateAbility;
import com.taobao.android.tbabilitykit.p1464dx.DXVideoPlayAbility;
import com.taobao.android.tbabilitykit.p1464dx.DXVideoViewAbility;
import com.taobao.android.tbabilitykit.p1464dx.pop.MegaDesignDxNsBuilder;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerAppendItemsAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerDeleteItemsAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerInsertItemsAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerInsertItemsByOffsetAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerModifyCurrentItemDataAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerRefreshDataAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerScrollToPositionAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerUpdateAllItemsAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerUpdateCurrentItemAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerUpdateItemsAbility;
import com.taobao.android.tbabilitykit.p1464dx.recycler.RecyclerUpdateStateAbility;
import com.taobao.android.tbabilitykit.p1464dx.viewpager.DXViewPagerChangeIndexAbility;
import com.taobao.android.tbabilitykit.p1464dx.webview.DXWebViewAbilityAbility;
import com.taobao.android.tbabilitykit.weex.pop.render.TAKAbilityHubModule;
import com.taobao.android.tbabilitykit.windvane.pop.render.TAKAbilityHubPlugin;
import com.taobao.android.uilike.p1465dx.DxWidgetService;
import com.taobao.android.weex_ability.WXBroadcastModule;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.TLog;
import com.taobao.weex.WXSDKEngine;
import com.taobao.weex.common.TypeModuleFactory;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class TAKAbilityEngineWrapper {
    private static boolean hasInit = false;
    private static AtomicBoolean sIsWebRegistered = new AtomicBoolean(false);

    public static void init() {
        if (hasInit) {
            return;
        }
        try {
            _init();
        } catch (Throwable th) {
            TLog.loge("AbilityKit", "TbAkInit", "init exp:" + AbilityUtils.getStackTrace(th));
        }
        hasInit = true;
    }

    public static void _init() {
        AKAbilityGlobalInitConfig.Builder builder = new AKAbilityGlobalInitConfig.Builder();
        HashMap<String, AKIBuilderAbility> map = new HashMap<>(200);
        MegaHubBuilder megaHubBuilder = new MegaHubBuilder(WXExceptionConfig.KEY_MTOP, "requestData", new MtopMapper());
        map.put("36174867460", megaHubBuilder);
        map.put("mtop", megaHubBuilder);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder = new AKDefaultAbilityBuilder(TAKAbilityStartLocationService.class);
        map.put("startLocationService", aKDefaultAbilityBuilder);
        map.put(TAKAbilityStartLocationService.STARTLOCATIONSERVICE, aKDefaultAbilityBuilder);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder2 = new AKDefaultAbilityBuilder(TAKAbilityCheckLocationService.class);
        map.put("checkLocationService", aKDefaultAbilityBuilder2);
        map.put(TAKAbilityCheckLocationService.CHECKLOCATIONSERVICE, aKDefaultAbilityBuilder2);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder3 = new AKDefaultAbilityBuilder(TAKSendBroadcastAbility.class);
        map.put("sendBroadcast", aKDefaultAbilityBuilder3);
        map.put(TAKSendBroadcastAbility.SENDBROADCAST, aKDefaultAbilityBuilder3);
        MegaHubBuilder megaHubBuilder2 = new MegaHubBuilder("SharePannel", "open", new ShareMapper());
        map.put("openShare", megaHubBuilder2);
        map.put("-5311945073853041490", megaHubBuilder2);
        Mega2AKBuilder mega2AKBuilder = new Mega2AKBuilder(new AbilityBuilder(BatchCompExposureAbility.class), BatchCompExposureAbility.API_BATCH_COMP_EXPOSURE);
        map.put(BatchCompExposureAbility.BATCH_COMP_EXPOSURE, mega2AKBuilder);
        map.put(BatchCompExposureAbility.API_BATCH_COMP_EXPOSURE, mega2AKBuilder);
        map.put("2783373117543948173", new MegaHubBuilder("zCache", "prefetch"));
        map.put(PopLayerAbility.SHOWPOPLAYER, new Mega2AKBuilder(new AbilityBuilder(PopLayerAbility.class), "show"));
        MegaHubBuilder megaHubBuilder3 = new MegaHubBuilder("stdPop", "showWeex2");
        map.put("6247991069320077767", megaHubBuilder3);
        map.put("showWeex2Pop", megaHubBuilder3);
        MegaHubBuilder megaHubBuilder4 = new MegaHubBuilder("stdPop", "changeSize");
        map.put("9130609484923694635", megaHubBuilder4);
        map.put("changeSTDPopSize", megaHubBuilder4);
        MegaHubBuilder megaHubBuilder5 = new MegaHubBuilder("stdPop", "showOldDx");
        map.put("3986215614396433045", megaHubBuilder5);
        map.put("showDxPop", megaHubBuilder5);
        MegaHubBuilder megaHubBuilder6 = new MegaHubBuilder("stdPop", "showDx");
        map.put("6190661440942079171", megaHubBuilder6);
        map.put("showStdDXPop", megaHubBuilder6);
        map.put("showStdDxPop", megaHubBuilder6);
        MegaHubBuilder megaHubBuilder7 = new MegaHubBuilder("stdPop", "showWeex");
        map.put("3531760516767156884", megaHubBuilder7);
        map.put("showWeexPop", megaHubBuilder7);
        MegaHubBuilder megaHubBuilder8 = new MegaHubBuilder("stdPop", "showH5");
        map.put("-2141506650088772581", megaHubBuilder8);
        map.put("showWindVanePop", megaHubBuilder8);
        MegaHubBuilder megaHubBuilder9 = new MegaHubBuilder("stdPop", "showUltron");
        map.put("5675667486637347457", megaHubBuilder9);
        map.put("showUltronPop", megaHubBuilder9);
        MegaHubBuilder megaHubBuilder10 = new MegaHubBuilder("stdPop", "showNative");
        map.put("3120050928529867108", megaHubBuilder10);
        map.put("showNativePop", megaHubBuilder10);
        MegaHubBuilder megaHubBuilder11 = new MegaHubBuilder("stdPop", "close");
        map.put("-5054721624037696157", megaHubBuilder11);
        map.put("dismissStdPop", megaHubBuilder11);
        map.put("-8725661404328822574", megaHubBuilder11);
        map.put("dismissWeexPop", megaHubBuilder11);
        map.put("-2460236430925693351", megaHubBuilder11);
        map.put("dismissWindVanePop", megaHubBuilder11);
        map.put("1450428148730664147", megaHubBuilder11);
        map.put("dismissDxPop", megaHubBuilder11);
        MegaHubBuilder megaHubBuilder12 = new MegaHubBuilder("actionSheet", "show");
        MegaHubBuilder megaHubBuilder13 = new MegaHubBuilder("actionSheet", AKConst.API_HIDE);
        map.put("5287615107804184871", megaHubBuilder12);
        map.put("-4433317478730044928", megaHubBuilder13);
        MegaHubBuilder megaHubBuilder14 = new MegaHubBuilder(WXBroadcastModule.NAME, "addEventListener");
        MegaHubBuilder megaHubBuilder15 = new MegaHubBuilder(WXBroadcastModule.NAME, "dispatchEvent");
        MegaHubBuilder megaHubBuilder16 = new MegaHubBuilder(WXBroadcastModule.NAME, "removeEventListener");
        map.put("-2919304423709841379", megaHubBuilder14);
        map.put("-2389238501438587909", megaHubBuilder15);
        map.put("8151353824511600005", megaHubBuilder16);
        map.put("-1539189599379090005", new MegaHubBuilder("kvStorage", AtomString.ATOM_EXT_clear));
        map.put("907788072915818654", new MegaHubBuilder("kvStorage", "getAllKeys"));
        map.put("-1412245266610504100", new MegaHubBuilder("kvStorage", "getCurrentInfo"));
        map.put("4255344915554475637", new MegaHubBuilder("kvStorage", "getItem"));
        map.put("36941670233356486", new MegaHubBuilder("kvStorage", "removeItem"));
        map.put("7761715384706918017", new MegaHubBuilder("kvStorage", "setItem"));
        map.put("-2537001326812726218", new MegaHubBuilder(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION, "check"));
        map.put("-3773705679919406269", new MegaHubBuilder(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION, "request"));
        map.put("7826242793715424349", new MegaHubBuilder("location", "getCache"));
        map.put("-3650228991512889007", new MegaHubBuilder("location", "request"));
        map.put("-1643122694260496165", new MegaHubBuilder("system", "openLocationSettings"));
        MegaHubBuilder megaHubBuilder17 = new MegaHubBuilder("appMonitor", "alarmSuccess", new AppMonitorMapper());
        map.put("6178545469881757715", megaHubBuilder17);
        map.put(AppMonitorUtils.TYPE_SUCCESS, megaHubBuilder17);
        MegaHubBuilder megaHubBuilder18 = new MegaHubBuilder("appMonitor", "alarmFail", new AppMonitorMapper());
        map.put("617925804773697203", megaHubBuilder18);
        map.put(AppMonitorUtils.TYPE_FAIL, megaHubBuilder18);
        MegaHubBuilder megaHubBuilder19 = new MegaHubBuilder("appMonitor", "counter", new AppMonitorMapper());
        map.put("-3175030764863182054", megaHubBuilder19);
        map.put(AppMonitorUtils.TYPE_COUNTER, megaHubBuilder19);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder4 = new AKDefaultAbilityBuilder(DXUpdateTemplateAbility.class);
        map.put("dxUpdateTemplate", aKDefaultAbilityBuilder4);
        map.put(DXUpdateTemplateAbility.DXDXUPDATETEMPLATE_DXUPDATETEMPLATE, aKDefaultAbilityBuilder4);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder5 = new AKDefaultAbilityBuilder(RecyclerUpdateStateAbility.class);
        map.put("recyclerUpdateState", aKDefaultAbilityBuilder5);
        map.put(RecyclerUpdateStateAbility.RECYCLERUPDATESTATE, aKDefaultAbilityBuilder5);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder6 = new AKDefaultAbilityBuilder(RecyclerAppendItemsAbility.class);
        map.put("recyclerAppendItems", aKDefaultAbilityBuilder6);
        map.put(RecyclerAppendItemsAbility.RECYCLERAPPENDITEMS, aKDefaultAbilityBuilder6);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder7 = new AKDefaultAbilityBuilder(RecyclerDeleteItemsAbility.class);
        map.put("recyclerDeleteItems", aKDefaultAbilityBuilder7);
        map.put(RecyclerDeleteItemsAbility.RECYCLERDELETEITEMS, aKDefaultAbilityBuilder7);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder8 = new AKDefaultAbilityBuilder(RecyclerInsertItemsAbility.class);
        map.put("recyclerInsertItems", aKDefaultAbilityBuilder8);
        map.put(RecyclerInsertItemsAbility.DXRECYCLERINSERTITEMS, aKDefaultAbilityBuilder8);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder9 = new AKDefaultAbilityBuilder(RecyclerInsertItemsByOffsetAbility.class);
        map.put("recyclerInsertItemsByOffset", aKDefaultAbilityBuilder9);
        map.put(RecyclerInsertItemsByOffsetAbility.RECYCLERINSERTITEMSBYOFFSET, aKDefaultAbilityBuilder9);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder10 = new AKDefaultAbilityBuilder(RecyclerUpdateAllItemsAbility.class);
        map.put("recyclerUpdateAllItems", aKDefaultAbilityBuilder10);
        map.put(RecyclerUpdateAllItemsAbility.RECYCLERUPDATEALLITEMS, aKDefaultAbilityBuilder10);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder11 = new AKDefaultAbilityBuilder(RecyclerUpdateCurrentItemAbility.class);
        map.put("recyclerUpdateCurrentItem", aKDefaultAbilityBuilder11);
        map.put(RecyclerUpdateCurrentItemAbility.RECYCLERUPDATECURRENTITEM, aKDefaultAbilityBuilder11);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder12 = new AKDefaultAbilityBuilder(RecyclerRefreshDataAbility.class);
        map.put("recyclerRefreshData", aKDefaultAbilityBuilder12);
        map.put(RecyclerRefreshDataAbility.RECYCLERREFRESHDATA, aKDefaultAbilityBuilder12);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder13 = new AKDefaultAbilityBuilder(RecyclerUpdateItemsAbility.class);
        map.put("recyclerUpdateItems", aKDefaultAbilityBuilder13);
        map.put(RecyclerUpdateItemsAbility.RECYCLERUPDATEITEMS, aKDefaultAbilityBuilder13);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder14 = new AKDefaultAbilityBuilder(RecyclerScrollToPositionAbility.class);
        map.put("recyclerScrollToPosition", aKDefaultAbilityBuilder14);
        map.put(RecyclerScrollToPositionAbility.RECYCLER_SCROLL_TO_POSITION, aKDefaultAbilityBuilder14);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder15 = new AKDefaultAbilityBuilder(RecyclerModifyCurrentItemDataAbility.class);
        map.put("recyclerModifyCurrentItemData", aKDefaultAbilityBuilder15);
        map.put(RecyclerModifyCurrentItemDataAbility.RECYCLERMODIFYCURRENTITEMDATA, aKDefaultAbilityBuilder15);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder16 = new AKDefaultAbilityBuilder(DXPartialUpdateTemplateAbility.class);
        map.put("partialUpdateTemplate", aKDefaultAbilityBuilder16);
        map.put(DXPartialUpdateTemplateAbility.DX_PARTIAL_UPDATE, aKDefaultAbilityBuilder16);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder17 = new AKDefaultAbilityBuilder(DXRefreshTemplateAbility.class);
        map.put("refreshTemplate", aKDefaultAbilityBuilder17);
        map.put(DXRefreshTemplateAbility.REFRESHTEMPLATE, aKDefaultAbilityBuilder17);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder18 = new AKDefaultAbilityBuilder(DXViewPagerChangeIndexAbility.class);
        map.put("viewPagerChangeIndex", aKDefaultAbilityBuilder18);
        map.put(DXViewPagerChangeIndexAbility.VIEWPAGERCHANGEINDEX, aKDefaultAbilityBuilder18);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder19 = new AKDefaultAbilityBuilder(DXExposureAbility.class);
        map.put("exposureAbility", aKDefaultAbilityBuilder19);
        map.put(DXExposureAbility.EXPOSURE_ABILITY, aKDefaultAbilityBuilder19);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder20 = new AKDefaultAbilityBuilder(DXVideoPlayAbility.class);
        map.put("videoControlAbility", aKDefaultAbilityBuilder20);
        map.put(DXVideoPlayAbility.VIDEO_CONTROL_ABILITY, aKDefaultAbilityBuilder20);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder21 = new AKDefaultAbilityBuilder(DXWebViewAbilityAbility.class);
        map.put("DXWebViewAbility", aKDefaultAbilityBuilder21);
        map.put(DXWebViewAbilityAbility.DXWEBVIEWABILITY, aKDefaultAbilityBuilder21);
        AKDefaultAbilityBuilder aKDefaultAbilityBuilder22 = new AKDefaultAbilityBuilder(DXVideoViewAbility.class);
        map.put("DXVideoViewAbility", aKDefaultAbilityBuilder22);
        map.put(DXVideoViewAbility.DXVIDEOVIEWABILITY, aKDefaultAbilityBuilder22);
        builder.withGlobalAbilityKitMap(map);
        builder.withAbilityRemoteDebugLog(new TAKAbilityRemoteDebugLogImpl());
        builder.withAbilityUTTracker(new TAKUTAbilityImpl());
        builder.withAbilityOpenUrl(new TAKOpenUrlAbilityImpl());
        builder.withToolInterface(new TAKAbilityToolsImpl());
        builder.withWidgetService(new DxWidgetService());
        AKAbilityEngine.init(builder.build());
        registerWeexAndWindvane();
        DxWidgetNsMap.INSTANCE.putMapBuilder(MegaDesignDxNsBuilder.NAME_SPACE_MEGA_DESIGN, MegaDesignDxNsBuilder.class);
    }

    public static void registerWeexAndWindvane() {
        if (sIsWebRegistered.compareAndSet(false, true)) {
            try {
                WXSDKEngine.registerModule("abilityHub", new TypeModuleFactory(TAKAbilityHubModule.class), true);
            } catch (Throwable th) {
                if (!(th instanceof NoClassDefFoundError)) {
                    th.printStackTrace();
                }
            }
            try {
                WVPluginManager.registerPlugin("AbilityHub", TAKAbilityHubPlugin.class);
            } catch (Throwable th2) {
                if (th2 instanceof NoClassDefFoundError) {
                    return;
                }
                th2.printStackTrace();
            }
        }
    }
}
