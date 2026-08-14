package com.alibaba.appmonitor.sample;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.UTOrangeConfBiz;
import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.anythink.core.common.p119f.C4576a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class AMSamplingMgr extends UTOrangeConfBiz {
    public static AMSamplingMgr instance;
    public static final String[] namespaces = {"ap_stat", "ap_counter", "ap_alarm"};
    public Map<EventType, AMConifg> eventTypeSamplings = Collections.synchronizedMap(new HashMap(3));
    public int samplingSeed;

    /* JADX WARN: Multi-variable type inference failed */
    public AMSamplingMgr() {
        updateSamplingSeed();
        for (EventType eventType : EventType.values()) {
            Class<? extends Entity> cls = eventType.getCls();
            AMConifg aMConifgBuildRelation = buildRelation(Variables.getInstance().getDbMgr().find(cls, null, "module,mp ASC ", -1));
            if (aMConifgBuildRelation == null) {
                try {
                    AMConifg aMConifg = (AMConifg) cls.newInstance();
                    try {
                        aMConifg.module = C4576a.a.f11990b;
                        aMConifg.setSampling(eventType.getDefaultSampling());
                    } catch (Exception unused) {
                    }
                    aMConifgBuildRelation = aMConifg;
                } catch (Exception unused2) {
                }
            }
            this.eventTypeSamplings.put(eventType, aMConifgBuildRelation);
        }
    }

    public static AMSamplingMgr getInstance() {
        if (instance == null) {
            synchronized (AMSamplingMgr.class) {
                try {
                    if (instance == null) {
                        instance = new AMSamplingMgr();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public boolean checkSampled(EventType eventType, String str, String str2) {
        return isSampled(eventType, str, str2, null);
    }

    public boolean checkSampled(EventType eventType, String str, String str2, Map<String, String> map) {
        return isSampled(eventType, str, str2, map);
    }

    public boolean checkAlarmSampled(String str, String str2, Boolean bool, Map<String, String> map) {
        return isAlarmSampled(str, str2, bool, map);
    }

    public boolean isSampled(EventType eventType, String str, String str2, Map<String, String> map) {
        AMConifg aMConifg = this.eventTypeSamplings.get(eventType);
        if (aMConifg != null) {
            return aMConifg.isSampled(this.samplingSeed, str, str2, map);
        }
        Logger.m1865d("eventTypeSample  ==null", new Object[0]);
        return false;
    }

    public boolean isAlarmSampled(String str, String str2, Boolean bool, Map<String, String> map) {
        AMConifg aMConifg = this.eventTypeSamplings.get(EventType.ALARM);
        if (aMConifg == null || !(aMConifg instanceof AlarmConfig)) {
            return false;
        }
        return ((AlarmConfig) aMConifg).isSampled(this.samplingSeed, str, str2, bool, map);
    }

    public void updateSamplingSeed() {
        this.samplingSeed = new Random().nextInt(10000);
    }

    public void setEventTypeSampling(EventType eventType, int i) {
        AMConifg aMConifg = this.eventTypeSamplings.get(eventType);
        if (aMConifg != null) {
            aMConifg.setSampling(i);
        }
        Logger.m1865d("setSampling end", new Object[0]);
    }

    public final AMConifg parseConfigEntity(Class<? extends AMConifg> cls, JSONObject jSONObject) {
        AMConifg aMConifgNewInstance;
        AMConifg aMConifg = null;
        try {
            aMConifgNewInstance = cls.newInstance();
        } catch (Throwable unused) {
        }
        try {
            if (jSONObject.containsKey("offline")) {
                aMConifgNewInstance.offline = jSONObject.getString("offline");
            }
            if (jSONObject.containsKey(C3719b.f5133m)) {
                aMConifgNewInstance.setSampling(jSONObject.getIntValue(C3719b.f5133m));
            }
            if (aMConifgNewInstance instanceof AlarmConfig) {
                AlarmConfig alarmConfig = (AlarmConfig) aMConifgNewInstance;
                if (jSONObject.containsKey("scp")) {
                    alarmConfig.successSampling = jSONObject.getIntValue("scp");
                }
                if (jSONObject.containsKey("fcp")) {
                    alarmConfig.failSampling = jSONObject.getIntValue("fcp");
                }
                return alarmConfig;
            }
            if (!(aMConifgNewInstance instanceof StatConfig)) {
                return aMConifgNewInstance;
            }
            StatConfig statConfig = (StatConfig) aMConifgNewInstance;
            if (!jSONObject.containsKey("detail")) {
                return aMConifgNewInstance;
            }
            statConfig.detail = jSONObject.getIntValue("detail");
            return aMConifgNewInstance;
        } catch (Throwable unused2) {
            aMConifg = aMConifgNewInstance;
            Logger.m1868e("new AppMonitorConfig error", new Object[0]);
            return aMConifg;
        }
    }

    public final AMConifg buildRelation(List<AMConifg> list) {
        AMConifg aMConifgRemove;
        int size = list.size();
        int i = 0;
        while (i < size && !C4576a.a.f11990b.equalsIgnoreCase(list.get(i).module)) {
            i++;
        }
        if (i < size) {
            aMConifgRemove = list.remove(i);
            Logger.m1871sd("remove root element", new Object[0]);
        } else {
            Logger.m1871sd("cannot found the root element", new Object[0]);
            aMConifgRemove = null;
        }
        if (aMConifgRemove == null) {
            return null;
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            AMConifg aMConifg = list.get(i2);
            if (TextUtils.isEmpty(aMConifg.monitorPoint)) {
                aMConifgRemove.add(aMConifg.module, aMConifg);
            } else {
                aMConifgRemove.getOrBulidNext(aMConifg.module).add(aMConifg.monitorPoint, aMConifg);
            }
        }
        return aMConifgRemove;
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public void onNonOrangeConfigurationArrive(String str) {
        super.onNonOrangeConfigurationArrive(str);
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public String[] getOrangeGroupnames() {
        return namespaces;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public void onOrangeConfigurationArrive(String str, Map<String, String> map) {
        AMConifg aMConifgNewInstance;
        JSONObject object;
        Logger.m1865d("", "namespace", str, "config:", map);
        if (StringUtils.isBlank(str) || map == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        EventType eventTypeByNameSpace = EventType.getEventTypeByNameSpace(str);
        Class cls = eventTypeByNameSpace.getCls();
        try {
            if (map.containsKey(C4576a.a.f11990b)) {
                aMConifgNewInstance = parseConfigEntity(cls, JSON.parseObject(map.get(C4576a.a.f11990b)));
                map.remove(C4576a.a.f11990b);
            } else {
                try {
                    aMConifgNewInstance = cls.newInstance();
                    if (aMConifgNewInstance instanceof AlarmConfig) {
                        AlarmConfig alarmConfig = (AlarmConfig) aMConifgNewInstance;
                        alarmConfig.successSampling = eventTypeByNameSpace.getDefaultSampling();
                        alarmConfig.failSampling = eventTypeByNameSpace.getDefaultSampling();
                    } else {
                        aMConifgNewInstance.setSampling(eventTypeByNameSpace.getDefaultSampling());
                    }
                } catch (Throwable unused) {
                    return;
                }
            }
            aMConifgNewInstance.module = C4576a.a.f11990b;
            for (String str2 : map.keySet()) {
                try {
                    object = JSON.parseObject(map.get(str2));
                } catch (Throwable th) {
                    Logger.m1867e(null, th, new Object[0]);
                    object = null;
                }
                if (object != null) {
                    try {
                        AMConifg configEntity = parseConfigEntity(cls, object);
                        configEntity.module = str2;
                        JSONObject jSONObject = object.getJSONObject("mps");
                        if (jSONObject != null) {
                            for (String str3 : jSONObject.keySet()) {
                                AMConifg configEntity2 = parseConfigEntity(cls, jSONObject.getJSONObject(str3));
                                configEntity2.module = str2;
                                configEntity2.monitorPoint = str3;
                                configEntity.add(str3, configEntity2);
                                arrayList.add(configEntity2);
                            }
                        }
                        aMConifgNewInstance.add(str2, configEntity);
                        arrayList.add(configEntity);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }
            arrayList.add(aMConifgNewInstance);
            this.eventTypeSamplings.put(eventTypeByNameSpace, aMConifgNewInstance);
            Variables.getInstance().getDbMgr().clear((Class<? extends Entity>) aMConifgNewInstance.getClass());
            Variables.getInstance().getDbMgr().insert(arrayList);
        } catch (Throwable th3) {
            Logger.m1868e("", "parse config error", th3);
        }
    }

    public boolean isOffline(EventType eventType, String str, String str2) {
        if (isSelfMonitorEvent(eventType, str, str2)) {
            return true;
        }
        AMConifg aMConifg = this.eventTypeSamplings.get(eventType);
        if (aMConifg != null) {
            return aMConifg.isOffline(str, str2);
        }
        return false;
    }

    public boolean isDetail(String str, String str2) {
        AMConifg aMConifg = this.eventTypeSamplings.get(EventType.STAT);
        if (aMConifg == null) {
            return false;
        }
        return ((StatConfig) aMConifg).isDetail(str, str2);
    }

    public final boolean isSelfMonitorEvent(EventType eventType, String str, String str2) {
        if (eventType != null && eventType == EventType.COUNTER && "AppMonitor".equalsIgnoreCase(str)) {
            return "upload_traffic".equalsIgnoreCase(str2) || "tnet_request_send".equalsIgnoreCase(str2);
        }
        return false;
    }
}
