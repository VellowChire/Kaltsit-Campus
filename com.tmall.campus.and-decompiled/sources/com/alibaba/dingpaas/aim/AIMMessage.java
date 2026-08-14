package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMessage implements Serializable {
    private static final long serialVersionUID = 1076301845270087925L;
    public AIMMsgBizInfo bizInfo;
    public String cid;
    public AIMMsgContent content;
    public long createdAt;
    public AIMMsgDisplayStyle displayStyle;
    public HashMap<String, String> extension;
    public boolean isDelete;
    public boolean isDisableRead;
    public boolean isLocal;
    public boolean isRead;
    public boolean isRecall;
    public HashMap<String, String> localExtension;
    public String localid;
    public String mid;
    public AIMMsgRecallFeature recallFeature;
    public int receiverCount;
    public ArrayList<DPSUserId> receivers;
    public DPSUserId sender;
    public long senderTag;
    public AIMMsgSendStatus status;
    public int unreadCount;
    public HashMap<String, String> userExtension;

    public AIMMessage(String str, String str2, String str3, DPSUserId dPSUserId, long j, long j2, int i, int i2, ArrayList<DPSUserId> arrayList, boolean z, HashMap<String, String> map, HashMap<String, String> map2, HashMap<String, String> map3, AIMMsgContent aIMMsgContent, AIMMsgSendStatus aIMMsgSendStatus, boolean z2, boolean z3, boolean z4, boolean z5, AIMMsgBizInfo aIMMsgBizInfo, AIMMsgDisplayStyle aIMMsgDisplayStyle, AIMMsgRecallFeature aIMMsgRecallFeature) {
        this.senderTag = 0L;
        this.createdAt = -1L;
        this.unreadCount = -1;
        this.receiverCount = -1;
        this.isRead = false;
        this.status = AIMMsgSendStatus.SEND_STATUS_UNKNOWN;
        this.isDelete = false;
        this.isRecall = false;
        this.isDisableRead = false;
        this.isLocal = false;
        this.displayStyle = AIMMsgDisplayStyle.DISPLAY_STYLE_USER;
        this.cid = str;
        this.mid = str2;
        this.localid = str3;
        this.sender = dPSUserId;
        this.senderTag = j;
        this.createdAt = j2;
        this.unreadCount = i;
        this.receiverCount = i2;
        this.receivers = arrayList;
        this.isRead = z;
        this.extension = map;
        this.localExtension = map2;
        this.userExtension = map3;
        this.content = aIMMsgContent;
        if (aIMMsgSendStatus != null) {
            this.status = aIMMsgSendStatus;
        }
        this.isDelete = z2;
        this.isRecall = z3;
        this.isDisableRead = z4;
        this.isLocal = z5;
        this.bizInfo = aIMMsgBizInfo;
        if (aIMMsgDisplayStyle != null) {
            this.displayStyle = aIMMsgDisplayStyle;
        }
        this.recallFeature = aIMMsgRecallFeature;
    }

    public AIMMessage() {
        this.senderTag = 0L;
        this.createdAt = -1L;
        this.unreadCount = -1;
        this.receiverCount = -1;
        this.isRead = false;
        this.status = AIMMsgSendStatus.SEND_STATUS_UNKNOWN;
        this.isDelete = false;
        this.isRecall = false;
        this.isDisableRead = false;
        this.isLocal = false;
        this.displayStyle = AIMMsgDisplayStyle.DISPLAY_STYLE_USER;
    }

    public String getCid() {
        return this.cid;
    }

    public String getMid() {
        return this.mid;
    }

    public String getLocalid() {
        return this.localid;
    }

    public DPSUserId getSender() {
        return this.sender;
    }

    public long getSenderTag() {
        return this.senderTag;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }

    public int getReceiverCount() {
        return this.receiverCount;
    }

    public ArrayList<DPSUserId> getReceivers() {
        return this.receivers;
    }

    public boolean getIsRead() {
        return this.isRead;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public HashMap<String, String> getLocalExtension() {
        return this.localExtension;
    }

    public HashMap<String, String> getUserExtension() {
        return this.userExtension;
    }

    public AIMMsgContent getContent() {
        return this.content;
    }

    public AIMMsgSendStatus getStatus() {
        return this.status;
    }

    public boolean getIsDelete() {
        return this.isDelete;
    }

    public boolean getIsRecall() {
        return this.isRecall;
    }

    public boolean getIsDisableRead() {
        return this.isDisableRead;
    }

    public boolean getIsLocal() {
        return this.isLocal;
    }

    public AIMMsgBizInfo getBizInfo() {
        return this.bizInfo;
    }

    public AIMMsgDisplayStyle getDisplayStyle() {
        return this.displayStyle;
    }

    public AIMMsgRecallFeature getRecallFeature() {
        return this.recallFeature;
    }

    public String toString() {
        return "AIMMessage{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "mid=" + this.mid + SymbolExpUtil.SYMBOL_COMMA + "localid=" + this.localid + SymbolExpUtil.SYMBOL_COMMA + "sender=" + this.sender + SymbolExpUtil.SYMBOL_COMMA + "senderTag=" + this.senderTag + SymbolExpUtil.SYMBOL_COMMA + "createdAt=" + this.createdAt + SymbolExpUtil.SYMBOL_COMMA + "unreadCount=" + this.unreadCount + SymbolExpUtil.SYMBOL_COMMA + "receiverCount=" + this.receiverCount + SymbolExpUtil.SYMBOL_COMMA + "receivers=" + this.receivers + SymbolExpUtil.SYMBOL_COMMA + "isRead=" + this.isRead + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + SymbolExpUtil.SYMBOL_COMMA + "localExtension=" + this.localExtension + SymbolExpUtil.SYMBOL_COMMA + "userExtension=" + this.userExtension + SymbolExpUtil.SYMBOL_COMMA + "content=" + this.content + SymbolExpUtil.SYMBOL_COMMA + "status=" + this.status + SymbolExpUtil.SYMBOL_COMMA + "isDelete=" + this.isDelete + SymbolExpUtil.SYMBOL_COMMA + "isRecall=" + this.isRecall + SymbolExpUtil.SYMBOL_COMMA + "isDisableRead=" + this.isDisableRead + SymbolExpUtil.SYMBOL_COMMA + "isLocal=" + this.isLocal + SymbolExpUtil.SYMBOL_COMMA + "bizInfo=" + this.bizInfo + SymbolExpUtil.SYMBOL_COMMA + "displayStyle=" + this.displayStyle + SymbolExpUtil.SYMBOL_COMMA + "recallFeature=" + this.recallFeature + C3781i.f5608d;
    }
}
