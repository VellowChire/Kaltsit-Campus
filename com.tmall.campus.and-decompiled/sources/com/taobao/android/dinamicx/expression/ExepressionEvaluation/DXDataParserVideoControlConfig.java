package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.videoc.DXVideoControlConfig;
import com.taobao.android.dinamicx.videoc.adapter.ViewExposeData;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserVideoControlConfig extends DXAbsDinamicDataParser {
    public static final String AUTO_CLEAR_VIDEO = "autoClearVideo";
    public static final String AUTO_HANDLE_APPLICATION_EVENT = "autoHandleApplicationEvent";
    public static final long DX_PARSER_VIDEOCONTROLCONFIG = -7801350391660369312L;
    public static final String LOOP_PLAY = "isLoop";
    public static final String MAX_PLATING_VIDEO = "maxParallelCount";
    public static final String ORDER = "order";
    public static final String PLAY_DELAY = "timeFactor";
    public static final String REFRESH_VIDEO_PLAY_CONTROL = "refreshVideoPlayControl";
    public static final String VIEW_AREA_PERCENT = "spaceFactor";
    public static final String WIDGET_CLASS = "widgetClass";

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length == 0 || objArr.length != 1) {
            return null;
        }
        Object obj = objArr[0];
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (!jSONObject.containsKey(WIDGET_CLASS)) {
            return null;
        }
        DXVideoControlConfig<ViewExposeData> dXVideoControlConfigDefaultConfig = DXVideoControlConfig.defaultConfig();
        if (jSONObject.containsKey(VIEW_AREA_PERCENT)) {
            dXVideoControlConfigDefaultConfig.configViewAreaPercent(jSONObject.getFloatValue(VIEW_AREA_PERCENT));
        }
        if (jSONObject.containsKey(MAX_PLATING_VIDEO)) {
            dXVideoControlConfigDefaultConfig.configMaxPlayingVideo(jSONObject.getIntValue(MAX_PLATING_VIDEO));
        }
        if (jSONObject.containsKey(PLAY_DELAY)) {
            dXVideoControlConfigDefaultConfig.configPlayDelay(jSONObject.getLongValue(PLAY_DELAY));
        }
        if (jSONObject.containsKey(REFRESH_VIDEO_PLAY_CONTROL)) {
            dXVideoControlConfigDefaultConfig.configRefreshVideoControl(jSONObject.getBooleanValue(REFRESH_VIDEO_PLAY_CONTROL));
        }
        if (jSONObject.containsKey(LOOP_PLAY)) {
            dXVideoControlConfigDefaultConfig.configLoopPlay(jSONObject.getBooleanValue(LOOP_PLAY));
        }
        if (jSONObject.containsKey(ORDER)) {
            dXVideoControlConfigDefaultConfig.configPlayControlOrder(jSONObject.getIntValue(ORDER));
        }
        if (jSONObject.containsKey(AUTO_CLEAR_VIDEO)) {
            dXVideoControlConfigDefaultConfig.configEnableAutoClearVideo(jSONObject.getBooleanValue(AUTO_CLEAR_VIDEO));
        }
        if (jSONObject.containsKey(AUTO_HANDLE_APPLICATION_EVENT)) {
            dXVideoControlConfigDefaultConfig.configAutoHandleApplicationEvent(jSONObject.getBooleanValue(AUTO_HANDLE_APPLICATION_EVENT));
        }
        dXVideoControlConfigDefaultConfig.configScrollIdleExpose(true);
        try {
            Object obj2 = jSONObject.get(WIDGET_CLASS);
            JSONArray jSONArray = new JSONArray();
            if (obj2 instanceof String) {
                jSONArray.add(obj2);
            }
            if (obj2 instanceof JSONArray) {
                jSONArray.addAll((JSONArray) obj2);
            }
            for (int i = 0; i < jSONArray.size(); i++) {
                Class<?> cls = Class.forName(jSONArray.getString(i));
                if (DXWidgetNode.class.isAssignableFrom(cls)) {
                    dXVideoControlConfigDefaultConfig.configTypes(cls);
                }
            }
            return dXVideoControlConfigDefaultConfig;
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            return null;
        }
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "videoControlConfig";
    }
}
