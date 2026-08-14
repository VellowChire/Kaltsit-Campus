package com.taobao.android.dinamicx.template.loader;

import android.content.res.AssetManager;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXLanguageLoaderOpt implements Runnable {
    private final WeakReference<DXWidgetNode> mWeakReference;
    private final int JSON_LENGTH = 5;
    private final int END_LENGTH = 10;

    public DXLanguageLoaderOpt(DXWidgetNode dXWidgetNode) {
        this.mWeakReference = new WeakReference<>(dXWidgetNode);
    }

    public static void asyncLoadData(DXWidgetNode dXWidgetNode) {
        DXLanguageUtil.runForLanguage(new DXLanguageLoaderOpt(dXWidgetNode));
    }

    public static void syncLoadData(DXWidgetNode dXWidgetNode) {
        new DXLanguageLoaderOpt(dXWidgetNode).run();
    }

    @Override // java.lang.Runnable
    public void run() {
        DXTemplatePackageInfo dXTemplatePackageInfo;
        Map<String, String> map;
        DXLanguageLogUtil.loge(Thread.currentThread().getName() + " language loader");
        DXWidgetNode dXWidgetNode = this.mWeakReference.get();
        if (dXWidgetNode == null || dXWidgetNode.getDXRuntimeContext() == null) {
            return;
        }
        try {
            DXTemplateItem dxTemplateItem = dXWidgetNode.getDXRuntimeContext().getDxTemplateItem();
            if (dxTemplateItem != null && (dXTemplatePackageInfo = dxTemplateItem.packageInfo) != null && (map = dXTemplatePackageInfo.subFilePathDict) != null && !map.isEmpty()) {
                if (dxTemplateItem.isPreset && map.containsKey("language")) {
                    AssetManager assets = dXWidgetNode.getDXRuntimeContext().getContext().getAssets();
                    String str = map.get("language");
                    String[] list = assets.list(str);
                    if (list != null && list.length > 0) {
                        for (String str2 : list) {
                            map.put("language/" + str2, str + "/" + str2);
                        }
                    }
                }
                if (extractLanguageConfig(dXWidgetNode, map, "language/" + dxTemplateItem.name + "_" + dxTemplateItem.version + "_language_")) {
                    return;
                }
                extractLanguageConfig(dXWidgetNode, map, "language/language_");
            }
        } catch (Exception unused) {
            DXRemoteLog.remoteLoge("templateItem:" + dXWidgetNode.getDXRuntimeContext().getDxTemplateItem() + " 多语言文件读取失败～");
        }
    }

    private boolean extractLanguageConfig(DXWidgetNode dXWidgetNode, Map<String, String> map, String str) {
        if (DXConfigCenter.isDinamicOptLanguagePerfOpt()) {
            return extractLanguageConfigPerfOpt(dXWidgetNode, map, str);
        }
        if (DXConfigCenter.isDinamicLanguageBugfix()) {
            return extractLanguageConfigBugfix(dXWidgetNode, map, str);
        }
        if (DXConfigCenter.isDinamicLanguageOpt()) {
            return extractLanguageConfigSubStr(dXWidgetNode, map, str);
        }
        DXLanguageLogUtil.loge("DXLanguageLoaderOpt extractLanguageConfig ");
        boolean z = false;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key) && key.contains(str)) {
                JSONObject object = JSON.parseObject(new String(DXFileManager.getInstance().load(entry.getValue(), dXWidgetNode.getDXRuntimeContext())));
                String strReplace = new String(key.getBytes()).replace(str, "");
                if (!TextUtils.isEmpty(strReplace)) {
                    dXWidgetNode.addLanguageConfigSync(strReplace.replace(".json", ""), object);
                }
                z = true;
            }
        }
        return z;
    }

    private boolean extractLanguageConfigSubStr(DXWidgetNode dXWidgetNode, Map<String, String> map, String str) {
        DXLanguageLogUtil.loge("DXLanguageLoaderOpt extractLanguageConfigSubStr ");
        boolean z = false;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key) && key.indexOf(str) == 0) {
                JSONObject object = JSON.parseObject(new String(DXFileManager.getInstance().load(entry.getValue(), dXWidgetNode.getDXRuntimeContext())));
                String strSubstring = key.substring(str.length());
                if (!TextUtils.isEmpty(strSubstring) && strSubstring.length() > 5) {
                    dXWidgetNode.addLanguageConfigSync(strSubstring.substring(0, strSubstring.length() - 5), object);
                }
                z = true;
            }
        }
        return z;
    }

    private boolean extractLanguageConfigBugfix(DXWidgetNode dXWidgetNode, Map<String, String> map, String str) {
        DXLanguageLogUtil.loge("DXLanguageLoaderOpt extractLanguageConfigBugfix ");
        boolean z = false;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key) && key.indexOf(str) == 0) {
                JSONObject object = JSON.parseObject(new String(DXFileManager.getInstance().load(entry.getValue(), dXWidgetNode.getDXRuntimeContext())));
                int length = key.length();
                char[] cArr = new char[5];
                if (length > 10) {
                    key.getChars(length - 10, length - 5, cArr, 0);
                    dXWidgetNode.addLanguageConfigSync(new String(cArr), object);
                }
                z = true;
            }
        }
        return z;
    }

    private boolean extractLanguageConfigPerfOpt(DXWidgetNode dXWidgetNode, Map<String, String> map, String str) {
        if (map == null) {
            return false;
        }
        DXLanguageLogUtil.loge("DXLanguageLoaderOpt extractLanguageConfigPerfOpt ");
        String languageConfigStr = DXGlobalCenter.getIDXLanguageInterface().getLanguageConfigStr();
        String str2 = map.get(str + languageConfigStr + ".json");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        dXWidgetNode.addLanguageConfigSync(languageConfigStr, JSON.parseObject(new String(DXFileManager.getInstance().load(str2, dXWidgetNode.getDXRuntimeContext()))));
        return true;
    }
}
