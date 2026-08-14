package com.taobao.accs.p1451ut.statistics;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ReceiveMsgStat implements UTInterface {
    private static final String TAG = "ReceiveMessage";
    public String dataId;
    public String dataLen;
    public String deviceId;
    public String messageType;
    public String receiveDate;
    public String serviceId;
    public String toBzDate;
    public String userId;
    private final String PAGE_NAME = "receiveMessage";
    public boolean repeat = false;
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
                    map.put("data_id", this.dataId);
                    map.put("receive_date", this.receiveDate);
                    map.put("to_bz_date", this.toBzDate);
                    map.put("service_id", this.serviceId);
                    map.put("data_length", this.dataLen);
                    map.put("msg_type", this.messageType);
                    map.put("repeat", this.repeat ? "y" : "n");
                    map.put("user_id", this.userId);
                    UTMini.getInstance().commitEvent(66001, "receiveMessage", str, (Object) null, strValueOf, map);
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
