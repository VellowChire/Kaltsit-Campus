package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.timestamp.ConfigTimeStampMgr;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class UTBaseConfMgr {
    public static String TAG_CONFIG_TIMESTAMP = "timestamp";
    public Vector<UTOrangeConfBiz> mConfBizList = new Vector<>();
    public Map<String, UTOrangeConfBiz> mConfBizMap = new HashMap();
    public List<UTDBConfigEntity> mLocalDBConfigEntities = new LinkedList();
    public String mDefaultWhiteConfigs = null;
    public String DefaultWhiteConfigs1 = "{\"B02N_utap_system\":{\"content\":{\"fu\":30,\"sw_plugin\":0,\"bu\":300}},\"B02N_ut_sample\":{\"content\":{\"1\":{\"cp\":10000},\"1000\":{\"cp\":10000},\"2000\":{\"cp\":10000},\"2100\":{\"cp\":10000},\"3002\":{\"cp\":10000},\"3003\":{\"cp\":10000},\"3004\":{\"cp\":10000},\"4007\":{\"cp\":10000},\"5002\":{\"cp\":10000},\"5004\":{\"cp\":10000},\"5005\":{\"cp\":10000},\"6004\":{\"cp\":10000},\"9001\":{\"cp\":10000},\"9002\":{\"cp\":10000},\"9003\":{\"cp\":10000},\"9101\":{\"cp\":10000},\"9199\":{\"cp\":10000},\"12000\":{\"cp\":10000},\"15301\":{\"cp\":10000},\"15302\":{\"cp\":1},\"15303\":{\"cp\":10000},\"15304\":{\"cp\":10000},\"15305\":{\"cp\":10000},\"15306\":{\"cp\":100},\"15307\":{\"cp\":10000},\"15391\":{\"cp\":100},\"15392\":{\"cp\":10000},\"15393\":{\"cp\":1200},\"15394\":{\"cp\":10000},\"19990\":{\"cp\":10000},\"19997\":{\"cp\":10000},\"19998\":{\"cp\":10000},\"19999\":{\"cp\":10000},\"21032\":{\"cp\":10000},\"21034\":{\"cp\":1},\"21064\":{\"cp\":10000},\"22064\":{\"cp\":1},\"61001\":{\"cp\":10000},\"61006\":{\"cp\":10000},\"61007\":{\"cp\":10000},\"65001\":{\"cp\":1},\"65100\":{\"cp\":1},\"65101\":{\"cp\":4},\"65104\":{\"cp\":10000},\"65105\":{\"cp\":10000},\"65111\":{\"cp\":100},\"65113\":{\"cp\":10000},\"65114\":{\"cp\":10000},\"65125\":{\"cp\":10000},\"65132\":{\"cp\":10000},\"65171\":{\"cp\":100},\"65172\":{\"cp\":100},\"65173\":{\"cp\":100},\"65174\":{\"cp\":100},\"65175\":{\"cp\":100},\"65176\":{\"cp\":100},\"65177\":{\"cp\":100},\"65178\":{\"cp\":100},\"65180\":{\"cp\":900},\"65183\":{\"cp\":10000},\"65200\":{\"cp\":10000},\"65501\":{\"cp\":10000},\"65502\":{\"cp\":10000},\"65503\":{\"cp\":10000},\"66001\":{\"cp\":100},\"66003\":{\"cp\":10000},\"66101\":{\"cp\":10000},\"66404\":{\"cp\":10000},\"66602\":{\"cp\":10000}}},\"B02N_ut_stream\":{\"content\":{\"1\":{\"stm\":\"stm_x\"},\"1000\":{\"stm\":\"stm_p\"},\"2000\":{\"stm\":\"stm_p\"},\"2100\":{\"stm\":\"stm_c\"},\"4007\":{\"stm\":\"stm_d\"},\"5002\":{\"stm\":\"stm_d\"},\"5004\":{\"stm\":\"stm_d\"},\"5005\":{\"stm\":\"stm_d\"},\"6004\":{\"stm\":\"stm_d\"},\"9001\":{\"stm\":\"stm_d\"},\"9002\":{\"stm\":\"stm_d\"},\"9003\":{\"stm\":\"stm_d\"},\"9101\":{\"stm\":\"stm_d\"},\"9199\":{\"stm\":\"stm_d\"},\"15301\":{\"stm\":\"stm_x\"},\"15302\":{\"stm\":\"stm_x\"},\"15303\":{\"stm\":\"stm_x\"},\"15304\":{\"stm\":\"stm_x\"},\"15305\":{\"stm\":\"stm_x\"},\"15306\":{\"stm\":\"stm_x\"},\"15307\":{\"stm\":\"stm_x\"},\"15391\":{\"stm\":\"stm_x\"},\"15392\":{\"stm\":\"stm_x\"},\"15393\":{\"stm\":\"stm_x\"},\"15394\":{\"stm\":\"stm_x\"},\"19999\":{\"stm\":\"stm_d\"},\"21032\":{\"stm\":\"stm_x\"},\"21034\":{\"stm\":\"stm_x\"},\"21064\":{\"stm\":\"stm_x\"},\"22064\":{\"stm\":\"stm_x\"},\"61001\":{\"stm\":\"stm_x\"},\"61006\":{\"stm\":\"stm_x\"},\"61007\":{\"stm\":\"stm_x\"},\"65001\":{\"stm\":\"stm_x\"},\"65100\":{\"stm\":\"stm_x\"},\"65101\":{\"stm\":\"stm_x\"},\"65104\":{\"stm\":\"stm_x\"},\"65105\":{\"stm\":\"stm_x\"},\"65111\":{\"stm\":\"stm_x\"},\"65113\":{\"stm\":\"stm_x\"},\"65114\":{\"stm\":\"stm_x\"},\"65125\":{\"stm\":\"stm_x\"},\"65132\":{\"stm\":\"stm_x\"},\"65171\":{\"stm\":\"stm_x\"},\"65172\":{\"stm\":\"stm_x\"},\"65173\":{\"stm\":\"stm_x\"},\"65174\":{\"stm\":\"stm_x\"},\"65175\":{\"stm\":\"stm_x\"},\"65176\":{\"stm\":\"stm_x\"},\"65177\":{\"stm\":\"stm_x\"},\"65178\":{\"stm\":\"stm_x\"},\"65180\":{\"stm\":\"stm_x\"},\"65183\":{\"stm\":\"stm_x\"},\"65200\":{\"stm\":\"stm_d\"},\"65501\":{\"stm\":\"stm_d\"},\"65502\":{\"stm\":\"stm_d\"},\"65503\":{\"stm\":\"stm_d\"},\"66001\":{\"stm\":\"stm_d\"},\"66003\":{\"stm\":\"stm_d\"},\"66101\":{\"stm\":\"stm_d\"},\"66404\":{\"stm\":\"stm_d\"}}},\"B02N_ut_bussiness\":{\"content\":{\"tpk\":[{\"kn\":\"adid\",\"ty\":\"nearby\"},{\"kn\":\"ucm\",\"ty\":\"nearby\"},{\"kn\":\"bdid\",\"ty\":\"far\"},{\"kn\":\"ref_pid\",\"ty\":\"far\"},{\"kn\":\"pid\",\"ty\":\"far\"},{\"kn\":\"tpa\",\"ty\":\"far\"},{\"kn\":\"point\",\"ty\":\"far\"},{\"kn\":\"ali_trackid\",\"ty\":\"far\"},{\"kn\":\"xncode\",\"ty\":\"nearby\"}]}}}";

    public static void sendConfigTimeStamp(String str) {
    }

    public abstract void requestOnlineConfig();

    public void setDefaultWhiteConfigs(String str) {
        this.mDefaultWhiteConfigs = str;
    }

    public UTBaseConfMgr() {
        setDefaultWhiteConfigs("{\"B02N_utap_system\":{\"content\":{\"fu\":30,\"sw_plugin\":0,\"bu\":300}},\"B02N_ut_sample\":{\"content\":{\"1\":{\"cp\":10000},\"1000\":{\"cp\":10000},\"2000\":{\"cp\":10000},\"2100\":{\"cp\":10000},\"3002\":{\"cp\":10000},\"3003\":{\"cp\":10000},\"3004\":{\"cp\":10000},\"4007\":{\"cp\":10000},\"5002\":{\"cp\":10000},\"5004\":{\"cp\":10000},\"5005\":{\"cp\":10000},\"6004\":{\"cp\":10000},\"9001\":{\"cp\":10000},\"9002\":{\"cp\":10000},\"9003\":{\"cp\":10000},\"9101\":{\"cp\":10000},\"9199\":{\"cp\":10000},\"12000\":{\"cp\":10000},\"15301\":{\"cp\":10000},\"15302\":{\"cp\":1},\"15303\":{\"cp\":10000},\"15304\":{\"cp\":10000},\"15305\":{\"cp\":10000},\"15306\":{\"cp\":100},\"15307\":{\"cp\":10000},\"15391\":{\"cp\":100},\"15392\":{\"cp\":10000},\"15393\":{\"cp\":1200},\"15394\":{\"cp\":10000},\"19990\":{\"cp\":10000},\"19997\":{\"cp\":10000},\"19998\":{\"cp\":10000},\"19999\":{\"cp\":10000},\"21032\":{\"cp\":10000},\"21034\":{\"cp\":1},\"21064\":{\"cp\":10000},\"22064\":{\"cp\":1},\"61001\":{\"cp\":10000},\"61006\":{\"cp\":10000},\"61007\":{\"cp\":10000},\"65001\":{\"cp\":1},\"65100\":{\"cp\":1},\"65101\":{\"cp\":4},\"65104\":{\"cp\":10000},\"65105\":{\"cp\":10000},\"65111\":{\"cp\":100},\"65113\":{\"cp\":10000},\"65114\":{\"cp\":10000},\"65125\":{\"cp\":10000},\"65132\":{\"cp\":10000},\"65171\":{\"cp\":100},\"65172\":{\"cp\":100},\"65173\":{\"cp\":100},\"65174\":{\"cp\":100},\"65175\":{\"cp\":100},\"65176\":{\"cp\":100},\"65177\":{\"cp\":100},\"65178\":{\"cp\":100},\"65180\":{\"cp\":900},\"65183\":{\"cp\":10000},\"65200\":{\"cp\":10000},\"65501\":{\"cp\":10000},\"65502\":{\"cp\":10000},\"65503\":{\"cp\":10000},\"66001\":{\"cp\":100},\"66003\":{\"cp\":10000},\"66101\":{\"cp\":10000},\"66404\":{\"cp\":10000},\"66602\":{\"cp\":10000}}},\"B02N_ut_stream\":{\"content\":{\"1\":{\"stm\":\"stm_x\"},\"1000\":{\"stm\":\"stm_p\"},\"2000\":{\"stm\":\"stm_p\"},\"2100\":{\"stm\":\"stm_c\"},\"4007\":{\"stm\":\"stm_d\"},\"5002\":{\"stm\":\"stm_d\"},\"5004\":{\"stm\":\"stm_d\"},\"5005\":{\"stm\":\"stm_d\"},\"6004\":{\"stm\":\"stm_d\"},\"9001\":{\"stm\":\"stm_d\"},\"9002\":{\"stm\":\"stm_d\"},\"9003\":{\"stm\":\"stm_d\"},\"9101\":{\"stm\":\"stm_d\"},\"9199\":{\"stm\":\"stm_d\"},\"15301\":{\"stm\":\"stm_x\"},\"15302\":{\"stm\":\"stm_x\"},\"15303\":{\"stm\":\"stm_x\"},\"15304\":{\"stm\":\"stm_x\"},\"15305\":{\"stm\":\"stm_x\"},\"15306\":{\"stm\":\"stm_x\"},\"15307\":{\"stm\":\"stm_x\"},\"15391\":{\"stm\":\"stm_x\"},\"15392\":{\"stm\":\"stm_x\"},\"15393\":{\"stm\":\"stm_x\"},\"15394\":{\"stm\":\"stm_x\"},\"19999\":{\"stm\":\"stm_d\"},\"21032\":{\"stm\":\"stm_x\"},\"21034\":{\"stm\":\"stm_x\"},\"21064\":{\"stm\":\"stm_x\"},\"22064\":{\"stm\":\"stm_x\"},\"61001\":{\"stm\":\"stm_x\"},\"61006\":{\"stm\":\"stm_x\"},\"61007\":{\"stm\":\"stm_x\"},\"65001\":{\"stm\":\"stm_x\"},\"65100\":{\"stm\":\"stm_x\"},\"65101\":{\"stm\":\"stm_x\"},\"65104\":{\"stm\":\"stm_x\"},\"65105\":{\"stm\":\"stm_x\"},\"65111\":{\"stm\":\"stm_x\"},\"65113\":{\"stm\":\"stm_x\"},\"65114\":{\"stm\":\"stm_x\"},\"65125\":{\"stm\":\"stm_x\"},\"65132\":{\"stm\":\"stm_x\"},\"65171\":{\"stm\":\"stm_x\"},\"65172\":{\"stm\":\"stm_x\"},\"65173\":{\"stm\":\"stm_x\"},\"65174\":{\"stm\":\"stm_x\"},\"65175\":{\"stm\":\"stm_x\"},\"65176\":{\"stm\":\"stm_x\"},\"65177\":{\"stm\":\"stm_x\"},\"65178\":{\"stm\":\"stm_x\"},\"65180\":{\"stm\":\"stm_x\"},\"65183\":{\"stm\":\"stm_x\"},\"65200\":{\"stm\":\"stm_d\"},\"65501\":{\"stm\":\"stm_d\"},\"65502\":{\"stm\":\"stm_d\"},\"65503\":{\"stm\":\"stm_d\"},\"66001\":{\"stm\":\"stm_d\"},\"66003\":{\"stm\":\"stm_d\"},\"66101\":{\"stm\":\"stm_d\"},\"66404\":{\"stm\":\"stm_d\"}}},\"B02N_ut_bussiness\":{\"content\":{\"tpk\":[{\"kn\":\"adid\",\"ty\":\"nearby\"},{\"kn\":\"ucm\",\"ty\":\"nearby\"},{\"kn\":\"bdid\",\"ty\":\"far\"},{\"kn\":\"ref_pid\",\"ty\":\"far\"},{\"kn\":\"pid\",\"ty\":\"far\"},{\"kn\":\"tpa\",\"ty\":\"far\"},{\"kn\":\"point\",\"ty\":\"far\"},{\"kn\":\"ali_trackid\",\"ty\":\"far\"},{\"kn\":\"xncode\",\"ty\":\"nearby\"}]}}}");
    }

    public synchronized void addConfBiz(UTOrangeConfBiz uTOrangeConfBiz) {
        if (uTOrangeConfBiz != null) {
            this.mConfBizList.add(uTOrangeConfBiz);
            for (String str : uTOrangeConfBiz.getOrangeGroupnames()) {
                this.mConfBizMap.put(str, uTOrangeConfBiz);
            }
        }
    }

    public final synchronized List<UTDBConfigEntity> getLocalDBConfigEntities() {
        return this.mLocalDBConfigEntities;
    }

    public final synchronized void _updateLocalConfigEntities(List<UTDBConfigEntity> list) {
        this.mLocalDBConfigEntities = list;
    }

    public final synchronized void init() {
        try {
            List<UTDBConfigEntity> list_loadAllDBConfig = _loadAllDBConfig();
            this.mLocalDBConfigEntities = list_loadAllDBConfig;
            if (list_loadAllDBConfig == null || list_loadAllDBConfig.size() == 0) {
                if (this.mDefaultWhiteConfigs != null) {
                    try {
                        this.mLocalDBConfigEntities = UTConfigUtils.convertOnlineJsonConfToUTDBConfigEntities(new JSONObject(this.mDefaultWhiteConfigs));
                    } catch (JSONException e) {
                        Logger.m1867e(null, e, new Object[0]);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized List<UTDBConfigEntity> _loadAllDBConfig() {
        return Variables.getInstance().getDbMgr().find(UTDBConfigEntity.class, null, null, -1);
    }

    public final synchronized void deleteDBConfigEntity(String str) {
        if (str != null) {
            try {
                if (this.mLocalDBConfigEntities != null) {
                    LinkedList linkedList = new LinkedList();
                    for (UTDBConfigEntity uTDBConfigEntity : this.mLocalDBConfigEntities) {
                        if (str.equals(uTDBConfigEntity.getGroupname())) {
                            uTDBConfigEntity.delete();
                            linkedList.add(uTDBConfigEntity);
                        }
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        this.mLocalDBConfigEntities.remove((UTDBConfigEntity) it.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void _clearAllOnlineConfig() {
        Variables.getInstance().getDbMgr().clear(UTDBConfigEntity.class);
        _updateLocalConfigEntities(new LinkedList());
    }

    public final synchronized void _dispatchConfig(List<UTDBConfigEntity> list) {
        if (list != null) {
            try {
                HashMap map = new HashMap();
                for (UTDBConfigEntity uTDBConfigEntity : list) {
                    if (uTDBConfigEntity.getGroupname() != null) {
                        map.put(uTDBConfigEntity.getGroupname(), uTDBConfigEntity);
                    }
                }
                for (UTOrangeConfBiz uTOrangeConfBiz : this.mConfBizList) {
                    for (String str : uTOrangeConfBiz.getOrangeGroupnames()) {
                        if (map.containsKey(str)) {
                            UTDBConfigEntity uTDBConfigEntity2 = (UTDBConfigEntity) map.get(str);
                            if (Logger.isDebug()) {
                                Logger.m1865d("", "Groupname", str, "DBConfEntity", StringUtils.transStringToMap(uTDBConfigEntity2.getConfContent()));
                            }
                            uTOrangeConfBiz.onOrangeConfigurationArrive(str, StringUtils.transStringToMap(uTDBConfigEntity2.getConfContent()));
                        } else {
                            uTOrangeConfBiz.onNonOrangeConfigurationArrive(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void _dispatchNonConfig() {
        for (UTOrangeConfBiz uTOrangeConfBiz : this.mConfBizList) {
            for (String str : uTOrangeConfBiz.getOrangeGroupnames()) {
                uTOrangeConfBiz.onNonOrangeConfigurationArrive(str);
            }
        }
    }

    public final void dispatchLocalCacheConfigs() {
        _dispatchConfig(getLocalDBConfigEntities());
    }

    public final synchronized List<UTDBConfigEntity> _mergeAndSaveConfig(List<UTDBConfigEntity> list) {
        LinkedList linkedList;
        try {
            HashMap map = new HashMap();
            for (UTDBConfigEntity uTDBConfigEntity : this.mLocalDBConfigEntities) {
                if (uTDBConfigEntity.getGroupname() != null) {
                    map.put(uTDBConfigEntity.getGroupname(), uTDBConfigEntity);
                }
            }
            linkedList = new LinkedList();
            for (UTDBConfigEntity uTDBConfigEntity2 : list) {
                String groupname = uTDBConfigEntity2.getGroupname();
                if (groupname != null) {
                    UTDBConfigEntity uTDBConfigEntity3 = (UTDBConfigEntity) map.get(groupname);
                    if (uTDBConfigEntity3 != null) {
                        if (!uTDBConfigEntity2.is304()) {
                            uTDBConfigEntity3.setConfContent(uTDBConfigEntity2.getConfContent());
                            uTDBConfigEntity3.setConfTimestamp(uTDBConfigEntity2.getConfTimestamp());
                        }
                        uTDBConfigEntity3.store();
                        linkedList.add(uTDBConfigEntity3);
                    } else {
                        deleteDBConfigEntity(groupname);
                        uTDBConfigEntity2.store();
                        linkedList.add(uTDBConfigEntity2);
                        this.mLocalDBConfigEntities.add(uTDBConfigEntity2);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return linkedList;
    }

    public final synchronized void updateAndDispatch(List<UTDBConfigEntity> list, boolean z) {
        try {
            if (list == null) {
                _dispatchNonConfig();
            } else {
                if (z) {
                    _clearAllOnlineConfig();
                }
                List<UTDBConfigEntity> list_mergeAndSaveConfig = _mergeAndSaveConfig(list);
                if (list_mergeAndSaveConfig != null && list_mergeAndSaveConfig.size() > 0) {
                    _dispatchConfig(list_mergeAndSaveConfig);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void updateAndDispatch(UTDBConfigEntity uTDBConfigEntity, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(uTDBConfigEntity);
        updateAndDispatch(linkedList, z);
    }

    public final synchronized void updateAndDispatch(String str, Map<String, String> map) {
        long jLongValue;
        if (map != null) {
            String strRemove = map.remove(TAG_CONFIG_TIMESTAMP);
            if (!TextUtils.isEmpty(strRemove)) {
                ConfigTimeStampMgr.getInstance().put(str, strRemove);
            }
            if (strRemove != null) {
                try {
                    jLongValue = Long.valueOf(strRemove).longValue();
                } catch (Throwable unused) {
                    Logger.m1868e("parse Timestamp error", "timestamp", strRemove);
                    jLongValue = 0;
                }
                updateAndDispatch(UTConfigUtils.convertKVToDBConfigEntity(str, map, jLongValue), false);
            }
            jLongValue = 0;
            updateAndDispatch(UTConfigUtils.convertKVToDBConfigEntity(str, map, jLongValue), false);
        }
    }
}
