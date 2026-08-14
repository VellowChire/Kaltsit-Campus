package com.alibaba.android.ultron.vfw.util;

import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.android.umbrella.export.UmbrellaServiceFetcher;
import com.alibaba.android.umbrella.link.UMLinkLogInterface;
import com.alibaba.android.umbrella.link.export.UMUserData;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.utils.UMLLUtils;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UMLLUtil {
    public static final UMLinkLogInterface sUmbrella = UmbrellaServiceFetcher.getUmbrella();

    public static void logInfoUltronPageRefresh(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        try {
            sUmbrella.logInfo(str, str2, "ultron_pageRefresh", null, UMLLUtils.CONTAINER_DIM_MAP, null);
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logInfoUltronPageRefresh", th.getMessage());
        }
    }

    public static void logInfoUltronPostEvent(UltronEvent ultronEvent) {
        if (ultronEvent == null) {
            return;
        }
        try {
            HashMap map = new HashMap(2);
            map.put("eventId", ultronEvent.getEventType());
            map.put("params", ultronEvent.getEventParams());
            sUmbrella.logInfo(ultronEvent.getUltronInstance().getBizName(), "", "ultron_postEvent", null, UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMap(map));
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logInfoUltronPostEvent", th.getMessage());
        }
    }

    public static void logInfoUltronTemplateDownload(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        try {
            sUmbrella.logInfo(str, str2, "ultron_templateDownload", null, UMLLUtils.CONTAINER_DIM_MAP, null);
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logInfoUltronTemplateDownload", th.getMessage());
        }
    }

    public static void logInfoUltronTemplateRender(String str, String str2, DXTemplateItem dXTemplateItem) {
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        try {
            HashMap map = new HashMap(3);
            if (dXTemplateItem != null) {
                map.put("name", dXTemplateItem.name);
                map.put("version", Long.valueOf(dXTemplateItem.version));
                map.put("url", dXTemplateItem.templateUrl);
            }
            sUmbrella.logInfo(str, str3, "ultron_templateRender", null, UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMap(map));
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logInfoUltronTemplateRender", th.getMessage());
        }
    }

    public static void logUIEventAliUmbrellaUIEventTouch(String str, String str2, Object obj) {
        if (str2 == null) {
            str2 = "";
        }
        try {
            sUmbrella.logUIAction(str, str2, null, 0, "", "", "", UMLLUtils.CONTAINER_TAG_MAP, UMUserData.fromArg("data", obj));
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logUIEventAliUmbrellaUIEventTouch", th.getMessage());
        }
    }

    public static void logErrorUltronTemplateDownload(String str, String str2, List<DynamicTemplate> list) {
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        try {
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                for (DynamicTemplate dynamicTemplate : list) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", dynamicTemplate.name);
                    jSONObject.put("version", dynamicTemplate.version);
                    jSONObject.put("url", dynamicTemplate.url);
                    jSONArray.put(jSONObject);
                }
            }
            sUmbrella.logError(str, str3, "ultron_templateDownload", null, "F_ULTRON_DX_10001", "模板下载失败", UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMsg(jSONArray.toString()));
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logErrorUltronTemplateDownload", th.getMessage());
        }
    }

    public static void logErrorUltronTemplateRender(String str, String str2, DXTemplateItem dXTemplateItem) {
        String str3 = str2 == null ? "" : str2;
        try {
            HashMap map = new HashMap(3);
            HashMap map2 = new HashMap(3);
            if (dXTemplateItem != null) {
                map.put("name", dXTemplateItem.name);
                map.put("version", Long.valueOf(dXTemplateItem.version));
                map.put("url", dXTemplateItem.templateUrl);
                map2.put("name", dXTemplateItem.name);
                map2.put("version", String.valueOf(dXTemplateItem.version));
                map2.put("url", dXTemplateItem.templateUrl);
            }
            UMLinkLogInterface uMLinkLogInterface = sUmbrella;
            uMLinkLogInterface.logError(str, str3, "ultron_templateRender", null, "F_ULTRON_DX_10002", "模板渲染失败", UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMap(map));
            uMLinkLogInterface.commitFailure("ultron_templateRender", dXTemplateItem != null ? dXTemplateItem.name : "", "2.0", str, str3, map2, "F_ULTRON_DX_10002", "模板渲染失败");
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logErrorUltronTemplateRender", th.getMessage());
        }
    }

    public static void logErrorUltronTemplateBindData(String str, String str2, DXTemplateItem dXTemplateItem) {
        String str3 = str2 == null ? "" : str2;
        try {
            HashMap map = new HashMap(3);
            HashMap map2 = new HashMap(3);
            if (dXTemplateItem != null) {
                map.put("name", dXTemplateItem.name);
                map.put("version", Long.valueOf(dXTemplateItem.version));
                map.put("url", dXTemplateItem.templateUrl);
                map2.put("name", dXTemplateItem.name);
                map2.put("version", String.valueOf(dXTemplateItem.version));
                map2.put("url", dXTemplateItem.templateUrl);
            }
            UMLinkLogInterface uMLinkLogInterface = sUmbrella;
            uMLinkLogInterface.logError(str, str3, "ultron_templateBindData", null, "F_ULTRON_DX_10003", "模板bindData失败", UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMap(map));
            uMLinkLogInterface.commitFailure("ultron_templateBindData", dXTemplateItem != null ? dXTemplateItem.name : "", "2.0", str, str3, map2, "F_ULTRON_DX_10003", "模板bindData失败");
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logErrorUltronTemplateBindData", th.getMessage());
        }
    }

    public static void logErrorUltronTemplateDowngrade(String str, String str2, DXTemplateItem dXTemplateItem) {
        String str3 = str2 == null ? "" : str2;
        try {
            HashMap map = new HashMap(3);
            HashMap map2 = new HashMap(3);
            if (dXTemplateItem != null) {
                map.put("name", dXTemplateItem.name);
                map.put("version", Long.valueOf(dXTemplateItem.version));
                map.put("url", dXTemplateItem.templateUrl);
                map2.put("name", dXTemplateItem.name);
                map2.put("version", String.valueOf(dXTemplateItem.version));
                map2.put("url", dXTemplateItem.templateUrl);
            }
            UMLinkLogInterface uMLinkLogInterface = sUmbrella;
            uMLinkLogInterface.logError(str, str3, "ultron_templateDowngrade", null, "F_ULTRON_DX_10004", "模板降级", UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMap(map));
            uMLinkLogInterface.commitFailure("ultron_templateDowngrade", dXTemplateItem != null ? dXTemplateItem.name : "", "2.0", str, str3, map2, "F_ULTRON_DX_10004", "模板降级");
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logErrorUltronTemplateDowngrade", th.getMessage());
        }
    }

    public static void logErrorUltronEvent(UltronEvent ultronEvent) {
        if (ultronEvent == null) {
            return;
        }
        try {
            HashMap map = new HashMap(2);
            map.put("eventId", ultronEvent.getEventType());
            map.put("params", ultronEvent.getEventParams());
            UMLinkLogInterface uMLinkLogInterface = sUmbrella;
            uMLinkLogInterface.logError(ultronEvent.getUltronInstance().getBizName(), "", "ultron_event", null, "F_ULTRON_EVENT_10001", "找不到事件处理器", UMLLUtils.CONTAINER_DIM_MAP, UMUserData.fromMap(map));
            HashMap map2 = new HashMap();
            map2.put("eventId", ultronEvent.getEventType());
            if (ultronEvent.getEventParams() != null) {
                map2.put("params", ultronEvent.getEventParams().toString());
            }
            uMLinkLogInterface.commitFailure("ultron_event", ultronEvent.getEventType(), "2.0", ultronEvent.getUltronInstance().getBizName(), "", map2, "F_ULTRON_EVENT_10001", "找不到事件处理器");
        } catch (Throwable th) {
            UnifyLog.m78505e("UMLLUtil", "logErrorUltronEvent", th.getMessage());
        }
    }
}
