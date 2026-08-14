package com.alipay.android.phone.mobilesdk.socketcraft.monitor;

import com.alipay.android.phone.mobilesdk.socketcraft.api.DefaultWebSocketClient;
import com.alipay.android.phone.mobilesdk.socketcraft.platform.monitor.MonitorPrinterFactory;
import com.alipay.android.phone.mobilesdk.socketcraft.util.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class MonitorHelper {
    private SimpleStatistical simpleStatistical;
    private DefaultWebSocketClient webSocketClient;

    public MonitorHelper(DefaultWebSocketClient defaultWebSocketClient) {
        this.webSocketClient = defaultWebSocketClient;
    }

    public void printConnMonitorLog() {
        getSimpleStatistical().endConnAllTime = System.currentTimeMillis();
        MonitorModel monitorModelCreateMonitorModel = createMonitorModel(MonitorItemConstants.WS_MONITOR_TITLE_CONN);
        monitorModelCreateMonitorModel.appendDnsTime(String.valueOf(getSimpleStatistical().dnsTime));
        monitorModelCreateMonitorModel.appendTcpTime(String.valueOf(getSimpleStatistical().tcpTime));
        monitorModelCreateMonitorModel.appendSSLTime(String.valueOf(getSimpleStatistical().sslTime));
        monitorModelCreateMonitorModel.appendWsHsTime(String.valueOf(getSimpleStatistical().wsHsTime));
        monitorModelCreateMonitorModel.appendTargetHost(getSimpleStatistical().targetHost);
        monitorModelCreateMonitorModel.appendAllTime(String.valueOf(getSimpleStatistical().getConnAllTime()));
        monitorModelCreateMonitorModel.appendResult(true);
        MonitorPrinterFactory.getInstance().print(monitorModelCreateMonitorModel);
    }

    public void printDisconnMonitorLog() {
        getSimpleStatistical().disconnectedTime = System.currentTimeMillis();
        MonitorModel monitorModelCreateMonitorModel = createMonitorModel(MonitorItemConstants.WS_MONITOR_TITLE_DISCONN);
        monitorModelCreateMonitorModel.appendDownMsgCount(String.valueOf(getSimpleStatistical().recvMsgCount));
        monitorModelCreateMonitorModel.appendDownMsgLens(String.valueOf(getSimpleStatistical().recvMsgLenArray));
        monitorModelCreateMonitorModel.appendUpMsgCount(String.valueOf(getSimpleStatistical().sendMsgCount));
        monitorModelCreateMonitorModel.appendUpMsgLens(String.valueOf(getSimpleStatistical().sendMsgLenArray));
        monitorModelCreateMonitorModel.appendLiveTime(String.valueOf(getSimpleStatistical().getLinkLiveTime()));
        MonitorPrinterFactory.getInstance().print(monitorModelCreateMonitorModel);
        this.simpleStatistical = null;
    }

    public void printErrorMonitorLog(String str, String str2) {
        MonitorModel monitorModelCreateMonitorModel = createMonitorModel("error");
        monitorModelCreateMonitorModel.appendCode(str);
        monitorModelCreateMonitorModel.appendErrMsg(str2);
        MonitorPrinterFactory.getInstance().print(monitorModelCreateMonitorModel);
    }

    public MonitorModel createMonitorModel(String str) {
        MonitorModel monitorModel = new MonitorModel();
        monitorModel.logTitle = str;
        monitorModel.appendAppId(this.webSocketClient.getBizUniqId());
        monitorModel.appendUrl(this.webSocketClient.getUrl());
        return monitorModel;
    }

    public void recordMonitorOfRecvMsg(int i) {
        SimpleStatistical simpleStatistical = getSimpleStatistical();
        simpleStatistical.recvMsgCount++;
        String str = simpleStatistical.recvMsgLenArray;
        if (str == null || str.length() <= 0) {
            simpleStatistical.recvMsgLenArray = String.valueOf(i);
            return;
        }
        simpleStatistical.recvMsgLenArray += "_" + i;
    }

    public void recordMonitorOfSndMsg(int i) {
        SimpleStatistical simpleStatistical = getSimpleStatistical();
        simpleStatistical.sendMsgCount++;
        String str = simpleStatistical.sendMsgLenArray;
        if (str == null || str.length() <= 0) {
            simpleStatistical.sendMsgLenArray = String.valueOf(i);
            return;
        }
        simpleStatistical.sendMsgLenArray += "_" + i;
    }

    public SimpleStatistical getSimpleStatistical() {
        SimpleStatistical simpleStatistical = this.simpleStatistical;
        if (simpleStatistical != null) {
            return simpleStatistical;
        }
        SimpleStatistical simpleStatistical2 = new SimpleStatistical();
        this.simpleStatistical = simpleStatistical2;
        return simpleStatistical2;
    }

    public void recordStartConnAllTime() {
        getSimpleStatistical().startConnAllTime = System.currentTimeMillis();
    }

    public void recordConnectedTime() {
        getSimpleStatistical().connectedTime = System.currentTimeMillis();
    }

    public void recordDnsTime(long j) {
        if (j <= 0) {
            return;
        }
        getSimpleStatistical().dnsTime = j;
    }

    public void recordTargetHost(String str) {
        if (StringUtils.isEmpty(str) || "null".equals(str)) {
            return;
        }
        getSimpleStatistical().targetHost = str;
    }

    public void recordTcpTime(long j) {
        if (j <= 0) {
            return;
        }
        getSimpleStatistical().tcpTime = j;
    }

    public void recordSSLTime(long j) {
        if (j <= 0) {
            return;
        }
        getSimpleStatistical().sslTime = j;
    }

    public void recordWsHsTime(long j) {
        if (j <= 0) {
            return;
        }
        getSimpleStatistical().wsHsTime = j;
    }

    public final void noteTraficConsume(DataflowMonitorModel dataflowMonitorModel) {
        MonitorPrinterFactory.getInstance().noteTraficConsume(dataflowMonitorModel);
    }
}
