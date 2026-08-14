package com.alibaba.analytics.core.model;

import android.text.TextUtils;
import com.alibaba.analytics.core.logbuilder.LogAssemble;
import com.alibaba.analytics.core.logbuilder.LogPriorityMgr;
import com.alibaba.analytics.core.logbuilder.SessionTimeAndIndexMgr;
import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.Ingore;
import com.alibaba.analytics.core.p032db.annotation.TableName;
import com.alibaba.analytics.utils.Base64;
import com.alibaba.analytics.utils.RC4;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
@TableName("log")
public class Log extends Entity {

    @Column("_index")
    public String _index;

    @Ingore
    public String arg1;

    @Ingore
    public String arg2;

    @Ingore
    public String arg3;

    @Ingore
    public Map<String, String> args;

    @Column("content")
    public String content;

    @Column("eventId")
    public String eventId;

    @Ingore
    public String page;

    @Column(RemoteMessageConst.Notification.PRIORITY)
    public String priority;

    @Column("streamId")
    public String streamId;

    @Column("time")
    public String time;

    @Ingore
    public int topicId;

    public Log() {
        this.priority = "3";
        this.time = null;
        this._index = "";
        this.topicId = 0;
    }

    public Log(String str, List<String> list, String str2, Map<String, String> map) {
        this.time = null;
        this._index = "";
        this.topicId = 0;
        this.priority = str;
        this.streamId = buildStreamId(list);
        this.eventId = str2;
        this.time = String.valueOf(System.currentTimeMillis());
        SessionTimeAndIndexMgr.getInstance().putLogMap(str2, map);
        this._index = map.get(LogField.RESERVE3.toString());
        setContent(LogAssemble.assemble(map));
    }

    public Log(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        this.priority = "3";
        this.time = null;
        this._index = "";
        this.topicId = 0;
        this.eventId = str2;
        this.page = str;
        this.arg1 = str3;
        this.arg2 = str4;
        this.arg3 = str5;
        this.args = map;
        this.time = String.valueOf(System.currentTimeMillis());
        this.priority = LogPriorityMgr.getInstance().getLogLevel(str2);
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(str)) {
            map2.put(LogField.PAGE.toString(), str);
        }
        map2.put(LogField.EVENTID.toString(), str2);
        if (!TextUtils.isEmpty(str3)) {
            map2.put(LogField.ARG1.toString(), str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put(LogField.ARG2.toString(), str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            map2.put(LogField.ARG3.toString(), str5);
        }
        if (!TextUtils.isEmpty(this.time)) {
            map2.put(LogField.RECORD_TIMESTAMP.toString(), this.time);
        }
        SessionTimeAndIndexMgr.getInstance().putLogMap(str2, map2);
        this._index = (String) map2.get(LogField.RESERVE3.toString());
        setContent(LogAssemble.assemble(map2));
    }

    public String getContent() {
        try {
            byte[] bArrDecode = Base64.decode(this.content.getBytes("UTF-8"), 2);
            if (bArrDecode != null) {
                return new String(RC4.rc4(bArrDecode));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void setContent(String str) {
        if (str != null) {
            try {
                this.content = new String(Base64.encode(RC4.rc4(str.getBytes()), 2), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
    }

    public String toString() {
        return "Log [eventId=" + this.eventId + ", index=" + this._index + "]";
    }

    public final String buildStreamId(List<String> list) {
        if (list != null) {
            if (list.size() == 1) {
                return list.get(0);
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
                sb.append(list.get(i));
            }
            return sb.toString();
        }
        return "";
    }

    public int getTopicId() {
        return this.topicId;
    }

    public void setTopicId(int i) {
        this.topicId = i;
    }
}
