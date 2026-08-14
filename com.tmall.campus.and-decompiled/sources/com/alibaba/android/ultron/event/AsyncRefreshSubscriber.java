package com.alibaba.android.ultron.event;

import android.text.TextUtils;
import com.alibaba.android.ultron.event.base.CustomLoadRenderParser;
import com.alibaba.android.ultron.event.base.CustomSubscriberParser;
import com.alibaba.android.ultron.event.base.UltronEvent;
import com.alibaba.android.ultron.event.model.CustomSubscriberParserModel;
import com.alibaba.android.ultron.vfw.instance.IUltronInstance;
import com.alibaba.android.ultron.vfw.instance.UltronInstance;
import com.alibaba.android.ultron.vfw.util.StringListUtils;
import com.alibaba.android.ultron.vfw.viewholder.RecyclerViewHolder;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncRefreshSubscriber extends UltronBaseSubscriber {
    public Map<String, RequestInfo> requestInfos = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    @Override // com.alibaba.android.ultron.event.UltronBaseSubscriber
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onHandleEvent(UltronEvent ultronEvent) {
        byte b;
        int i;
        JSONObject fields = getIDMEvent().getFields();
        if (fields == null) {
            UnifyLog.m78505e("AsyncRefreshSubscriber", "error: eventFields is null");
            return;
        }
        final JSONArray jSONArray = fields.getJSONArray("targetComponents");
        final String string = fields.getString("parseKey");
        String string2 = fields.getString("repeatRequest");
        if (TextUtils.isEmpty(string2)) {
            string2 = "none";
        }
        RequestInfo requestInfo = this.requestInfos.get(this.mComponent.getKey());
        if (requestInfo == null) {
            requestInfo = new RequestInfo();
            this.requestInfos.put(this.mComponent.getKey(), requestInfo);
        }
        final RequestInfo requestInfo2 = requestInfo;
        int iHashCode = string2.hashCode();
        if (iHashCode != -1414557169) {
            if (iHashCode != -1281977283) {
                b = (iHashCode == 3387192 && string2.equals("none")) ? (byte) 0 : (byte) -1;
            } else if (string2.equals("failed")) {
                b = 1;
            }
        } else if (string2.equals("always")) {
            b = 2;
        }
        if (b != 0) {
            if (b == 1 && ((i = requestInfo2.lastRequestStatus) == 1 || i == 2)) {
                return;
            }
        } else if (requestInfo2.requestCount >= 1) {
            return;
        }
        JSONObject jSONObject = fields.getJSONObject("mtopConfig");
        if (jSONObject == null) {
            UnifyLog.m78505e("AsyncRefreshSubscriber", "error: mtopConfig is null");
            return;
        }
        String string3 = jSONObject.getString("apiMethod");
        String string4 = jSONObject.getString("apiVersion");
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        boolean zBooleanValue = jSONObject.getBoolean("isNeedWua").booleanValue();
        boolean zBooleanValue2 = jSONObject.getBoolean("usePost").booleanValue();
        if (TextUtils.isEmpty(string3) || TextUtils.isEmpty(string4)) {
            UnifyLog.m78505e("AsyncRefreshSubscriber", "error: apiMethod or apiVersion is null");
            return;
        }
        MtopRequest mtopRequest = new MtopRequest();
        mtopRequest.setApiName(string3);
        mtopRequest.setVersion(string4);
        if (jSONObject2 != null) {
            mtopRequest.setData(jSONObject2.toJSONString());
        }
        MtopBusiness mtopBusinessBuild = MtopBusiness.build(mtopRequest);
        mtopBusinessBuild.reqMethod(zBooleanValue2 ? MethodEnum.POST : MethodEnum.GET);
        if (zBooleanValue) {
            mtopBusinessBuild.useWua();
        }
        final String string5 = fields.getString("loadRenderKey");
        final RecyclerViewHolder recyclerViewHolder = (RecyclerViewHolder) getExtraData("triggerViewHolder");
        mtopBusinessBuild.addListener((MtopListener) new IRemoteBaseListener() { // from class: com.alibaba.android.ultron.event.AsyncRefreshSubscriber.1
            @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
            public void onSystemError(int i2, MtopResponse mtopResponse, Object obj) {
                UnifyLog.m78505e("AsyncRefreshSubscriber", "AsyncRefresh onSystemError: " + mtopResponse.getRetMsg());
                AsyncRefreshSubscriber.this.processLoadRenderNotify(string5, CustomLoadRenderParser.LoadState.SATAE_FAILED, recyclerViewHolder, mtopResponse);
                AsyncRefreshSubscriber.this.processDataFillAndRefresh(mtopResponse, jSONArray, string, true);
                requestInfo2.lastRequestStatus = -1;
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i2, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                UnifyLog.m78505e("AsyncRefreshSubscriber", "AsyncRefresh onSuccess: " + mtopResponse.getRetMsg());
                AsyncRefreshSubscriber.this.processLoadRenderNotify(string5, CustomLoadRenderParser.LoadState.STATE_SUCCESS, recyclerViewHolder, mtopResponse);
                AsyncRefreshSubscriber.this.processDataFillAndRefresh(mtopResponse, jSONArray, string, false);
                requestInfo2.lastRequestStatus = 2;
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i2, MtopResponse mtopResponse, Object obj) {
                UnifyLog.m78505e("AsyncRefreshSubscriber", "AsyncRefresh onError: " + mtopResponse.getRetMsg());
                AsyncRefreshSubscriber.this.processLoadRenderNotify(string5, CustomLoadRenderParser.LoadState.SATAE_FAILED, recyclerViewHolder, mtopResponse);
                AsyncRefreshSubscriber.this.processDataFillAndRefresh(mtopResponse, jSONArray, string, true);
                requestInfo2.lastRequestStatus = -1;
            }
        });
        UnifyLog.m78505e("AsyncRefreshSubscriber", "start request: " + string3);
        mtopBusinessBuild.startRequest();
        requestInfo2.requestCount = requestInfo2.requestCount + 1;
        requestInfo2.lastRequestStatus = 1;
        processLoadRenderNotify(string5, CustomLoadRenderParser.LoadState.STATE_LOADING, recyclerViewHolder, null);
    }

    public final void processLoadRenderNotify(String str, CustomLoadRenderParser.LoadState loadState, RecyclerViewHolder recyclerViewHolder, Object obj) {
        CustomLoadRenderParser customLoadRenderParser = str != null ? ((UltronInstance) this.mInstance).getCustomLoadRenderParser(str) : null;
        if (customLoadRenderParser == null) {
            return;
        }
        customLoadRenderParser.onCustomLoadRender(loadState, recyclerViewHolder.getRootView(), this.mComponent, this.mInstance);
    }

    public final void processDataFillAndRefresh(MtopResponse mtopResponse, JSONArray jSONArray, String str, boolean z) {
        IUltronInstance iUltronInstance = this.mInstance;
        if (iUltronInstance instanceof UltronInstance) {
            CustomSubscriberParser customSubscriberParser = str != null ? ((UltronInstance) iUltronInstance).getCustomSubscriberParser(str) : null;
            if (customSubscriberParser == null) {
                customSubscriberParser = new DefaultCustomSubscriberParser();
            }
            CustomSubscriberParserModel customSubscriberParserModel = new CustomSubscriberParserModel(this.mInstance);
            customSubscriberParserModel.addCustomValue("triggerComponent", this.mComponent);
            customSubscriberParserModel.addCustomValue("mtopResponse", mtopResponse);
            customSubscriberParserModel.addCustomValue("isError", Boolean.valueOf(z));
            customSubscriberParserModel.addCustomValue("targetComponents", jSONArray);
            customSubscriberParser.onCustomParser(customSubscriberParserModel);
            List<IDMComponent> arrayList = (List) customSubscriberParserModel.getCustomValue("needRefreshComponents");
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                arrayList.add(this.mComponent);
            }
            ArrayList arrayList2 = new ArrayList();
            for (IDMComponent iDMComponent : arrayList) {
                if (iDMComponent != null) {
                    arrayList2.add(iDMComponent.getKey());
                }
            }
            UnifyLog.m78505e("AsyncRefreshSubscriber", "CustomSubscriberParser finish,refresh: " + StringListUtils.toString(arrayList2, SymbolExpUtil.SYMBOL_COMMA));
            this.mInstance.refreshComponents(arrayList);
        }
    }

    public class DefaultCustomSubscriberParser implements CustomSubscriberParser {
        public DefaultCustomSubscriberParser() {
        }

        @Override // com.alibaba.android.ultron.event.base.CustomSubscriberParser
        public void onCustomParser(CustomSubscriberParserModel customSubscriberParserModel) {
            JSONObject object;
            IDMComponent componentByName;
            if (customSubscriberParserModel == null) {
                return;
            }
            IUltronInstance ultronInstance = customSubscriberParserModel.getUltronInstance();
            IDMComponent iDMComponent = (IDMComponent) customSubscriberParserModel.getCustomValue("triggerComponent");
            MtopResponse mtopResponse = (MtopResponse) customSubscriberParserModel.getCustomValue("mtopResponse");
            ((Boolean) customSubscriberParserModel.getCustomValue("isError")).booleanValue();
            JSONArray jSONArray = (JSONArray) customSubscriberParserModel.getCustomValue("targetComponents");
            if (ultronInstance == null || mtopResponse == null) {
                return;
            }
            try {
                object = JSON.parseObject(mtopResponse.getDataJsonObject().toString());
            } catch (Exception unused) {
                object = null;
            }
            if (object == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (jSONArray == null) {
                arrayList.add(iDMComponent);
                customSubscriberParserModel.addCustomValue("needRefreshComponents", arrayList);
                fillDataToComponent(iDMComponent, object);
                return;
            }
            for (Object obj : jSONArray) {
                if ((obj instanceof String) && (componentByName = ultronInstance.getDataContext().getComponentByName((String) obj)) != null) {
                    fillDataToComponent(componentByName, object);
                    arrayList.add(componentByName);
                }
            }
            customSubscriberParserModel.addCustomValue("needRefreshComponents", arrayList);
        }

        public final void fillDataToComponent(IDMComponent iDMComponent, JSONObject jSONObject) {
            iDMComponent.getFields().putAll(jSONObject);
        }
    }

    public static class RequestInfo {
        public int lastRequestStatus;
        public int requestCount;

        public RequestInfo() {
            this.requestCount = 0;
            this.lastRequestStatus = 0;
        }
    }
}
