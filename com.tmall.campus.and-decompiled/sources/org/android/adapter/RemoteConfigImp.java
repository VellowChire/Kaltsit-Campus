package org.android.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import org.android.netutil.UtilTool;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: classes8.dex */
public class RemoteConfigImp {
    public static SharedPreferences coreSPreferences = null;
    public static boolean isOrangeValid = true;
    public static Context mContext;
    public static SharedPreferences mSPreferences;

    public static void register(Context context) {
        if (!isOrangeValid || context == null) {
            spduLog.Logi("tnetsdk.RemoteConfigImp", "RemoteConfigImp register fail");
            return;
        }
        mContext = context;
        try {
            OrangeConfig.getInstance().registerListener(new String[]{"tnet4Android_sdk"}, new OrangeConfigListenerV1() { // from class: org.android.adapter.RemoteConfigImp.1
                @Override // com.taobao.orange.OrangeConfigListenerV1
                public void onConfigUpdate(String str, boolean z) {
                    RemoteConfigImp.updateConfig(str);
                }
            });
        } catch (Exception unused) {
        }
        try {
            mSPreferences = context.getSharedPreferences("tnet_android_config", 0);
            coreSPreferences = getCoreSPreferences(context);
            SwitchConfig.setTLogEnable(getValueFromSP("tlog_enable_switch", true));
            SwitchConfig.setJniTLogEnable(getValueFromSP("jni_tlog_enable_switch", true));
            SwitchConfig.setJniTLogXquicLevel(getValueFromSP("jni_tlog_xquic_level", 2L));
            SwitchConfig.setQuicConnectTimeoutMS(getValueFromSP("quic_connect_timeout_ms", 5000L));
            SwitchConfig.setTcpConnectTimeoutMS(getValueFromSP("tcp_connect_timeout_ms", 6000L));
            SwitchConfig.setTunnelProxyEnable(getValueFromSP("tunnel_proxy_enable_switch", true));
            SwitchConfig.setRequestReadIdleTimeoutEnable(getValueFromSP("request_read_idle_timeout_switch", true));
            SwitchConfig.setHttp3OptEnable(getValueFromSP("http3_opt_develop_enable", true));
            SwitchConfig.setHttpZstdEncodeEnable(getValueFromSP("http_zstd_enable", true));
            SwitchConfig.setAgentFreeEnable(getValueFromSP("agent_free_enable", false));
            SwitchConfig.parseCommonSwitchConfigAndSet(getValueFromSP("common_switch_config", ""));
            SwitchConfig.setConnectFastTimeoutHostWhiteList(getValueFromSP("connect_fast_timeout_host_white_list", ""));
            SwitchConfig.setMultiNetworkHarmonyWhiteList(getValueFromSP("multi_network_harmony_white_list", ""));
            SwitchConfig.setWeakNetworkForceCellularHostWhiteList(getValueFromSP("weak_network_force_cellular_host_white_list", ""));
            SwitchConfig.setMpquicConnectCompensateHostWhiteList(getValueFromSP("mpquic_connect_compensate_host_white_list", ""));
            SwitchConfig.setRequestFastTimeoutParameterConfig(getValueFromSP("request_idle_timeout_parameter_config", ""));
            SwitchConfig.parseMpquicParameterConfigAndSet(getValueFromSP("mpquic_parameter_config", ""));
            SwitchConfig.setBackgroundMultiNetworkBrandBlockList(getValueFromSP("multi_network_background_brand_block_list", ""));
            SwitchConfig.setConnectOptionConfig(getValueFromSP("cdn_connect_option", ""));
            SwitchConfig.setDnsBlackConnectLockOptEnable(getValueFromSP("dns_black_connect_opt_v2_enable", true));
            if ("com.taobao.taobao".equals(UtilTool.getProcessName())) {
                SwitchConfig.setRequestLimitSpeedHostWhiteList(getValueFromSP("request_limit_speed_host_white_list", "[\"mtlexternal.alibabausercontent.com\"]"));
                SwitchConfig.setMultiSessionHostWhiteList(getValueFromSP("multi_session_host_white_list", "[\"heic.alicdn.com\",\"gw.alicdn.com\"]"));
                SwitchConfig.setRequestTimeoutURLBlockList(getValueFromSP("request_timeout_block_list", "{\"guide-acs.m.taobao.com\":[\"/gw/mtop.relationrecommend.mtoprecommend.recommendstream/1.0\"]}\n"));
                SwitchConfig.setQuic0RTTFastTimeoutHostWhiteList(getValueFromSP("quic_0rtt_connect_fast_timeout_host_white", "[\"pages-fast.m.taobao.com\"]"));
            }
            Boolean boolIsABGlobalFeatureOpened = UtilTool.isABGlobalFeatureOpened(context, "tnet_connect_fast_timeout_ab_enable");
            if (boolIsABGlobalFeatureOpened != null) {
                SwitchConfig.setConnectFastTimeoutABEnable(boolIsABGlobalFeatureOpened.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened2 = UtilTool.isABGlobalFeatureOpened(context, "tnet_tunnel_closed");
            if (boolIsABGlobalFeatureOpened2 != null) {
                SwitchConfig.setTunnelClosedABEnable(boolIsABGlobalFeatureOpened2.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened3 = UtilTool.isABGlobalFeatureOpened(context, "tnet_request_read_idle_timeout_ab_enable");
            if (boolIsABGlobalFeatureOpened3 != null) {
                SwitchConfig.setRequestReadIdleTimeoutABEnable(boolIsABGlobalFeatureOpened3.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened4 = UtilTool.isABGlobalFeatureOpened(context, "tnet_body_read_idle_timeout_ab_exp");
            if (boolIsABGlobalFeatureOpened4 != null) {
                SwitchConfig.setBodyReadIdleTimeoutABEnable(boolIsABGlobalFeatureOpened4.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened5 = UtilTool.isABGlobalFeatureOpened(context, "tnet_mpquic_compensate_enable");
            if (boolIsABGlobalFeatureOpened5 != null) {
                SwitchConfig.setMpquicCompensateABEnable(boolIsABGlobalFeatureOpened5.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened6 = UtilTool.isABGlobalFeatureOpened(context, "tnet_amdc_mp_disable");
            if (boolIsABGlobalFeatureOpened6 != null) {
                SwitchConfig.setAmdcMpPathABDisable(boolIsABGlobalFeatureOpened6.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened7 = UtilTool.isABGlobalFeatureOpened(context, "quic_connect_option_picture_enable");
            if (boolIsABGlobalFeatureOpened7 != null) {
                SwitchConfig.setQuicConnectOptionPictureABEnable(boolIsABGlobalFeatureOpened7.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened8 = UtilTool.isABGlobalFeatureOpened(context, "tnet_fec_enable");
            if (boolIsABGlobalFeatureOpened8 != null) {
                SwitchConfig.setFecABEnable(boolIsABGlobalFeatureOpened8.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened9 = UtilTool.isABGlobalFeatureOpened(context, "tnet_fec_mask_enable");
            if (boolIsABGlobalFeatureOpened9 != null) {
                SwitchConfig.setQuicFecMaskModeABEnable(boolIsABGlobalFeatureOpened9.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened10 = UtilTool.isABGlobalFeatureOpened(context, "tnet_qpack_enable");
            if (boolIsABGlobalFeatureOpened10 != null) {
                SwitchConfig.setQpackOptABEnable(boolIsABGlobalFeatureOpened10.booleanValue());
            }
        } catch (Exception e) {
            spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "register fail", e);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:152:0x0157
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static void updateConfig(java.lang.String r24) {
        /*
            Method dump skipped, instruction units count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.adapter.RemoteConfigImp.updateConfig(java.lang.String):void");
    }

    public static String getConfig(String str, String str2) {
        if (!isOrangeValid) {
            spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "no orange sdk", new Object[0]);
            return null;
        }
        try {
            return OrangeConfig.getInstance().getConfig("tnet4Android_sdk", str, str2);
        } catch (Exception unused) {
            spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "can not get config", new Object[0]);
            return null;
        }
    }

    public static void initConfigFromCoreSP(Context context) {
        try {
            SharedPreferences coreSPreferences2 = getCoreSPreferences(context);
            if (coreSPreferences2 == null) {
                spduLog.Tloge("tnetsdk.RemoteConfigImp", null, "init core config, sp is null", new Object[0]);
                return;
            }
            if ("com.taobao.taobao".equals(UtilTool.getProcessName())) {
                SwitchConfig.setMultiThreadOptEnable(coreSPreferences2.getBoolean("multi_thread_opt_enable", true));
                SwitchConfig.setCDNPublicKeyToPlainEnable(coreSPreferences2.getBoolean("cdn_pubkey_to_plain_enable", true));
                SwitchConfig.setSendAndRecvBodyOptimizeConfig(coreSPreferences2.getString("recv_body_opt_config", "{\"direct_enable\": \"true\", \"resize_host\": [\"img.alicdn.com\", \"heic.alicdn.com\",\"gw.alicdn.com\",\"guide-acs.m.taobao.com\",\"trade-acs.m.taobao.com\",\"guangguang.cloudvideocdn.taobao.com\",\"mtlexternal.alibabausercontent.com\"]}\n"));
            }
            SwitchConfig.setQuicSoPluginLoadEnable(coreSPreferences2.getBoolean("quic_so_plugin_load_enable", true));
            SwitchConfig.setQuic0RttOptEnable(coreSPreferences2.getBoolean("quic_0rtt_rate_opt_enable", true));
        } catch (Exception unused) {
        }
    }

    public static String getValueFromSP(String str, String str2) {
        try {
            SharedPreferences sharedPreferences = mSPreferences;
            if (sharedPreferences != null) {
                return sharedPreferences.getString(str, str2);
            }
        } catch (Exception unused) {
        }
        return str2;
    }

    public static void setValueToSP(String str, String str2) {
        try {
            SharedPreferences sharedPreferences = mSPreferences;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(str, str2).apply();
            }
        } catch (Exception unused) {
        }
    }

    public static boolean getValueFromSP(String str, boolean z) {
        try {
            SharedPreferences sharedPreferences = mSPreferences;
            if (sharedPreferences != null) {
                return sharedPreferences.getBoolean(str, z);
            }
        } catch (Exception unused) {
        }
        return z;
    }

    public static void setValueToSP(String str, boolean z) {
        try {
            SharedPreferences sharedPreferences = mSPreferences;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putBoolean(str, z).apply();
            }
        } catch (Exception unused) {
        }
    }

    public static void setValueToSP(String str, Long l) {
        try {
            SharedPreferences sharedPreferences = mSPreferences;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putLong(str, l.longValue()).apply();
            }
        } catch (Exception unused) {
        }
    }

    public static long getValueFromSP(String str, long j) {
        try {
            SharedPreferences sharedPreferences = mSPreferences;
            if (sharedPreferences != null) {
                return sharedPreferences.getLong(str, j);
            }
        } catch (Exception unused) {
        }
        return j;
    }

    public static void removeValueFromSP(String str) {
        try {
            SharedPreferences sharedPreferences = mSPreferences;
            if (sharedPreferences != null) {
                sharedPreferences.edit().remove(str).apply();
            }
        } catch (Exception unused) {
        }
    }

    public static SharedPreferences getCoreSPreferences(Context context) {
        if (coreSPreferences == null && context != null) {
            coreSPreferences = context.getSharedPreferences("network_core_init_config", 0);
        }
        return coreSPreferences;
    }
}
