package com.taobao.android.ultron.datamodel.imp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.TimeProfileUtil;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.cache.CacheDataResult;
import com.taobao.android.ultron.datamodel.cache.UltronTemplateManager;
import com.taobao.android.ultron.utils.UMLLUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes6.dex */
public class ParseResponseHelper {
    private static final String TAG = "ParseResponseHelper";
    private volatile CacheDataResult cacheDataResult;
    private DMContext mDMContext;
    private AsyncTask<Void, Void, CacheDataResult> parseCacheAsyncTask;
    private boolean mIsSuccess = false;
    private Map<String, Object> mExtraData = new HashMap();

    public ParseResponseHelper(DMContext dMContext) {
        this.mDMContext = dMContext;
    }

    public void parseResponse(MtopResponse mtopResponse) {
        if (mtopResponse == null) {
            return;
        }
        parseResponse(mtopResponse.getBytedata());
    }

    public void parseResponse(JSONObject jSONObject) {
        UMLLUtils.logInfoUltronParse(this.mDMContext);
        if (this.cacheDataResult != null) {
            parseDataWithCache(jSONObject, this.cacheDataResult);
            UnifyLog.m78506i(TAG, "parseDataWithCache");
        } else {
            parseResponseWithoutCache(jSONObject);
            UnifyLog.m78506i(TAG, "parseResponseWithoutCache");
        }
    }

    public void parseResponseWithoutCache(JSONObject jSONObject) {
        TimeProfileUtil.start("ParseResponse", "start");
        DMContext dMContext = this.mDMContext;
        if (dMContext == null || jSONObject == null) {
            return;
        }
        DMEngine engine = dMContext.getEngine();
        if (engine == null) {
            engine = new DMEngine(this.mDMContext.mGzip);
            this.mDMContext.setEngine(engine);
        }
        if (!jSONObject.containsKey(ProtocolConst.KEY_ENDPOINT)) {
            jSONObject = jSONObject.getJSONObject("data");
        }
        this.mIsSuccess = engine.parseProcess(this.mDMContext, jSONObject);
        this.mExtraData.put(ProtocolConst.KEY_PROTOCOL_VERSION, this.mDMContext.getProtocolVersion());
        if (jSONObject == null) {
            this.mExtraData.put(ProtocolConst.KEY_RELOAD, Boolean.TRUE);
            return;
        }
        this.mExtraData.put(ProtocolConst.KEY_RELOAD, Boolean.valueOf(Boolean.TRUE.toString().equalsIgnoreCase(jSONObject.getString(ProtocolConst.KEY_RELOAD))));
        TimeProfileUtil.end("ParseResponse", "end");
    }

    public void parseResponse(byte[] bArr) {
        if (this.mDMContext == null || bArr == null) {
            return;
        }
        parseResponse((JSONObject) JSON.parseObject(bArr, JSONObject.class, new Feature[0]));
    }

    public boolean isSuccess() {
        return this.mIsSuccess;
    }

    public Map<String, Object> getExtraData() {
        return this.mExtraData;
    }

    public void addExtraData(String str, Object obj) {
        this.mExtraData.put(str, obj);
    }

    private String getContainerTypeByComponentType(String str, Map<String, JSONObject> map) {
        JSONObject jSONObject = map.get(str);
        String string = jSONObject != null ? jSONObject.getString("containerType") : null;
        return TextUtils.isEmpty(string) ? "native" : string;
    }

