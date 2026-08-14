package com.taobao.monitor.adapter.network;

import com.alibaba.motu.tbrest.SendService;
import com.taobao.monitor.common.ThreadUtils;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.logger.Logger;
import com.taobao.monitor.network.INetworkSender;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TBRestSender implements INetworkSender {
    public final Integer eventId = 61004;
    public final String arg1 = "AliHAMonitor";
    public final String host = null;
    public boolean hasDiskData = true;
    public ILiteDb senderDb = new SenderLiteDb();

    @Override // com.taobao.monitor.network.INetworkSender
    public void send(final String str, final String str2, boolean z) {
        DataLoggerUtils.log("TBRestSender", str, str2);
        if (DynamicConstants.needUpdateData && !z) {
            ThreadUtils.start(new Runnable() { // from class: com.taobao.monitor.adapter.network.TBRestSender.1
                @Override // java.lang.Runnable
                public void run() {
                    int i = 0;
                    boolean zSendApmContent = false;
                    while (true) {
                        int i2 = i + 1;
                        if (i >= 2) {
                            break;
                        }
                        try {
                            zSendApmContent = TBRestSender.this.sendApmContent(str, str2);
                            if (zSendApmContent) {
                                break;
                            } else {
                                i = i2;
                            }
                        } catch (Throwable th) {
                            Logger.throwException(th);
                            return;
                        }
                    }
                    if (!zSendApmContent) {
                        TBRestSender.this.save2Disk(str, str2);
                        TBRestSender.this.hasDiskData = true;
                    }
                    if (zSendApmContent && TBRestSender.this.hasDiskData) {
                        TBRestSender.this.tryLastFailedSend();
                        TBRestSender.this.hasDiskData = false;
                    }
                }
            });
        }
    }

    public final boolean sendApmContent(String str, String str2) {
        return SendService.getInstance().sendRequest(this.host, System.currentTimeMillis(), null, this.eventId.intValue(), "AliHAMonitor", str2, str, null).booleanValue();
    }

    public final void tryLastFailedSend() {
        List<String> listSelect = this.senderDb.select();
        if (listSelect != null) {
            for (String str : listSelect) {
                if (str != null) {
                    String[] strArrSplit = str.split("HA_APM_______HA_APM");
                    if (strArrSplit.length >= 2) {
                        sendApmContent(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        }
        this.senderDb.delete();
    }

    public final void save2Disk(String str, String str2) {
        this.senderDb.insert(str + "HA_APM_______HA_APM" + str2);
    }
}
