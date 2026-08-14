package com.alibaba.android.halo.monitor;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.halo.monitor.bean.AlarmArg;
import com.alibaba.android.halo.monitor.bean.ModuleInfo;
import com.alibaba.fastjson.JSON;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public class BaseMonitor {
    public static String lastSessionId;
    public boolean isDebug;
    public String lastArg;
    public ModuleInfo moduleInfo;
    public String sessionId;
    public final Map<String, Long> processTimeStamp = new ConcurrentHashMap();
    public boolean commitToRemote = true;

    public BaseMonitor setUp(@NotNull ModuleInfo moduleInfo) {
        this.moduleInfo = moduleInfo;
        return this;
    }

    public BaseMonitor setDebug(boolean z) {
        this.isDebug = z;
        return this;
    }

    public BaseMonitor setCommitToRemote(boolean z) {
        this.commitToRemote = z;
        return this;
    }

    public void commit(AlarmArg alarmArg) {
        checkSetup();
        commit("process", alarmArg);
    }

    public void commit(String str, AlarmArg alarmArg) {
        checkSetup();
        commit(this.moduleInfo.getModule(), str, alarmArg);
    }

    public void commit(String str, String str2, AlarmArg alarmArg) {
        checkSetup();
        setCommonInfo(alarmArg);
        calculateDuration(alarmArg);
        commit(str, str2, JSON.toJSONString(alarmArg));
    }

    public void commit(String str, String str2, String str3) {
        checkSetup();
        Log.d("BaseMonitor", "commit() called with: module = [" + str + "], monitorPoint = [" + str2 + "], arg = [" + str3 + "]");
        StringBuilder sb = new StringBuilder();
        sb.append("commit: ");
        sb.append(str3);
        Log.d("AlarmMonitor", sb.toString());
        this.lastArg = str3;
        if (this.isDebug || !this.commitToRemote) {
            return;
        }
        MonitorFactory.senderAdapter.commit(str, str2, str3);
    }

    public void checkSetup() {
        if (this.moduleInfo == null) {
            throw new NullPointerException("moduleInfo为空");
        }
        if (MonitorFactory.senderAdapter == null) {
            throw new NullPointerException("senderAdapter为空");
        }
    }

    public String initSessionId() {
        String string = UUID.randomUUID().toString();
        this.sessionId = string;
        lastSessionId = string;
        return string;
    }

    public void setCommonInfo(AlarmArg alarmArg) {
        alarmArg.setModuleInfo(this.moduleInfo).setSessionid(this.sessionId);
    }

    public void calculateDuration(AlarmArg alarmArg) {
        if (alarmArg == null || alarmArg.getStatus() == null || alarmArg.getDuration() != 0) {
            return;
        }
        if (TextUtils.equals("commit", alarmArg.getStatus())) {
            this.processTimeStamp.put(alarmArg.getIdentifyId(), Long.valueOf(System.currentTimeMillis()));
            return;
        }
        if (!this.processTimeStamp.containsKey(alarmArg.getIdentifyId()) || this.processTimeStamp.get(alarmArg.getIdentifyId()).longValue() == 0) {
            alarmArg.setDuration(0L);
            return;
        }
        try {
            Long l = this.processTimeStamp.get(alarmArg.getIdentifyId());
            if (l == null || l.longValue() <= 0) {
                return;
            }
            alarmArg.setDuration(System.currentTimeMillis() - l.longValue());
            this.processTimeStamp.remove(alarmArg.getIdentifyId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
