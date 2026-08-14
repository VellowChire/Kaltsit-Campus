package com.taobao.accs.p1451ut.statistics;

import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class BindAppStatistic implements UTInterface {
    private static final String TAG = "BindAppStatistic";
    public String deviceId;
    public String failReason;
    public boolean ret;
    public String time;
    private final String PAGE_NAME = "BindApp";
    private boolean isCommitted = false;

    public void setFailReason(String str) {
        this.failReason = str;
    }

    public void setFailReason(int i) {
        if (i == -4) {
            setFailReason("msg too large");
            return;
        }
        if (i == -3) {
            setFailReason("service not available");
            return;
        }
        if (i == -2) {
            setFailReason("param error");
            return;
        }
        if (i == -1) {
            setFailReason("network fail");
        } else if (i != 200) {
            if (i == 300) {
                setFailReason("app not bind");
            } else {
                setFailReason(String.valueOf(i));
            }
        }
    }

    @Override // com.taobao.accs.p1451ut.statistics.UTInterface
    public void commitUT() {
        commit("BindApp");
    }

    private void commit(String str) {
        String strValueOf;
        if (this.isCommitted) {
            return;
        }
        this.isCommitted = true;
        HashMap map = new HashMap();
        String str2 = null;
        try {
            String str3 = this.deviceId;
            try {
                strValueOf = String.valueOf(221);
                try {
                    map.put("device_id", this.deviceId);
                    map.put("bind_date", this.time);
                    map.put("ret", this.ret ? "y" : "n");
                    map.put("fail_reasons", this.failReason);
                    map.put("push_token", "");
                    UTMini.getInstance().commitEvent(66001, str, str3, (Object) null, strValueOf, map);
                } catch (Throwable th) {
                    th = th;
                    str2 = str3;
                    ALog.m78454d(TAG, UTMini.getCommitInfo(66001, str2, (String) null, strValueOf, map) + TextNode.PADDING_TEXT + th.toString(), new Object[0]);
                }
            } catch (Throwable th2) {
                th = th2;
                strValueOf = null;
            }
        } catch (Throwable th3) {
            th = th3;
            strValueOf = null;
        }
    }
}
