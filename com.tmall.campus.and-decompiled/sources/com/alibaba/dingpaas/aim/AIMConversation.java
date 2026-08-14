package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMConversation implements Serializable {
    private static final long serialVersionUID = 1736021554596790066L;
    public ArrayList<DPSUserId> admins;
    public String bizType;
    public String cid;
    public long createdAt;
    public String draft;
    public HashMap<String, String> extension;
    public boolean hasLastMsg;
    public String icon;
    public long joinTime;
    public AIMMessage lastMsg;
    public HashMap<String, String> localExtension;
    public int memberCount;
    public int memberLimit;
    public ArrayList<AIMGroupPermission> memberPermissions;
    public long modifyTime;
    public boolean muteNotification;
    public DPSUserId ownerUid;
    public String parentId;
    public boolean readReceiptsEnabled;
    public int redPoint;
    public boolean silenceAll;
    public long silencedEndtime;
    public AIMGroupSilencedStatus silencedStatus;
    public AIMConvStatus status;
    public String title;
    public long topRank;
    public AIMConvType type;
    public HashMap<String, String> userExtension;
    public ArrayList<DPSUserId> userids;
    public HashMap<String, ArrayList<String>> utags;

    public AIMConversation(String str, AIMConvType aIMConvType, String str2, AIMConvStatus aIMConvStatus, ArrayList<DPSUserId> arrayList, long j, long j2, int i, String str3, boolean z, long j3, HashMap<String, String> map, HashMap<String, String> map2, HashMap<String, String> map3, boolean z2, AIMMessage aIMMessage, long j4, DPSUserId dPSUserId, String str4, String str5, int i2, int i3, boolean z3, AIMGroupSilencedStatus aIMGroupSilencedStatus, long j5, ArrayList<DPSUserId> arrayList2, ArrayList<AIMGroupPermission> arrayList3, HashMap<String, ArrayList<String>> map4, String str6, boolean z4) {
        this.type = AIMConvType.CONV_TYPE_UNKNOW;
        this.status = AIMConvStatus.CONV_STATUS_UNKNOW;
        this.createdAt = 0L;
        this.modifyTime = 0L;
        this.redPoint = 0;
        this.muteNotification = false;
        this.topRank = 0L;
        this.hasLastMsg = false;
        this.joinTime = 0L;
        this.memberCount = 0;
        this.memberLimit = 0;
        this.silenceAll = false;
        this.silencedStatus = AIMGroupSilencedStatus.GROUP_SILENCE_STATUS_NORMAL;
        this.silencedEndtime = 0L;
        this.readReceiptsEnabled = true;
        this.cid = str;
        if (aIMConvType != null) {
            this.type = aIMConvType;
        }
        this.bizType = str2;
        if (aIMConvStatus != null) {
            this.status = aIMConvStatus;
        }
        this.userids = arrayList;
        this.createdAt = j;
        this.modifyTime = j2;
        this.redPoint = i;
        this.draft = str3;
        this.muteNotification = z;
        this.topRank = j3;
        this.extension = map;
        this.userExtension = map2;
        this.localExtension = map3;
        this.hasLastMsg = z2;
        this.lastMsg = aIMMessage;
        this.joinTime = j4;
        this.ownerUid = dPSUserId;
        this.title = str4;
        this.icon = str5;
        this.memberCount = i2;
        this.memberLimit = i3;
        this.silenceAll = z3;
        if (aIMGroupSilencedStatus != null) {
            this.silencedStatus = aIMGroupSilencedStatus;
        }
        this.silencedEndtime = j5;
        this.admins = arrayList2;
        this.memberPermissions = arrayList3;
        this.utags = map4;
        this.parentId = str6;
        this.readReceiptsEnabled = z4;
    }

    public AIMConversation() {
        this.type = AIMConvType.CONV_TYPE_UNKNOW;
        this.status = AIMConvStatus.CONV_STATUS_UNKNOW;
        this.createdAt = 0L;
        this.modifyTime = 0L;
        this.redPoint = 0;
        this.muteNotification = false;
        this.topRank = 0L;
        this.hasLastMsg = false;
        this.joinTime = 0L;
        this.memberCount = 0;
        this.memberLimit = 0;
        this.silenceAll = false;
        this.silencedStatus = AIMGroupSilencedStatus.GROUP_SILENCE_STATUS_NORMAL;
        this.silencedEndtime = 0L;
        this.readReceiptsEnabled = true;
    }

    public String getCid() {
        return this.cid;
    }

    public AIMConvType getType() {
        return this.type;
    }

    public String getBizType() {
        return this.bizType;
    }

    public AIMConvStatus getStatus() {
        return this.status;
    }

    public ArrayList<DPSUserId> getUserids() {
        return this.userids;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public long getModifyTime() {
        return this.modifyTime;
    }

    public int getRedPoint() {
        return this.redPoint;
    }

    public String getDraft() {
        return this.draft;
    }

    public boolean getMuteNotification() {
        return this.muteNotification;
    }

    public long getTopRank() {
        return this.topRank;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public HashMap<String, String> getUserExtension() {
        return this.userExtension;
    }

    public HashMap<String, String> getLocalExtension() {
        return this.localExtension;
    }

    public boolean getHasLastMsg() {
        return this.hasLastMsg;
    }

    public AIMMessage getLastMsg() {
        return this.lastMsg;
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public DPSUserId getOwnerUid() {
        return this.ownerUid;
    }

    public String getTitle() {
        return this.title;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getMemberCount() {
        return this.memberCount;
    }

    public int getMemberLimit() {
        return this.memberLimit;
    }

    public boolean getSilenceAll() {
        return this.silenceAll;
    }

    public AIMGroupSilencedStatus getSilencedStatus() {
        return this.silencedStatus;
    }

    public long getSilencedEndtime() {
        return this.silencedEndtime;
    }

    public ArrayList<DPSUserId> getAdmins() {
        return this.admins;
    }

    public ArrayList<AIMGroupPermission> getMemberPermissions() {
        return this.memberPermissions;
    }

    public HashMap<String, ArrayList<String>> getUtags() {
        return this.utags;
    }

    public String getParentId() {
        return this.parentId;
    }

    public boolean getReadReceiptsEnabled() {
        return this.readReceiptsEnabled;
    }

    public String toString() {
        return "AIMConversation{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "type=" + this.type + SymbolExpUtil.SYMBOL_COMMA + "bizType=" + this.bizType + SymbolExpUtil.SYMBOL_COMMA + "status=" + this.status + SymbolExpUtil.SYMBOL_COMMA + "userids=" + this.userids + SymbolExpUtil.SYMBOL_COMMA + "createdAt=" + this.createdAt + SymbolExpUtil.SYMBOL_COMMA + "modifyTime=" + this.modifyTime + SymbolExpUtil.SYMBOL_COMMA + "redPoint=" + this.redPoint + SymbolExpUtil.SYMBOL_COMMA + "draft=" + this.draft + SymbolExpUtil.SYMBOL_COMMA + "muteNotification=" + this.muteNotification + SymbolExpUtil.SYMBOL_COMMA + "topRank=" + this.topRank + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + SymbolExpUtil.SYMBOL_COMMA + "userExtension=" + this.userExtension + SymbolExpUtil.SYMBOL_COMMA + "localExtension=" + this.localExtension + SymbolExpUtil.SYMBOL_COMMA + "hasLastMsg=" + this.hasLastMsg + SymbolExpUtil.SYMBOL_COMMA + "lastMsg=" + this.lastMsg + SymbolExpUtil.SYMBOL_COMMA + "joinTime=" + this.joinTime + SymbolExpUtil.SYMBOL_COMMA + "ownerUid=" + this.ownerUid + SymbolExpUtil.SYMBOL_COMMA + "title=" + this.title + SymbolExpUtil.SYMBOL_COMMA + "icon=" + this.icon + SymbolExpUtil.SYMBOL_COMMA + "memberCount=" + this.memberCount + SymbolExpUtil.SYMBOL_COMMA + "memberLimit=" + this.memberLimit + SymbolExpUtil.SYMBOL_COMMA + "silenceAll=" + this.silenceAll + SymbolExpUtil.SYMBOL_COMMA + "silencedStatus=" + this.silencedStatus + SymbolExpUtil.SYMBOL_COMMA + "silencedEndtime=" + this.silencedEndtime + SymbolExpUtil.SYMBOL_COMMA + "admins=" + this.admins + SymbolExpUtil.SYMBOL_COMMA + "memberPermissions=" + this.memberPermissions + SymbolExpUtil.SYMBOL_COMMA + "utags=" + this.utags + SymbolExpUtil.SYMBOL_COMMA + "parentId=" + this.parentId + SymbolExpUtil.SYMBOL_COMMA + "readReceiptsEnabled=" + this.readReceiptsEnabled + C3781i.f5608d;
    }
}
