package com.taobao.monitor.adapter.data.network;

import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.appmonitor.IAppMonitor;
import anet.channel.statist.AlarmObject;
import anet.channel.statist.CountObject;
import anet.channel.statist.RequestStatistic;
import anet.channel.statist.StatObject;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.monitor.adapter.logger.LoggerAdapter;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.logger.IDataLogger;
import com.taobao.network.lifecycle.NetworkLifecycleManager;
import com.taobao.network.lifecycle.Subject;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TBNetworkMonitor {
    public static IDataLogger dataLogger = new LoggerAdapter();

    public static void init() {
        AppMonitor.setApmMonitor(new IAppMonitor() { // from class: com.taobao.monitor.adapter.data.network.TBNetworkMonitor.1
            @Override // anet.channel.appmonitor.IAppMonitor
            public void commitAlarm(AlarmObject alarmObject) {
            }

            @Override // anet.channel.appmonitor.IAppMonitor
            public void commitCount(CountObject countObject) {
            }

            @Override // anet.channel.appmonitor.IAppMonitor
            public void register(Class<?> cls) {
            }

            @Override // anet.channel.appmonitor.IAppMonitor
            public void commitStat(StatObject statObject) {
                if (statObject instanceof RequestStatistic) {
                    TBNetworkMonitor.transformPojo2Events((RequestStatistic) statObject);
                    Subject.instance().notify(statObject);
                }
            }
        });
    }

    public static void transformPojo2Events(RequestStatistic requestStatistic) {
        if (requestStatistic == null) {
            return;
        }
        try {
            if (DynamicConstants.needNetwork) {
                String jSONString = JSON.toJSONString(requestStatistic);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("procedureName", (Object) "NetworkLib");
                jSONObject.put(TLogEventConst.PARAM_UPLOAD_STAGE, (Object) "procedureSuccess");
                jSONObject.put("content", (Object) jSONString);
                dataLogger.log("network", jSONObject.toJSONString(), new Object[0]);
            }
        } catch (Exception unused) {
        }
        String str = requestStatistic.url;
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append((str + System.currentTimeMillis()).hashCode());
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("timestamp", Long.valueOf(requestStatistic.start - requestStatistic.retryCostTime));
        NetworkLifecycleManager.instance().onRequest(string, str, map);
        HashMap map2 = new HashMap();
        map2.put("timestamp", Long.valueOf(requestStatistic.start));
        NetworkLifecycleManager.instance().onValidRequest(string, str, map2);
        HashMap map3 = new HashMap();
        map3.put("timestamp", Long.valueOf(requestStatistic.reqStart));
        NetworkLifecycleManager.instance().onEvent(string, "data_request", map3);
        HashMap map4 = new HashMap();
        map4.put("timestamp", Long.valueOf(requestStatistic.rspStart));
        NetworkLifecycleManager.instance().onEvent(string, "first_package_response", map4);
        HashMap map5 = new HashMap();
        map5.put("timestamp", Long.valueOf(requestStatistic.rspEnd));
        map5.put("statusCode", Integer.valueOf(requestStatistic.statusCode));
        map5.put("tnetErrorCode", Integer.valueOf(requestStatistic.tnetErrorCode));
        NetworkLifecycleManager.instance().onFinished(string, map5);
    }
}
