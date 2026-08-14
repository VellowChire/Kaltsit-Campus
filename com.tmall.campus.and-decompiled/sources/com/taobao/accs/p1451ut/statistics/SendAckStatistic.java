package com.taobao.accs.p1451ut.statistics;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class SendAckStatistic implements UTInterface {
    private static final String TAG = "accs.SendAckStatistic";
    public String dataId;
    public String deviceId;
    public String failReason;
    public String sendTime;
    public String serviceId;
    public String sessionId;
    private final String PAGE_NAME = "sendAck";
    private boolean isCommitted = false;

    @Override // com.taobao.accs.p1451ut.statistics.UTInterface
    public void commitUT() {
        String str;
        String strValueOf;
        Throwable th;
        if (this.isCommitted) {
            return;
        }
        this.isCommitted = true;
        HashMap map = new HashMap();
        try {
            str = this.deviceId;
            try {
                strValueOf = String.valueOf(221);
                try {
                    map.put("device_id", this.deviceId);
                    map.put("session_id", this.sessionId);
                    map.put("data_id", this.dataId);
                    map.put("ack_date", this.sendTime);
                    map.put("service_id", this.serviceId);
                    map.put("fail_reasons", this.failReason);
                    UTMini.getInstance().commitEvent(66001, "sendAck", str, (Object) null, strValueOf, map);
                } catch (Throwable th2) {
                    th = th2;
                    ALog.m78454d(TAG, UTMini.getCommitInfo(66001, str, (String) null, strValueOf, map) + TextNode.PADDING_TEXT + th.toString(), new Object[0]);
                }
            } catch (Throwable th3) {
                th = th3;
                strValueOf = null;
                th = th;
                ALog.m78454d(TAG, UTMini.getCommitInfo(66001, str, (String) null, strValueOf, map) + TextNode.PADDING_TEXT + th.toString(), new Object[0]);
            }
        } catch (Throwable th4) {
            th = th4;
            str = null;
            strValueOf = null;
        }
    }
}
