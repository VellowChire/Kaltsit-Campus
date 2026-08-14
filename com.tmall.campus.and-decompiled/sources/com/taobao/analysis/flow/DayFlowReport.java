package com.taobao.analysis.flow;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.util.HttpUrl;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.taobao.analysis.FlowCenter;
import com.taobao.analysis.stat.DayFlowStatistic;
import com.taobao.analysis.util.NetAnalyUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DayFlowReport {
    public static volatile DayFlowReport flowReport;
    public static final SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
    public long lastRecordTime;
    public long[] netFlows = new long[12];
    public long fgFlow = 0;
    public long bgFlow = 0;
    public HashMap<String, Long> referFlowMap = new HashMap<>();
    public HashMap<String, Long> domainFlowMap = new HashMap<>();

    public DayFlowReport() throws Throwable {
        if (FlowCenter.isMainProcess) {
            NetAnalyUtils.context.registerReceiver(new FlowCollectBroadcast(), new IntentFilter("netAnalysis.day.flow.collect"));
        }
        NetAnalyUtils.checkNetworkStatus();
        Log.d("falco.DayFlow", "DayFlowReport: checkNetworkStatus");
        AppMonitor.getInstance().register(DayFlowStatistic.class);
        initFlows();
    }

    public class FlowCollectBroadcast extends BroadcastReceiver {
        public FlowCollectBroadcast() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (context == null || intent == null) {
                return;
            }
            try {
                if ("netAnalysis.day.flow.collect".equals(intent.getAction())) {
                    long[] longArrayExtra = intent.getLongArrayExtra("nettype_flow_array");
                    long longExtra = intent.getLongExtra("bgFlow", 0L);
                    long longExtra2 = intent.getLongExtra("fgFlow", 0L);
                    Map map = (Map) intent.getSerializableExtra("refer_flow_map");
                    Map map2 = (Map) intent.getSerializableExtra("domain_flow_map");
                    synchronized (FlowCenter.class) {
                        if (longArrayExtra != null) {
                            try {
                                if (longArrayExtra.length == 12) {
                                    for (int i = 0; i < DayFlowReport.this.netFlows.length; i++) {
                                        long[] jArr = DayFlowReport.this.netFlows;
                                        jArr[i] = jArr[i] + longArrayExtra[i];
                                    }
                                }
                            } finally {
                            }
                        }
                        DayFlowReport.this.fgFlow += longExtra2;
                        DayFlowReport.this.bgFlow += longExtra;
                        DayFlowReport.this.referFlowMap.putAll(map);
                        DayFlowReport.this.domainFlowMap.putAll(map2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static DayFlowReport getInstance() {
        if (flowReport == null) {
            synchronized (DayFlowReport.class) {
                try {
                    if (flowReport == null) {
                        flowReport = new DayFlowReport();
                    }
                } finally {
                }
            }
        }
        return flowReport;
    }

    @TargetApi(8)
    public final void initFlows() throws Throwable {
        DataInputStream dataInputStream;
        Throwable th;
        File file;
        if (FlowCenter.isMainProcess) {
            DataInputStream dataInputStream2 = null;
            try {
                file = new File(NetAnalyUtils.context.getFilesDir(), "NetDayFlows");
            } catch (Exception unused) {
            } catch (Throwable th2) {
                dataInputStream = null;
                th = th2;
            }
            if (file.exists()) {
                dataInputStream = new DataInputStream(new FileInputStream(file));
                try {
                    if (dataInputStream.readBoolean()) {
                        try {
                            dataInputStream.close();
                        } catch (IOException unused2) {
                        }
                        if (this.lastRecordTime == 0) {
                            this.lastRecordTime = System.currentTimeMillis();
                            return;
                        }
                        return;
                    }
                    this.lastRecordTime = dataInputStream.readLong();
                    int i = 0;
                    while (true) {
                        long[] jArr = this.netFlows;
                        if (i >= jArr.length) {
                            break;
                        }
                        jArr[i] = dataInputStream.readLong();
                        i++;
                    }
                    this.fgFlow = dataInputStream.readLong();
                    this.bgFlow = dataInputStream.readLong();
                    for (int i2 = dataInputStream.readInt(); i2 > 0; i2--) {
                        this.referFlowMap.put(dataInputStream.readUTF(), Long.valueOf(dataInputStream.readLong()));
                    }
                    for (int i3 = dataInputStream.readInt(); i3 > 0; i3--) {
                        this.domainFlowMap.put(dataInputStream.readUTF(), Long.valueOf(dataInputStream.readLong()));
                    }
                    dataInputStream2 = dataInputStream;
                } catch (Exception unused3) {
                    dataInputStream2 = dataInputStream;
                    if (dataInputStream2 != null) {
                        try {
                            dataInputStream2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (this.lastRecordTime != 0) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (dataInputStream != null) {
                        try {
                            dataInputStream.close();
                        } catch (IOException unused5) {
                        }
                    }
                    if (this.lastRecordTime != 0) {
                        throw th;
                    }
                    this.lastRecordTime = System.currentTimeMillis();
                    throw th;
                }
                this.lastRecordTime = System.currentTimeMillis();
            }
            if (dataInputStream2 != null) {
                try {
                    dataInputStream2.close();
                } catch (IOException unused6) {
                }
            }
            if (this.lastRecordTime != 0) {
                return;
            }
            this.lastRecordTime = System.currentTimeMillis();
        }
    }

    public synchronized void commitFlow(String str, boolean z, String str2, long j, long j2) {
        if (j == 0 && j2 == 0) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                str = "other";
            }
            tryCommitDayFlow(false);
            long[] jArr = this.netFlows;
            int i = NetAnalyUtils.curNetType;
            int i2 = i * 2;
            jArr[i2] = jArr[i2] + j;
            int i3 = (i * 2) + 1;
            jArr[i3] = jArr[i3] + j2;
            long j3 = j + j2;
            if (z) {
                this.bgFlow += j3;
            } else {
                this.fgFlow += j3;
            }
            Long l = this.referFlowMap.get(str);
            if (l == null) {
                this.referFlowMap.put(str, Long.valueOf(j3));
            } else {
                this.referFlowMap.put(str, Long.valueOf(l.longValue() + j3));
            }
            HttpUrl httpUrl = HttpUrl.parse(str2);
            String strHost = httpUrl != null ? httpUrl.host() : "other";
            Long l2 = this.domainFlowMap.get(strHost);
            if (l2 == null) {
                this.domainFlowMap.put(strHost, Long.valueOf(j3));
            } else {
                this.domainFlowMap.put(strHost, Long.valueOf(l2.longValue() + j3));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void tryCommitDayFlow(boolean z) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (FlowCenter.isMainProcess) {
                long j = this.lastRecordTime;
                if (j / C12930bg.f54279s < jCurrentTimeMillis / C12930bg.f54279s) {
                    DayFlowStatistic dayFlowStatistic = new DayFlowStatistic(this.netFlows, this.fgFlow, this.bgFlow, this.referFlowMap, this.domainFlowMap);
                    Date date = new Date(this.lastRecordTime);
                    dayFlowStatistic.date = sdf.format(date);
                    dayFlowStatistic.hour = date.getHours();
                    AppMonitor.getInstance().commitStat(dayFlowStatistic);
                    clearStat();
                    this.lastRecordTime = jCurrentTimeMillis;
                    writeFlowsToNative(true);
                    if (NetAnalyUtils.isLogger) {
                        Log.i("falco.DayFlow", "main process: commit dayFlow to UT");
                    }
                } else if (j < jCurrentTimeMillis - 300000 || z) {
                    this.lastRecordTime = jCurrentTimeMillis;
                    writeFlowsToNative(false);
                    if (NetAnalyUtils.isLogger) {
                        Log.i("falco.DayFlow", "main process: writeFlowsToNative");
                    }
                }
            } else if (this.lastRecordTime < jCurrentTimeMillis - 300000) {
                Intent intent = new Intent("netAnalysis.day.flow.collect");
                intent.putExtra("nettype_flow_array", this.netFlows);
                intent.putExtra("fgFlow", this.fgFlow);
                intent.putExtra("bgFlow", this.bgFlow);
                intent.putExtra("refer_flow_map", this.referFlowMap);
                intent.putExtra("domain_flow_map", this.domainFlowMap);
                NetAnalyUtils.context.sendBroadcast(intent);
                if (NetAnalyUtils.isLogger) {
                    Log.i("falco.DayFlow", "not main process: sendBroadcast");
                }
                clearStat();
                this.lastRecordTime = jCurrentTimeMillis;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @TargetApi(8)
    public final void writeFlowsToNative(boolean z) throws Throwable {
        DataOutputStream dataOutputStream = null;
        try {
            try {
                File file = new File(NetAnalyUtils.context.getFilesDir(), "NetDayFlows");
                if (!file.exists()) {
                    file.createNewFile();
                }
                DataOutputStream dataOutputStream2 = new DataOutputStream(new FileOutputStream(file));
                try {
                    dataOutputStream2.writeBoolean(z);
                    if (!z) {
                        dataOutputStream2.writeLong(this.lastRecordTime);
                        int i = 0;
                        while (true) {
                            long[] jArr = this.netFlows;
                            if (i >= jArr.length) {
                                break;
                            }
                            dataOutputStream2.writeLong(jArr[i]);
                            i++;
                        }
                        dataOutputStream2.writeLong(this.fgFlow);
                        dataOutputStream2.writeLong(this.bgFlow);
                        writeMap(dataOutputStream2, this.referFlowMap);
                        writeMap(dataOutputStream2, this.domainFlowMap);
                    }
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                } catch (Exception unused) {
                    dataOutputStream = dataOutputStream2;
                    if (dataOutputStream == null) {
                    } else {
                        dataOutputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void clearStat() {
        int i = 0;
        while (true) {
            long[] jArr = this.netFlows;
            if (i < jArr.length) {
                jArr[i] = 0;
                i++;
            } else {
                this.fgFlow = 0L;
                this.bgFlow = 0L;
                this.referFlowMap.clear();
                this.domainFlowMap.clear();
                return;
            }
        }
    }

    public final void writeMap(DataOutputStream dataOutputStream, Map<String, Long> map) throws IOException {
        int size = map.size();
        dataOutputStream.writeInt(size);
        Iterator<Map.Entry<String, Long>> it = map.entrySet().iterator();
        while (it.hasNext() && size > 0) {
            Map.Entry<String, Long> next = it.next();
            dataOutputStream.writeUTF(next.getKey());
            dataOutputStream.writeLong(next.getValue().longValue());
            size--;
        }
    }
}
