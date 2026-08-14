package com.taobao.monitor.impl.data.image;

import com.p1574uc.webview.export.media.MessageID;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.ImageStageDispatcher;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.phenix.lifecycle.IPhenixLifeCycle;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixLifeCycleImpl implements IPhenixLifeCycle {
    public ImageStageDispatcher stageDispatcher = null;

    public PhenixLifeCycleImpl() {
        init();
    }

    public final void init() {
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("IMAGE_STAGE_DISPATCHER");
        if (dispatcher instanceof ImageStageDispatcher) {
            this.stageDispatcher = (ImageStageDispatcher) dispatcher;
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onRequest(String str, String str2, Map<String, Object> map) {
        if (!DispatcherManager.isEmpty(this.stageDispatcher)) {
            this.stageDispatcher.dispatchImageStage(0);
        }
        if (DynamicConstants.needImage) {
            HashMap map2 = new HashMap(map);
            map2.put("procedureName", "ImageLib");
            map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, "onRequest");
            map2.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, str);
            map2.put("requestUrl", str2);
            DataLoggerUtils.log("image", map2);
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onError(String str, String str2, Map<String, Object> map) {
        if (!DispatcherManager.isEmpty(this.stageDispatcher)) {
            this.stageDispatcher.dispatchImageStage(2);
        }
        if (DynamicConstants.needImage) {
            HashMap map2 = new HashMap(map);
            map2.put("procedureName", "ImageLib");
            map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, MessageID.onError);
            map2.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, str);
            map2.put("requestUrl", str2);
            DataLoggerUtils.log("image", map2);
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onFinished(String str, String str2, Map<String, Object> map) {
        if (!DispatcherManager.isEmpty(this.stageDispatcher)) {
            this.stageDispatcher.dispatchImageStage(1);
        }
        if (DynamicConstants.needImage) {
            HashMap map2 = new HashMap(map);
            map2.put("procedureName", "ImageLib");
            map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, "onFinished");
            map2.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, str);
            map2.put("requestUrl", str2);
            DataLoggerUtils.log("image", map2);
        }
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onEvent(String str, String str2, Map<String, Object> map) {
        if (DynamicConstants.needImage) {
            HashMap map2 = new HashMap(map);
            if (map != null) {
                map2.put("requestUrl", ParseUtil.getSafeString(map.get("requestUrl"), ""));
            }
            map2.put("procedureName", "ImageLib");
            map2.put(TLogEventConst.PARAM_UPLOAD_STAGE, str2);
            map2.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, str);
            DataLoggerUtils.log("image", map2);
        }
    }
}
