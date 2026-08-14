package com.taobao.monitor.network;

import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.procedure.Header;
import com.taobao.monitor.procedure.ProcedureImpl;
import com.taobao.monitor.procedure.Value;
import com.taobao.monitor.procedure.model.Biz;
import com.taobao.monitor.procedure.model.Event;
import com.taobao.monitor.procedure.model.Stage;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ProcedureLifecycleImpl implements ProcedureImpl.IProcedureLifeCycle {
    public final boolean filtered;

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void begin(Value value) {
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void event(Value value, Event event) {
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void stage(Value value, Stage stage) {
    }

    public ProcedureLifecycleImpl(boolean z) {
        this.filtered = z;
    }

    @Override // com.taobao.monitor.procedure.ProcedureImpl.IProcedureLifeCycle
    public void end(Value value) {
        NetworkSenderProxy.instance().send(value.topic(), doSendData(value), this.filtered);
    }

    public static String doSendData(Value value) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", Header.apmVersion);
            jSONObject.put("topic", value.topic());
            jSONObject.put("headers", headerJson(value));
            jSONObject.put("value", valueJson(value, false));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static JSONObject headerJson(Value value) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("X-timestamp", value.timestamp()).put("X-appId", Header.appId).put("X-appKey", Header.appKey).put("X-appBuild", Header.appBuild).put("X-appPatch", Header.appPatch).put("X-channel", Header.channel).put("X-utdid", Header.utdid).put("X-brand", Header.brand).put("X-deviceModel", Header.deviceModel).put("X-os", Header.f71296os).put("X-osVersion", Header.osVersion).put("X-userId", Header.userId).put("X-userNick", Header.userNick).put("X-session", Header.session).put("X-processName", Header.processName).put("X-appVersion", Header.appVersion).put("X-launcherMode", Header.launcherMode).put("X-packageTag", Header.packageTag);
        return jSONObject;
    }

    public static JSONObject valueJson(Value value, boolean z) throws Exception {
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Map<String, Object> mapProperties = value.properties();
        if (mapProperties == null || mapProperties.size() == 0) {
            z2 = false;
        } else {
            for (Map.Entry<String, Object> entry : mapProperties.entrySet()) {
                safePutJson(jSONObject2, entry.getKey(), entry.getValue());
            }
            if (!z) {
                safePutJson(jSONObject2, "utABTest", ProcedureGlobal.instance().getAbTestTraceIds());
            }
            z2 = true;
        }
        List<Biz> listBizs = value.bizs();
        if (listBizs != null && listBizs.size() != 0) {
            JSONObject jSONObject3 = new JSONObject();
            for (Biz biz : listBizs) {
                Map<String, Object> mapProperties2 = biz.properties();
                JSONObject jSONObject4 = new JSONObject();
                if (mapProperties2 != null && mapProperties2.size() != 0) {
                    mapInsert2Json(jSONObject4, mapProperties2);
                }
                Map<String, Object> mapAbTest = biz.abTest();
                if (mapAbTest != null && mapAbTest.size() != 0) {
                    JSONObject jSONObject5 = new JSONObject();
                    mapInsert2Json(jSONObject5, mapAbTest);
                    jSONObject4.put("abtest", jSONObject5);
                }
                Map<String, Object> mapStages = biz.stages();
                if (mapStages != null && mapStages.size() != 0) {
                    JSONObject jSONObject6 = new JSONObject();
                    mapInsert2Json(jSONObject6, mapStages);
                    jSONObject4.put("stages", jSONObject6);
                }
                jSONObject3.put(biz.bizID(), jSONObject4);
            }
            jSONObject2.put("bizTags", jSONObject3);
            z2 = true;
        }
        List<Map<String, Object>> listSubTasks = value.subTasks();
        JSONArray jSONArray = new JSONArray();
        if (listSubTasks != null && listSubTasks.size() != 0) {
            for (Map<String, Object> map : listSubTasks) {
                JSONObject jSONObject7 = new JSONObject();
                mapInsert2Json(jSONObject7, map);
                jSONArray.put(jSONObject7);
            }
            jSONObject2.put("subtasks", jSONArray);
        }
        if (z2) {
            jSONObject.put("properties", jSONObject2);
        }
        Map<String, Object> mapStatistics = value.statistics();
        JSONObject jSONObject8 = new JSONObject();
        if (mapStatistics != null && mapStatistics.size() != 0) {
            mapInsert2Json(jSONObject8, mapStatistics);
        }
        Map<String, Integer> mapCounters = value.counters();
        if (mapCounters != null && mapCounters.size() != 0) {
            mapInsert2Json(jSONObject8, mapCounters);
        }
        if (mapCounters.size() != 0 || mapStatistics.size() != 0) {
            jSONObject.put("stats", jSONObject8);
        }
        List<Event> listEvents = value.events();
        if (listEvents != null && listEvents.size() != 0) {
            JSONArray jSONArray2 = new JSONArray();
            for (Event event : listEvents) {
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("timestamp", event.timestamp());
                jSONObject9.put("name", event.name());
                mapInsert2Json(jSONObject9, event.properties());
                jSONArray2.put(jSONObject9);
            }
            jSONObject.put("events", jSONArray2);
        }
        List<Stage> listStages = value.stages();
        if (listStages != null && listStages.size() != 0) {
            JSONObject jSONObject10 = new JSONObject();
            for (Stage stage : listStages) {
                jSONObject10.put(stage.name(), stage.timestamp());
            }
            jSONObject.put("stages", jSONObject10);
        }
        List<Value> listSubValues = value.subValues();
        if (listSubValues != null && listSubValues.size() != 0) {
            JSONArray jSONArray3 = new JSONArray();
            for (Value value2 : listSubValues) {
                JSONObject jSONObjectValueJson = valueJson(value2, true);
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put(value2.topic(), jSONObjectValueJson);
                jSONArray3.put(jSONObject11);
            }
            jSONObject.put("subProcedures", jSONArray3);
        }
        return jSONObject;
    }

    public static void mapInsert2Json(JSONObject jSONObject, Map<String, ?> map) throws Exception {
        mapInsert2Json(jSONObject, map, 2);
    }

    public static void mapInsert2Json(JSONObject jSONObject, Map<String, ?> map, int i) throws Exception {
        if (map == null || i <= 0) {
            return;
        }
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            safePutJson(jSONObject, entry.getKey(), entry.getValue(), i);
        }
    }

    public static void safePutJson(JSONObject jSONObject, String str, Object obj) throws Exception {
        safePutJson(jSONObject, str, obj, 2);
    }

    public static void safePutJson(JSONObject jSONObject, String str, Object obj, int i) throws Exception {
        if (obj instanceof Integer) {
            jSONObject.put(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            jSONObject.put(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            jSONObject.put(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            jSONObject.put(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            jSONObject.put(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Character) {
            jSONObject.put(str, ((Character) obj).charValue());
            return;
        }
        if (obj instanceof Short) {
            jSONObject.put(str, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.size() != 0) {
                JSONObject jSONObject2 = new JSONObject();
                mapInsert2Json(jSONObject2, map, i - 1);
                jSONObject.put(str, jSONObject2);
                return;
            }
            return;
        }
        jSONObject.put(str, obj);
    }
}