    private Map<String, List<IDMEvent>> parseEventMap(JSONObject jSONObject) {
        IDMEvent event;
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap(jSONObject.size());
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(key) && (value instanceof JSONArray)) {
                JSONArray jSONArray = (JSONArray) value;
                ArrayList arrayList = new ArrayList(jSONArray.size());
                for (Object obj : jSONArray) {
                    if ((obj instanceof JSONObject) && (event = parseEvent((JSONObject) obj)) != null) {
                        arrayList.add(event);
                    }
                }
                map.put(key, arrayList);
            }
        }
        return map;
    }

    private IDMEvent parseEvent(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        return new DMEvent(jSONObject.getString("type"), jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00eb  */
    @SuppressLint({"StaticFieldLeak"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processCache(Context context, String str, final JSONObject jSONObject, boolean z, boolean z2) {
        JSONObject jSONObject2;
        UnifyLog.m78506i(TAG, "processCache");
        if (jSONObject == null || !z) {
            return;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject(ProtocolConst.KEY_ENDPOINT);
        JSONObject jSONObject4 = (jSONObject3 == null || jSONObject3.isEmpty() || (jSONObject2 = jSONObject3.getJSONObject(AtomString.ATOM_meta)) == null) ? null : jSONObject2.getJSONObject("template");
        if (jSONObject4 == null) {
            return;
        }
        final UltronTemplateManager ultronTemplateManager = UltronTemplateManager.getInstance(context, str);
        UnifyLog.m78506i(TAG, "processCache with cacheConfig:" + jSONObject4);
        final String string = jSONObject4.getString("id");
        final String string2 = jSONObject4.getString("version");
        if (string == null) {
            return;
        }
        String str2 = string2 != null ? string + "_$_" + string2 : string;
        final JSONArray jSONArray = jSONObject4.getJSONArray("cacheFields");
        UnifyLog.m78506i(TAG, "processCache templateKey:" + str2);
        if (TextUtils.isEmpty(str2) || jSONArray == null) {
            return;
        }
        Iterator<Object> it = jSONArray.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!jSONObject.containsKey(it.next())) {
                    JSONObject templateById = ultronTemplateManager.getTemplateById(str2);
                    if (templateById != null) {
                        boolean z3 = false;
                        for (Object obj : jSONArray) {
                            if (!jSONObject.containsKey(obj)) {
                                Object obj2 = templateById.get(obj);
                                if (obj2 != null) {
                                    jSONObject.put((String) obj, obj2);
                                } else {
                                    z3 = true;
                                }
                            }
                        }
                        UnifyLog.m78506i(TAG, "processCache use cache");
                        if (z3) {
                            UnifyLog.trace(this.mDMContext.getBizName(), TAG, "processCache dataWrong", new String[0]);
                            ultronTemplateManager.deleteTemplateById(str2);
                        }
                    }
                }
            } else {
                JSONObject jSONObject5 = new JSONObject();
                for (Object obj3 : jSONArray) {
                    jSONObject5.put((String) obj3, jSONObject.get(obj3));
                }
                final String jSONString = jSONObject5.toJSONString();
                final String str3 = str2;
                new AsyncTask() { // from class: com.taobao.android.ultron.datamodel.imp.ParseResponseHelper.1
                    @Override // android.os.AsyncTask
                    public Object doInBackground(Object[] objArr) {
                        ultronTemplateManager.saveTemplate(str3, jSONString);
                        UnifyLog.m78506i(ParseResponseHelper.TAG, "processCache save cache");
                        List<String> templateIds = ultronTemplateManager.getTemplateIds();
                        if (templateIds == null) {
                            return null;
                        }
                        for (String str4 : new ArrayList(templateIds)) {
                            String[] strArrSplit = str4.split("_\\$_");
                            if (strArrSplit.length == 2 && TextUtils.equals(strArrSplit[0], string) && !TextUtils.equals(strArrSplit[1], string2)) {
                                ultronTemplateManager.deleteTemplateById(str4);
                                ultronTemplateManager.deleteCacheDataResult(str4);
                                UnifyLog.m78506i(ParseResponseHelper.TAG, "processCache deleteTemplateById:" + str4);
                            }
                        }
                        return null;
                    }
                }.execute(new Object[0]);
            }
        }
        if (z2) {
            this.cacheDataResult = ultronTemplateManager.getCacheDataResult(str2);
            if (this.cacheDataResult == null) {
                final String str4 = str2;
                AsyncTask<Void, Void, CacheDataResult> asyncTask = new AsyncTask<Void, Void, CacheDataResult>() { // from class: com.taobao.android.ultron.datamodel.imp.ParseResponseHelper.2
                    @Override // android.os.AsyncTask
                    public CacheDataResult doInBackground(Void... voidArr) {
                        UnifyLog.m78506i(ParseResponseHelper.TAG, "parseCacheData async running");
                        ParseResponseHelper parseResponseHelper = ParseResponseHelper.this;
                        parseResponseHelper.cacheDataResult = parseResponseHelper.parseCacheData(jSONObject, jSONArray);
                        if (ParseResponseHelper.this.cacheDataResult != null) {
                            ultronTemplateManager.saveCacheDataResult(str4, ParseResponseHelper.this.cacheDataResult);
                        }
                        UnifyLog.m78506i(ParseResponseHelper.TAG, " parseCacheData done");
                        return ParseResponseHelper.this.cacheDataResult;
                    }
                };
                this.parseCacheAsyncTask = asyncTask;
                asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CacheDataResult parseCacheData(JSONObject jSONObject, JSONArray jSONArray) {
        String key;
        HashMap map;
        String[] componentInfo;
        JSONArray jSONArray2;
        CacheDataResult cacheDataResult = new CacheDataResult();
        if (jSONObject != null && jSONArray != null && !jSONArray.isEmpty()) {
            HashMap map2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject2 = jSONObject.getJSONObject("container");
            if (jSONObject2 != null && (jSONArray2 = jSONObject2.getJSONArray("data")) != null) {
                int size = jSONArray2.size();
                int i = 0;
                while (i < size) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
                    if (jSONObject3 != null) {
                        arrayList.add(new DynamicTemplate(jSONObject3));
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("type");
                        int size2 = jSONArray3.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            JSONArray jSONArray4 = jSONArray2;
                            String string = jSONArray3.getString(i2);
                            jSONObject3.toString();
                            map2.put(string, jSONObject3);
                            i2++;
                            jSONArray2 = jSONArray4;
                        }
                    }
                    i++;
                    jSONArray2 = jSONArray2;
                }
            }
            if (jSONArray.contains("container")) {
                cacheDataResult.setTemplateList(arrayList);
                cacheDataResult.setContainerMap(map2);
            }
            if (jSONArray.contains("data")) {
                HashMap map3 = new HashMap();
                JSONObject jSONObject4 = jSONObject.getJSONObject("data");
                if (jSONObject4 != null) {
                    boolean zHasFeature = hasFeature(ProtocolFeatures.FEATURE_TAG_ID);
                    for (Map.Entry<String, Object> entry : jSONObject4.entrySet()) {
                        if (entry != null && (key = entry.getKey()) != null) {
                            Object value = entry.getValue();
                            if (value instanceof JSONObject) {
                                if (zHasFeature && (componentInfo = ParseModule.getComponentInfo(key)) != null && componentInfo.length == 2) {
                                    jSONObject.put("tag", (Object) componentInfo[0]);
                                    jSONObject.put("id", (Object) componentInfo[1]);
                                }
                                JSONObject jSONObject5 = (JSONObject) value;
                                String string2 = jSONObject5.getString("type");
                                String string3 = jSONObject5.getString("tag");
                                String containerTypeByComponentType = getContainerTypeByComponentType(string2, map2);
                                JSONObject jSONObject6 = map2.get(string2);
                                if (jSONObject6 != null) {
                                    String bizName = this.mDMContext.getBizName();
                                    StringBuilder sb = new StringBuilder();
                                    map = map2;
                                    sb.append("type: ");
                                    sb.append(string2);
                                    sb.append("tag: ");
                                    sb.append(string3);
                                    UnifyLog.trace(bizName, TAG, "parseCacheData, createDMComponent", sb.toString());
                                } else {
                                    map = map2;
                                }
                                DMComponent dMComponent = new DMComponent(jSONObject5, containerTypeByComponentType, jSONObject6, parseEventMap(jSONObject.getJSONObject("events")));
                                dMComponent.setComponentKey(key);
                                map3.put(key, dMComponent);
                                map2 = map;
                            }
                        }
                    }
                }
                cacheDataResult.setComponentMap(map3);
            }
        }
        return cacheDataResult;
    }

    public void parseProtocolFeatures(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null || !jSONObject.containsKey(ProtocolConst.KEY_ENDPOINT) || (jSONObject2 = jSONObject.getJSONObject(ProtocolConst.KEY_ENDPOINT)) == null) {
            return;
        }
        String string = jSONObject2.getString(ProtocolConst.KEY_FEATURES);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.mDMContext.setProtocolFeatures(string);
        UnifyLog.trace(this.mDMContext.getBizName(), TAG, "protocol features: " + string, new String[0]);
    }

    public boolean hasFeature(BigInteger bigInteger) {
        if (this.mDMContext.getProtocolFeatures() == null) {
            return false;
        }
        return ProtocolFeatures.hasFeature(new BigInteger(this.mDMContext.getProtocolFeatures()), bigInteger);
    }

    public void parseDataWithCache(JSONObject jSONObject, CacheDataResult cacheDataResult) {
        UnifyLog.trace(this.mDMContext.getBizName(), TAG, "parseDataWithCache", new String[0]);
        DMContext dMContext = this.mDMContext;
        if (dMContext == null || jSONObject == null) {
            return;
        }
        DMEngine engine = dMContext.getEngine();
        if (engine == null) {
            engine = new DMEngine(this.mDMContext.mGzip);
            this.mDMContext.setEngine(engine);
        }
        if (cacheDataResult != null) {
            Map<String, DMComponent> componentMap = cacheDataResult.getComponentMap();
            List<DynamicTemplate> templateList = cacheDataResult.getTemplateList();
            Map<String, JSONObject> container = cacheDataResult.getContainer();
            if (componentMap != null) {
                this.mDMContext.getComponentMap().putAll(componentMap);
                this.mDMContext.setUseCache("data");
            }
            if (templateList != null) {
                this.mDMContext.setTemplateList(templateList);
                this.mDMContext.setUseCache("container");
                StringBuilder sb = new StringBuilder();
                sb.append("template cache info: \n");
                for (DynamicTemplate dynamicTemplate : templateList) {
                    if (dynamicTemplate != null) {
                        sb.append(dynamicTemplate.toString());
                        sb.append(";\n");
                    }
                }
                UnifyLog.trace(this.mDMContext.getBizName(), TAG, "parseDataWithCache", sb.toString());
            }
            if (container != null) {
                this.mDMContext.setType2containerInfoMap(container);
                this.mDMContext.setUseCache("container");
            }
        } else {
            this.mDMContext.setUseCache(null);
        }
        if (!jSONObject.containsKey(ProtocolConst.KEY_ENDPOINT)) {
            jSONObject = jSONObject.getJSONObject("data");
        }
        this.mIsSuccess = engine.parseProcess(this.mDMContext, jSONObject);
        this.mExtraData.put(ProtocolConst.KEY_PROTOCOL_VERSION, this.mDMContext.getProtocolVersion());
        if (jSONObject == null) {
            this.mExtraData.put(ProtocolConst.KEY_RELOAD, Boolean.TRUE);
        } else {
            this.mExtraData.put(ProtocolConst.KEY_RELOAD, Boolean.valueOf(Boolean.TRUE.toString().equalsIgnoreCase(jSONObject.getString(ProtocolConst.KEY_RELOAD))));
        }
    }

    public static List<TemplateInfo> getTemplateInfo(Context context, String str) {
        List<String> templateIds = UltronTemplateManager.getInstance(context, str).getTemplateIds();
        UnifyLog.m78506i(TAG, "getTemplateInfo list:" + templateIds);
        if (templateIds != null) {
            ArrayList arrayList = new ArrayList(templateIds.size());
            Iterator<String> it = templateIds.iterator();
            while (it.hasNext()) {
                String[] strArrSplit = it.next().split("_\\$_");
                if (strArrSplit.length >= 1) {
                    arrayList.add(new TemplateInfo(strArrSplit[0], strArrSplit.length == 2 ? strArrSplit[1] : null));
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    @Keep
    public static class TemplateInfo implements Serializable {

        /* JADX INFO: renamed from: id */
        public String f71264id;
        public String version;

        public TemplateInfo(String str, String str2) {
            this.f71264id = str;
            this.version = str2;
        }
    }
}
