package com.taobao.android.dinamicx;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.widget.IDXAbTestInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXABButterManager {
    private static final String DX_TEMPLATE_WHITE_LIST = "TemplateWhiteList";
    static IDXAbTestInterface idxAbTestInterface;
    static boolean openButter;
    private static Map<String, List<String>> whiteListMap = new ConcurrentHashMap(5);

    public static void init() {
        try {
            String templateWhiteList = DXABGlobalManager.getTemplateWhiteList();
            if (TextUtils.isEmpty(templateWhiteList)) {
                return;
            }
            JSONObject object = JSON.parseObject(templateWhiteList);
            for (String str : object.keySet()) {
                JSONArray jSONArray = object.getJSONArray(str);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.size(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                whiteListMap.put(str, arrayList);
            }
            openButter = true;
            Log.e("DinamicX", "本地开关上传成功" + templateWhiteList);
        } catch (Throwable th) {
            DXLog.m78477e("DinamicX", "ab 获取获取异常" + DXExceptionUtil.getStackTrace(th));
        }
    }

    public static boolean isEnableButter(String str) {
        IDXAbTestInterface iDXAbTestInterface;
        Map<String, Object> clientABInfo;
        if (openButter) {
            return whiteListMap.containsKey(str);
        }
        if (!DXScreenConfig.isPhone() || TextUtils.isEmpty(str) || (iDXAbTestInterface = idxAbTestInterface) == null || (clientABInfo = iDXAbTestInterface.getClientABInfo("DXPerform", str)) == null) {
            return false;
        }
        Object obj = clientABInfo.get(str + DX_TEMPLATE_WHITE_LIST);
        if (obj == null) {
            return false;
        }
        if (TextUtils.isEmpty(obj.toString())) {
            return true;
        }
        whiteListMap.put(str, new ArrayList(Arrays.asList(obj.toString().trim().split(SymbolExpUtil.SYMBOL_COMMA))));
        return true;
    }

    public static boolean isTemplateEnableButter(String str, String str2) {
        List<String> list = whiteListMap.get(str);
        if (list == null) {
            return false;
        }
        if ("informationFlow".equals(str) || "guess".equals(str)) {
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str2.endsWith(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return list.contains(str2);
    }

    public static void putWhiteList(String str, String str2) {
        if (openButter) {
            return;
        }
        whiteListMap.put(str, new ArrayList(Arrays.asList(str2.trim().split(SymbolExpUtil.SYMBOL_COMMA))));
    }

    public static void removeWhiteListTemplate(String str, String str2) {
        List<String> list = whiteListMap.get(str);
        if (list == null) {
            return;
        }
        if ("informationFlow".equals(str) || "guess".equals(str)) {
            for (String str3 : list) {
                if (str2.endsWith(str3)) {
                    list.remove(str3);
                    return;
                }
            }
            return;
        }
        list.remove(str2);
    }
}
