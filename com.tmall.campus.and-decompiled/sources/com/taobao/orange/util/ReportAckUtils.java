package com.taobao.orange.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import anet.channel.appmonitor.AppMonitor;
import com.alibaba.fastjson.JSON;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.model.ConfigAckDO;
import com.taobao.orange.model.IndexAckDO;
import com.taobao.orange.sync.BaseAuthRequest;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class ReportAckUtils {
    public static Handler handler = new ConfigHandler(Looper.getMainLooper());
    public static final Set<ConfigAckDO> mConfigAckDOSet = new HashSet();

    public static class ConfigHandler extends Handler {
        public ConfigHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                if (OLog.isPrintLog(1)) {
                    OLog.m78560d("ReportAck", "wait config acks", new Object[0]);
                }
                sendEmptyMessageDelayed(1, 30000L);
            } else {
                if (i != 1) {
                    return;
                }
                Set<ConfigAckDO> set = ReportAckUtils.mConfigAckDOSet;
                synchronized (set) {
                    try {
                        if (OLog.isPrintLog(1)) {
                            OLog.m78560d("ReportAck", "report config acks", "size", Integer.valueOf(set.size()));
                        }
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(set);
                        ReportAckUtils.reportConfigAcks(hashSet);
                        set.clear();
                    } finally {
                    }
                }
            }
        }
    }

    public static void reportConfigAck(ConfigAckDO configAckDO) {
        AppMonitor.getInstance().commitStat(configAckDO);
        if (!GlobalOrange.reportUpdateAck || configAckDO == null) {
            return;
        }
        Set<ConfigAckDO> set = mConfigAckDOSet;
        synchronized (set) {
            try {
                if (set.size() == 0) {
                    handler.sendEmptyMessage(0);
                }
                set.add(configAckDO);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void reportConfigAcks(final Set<ConfigAckDO> set) {
        if (!GlobalOrange.reportUpdateAck || set.size() == 0) {
            return;
        }
        OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.util.ReportAckUtils.1
            @Override // java.lang.Runnable
            public void run() {
                if (GlobalOrange.reportUpdateAck) {
                    new BaseAuthRequest(null, true, "/batchNamespaceUpdateAck") { // from class: com.taobao.orange.util.ReportAckUtils.1.1
                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public Map<String, String> getReqParams() {
                            return null;
                        }

                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public Object parseResContent(String str) {
                            return null;
                        }

                        @Override // com.taobao.orange.sync.BaseAuthRequest
                        public String getReqPostBody() {
                            return JSON.toJSONString(set);
                        }
                    }.syncRequest();
                }
            }
        }, GlobalOrange.randomDelayAckInterval);
    }

    public static void reportIndexAck(final IndexAckDO indexAckDO) {
        AppMonitor.getInstance().commitStat(indexAckDO);
        if (GlobalOrange.reportUpdateAck) {
            if (OLog.isPrintLog(1)) {
                OLog.m78560d("ReportAck", "report index ack", indexAckDO);
            }
            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.util.ReportAckUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    if (GlobalOrange.reportUpdateAck) {
                        new BaseAuthRequest(null, true, "/indexUpdateAck") { // from class: com.taobao.orange.util.ReportAckUtils.2.1
                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public Map<String, String> getReqParams() {
                                return null;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public Object parseResContent(String str) {
                                return null;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public String getReqPostBody() {
                                return JSON.toJSONString(indexAckDO);
                            }
                        }.syncRequest();
                    }
                }
            }, GlobalOrange.randomDelayAckInterval);
        }
    }
}
