package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMediaAuthInfo implements Serializable {
    private static final long serialVersionUID = -8262078204131479109L;
    public String bizType;
    public AIMGroupAvatorMediaAuthInfo groupAvatorAuth;
    public AIMMsgMediaAuthInfo msgAuth;
    public AIMMediaAuthScene scene;

    public AIMMediaAuthInfo(AIMMediaAuthScene aIMMediaAuthScene, String str, AIMGroupAvatorMediaAuthInfo aIMGroupAvatorMediaAuthInfo, AIMMsgMediaAuthInfo aIMMsgMediaAuthInfo) {
        this.scene = AIMMediaAuthScene.MAC_UNKNOWN;
        if (aIMMediaAuthScene != null) {
            this.scene = aIMMediaAuthScene;
        }
        this.bizType = str;
        this.groupAvatorAuth = aIMGroupAvatorMediaAuthInfo;
        this.msgAuth = aIMMsgMediaAuthInfo;
    }

    public AIMMediaAuthInfo() {
        this.scene = AIMMediaAuthScene.MAC_UNKNOWN;
    }

    public AIMMediaAuthScene getScene() {
        return this.scene;
    }

    public String getBizType() {
        return this.bizType;
    }

    public AIMGroupAvatorMediaAuthInfo getGroupAvatorAuth() {
        return this.groupAvatorAuth;
    }

    public AIMMsgMediaAuthInfo getMsgAuth() {
        return this.msgAuth;
    }

    public String toString() {
        return "AIMMediaAuthInfo{scene=" + this.scene + SymbolExpUtil.SYMBOL_COMMA + "bizType=" + this.bizType + SymbolExpUtil.SYMBOL_COMMA + "groupAvatorAuth=" + this.groupAvatorAuth + SymbolExpUtil.SYMBOL_COMMA + "msgAuth=" + this.msgAuth + C3781i.f5608d;
    }
}
