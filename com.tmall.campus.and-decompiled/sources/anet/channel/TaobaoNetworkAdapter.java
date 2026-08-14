package anet.channel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.Config;
import anet.channel.analysis.DefaultFullTraceAnalysis;
import anet.channel.analysis.DefaultFullTraceAnalysisV3;
import anet.channel.analysis.DefaultNetworkAnalysis;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.appmonitor.DefaultAppMonitor;
import anet.channel.assist.NetworkAssist;
import anet.channel.cache.AVFSCacheImpl;
import anet.channel.config.OrangeConfigImpl;
import anet.channel.encode.ZstdDictHelper;
import anet.channel.entity.ENV;
import anet.channel.entity.SessionType;
import anet.channel.flow.FlowStatHelper;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.log.TLogAdapter;
import anet.channel.session.okhttp.OkHttpConnector;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.StrategyTemplate;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ABSwitchUtils;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import anet.channel.util.Utils;
import anetwork.channel.cache.CacheConfig;
import anetwork.channel.cache.CacheManager;
import anetwork.channel.cache.CachePrediction;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.monitor.RRPSpeedCalculator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopUnitStrategy;
import mtopsdk.security.util.SignConstants;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class TaobaoNetworkAdapter implements Serializable {
    private static final String TAG = "awcn.TaobaoNetworkAdapter";
    public static AtomicBoolean isInited = new AtomicBoolean();
    private static AtomicBoolean isInitedAsync = new AtomicBoolean(false);
    public static HashMap<String, Object> initParams = new HashMap<>();

    public static void init(Context context, HashMap<String, Object> map) {
        if (isInited.compareAndSet(false, true)) {
            ALog.setLog(new TLogAdapter());
            ALog.m356e(TAG, "[Launcher] TaobaoNetworkAdapter init start!!!", null, new Object[0]);
            if (map == null || map.isEmpty()) {
                ALog.m356e(TAG, "[Launcher] TaobaoNetworkAdapter getBasicParams!!!", null, new Object[0]);
                map = GlobalAppRuntimeInfo.getBasicParams();
            }
            NetworkConfigCenter.setRemoteConfig(new OrangeConfigImpl());
            AppMonitor.setInstance(new DefaultAppMonitor());
            if (map != null) {
                initParams = map;
                if (map.containsKey("isNextLaunch")) {
                    AwcnConfig.setTbNextLaunch(true);
                }
                final String str = (String) map.get("process");
                try {
                    if (!TextUtils.isEmpty(str)) {
                        GlobalAppRuntimeInfo.setCurrentProcess(str);
                    }
                    String str2 = (String) map.get("onlineAppKey");
                    if (!TextUtils.isEmpty(str2)) {
                        GlobalAppRuntimeInfo.setAppkey(str2);
                    }
                    String str3 = (String) map.get("ttid");
                    if (!TextUtils.isEmpty(str3)) {
                        GlobalAppRuntimeInfo.setTtid(str3);
                    }
                    String str4 = (String) map.get("deviceId");
                    if (!TextUtils.isEmpty(str4)) {
                        GlobalAppRuntimeInfo.setUtdid(str4);
                    }
                    ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.TaobaoNetworkAdapter.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if ("com.taobao.taobao".equals(str)) {
                                Set<String> initHosts = HttpDispatcher.getInstance().getInitHosts();
                                if (initHosts == null) {
                                    initHosts = new TreeSet<>();
                                }
                                initHosts.add("orange-dc.m.taobao.com");
                                ALog.m356e(TaobaoNetworkAdapter.TAG, "[Launcher] TaobaoNetworkAdapter 1 amdc start!!!", null, "list", initHosts);
                                StrategyTemplate.getInstance().sendAmdcRequest(initHosts);
                                AwcnConfig.setPresetHostWhiteList("{\"orange-dc.m.taobao.com\":[\"acs\",\"1\",\"false\",\"2\"]}");
                                ArrayList arrayList = new ArrayList();
                                arrayList.add("orange-dc.m.taobao.com");
                                AwcnConfig.setLongAmdcWhiteList("[\"orange-dc.m.taobao.com\",\"amdc.m.taobao.com\"]");
                                StrategyTemplate.getInstance().localDnsLookupByHost(arrayList);
                            }
                        }
                    });
                } catch (Throwable th) {
                    ALog.m356e(TAG, "[Launcher] TaobaoNetworkAdapter set Params fail! error=" + th.toString(), null, new Object[0]);
                }
                if ("com.taobao.taobao".equals(str)) {
                    AwcnConfig.setAccsSessionCreateForbiddenInBg(true);
                    NetworkConfigCenter.setBindServiceOptimize(true);
                }
            }
            ALog.m356e(TAG, "[Launcher] TaobaoNetworkAdapter init end!!!", null, new Object[0]);
        }
    }

    public static void initAsync(final Context context) {
        if (isInitedAsync.compareAndSet(false, true)) {
            ALog.m356e(TAG, "[Launcher] TaobaoNetworkAdapter initAsync start!!!", null, new Object[0]);
            if (NetworkConfigCenter.isInitConfigAsync()) {
                ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.TaobaoNetworkAdapter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        TaobaoNetworkAdapter.initConfigAsync(context);
                        if (AwcnConfig.isOkHttpEnable()) {
                            OkHttpConnector.checkEnvAvailable();
                            OkHttpConnector.preBuildConnections();
                        }
                    }
                });
            } else {
                initConfigAsync(context);
                if (AwcnConfig.isOkHttpEnable()) {
                    OkHttpConnector.checkEnvAvailable();
                    OkHttpConnector.preBuildConnections();
                }
            }
            ALog.m356e(TAG, "[Launcher] TaobaoNetworkAdapter initAsync end!!!", null, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initConfigAsync(final Context context) {
        String str;
        String str2;
        AnalysisFactory.setInstance(new DefaultFullTraceAnalysis());
        AnalysisFactory.setV3Instance(new DefaultFullTraceAnalysisV3());
        NetworkAnalysis.setInstance(new DefaultNetworkAnalysis());
        RRPSpeedCalculator.getInstance().startTick();
        ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anet.channel.TaobaoNetworkAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (GlobalAppRuntimeInfo.isTargetProcess()) {
                        AVFSCacheImpl aVFSCacheImpl = new AVFSCacheImpl();
                        aVFSCacheImpl.initialize();
                        CacheManager.addCache(aVFSCacheImpl, new CachePrediction() { // from class: anet.channel.TaobaoNetworkAdapter.3.1
                            @Override // anetwork.channel.cache.CachePrediction
                            public boolean handleCache(String str3, Map<String, String> map) {
                                return "weex".equals(map.get(HttpHeaderConstant.F_REFER));
                            }
                        }, 1);
                        for (CacheConfig cacheConfig : NetworkConfigCenter.getHttpCacheConfigs()) {
                            Boolean boolIsABGlobalFeatureOpened = ABSwitchUtils.isABGlobalFeatureOpened(context, TextUtils.isEmpty(cacheConfig.getAbExperiment()) ? "network_http_cache_isolation" : "network_http_cache_" + cacheConfig.getAbExperiment());
                            if (boolIsABGlobalFeatureOpened != null && boolIsABGlobalFeatureOpened.booleanValue()) {
                                AVFSCacheImpl aVFSCacheImpl2 = new AVFSCacheImpl(cacheConfig);
                                aVFSCacheImpl2.initialize();
                                CacheManager.addCache(aVFSCacheImpl2, cacheConfig.getPrediction(), 1);
                            }
                        }
                    }
                } catch (Exception e) {
                    ALog.m355e(TaobaoNetworkAdapter.TAG, "[httpCacheInit]error.", null, e, new Object[0]);
                }
            }
        }, ThreadPoolExecutorFactory.Priority.NORMAL);
        HashMap<String, Object> basicParams = initParams;
        if (basicParams == null || basicParams.isEmpty()) {
            ALog.m356e(TAG, "[Launcher] TaobaoNetworkAdapter getBasicParams!!!", null, new Object[0]);
            basicParams = GlobalAppRuntimeInfo.getBasicParams();
        }
        if (basicParams == null) {
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String str3 = (String) basicParams.get("process");
        if ("com.taobao.taobao".equals(str3)) {
            if (AwcnConfig.isComplexConnectEnable()) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(MtopUnitStrategy.GUIDE_ONLINE_DOMAIN);
                jSONArray.put(MtopUnitStrategy.TRADE_ONLINE_DOMAIN);
                jSONArray.put("gw.alicdn.com");
                jSONArray.put("heic.alicdn.com");
                jSONArray.put("ossgw.alicdn.com");
                jSONArray.put("dorangesource.alicdn.com");
                jSONArray.put(MtopUnitStrategy.CENTER_ONLINE_DOMAIN);
                jSONArray.put("pages-fast.m.taobao.com");
                AwcnConfig.setComplexConnectWhiteList(jSONArray.toString());
            }
            ThreadPoolExecutorFactory.submitBackupTask(new Runnable() { // from class: anet.channel.TaobaoNetworkAdapter.4
                @Override // java.lang.Runnable
                public void run() {
                    ZstdDictHelper.loadZstdAttributesMap();
                }
            });
            boolean z = defaultSharedPreferences.getBoolean("DETECT_CENTER_ENABLE", true);
            AwcnConfig.setDetectCenterEnable(z);
            String str4 = (String) basicParams.get("onlineAppKey");
            AwcnConfig.setHttp3WhiteList("[\"umsgacs.m.taobao.com\"]");
            AwcnConfig.setHttp3VipBlackList("[\"2401:b180:2000:60::1\",\"2401:b180:2000:60::e\",\"2401:b180:2000:60::8\",\"2401:b180:2000:50::10\",\"2401:b180:2000:50::14\",\"2401:b180:2000:50::15\",\"2401:b180:2000:10::31\",\"2401:b180:2000:10::32\",\"2401:b180:2000:10::33\",\"2401:b180:2000::31\",\"2401:b180:2000::32\",\"2401:b180:2000::33\",\"203.119.244.129\",\"203.119.244.130\",\"203.119.244.131\",\"203.119.244.132\",\"203.119.244.133\",\"203.119.244.193\",\"203.119.244.194\",\"203.119.244.195\",\"203.119.244.196\",\"203.119.244.197\",\"47.246.64.88\",\"47.246.64.89\",\"47.246.64.84\",\"47.246.64.76\",\"47.246.64.68\",\"47.246.64.69\",\"47.246.64.77\",\"47.246.64.92\",\"47.246.103.30\",\"47.246.103.26\",\"47.246.103.25\",\"47.246.103.35\",\"47.246.103.22\",\"47.246.103.44\"]");
            AwcnConfig.set1RttHttp3WhiteList("[\"guide-acs.m.taobao.com\",\"trade-acs.m.taobao.com\",\"gw.alicdn.com\",\"heic.alicdn.com\",\"img.alicdn.com\",\"pages-fast.m.taobao.com\",\"acs.m.taobao.com\"]");
            AwcnConfig.setPreSessionWhiteList("[\"pages-fast.m.taobao.com\",\"guide-acs.m.taobao.com\",\"trade-acs.m.taobao.com\",\"gw.alicdn.com\",\"heic.alicdn.com\",\"img.alicdn.com\",\"acs.m.taobao.com\",\"huodong.taobao.com\"]");
            AwcnConfig.setHttp3DefaultEnable(ABSwitchUtils.isABGlobalFeatureOpened(context, "http3_network_opt_default") != null ? !r10.booleanValue() : true);
            if (GlobalAppRuntimeInfo.isLightMainProcess()) {
                ALog.m356e(TAG, "not need registerPresetSession and localDnsPresetDetect! ", null, new Object[0]);
            } else {
                if (AwcnConfig.isHttp3PreHostEnable()) {
                    if (!AwcnConfig.isHttp3DefaultEnable()) {
                        str2 = "{\"guide-acs.m.taobao.com\":[\"acs\",\"true\",\"0\"], \"trade-acs.m.taobao.com\":[\"acs\",\"true\",\"0\"],\"gw.alicdn.com\":[\"cdn\",\"true\",\"2\"],\"heic.alicdn.com\":[\"cdn\",\"true\",\"2\"],\"img.alicdn.com\":[\"cdn\",\"true\",\"2\"],\"acs.m.taobao.com\":[\"acs\",\"true\",\"0\"],\"huodong.taobao.com\":[\"cdn\",\"true\",\"2\"]}";
                    } else {
                        str2 = "{\"guide-acs.m.taobao.com\":[\"acs\",\"true\",\"0\"], \"trade-acs.m.taobao.com\":[\"acs\",\"true\",\"0\"],\"gw.alicdn.com\":[\"cdn\",\"true\",\"2\"],\"heic.alicdn.com\":[\"cdn\",\"true\",\"2\"],\"img.alicdn.com\":[\"cdn\",\"true\",\"2\"],\"pages-fast.m.taobao.com\":[\"cdn\",\"true\",\"2\"],\"acs.m.taobao.com\":[\"acs\",\"true\",\"0\"],\"huodong.taobao.com\":[\"cdn\",\"true\",\"2\"]}";
                    }
                    AwcnConfig.setPresetHostHttp3WhiteList(str2);
                    registerPresetHttp3Session(context, str4);
                    str = "{\"pages-fast.m.taobao.com\":[\"cdn\",\"true\"],\"taocaicai.m.taobao.com\":[\"cdn\",\"true\"],\"dorangesource.alicdn.com\":[\"cdn\",\"true\"],\"ossgw.alicdn.com\":[\"cdn\",\"true\"],\"acs.m.taobao.com\":[\"acs\",\"true\"],\"am.m.taobao.com\":[\"acs\",\"false\"],\"huodong.taobao.com\":[\"cdn\",\"true\"]}";
                } else {
                    str = "{\"guide-acs.m.taobao.com\":[\"acs\",\"true\"],\"trade-acs.m.taobao.com\":[\"acs\",\"true\"],\"gw.alicdn.com\":[\"cdn\",\"true\"], \"heic.alicdn.com\":[\"cdn\",\"true\"], \"pages-fast.m.taobao.com\":[\"cdn\",\"true\"],\"img.alicdn.com\":[\"cdn\",\"true\"],\"dorangesource.alicdn.com\":[\"cdn\",\"true\"],\"ossgw.alicdn.com\":[\"cdn\",\"true\"],\"acs.m.taobao.com\":[\"acs\",\"true\"],\"am.m.taobao.com\":[\"acs\",\"false\"],\"huodong.taobao.com\":[\"cdn\",\"true\"]}";
                }
                AwcnConfig.setPresetHostHttp2WhiteList(str);
                registerPresetSession(context, str4);
                ArrayList arrayList = new ArrayList();
                arrayList.add("mtlexternal.alibabausercontent.com");
                arrayList.add("video-zb.cloudvideocdn.taobao.com");
                arrayList.add("video-sh.cloudvideocdn.taobao.com");
                arrayList.add("guangguang.cloudvideocdn.taobao.com");
                arrayList.add("img.alicdn.com");
                arrayList.add(MtopUnitStrategy.CENTER_ONLINE_DOMAIN);
                arrayList.add("acs-mum.alibabachengdun.com");
                arrayList.add("poplayer.template.alibaba.com");
                arrayList.add("dinamicx.alibabausercontent.com");
                arrayList.add("zconfig.alibabausercontent.com");
                arrayList.add("yixiu-abtest.alicdn.com");
                arrayList.add("ilce.alicdn.com");
                arrayList.add("zres.alicdn.com");
                arrayList.add("hudong.alicdn.com");
                arrayList.add("mdike.alicdn.com");
                arrayList.add("miniapp-package-zcache.taobao.com");
                arrayList.add("login.m.taobao.com");
                arrayList.add("wwc.alicdn.com");
                arrayList.add("log.mmstat.com");
                arrayList.add("arms-retcode.aliyuncs.com");
                arrayList.add("fourier.taobao.com");
                arrayList.add("at.alicdn.com");
                arrayList.add("passport.taobao.com");
                arrayList.add("x.alicdn.com");
                arrayList.add("d.alicdn.com");
                arrayList.add("i.alicdn.com");
                arrayList.add("ynuf.aliapp.org");
                arrayList.add("s-gm.mmstat.com");
                arrayList.add("sjarvis.taobao.com");
                arrayList.add("assets.tbcdn.cn");
                arrayList.add("gw.alipayobjects.com");
                arrayList.add("tbexpand.alicdn.com");
                arrayList.add("infinite.m.taobao.com");
                arrayList.add("duang.alicdn.com");
                arrayList.add("alimama.cloudvideocdn.taobao.com");
                StrategyTemplate.getInstance().localDnsLookupByHost(arrayList);
            }
            AwcnConfig.setMultiConnectWhiteList("[\"gw.alicdn.com\",\"heic.alicdn.com\"]");
            AwcnConfig.setMtopInterceptorWhiteList("[\"guide-acs.m.taobao.com\",\"trade-acs.m.taobao.com\",\"acs.m.taobao.com\",\"h5api.m.tmall.com\",\"h5api.m.taobao.com\",\"pmbee.alicdn.com\",\"global.alicdn.com\",\"waimai-guide.ele.me\"]");
            AwcnConfig.setWifiFgForceCellWhiteList("[\"guide-acs.m.taobao.com\",\"trade-acs.m.taobao.com\",\"acs.m.taobao.com\",\"h5api.m.taobao.com\",\"h5api.m.tmall.com\",\"guide-acs4miniapp-inner.m.taobao.com\",\"heic.alicdn.com\",\"gw.alicdn.com\",\"g.alicdn.com\",\"ilce.alicdn.com\",\"img.alicdn.com\",\"pages-fast.m.taobao.com\",\"meta.m.taobao.com\",\"web.m.taobao.com\",\"pages.tmall.com\",\"pages.m.taobao.com\",\"market.m.taobao.com\",\"hudong.alicdn.com\",\"ugcdn.taobao.com\",\"dinamicx.alibabausercontent.com\",\"ossgw.alicdn.com\",\"taocaicai.m.taobao.com\",\"miniapp-package-zcache.taobao.com\",\"zconfig.alibabausercontent.com\",\"infinite.m.taobao.com\",\"dorangesource.alicdn.com\",\"item.taobao.com\",\"passport.taobao.com\",\"login.m.taobao.com\",\"atoken.m.taobao.com\",\"amdc.m.taobao.com\"]");
            AwcnConfig.setMtopAmdcWhiteList("[\"guide-acs.m.taobao.com\",\"trade-acs.m.taobao.com\",\"acs.m.taobao.com\"]");
            AwcnConfig.setDetectHostWhiteList("[\"guide-acs.m.taobao.com\", \"trade-acs.m.taobao.com\", \"gw.alicdn.com\", \"heic.alicdn.com\",\"acs.m.taobao.com\"]");
            AwcnConfig.setUrlMonitorRequestList("[\"orange-dc.m.taobao.com/api/config\",\"trade-acs.m.taobao.com/gw/mtop.taobao.newbuy.data.adjust\",\"trade-acs.m.taobao.com/gw/mtop.trade.order.build\",\"trade-acs.m.taobao.com/gw/mtop.trade.update.bag\",\"trade-acs.m.taobao.com/gw/mtop.taobao.order.queryboughtlistv2\",\"trade-acs.m.taobao.com/gw/mtop.taobao.order.query.detailv2\",\"pages-fast.m.taobao.com/\"]");
            AwcnConfig.setAllowFullLowLatencyUrlWhiteList("{\"url\":[\"trade-acs.m.taobao.com/gw/mtop.taobao.newbuy.data.adjust\",\"trade-acs.m.taobao.com/gw/mtop.trade.order.build\",\"trade-acs.m.taobao.com/gw/mtop.trade.update.bag\",\"trade-acs.m.taobao.com/gw/mtop.taobao.order.queryboughtlistv2\",\"trade-acs.m.taobao.com/gw/mtop.taobao.order.query.detailv2\"],\"mncBlack\":[\"\"],\"ping\":[\"200\"]}");
            AwcnConfig.setCookiePrintLogHostWhiteList("[\"ai.alimebot.taobao.com\"]");
            AwcnConfig.setAcceptEncodeHostWhiteList("[\"pages-fast.m.taobao.com\",\"pages-g.m.taobao.com\"]");
            AwcnConfig.setVpnFastDegradeHostWhiteList("{\"trade-acs.m.taobao.com\":[\"/gw/mtop.taobao.detail.data.get/1.0/\",\"/gw/mtop.trade.query.bag/5.0/\"],\"guide-acs.m.taobao.com\":[\"/gw/mtop.taobao.wireless.home.newface.awesome.get/1.0/\",\"/gw/mtop.relationrecommend.mtoprecommend.recommend/1.0/\",\"/gw/mtop.taobao.rate.detaillist.get/5.0/\",\"/gw/mtop.taobao.rate.component.render/1.0/\",\"/gw/mtop.taobao.rate.append.render/2.0/\",\"/gw/mtop.taobao.afc.linkinfo.get/1.0/\",\"/gw/mtop.cogman.container.nologin/1.0/\",\"/gw/mtop.taobao.volvo.mytaobao/1.0/\",\"/gw/mtop.relationrecommend.wirelessrecommend.recommend/2.0/\"],\"heic.alicdn.com\":\"*\",\"gw.alicdn.com\":\"*\",\"img.alicdn.com\":\"*\",\"g.alicdn.com\":\"*\",\"pages.tmall.com\":\"*\",\"market.m.taobao.com\":\"*\",\"huodong.taobao.com\":\"*\",\"guangguang.cloudvideocdn.taobao.com\":\"*\"}");
            AwcnConfig.setVpnFastDegradBizIdWhiteList("[\"15\",\"53\",\"51\"]");
            AwcnConfig.setHttp3BlackList(defaultSharedPreferences.getString("network_http3_black_list", null));
            AwcnConfig.setIpv6DetectEnable(defaultSharedPreferences.getBoolean("network_ipv6_detect", true));
            NetworkAssist.getAssistManager().initialize(context);
            if (((Boolean) basicParams.get("isDebuggable")).booleanValue()) {
                try {
                    Utils.invokeStaticMethodThrowException("com.taobao.android.request.analysis.RequestRecorder", "init", new Class[]{Context.class}, context);
                } catch (Exception e) {
                    ALog.m355e(TAG, "RequestRecorder error.", null, e, new Object[0]);
                }
            }
            FlowStatHelper.commitFlowStat();
            AwcnConfig.setHttp3Enable(defaultSharedPreferences.getBoolean("HTTP3_ENABLE", true));
            AwcnConfig.setVpnFastDegradeABEnable(ABSwitchUtils.isABGlobalFeatureOpened(context, "vpn_fast_degrade_closed") != null ? !r4.booleanValue() : true);
            Boolean boolIsABGlobalFeatureOpened = ABSwitchUtils.isABGlobalFeatureOpened(context, "network_multi_path");
            if (boolIsABGlobalFeatureOpened != null) {
                NetworkConfigCenter.setMultiPathABEnable(boolIsABGlobalFeatureOpened.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened2 = ABSwitchUtils.isABGlobalFeatureOpened(context, "network_body_timeout_checker");
            if (boolIsABGlobalFeatureOpened2 != null) {
                NetworkConfigCenter.setBodyTimeoutCheckerABEnable(boolIsABGlobalFeatureOpened2.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened3 = ABSwitchUtils.isABGlobalFeatureOpened(context, "android_nw_qos_queue");
            Boolean boolIsABGlobalFeatureOpened4 = ABSwitchUtils.isABGlobalFeatureOpened(context, "android_nw_qos_pacing");
            Boolean boolIsABGlobalFeatureOpened5 = ABSwitchUtils.isABGlobalFeatureOpened(context, "android_nw_qos_recv_wnd");
            if (boolIsABGlobalFeatureOpened3 != null) {
                AwcnConfig.setQoSQueueABSwitch(boolIsABGlobalFeatureOpened3.booleanValue());
            }
            if (boolIsABGlobalFeatureOpened4 != null) {
                AwcnConfig.setQoSPacingABSwitch(boolIsABGlobalFeatureOpened4.booleanValue());
            }
            if (boolIsABGlobalFeatureOpened5 != null) {
                AwcnConfig.setQoSRecvWndABSwitch(boolIsABGlobalFeatureOpened5.booleanValue());
            }
            String aBGlobalFeatureValue = ABSwitchUtils.getABGlobalFeatureValue(context, "network_cell_5g_bandwidth_quality_coeff");
            if (aBGlobalFeatureValue != null) {
                AwcnConfig.setCell5GBandwidthQualityCoeff(Double.parseDouble(aBGlobalFeatureValue));
            }
            String aBGlobalFeatureValue2 = ABSwitchUtils.getABGlobalFeatureValue(context, "network_cell_4g_bandwidth_quality_coeff");
            if (aBGlobalFeatureValue2 != null) {
                AwcnConfig.setCell4GBandwidthQualityCoeff(Double.parseDouble(aBGlobalFeatureValue2));
            }
            String aBGlobalFeatureValue3 = ABSwitchUtils.getABGlobalFeatureValue(context, "network_double_paths_slipdown_coeff");
            if (aBGlobalFeatureValue3 != null) {
                AwcnConfig.setDoublePathsSlipdownCoeff(Double.parseDouble(aBGlobalFeatureValue3));
            }
            Boolean boolIsABGlobalFeatureOpened6 = ABSwitchUtils.isABGlobalFeatureOpened(context, "network_session_async");
            if (boolIsABGlobalFeatureOpened6 != null) {
                NetworkConfigCenter.setGetSessionAsyncEnable(boolIsABGlobalFeatureOpened6.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened7 = ABSwitchUtils.isABGlobalFeatureOpened(context, "network_mtu_optimize");
            if (boolIsABGlobalFeatureOpened7 != null) {
                AwcnConfig.setMTUConnectOptimize(boolIsABGlobalFeatureOpened7.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened8 = ABSwitchUtils.isABGlobalFeatureOpened(context, "network_session_reuse_optimize");
            if (boolIsABGlobalFeatureOpened8 != null) {
                AwcnConfig.setSessionReuseOptimized(boolIsABGlobalFeatureOpened8.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened9 = ABSwitchUtils.isABGlobalFeatureOpened(context, "network_session_fast_timeout");
            if (boolIsABGlobalFeatureOpened9 != null) {
                NetworkConfigCenter.setSessionFastTimeoutEnable(boolIsABGlobalFeatureOpened9.booleanValue());
            }
            if (z) {
                SessionCenter.getInstance(new Config.Builder().setAppkey(str4).setEnv(ENV.ONLINE).build());
            }
        }
        if ("com.taobao.taobao:channel".equals(str3)) {
            NetworkConfigCenter.setCookieDisable(true);
            if (NetworkConfigCenter.isChannelLocalInstanceEnable()) {
                ALog.m356e(TAG, "localInstanceEnable", null, new Object[0]);
                NetworkConfigCenter.setRemoteNetworkServiceEnable(false);
            }
        }
        if ((Mtop.WIDGET_PROCESS_NAME.equals(str3) || Mtop.XIAOMI_WIDGET_PROCESS_NAME.equals(str3)) && NetworkConfigCenter.isWidgetLocalInstanceEnable()) {
            ALog.m356e(TAG, "localInstanceEnable", null, new Object[0]);
            NetworkConfigCenter.setRemoteNetworkServiceEnable(false);
        }
        recordInitEvent(basicParams);
    }

    private static void recordInitEvent(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put(SignConstants.MIDDLE_PARAM_ENV, map.get("envIndex"));
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str)) {
                str = Build.MANUFACTURER;
            }
            map2.put("brand", str);
            map2.put("model", Build.MODEL);
            map2.put("osVersion", Integer.valueOf(Build.VERSION.SDK_INT));
            map2.put("appKey", map.get("onlineAppKey"));
            map2.put("appVersion", GlobalAppRuntimeInfo.getAppVersion());
            map2.put("utdid", GlobalAppRuntimeInfo.getUtdid());
            map2.put("userId", map.get("userId"));
            map2.put("isDebuggable", map.get("isDebuggable"));
            map2.put("process", GlobalAppRuntimeInfo.getCurrentProcess());
            map2.put("packageName", map.get("packageName"));
            map2.put(XStateConstants.KEY_NETTYPE, NetworkStatusHelper.getFormatNetwork());
            if (Utils.isHarmonyOS()) {
                map2.put("isHarmonyOS", 1);
                map2.put("harmonyVersion", Utils.getHarmonyVersion());
            } else {
                map2.put("isHarmonyOS", 0);
            }
            AnalysisFactory.getV3Instance().recordAppStatus("App", map2.toString());
        } catch (Exception unused) {
            ALog.m356e(TAG, "[recordInitEvent]error.", null, new Object[0]);
        }
    }

    public static void registerPresetSession(Context context, String str) {
        try {
            for (Map.Entry<String, List<String>> entry : AwcnConfig.getPresetHostHttp2WhiteList().entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                String str2 = value.get(0);
                boolean z = Boolean.parseBoolean(value.get(1));
                StrategyTemplate.getInstance().registerConnProtocol(context, key, ConnProtocol.valueOf("http2", "0rtt", str2));
                getPresetSession(key, str, z);
            }
        } catch (Throwable th) {
            ALog.m356e(TAG, "[registerPresetSession]error." + th.toString(), null, new Object[0]);
        }
    }

    public static void registerPresetHttp3Session(Context context, String str) {
        try {
            for (Map.Entry<String, List<String>> entry : AwcnConfig.getPresetHostHttp3WhiteList().entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                String str2 = value.get(0);
                boolean z = Boolean.parseBoolean(value.get(1));
                StrategyTemplate.getInstance().registerHTTP3ConnProtocol(context, key, str2, Integer.parseInt(value.get(2)));
                getPresetSession(key, str, z);
            }
        } catch (Throwable th) {
            ALog.m356e(TAG, "[registerPresetHttp3Session]error." + th.toString(), null, new Object[0]);
        }
    }

    private static void getPresetSession(String str, String str2, boolean z) {
        if (z) {
            SessionCenter.getInstance(new Config.Builder().setAppkey(str2).setEnv(ENV.ONLINE).build()).get(HttpUrl.parse(StringUtils.concatString("https", "://", str)), SessionType.LONG_LINK, 0L);
        }
    }
}
