package android.taobao.windvane.extra.storage;

import android.net.Uri;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.exp.GlobalExperimentManager;
import android.taobao.windvane.export.adapter.ISnapshotIsolation;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.util.DeviceUtils;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class FirstChunkStorage {
    public static final IStorage STORAGE = StorageFactory.createStorageInstance("WindVaneFirstChunkV2");
    public final String mStorageKey;
    public final String mUrl;

    public FirstChunkStorage(String str) {
        String string;
        this.mUrl = str;
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("fcc_match_query");
        if (!TextUtils.isEmpty(queryParameter)) {
            string = uri.buildUpon().clearQuery().appendQueryParameter(queryParameter, uri.getQueryParameter(queryParameter)).toString();
        } else {
            string = uri.buildUpon().clearQuery().toString();
        }
        if (WVCommonConfig.commonConfig.enableSnapshotIsolation) {
            ISnapshotIsolation iSnapshotIsolation = (ISnapshotIsolation) WVAdapterManager.getInstance().getAdapter(ISnapshotIsolation.class);
            if (iSnapshotIsolation != null) {
                string = iSnapshotIsolation.getIsolationKey() + "_" + string;
            }
            RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "snapshot storage key: " + string);
        }
        this.mStorageKey = string;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099 A[Catch: all -> 0x0010, Exception -> 0x009c, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0004, B:10:0x0013, B:12:0x001d, B:15:0x0029, B:17:0x0037, B:20:0x0043, B:22:0x0049, B:25:0x0050, B:27:0x0055, B:29:0x0063, B:34:0x006d, B:36:0x007b, B:40:0x0083, B:42:0x008d, B:44:0x0099, B:47:0x009e, B:48:0x00a3, B:51:0x00ab, B:52:0x00b0, B:54:0x00f4, B:55:0x010a, B:57:0x0119, B:56:0x0112), top: B:67:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean write(ResponseContext responseContext) {
        JSONObject jSONObject;
        JSONObject object;
        Object obj;
        boolean z = false;
        if (responseContext == null) {
            RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "responseContext = null");
            return false;
        }
        if (TextUtils.isEmpty(responseContext.getHtml())) {
            RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "responseContext.html is empty");
            return false;
        }
        if (responseContext.getHtml().length() != responseContext.getHtmlLength()) {
            RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "responseContext.html length is unexpected.");
            return false;
        }
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableFccNoStorageCache && responseContext.isNoStorageCache()) {
            z = true;
        }
        JSONObject jSONObject2 = null;
        if (!wVCommonConfigData.enableOptimizeChunkStorage) {
            String str = STORAGE.read(this.mStorageKey);
            if (TextUtils.isEmpty(str)) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = JSON.parseObject(str);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
        }
        if (z) {
            if (jSONObject == null) {
                try {
                    String str2 = STORAGE.read(this.mStorageKey);
                    if (TextUtils.isEmpty(str2)) {
                        object = jSONObject;
                        if (object != null) {
                            obj = object.get(responseContext.getRule());
                            if (obj instanceof JSONObject) {
                            }
                        }
                    } else {
                        try {
                            object = JSON.parseObject(str2);
                        } catch (Exception unused2) {
                            object = jSONObject;
                        }
                        if (object != null && object.containsKey(responseContext.getRule())) {
                            obj = object.get(responseContext.getRule());
                            if (obj instanceof JSONObject) {
                                jSONObject2 = (JSONObject) obj;
                            }
                        }
                    }
                } catch (Exception unused3) {
                }
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (responseContext.isEnable()) {
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("fcc-enable", (Object) Boolean.valueOf(responseContext.isEnable()));
            jSONObject2.put("fcc-url-query-rule", (Object) responseContext.getRule());
            jSONObject2.put("fcc-version", (Object) responseContext.getVersion());
            jSONObject2.put("fcc-url", (Object) responseContext.getUrl());
            jSONObject2.put("fcc-expire-time", (Object) Long.valueOf(responseContext.getExpiredTime()));
            jSONObject2.put("cache-priority", (Object) Integer.valueOf(responseContext.getPriority()));
            if (!z) {
                jSONObject2.put("html-byte-size", (Object) Integer.valueOf(responseContext.getHtmlLength()));
                jSONObject2.put("fcc-html", (Object) responseContext.getHtml());
            }
            jSONObject.put(responseContext.getRule(), (Object) jSONObject2);
        } else {
            jSONObject.remove(responseContext.getRule());
        }
        return STORAGE.write(this.mStorageKey, jSONObject.toJSONString());
    }

    public ResponseContext read(String str) {
        if ((str == null || !str.contains("disableFcc=true")) && !shouldDisableSnapshot()) {
            return readInternal(str);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0021 A[Catch: all -> 0x0019, TRY_ENTER, TryCatch #1 {, blocks: (B:3:0x0001, B:6:0x0014, B:14:0x0021, B:15:0x0029, B:17:0x002f, B:19:0x0037, B:21:0x0045, B:36:0x0081, B:38:0x00cb, B:24:0x004e, B:26:0x005a, B:28:0x0068), top: B:48:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ResponseContext readInternal(String str) {
        JSONObject object;
        JSONObject jSONObject;
        Uri uri = Uri.parse(str);
        String str2 = STORAGE.read(this.mStorageKey);
        if (!TextUtils.isEmpty(str2)) {
            try {
                object = JSON.parseObject(str2);
            } catch (Exception unused) {
                object = null;
            }
            if (object != null) {
                return null;
            }
            Iterator<Map.Entry<String, Object>> it = object.entrySet().iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    jSONObject = null;
                    break;
                }
                Map.Entry<String, Object> next = it.next();
                if (next != null) {
                    String key = next.getKey();
                    Object value = next.getValue();
                    if (value instanceof JSONObject) {
                        jSONObject = (JSONObject) value;
                        if (TextUtils.isEmpty(key)) {
                            break;
                        }
                        String string = jSONObject.getString("fcc-url");
                        if (!TextUtils.isEmpty(string)) {
                            Uri uri2 = Uri.parse(string);
                            for (String str3 : key.split(SymbolExpUtil.SYMBOL_COMMA)) {
                                if (!TextUtils.equals(uri.getQueryParameter(str3), uri2.getQueryParameter(str3))) {
                                    break;
                                }
                            }
                            break loop0;
                        }
                        continue;
                    } else {
                        continue;
                    }
                }
            }
            if (jSONObject == null) {
                return null;
            }
            ResponseContext responseContext = new ResponseContext();
            responseContext.setHtml(jSONObject.getString("fcc-html"));
            responseContext.setRule(jSONObject.getString("fcc-url-query-rule"));
            responseContext.setVersion(jSONObject.getString("fcc-version"));
            responseContext.setUrl(jSONObject.getString("fcc-url"));
            responseContext.setExpiredTime(jSONObject.getLongValue("fcc-expire-time"));
            responseContext.setEnable(jSONObject.getBooleanValue("fcc-enable"));
            responseContext.setPriority(jSONObject.getIntValue("cache-priority"));
            if (isValidResponseContext(responseContext)) {
                return responseContext;
            }
            RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRCache", "read invalid ssr response context.");
            return null;
        }
        object = null;
        if (object != null) {
        }
    }

    public synchronized void remove() {
        STORAGE.remove(this.mStorageKey);
    }

    public final boolean isValidResponseContext(ResponseContext responseContext) {
        if (responseContext == null || TextUtils.isEmpty(responseContext.getHtml()) || responseContext.getHtml().length() != responseContext.getHtmlLength()) {
            return false;
        }
        if (WVCommonConfig.commonConfig.enableFccCheckHtmlEmpty && responseContext.isHtmlEmpty()) {
            return false;
        }
        return responseContext.isEnable();
    }

    public boolean shouldDisableSnapshot() {
        int deviceScore;
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        String str = wVCommonConfigData.disableSnapshotWhiteList;
        if (TextUtils.isEmpty(str) || !inWhiteList(this.mUrl, str) || (deviceScore = DeviceUtils.getDeviceScore()) < 0 || GlobalConfig.context == null || !GlobalExperimentManager.isFeatureEnabled("wvEnableSkipSnapshot")) {
            return false;
        }
        if (deviceScore <= wVCommonConfigData.entryDeviceScoreThreshold) {
            return true;
        }
        return wVCommonConfigData.enableDisableSnapshotWhenFirstLoad && WVUCWebView.sWebViewFirstAttached;
    }

    public final boolean inWhiteList(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                for (String str3 : str2.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    if (str.contains(str3)) {
                        return true;
                    }
                }
            } catch (Exception e) {
                TaoLog.m20e("FirstChunkStorage", "url parse fail", e, new Object[0]);
            }
        }
        return false;
    }
}
