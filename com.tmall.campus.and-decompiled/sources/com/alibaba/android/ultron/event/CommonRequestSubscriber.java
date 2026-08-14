package com.alibaba.android.ultron.event;

import android.text.TextUtils;
import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.android.ultron.vfw.instance.IUltronInstance;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.HashMap;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class CommonRequestSubscriber extends UltronBaseSubscriber {
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    public void onHandleEvent(final UltronEvent ultronEvent) {
        JSONObject fields = getIDMEvent().getFields();
        if (fields == null) {
            UnifyLog.m78505e("CommonRequestSubscriber", "error: eventFields is null");
            return;
        }
        MtopRequest mtopRequest = new MtopRequest();
        JSONObject jSONObject = fields.getJSONObject("mtopConfig");
        final JSONObject jSONObject2 = fields.getJSONObject("next");
        if (jSONObject == null) {
            UnifyLog.m78505e("CommonRequestSubscriber", "error: mtopConfig is null");
            return;
        }
        String string = jSONObject.getString("apiMethod");
        String string2 = jSONObject.getString("apiVersion");
        JSONObject jSONObject3 = jSONObject.getJSONObject("data");
        boolean zEquals = "true".equals(jSONObject.getString("isNeedWua"));
        boolean zEquals2 = "true".equals(jSONObject.getString("usePost"));
        IUltronInstance ultronInstance = ultronEvent.getUltronInstance();
        String string3 = jSONObject.getString("requestType");
        HashMap map = new HashMap();
        if (TextUtils.equals(string3, AtomString.ATOM_async)) {
            map.put("params", getAsyncData(ultronInstance.getDataContext(), ultronEvent.getComponent()));
        } else if (TextUtils.equals(string3, ProtocolConst.KEY_SUBMIT)) {
            map.put("params", getSubmitData(ultronInstance.getDataContext()));
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.putAll(map);
        if (jSONObject3 != null) {
            jSONObject4.putAll(jSONObject3);
        }
        mtopRequest.setData(jSONObject4.toJSONString());
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            UnifyLog.m78505e("CommonRequestSubscriber", "error: apiMethod or apiVersion is null");
            return;
        }
        JSONObject jSONObject5 = fields.getJSONObject("loadingConfig");
        if (jSONObject5 != null) {
            ultronEvent.getUltronInstance().showLoading(jSONObject5.getString("message"));
        }
        mtopRequest.setApiName(string);
        mtopRequest.setVersion(string2);
        MtopBusiness mtopBusinessBuild = MtopBusiness.build(mtopRequest);
        mtopBusinessBuild.reqMethod(zEquals2 ? MethodEnum.POST : MethodEnum.GET);
        if (zEquals) {
            mtopBusinessBuild.useWua();
        }
        mtopBusinessBuild.addListener((MtopListener) new IRemoteBaseListener() { // from class: com.alibaba.android.ultron.event.CommonRequestSubscriber.1
            @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
            public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
                UnifyLog.m78505e("CommonRequestSubscriber", "AsyncRefresh onSystemError: " + mtopResponse.getRetMsg());
                ultronEvent.getUltronInstance().hideLoading();
                CommonRequestSubscriber.this.handleNextEvent(jSONObject2.getJSONArray("fail"));
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                UnifyLog.m78505e("CommonRequestSubscriber", "AsyncRefresh onSuccess: " + mtopResponse.getRetMsg());
                ultronEvent.getUltronInstance().hideLoading();
                JSONObject object = JSON.parseObject(new String(mtopResponse.getBytedata()));
                if (object == null) {
                    CommonRequestSubscriber.this.handleNextEvent(jSONObject2.getJSONArray("success"));
                } else {
                    CommonRequestSubscriber.this.handleNextEvent(jSONObject2.getJSONArray("success"), object.getJSONObject("data"));
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse, Object obj) {
                UnifyLog.m78505e("CommonRequestSubscriber", "AsyncRefresh onError: " + mtopResponse.getRetMsg());
                ultronEvent.getUltronInstance().hideLoading();
                CommonRequestSubscriber.this.handleNextEvent(jSONObject2.getJSONArray("fail"));
            }
        });
        UnifyLog.m78505e("CommonRequestSubscriber", "start request: " + string);
        mtopBusinessBuild.startRequest();
    }

    public final String getAsyncData(IDMContext iDMContext, IDMComponent iDMComponent) {
        if (iDMContext instanceof DMContext) {
            DMContext dMContext = (DMContext) iDMContext;
            return dMContext.getEngine().asyncRequestData(dMContext, iDMComponent);
        }
        return "";
    }

    public final String getSubmitData(IDMContext iDMContext) {
        if (iDMContext instanceof DMContext) {
            DMContext dMContext = (DMContext) iDMContext;
            return dMContext.getEngine().submitRequestData(dMContext);
        }
        return "";
    }
}
