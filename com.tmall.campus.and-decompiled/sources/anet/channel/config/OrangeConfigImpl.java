package anet.channel.config;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.quic.Http3ConnectionDetector;
import anet.channel.statist.OrangeConfigStatistic;
import anet.channel.strategy.SchemeGuesser;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.SharePreferencesUtils;
import anetwork.channel.config.IRemoteConfig;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.http.NetworkSdkSetting;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.p115b.C4541e;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.ArrayList;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class OrangeConfigImpl implements IRemoteConfig {
    public static boolean mOrangeValid = true;

    @Override // anetwork.channel.config.IRemoteConfig
    public void register() {
        if (!mOrangeValid) {
            ALog.m359w("awcn.OrangeConfigImpl", "no orange sdk", null, new Object[0]);
            return;
        }
        try {
            OrangeConfig.getInstance().registerListener(new String[]{"networkSdk", "amdc", "network_navigator_task"}, new OrangeConfigListenerV1() { // from class: anet.channel.config.OrangeConfigImpl.1
                @Override // com.taobao.orange.OrangeConfigListenerV1
                public void onConfigUpdate(String str, boolean z) {
                    OrangeConfigImpl.this.onConfigUpdate(str);
                }
            });
            getConfig("networkSdk", "network_empty_scheme_https_switch", "true");
            getConfig("amdc", "amdc_control_mode", null);
        } catch (Exception e) {
            ALog.m355e("awcn.OrangeConfigImpl", "register fail", null, e, new Object[0]);
        }
    }

    @Override // anetwork.channel.config.IRemoteConfig
    public void unRegister() {
        if (!mOrangeValid) {
            ALog.m359w("awcn.OrangeConfigImpl", "no orange sdk", null, new Object[0]);
        } else {
            OrangeConfig.getInstance().unregisterListener(new String[]{"networkSdk"});
        }
    }

    public String getConfig(String... strArr) {
        if (!mOrangeValid) {
            ALog.m359w("awcn.OrangeConfigImpl", "no orange sdk", null, new Object[0]);
            return null;
        }
        try {
            return OrangeConfig.getInstance().getConfig(strArr[0], strArr[1], strArr[2]);
        } catch (Exception e) {
            ALog.m355e("awcn.OrangeConfigImpl", "get config failed!", null, e, new Object[0]);
            return null;
        }
    }

    public void onConfigUpdate(String str) {
        ALog.m357i("awcn.OrangeConfigImpl", "onConfigUpdate", null, "namespace", str);
        try {
            if ("networkSdk".equals(str)) {
                updateNetworkConfig(str);
            } else if ("amdc".equals(str)) {
                updateAmdcConfig(str);
            } else if ("network_navigator_task".equals(str)) {
                updateNetworkDnsConfig(str);
            }
        } catch (Throwable th) {
            AppMonitor.getInstance().commitStat(new OrangeConfigStatistic(str, th.getCause().toString()));
            ALog.m356e("awcn.OrangeConfigImpl", "onConfigUpdate error=" + th.toString(), null, "namespace", str);
        }
    }

    public final void updateNetworkDnsConfig(String str) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config = getConfig(str, "network_dns_biz_white_list", null);
            if (!TextUtils.isEmpty(config)) {
                AwcnConfig.setDnsOptWhiteList(config);
                editorEdit.putString("network_dns_opt_white_list", config).apply();
            } else {
                editorEdit.remove("network_dns_opt_white_list").apply();
            }
        } catch (Exception e) {
            ALog.m356e("awcn.OrangeConfigImpl", "setDnsOptWhiteList fail", null, C4541e.f11120a, e);
        }
    }

    public final void updateNetworkConfig(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i;
        String str10;
        int i2;
        String str11;
        int i3;
        String str12;
        int i4;
        String str13;
        int i5;
        String str14;
        int i6;
        String str15;
        int i7;
        String str16;
        int i8;
        String str17;
        int i9;
        String str18;
        int i10;
        String str19;
        int i11;
        String str20;
        int i12;
        String str21;
        int i13;
        String str22;
        int i14;
        String str23;
        int i15;
        String str24;
        int i16;
        String str25;
        int i17;
        String str26;
        int i18;
        String str27;
        int i19;
        String str28;
        int i20;
        String str29;
        int i21;
        String str30;
        int i22;
        String str31;
        int i23;
        String str32;
        int i24;
        String str33;
        int i25;
        String str34;
        int i26;
        String str35;
        int i27;
        String str36;
        int i28;
        String str37;
        int i29;
        String str38;
        int i30;
        String str39;
        int i31;
        String str40;
        int i32;
        String str41;
        int i33;
        String str42;
        int i34;
        String str43;
        int i35;
        String str44;
        int i36;
        String str45;
        int i37;
        String str46;
        int i38;
        String str47;
        int i39;
        String str48;
        int i40;
        String str49;
        int i41;
        String str50;
        int i42;
        String str51;
        int i43;
        String str52;
        int i44;
        String str53;
        int i45;
        String str54;
        int i46;
        String str55;
        int i47;
        String str56;
        int i48;
        String str57;
        int i49;
        String str58;
        int i50;
        String str59;
        int i51;
        String str60;
        int i52;
        String str61;
        int i53;
        String str62;
        int i54;
        String str63;
        int i55;
        String str64;
        int i56;
        String str65;
        int i57;
        String str66;
        int i58;
        String str67;
        int i59;
        String str68;
        int i60;
        String str69;
        int i61;
        String str70;
        int i62;
        String str71;
        int i63;
        String str72;
        int i64;
        String str73;
        int i65;
        String str74;
        int i66;
        String str75;
        int i67;
        String str76;
        int i68;
        String str77;
        int i69;
        String str78;
        int i70;
        String str79;
        int i71;
        String str80;
        int i72;
        String str81;
        int i73;
        String str82;
        int i74;
        String str83;
        int i75;
        String str84;
        int i76;
        String str85;
        int i77;
        String str86;
        int i78;
        String str87;
        int i79;
        String str88;
        int i80;
        String str89;
        int i81;
        String str90;
        int i82;
        String str91;
        int i83;
        String str92;
        int i84;
        String str93;
        int i85;
        String str94;
        int i86;
        String str95;
        int i87;
        String str96;
        int i88;
        String str97;
        int i89;
        String str98;
        int i90;
        String str99;
        int i91;
        String str100;
        int i92;
        String str101;
        int i93;
        String str102;
        int i94;
        String str103;
        int i95;
        String str104;
        int i96;
        String str105;
        int i97;
        String str106;
        int i98;
        String str107;
        int i99;
        String str108;
        int i100;
        String str109;
        int i101;
        String str110;
        int i102;
        String str111;
        int i103;
        String str112;
        int i104;
        String str113;
        int i105;
        String str114;
        int i106;
        String str115;
        int i107;
        String str116;
        int i108;
        String str117;
        int i109;
        String str118;
        int i110;
        String str119;
        int i111;
        String str120;
        int i112;
        String str121;
        int i113;
        String str122;
        int i114;
        String str123;
        int i115;
        String str124;
        int i116;
        String str125;
        int i117;
        String str126;
        int i118;
        String str127;
        int i119;
        String str128;
        int i120;
        String str129;
        int i121;
        String str130;
        int i122;
        String str131;
        int i123;
        String str132;
        int i124;
        String str133;
        int i125;
        String str134;
        int i126;
        String str135;
        int i127;
        String str136;
        int i128;
        String str137;
        int i129;
        String str138;
        int i130;
        String str139;
        int i131;
        String str140;
        int i132;
        String str141;
        int i133;
        String str142;
        int i134;
        String str143;
        int i135;
        String str144;
        int i136;
        String str145;
        int i137;
        String str146;
        int i138;
        String str147;
        int i139;
        String str148;
        int i140;
        String str149;
        int i141;
        String str150;
        int i142;
        String str151;
        int i143;
        String str152;
        int i144;
        String str153;
        int i145;
        String str154;
        int i146;
        String str155;
        int i147;
        String str156;
        int i148;
        String str157;
        int i149;
        String str158;
        int i150;
        String str159;
        int i151;
        String str160;
        int i152;
        String str161;
        int i153;
        String str162;
        int i154;
        String str163;
        int i155;
        String str164;
        int i156;
        String str165;
        int i157;
        String str166;
        int i158;
        String str167;
        int i159;
        String str168;
        int i160;
        String str169;
        int i161;
        String str170;
        int i162;
        String str171;
        int i163;
        String str172;
        int i164;
        String str173;
        int i165;
        String str174;
        int i166;
        String str175;
        int i167;
        String str176;
        int i168;
        String str177;
        int i169;
        String str178;
        int i170;
        String str179;
        int i171;
        String str180;
        int i172;
        try {
            SchemeGuesser.getInstance().setEnabled(Boolean.valueOf(getConfig(str, "network_empty_scheme_https_switch", "true")).booleanValue());
        } catch (Exception e) {
            ALog.m356e("awcn.OrangeConfigImpl", "setEnabled fail", null, C4541e.f11120a, e);
        }
        try {
            NetworkConfigCenter.setSpdyEnabled(Boolean.valueOf(getConfig(str, "network_spdy_enable_switch", "true")).booleanValue());
        } catch (Exception e2) {
            ALog.m356e("awcn.OrangeConfigImpl", "setSpdyEnabled fail", null, C4541e.f11120a, e2);
        }
        try {
            NetworkConfigCenter.setHttpCacheEnable(Boolean.valueOf(getConfig(str, "network_http_cache_switch", "true")).booleanValue());
            str2 = null;
        } catch (Exception e3) {
            str2 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttpCacheEnable fail", null, C4541e.f11120a, e3);
        }
        try {
            String config = getConfig(str, "network_http_cache_flag", str2);
            if (config != null) {
                NetworkConfigCenter.setCacheFlag(Long.valueOf(config).longValue());
            }
        } catch (Exception e4) {
            ALog.m356e("awcn.OrangeConfigImpl", "setCacheFlag fail", null, C4541e.f11120a, e4);
        }
        try {
            AwcnConfig.setHttpsSniEnable(Boolean.valueOf(getConfig(str, "network_https_sni_enable_switch", "true")).booleanValue());
            str3 = null;
        } catch (Exception e5) {
            str3 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttpsSniEnable fail", null, C4541e.f11120a, e5);
        }
        try {
            String config2 = getConfig(str, "network_accs_session_bg_switch", str3);
            if (!TextUtils.isEmpty(config2)) {
                AwcnConfig.setAccsSessionCreateForbiddenInBg(Boolean.valueOf(config2).booleanValue());
            }
        } catch (Exception e6) {
            ALog.m356e("awcn.OrangeConfigImpl", "setAccsSessionCreateForbiddenInBg fail", null, C4541e.f11120a, e6);
        }
        try {
            NetworkConfigCenter.setRequestStatisticSampleRate(Integer.valueOf(getConfig(str, "network_request_statistic_sample_rate", C4691b.f13847b)).intValue());
            str4 = null;
        } catch (Exception e7) {
            str4 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setRequestStatisticSampleRate fail", null, C4541e.f11120a, e7);
        }
        try {
            String config3 = getConfig(str, "network_request_forbidden_bg", str4);
            if (!TextUtils.isEmpty(config3)) {
                NetworkConfigCenter.setBgRequestForbidden(Boolean.valueOf(config3).booleanValue());
            }
            str5 = null;
        } catch (Exception e8) {
            str5 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setBgRequestForbidden fail", null, C4541e.f11120a, e8);
        }
        try {
            NetworkConfigCenter.updateWhiteListMap(getConfig(str, "network_url_white_list_bg", str5));
            str6 = null;
        } catch (Exception e9) {
            str6 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "updateWhiteListMap fail", null, C4541e.f11120a, e9);
        }
        try {
            String config4 = getConfig(str, "network_biz_white_list_bg", str6);
            if (!TextUtils.isEmpty(config4)) {
                NetworkConfigCenter.updateBizWhiteList(config4);
            }
            str7 = null;
        } catch (Exception e10) {
            str7 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "updateBizWhiteList fail", null, C4541e.f11120a, e10);
        }
        try {
            String config5 = getConfig(str, "network_amdc_preset_hosts", str7);
            if (!TextUtils.isEmpty(config5)) {
                AwcnConfig.setAmdcPresetHosts(config5);
            }
        } catch (Exception e11) {
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcPresetHosts fail", null, C4541e.f11120a, e11);
        }
        try {
            AwcnConfig.setHorseRaceEnable(Boolean.valueOf(getConfig(str, "network_horse_race_switch", "true")).booleanValue());
            str8 = null;
        } catch (Exception e12) {
            str8 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHorseRaceEnable fail", null, C4541e.f11120a, e12);
        }
        try {
            String config6 = getConfig(str, "network_http3_enable_switch", str8);
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config6)) {
                boolean zBooleanValue = Boolean.valueOf(config6).booleanValue();
                editorEdit.putBoolean("HTTP3_ENABLE", zBooleanValue);
                editorEdit.apply();
                AwcnConfig.setHttp3Enable(zBooleanValue);
            } else {
                editorEdit.remove("HTTP3_ENABLE");
                editorEdit.apply();
            }
        } catch (Exception e13) {
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3Enable fail", null, C4541e.f11120a, e13);
        }
        try {
            NetworkConfigCenter.setResponseBufferEnable(Boolean.valueOf(getConfig(str, "network_response_buffer_switch", "true")).booleanValue());
            i = 3;
            str9 = null;
        } catch (Exception e14) {
            str9 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setResponseBufferEnable fail", null, C4541e.f11120a, e14);
            i = 3;
        }
        try {
            String[] strArr = new String[i];
            strArr[0] = str;
            strArr[1] = "network_get_session_async_switch";
            strArr[2] = str9;
            String config7 = getConfig(strArr);
            if (!TextUtils.isEmpty(config7)) {
                boolean zBooleanValue2 = Boolean.valueOf(config7).booleanValue();
                SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                editorEdit2.putBoolean("SESSION_ASYNC_OPTIMIZE", zBooleanValue2);
                editorEdit2.apply();
            }
            i2 = 3;
            str10 = null;
        } catch (Exception e15) {
            str10 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "network_get_session_async_switch fail", null, C4541e.f11120a, e15);
            i2 = 3;
        }
        try {
            String[] strArr2 = new String[i2];
            strArr2[0] = str;
            strArr2[1] = "network_bg_forbid_request_threshold";
            strArr2[2] = str10;
            String config8 = getConfig(strArr2);
            if (!TextUtils.isEmpty(config8)) {
                int iIntValue = Integer.valueOf(config8).intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                NetworkConfigCenter.setBgForbidRequestThreshold(iIntValue);
            }
            i3 = 3;
            str11 = null;
        } catch (Exception e16) {
            str11 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setBgForbidRequestThreshold fail", null, C4541e.f11120a, e16);
            i3 = 3;
        }
        try {
            String[] strArr3 = new String[i3];
            strArr3[0] = str;
            strArr3[1] = "network_normal_thread_pool_executor_size";
            strArr3[2] = str11;
            String config9 = getConfig(strArr3);
            if (!TextUtils.isEmpty(config9)) {
                ThreadPoolExecutorFactory.setNormalExecutorPoolSize(Integer.valueOf(config9).intValue());
            }
            i4 = 3;
            str12 = null;
        } catch (Exception e17) {
            str12 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setNormalExecutorPoolSize fail", null, C4541e.f11120a, e17);
            i4 = 3;
        }
        try {
            String[] strArr4 = new String[i4];
            strArr4[0] = str;
            strArr4[1] = "network_monitor_requests";
            strArr4[2] = str12;
            String config10 = getConfig(strArr4);
            if (!TextUtils.isEmpty(config10)) {
                NetworkConfigCenter.setMonitorRequestList(config10);
            }
            i5 = 3;
            str13 = null;
        } catch (Exception e18) {
            str13 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMonitorRequestList fail", null, C4541e.f11120a, e18);
            i5 = 3;
        }
        try {
            String[] strArr5 = new String[i5];
            strArr5[0] = str;
            strArr5[1] = "network_biz_monitor_requests";
            strArr5[2] = str13;
            String config11 = getConfig(strArr5);
            if (!TextUtils.isEmpty(config11)) {
                NetworkConfigCenter.setMonitorRequestBizList(config11);
            }
            i6 = 3;
            str14 = null;
        } catch (Exception e19) {
            str14 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMonitorRequestBizList fail", null, C4541e.f11120a, e19);
            i6 = 3;
        }
        try {
            String[] strArr6 = new String[i6];
            strArr6[0] = str;
            strArr6[1] = "network_session_preset_hosts";
            strArr6[2] = str14;
            String config12 = getConfig(strArr6);
            if (!TextUtils.isEmpty(config12)) {
                AwcnConfig.registerPresetSessions(config12);
            }
            i7 = 3;
            str15 = null;
        } catch (Exception e20) {
            str15 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "registerPresetSessions fail", null, C4541e.f11120a, e20);
            i7 = 3;
        }
        try {
            String[] strArr7 = new String[i7];
            strArr7[0] = str;
            strArr7[1] = "network_url_degrade_list";
            strArr7[2] = str15;
            String config13 = getConfig(strArr7);
            if (!TextUtils.isEmpty(config13)) {
                NetworkConfigCenter.setDegradeRequestList(config13);
            }
            i8 = 3;
            str16 = null;
        } catch (Exception e21) {
            str16 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setDegradeRequestList fail", null, C4541e.f11120a, e21);
            i8 = 3;
        }
        try {
            String[] strArr8 = new String[i8];
            strArr8[0] = str;
            strArr8[1] = "network_delay_retry_request_no_network";
            strArr8[2] = str16;
            String config14 = getConfig(strArr8);
            if (!TextUtils.isEmpty(config14)) {
                NetworkConfigCenter.setRequestDelayRetryForNoNetwork(Boolean.valueOf(config14).booleanValue());
            }
            i9 = 3;
            str17 = null;
        } catch (Exception e22) {
            str17 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setRequestDelayRetryForNoNetwork fail", null, C4541e.f11120a, e22);
            i9 = 3;
        }
        try {
            String[] strArr9 = new String[i9];
            strArr9[0] = str;
            strArr9[1] = "network_bind_service_optimize";
            strArr9[2] = str17;
            String config15 = getConfig(strArr9);
            if (!TextUtils.isEmpty(config15)) {
                boolean zBooleanValue3 = Boolean.valueOf(config15).booleanValue();
                SharedPreferences.Editor editorEdit3 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                editorEdit3.putBoolean("SERVICE_OPTIMIZE", zBooleanValue3);
                editorEdit3.apply();
            }
            i10 = 3;
            str18 = null;
        } catch (Exception e23) {
            str18 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "network_bind_service_optimize fail", null, C4541e.f11120a, e23);
            i10 = 3;
        }
        try {
            String[] strArr10 = new String[i10];
            strArr10[0] = str;
            strArr10[1] = "network_forbid_next_launch_optimize";
            strArr10[2] = str18;
            String config16 = getConfig(strArr10);
            if (!TextUtils.isEmpty(config16)) {
                boolean zBooleanValue4 = Boolean.valueOf(config16).booleanValue();
                SharedPreferences.Editor editorEdit4 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
                editorEdit4.putBoolean("NEXT_LAUNCH_FORBID", zBooleanValue4);
                editorEdit4.apply();
            }
            i11 = 3;
            str19 = null;
        } catch (Exception e24) {
            str19 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "network_forbid_next_launch_optimize fail", null, C4541e.f11120a, e24);
            i11 = 3;
        }
        try {
            String[] strArr11 = new String[i11];
            strArr11[0] = str;
            strArr11[1] = "network_detect_enable_switch";
            strArr11[2] = str19;
            String config17 = getConfig(strArr11);
            if (!TextUtils.isEmpty(config17)) {
                AwcnConfig.setNetworkDetectEnable(Boolean.valueOf(config17).booleanValue());
            }
            i12 = 3;
            str20 = null;
        } catch (Exception e25) {
            str20 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setNetworkDetectEnable fail", null, C4541e.f11120a, e25);
            i12 = 3;
        }
        try {
            String[] strArr12 = new String[i12];
            strArr12[0] = str;
            strArr12[1] = "network_ipv6_global_enable_swtich";
            strArr12[2] = str20;
            String config18 = getConfig(strArr12);
            if (!TextUtils.isEmpty(config18)) {
                AwcnConfig.setIpv6Enable(Boolean.valueOf(config18).booleanValue());
            }
            i13 = 3;
            str21 = null;
        } catch (Exception e26) {
            str21 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setIpv6Enable fail", null, C4541e.f11120a, e26);
            i13 = 3;
        }
        try {
            String[] strArr13 = new String[i13];
            strArr13[0] = str;
            strArr13[1] = "network_xquic_cong_control";
            strArr13[2] = str21;
            String config19 = getConfig(strArr13);
            if (!TextUtils.isEmpty(config19)) {
                AwcnConfig.setXquicCongControl(Integer.valueOf(config19).intValue());
            }
            i14 = 3;
            str22 = null;
        } catch (Exception e27) {
            str22 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setXquicCongControl fail", null, C4541e.f11120a, e27);
            i14 = 3;
        }
        try {
            String[] strArr14 = new String[i14];
            strArr14[0] = str;
            strArr14[1] = "network_http3_detect_valid_time";
            strArr14[2] = str22;
            String config20 = getConfig(strArr14);
            if (!TextUtils.isEmpty(config20)) {
                Http3ConnectionDetector.setDetectValidTime(Long.valueOf(config20).longValue());
            }
            i15 = 3;
            str23 = null;
        } catch (Exception e28) {
            str23 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setDetectValidTime fail", null, C4541e.f11120a, e28);
            i15 = 3;
        }
        try {
            String[] strArr15 = new String[i15];
            strArr15[0] = str;
            strArr15[1] = "network_cookie_header_redundant_fix";
            strArr15[2] = str23;
            String config21 = getConfig(strArr15);
            if (!TextUtils.isEmpty(config21)) {
                AwcnConfig.setCookieHeaderRedundantFix(Boolean.valueOf(config21).booleanValue());
            }
            i16 = 3;
            str24 = null;
        } catch (Exception e29) {
            str24 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setCookieHeaderRedundantFix fail", null, C4541e.f11120a, e29);
            i16 = 3;
        }
        try {
            String[] strArr16 = new String[i16];
            strArr16[0] = str;
            strArr16[1] = "network_channel_local_instance_enable_switch";
            strArr16[2] = str24;
            String config22 = getConfig(strArr16);
            if (!TextUtils.isEmpty(config22)) {
                NetworkConfigCenter.setChannelLocalInstanceEnable(Boolean.valueOf(config22).booleanValue());
            }
            i17 = 3;
            str25 = null;
        } catch (Exception e30) {
            str25 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setChannelLocalInstanceEnable fail", null, C4541e.f11120a, e30);
            i17 = 3;
        }
        try {
            String[] strArr17 = new String[i17];
            strArr17[0] = str;
            strArr17[1] = "network_widget_local_instance_enable_switch";
            strArr17[2] = str25;
            String config23 = getConfig(strArr17);
            if (!TextUtils.isEmpty(config23)) {
                NetworkConfigCenter.setWidgetLocalInstanceEnable(Boolean.valueOf(config23).booleanValue());
            }
            i18 = 3;
            str26 = null;
        } catch (Exception e31) {
            str26 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setWidgetLocalInstanceEnable fail", null, C4541e.f11120a, e31);
            i18 = 3;
        }
        try {
            String[] strArr18 = new String[i18];
            strArr18[0] = str;
            strArr18[1] = "network_allow_spdy_when_bind_service_failed";
            strArr18[2] = str26;
            String config24 = getConfig(strArr18);
            if (!TextUtils.isEmpty(config24)) {
                NetworkConfigCenter.setAllowSpdyWhenBindServiceFailed(Boolean.valueOf(config24).booleanValue());
            }
            i19 = 3;
            str27 = null;
        } catch (Exception e32) {
            str27 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowSpdyWhenBindServiceFailed fail", null, C4541e.f11120a, e32);
            i19 = 3;
        }
        try {
            String[] strArr19 = new String[i19];
            strArr19[0] = str;
            strArr19[1] = "network_send_connect_info_by_service";
            strArr19[2] = str27;
            String config25 = getConfig(strArr19);
            if (!TextUtils.isEmpty(config25)) {
                AwcnConfig.setSendConnectInfoByService(Boolean.valueOf(config25).booleanValue());
            }
            i20 = 3;
            str28 = null;
        } catch (Exception e33) {
            str28 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSendConnectInfoByService fail", null, C4541e.f11120a, e33);
            i20 = 3;
        }
        try {
            String[] strArr20 = new String[i20];
            strArr20[0] = str;
            strArr20[1] = "network_http_dns_notify_white_list";
            strArr20[2] = str28;
            String config26 = getConfig(strArr20);
            if (!TextUtils.isEmpty(config26)) {
                AwcnConfig.setHttpDnsNotifyWhiteList(config26);
            }
            i21 = 3;
            str29 = null;
        } catch (Exception e34) {
            str29 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttpDnsNotifyWhiteList fail", null, C4541e.f11120a, e34);
            i21 = 3;
        }
        try {
            String[] strArr21 = new String[i21];
            strArr21[0] = str;
            strArr21[1] = "network_long_request_monitor_enable_switch";
            strArr21[2] = str29;
            String config27 = getConfig(strArr21);
            if (!TextUtils.isEmpty(config27)) {
                NetworkConfigCenter.setLongRequestMonitorEnable(Boolean.valueOf(config27).booleanValue());
            }
            i22 = 3;
            str30 = null;
        } catch (Exception e35) {
            str30 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setLongRequestMonitorEnable fail", null, C4541e.f11120a, e35);
            i22 = 3;
        }
        try {
            String[] strArr22 = new String[i22];
            strArr22[0] = str;
            strArr22[1] = "network_allow_add_ab_header_in_mtop";
            strArr22[2] = str30;
            String config28 = getConfig(strArr22);
            if (!TextUtils.isEmpty(config28)) {
                NetworkConfigCenter.setAllowAddABHeaderInMtop(Boolean.valueOf(config28).booleanValue());
            }
            i23 = 3;
            str31 = null;
        } catch (Exception e36) {
            str31 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowAddABHeaderInMtop fail", null, C4541e.f11120a, e36);
            i23 = 3;
        }
        try {
            String[] strArr23 = new String[i23];
            strArr23[0] = str;
            strArr23[1] = "network_decompress_switch";
            strArr23[2] = str31;
            String config29 = getConfig(strArr23);
            if (!TextUtils.isEmpty(config29)) {
                AwcnConfig.setDecompressOpened(Boolean.valueOf(config29).booleanValue());
            }
            i24 = 3;
            str32 = null;
        } catch (Exception e37) {
            str32 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setDecompressOpened fail", null, C4541e.f11120a, e37);
            i24 = 3;
        }
        try {
            String[] strArr24 = new String[i24];
            strArr24[0] = str;
            strArr24[1] = "network_support_set_wait_timeout_switch";
            strArr24[2] = str32;
            String config30 = getConfig(strArr24);
            if (!TextUtils.isEmpty(config30)) {
                AwcnConfig.setSupportSetWaitTimeoutOpened(Boolean.valueOf(config30).booleanValue());
            }
            i25 = 3;
            str33 = null;
        } catch (Exception e38) {
            str33 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSupportSetWaitTimeoutOpened fail", null, C4541e.f11120a, e38);
            i25 = 3;
        }
        try {
            String[] strArr25 = new String[i25];
            strArr25[0] = str;
            strArr25[1] = "network_mtu_wifi_opt_enable_switch";
            strArr25[2] = str33;
            String config31 = getConfig(strArr25);
            if (!TextUtils.isEmpty(config31)) {
                AwcnConfig.setMTUWifiOptEnable(Boolean.valueOf(config31).booleanValue());
            }
            i26 = 3;
            str34 = null;
        } catch (Exception e39) {
            str34 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMTUWifiOptEnable fail", null, C4541e.f11120a, e39);
            i26 = 3;
        }
        try {
            String[] strArr26 = new String[i26];
            strArr26[0] = str;
            strArr26[1] = "network_process_name_update_enable_switch";
            strArr26[2] = str34;
            String config32 = getConfig(strArr26);
            if (!TextUtils.isEmpty(config32)) {
                AwcnConfig.setProcessNameUpdateEnable(Boolean.valueOf(config32).booleanValue());
            }
            i27 = 3;
            str35 = null;
        } catch (Exception e40) {
            str35 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setProcessNameUpdateEnable fail", null, C4541e.f11120a, e40);
            i27 = 3;
        }
        try {
            String[] strArr27 = new String[i27];
            strArr27[0] = str;
            strArr27[1] = "network_header_ignore_case_enable_switch";
            strArr27[2] = str35;
            String config33 = getConfig(strArr27);
            if (!TextUtils.isEmpty(config33)) {
                AwcnConfig.setHeaderIgnoreCaseEnable(Boolean.valueOf(config33).booleanValue());
            }
            i28 = 3;
            str36 = null;
        } catch (Exception e41) {
            str36 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHeaderIgnoreCaseEnable fail", null, C4541e.f11120a, e41);
            i28 = 3;
        }
        try {
            String[] strArr28 = new String[i28];
            strArr28[0] = str;
            strArr28[1] = "network_pre_hot_opt_switch";
            strArr28[2] = str36;
            String config34 = getConfig(strArr28);
            if (!TextUtils.isEmpty(config34)) {
                AwcnConfig.setPreHotOptOpened(config34);
            }
            i29 = 3;
            str37 = null;
        } catch (Exception e42) {
            str37 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setLaunchOptOpened fail", null, C4541e.f11120a, e42);
            i29 = 3;
        }
        try {
            String[] strArr29 = new String[i29];
            strArr29[0] = str;
            strArr29[1] = "network_ipv6_detect_opt_switch";
            strArr29[2] = str37;
            String config35 = getConfig(strArr29);
            if (!TextUtils.isEmpty(config35)) {
                AwcnConfig.setIpv6DetectOptEnable(Boolean.valueOf(config35).booleanValue());
            }
            i30 = 3;
            str38 = null;
        } catch (Exception e43) {
            str38 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setIpv6DetectOptEnable fail", null, C4541e.f11120a, e43);
            i30 = 3;
        }
        try {
            String[] strArr30 = new String[i30];
            strArr30[0] = str;
            strArr30[1] = "network_amdc_stategy_opt_switch";
            strArr30[2] = str38;
            String config36 = getConfig(strArr30);
            if (!TextUtils.isEmpty(config36)) {
                AwcnConfig.setAmdcStrategyOptEnable(Boolean.valueOf(config36).booleanValue());
            }
            i31 = 3;
            str39 = null;
        } catch (Exception e44) {
            str39 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcStrategyOptEnable fail", null, C4541e.f11120a, e44);
            i31 = 3;
        }
        try {
            String[] strArr31 = new String[i31];
            strArr31[0] = str;
            strArr31[1] = "network_session_opt_switch";
            strArr31[2] = str39;
            String config37 = getConfig(strArr31);
            if (!TextUtils.isEmpty(config37)) {
                AwcnConfig.setSessionOptEnable(Boolean.valueOf(config37).booleanValue());
            }
            i32 = 3;
            str40 = null;
        } catch (Exception e45) {
            str40 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSessionOptEnable fail", null, C4541e.f11120a, e45);
            i32 = 3;
        }
        try {
            String[] strArr32 = new String[i32];
            strArr32[0] = str;
            strArr32[1] = "network_short_link_opt_switch";
            strArr32[2] = str40;
            String config38 = getConfig(strArr32);
            if (!TextUtils.isEmpty(config38)) {
                AwcnConfig.setShortLinkConnectEnable(Boolean.valueOf(config38).booleanValue());
            }
            i33 = 3;
            str41 = null;
        } catch (Exception e46) {
            str41 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setShortLinkConnectEnable fail", null, C4541e.f11120a, e46);
            i33 = 3;
        }
        try {
            String[] strArr33 = new String[i33];
            strArr33[0] = str;
            strArr33[1] = "network_not_allow_cookie_opt_v2_switch";
            strArr33[2] = str41;
            String config39 = getConfig(strArr33);
            if (!TextUtils.isEmpty(config39)) {
                AwcnConfig.setNotAllowCookieOpened(Boolean.valueOf(config39).booleanValue());
            }
            i34 = 3;
            str42 = null;
        } catch (Exception e47) {
            str42 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setNotAllowCookieOpened fail", null, C4541e.f11120a, e47);
            i34 = 3;
        }
        try {
            String[] strArr34 = new String[i34];
            strArr34[0] = str;
            strArr34[1] = "network_ssl_sp_opt_switch";
            strArr34[2] = str42;
            String config40 = getConfig(strArr34);
            if (!TextUtils.isEmpty(config40)) {
                AwcnConfig.setSslSpOptEnable(Boolean.valueOf(config40).booleanValue());
            }
            i35 = 3;
            str43 = null;
        } catch (Exception e48) {
            str43 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSslSpOptEnable fail", null, C4541e.f11120a, e48);
            i35 = 3;
        }
        try {
            String[] strArr35 = new String[i35];
            strArr35[0] = str;
            strArr35[1] = "network_cookie_retry_time_switch";
            strArr35[2] = str43;
            String config41 = getConfig(strArr35);
            if (!TextUtils.isEmpty(config41)) {
                AwcnConfig.setCookieRetryTime(Integer.valueOf(config41).intValue());
            }
            i36 = 3;
            str44 = null;
        } catch (Exception e49) {
            str44 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setCookieRetryTime fail", null, C4541e.f11120a, e49);
            i36 = 3;
        }
        try {
            String[] strArr36 = new String[i36];
            strArr36[0] = str;
            strArr36[1] = "network_fg_send_amdc_interval_time_switch";
            strArr36[2] = str44;
            String config42 = getConfig(strArr36);
            if (!TextUtils.isEmpty(config42)) {
                AwcnConfig.setFgSendAmdcIntervalTime(Long.parseLong(config42));
            }
            i37 = 3;
            str45 = null;
        } catch (Exception e50) {
            str45 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setFgSendAmdcIntervalTime fail", null, C4541e.f11120a, e50);
            i37 = 3;
        }
        try {
            String[] strArr37 = new String[i37];
            strArr37[0] = str;
            strArr37[1] = "network_amdc_strategy_update_switch";
            strArr37[2] = str45;
            String config43 = getConfig(strArr37);
            if (!TextUtils.isEmpty(config43)) {
                AwcnConfig.setAmdcStrategyUpdateEnable(Boolean.valueOf(config43).booleanValue());
            }
            i38 = 3;
            str46 = null;
        } catch (Exception e51) {
            str46 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcStrategyUpdateEnable fail", null, C4541e.f11120a, e51);
            i38 = 3;
        }
        try {
            String[] strArr38 = new String[i38];
            strArr38[0] = str;
            strArr38[1] = "network_launsh_opt_switch";
            strArr38[2] = str46;
            String config44 = getConfig(strArr38);
            if (!TextUtils.isEmpty(config44)) {
                AwcnConfig.setLaunchOptEnable(Boolean.valueOf(config44).booleanValue());
            }
            i39 = 3;
            str47 = null;
        } catch (Exception e52) {
            str47 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setLaunchOptEnable fail", null, C4541e.f11120a, e52);
            i39 = 3;
        }
        try {
            String[] strArr39 = new String[i39];
            strArr39[0] = str;
            strArr39[1] = "network_cookie_opt_switch";
            strArr39[2] = str47;
            String config45 = getConfig(strArr39);
            if (!TextUtils.isEmpty(config45)) {
                AwcnConfig.setCookieOptEnable(Boolean.valueOf(config45).booleanValue());
            }
            i40 = 3;
            str48 = null;
        } catch (Exception e53) {
            str48 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setCookieOptEnable fail", null, C4541e.f11120a, e53);
            i40 = 3;
        }
        try {
            String[] strArr40 = new String[i40];
            strArr40[0] = str;
            strArr40[1] = "network_uplink_encode_switch";
            strArr40[2] = str48;
            String config46 = getConfig(strArr40);
            if (!TextUtils.isEmpty(config46)) {
                AwcnConfig.setUplinkEncodeOpened(Boolean.valueOf(config46).booleanValue());
            }
            i41 = 3;
            str49 = null;
        } catch (Exception e54) {
            str49 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setUplinkEncodeOpened fail", null, C4541e.f11120a, e54);
            i41 = 3;
        }
        try {
            String[] strArr41 = new String[i41];
            strArr41[0] = str;
            strArr41[1] = "network_uplink_encode_update_switch";
            strArr41[2] = str49;
            String config47 = getConfig(strArr41);
            if (!TextUtils.isEmpty(config47)) {
                AwcnConfig.setUplinkEncodeUpdateOpened(Boolean.valueOf(config47).booleanValue());
            }
            i42 = 3;
            str50 = null;
        } catch (Exception e55) {
            str50 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setUplinkEncodeUpdateOpened fail", null, C4541e.f11120a, e55);
            i42 = 3;
        }
        try {
            String[] strArr42 = new String[i42];
            strArr42[0] = str;
            strArr42[1] = "network_uplink_compress_host_white_list";
            strArr42[2] = str50;
            String config48 = getConfig(strArr42);
            SharedPreferences.Editor editorEdit5 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config48)) {
                AwcnConfig.setUplinkEncodeHostWhiteList(config48);
                editorEdit5.putString("network_uplink_compress_host_white_list", config48);
                editorEdit5.apply();
            } else {
                editorEdit5.remove("network_uplink_compress_host_white_list");
                editorEdit5.apply();
            }
            i43 = 3;
            str51 = null;
        } catch (Exception e56) {
            str51 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setUplinkEncodeHostWhiteList fail", null, C4541e.f11120a, e56);
            i43 = 3;
        }
        try {
            String[] strArr43 = new String[i43];
            strArr43[0] = str;
            strArr43[1] = "network_ipv6_down_grade_host_white_list";
            strArr43[2] = str51;
            String config49 = getConfig(strArr43);
            SharedPreferences.Editor editorEdit6 = SharePreferencesUtils.getCorePreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config49)) {
                AwcnConfig.setIpv6DowngradeWhiteList(config49);
                editorEdit6.putString("network_ipv6_down_grade_host_white_list_key", config49);
                editorEdit6.apply();
            } else {
                editorEdit6.remove("network_ipv6_down_grade_host_white_list_key");
                editorEdit6.apply();
            }
            i44 = 3;
            str52 = null;
        } catch (Exception e57) {
            str52 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setIpv6DowngradeWhiteList fail", null, C4541e.f11120a, e57);
            i44 = 3;
        }
        try {
            String[] strArr44 = new String[i44];
            strArr44[0] = str;
            strArr44[1] = "network_mtop_interceptor_host_white_list_switch";
            strArr44[2] = str52;
            String config50 = getConfig(strArr44);
            SharedPreferences.Editor editorEdit7 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config50)) {
                AwcnConfig.setMtopInterceptorWhiteList(config50);
                editorEdit7.putString("network_mtop_interceptor_host_white_list", config50);
                editorEdit7.apply();
            } else {
                editorEdit7.remove("network_mtop_interceptor_host_white_list");
                editorEdit7.apply();
            }
            i45 = 3;
            str53 = null;
        } catch (Exception e58) {
            str53 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMtopInterceptorWhiteList fail", null, C4541e.f11120a, e58);
            i45 = 3;
        }
        try {
            String[] strArr45 = new String[i45];
            strArr45[0] = str;
            strArr45[1] = "network_interceptor_opt_switch";
            strArr45[2] = str53;
            String config51 = getConfig(strArr45);
            if (!TextUtils.isEmpty(config51)) {
                AwcnConfig.setInterceptorOptType(Long.valueOf(config51).longValue());
            }
            i46 = 3;
            str54 = null;
        } catch (Exception e59) {
            str54 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setInterceptorOptType fail", null, C4541e.f11120a, e59);
            i46 = 3;
        }
        try {
            String[] strArr46 = new String[i46];
            strArr46[0] = str;
            strArr46[1] = "network_uplink_compress_url_white_list";
            strArr46[2] = str54;
            String config52 = getConfig(strArr46);
            SharedPreferences.Editor editorEdit8 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config52)) {
                AwcnConfig.setUplinkEncodeUrlWhiteList(config52);
                editorEdit8.putString("network_uplink_compress_url_white_list", config52);
                editorEdit8.apply();
            } else {
                editorEdit8.remove("network_uplink_compress_url_white_list");
                editorEdit8.apply();
            }
            i47 = 3;
            str55 = null;
        } catch (Exception e60) {
            str55 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setUplinkEncodeUrlWhiteList fail", null, C4541e.f11120a, e60);
            i47 = 3;
        }
        try {
            String[] strArr47 = new String[i47];
            strArr47[0] = str;
            strArr47[1] = "network_low_latency_url_white_list";
            strArr47[2] = str55;
            String config53 = getConfig(strArr47);
            SharedPreferences.Editor editorEdit9 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config53)) {
                AwcnConfig.setAllowFullLowLatencyUrlWhiteList(config53);
                editorEdit9.putString("network_low_latency_url_white_list_key", config53);
                editorEdit9.apply();
            } else {
                editorEdit9.remove("network_low_latency_url_white_list_key");
                editorEdit9.apply();
            }
            i48 = 3;
            str56 = null;
        } catch (Exception e61) {
            str56 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowFullLowLatencyUrlWhiteList fail", null, C4541e.f11120a, e61);
            i48 = 3;
        }
        try {
            String[] strArr48 = new String[i48];
            strArr48[0] = str;
            strArr48[1] = "network_mtu_white_list";
            strArr48[2] = str56;
            String config54 = getConfig(strArr48);
            SharedPreferences.Editor editorEdit10 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config54)) {
                AwcnConfig.setMtuWhiteList(config54);
                editorEdit10.putString("network_mtu_white_list_key", config54);
                editorEdit10.apply();
            } else {
                editorEdit10.remove("network_mtu_white_list_key");
                editorEdit10.apply();
            }
            i49 = 3;
            str57 = null;
        } catch (Exception e62) {
            str57 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMtuWhiteList fail", null, C4541e.f11120a, e62);
            i49 = 3;
        }
        try {
            String[] strArr49 = new String[i49];
            strArr49[0] = str;
            strArr49[1] = "network_rum_params_list";
            strArr49[2] = str57;
            String config55 = getConfig(strArr49);
            SharedPreferences.Editor editorEdit11 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config55)) {
                AwcnConfig.setRumParams(config55);
                editorEdit11.putString("network_rum_params_list_key", config55);
                editorEdit11.apply();
            } else {
                editorEdit11.remove("network_rum_params_list_key");
                editorEdit11.apply();
            }
            i50 = 3;
            str58 = null;
        } catch (Exception e63) {
            str58 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setRumParams fail", null, C4541e.f11120a, e63);
            i50 = 3;
        }
        try {
            String[] strArr50 = new String[i50];
            strArr50[0] = str;
            strArr50[1] = "network_pre_host_white_list_switch";
            strArr50[2] = str58;
            String config56 = getConfig(strArr50);
            SharedPreferences.Editor editorEdit12 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config56)) {
                AwcnConfig.setPresetHostWhiteList(config56);
                editorEdit12.putString("network_pre_host_white_list", config56);
                editorEdit12.apply();
            } else {
                editorEdit12.remove("network_pre_host_white_list");
                editorEdit12.apply();
            }
            i51 = 3;
            str59 = null;
        } catch (Exception e64) {
            str59 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setPresetHostWhiteList fail", null, C4541e.f11120a, e64);
            i51 = 3;
        }
        try {
            String[] strArr51 = new String[i51];
            strArr51[0] = str;
            strArr51[1] = "network_scene_bwe_estimator_list_switch";
            strArr51[2] = str59;
            String config57 = getConfig(strArr51);
            SharedPreferences.Editor editorEdit13 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config57)) {
                AwcnConfig.setSceneBWEstimatorList(config57);
                editorEdit13.putString("network_scene_bwe_estimator_list_key", config57);
                editorEdit13.apply();
            } else {
                editorEdit13.remove("network_scene_bwe_estimator_list_key");
                editorEdit13.apply();
            }
            i52 = 3;
            str60 = null;
        } catch (Exception e65) {
            str60 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSceneBWEstimatorList fail", null, C4541e.f11120a, e65);
            i52 = 3;
        }
        try {
            String[] strArr52 = new String[i52];
            strArr52[0] = str;
            strArr52[1] = "network_pre_host_HTTP3_white_list_switch";
            strArr52[2] = str60;
            String config58 = getConfig(strArr52);
            SharedPreferences.Editor editorEdit14 = SharePreferencesUtils.getCorePreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config58)) {
                AwcnConfig.setPresetHostHttp3WhiteList(config58);
                editorEdit14.putString("network_pre_host_http3_white_list", config58);
                editorEdit14.apply();
            } else {
                editorEdit14.remove("network_pre_host_http3_white_list");
                editorEdit14.apply();
            }
            i53 = 3;
            str61 = null;
        } catch (Exception e66) {
            str61 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setPresetHostHttp3WhiteList fail", null, C4541e.f11120a, e66);
            i53 = 3;
        }
        try {
            String[] strArr53 = new String[i53];
            strArr53[0] = str;
            strArr53[1] = "network_pre_host_HTTP2_white_list_switch";
            strArr53[2] = str61;
            String config59 = getConfig(strArr53);
            SharedPreferences.Editor editorEdit15 = SharePreferencesUtils.getCorePreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config59)) {
                AwcnConfig.setPresetHostHttp2WhiteList(config59);
                editorEdit15.putString("network_pre_host_http2_white_list", config59);
                editorEdit15.apply();
            } else {
                editorEdit15.remove("network_pre_host_http2_white_list");
                editorEdit15.apply();
            }
            i54 = 3;
            str62 = null;
        } catch (Exception e67) {
            str62 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setPresetHostHttp2WhiteList fail", null, C4541e.f11120a, e67);
            i54 = 3;
        }
        try {
            String[] strArr54 = new String[i54];
            strArr54[0] = str;
            strArr54[1] = "network_smooth_reconnect_switch";
            strArr54[2] = str62;
            String config60 = getConfig(strArr54);
            if (!TextUtils.isEmpty(config60)) {
                AwcnConfig.setSmoothReconnectEnable(Boolean.valueOf(config60).booleanValue());
            }
            i55 = 3;
            str63 = null;
        } catch (Exception e68) {
            str63 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSmoothReconnectEnable fail", null, C4541e.f11120a, e68);
            i55 = 3;
        }
        try {
            String[] strArr55 = new String[i55];
            strArr55[0] = str;
            strArr55[1] = "network_smooth_reconnect_opt_switch";
            strArr55[2] = str63;
            String config61 = getConfig(strArr55);
            if (!TextUtils.isEmpty(config61)) {
                AwcnConfig.setSmoothReconnectOptOpened(Boolean.valueOf(config61).booleanValue());
            }
            i56 = 3;
            str64 = null;
        } catch (Exception e69) {
            str64 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSmoothReconnectOptOpened fail", null, C4541e.f11120a, e69);
            i56 = 3;
        }
        try {
            String[] strArr56 = new String[i56];
            strArr56[0] = str;
            strArr56[1] = "network_wifi_fg_force_cell_opt_switch";
            strArr56[2] = str64;
            String config62 = getConfig(strArr56);
            if (!TextUtils.isEmpty(config62)) {
                AwcnConfig.setWifiUnavailableUseCellOptOpened(Boolean.valueOf(config62).booleanValue());
            }
            i57 = 3;
            str65 = null;
        } catch (Exception e70) {
            str65 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setWifiUnavailableUseCellOptOpened fail", null, C4541e.f11120a, e70);
            i57 = 3;
        }
        try {
            String[] strArr57 = new String[i57];
            strArr57[0] = str;
            strArr57[1] = "network_bg_not_force_cell_opt_switch";
            strArr57[2] = str65;
            String config63 = getConfig(strArr57);
            if (!TextUtils.isEmpty(config63)) {
                AwcnConfig.setBgNotForceCellOptOpened(Boolean.valueOf(config63).booleanValue());
            }
            i58 = 3;
            str66 = null;
        } catch (Exception e71) {
            str66 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setBgNotForceCellOptOpened fail", null, C4541e.f11120a, e71);
            i58 = 3;
        }
        try {
            String[] strArr58 = new String[i58];
            strArr58[0] = str;
            strArr58[1] = "network_replace_strategy_opt_switch";
            strArr58[2] = str66;
            String config64 = getConfig(strArr58);
            if (!TextUtils.isEmpty(config64)) {
                AwcnConfig.setReplaceStrategyOpened(Boolean.valueOf(config64).booleanValue());
            }
            i59 = 3;
            str67 = null;
        } catch (Exception e72) {
            str67 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setReplaceStrategyOpened fail", null, C4541e.f11120a, e72);
            i59 = 3;
        }
        try {
            String[] strArr59 = new String[i59];
            strArr59[0] = str;
            strArr59[1] = "network_vpn_detect_racing_switch";
            strArr59[2] = str67;
            String config65 = getConfig(strArr59);
            if (!TextUtils.isEmpty(config65)) {
                AwcnConfig.setVpnDetectRacingOpened(Boolean.valueOf(config65).booleanValue());
            }
            i60 = 3;
            str68 = null;
        } catch (Exception e73) {
            str68 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnDetectRacingOpened fail", null, C4541e.f11120a, e73);
            i60 = 3;
        }
        try {
            String[] strArr60 = new String[i60];
            strArr60[0] = str;
            strArr60[1] = "network_wifi_detect_opt_switch";
            strArr60[2] = str68;
            String config66 = getConfig(strArr60);
            if (!TextUtils.isEmpty(config66)) {
                AwcnConfig.setWifiDetectOptOpened(Boolean.valueOf(config66).booleanValue());
            }
            i61 = 3;
            str69 = null;
        } catch (Exception e74) {
            str69 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setWifiDetectOptOpened fail", null, C4541e.f11120a, e74);
            i61 = 3;
        }
        try {
            String[] strArr61 = new String[i61];
            strArr61[0] = str;
            strArr61[1] = "network_wifi_fg_force_cell_white_list_switch";
            strArr61[2] = str69;
            String config67 = getConfig(strArr61);
            SharedPreferences.Editor editorEdit16 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config67)) {
                AwcnConfig.setWifiFgForceCellWhiteList(config67);
                editorEdit16.putString("network_wifi_fg_force_cell_white_list", config67);
                editorEdit16.apply();
            } else {
                editorEdit16.remove("network_wifi_fg_force_cell_white_list");
                editorEdit16.apply();
            }
            i62 = 3;
            str70 = null;
        } catch (Exception e75) {
            str70 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setWifiFgForceCellWhiteList fail", null, C4541e.f11120a, e75);
            i62 = 3;
        }
        try {
            String[] strArr62 = new String[i62];
            strArr62[0] = str;
            strArr62[1] = "network_url_monitor_request_white_list_switch";
            strArr62[2] = str70;
            String config68 = getConfig(strArr62);
            SharedPreferences.Editor editorEdit17 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config68)) {
                AwcnConfig.setUrlMonitorRequestList(config68);
                editorEdit17.putString("network_url_monitor_request_white_list", config68);
                editorEdit17.apply();
            } else {
                editorEdit17.remove("network_url_monitor_request_white_list");
                editorEdit17.apply();
            }
            i63 = 3;
            str71 = null;
        } catch (Exception e76) {
            str71 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setUrlMonitorRequestList fail", null, C4541e.f11120a, e76);
            i63 = 3;
        }
        try {
            String[] strArr63 = new String[i63];
            strArr63[0] = str;
            strArr63[1] = "network_support_stream_parser_white_list";
            strArr63[2] = str71;
            String config69 = getConfig(strArr63);
            SharedPreferences.Editor editorEdit18 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config69)) {
                AwcnConfig.setSupportStreamingParserList(config69);
                editorEdit18.putString("network_support_stream_parser_white_list_key", config69);
                editorEdit18.apply();
            } else {
                editorEdit18.remove("network_support_stream_parser_white_list_key");
                editorEdit18.apply();
            }
            i64 = 3;
            str72 = null;
        } catch (Exception e77) {
            str72 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSupportStreamingParserList fail", null, C4541e.f11120a, e77);
            i64 = 3;
        }
        try {
            String[] strArr64 = new String[i64];
            strArr64[0] = str;
            strArr64[1] = "network_allow_no_cookie_white_list_switch";
            strArr64[2] = str72;
            String config70 = getConfig(strArr64);
            SharedPreferences.Editor editorEdit19 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config70)) {
                AwcnConfig.setAllowNoCookieList(config70);
                editorEdit19.putString("network_url_allow_no_cookie_white_list", config70);
                editorEdit19.apply();
            } else {
                editorEdit19.remove("network_url_allow_no_cookie_white_list");
                editorEdit19.apply();
            }
            i65 = 3;
            str73 = null;
        } catch (Exception e78) {
            str73 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowNoCookieList fail", null, C4541e.f11120a, e78);
            i65 = 3;
        }
        try {
            String[] strArr65 = new String[i65];
            strArr65[0] = str;
            strArr65[1] = "network_wifi_fg_force_cell_config_list_switch";
            strArr65[2] = str73;
            String config71 = getConfig(strArr65);
            SharedPreferences.Editor editorEdit20 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config71)) {
                AwcnConfig.setWifiFgForceCellConfigList(config71);
                editorEdit20.putString("network_wifi_fg_force_cell_config_list", config71);
                editorEdit20.apply();
            } else {
                editorEdit20.remove("network_wifi_fg_force_cell_config_list");
                editorEdit20.apply();
            }
            i66 = 3;
            str74 = null;
        } catch (Exception e79) {
            str74 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setWifiFgForceCellConfigList fail", null, C4541e.f11120a, e79);
            i66 = 3;
        }
        try {
            String[] strArr66 = new String[i66];
            strArr66[0] = str;
            strArr66[1] = "network_gzip_close_decompress_switch";
            strArr66[2] = str74;
            String config72 = getConfig(strArr66);
            if (!TextUtils.isEmpty(config72)) {
                AwcnConfig.setGzipDecompressOpened(Boolean.valueOf(config72).booleanValue());
            }
            i67 = 3;
            str75 = null;
        } catch (Exception e80) {
            str75 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setGzipDecompressOpened fail", null, C4541e.f11120a, e80);
            i67 = 3;
        }
        try {
            String[] strArr67 = new String[i67];
            strArr67[0] = str;
            strArr67[1] = "network_access_point_switch";
            strArr67[2] = str75;
            String config73 = getConfig(strArr67);
            if (!TextUtils.isEmpty(config73)) {
                AwcnConfig.setAccessPointOpened(Boolean.valueOf(config73).booleanValue());
            }
            i68 = 3;
            str76 = null;
        } catch (Exception e81) {
            str76 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAccessPointOpened fail", null, C4541e.f11120a, e81);
            i68 = 3;
        }
        try {
            String[] strArr68 = new String[i68];
            strArr68[0] = str;
            strArr68[1] = "network_vpn_opt_switch";
            strArr68[2] = str76;
            String config74 = getConfig(strArr68);
            if (!TextUtils.isEmpty(config74)) {
                AwcnConfig.setVpnOptOpened(Boolean.valueOf(config74).booleanValue());
            }
            i69 = 3;
            str77 = null;
        } catch (Exception e82) {
            str77 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnOptOpened fail", null, C4541e.f11120a, e82);
            i69 = 3;
        }
        try {
            String[] strArr69 = new String[i69];
            strArr69[0] = str;
            strArr69[1] = "network_req_force_cell_switch";
            strArr69[2] = str77;
            String config75 = getConfig(strArr69);
            if (!TextUtils.isEmpty(config75)) {
                AwcnConfig.setReqForceCellEnable(Boolean.valueOf(config75).booleanValue());
            }
            i70 = 3;
            str78 = null;
        } catch (Exception e83) {
            str78 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setReqForceCellEnable fail", null, C4541e.f11120a, e83);
            i70 = 3;
        }
        try {
            String[] strArr70 = new String[i70];
            strArr70[0] = str;
            strArr70[1] = "network_repeat_thread_virtual_switch";
            strArr70[2] = str78;
            String config76 = getConfig(strArr70);
            if (!TextUtils.isEmpty(config76)) {
                AwcnConfig.setRepeatThreadUseVirtualThread(Boolean.valueOf(config76).booleanValue());
            }
            i71 = 3;
            str79 = null;
        } catch (Exception e84) {
            str79 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setRepeatThreadUseVirtualThread fail", null, C4541e.f11120a, e84);
            i71 = 3;
        }
        try {
            String[] strArr71 = new String[i71];
            strArr71[0] = str;
            strArr71[1] = "network_allow_force_amdc_switch";
            strArr71[2] = str79;
            String config77 = getConfig(strArr71);
            if (!TextUtils.isEmpty(config77)) {
                AwcnConfig.setAllowForceAmdcEnable(Boolean.valueOf(config77).booleanValue());
            }
            i72 = 3;
            str80 = null;
        } catch (Exception e85) {
            str80 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowForceAmdcEnable fail", null, C4541e.f11120a, e85);
            i72 = 3;
        }
        try {
            String[] strArr72 = new String[i72];
            strArr72[0] = str;
            strArr72[1] = "network_fg_amdc_switch";
            strArr72[2] = str80;
            String config78 = getConfig(strArr72);
            if (!TextUtils.isEmpty(config78)) {
                AwcnConfig.setAllowForceFgAmdcEnable(Boolean.valueOf(config78).booleanValue());
            }
            i73 = 3;
            str81 = null;
        } catch (Exception e86) {
            str81 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowForceFgAmdcEnable fail", null, C4541e.f11120a, e86);
            i73 = 3;
        }
        try {
            String[] strArr73 = new String[i73];
            strArr73[0] = str;
            strArr73[1] = "network_req_config_switch";
            strArr73[2] = str81;
            String config79 = getConfig(strArr73);
            if (!TextUtils.isEmpty(config79)) {
                AwcnConfig.setReqConfigEnable(Boolean.valueOf(config79).booleanValue());
            }
            i74 = 3;
            str82 = null;
        } catch (Exception e87) {
            str82 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setReqConfigEnable fail", null, C4541e.f11120a, e87);
            i74 = 3;
        }
        try {
            String[] strArr74 = new String[i74];
            strArr74[0] = str;
            strArr74[1] = "network_info_enable_switch";
            strArr74[2] = str82;
            String config80 = getConfig(strArr74);
            if (!TextUtils.isEmpty(config80)) {
                AwcnConfig.setNetworkInfoEnable(Boolean.valueOf(config80).booleanValue());
            }
            i75 = 3;
            str83 = null;
        } catch (Exception e88) {
            str83 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setNetworkInfoEnable fail", null, C4541e.f11120a, e88);
            i75 = 3;
        }
        try {
            String[] strArr75 = new String[i75];
            strArr75[0] = str;
            strArr75[1] = "network_h3_strategy_filter_enable";
            strArr75[2] = str83;
            String config81 = getConfig(strArr75);
            if (!TextUtils.isEmpty(config81)) {
                AwcnConfig.setH3DetectStrategyFilterEnable(Boolean.valueOf(config81).booleanValue());
            }
            i76 = 3;
            str84 = null;
        } catch (Exception e89) {
            str84 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setH3DetectStrategyFilterEnable fail", null, C4541e.f11120a, e89);
            i76 = 3;
        }
        try {
            String[] strArr76 = new String[i76];
            strArr76[0] = str;
            strArr76[1] = "network_stack_unknown_build_strategy_enable_switch";
            strArr76[2] = str84;
            String config82 = getConfig(strArr76);
            if (!TextUtils.isEmpty(config82)) {
                AwcnConfig.setStackUnknownBuildStrategyEnable(Boolean.valueOf(config82).booleanValue());
            }
            i77 = 3;
            str85 = null;
        } catch (Exception e90) {
            str85 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setStackUnknownBuildStrategyEnable fail", null, C4541e.f11120a, e90);
            i77 = 3;
        }
        try {
            String[] strArr77 = new String[i77];
            strArr77[0] = str;
            strArr77[1] = "network_strategy_retry_enable_switch";
            strArr77[2] = str85;
            String config83 = getConfig(strArr77);
            if (!TextUtils.isEmpty(config83)) {
                AwcnConfig.setStrategyRetryEnable(Boolean.valueOf(config83).booleanValue());
            }
            i78 = 3;
            str86 = null;
        } catch (Exception e91) {
            str86 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setStrategyRetryEnable fail", null, C4541e.f11120a, e91);
            i78 = 3;
        }
        try {
            String[] strArr78 = new String[i78];
            strArr78[0] = str;
            strArr78[1] = "network_strategy_timely_update_enable_switch";
            strArr78[2] = str86;
            String config84 = getConfig(strArr78);
            if (!TextUtils.isEmpty(config84)) {
                AwcnConfig.setStrategyTimelyUpdateEnable(Boolean.valueOf(config84).booleanValue());
            }
            i79 = 3;
            str87 = null;
        } catch (Exception e92) {
            str87 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setStrategyTimelyUpdateEnable fail", null, C4541e.f11120a, e92);
            i79 = 3;
        }
        try {
            String[] strArr79 = new String[i79];
            strArr79[0] = str;
            strArr79[1] = "network_fix_write_stream_error_enable_switch";
            strArr79[2] = str87;
            String config85 = getConfig(strArr79);
            if (!TextUtils.isEmpty(config85)) {
                AwcnConfig.setFixWriteStreamErrorEnable(Boolean.valueOf(config85).booleanValue());
            }
            i80 = 3;
            str88 = null;
        } catch (Exception e93) {
            str88 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setFixWriteStreamErrorEnable fail", null, C4541e.f11120a, e93);
            i80 = 3;
        }
        try {
            String[] strArr80 = new String[i80];
            strArr80[0] = str;
            strArr80[1] = "network_cancel_hard_expiry_enable_switch";
            strArr80[2] = str88;
            String config86 = getConfig(strArr80);
            if (!TextUtils.isEmpty(config86)) {
                AwcnConfig.setCancelHardExpiryEnable(Boolean.valueOf(config86).booleanValue());
            }
            i81 = 3;
            str89 = null;
        } catch (Exception e94) {
            str89 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setCancelHardExpiryEnable fail", null, C4541e.f11120a, e94);
            i81 = 3;
        }
        try {
            String[] strArr81 = new String[i81];
            strArr81[0] = str;
            strArr81[1] = "network_bg_socket_switch";
            strArr81[2] = str89;
            String config87 = getConfig(strArr81);
            if (!TextUtils.isEmpty(config87)) {
                AwcnConfig.setBgSocketEnable(Boolean.valueOf(config87).booleanValue());
            }
            i82 = 3;
            str90 = null;
        } catch (Exception e95) {
            str90 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setBgSocketEnable fail", null, C4541e.f11120a, e95);
            i82 = 3;
        }
        try {
            String[] strArr82 = new String[i82];
            strArr82[0] = str;
            strArr82[1] = "network_mtu_connect_update_switch";
            strArr82[2] = str90;
            String config88 = getConfig(strArr82);
            if (!TextUtils.isEmpty(config88)) {
                AwcnConfig.setMTUConnectUpdate(Boolean.valueOf(config88).booleanValue());
            }
            i83 = 3;
            str91 = null;
        } catch (Exception e96) {
            str91 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMTUConnectUpdate fail", null, C4541e.f11120a, e96);
            i83 = 3;
        }
        try {
            String[] strArr83 = new String[i83];
            strArr83[0] = str;
            strArr83[1] = "network_remote_critical_plan_switch";
            strArr83[2] = str91;
            String config89 = getConfig(strArr83);
            if (!TextUtils.isEmpty(config89)) {
                AwcnConfig.setRemoteCriticalPlan(Boolean.valueOf(config89).booleanValue());
            }
            i84 = 3;
            str92 = null;
        } catch (Exception e97) {
            str92 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setRemoteCriticalPlan fail", null, C4541e.f11120a, e97);
            i84 = 3;
        }
        try {
            String[] strArr84 = new String[i84];
            strArr84[0] = str;
            strArr84[1] = "network_amdc_parcelable_switch";
            strArr84[2] = str92;
            String config90 = getConfig(strArr84);
            if (!TextUtils.isEmpty(config90)) {
                AwcnConfig.setAmdcParcelableOrangeEnable(Boolean.valueOf(config90).booleanValue());
            }
            i85 = 3;
            str93 = null;
        } catch (Exception e98) {
            str93 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcParcelableEnable fail", null, C4541e.f11120a, e98);
            i85 = 3;
        }
        try {
            String[] strArr85 = new String[i85];
            strArr85[0] = str;
            strArr85[1] = "network_tnet_force_pubkey_switch";
            strArr85[2] = str93;
            String config91 = getConfig(strArr85);
            if (!TextUtils.isEmpty(config91)) {
                AwcnConfig.setTnetForcePubKey(Boolean.valueOf(config91).booleanValue());
            }
            i86 = 3;
            str94 = null;
        } catch (Exception e99) {
            str94 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setTnetForcePubKey fail", null, C4541e.f11120a, e99);
            i86 = 3;
        }
        try {
            String[] strArr86 = new String[i86];
            strArr86[0] = str;
            strArr86[1] = "network_vpn_fast_degrade_switch";
            strArr86[2] = str94;
            String config92 = getConfig(strArr86);
            if (!TextUtils.isEmpty(config92)) {
                AwcnConfig.setVpnFastDegradeEnabled(Boolean.valueOf(config92).booleanValue());
            }
            i87 = 3;
            str95 = null;
        } catch (Exception e100) {
            str95 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnFastDegradeEnabled fail", null, C4541e.f11120a, e100);
            i87 = 3;
        }
        try {
            String[] strArr87 = new String[i87];
            strArr87[0] = str;
            strArr87[1] = "network_vpn_fast_degrade_host_white_list_switch";
            strArr87[2] = str95;
            String config93 = getConfig(strArr87);
            SharedPreferences.Editor editorEdit21 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config93)) {
                AwcnConfig.setVpnFastDegradeHostWhiteList(config93);
                editorEdit21.putString("network_vpn_fast_degrade_host_write_list", config93);
                editorEdit21.apply();
            } else {
                editorEdit21.remove("network_vpn_fast_degrade_host_write_list");
                editorEdit21.apply();
            }
            i88 = 3;
            str96 = null;
        } catch (Exception e101) {
            str96 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnFastDegradeHostWhiteList fail", null, C4541e.f11120a, e101);
            i88 = 3;
        }
        try {
            String[] strArr88 = new String[i88];
            strArr88[0] = str;
            strArr88[1] = "network_vpn_fast_degrade_bizid_white_list_switch";
            strArr88[2] = str96;
            String config94 = getConfig(strArr88);
            SharedPreferences.Editor editorEdit22 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config94)) {
                AwcnConfig.setVpnFastDegradBizIdWhiteList(config94);
                editorEdit22.putString("network_vpn_fast_degrade_biz_id_write_list", config94);
                editorEdit22.apply();
            } else {
                editorEdit22.remove("network_vpn_fast_degrade_biz_id_write_list");
                editorEdit22.apply();
            }
            i89 = 3;
            str97 = null;
        } catch (Exception e102) {
            str97 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnFastDegradBizIdWhiteList fail", null, C4541e.f11120a, e102);
            i89 = 3;
        }
        try {
            String[] strArr89 = new String[i89];
            strArr89[0] = str;
            strArr89[1] = "network_req_force_cell_write_list_switch";
            strArr89[2] = str97;
            String config95 = getConfig(strArr89);
            SharedPreferences.Editor editorEdit23 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config95)) {
                AwcnConfig.setReqForceCellWhiteList(config95);
                editorEdit23.putString("network_req_force_cell_write_list", config95);
                editorEdit23.apply();
            } else {
                editorEdit23.remove("network_req_force_cell_write_list");
                editorEdit23.apply();
            }
            i90 = 3;
            str98 = null;
        } catch (Exception e103) {
            str98 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setReqForceCellWhiteList fail", null, C4541e.f11120a, e103);
            i90 = 3;
        }
        try {
            String[] strArr90 = new String[i90];
            strArr90[0] = str;
            strArr90[1] = "network_vpn_fast_degrade_time_switch";
            strArr90[2] = str98;
            String config96 = getConfig(strArr90);
            if (!TextUtils.isEmpty(config96)) {
                AwcnConfig.setVpnFastDegradTime(Long.valueOf(config96).longValue());
            }
            i91 = 3;
            str99 = null;
        } catch (Exception e104) {
            str99 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnFastDegradTime fail", null, C4541e.f11120a, e104);
            i91 = 3;
        }
        try {
            String[] strArr91 = new String[i91];
            strArr91[0] = str;
            strArr91[1] = "network_vpn_proxy_session_white_list_switch";
            strArr91[2] = str99;
            String config97 = getConfig(strArr91);
            SharedPreferences.Editor editorEdit24 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config97)) {
                AwcnConfig.setVpnProxySessionWhiteList(config97);
                editorEdit24.putString("network_vpn_proxy_session_write_list", config97);
                editorEdit24.apply();
            } else {
                editorEdit24.remove("network_vpn_proxy_session_write_list");
                editorEdit24.apply();
            }
            i92 = 3;
            str100 = null;
        } catch (Exception e105) {
            str100 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnProxySessionWhiteList fail", null, C4541e.f11120a, e105);
            i92 = 3;
        }
        try {
            String[] strArr92 = new String[i92];
            strArr92[0] = str;
            strArr92[1] = "network_vpn_listen_time_interval_switch";
            strArr92[2] = str100;
            String config98 = getConfig(strArr92);
            if (!TextUtils.isEmpty(config98)) {
                AwcnConfig.setVpnListenTimeInterval(Long.valueOf(config98).longValue());
            }
            i93 = 3;
            str101 = null;
        } catch (Exception e106) {
            str101 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnListenTimeInterval fail", null, C4541e.f11120a, e106);
            i93 = 3;
        }
        try {
            String[] strArr93 = new String[i93];
            strArr93[0] = str;
            strArr93[1] = "network_vpn_fg_change_count_switch";
            strArr93[2] = str101;
            String config99 = getConfig(strArr93);
            if (!TextUtils.isEmpty(config99)) {
                AwcnConfig.setVpnFgChangeCount(Long.valueOf(config99).longValue());
            }
            i94 = 3;
            str102 = null;
        } catch (Exception e107) {
            str102 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnFgChangeCount fail", null, C4541e.f11120a, e107);
            i94 = 3;
        }
        try {
            String[] strArr94 = new String[i94];
            strArr94[0] = str;
            strArr94[1] = "network_amdc_timeout_switch";
            strArr94[2] = str102;
            String config100 = getConfig(strArr94);
            SharedPreferences.Editor editorEdit25 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config100)) {
                int i173 = Integer.parseInt(config100);
                AwcnConfig.setAmdcTimeout(i173);
                editorEdit25.putInt("network_amdc_timeout_key", i173);
                editorEdit25.apply();
            } else {
                editorEdit25.remove("network_amdc_timeout_key");
                editorEdit25.apply();
            }
            i95 = 3;
            str103 = null;
        } catch (Exception e108) {
            str103 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcTimeout fail", null, C4541e.f11120a, e108);
            i95 = 3;
        }
        try {
            String[] strArr95 = new String[i95];
            strArr95[0] = str;
            strArr95[1] = "network_amdc_light_time_switch";
            strArr95[2] = str103;
            String config101 = getConfig(strArr95);
            SharedPreferences.Editor editorEdit26 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config101)) {
                int i174 = Integer.parseInt(config101);
                AwcnConfig.setAmdcLightTime(i174);
                editorEdit26.putInt("network_amdc_light_time_key", i174);
                editorEdit26.apply();
            } else {
                editorEdit26.remove("network_amdc_light_time_key");
                editorEdit26.apply();
            }
            i96 = 3;
            str104 = null;
        } catch (Exception e109) {
            str104 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcLightTime fail", null, C4541e.f11120a, e109);
            i96 = 3;
        }
        try {
            String[] strArr96 = new String[i96];
            strArr96[0] = str;
            strArr96[1] = "network_lazy_load_tnet_sec_time_switch";
            strArr96[2] = str104;
            String config102 = getConfig(strArr96);
            SharedPreferences.Editor editorEdit27 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config102)) {
                long j = Long.parseLong(config102);
                AwcnConfig.setLazyLoadTnetSecTime(j);
                editorEdit27.putLong("network_amdc_lazy_load_tnet_sec_key", j);
                editorEdit27.apply();
            } else {
                editorEdit27.remove("network_amdc_lazy_load_tnet_sec_key");
                editorEdit27.apply();
            }
            i97 = 3;
            str105 = null;
        } catch (Exception e110) {
            str105 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setLunchSecurityTime", null, "error", e110);
            i97 = 3;
        }
        try {
            String[] strArr97 = new String[i97];
            strArr97[0] = str;
            strArr97[1] = "network_save_power_time_switch";
            strArr97[2] = str105;
            String config103 = getConfig(strArr97);
            SharedPreferences.Editor editorEdit28 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config103)) {
                int iIntValue2 = Integer.valueOf(config103).intValue();
                AwcnConfig.setSavePowerTimeInterval(iIntValue2);
                editorEdit28.putInt("network_save_power_time_key", iIntValue2);
                editorEdit28.apply();
            } else {
                editorEdit28.remove("network_save_power_time_key");
                editorEdit28.apply();
            }
            i98 = 3;
            str106 = null;
        } catch (Exception e111) {
            str106 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSavePowerTimeInterval fail", null, C4541e.f11120a, e111);
            i98 = 3;
        }
        try {
            String[] strArr98 = new String[i98];
            strArr98[0] = str;
            strArr98[1] = "network_channel_amdc_ttl_switch";
            strArr98[2] = str106;
            String config104 = getConfig(strArr98);
            SharedPreferences.Editor editorEdit29 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config104)) {
                int i175 = Integer.parseInt(config104);
                AwcnConfig.setChannelAmdcTtl(i175);
                editorEdit29.putInt("network_channel_amdc_ttl_key", i175);
                editorEdit29.apply();
            } else {
                editorEdit29.remove("network_channel_amdc_ttl_key");
                editorEdit29.apply();
            }
            i99 = 3;
            str107 = null;
        } catch (Exception e112) {
            str107 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setChannelAmdcTtl fail! ", null, C4541e.f11120a, e112);
            i99 = 3;
        }
        try {
            String[] strArr99 = new String[i99];
            strArr99[0] = str;
            strArr99[1] = "network_h3_detect_domain_write_list_switch";
            strArr99[2] = str107;
            String config105 = getConfig(strArr99);
            SharedPreferences.Editor editorEdit30 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config105)) {
                AwcnConfig.setDetectHostWhiteList(config105);
                editorEdit30.putString("network_h3_detect_domain_write_list", config105);
                editorEdit30.apply();
            } else {
                editorEdit30.remove("network_h3_detect_domain_write_list");
                editorEdit30.apply();
            }
            i100 = 3;
            str108 = null;
        } catch (Exception e113) {
            str108 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setDetectHostWhiteList fail", null, C4541e.f11120a, e113);
            i100 = 3;
        }
        try {
            String[] strArr100 = new String[i100];
            strArr100[0] = str;
            strArr100[1] = "network_strategy_timely_update_write_list";
            strArr100[2] = str108;
            String config106 = getConfig(strArr100);
            SharedPreferences.Editor editorEdit31 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config106)) {
                AwcnConfig.setStrategyTimelyUpdateWhiteList(config106);
                editorEdit31.putString("network_strategy_timely_update_domain_write_list", config106);
                editorEdit31.apply();
            } else {
                editorEdit31.remove("network_strategy_timely_update_domain_write_list");
                editorEdit31.apply();
            }
            i101 = 3;
            str109 = null;
        } catch (Exception e114) {
            str109 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setStrategyTimelyUpdateWhiteList fail", null, C4541e.f11120a, e114);
            i101 = 3;
        }
        try {
            String[] strArr101 = new String[i101];
            strArr101[0] = str;
            strArr101[1] = "network_cookie_log_domain_write_list_switch";
            strArr101[2] = str109;
            String config107 = getConfig(strArr101);
            SharedPreferences.Editor editorEdit32 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config107)) {
                AwcnConfig.setCookiePrintLogHostWhiteList(config107);
                editorEdit32.putString("network_cookie_log_domain_write_list", config107);
                editorEdit32.apply();
            } else {
                editorEdit32.remove("network_cookie_log_domain_write_list");
                editorEdit32.apply();
            }
            i102 = 3;
            str110 = null;
        } catch (Exception e115) {
            str110 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setCookiePrintLogHostWhiteList fail", null, C4541e.f11120a, e115);
            i102 = 3;
        }
        try {
            String[] strArr102 = new String[i102];
            strArr102[0] = str;
            strArr102[1] = "network_accept_encode_domain_write_switch";
            strArr102[2] = str110;
            String config108 = getConfig(strArr102);
            SharedPreferences.Editor editorEdit33 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config108)) {
                AwcnConfig.setAcceptEncodeHostWhiteList(config108);
                editorEdit33.putString("network_accept_encode_domain_write_list", config108);
                editorEdit33.apply();
            } else {
                editorEdit33.remove("network_accept_encode_domain_write_list");
                editorEdit33.apply();
            }
            i103 = 3;
            str111 = null;
        } catch (Exception e116) {
            str111 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAcceptEncodeHostWhiteList fail", null, C4541e.f11120a, e116);
            i103 = 3;
        }
        try {
            String[] strArr103 = new String[i103];
            strArr103[0] = str;
            strArr103[1] = "network_multi_connect_white_list_switch";
            strArr103[2] = str111;
            String config109 = getConfig(strArr103);
            SharedPreferences.Editor editorEdit34 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config109)) {
                AwcnConfig.setMultiConnectWhiteList(config109);
                editorEdit34.putString("network_multi_connect_white_list", config109);
                editorEdit34.apply();
            } else {
                editorEdit34.remove("network_multi_connect_white_list");
                editorEdit34.apply();
            }
            i104 = 3;
            str112 = null;
        } catch (Exception e117) {
            str112 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiConnectWhiteList fail", null, C4541e.f11120a, e117);
            i104 = 3;
        }
        try {
            String[] strArr104 = new String[i104];
            strArr104[0] = str;
            strArr104[1] = "network_mtop_amdc_white_list_switch";
            strArr104[2] = str112;
            String config110 = getConfig(strArr104);
            SharedPreferences.Editor editorEdit35 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config110)) {
                AwcnConfig.setMtopAmdcWhiteList(config110);
                editorEdit35.putString("network_mtop_amdc_white_list", config110);
                editorEdit35.apply();
            } else {
                editorEdit35.remove("network_mtop_amdc_white_list");
                editorEdit35.apply();
            }
            i105 = 3;
            str113 = null;
        } catch (Exception e118) {
            str113 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMtopAmdcWhiteList fail", null, C4541e.f11120a, e118);
            i105 = 3;
        }
        try {
            String[] strArr105 = new String[i105];
            strArr105[0] = str;
            strArr105[1] = "network_long_amdc_white_list_switch";
            strArr105[2] = str113;
            String config111 = getConfig(strArr105);
            SharedPreferences.Editor editorEdit36 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config111)) {
                AwcnConfig.setLongAmdcWhiteList(config111);
                editorEdit36.putString("network_long_amdc_white_list", config111);
                editorEdit36.apply();
            } else {
                editorEdit36.remove("network_long_amdc_white_list");
                editorEdit36.apply();
            }
            i106 = 3;
            str114 = null;
        } catch (Exception e119) {
            str114 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setLongAmdcWhiteList fail", null, C4541e.f11120a, e119);
            i106 = 3;
        }
        try {
            String[] strArr106 = new String[i106];
            strArr106[0] = str;
            strArr106[1] = "network_multi_connect_switch";
            strArr106[2] = str114;
            String config112 = getConfig(strArr106);
            if (!TextUtils.isEmpty(config112)) {
                AwcnConfig.setMultiConnectOpened(Boolean.valueOf(config112).booleanValue());
            }
            i107 = 3;
            str115 = null;
        } catch (Exception e120) {
            str115 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiConnectOpened fail", null, C4541e.f11120a, e120);
            i107 = 3;
        }
        try {
            String[] strArr107 = new String[i107];
            strArr107[0] = str;
            strArr107[1] = "network_zstd_stream_decompress_switch";
            strArr107[2] = str115;
            String config113 = getConfig(strArr107);
            if (!TextUtils.isEmpty(config113)) {
                AwcnConfig.setZstdStreamDecompressOpened(Boolean.valueOf(config113).booleanValue());
            }
            i108 = 3;
            str116 = null;
        } catch (Exception e121) {
            str116 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setZstdStreamDecompressOpened fail", null, C4541e.f11120a, e121);
            i108 = 3;
        }
        try {
            String[] strArr108 = new String[i108];
            strArr108[0] = str;
            strArr108[1] = "network_vpn_change_detect_switch";
            strArr108[2] = str116;
            String config114 = getConfig(strArr108);
            if (!TextUtils.isEmpty(config114)) {
                AwcnConfig.setVpnChangeDetectOpened(Boolean.valueOf(config114).booleanValue());
            }
            i109 = 3;
            str117 = null;
        } catch (Exception e122) {
            str117 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setVpnChangeDetectOpened fail", null, C4541e.f11120a, e122);
            i109 = 3;
        }
        try {
            String[] strArr109 = new String[i109];
            strArr109[0] = str;
            strArr109[1] = "network_xquic_remote_switch";
            strArr109[2] = str117;
            String config115 = getConfig(strArr109);
            if (!TextUtils.isEmpty(config115)) {
                AwcnConfig.setXquicRemoteEnable(Boolean.valueOf(config115).booleanValue());
            }
            i110 = 3;
            str118 = null;
        } catch (Exception e123) {
            str118 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setXquicRemoteEnable fail", null, C4541e.f11120a, e123);
            i110 = 3;
        }
        try {
            String[] strArr110 = new String[i110];
            strArr110[0] = str;
            strArr110[1] = "network_handover_signal_switch";
            strArr110[2] = str118;
            String config116 = getConfig(strArr110);
            if (!TextUtils.isEmpty(config116)) {
                AwcnConfig.setHandoverSignalOpened(Boolean.valueOf(config116).booleanValue());
            }
            i111 = 3;
            str119 = null;
        } catch (Exception e124) {
            str119 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHandoverSignalOpened fail", null, C4541e.f11120a, e124);
            i111 = 3;
        }
        try {
            String[] strArr111 = new String[i111];
            strArr111[0] = str;
            strArr111[1] = "network_amdc_location_retry_switch";
            strArr111[2] = str119;
            String config117 = getConfig(strArr111);
            if (!TextUtils.isEmpty(config117)) {
                AwcnConfig.setAmdcLocationRetryEnable(Boolean.valueOf(config117).booleanValue());
            }
            i112 = 3;
            str120 = null;
        } catch (Exception e125) {
            str120 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcLocationRetryEnable fail", null, C4541e.f11120a, e125);
            i112 = 3;
        }
        try {
            String[] strArr112 = new String[i112];
            strArr112[0] = str;
            strArr112[1] = "network_limit_amdc_switch";
            strArr112[2] = str120;
            String config118 = getConfig(strArr112);
            SharedPreferences.Editor editorEdit37 = SharePreferencesUtils.getCorePreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config118)) {
                AwcnConfig.setAmdcLimitEnable(config118);
                editorEdit37.putString("NETWORK_LIMIT_AMDC_ENABLE", config118);
                editorEdit37.apply();
            } else {
                editorEdit37.remove("NETWORK_LIMIT_AMDC_ENABLE");
                editorEdit37.apply();
            }
            i113 = 3;
            str121 = null;
        } catch (Exception e126) {
            str121 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcLimitEnable fail", null, C4541e.f11120a, e126);
            i113 = 3;
        }
        try {
            String[] strArr113 = new String[i113];
            strArr113[0] = str;
            strArr113[1] = "network_priority_update_amdc_switch";
            strArr113[2] = str121;
            String config119 = getConfig(strArr113);
            if (!TextUtils.isEmpty(config119)) {
                AwcnConfig.setAmdcPriorityUpdateEnable(Boolean.valueOf(config119).booleanValue());
            }
            i114 = 3;
            str122 = null;
        } catch (Exception e127) {
            str122 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcPriorityUpdateEnable fail", null, C4541e.f11120a, e127);
            i114 = 3;
        }
        try {
            String[] strArr114 = new String[i114];
            strArr114[0] = str;
            strArr114[1] = "network_zstd_dict_decompress_switch";
            strArr114[2] = str122;
            String config120 = getConfig(strArr114);
            if (!TextUtils.isEmpty(config120)) {
                AwcnConfig.setZstdDictDecompressOpened(Boolean.valueOf(config120).booleanValue());
            }
            i115 = 3;
            str123 = null;
        } catch (Exception e128) {
            str123 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setZstdDictDecompressOpened fail", null, C4541e.f11120a, e128);
            i115 = 3;
        }
        try {
            String[] strArr115 = new String[i115];
            strArr115[0] = str;
            strArr115[1] = "network_zstd_dict_decompress_mtop_switch";
            strArr115[2] = str123;
            String config121 = getConfig(strArr115);
            if (!TextUtils.isEmpty(config121)) {
                AwcnConfig.setZstdDictDecompressMtopEnable(Boolean.valueOf(config121).booleanValue());
            }
            i116 = 3;
            str124 = null;
        } catch (Exception e129) {
            str124 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setZstdDictDecompressMtopEnable fail", null, C4541e.f11120a, e129);
            i116 = 3;
        }
        try {
            String[] strArr116 = new String[i116];
            strArr116[0] = str;
            strArr116[1] = "network_zstd_dict_decompress_channel_switch";
            strArr116[2] = str124;
            String config122 = getConfig(strArr116);
            if (!TextUtils.isEmpty(config122)) {
                AwcnConfig.setZstdDictDecompressChannelEnable(Boolean.valueOf(config122).booleanValue());
            }
            i117 = 3;
            str125 = null;
        } catch (Exception e130) {
            str125 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setZstdDictDecompressChannelEnable fail", null, C4541e.f11120a, e130);
            i117 = 3;
        }
        try {
            String[] strArr117 = new String[i117];
            strArr117[0] = str;
            strArr117[1] = "network_spdy_offline_switch";
            strArr117[2] = str125;
            String config123 = getConfig(strArr117);
            if (!TextUtils.isEmpty(config123)) {
                AwcnConfig.setSpdyOfflineEnable(Boolean.valueOf(config123).booleanValue());
            }
            i118 = 3;
            str126 = null;
        } catch (Exception e131) {
            str126 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSpdyOfflineEnable fail", null, C4541e.f11120a, e131);
            i118 = 3;
        }
        try {
            String[] strArr118 = new String[i118];
            strArr118[0] = str;
            strArr118[1] = "network_last_status_none_opt_switch";
            strArr118[2] = str126;
            String config124 = getConfig(strArr118);
            if (!TextUtils.isEmpty(config124)) {
                AwcnConfig.setLastStatusNoneOpt(Boolean.valueOf(config124).booleanValue());
            }
            i119 = 3;
            str127 = null;
        } catch (Exception e132) {
            str127 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setLastStatusNoneOpt fail", null, C4541e.f11120a, e132);
            i119 = 3;
        }
        try {
            String[] strArr119 = new String[i119];
            strArr119[0] = str;
            strArr119[1] = "network_pre_session_opt_switch";
            strArr119[2] = str127;
            String config125 = getConfig(strArr119);
            if (!TextUtils.isEmpty(config125)) {
                AwcnConfig.setPreSessionOptEnable(Boolean.valueOf(config125).booleanValue());
            }
            i120 = 3;
            str128 = null;
        } catch (Exception e133) {
            str128 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setPreSessionOptEnable fail", null, C4541e.f11120a, e133);
            i120 = 3;
        }
        try {
            String[] strArr120 = new String[i120];
            strArr120[0] = str;
            strArr120[1] = "network_change_http3_white_list_switch";
            strArr120[2] = str128;
            String config126 = getConfig(strArr120);
            if (!TextUtils.isEmpty(config126)) {
                AwcnConfig.setHttp3NetworkChangeWhiteList(config126);
            }
            i121 = 3;
            str129 = null;
        } catch (Exception e134) {
            str129 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3NetworkChangeWhiteList fail", null, C4541e.f11120a, e134);
            i121 = 3;
        }
        try {
            String[] strArr121 = new String[i121];
            strArr121[0] = str;
            strArr121[1] = "network_pre_session_white_list_switch";
            strArr121[2] = str129;
            String config127 = getConfig(strArr121);
            if (!TextUtils.isEmpty(config127)) {
                AwcnConfig.setPreSessionWhiteList(config127);
            }
            i122 = 3;
            str130 = null;
        } catch (Exception e135) {
            str130 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setPreSessionWhiteList fail", null, C4541e.f11120a, e135);
            i122 = 3;
        }
        try {
            String[] strArr122 = new String[i122];
            strArr122[0] = str;
            strArr122[1] = "network_range_boost_switch";
            strArr122[2] = str130;
            String config128 = getConfig(strArr122);
            if (!TextUtils.isEmpty(config128)) {
                AwcnConfig.setRangeBoostOpen(Boolean.valueOf(config128).booleanValue());
            }
            i123 = 3;
            str131 = null;
        } catch (Exception e136) {
            str131 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setRangeBoostOpen fail", null, C4541e.f11120a, e136);
            i123 = 3;
        }
        try {
            String[] strArr123 = new String[i123];
            strArr123[0] = str;
            strArr123[1] = "fragment_file_length_threshold";
            strArr123[2] = str131;
            String config129 = getConfig(strArr123);
            if (!TextUtils.isEmpty(config129)) {
                AwcnConfig.setFragmentFileLengthThreshold(Long.valueOf(config129).longValue());
            }
            i124 = 3;
            str132 = null;
        } catch (Exception e137) {
            str132 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setFragmentFileLengthThreshold fail", null, C4541e.f11120a, e137);
            i124 = 3;
        }
        try {
            String[] strArr124 = new String[i124];
            strArr124[0] = str;
            strArr124[1] = "zstd_dict_threshold";
            strArr124[2] = str132;
            String config130 = getConfig(strArr124);
            SharedPreferences.Editor editorEdit38 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config130)) {
                AwcnConfig.setZstdDictThreshold(config130);
                editorEdit38.putString("zstd_dict_threshold_key", config130);
                editorEdit38.apply();
            } else {
                editorEdit38.remove("zstd_dict_threshold_key");
                editorEdit38.apply();
            }
            i125 = 3;
            str133 = null;
        } catch (Exception e138) {
            str133 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setZstdDictThreshold fail", null, C4541e.f11120a, e138);
            i125 = 3;
        }
        try {
            String[] strArr125 = new String[i125];
            strArr125[0] = str;
            strArr125[1] = "zstd_dict_fail_config";
            strArr125[2] = str133;
            String config131 = getConfig(strArr125);
            SharedPreferences.Editor editorEdit39 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config131)) {
                AwcnConfig.setZstdDictFailConfig(config131);
                editorEdit39.putString("zstd_dict_fail_config_key", config131);
                editorEdit39.apply();
            } else {
                editorEdit39.remove("zstd_dict_fail_config_key");
                editorEdit39.apply();
            }
            i126 = 3;
            str134 = null;
        } catch (Exception e139) {
            str134 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setZstdDictFailConfig fail", null, C4541e.f11120a, e139);
            i126 = 3;
        }
        try {
            String[] strArr126 = new String[i126];
            strArr126[0] = str;
            strArr126[1] = "network_amdc_strategy_threshold_switch";
            strArr126[2] = str134;
            String config132 = getConfig(strArr126);
            SharedPreferences.Editor editorEdit40 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config132)) {
                AwcnConfig.setAmdcStrategyThreshold(config132);
                editorEdit40.putString("network_amdc_strategy_threshold_list", config132);
                editorEdit40.apply();
            } else {
                editorEdit40.remove("network_amdc_strategy_threshold_list");
                editorEdit40.apply();
            }
            i127 = 3;
            str135 = null;
        } catch (Exception e140) {
            str135 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAmdcStrategyThreshold fail", null, C4541e.f11120a, e140);
            i127 = 3;
        }
        try {
            String[] strArr127 = new String[i127];
            strArr127[0] = str;
            strArr127[1] = "fragment_size";
            strArr127[2] = str135;
            String config133 = getConfig(strArr127);
            if (!TextUtils.isEmpty(config133)) {
                AwcnConfig.setFragmentSize(Long.valueOf(config133).longValue());
            }
            i128 = 3;
            str136 = null;
        } catch (Exception e141) {
            str136 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setFragmentSize fail", null, C4541e.f11120a, e141);
            i128 = 3;
        }
        try {
            String[] strArr128 = new String[i128];
            strArr128[0] = str;
            strArr128[1] = "network_qos_smooth_window_size";
            strArr128[2] = str136;
            String config134 = getConfig(strArr128);
            if (!TextUtils.isEmpty(config134)) {
                AwcnConfig.setNetworkQosSmoothWindowSize(Integer.valueOf(config134).intValue());
            }
            i129 = 3;
            str137 = null;
        } catch (Exception e142) {
            str137 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setNetworkQosSmoothWindowSize fail", null, C4541e.f11120a, e142);
            i129 = 3;
        }
        try {
            String[] strArr129 = new String[i129];
            strArr129[0] = str;
            strArr129[1] = "network_ipv6_only_enable_switch";
            strArr129[2] = str137;
            String config135 = getConfig(strArr129);
            if (!TextUtils.isEmpty(config135)) {
                AwcnConfig.setIpv6OnlyEnable(Boolean.valueOf(config135).booleanValue());
            }
            i130 = 3;
            str138 = null;
        } catch (Exception e143) {
            str138 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setIpv6OnlyEnable fail", null, C4541e.f11120a, e143);
            i130 = 3;
        }
        try {
            String[] strArr130 = new String[i130];
            strArr130[0] = str;
            strArr130[1] = "network_allow_convert_ipv4_to_ipv6_enable_switch";
            strArr130[2] = str138;
            String config136 = getConfig(strArr130);
            if (!TextUtils.isEmpty(config136)) {
                AwcnConfig.setIsAllowConvertIPv4ToIPv6(Boolean.valueOf(config136).booleanValue());
            }
            i131 = 3;
            str139 = null;
        } catch (Exception e144) {
            str139 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setIsAllowConvertIPv4ToIPv6 fail", null, C4541e.f11120a, e144);
            i131 = 3;
        }
        try {
            String[] strArr131 = new String[i131];
            strArr131[0] = str;
            strArr131[1] = "network_http3_pre_host_enable_switch";
            strArr131[2] = str139;
            String config137 = getConfig(strArr131);
            if (!TextUtils.isEmpty(config137)) {
                AwcnConfig.setHttp3PreHostEnable(Boolean.valueOf(config137).booleanValue());
            }
            i132 = 3;
            str140 = null;
        } catch (Exception e145) {
            str140 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3PreHostEnable fail", null, C4541e.f11120a, e145);
            i132 = 3;
        }
        try {
            String[] strArr132 = new String[i132];
            strArr132[0] = str;
            strArr132[1] = "network_retry_use_long_link_enable_switch";
            strArr132[2] = str140;
            String config138 = getConfig(strArr132);
            if (!TextUtils.isEmpty(config138)) {
                AwcnConfig.setAllowRetryUseLongLinkEnable(Boolean.valueOf(config138).booleanValue());
            }
            i133 = 3;
            str141 = null;
        } catch (Exception e146) {
            str141 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowRetryUseLongLinkEnable fail", null, C4541e.f11120a, e146);
            i133 = 3;
        }
        try {
            String[] strArr133 = new String[i133];
            strArr133[0] = str;
            strArr133[1] = "network_allow_net_full_low_latency_switch";
            strArr133[2] = str141;
            String config139 = getConfig(strArr133);
            if (!TextUtils.isEmpty(config139)) {
                AwcnConfig.setAllowNetFullLowLatencyEnable(Boolean.valueOf(config139).booleanValue());
            }
            i134 = 3;
            str142 = null;
        } catch (Exception e147) {
            str142 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowNetFullLowLatencyEnable fail", null, C4541e.f11120a, e147);
            i134 = 3;
        }
        try {
            String[] strArr134 = new String[i134];
            strArr134[0] = str;
            strArr134[1] = "network_strategy_compare_enable_switch";
            strArr134[2] = str142;
            String config140 = getConfig(strArr134);
            if (!TextUtils.isEmpty(config140)) {
                AwcnConfig.setStrategyCompareEnable(Boolean.valueOf(config140).booleanValue());
            }
            i135 = 3;
            str143 = null;
        } catch (Exception e148) {
            str143 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setStrategyCompareEnable fail", null, C4541e.f11120a, e148);
            i135 = 3;
        }
        try {
            String[] strArr135 = new String[i135];
            strArr135[0] = str;
            strArr135[1] = "network_pre_host_mcc_enable_switch";
            strArr135[2] = str143;
            String config141 = getConfig(strArr135);
            if (!TextUtils.isEmpty(config141)) {
                AwcnConfig.setPreHostMccNotUseEnable(Boolean.valueOf(config141).booleanValue());
            }
            i136 = 3;
            str144 = null;
        } catch (Exception e149) {
            str144 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setPreHostMccNotUseEnable fail", null, C4541e.f11120a, e149);
            i136 = 3;
        }
        try {
            String[] strArr136 = new String[i136];
            strArr136[0] = str;
            strArr136[1] = "network_http3_reconnect_enable_switch";
            strArr136[2] = str144;
            String config142 = getConfig(strArr136);
            if (!TextUtils.isEmpty(config142)) {
                AwcnConfig.setHttp3ReconnectEnable(Boolean.valueOf(config142).booleanValue());
            }
            i137 = 3;
            str145 = null;
        } catch (Exception e150) {
            str145 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3ReconnectEnable fail", null, C4541e.f11120a, e150);
            i137 = 3;
        }
        try {
            String[] strArr137 = new String[i137];
            strArr137[0] = str;
            strArr137[1] = "network_req_fec_size_opt_enable_switch";
            strArr137[2] = str145;
            String config143 = getConfig(strArr137);
            if (!TextUtils.isEmpty(config143)) {
                AwcnConfig.setReqFecSizeOptEnable(Boolean.valueOf(config143).booleanValue());
            }
            i138 = 3;
            str146 = null;
        } catch (Exception e151) {
            str146 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setReqFecSizeOptEnable fail", null, C4541e.f11120a, e151);
            i138 = 3;
        }
        try {
            String[] strArr138 = new String[i138];
            strArr138[0] = str;
            strArr138[1] = "network_req_fec_size_white_list_switch";
            strArr138[2] = str146;
            String config144 = getConfig(strArr138);
            SharedPreferences.Editor editorEdit41 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config144)) {
                AwcnConfig.setReqFecSizeWhiteList(config144);
                editorEdit41.putString("network_req_fec_size_white_list", config144);
                editorEdit41.apply();
            } else {
                editorEdit41.remove("network_req_fec_size_white_list");
                editorEdit41.apply();
            }
            i139 = 3;
            str147 = null;
        } catch (Exception e152) {
            str147 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setReqFecSizeWhiteList fail", null, C4541e.f11120a, e152);
            i139 = 3;
        }
        try {
            String[] strArr139 = new String[i139];
            strArr139[0] = str;
            strArr139[1] = "network_req_fec_up_size_white_list_switch";
            strArr139[2] = str147;
            String config145 = getConfig(strArr139);
            SharedPreferences.Editor editorEdit42 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config145)) {
                AwcnConfig.setReqFecUpSizeWhiteList(config145);
                editorEdit42.putString("network_req_fec_up_size_white_list", config145);
                editorEdit42.apply();
            } else {
                editorEdit42.remove("network_req_fec_up_size_white_list");
                editorEdit42.apply();
            }
        } catch (Exception e153) {
            ALog.m356e("awcn.OrangeConfigImpl", "setReqFecUpSizeWhiteList fail", null, C4541e.f11120a, e153);
        }
        try {
            SharedPreferences.Editor editorEdit43 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config146 = getConfig(str, "network_wait_thread_count_config_new_switch", null);
            if (!TextUtils.isEmpty(config146)) {
                AwcnConfig.setWaitThreadCountConfig(config146);
                editorEdit43.putString("NETWORK_WAIT_THREAD_COUNT_NEW_KEY", config146).apply();
            } else {
                editorEdit43.remove("NETWORK_WAIT_THREAD_COUNT_NEW_KEY").apply();
            }
        } catch (Exception e154) {
            ALog.m356e("awcn.OrangeConfigImpl", "setWaitThreadCountConfig fail", null, C4541e.f11120a, e154);
        }
        try {
            SharedPreferences.Editor editorEdit44 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config147 = getConfig(str, "network_metrics_time_config_switch", null);
            if (!TextUtils.isEmpty(config147)) {
                AwcnConfig.setNetworkMetricsTimeConfig(config147);
                editorEdit44.putString("metrics_time_config_key", config147).apply();
            } else {
                editorEdit44.remove("metrics_time_config_key").apply();
            }
        } catch (Exception e155) {
            ALog.m356e("awcn.OrangeConfigImpl", "setWaitThreadCountConfig fail", null, C4541e.f11120a, e155);
        }
        try {
            SharedPreferences.Editor editorEdit45 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config148 = getConfig(str, "network_multi_path_trigger_time", null);
            if (!TextUtils.isEmpty(config148)) {
                long jLongValue = Long.valueOf(config148).longValue();
                NetworkConfigCenter.setMultiPathTriggerTime(jLongValue);
                editorEdit45.putLong("MULTI_PATH_TRIGGER_TIME", jLongValue).apply();
            } else {
                editorEdit45.remove("MULTI_PATH_TRIGGER_TIME").apply();
            }
        } catch (Exception e156) {
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiPathTriggerTime fail", null, C4541e.f11120a, e156);
        }
        try {
            SharedPreferences.Editor editorEdit46 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config149 = getConfig(str, "network_change_threshold_time", null);
            if (!TextUtils.isEmpty(config149)) {
                long jLongValue2 = Long.valueOf(config149).longValue();
                NetworkConfigCenter.setNetworkChangeThresholdTime(jLongValue2);
                editorEdit46.putLong("NETWORK_CHANGE_THRESHOLD_TIME", jLongValue2).apply();
            } else {
                editorEdit46.remove("NETWORK_CHANGE_THRESHOLD_TIME").apply();
            }
        } catch (Exception e157) {
            ALog.m356e("awcn.OrangeConfigImpl", "setNetworkChangeThresholdTime fail", null, C4541e.f11120a, e157);
        }
        try {
            SharedPreferences.Editor editorEdit47 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config150 = getConfig(str, "network_multi_path_biz_white_list", null);
            if (!TextUtils.isEmpty(config150)) {
                NetworkConfigCenter.setMultiPathWhiteBiz(config150);
                editorEdit47.putString("MULTI_PATH_WHITE_BIZ", config150).apply();
            } else {
                editorEdit47.remove("MULTI_PATH_WHITE_BIZ").apply();
            }
        } catch (Exception e158) {
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiPathWhiteBiz fail", null, C4541e.f11120a, e158);
        }
        try {
            SharedPreferences.Editor editorEdit48 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config151 = getConfig(str, "network_multi_path_url_white_list", null);
            if (!TextUtils.isEmpty(config151)) {
                NetworkConfigCenter.setMultiPathWhiteURL(config151);
                editorEdit48.putString("MULTI_PATH_WHITE_URL", config151).apply();
            } else {
                editorEdit48.remove("MULTI_PATH_WHITE_URL").apply();
            }
        } catch (Exception e159) {
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiPathWhiteURL fail", null, C4541e.f11120a, e159);
        }
        try {
            SharedPreferences.Editor editorEdit49 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config152 = getConfig(str, "network_multi_path_ab_white_list", null);
            if (!TextUtils.isEmpty(config152)) {
                NetworkConfigCenter.setMultiPathAbWhiteList(config152);
                editorEdit49.putString("MULTI_PATH_WHITE_AB", config152).apply();
            } else {
                editorEdit49.remove("MULTI_PATH_WHITE_AB").apply();
            }
        } catch (Exception e160) {
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiPathAbWhiteList fail", null, C4541e.f11120a, e160);
        }
        try {
            SharedPreferences.Editor editorEdit50 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config153 = getConfig(str, "network_multi_path_monitor_enable_switch", null);
            if (!TextUtils.isEmpty(config153)) {
                boolean zBooleanValue5 = Boolean.valueOf(config153).booleanValue();
                AwcnConfig.setMultiNetworkMonitorEnable(zBooleanValue5);
                editorEdit50.putBoolean("multi_path_monitor", zBooleanValue5).apply();
            } else {
                editorEdit50.remove("multi_path_monitor").apply();
            }
        } catch (Exception e161) {
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiNetworkMonitorEnable fail", null, C4541e.f11120a, e161);
        }
        try {
            SharedPreferences.Editor editorEdit51 = SharePreferencesUtils.getCorePreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config154 = getConfig(str, "network_multi_path_harmony_white_list", null);
            if (!TextUtils.isEmpty(config154)) {
                AwcnConfig.setHarmonyWhiteList(config154);
                editorEdit51.putString("multi_path_harmony_white_list", config154).apply();
            } else {
                editorEdit51.remove("multi_path_harmony_white_list").apply();
            }
            i140 = 3;
            str148 = null;
        } catch (Exception e162) {
            str148 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHarmonyWhiteList fail", null, C4541e.f11120a, e162);
            i140 = 3;
        }
        try {
            String[] strArr140 = new String[i140];
            strArr140[0] = str;
            strArr140[1] = "network_multi_path_user_toast_text";
            strArr140[2] = str148;
            String config155 = getConfig(strArr140);
            if (!TextUtils.isEmpty(config155)) {
                AwcnConfig.setMultiPathUserToastText(config155);
            }
            i141 = 3;
            str149 = null;
        } catch (Exception e163) {
            str149 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiPathUserToastText fail", null, C4541e.f11120a, e163);
            i141 = 3;
        }
        try {
            String[] strArr141 = new String[i141];
            strArr141[0] = str;
            strArr141[1] = "network_multi_path_toast_tire_time";
            strArr141[2] = str149;
            String config156 = getConfig(strArr141);
            if (!TextUtils.isEmpty(config156)) {
                AwcnConfig.setMultiPathToastTireTime(Integer.parseInt(config156));
            }
            i142 = 3;
            str150 = null;
        } catch (Exception e164) {
            str150 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMultiPathToastTireTime fail", null, C4541e.f11120a, e164);
            i142 = 3;
        }
        try {
            String[] strArr142 = new String[i142];
            strArr142[0] = str;
            strArr142[1] = "network_http3_black_list_switch";
            strArr142[2] = str150;
            String config157 = getConfig(strArr142);
            SharedPreferences.Editor editorEdit52 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config157)) {
                AwcnConfig.setHttp3BlackList(config157);
                editorEdit52.putString("network_http3_black_list", config157);
                editorEdit52.apply();
            } else {
                editorEdit52.remove("network_http3_black_list");
                editorEdit52.apply();
            }
            i143 = 3;
            str151 = null;
        } catch (Exception e165) {
            str151 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3BlackList fail", null, C4541e.f11120a, e165);
            i143 = 3;
        }
        try {
            String[] strArr143 = new String[i143];
            strArr143[0] = str;
            strArr143[1] = "network_http3_vip_black_list_switch";
            strArr143[2] = str151;
            String config158 = getConfig(strArr143);
            SharedPreferences.Editor editorEdit53 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config158)) {
                AwcnConfig.setHttp3VipBlackList(config158);
                editorEdit53.putString("network_http3_vip_black_list", config158);
                editorEdit53.apply();
            } else {
                editorEdit53.remove("network_http3_vip_black_list");
                editorEdit53.apply();
            }
            i144 = 3;
            str152 = null;
        } catch (Exception e166) {
            str152 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3VipBlackList fail", null, C4541e.f11120a, e166);
            i144 = 3;
        }
        try {
            String[] strArr144 = new String[i144];
            strArr144[0] = str;
            strArr144[1] = "network_http3_white_list_switch";
            strArr144[2] = str152;
            String config159 = getConfig(strArr144);
            if (!TextUtils.isEmpty(config159)) {
                AwcnConfig.setHttp3WhiteList(config159);
            }
            i145 = 3;
            str153 = null;
        } catch (Exception e167) {
            str153 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3WhiteList fail", null, C4541e.f11120a, e167);
            i145 = 3;
        }
        try {
            String[] strArr145 = new String[i145];
            strArr145[0] = str;
            strArr145[1] = "network_zstd_dict_decompress_white_list";
            strArr145[2] = str153;
            String config160 = getConfig(strArr145);
            SharedPreferences.Editor editorEdit54 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config160)) {
                AwcnConfig.setZstdDictDecompressWhiteList(config160);
                editorEdit54.putString("network_zstd_dict_white_list", config160);
                editorEdit54.apply();
            } else {
                editorEdit54.remove("network_zstd_dict_white_list");
                editorEdit54.apply();
            }
            i146 = 3;
            str154 = null;
        } catch (Exception e168) {
            str154 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setZstdDictDecompressWhiteList fail", null, C4541e.f11120a, e168);
            i146 = 3;
        }
        try {
            String[] strArr146 = new String[i146];
            strArr146[0] = str;
            strArr146[1] = "network_lunch_after_amdc_white_list_switch";
            strArr146[2] = str154;
            String config161 = getConfig(strArr146);
            SharedPreferences.Editor editorEdit55 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config161)) {
                AwcnConfig.setLunchAfterAmdcList(config161);
                editorEdit55.putString("network_lunch_after_amdc_white_list", config161);
                editorEdit55.apply();
            } else {
                editorEdit55.remove("network_lunch_after_amdc_white_list");
                editorEdit55.apply();
            }
            i147 = 3;
            str155 = null;
        } catch (Exception e169) {
            str155 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setLunchAfterAmdcList fail", null, C4541e.f11120a, e169);
            i147 = 3;
        }
        try {
            String[] strArr147 = new String[i147];
            strArr147[0] = str;
            strArr147[1] = "network_http3_1rtt_white_list_switch";
            strArr147[2] = str155;
            String config162 = getConfig(strArr147);
            SharedPreferences.Editor editorEdit56 = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config162)) {
                AwcnConfig.set1RttHttp3WhiteList(config162);
                editorEdit56.putString("network_http3_1rtt_write_list", config162);
                editorEdit56.apply();
            } else {
                editorEdit56.remove("network_http3_1rtt_write_list");
                editorEdit56.apply();
            }
            i148 = 3;
            str156 = null;
        } catch (Exception e170) {
            str156 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "set1RttHttp3WhiteList fail", null, C4541e.f11120a, e170);
            i148 = 3;
        }
        try {
            String[] strArr148 = new String[i148];
            strArr148[0] = str;
            strArr148[1] = "network_http3_disable_host_white_list";
            strArr148[2] = str156;
            String config163 = getConfig(strArr148);
            SharedPreferences.Editor editorEdit57 = SharePreferencesUtils.getCorePreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config163)) {
                AwcnConfig.setHttp3DisabledWhiteList(config163);
                editorEdit57.putString("network_http3_disable_host_white_list_key", config163);
                editorEdit57.apply();
            } else {
                editorEdit57.remove("network_http3_disable_host_white_list_key");
                editorEdit57.apply();
            }
            i149 = 3;
            str157 = null;
        } catch (Exception e171) {
            str157 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3DisabledWhiteList fail", null, C4541e.f11120a, e171);
            i149 = 3;
        }
        try {
            String[] strArr149 = new String[i149];
            strArr149[0] = str;
            strArr149[1] = "network_http3_0rtt_white_list_switch";
            strArr149[2] = str157;
            String config164 = getConfig(strArr149);
            SharedPreferences.Editor editorEdit58 = SharePreferencesUtils.getCorePreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config164)) {
                AwcnConfig.set0RttHttp3WhiteList(config164);
                editorEdit58.putString("network_http3_0rtt_write_list", config164);
                editorEdit58.apply();
            } else {
                editorEdit58.remove("network_http3_0rtt_write_list");
                editorEdit58.apply();
            }
            i150 = 3;
            str158 = null;
        } catch (Exception e172) {
            str158 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "set0RttHttp3WhiteList fail", null, C4541e.f11120a, e172);
            i150 = 3;
        }
        try {
            String[] strArr150 = new String[i150];
            strArr150[0] = str;
            strArr150[1] = "network_allow_retry_use_long_link_white_list_switch";
            strArr150[2] = str158;
            String config165 = getConfig(strArr150);
            SharedPreferences.Editor editorEdit59 = SharePreferencesUtils.getCorePreferences(NetworkSdkSetting.getContext()).edit();
            if (!TextUtils.isEmpty(config165)) {
                AwcnConfig.setAllowRetryUseLongLinkWhiteList(config165);
                editorEdit59.putString("ALLOW_RETRY_USE_LONG_LINK_WHITE_LIST_KEY", config165);
                editorEdit59.apply();
            } else {
                editorEdit59.remove("ALLOW_RETRY_USE_LONG_LINK_WHITE_LIST_KEY");
                editorEdit59.apply();
            }
        } catch (Exception e173) {
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowRetryUseLongLinkWhiteList fail", null, C4541e.f11120a, e173);
        }
        try {
            SharedPreferences.Editor editorEdit60 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config166 = getConfig(str, "network_qos_biz_white_list", null);
            if (!TextUtils.isEmpty(config166)) {
                AwcnConfig.setQosBizWhiteList(config166);
                editorEdit60.putString("network_qos_biz_white_list", config166).apply();
            } else {
                editorEdit60.remove("network_qos_biz_white_list").apply();
            }
        } catch (Exception e174) {
            ALog.m356e("awcn.OrangeConfigImpl", "setQosBizWhiteList fail", null, C4541e.f11120a, e174);
        }
        try {
            SharedPreferences.Editor editorEdit61 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config167 = getConfig(str, "network_qos_host_white_list", null);
            if (!TextUtils.isEmpty(config167)) {
                AwcnConfig.setQosHostWhiteList(config167);
                editorEdit61.putString("network_qos_host_white_list", config167).apply();
            } else {
                editorEdit61.remove("network_qos_host_white_list").apply();
            }
            i151 = 3;
            str159 = null;
        } catch (Exception e175) {
            str159 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setQosHostWhiteList fail", null, C4541e.f11120a, e175);
            i151 = 3;
        }
        try {
            String[] strArr151 = new String[i151];
            strArr151[0] = str;
            strArr151[1] = "network_download_async_ratio";
            strArr151[2] = str159;
            String config168 = getConfig(strArr151);
            if (!TextUtils.isEmpty(config168)) {
                AwcnConfig.setDownloadAsyncRatio(Integer.parseInt(config168), PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit(), GlobalAppRuntimeInfo.getContext());
            }
        } catch (Exception e176) {
            ALog.m356e("awcn.OrangeConfigImpl", "setDownloadAsyncRatio fail", null, C4541e.f11120a, e176);
        }
        try {
            SharedPreferences.Editor editorEdit62 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config169 = getConfig(str, "network_http3_opt_white_list_switch", null);
            if (!TextUtils.isEmpty(config169)) {
                AwcnConfig.setHttp3OptWhiteList(config169);
                editorEdit62.putString("network_http3_opt_white_list", config169).apply();
            } else {
                editorEdit62.remove("network_http3_opt_white_list").apply();
            }
            i152 = 3;
            str160 = null;
        } catch (Exception e177) {
            str160 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttp3OptWhiteList fail", null, C4541e.f11120a, e177);
            i152 = 3;
        }
        try {
            String[] strArr152 = new String[i152];
            strArr152[0] = str;
            strArr152[1] = "network_diagnosis_enable";
            strArr152[2] = str160;
            String config170 = getConfig(strArr152);
            if (!TextUtils.isEmpty(config170)) {
                NetworkConfigCenter.setNetworkDiagnosisOpened(Boolean.valueOf(config170).booleanValue());
            }
            i153 = 3;
            str161 = null;
        } catch (Exception e178) {
            str161 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setNetworkDiagnosisOpened fail", null, C4541e.f11120a, e178);
            i153 = 3;
        }
        try {
            String[] strArr153 = new String[i153];
            strArr153[0] = str;
            strArr153[1] = "network_exception_detect_url";
            strArr153[2] = str161;
            String config171 = getConfig(strArr153);
            if (!TextUtils.isEmpty(config171)) {
                AwcnConfig.setExceptionDetectUrl(config171);
            }
            i154 = 3;
            str162 = null;
        } catch (Exception e179) {
            str162 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setExceptionDetectUrl fail", null, C4541e.f11120a, e179);
            i154 = 3;
        }
        try {
            String[] strArr154 = new String[i154];
            strArr154[0] = str;
            strArr154[1] = "network_http_detect_white_list";
            strArr154[2] = str162;
            String config172 = getConfig(strArr154);
            if (!TextUtils.isEmpty(config172)) {
                AwcnConfig.setHttpDetectWhiteList(config172);
            }
            i155 = 3;
            str163 = null;
        } catch (Exception e180) {
            str163 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttpDetectWhiteList fail", null, C4541e.f11120a, e180);
            i155 = 3;
        }
        try {
            String[] strArr155 = new String[i155];
            strArr155[0] = str;
            strArr155[1] = "network_detect_center_enable_switch";
            strArr155[2] = str163;
            String config173 = getConfig(strArr155);
            SharedPreferences.Editor editorEdit63 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            if (!TextUtils.isEmpty(config173)) {
                boolean zBooleanValue6 = Boolean.valueOf(config173).booleanValue();
                editorEdit63.putBoolean("DETECT_CENTER_ENABLE", zBooleanValue6);
                AwcnConfig.setDetectCenterEnable(zBooleanValue6);
            } else {
                editorEdit63.remove("DETECT_CENTER_ENABLE");
            }
            editorEdit63.apply();
            i156 = 3;
            str164 = null;
        } catch (Exception e181) {
            str164 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setDetectCenterEnable fail", null, C4541e.f11120a, e181);
            i156 = 3;
        }
        try {
            String[] strArr156 = new String[i156];
            strArr156[0] = str;
            strArr156[1] = "network_complex_connect_enable_switch";
            strArr156[2] = str164;
            String config174 = getConfig(strArr156);
            if (!TextUtils.isEmpty(config174)) {
                AwcnConfig.setComplexConnectEnable(Boolean.valueOf(config174).booleanValue());
            }
            i157 = 3;
            str165 = null;
        } catch (Exception e182) {
            str165 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setComplexConnectEnable fail", null, C4541e.f11120a, e182);
            i157 = 3;
        }
        try {
            String[] strArr157 = new String[i157];
            strArr157[0] = str;
            strArr157[1] = "network_complex_connect_white_list";
            strArr157[2] = str165;
            String config175 = getConfig(strArr157);
            if (!TextUtils.isEmpty(config175)) {
                AwcnConfig.setComplexConnectWhiteList(config175);
            }
            i158 = 3;
            str166 = null;
        } catch (Exception e183) {
            str166 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setComplexConnectWhiteList fail", null, C4541e.f11120a, e183);
            i158 = 3;
        }
        try {
            String[] strArr158 = new String[i158];
            strArr158[0] = str;
            strArr158[1] = "network_delay_complex_connect";
            strArr158[2] = str166;
            String config176 = getConfig(strArr158);
            if (!TextUtils.isEmpty(config176)) {
                AwcnConfig.setComplexConnectDelayTime(Long.valueOf(config176).longValue());
            }
            i159 = 3;
            str167 = null;
        } catch (Exception e184) {
            str167 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setComplexConnectDelayTime fail", null, C4541e.f11120a, e184);
            i159 = 3;
        }
        try {
            String[] strArr159 = new String[i159];
            strArr159[0] = str;
            strArr159[1] = "network_fast_degrade_white_list";
            strArr159[2] = str167;
            String config177 = getConfig(strArr159);
            if (!TextUtils.isEmpty(config177)) {
                NetworkConfigCenter.setAllowFastDegradeUrlList(config177);
            }
            i160 = 3;
            str168 = null;
        } catch (Exception e185) {
            str168 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setAllowFastDegradeUrlList fail", null, C4541e.f11120a, e185);
            i160 = 3;
        }
        try {
            String[] strArr160 = new String[i160];
            strArr160[0] = str;
            strArr160[1] = "network_ipv6_detect_enable_switch";
            strArr160[2] = str168;
            String config178 = getConfig(strArr160);
            SharedPreferences.Editor editorEdit64 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            if (!TextUtils.isEmpty(config178)) {
                boolean zBooleanValue7 = Boolean.valueOf(config178).booleanValue();
                AwcnConfig.setIpv6DetectEnable(zBooleanValue7);
                editorEdit64.putBoolean("network_ipv6_detect", zBooleanValue7);
            } else {
                editorEdit64.remove("network_ipv6_detect");
            }
            editorEdit64.apply();
            i161 = 3;
            str169 = null;
        } catch (Exception e186) {
            str169 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setIpv6DetectEnable fail", null, C4541e.f11120a, e186);
            i161 = 3;
        }
        try {
            String[] strArr161 = new String[i161];
            strArr161[0] = str;
            strArr161[1] = "network_mtu_detect_enable_switch";
            strArr161[2] = str169;
            String config179 = getConfig(strArr161);
            if (!TextUtils.isEmpty(config179)) {
                AwcnConfig.setMTUDetectEnable(Boolean.valueOf(config179).booleanValue());
            }
            i162 = 3;
            str170 = null;
        } catch (Exception e187) {
            str170 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMTUDetectEnable fail", null, C4541e.f11120a, e187);
            i162 = 3;
        }
        try {
            String[] strArr162 = new String[i162];
            strArr162[0] = str;
            strArr162[1] = "network_ipv6_rectification_enable_switch";
            strArr162[2] = str170;
            String config180 = getConfig(strArr162);
            SharedPreferences.Editor editorEdit65 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            if (!TextUtils.isEmpty(config180)) {
                boolean zBooleanValue8 = Boolean.valueOf(config180).booleanValue();
                AwcnConfig.setIpv6RectificationEnable(zBooleanValue8);
                editorEdit65.putBoolean("network_ipv6_rectification", zBooleanValue8);
            } else {
                editorEdit65.remove("network_ipv6_rectification");
            }
            editorEdit65.apply();
            i163 = 3;
            str171 = null;
        } catch (Exception e188) {
            str171 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setIpv6RectificationEnable fail", null, C4541e.f11120a, e188);
            i163 = 3;
        }
        try {
            String[] strArr163 = new String[i163];
            strArr163[0] = str;
            strArr163[1] = "network_okhttp_switch";
            strArr163[2] = str171;
            String config181 = getConfig(strArr163);
            SharedPreferences.Editor editorEdit66 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            if (!TextUtils.isEmpty(config181)) {
                boolean zBooleanValue9 = Boolean.valueOf(config181).booleanValue();
                AwcnConfig.setOkHttpEnable(zBooleanValue9);
                editorEdit66.putBoolean("network_okhttp_key", zBooleanValue9);
            } else {
                editorEdit66.remove("network_okhttp_key");
            }
            editorEdit66.apply();
            i164 = 3;
            str172 = null;
        } catch (Exception e189) {
            str172 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setOkHttpEnable fail", null, C4541e.f11120a, e189);
            i164 = 3;
        }
        try {
            String[] strArr164 = new String[i164];
            strArr164[0] = str;
            strArr164[1] = "network_tunnel_enable_switch";
            strArr164[2] = str172;
            String config182 = getConfig(strArr164);
            SharedPreferences.Editor editorEdit67 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            if (!TextUtils.isEmpty(config182)) {
                boolean zBooleanValue10 = Boolean.valueOf(config182).booleanValue();
                AwcnConfig.setTunnelEnable(zBooleanValue10);
                editorEdit67.putBoolean("network_tunnel_enable", zBooleanValue10);
            } else {
                editorEdit67.remove("network_tunnel_enable");
            }
            editorEdit67.apply();
        } catch (Exception e190) {
            ALog.m356e("awcn.OrangeConfigImpl", "setTunnelEnable fail", null, C4541e.f11120a, e190);
        }
        try {
            SharedPreferences.Editor editorEdit68 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config183 = getConfig(str, "network_okhttp_host_white_list", null);
            if (!TextUtils.isEmpty(config183)) {
                AwcnConfig.setOkhttpHostWhiteList(config183);
                editorEdit68.putString("network_okhttp_white_list", config183).apply();
            } else {
                editorEdit68.remove("network_okhttp_white_list").apply();
            }
        } catch (Exception e191) {
            ALog.m356e("awcn.OrangeConfigImpl", "setOkhttpHostWhiteList fail", null, C4541e.f11120a, e191);
        }
        try {
            SharedPreferences.Editor editorEdit69 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config184 = getConfig(str, "network_okhttp_pre_build_list", null);
            if (!TextUtils.isEmpty(config184)) {
                AwcnConfig.setOkhttpPreBuildList(config184);
                editorEdit69.putString("network_okhttp_pre_build_list", config184).apply();
            } else {
                editorEdit69.remove("network_okhttp_pre_build_list").apply();
            }
            i165 = 3;
            str173 = null;
        } catch (Exception e192) {
            str173 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setOkhttpPreBuildList fail", null, C4541e.f11120a, e192);
            i165 = 3;
        }
        try {
            String[] strArr165 = new String[i165];
            strArr165[0] = str;
            strArr165[1] = "network_rtt_detector_enable_switch";
            strArr165[2] = str173;
            String config185 = getConfig(strArr165);
            if (!TextUtils.isEmpty(config185)) {
                AwcnConfig.setRTTDetectEnable(Boolean.valueOf(config185).booleanValue());
            }
            i166 = 3;
            str174 = null;
        } catch (Exception e193) {
            str174 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setRTTDetectEnable fail", null, C4541e.f11120a, e193);
            i166 = 3;
        }
        try {
            String[] strArr166 = new String[i166];
            strArr166[0] = str;
            strArr166[1] = "network_falco_id_enable_switch";
            strArr166[2] = str174;
            String config186 = getConfig(strArr166);
            if (!TextUtils.isEmpty(config186)) {
                NetworkConfigCenter.setFalcoIdEnable(Boolean.valueOf(config186).booleanValue());
            }
            i167 = 3;
            str175 = null;
        } catch (Exception e194) {
            str175 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setFalcoIdEnable fail", null, C4541e.f11120a, e194);
            i167 = 3;
        }
        try {
            String[] strArr167 = new String[i167];
            strArr167[0] = str;
            strArr167[1] = "network_analysis_monitor_switch";
            strArr167[2] = str175;
            String config187 = getConfig(strArr167);
            if (!TextUtils.isEmpty(config187)) {
                NetworkConfigCenter.setNetworkAnalysisMonitor(Boolean.valueOf(config187).booleanValue());
            }
        } catch (Exception e195) {
            ALog.m356e("awcn.OrangeConfigImpl", "setNetworkAnalysisMonitor fail", null, C4541e.f11120a, e195);
        }
        try {
            SharedPreferences.Editor editorEdit70 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config188 = getConfig(str, "network_falco_id_white_list", null);
            if (!TextUtils.isEmpty(config188)) {
                NetworkConfigCenter.setFalcoIdWhiteList(config188);
                editorEdit70.putString("network_falco_id_white_list", config188).apply();
            } else {
                editorEdit70.remove("network_falco_id_white_list").apply();
            }
            i168 = 3;
            str176 = null;
        } catch (Exception e196) {
            str176 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setFalcoIdWhiteList fail", null, C4541e.f11120a, e196);
            i168 = 3;
        }
        try {
            String[] strArr168 = new String[i168];
            strArr168[0] = str;
            strArr168[1] = "network_session_wait_time";
            strArr168[2] = str176;
            String config189 = getConfig(strArr168);
            if (!TextUtils.isEmpty(config189)) {
                NetworkConfigCenter.setSessionConnectWaitTime(Integer.valueOf(config189).intValue());
            }
            i169 = 3;
            str177 = null;
        } catch (Exception e197) {
            str177 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setSessionConnectWaitTime fail", null, C4541e.f11120a, e197);
            i169 = 3;
        }
        try {
            String[] strArr169 = new String[i169];
            strArr169[0] = str;
            strArr169[1] = "network_http_session_wait_time";
            strArr169[2] = str177;
            String config190 = getConfig(strArr169);
            if (!TextUtils.isEmpty(config190)) {
                NetworkConfigCenter.setHttpSessionConnectWaitTime(Integer.valueOf(config190).intValue());
            }
            i170 = 3;
            str178 = null;
        } catch (Exception e198) {
            str178 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttpSessionConnectWaitTime fail", null, C4541e.f11120a, e198);
            i170 = 3;
        }
        try {
            String[] strArr170 = new String[i170];
            strArr170[0] = str;
            strArr170[1] = "network_socket_boost_host_list";
            strArr170[2] = str178;
            String config191 = getConfig(strArr170);
            if (!TextUtils.isEmpty(config191)) {
                AwcnConfig.setSocketBoostHost(config191);
            }
        } catch (Exception e199) {
            ALog.m356e("awcn.OrangeConfigImpl", "setSocketBoostHost fail", null, C4541e.f11120a, e199);
        }
        try {
            SharedPreferences.Editor editorEdit71 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config192 = getConfig(str, "network_http_cache_config", null);
            if (!TextUtils.isEmpty(config192)) {
                NetworkConfigCenter.setHttpCacheConfigs(config192);
                editorEdit71.putString("network_http_cache_config", config192).apply();
            } else {
                editorEdit71.remove("network_http_cache_config").apply();
            }
            i171 = 3;
            str179 = null;
        } catch (Exception e200) {
            str179 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setHttpCacheConfigs fail", null, C4541e.f11120a, e200);
            i171 = 3;
        }
        try {
            String[] strArr171 = new String[i171];
            strArr171[0] = str;
            strArr171[1] = "network_mpquic_enable_switch";
            strArr171[2] = str179;
            String config193 = getConfig(strArr171);
            if (!TextUtils.isEmpty(config193)) {
                AwcnConfig.setMPQuicConfigSwitch(Boolean.valueOf(config193).booleanValue());
            }
            i172 = 3;
            str180 = null;
        } catch (Exception e201) {
            str180 = null;
            ALog.m356e("awcn.OrangeConfigImpl", "setMPQuicConfigSwitch fail", null, C4541e.f11120a, e201);
            i172 = 3;
        }
        try {
            String[] strArr172 = new String[i172];
            strArr172[0] = str;
            strArr172[1] = "network_eagain_enable_switch";
            strArr172[2] = str180;
            String config194 = getConfig(strArr172);
            if (!TextUtils.isEmpty(config194)) {
                AwcnConfig.setEagainOptimizeEnable(Boolean.valueOf(config194).booleanValue());
            }
        } catch (Exception e202) {
            ALog.m356e("awcn.OrangeConfigImpl", "setEagainOptimizeEnable fail", null, C4541e.f11120a, e202);
        }
        try {
            SharedPreferences.Editor editorEdit72 = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            String config195 = getConfig(str, "network_redundant_session_fix_switch", null);
            if (!TextUtils.isEmpty(config195)) {
                editorEdit72.putBoolean("network_redundant_session_fix", Boolean.valueOf(config195).booleanValue()).apply();
            } else {
                editorEdit72.remove("network_redundant_session_fix").apply();
            }
        } catch (Exception e203) {
            ALog.m356e("awcn.OrangeConfigImpl", "network_redundant_session_fix_switch fail", null, C4541e.f11120a, e203);
        }
    }

    public final void updateAmdcConfig(String str) {
        try {
            String config = getConfig(str, "amdc_control_mode", null);
            String config2 = getConfig(str, "amdc_control_list", null);
            if (!TextUtils.isEmpty(config) && !TextUtils.isEmpty(config2)) {
                int iIntValue = Integer.valueOf(config).intValue();
                JSONArray jSONArray = new JSONArray(config2);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                AmdcRuntimeInfo.setControlMode(iIntValue, arrayList);
            }
        } catch (Exception e) {
            ALog.m355e("awcn.OrangeConfigImpl", "[updateAmdcConfig]", null, e, new Object[0]);
        }
        try {
            String config3 = getConfig(str, "amdc_update_mode_enable_switch", null);
            if (TextUtils.isEmpty(config3)) {
                return;
            }
            AmdcRuntimeInfo.setUpdateModeEnable(Boolean.parseBoolean(config3));
        } catch (Exception e2) {
            ALog.m356e("awcn.OrangeConfigImpl", "setUpdateModeEnable fail", null, C4541e.f11120a, e2);
        }
    }
}
