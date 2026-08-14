package android.taobao.windvane.extra.config;

import android.content.Context;
import android.taobao.windvane.WVPerformanceManager;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.file.FileAccesser;
import android.taobao.windvane.file.FileManager;
import android.taobao.windvane.file.NotEnoughSpace;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TBConfigManager {
    public static TBConfigManager instance;
    public String useOrange = "true";
    public OrangeConfigListenerV1 mConfigListenerV1 = null;
    public String configPath = null;

    public static TBConfigManager getInstance() {
        if (instance == null) {
            synchronized (TBConfigManager.class) {
                try {
                    if (instance == null) {
                        instance = new TBConfigManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void initEarly(Context context) {
        this.configPath = FileManager.createFolder(context, "windvane").getPath() + File.separator + "orange";
        File file = new File(this.configPath);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        getLocalConfig();
        OrangeConfig.getInstance().registerListener(new String[]{"WindVane"}, new OrangeConfigListenerV1() { // from class: android.taobao.windvane.extra.config.TBConfigManager.1
            @Override // com.taobao.orange.OrangeConfigListenerV1
            public void onConfigUpdate(String str, boolean z) {
                if (str.equalsIgnoreCase("WindVane")) {
                    WVJsBridge.enableGetParamByJs = OrangeConfig.getInstance().getConfig("WindVane", "enableGetParamByJs", "0").equals("1");
                    String config = OrangeConfig.getInstance().getConfig("WindVane", "useOrange", "true");
                    String config2 = OrangeConfig.getInstance().getConfig("WindVane", "closeUCByRom", "0");
                    TBConfigManager.this.setWVConfig();
                    try {
                        FileAccesser.write(TBConfigManager.this.configPath, ByteBuffer.wrap((GlobalConfig.getInstance().getAppVersion() + SymbolExpUtil.SYMBOL_COMMA + config + SymbolExpUtil.SYMBOL_COMMA + config2).getBytes(SymbolExpUtil.CHARSET_UTF8)));
                    } catch (NotEnoughSpace e2) {
                        e2.printStackTrace();
                    } catch (UnsupportedEncodingException e3) {
                        e3.printStackTrace();
                    }
                }
            }
        });
    }

    public final void setWVConfig() {
        WVPerformanceManager.getInstance().getConfig().setOnlyBkpg(TextUtils.equals("true", OrangeConfig.getInstance().getConfig("WindVane", "onlyBkpg", "true")));
        WVPerformanceManager.getInstance().getConfig().setCloseUCHA(TextUtils.equals("true", OrangeConfig.getInstance().getConfig("WindVane", "closeUCHA", "false")));
        WVPerformanceManager.getInstance().getConfig().setJsErrorRatio(OrangeConfig.getInstance().getConfig("WindVane", "JSErrorRatio", "1.00"));
        WVPerformanceManager.getInstance().getConfig().setOpenFSP(TextUtils.equals(OrangeConfig.getInstance().getConfig("WindVane", "isOpenAIT", "true"), "true"));
        WVPerformanceManager.getInstance().getConfig().setOpenH5PP(TextUtils.equals(OrangeConfig.getInstance().getConfig("WindVane", "isOpenH5PP", "true"), "true"));
        WVPerformanceManager.getInstance().getConfig().setOpenUserPP(TextUtils.equals(OrangeConfig.getInstance().getConfig("WindVane", "isOpenUserPP", "true"), "true"));
        WVPerformanceManager.getInstance().getConfig().setfSPFilterAnimation(OrangeConfig.getInstance().getConfig("WindVane", "fSPFilterAnimation", "true"));
        WVPerformanceManager.getInstance().getConfig().setOpenH5_2(TextUtils.equals(OrangeConfig.getInstance().getConfig("WindVane", "isOpenH5_2", "true"), "true"));
        GlobalConfig.newFireEvent = TextUtils.equals(OrangeConfig.getInstance().getConfig("WindVane", "newFireEvent", "true"), "true");
        WVPerformanceManager.getInstance().getConfig().setFilterIllegalUrl(TextUtils.equals(OrangeConfig.getInstance().getConfig("WindVane", "filterIllegalUrl", "true"), "true"));
        TaoLog.m22i("WVConfig", "Performance.Config = [" + WVPerformanceManager.getInstance().getConfig().toString() + "]");
    }

    public final void getLocalConfig() {
        String str;
        try {
            byte[] bArr = FileAccesser.read(this.configPath);
            if (bArr == null) {
                return;
            } else {
                str = new String(bArr, SymbolExpUtil.CHARSET_UTF8);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TaoLog.m22i("WVConfig", "get windvane local config=[" + str + "]");
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit.length == 3) {
            if (TextUtils.isEmpty(strArrSplit[0]) || !TextUtils.equals(GlobalConfig.getInstance().getAppVersion(), strArrSplit[0])) {
                TaoLog.m22i("WVConfig", "skip local config for dispatching appVersion. require=[" + GlobalConfig.getInstance().getAppVersion() + "], real=[" + strArrSplit[0] + "]");
                return;
            }
            if (!TextUtils.isEmpty(strArrSplit[1])) {
                this.useOrange = strArrSplit[1];
            }
            if (TextUtils.isEmpty(strArrSplit[2])) {
                return;
            }
            try {
                GlobalConfig.closeUCByRom = Integer.valueOf(strArrSplit[2]).intValue();
            } catch (Throwable unused) {
            }
        }
    }

    public void initConfig() {
        TaoLog.m22i("WVConfig", "use orange config");
        OrangeConfig.getInstance().registerListener(new String[]{"windvane_common", "windvane_domain", "WindVane_URL_config", "cookie_black_list", "windvane_uc_core"}, new OrangeConfigListenerV1() { // from class: android.taobao.windvane.extra.config.TBConfigManager.2
            @Override // com.taobao.orange.OrangeConfigListenerV1
            public void onConfigUpdate(String str, boolean z) {
                Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
                if (configs == null || configs.size() == 0) {
                    WVConfigManager.getInstance().updateConfigByKey(str, "");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    for (Map.Entry<String, String> entry : configs.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    jSONObject.put("appVersion", GlobalConfig.getInstance().getAppVersion());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                WVConfigManager.getInstance().updateConfigByKey(str, jSONObject.toString());
                TaoLog.m22i("WVConfig", "receive name=[" + str + "]");
            }
        });
    }
}
