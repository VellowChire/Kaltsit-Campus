package com.p1580ut.mini.behavior.edgecomputing.node;

import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.fastjson.JSON;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.UTDataCollector;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseNode {
    private static final String TABLE_TYPE = "ut";
    public static final String TAG = "BaseNode";
    public Map<String, Object> baseSaveMap;

    /* JADX INFO: renamed from: id */
    public long f75509id = -1;
    public String cold_start_id = "";
    public String session_id = "";
    public String pv_key = "";
    public String pv_id = "";
    public String scene = "";
    public String from_scene = "";
    public String event_id = "";
    public String createTime = "";
    public String updateTime = "";
    public String user_id = "";
    public String page = "";
    public Map<String, String> bizMap = null;

    public abstract String getNodeType();

    public void updateBizMap(Map<String, String> map) {
        try {
            this.bizMap = Collections.synchronizedMap(new HashMap(map));
        } catch (Exception unused) {
        }
    }

    public Map<String, Object> getBaseSaveMap() {
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        this.baseSaveMap = mapSynchronizedMap;
        mapSynchronizedMap.put(UTDataCollectorNodeColumn.COLD_START_ID, BaseNodeHelper.stringNotNull(this.cold_start_id));
        this.baseSaveMap.put("session_id", BaseNodeHelper.stringNotNull(this.session_id));
        this.baseSaveMap.put(UTDataCollectorNodeColumn.PV_KEY, BaseNodeHelper.stringNotNull(this.pv_key));
        this.baseSaveMap.put("scene", BaseNodeHelper.stringNotNull(this.scene));
        this.baseSaveMap.put(UTDataCollectorNodeColumn.FROM_SCENE, BaseNodeHelper.stringNotNull(this.from_scene));
        this.baseSaveMap.put(UTDataCollectorNodeColumn.EVENT_ID, BaseNodeHelper.stringNotNull(this.event_id));
        this.baseSaveMap.put("create_time", BaseNodeHelper.stringNotNull(this.createTime));
        this.baseSaveMap.put("update_time", BaseNodeHelper.stringNotNull(this.updateTime));
        this.baseSaveMap.put("user_id", BaseNodeHelper.stringNotNull(this.user_id));
        this.baseSaveMap.put(UTDataCollectorNodeColumn.PAGE, BaseNodeHelper.stringNotNull(this.page));
        Map<String, String> map = this.bizMap;
        if (map != null) {
            this.baseSaveMap.put(UTDataCollectorNodeColumn.PV_ID, BaseNodeHelper.stringNotNull(map.get("utpvid")));
            this.baseSaveMap.put("arg1", BaseNodeHelper.stringNotNull(this.bizMap.get(LogField.ARG1.toString())));
            this.baseSaveMap.put("arg2", BaseNodeHelper.stringNotNull(this.bizMap.get(LogField.ARG2.toString())));
            this.baseSaveMap.put("arg3", BaseNodeHelper.stringNotNull(this.bizMap.get(LogField.ARG3.toString())));
            try {
                this.baseSaveMap.put("args", BaseNodeHelper.stringNotNull(JSON.toJSONString(this.bizMap)));
            } catch (Exception unused) {
            }
            this.baseSaveMap.put(UTDataCollectorNodeColumn.SPM_CNT, BaseNodeHelper.stringNotNull(this.bizMap.get("spm-cnt")));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.SPM_URL, BaseNodeHelper.stringNotNull(this.bizMap.get("spm-url")));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.SPM_PRE, BaseNodeHelper.stringNotNull(this.bizMap.get("spm-pre")));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.SCM, BaseNodeHelper.stringNotNull(this.bizMap.get(UTDataCollectorNodeColumn.SCM)));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.SCM_PRE, BaseNodeHelper.stringNotNull(this.bizMap.get("scm-pre")));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.UTPARM_CNT, BaseNodeHelper.stringNotNull(this.bizMap.get("utparam-cnt")));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.UTPARAM_URL, BaseNodeHelper.stringNotNull(this.bizMap.get("utparam-url")));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.UTPARAM_PRE, BaseNodeHelper.stringNotNull(this.bizMap.get("utparam-pre")));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.UTLOGMAP, BaseNodeHelper.stringNotNull(this.bizMap.get(UTDataCollectorNodeColumn.UTLOGMAP)));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.UTLOGMAPEDGE, BaseNodeHelper.stringNotNull(this.bizMap.get(UTDataCollectorNodeColumn.UTLOGMAPEDGE)));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.OBJECT_ID, BaseNodeHelper.stringNotNull(this.bizMap.get(UTDataCollectorNodeColumn.OBJECT_ID)));
            this.baseSaveMap.put(UTDataCollectorNodeColumn.OBJECT_TYPE, BaseNodeHelper.stringNotNull(this.bizMap.get(UTDataCollectorNodeColumn.OBJECT_TYPE)));
            BaseNodeHelper.getInstance().putArgFields(this.baseSaveMap, this.bizMap);
        }
        return this.baseSaveMap;
    }

    public long save() {
        Map<String, Object> baseSaveMap = getBaseSaveMap();
        this.baseSaveMap = baseSaveMap;
        if (baseSaveMap == null) {
            return -1L;
        }
        return UTDataCollector.getInstance().getDataCollectorAdapter().commit(TABLE_TYPE, getNodeType(), this.createTime, this.baseSaveMap);
    }

    public long update() {
        Logger.m1865d(TAG, "update id", Long.valueOf(this.f75509id));
        if (this.f75509id < 0) {
            return -1L;
        }
        Map<String, Object> baseSaveMap = getBaseSaveMap();
        this.baseSaveMap = baseSaveMap;
        if (baseSaveMap == null) {
            return -1L;
        }
        return UTDataCollector.getInstance().getDataCollectorAdapter().update(TABLE_TYPE, getNodeType(), this.updateTime, "id=" + this.f75509id, null, this.baseSaveMap);
    }

    public long updatePageName() {
        Logger.m1865d(TAG, "update id", Long.valueOf(this.f75509id), "pageName", this.page, UTDataCollectorNodeColumn.PV_KEY, this.pv_key);
        if (this.f75509id < 0) {
            return -1L;
        }
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        mapSynchronizedMap.put(UTDataCollectorNodeColumn.PV_KEY, BaseNodeHelper.stringNotNull(this.pv_key));
        mapSynchronizedMap.put(UTDataCollectorNodeColumn.PAGE, BaseNodeHelper.stringNotNull(this.page));
        return UTDataCollector.getInstance().getDataCollectorAdapter().update(TABLE_TYPE, getNodeType(), this.updateTime, "id=" + this.f75509id, null, mapSynchronizedMap);
    }

    public String getTableName() {
        return "dc_ut_" + getNodeType();
    }
}
