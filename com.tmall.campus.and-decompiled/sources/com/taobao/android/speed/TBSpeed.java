package com.taobao.android.speed;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.LifecycleKt$$ExternalSyntheticBackportWithForwarding0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.ut.abtest.UTABTest;
import com.alibaba.ut.abtest.Variation;
import com.kuaishou.weapon.p887p0.C12938bo;
import com.p1580ut.mini.UTAnalytics;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import mtopsdk.common.util.RemoteConfig;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class TBSpeed {
    private static final String ENABLE_SPEED_GRAY = "speedGray";
    private static final boolean ENABLE_SPEED_GRAY_DEFAULT = false;
    private static final String ENABLE_SPEED_OPEN = "speedOpen";
    private static final boolean ENABLE_SPEED_OPEN_DEFAULT = false;
    private static final String ENABLE_SPEED_SWITCH = "isSpeedEnable";
    private static final boolean ENABLE_SPEED_SWITCH_DEFAULT = true;
    private static final String ORANGE_GROUP_NAME = "taobao_speed";
    private static final String SPEED_OPEN_BLACKLIST = "speedBlackList";
    private static final String SP_FILE_NAME = "taobao_speed";
    private static final String SP_FILE_NAME_OTHER_PROCESS = "taobao_speed_other_process";
    private static final String SP_SPEED_ADV_INTERVAL = "taobao_speed_adv_interval";
    private static final String SP_SPEED_BIZ_MAP_KEY = "taobao_speed_biz_map";
    private static final String SP_SPEED_CONFIG_SETTED = "taobao_speed_config_setted";
    private static final String SP_SPEED_DATA_TRACK = "taobao_speed_data_track";
    private static final String SP_SPEED_DESC = "taobao_speed_desc";
    private static final String SP_SPEED_GRAY_KEY = "taobao_speed_gray";
    private static final String SP_SPEED_OPEN_BLACKLIST_KEY = "taobao_speed_open_blacklist";
    private static final String SP_SPEED_OPEN_KEY = "taobao_speed_open";
    private static final String SP_SPEED_SWITCH_KEY = "taobao_speed_switch_enable";
    private static final String SP_SPEED_TOP_LEVEL_KEY = "taobao_speed_top_level";
    private static final String SP_SPEED_UTDID_KEY = "taobao_speed_utdid";
    private static final String SP_SUB_EDITION_KEY = "taobao_sub_edition";
    private static final String SP_SUB_EDITION_PASS_PARAMS_KEY = "taobao_sub_edition_pass_params";
    private static final String TAG = "TBSpeed";
    public static final String TAO_SUB_EDITION_DEFAULT = "";
    public static final String TAO_SUB_EDITION_SPEED_DEFAULT = "speed_-1";
    public static final String TAO_SUB_EDITION_SPEED_GRAY = "speed_-2";
    public static final String TAO_SUB_EDITION_STANDARD_GRAY = "standard_-2";
    private static final int TOP_LEVEL_SWITCH_CANCEL = 3;
    private static final int TOP_LEVEL_SWITCH_OFF = 2;
    private static final int TOP_LEVEL_SWITCH_ON = 1;
    private static final String UT_AB_CONST_COMPONENT = "tbspeed";
    private static final String UT_AB_CONST_DESC = "desc";
    private static final String UT_AB_CONST_MODULE_PREFIX = "androidSpeed";
    private static final String UT_AB_CONST_SUB_EDITION = "subEdition";
    private static Map<String, Boolean> sBizSpeedMap = null;
    private static String sBlackListString = null;
    private static String sDataTrack = null;
    private static String sLatestSubEdition = null;
    private static Set<String> sOpenBlackList = null;
    private static boolean sOpenByOrange = false;
    private static OConfigListener sOrangeListener = null;
    private static String sProcessName = null;
    private static String sSpeedAdvInterval = null;
    private static String sSpeedDesc = null;
    private static boolean sSpeedForTesting = false;
    private static boolean sSpeedGray = false;
    private static boolean sSpeedOpen = false;
    private static boolean sSpeedSwitchEnable = true;
    private static int sSpeedTopLevelSwitch = 3;
    private static String sSubEdition;
    private static String sSubEditionPassParams;
    private static final AtomicBoolean sInitState = new AtomicBoolean(false);
    private static final AtomicReference<Context> sGlobalContextRef = new AtomicReference<>(null);
    private static Set<String> sWhiteList = new HashSet<String>() { // from class: com.taobao.android.speed.TBSpeed.1
        {
            add("hLauncher");
            add("DIo");
            add("hAsyncCreV");
            add("DMtop");
            add("DTemplate");
            add("hTbMainFg");
            add("hReTypeOpt");
            add("DNavBar");
            add("hDRefresh");
            add("DSurface");
            add("DQuery");
            add("hRequest");
            add("hOlMo");
            add("nextLaunch");
            add("h2Back");
            add("bcwx");
            add("hDinamicX");
            add("Olaunch");
            add("hViewType");
            add("M1DepDown");
            add("hGapHandle");
            add("MtbDifUtil");
            add("hOrange");
            add("tlog");
            add("hRmdDecora");
            add("ZCache3");
            add("hImgAutoR");
            add("DLogic");
            add("hImgReLay");
            add("DVideo2");
            add("hIcons");
            add("DReDraw");
            add("M2TF");
            add("M2ALL");
            add("M2INIT");
            add("hRmd2Delay");
            add("UCLazyInit");
            add("mEnablePR");
            add("DInflate");
            add("DRender2");
            add("DPreset");
            add("DLaunch2");
            add("NWServiceB");
            add("weexH5Off");
            add("hPreCreOff");
            add("link2Head");
            add("prewvWeb");
            add("ngLaunch");
            add("preLink");
            add("preRender");
            add(RemoteConfig.TB_SPEED_U_LAND);
            add("hAdvLau");
            add("hPreCre2");
            add("hPreReq2");
            add("hGW2");
            add("hThread");
            add("hDXCreView");
            add("hPreParam");
            add("hDX3");
            add("hEventRe");
            add("hAdvCre");
            add("tucaoba");
            add("daiPre");
        }
    };

    @Deprecated
    public static boolean isSpeedEdition(Context context) {
        return false;
    }

    private static void initContextIfNecessary(Context context) {
        AtomicReference<Context> atomicReference = sGlobalContextRef;
        if (atomicReference.get() != null) {
            return;
        }
        if (!(context instanceof Application)) {
            context = context != null ? context.getApplicationContext() : null;
        }
        LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m320m(atomicReference, null, context);
    }

    public static String getSpeedDesc(Context context) {
        initContextIfNecessary(context);
        try {
            init();
        } catch (Throwable unused) {
        }
        Log.e(TAG, getCurrentSpeedStatus());
        if (TextUtils.isEmpty(sSpeedDesc)) {
            return null;
        }
        return sSpeedDesc;
    }

    public static int getSpeedAdvInterval() {
        try {
            return Integer.parseInt(sSpeedAdvInterval);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean isSpeedEdition(Context context, String str) {
        initContextIfNecessary(context);
        try {
            init();
        } catch (Throwable unused) {
        }
        int i = sSpeedTopLevelSwitch;
        if (i == 1) {
            return !TextUtils.equals(str, "hPreDrwRmd");
        }
        if (i == 2) {
            return false;
        }
        if (sSpeedForTesting) {
            return isSpeedEditionForConfig(str);
        }
        if (!sSpeedSwitchEnable) {
            return false;
        }
        Set<String> set = sOpenBlackList;
        if (set != null && set.contains(str)) {
            return false;
        }
        if (sOpenByOrange) {
            return true;
        }
        return isSpeedEdition(str);
    }

    private static boolean isSpeedEditionForConfig(String str) {
        Map<String, Boolean> map = sBizSpeedMap;
        if (map == null) {
            return false;
        }
        if (map.containsKey(str)) {
            return sBizSpeedMap.get(str).booleanValue();
        }
        return !sBizSpeedMap.containsValue(Boolean.TRUE);
    }

    private static boolean isSpeedEdition(String str) {
        Map<String, Boolean> map = sBizSpeedMap;
        if (map == null || !map.containsKey(str)) {
            boolean zContains = sWhiteList.contains(str);
            if (zContains) {
                Log.w(TAG, String.format("[%s]Default Switch check.", str));
            }
            return zContains;
        }
        return sBizSpeedMap.get(str).booleanValue();
    }

    public static String getCurrentSpeedStatus() {
        StringBuilder sb = new StringBuilder();
        int i = sSpeedTopLevelSwitch;
        if (i == 1) {
            sb.append("topLevel=on");
        } else if (i == 2) {
            sb.append("topLevel=off");
        } else {
            sb.append("当前桶号:");
            sb.append(sSubEdition);
            sb.append(", speedSwitch=");
            sb.append(sSpeedSwitchEnable);
            sb.append(", speedOpen=");
            sb.append(sSpeedOpen);
            sb.append(", speedGray=");
            sb.append(sSpeedGray && sOpenByOrange);
            String str = sBlackListString;
            if (str != null && !str.isEmpty()) {
                sb.append(", blackList=");
                sb.append(sBlackListString);
            }
        }
        Map<String, Boolean> map = sBizSpeedMap;
        if (map != null && !map.isEmpty()) {
            sb.append(", bizIds=");
            for (String str2 : sBizSpeedMap.keySet()) {
                Boolean bool = sBizSpeedMap.get(str2);
                if (bool != null && bool.booleanValue()) {
                    sb.append(str2);
                    sb.append("|");
                }
            }
        }
        return sb.toString();
    }

    public static String getSubEdition() {
        return sSubEdition;
    }

    public static String getSpeedPassParams() {
        return sSubEditionPassParams;
    }

    @Deprecated
    public static String getHomeBuckets() {
        return "";
    }

    public static void setSpeedEdition(Context context, String str, Map<String, String> map) {
        if (sSpeedForTesting) {
            return;
        }
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            putString(SP_SPEED_ADV_INTERVAL, map.get("advTime"));
        } else {
            putString(SP_SPEED_ADV_INTERVAL, "");
        }
        initContextIfNecessary(context);
        String valueAsString = "";
        for (Variation variation : UTABTest.activate(UT_AB_CONST_COMPONENT, getUTABModuleName(context))) {
            String name = variation.getName();
            if (UT_AB_CONST_DESC.equals(name)) {
                putString(SP_SPEED_DESC, variation.getValueAsString(""));
            } else if (UT_AB_CONST_SUB_EDITION.equals(name)) {
                valueAsString = variation.getValueAsString("");
                putString(SP_SUB_EDITION_KEY, valueAsString);
            } else {
                map2.put(name, Boolean.valueOf(variation.getValueAsBoolean(false)));
            }
        }
        try {
            init();
            initOrange();
            updateSpeedStatus(valueAsString, map2, false);
        } catch (Throwable unused) {
        }
    }

    public static void setSpeedPassParams(String str) {
        if (sSpeedOpen || sSpeedGray || TextUtils.equals(sSubEditionPassParams, str)) {
            return;
        }
        sSubEditionPassParams = str;
        putString(SP_SUB_EDITION_PASS_PARAMS_KEY, str);
    }

    public static void updateUTParams() {
        if (sSpeedOpen) {
            return;
        }
        if (!TextUtils.isEmpty(sSubEdition)) {
            UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("x-v-s", sSubEdition);
            if (TextUtils.isEmpty(sDataTrack)) {
                return;
            }
            SendService.getInstance().aliab = UTABTest.getAppActivateTrackId();
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().removeGlobalProperty("x-v-s");
    }

    public static void updateTopLevelStatus(Context context, int i) {
        putString(SP_SPEED_TOP_LEVEL_KEY, String.valueOf(i));
    }

    public static void updateSpeedConfigStatus(Context context, List<String> list, List<String> list2) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                map.put(it.next(), Boolean.TRUE);
            }
        } else if (list2 != null && !list2.isEmpty()) {
            Iterator<String> it2 = list2.iterator();
            while (it2.hasNext()) {
                map.put(it2.next(), Boolean.FALSE);
            }
        }
        updateSpeedStatus("", map, false);
        boolean z = !map.isEmpty();
        sSpeedForTesting = z;
        putBoolean(SP_SPEED_CONFIG_SETTED, z);
    }

    public static void updateDataTrack(String str) {
        putString(SP_SPEED_DATA_TRACK, str);
    }

    public static void updateSpeedUtdid(String str) {
        if (TextUtils.isEmpty(getString(SP_SPEED_UTDID_KEY, ""))) {
            putString(SP_SPEED_UTDID_KEY, str);
        }
    }

    private static void init() {
        if (sInitState.compareAndSet(false, true)) {
            sSpeedDesc = getString(SP_SPEED_DESC, "");
            sSpeedAdvInterval = getString(SP_SPEED_ADV_INTERVAL, "");
            sDataTrack = getString(SP_SPEED_DATA_TRACK, "");
            sSpeedTopLevelSwitch = Integer.parseInt(getString(SP_SPEED_TOP_LEVEL_KEY, String.valueOf(3)));
            sSpeedForTesting = getBoolean(SP_SPEED_CONFIG_SETTED, false);
            int i = sSpeedTopLevelSwitch;
            if (i == 1) {
                sSubEdition = TAO_SUB_EDITION_SPEED_DEFAULT;
                Log.e(TAG, "扫码全局开关打开");
                return;
            }
            if (i == 2) {
                sSubEdition = "";
                Log.e(TAG, "扫码全局开关关闭");
                return;
            }
            boolean z = getBoolean(SP_SPEED_SWITCH_KEY, true);
            sSpeedSwitchEnable = z;
            if (!z) {
                sSubEdition = "";
                Log.e(TAG, "init speedSwitchEnable=false");
                return;
            }
            String string = getString(SP_SPEED_OPEN_BLACKLIST_KEY, "");
            sBlackListString = string;
            if (!TextUtils.isEmpty(string)) {
                sOpenBlackList = new HashSet(Arrays.asList(sBlackListString.split(SymbolExpUtil.SYMBOL_COMMA)));
            }
            Log.e(TAG, "init openBlackList, set openBlackList=" + sBlackListString);
            boolean z2 = getBoolean(SP_SPEED_OPEN_KEY, false);
            sSpeedOpen = z2;
            if (z2) {
                sOpenByOrange = true;
                Log.e(TAG, "init speedOpen=true, set openByOrange=true");
                return;
            }
            boolean z3 = getBoolean(SP_SPEED_GRAY_KEY, false);
            sSpeedGray = z3;
            if (z3) {
                boolean zInGreyOpenBucket = inGreyOpenBucket();
                sOpenByOrange = zInGreyOpenBucket;
                if (zInGreyOpenBucket) {
                    sSubEdition = TAO_SUB_EDITION_SPEED_GRAY;
                    sSpeedDesc = TAO_SUB_EDITION_SPEED_GRAY;
                } else {
                    sSubEdition = TAO_SUB_EDITION_STANDARD_GRAY;
                    sSpeedDesc = TAO_SUB_EDITION_STANDARD_GRAY;
                }
                Log.e(TAG, "init speedGray=true, set openByOrange=" + sOpenByOrange);
                return;
            }
            sSubEditionPassParams = getString(SP_SUB_EDITION_PASS_PARAMS_KEY, "");
            String string2 = getString(SP_SUB_EDITION_KEY, "");
            sSubEdition = string2;
            sLatestSubEdition = string2;
            try {
                String string3 = getString(SP_SPEED_BIZ_MAP_KEY, "");
                Log.w(TAG, "read bizMapJson=" + string3);
                if (TextUtils.isEmpty(string3)) {
                    return;
                }
                sBizSpeedMap = (Map) JSON.parseObject(string3, new TypeReference<Map<String, Boolean>>() { // from class: com.taobao.android.speed.TBSpeed.2
                }, new Feature[0]);
            } catch (Throwable unused) {
            }
        }
    }

    private static boolean inGreyOpenBucket() {
        String string = getString(SP_SPEED_UTDID_KEY, "");
        return !TextUtils.isEmpty(string) && Math.abs(((long) string.hashCode()) % 100) < 50;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void updateSpeedStatus(String str, Map<String, Boolean> map, boolean z) {
        try {
            if (!sSpeedOpen && !sSpeedGray) {
                if (!sSpeedSwitchEnable) {
                    str = "";
                    map.clear();
                }
                if (map != null) {
                    if (!map.equals(sBizSpeedMap)) {
                        putString(SP_SPEED_BIZ_MAP_KEY, JSON.toJSONString(map));
                    }
                } else {
                    putString(SP_SPEED_BIZ_MAP_KEY, "");
                }
                if (!TextUtils.equals(str, sLatestSubEdition)) {
                    sLatestSubEdition = str;
                    Log.e(TAG, "save subEdition " + str);
                    putString(SP_SUB_EDITION_KEY, str);
                    if (z) {
                        sSubEdition = str;
                        sBizSpeedMap = map;
                        sOpenByOrange = TextUtils.equals(str, TAO_SUB_EDITION_SPEED_DEFAULT);
                        Log.e(TAG, "updateSpeedStatus, set openByOrange " + sOpenByOrange);
                        updateUTParams();
                    }
                }
            }
        } finally {
        }
    }

    private static void initOrange() {
        if (isMainProcess(sGlobalContextRef.get())) {
            try {
                if (sOrangeListener == null) {
                    sOrangeListener = new OConfigListener() { // from class: com.taobao.android.speed.TBSpeed.3
                        @Override // com.taobao.orange.OConfigListener
                        public void onConfigUpdate(String str, Map<String, String> map) {
                            String str2;
                            String str3;
                            Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
                            String str4 = "";
                            String str5 = configs == null ? "" : configs.get(TBSpeed.ENABLE_SPEED_SWITCH);
                            boolean z = TextUtils.isEmpty(str5) ? true : Boolean.parseBoolean(str5);
                            if (TBSpeed.sSpeedSwitchEnable != z) {
                                TBSpeed.putBoolean(TBSpeed.SP_SPEED_SWITCH_KEY, z);
                                boolean unused = TBSpeed.sSpeedSwitchEnable = z;
                                Log.e(TBSpeed.TAG, "orange update, set speedSwithEnable=" + z);
                                TBSpeed.updateSpeedStatus(TBSpeed.sLatestSubEdition, TBSpeed.sBizSpeedMap, true);
                            }
                            if (configs == null) {
                                str2 = "";
                            } else {
                                str2 = configs.get(TBSpeed.ENABLE_SPEED_OPEN);
                            }
                            boolean z2 = TextUtils.isEmpty(str2) ? false : Boolean.parseBoolean(str2);
                            if (TBSpeed.sSpeedOpen != z2) {
                                TBSpeed.putBoolean(TBSpeed.SP_SPEED_OPEN_KEY, z2);
                                Log.e(TBSpeed.TAG, "orange update, set speedOpen=" + z2);
                            }
                            if (configs == null) {
                                str3 = "";
                            } else {
                                str3 = configs.get(TBSpeed.ENABLE_SPEED_GRAY);
                            }
                            boolean zBooleanValue = TextUtils.isEmpty(str3) ? false : Boolean.valueOf(str3).booleanValue();
                            if (TBSpeed.sSpeedGray != zBooleanValue) {
                                TBSpeed.putBoolean(TBSpeed.SP_SPEED_GRAY_KEY, zBooleanValue);
                                Log.e(TBSpeed.TAG, "orange update, set speedGray=" + zBooleanValue);
                            }
                            if (configs != null) {
                                str4 = configs.get(TBSpeed.SPEED_OPEN_BLACKLIST);
                            }
                            if (TextUtils.equals(str4, TBSpeed.sBlackListString)) {
                                return;
                            }
                            TBSpeed.putString(TBSpeed.SP_SPEED_OPEN_BLACKLIST_KEY, str4);
                            Log.e(TBSpeed.TAG, "orange update, set blackListSP=" + str4);
                        }
                    };
                    boolean z = true;
                    OrangeConfig.getInstance().registerListener(new String[]{"taobao_speed"}, sOrangeListener, true);
                    try {
                        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("taobao_speed");
                        String str = configs == null ? "" : configs.get(ENABLE_SPEED_SWITCH);
                        if (!TextUtils.isEmpty(str)) {
                            z = Boolean.parseBoolean(str);
                        }
                        sSpeedSwitchEnable = z;
                    } catch (Throwable th) {
                        Log.e(TAG, "get orange config failed", th);
                    }
                }
            } catch (Throwable th2) {
                Log.e(TAG, "register orange listener failed", th2);
            }
        }
    }

    @SuppressLint({"ApplySharedPref"})
    private static boolean getBoolean(String str, boolean z) {
        Context context = sGlobalContextRef.get();
        if (context == null) {
            return z;
        }
        try {
            if (isMainProcess(context)) {
                boolean z2 = context.getSharedPreferences("taobao_speed", 0).getBoolean(str, z);
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(SP_FILE_NAME_OTHER_PROCESS, 0).edit();
                editorEdit.putBoolean(str, z2);
                editorEdit.commit();
                return z2;
            }
            return context.getSharedPreferences(SP_FILE_NAME_OTHER_PROCESS, 0).getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ApplySharedPref"})
    public static void putBoolean(String str, boolean z) {
        Context context = sGlobalContextRef.get();
        if (context == null || !isMainProcess(context)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("taobao_speed", 0).edit();
            editorEdit.putBoolean(str, z);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"ApplySharedPref"})
    private static String getString(String str, String str2) {
        Context context = sGlobalContextRef.get();
        if (context == null) {
            return str2;
        }
        try {
            if (isMainProcess(context)) {
                String string = context.getSharedPreferences("taobao_speed", 0).getString(str, str2);
                SharedPreferences.Editor editorEdit = context.getSharedPreferences(SP_FILE_NAME_OTHER_PROCESS, 0).edit();
                editorEdit.putString(str, string);
                editorEdit.commit();
                return string;
            }
            return context.getSharedPreferences(SP_FILE_NAME_OTHER_PROCESS, 0).getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ApplySharedPref"})
    public static void putString(String str, String str2) {
        Context context = sGlobalContextRef.get();
        if (context == null || !isMainProcess(context)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("taobao_speed", 0).edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }

    private static String getUTABModuleName(Context context) {
        return String.format("%s%s", UT_AB_CONST_MODULE_PREFIX, getVersionName(context).replace('.', '_'));
    }

    private static String getVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "get version name failed:", e);
            return C12938bo.f54297e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
    
        com.taobao.android.speed.TBSpeed.sProcessName = r2.processName;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean isMainProcess(Context context) {
        if (TextUtils.isEmpty(sProcessName)) {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                try {
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                    if (runningAppProcesses != null) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            if (next.pid == iMyPid) {
                                break;
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return TextUtils.isEmpty(sProcessName) || TextUtils.equals(context.getPackageName(), sProcessName);
    }
}
