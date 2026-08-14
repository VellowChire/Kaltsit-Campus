package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSRequestUriHost implements Serializable {
    private static final long serialVersionUID = -1405508321877208981L;
    public String domain;
    public String host;
    public DPSRequestScene scene;
    public DPSRequestUriType type;

    public DPSRequestUriHost(DPSRequestScene dPSRequestScene, DPSRequestUriType dPSRequestUriType, String str, String str2) {
        this.scene = DPSRequestScene.SCENE_BACKUP_ADDRESS;
        this.type = DPSRequestUriType.REQUEST_URI_UDP;
        if (dPSRequestScene != null) {
            this.scene = dPSRequestScene;
        }
        if (dPSRequestUriType != null) {
            this.type = dPSRequestUriType;
        }
        this.host = str;
        this.domain = str2;
    }

    public DPSRequestUriHost() {
        this.scene = DPSRequestScene.SCENE_BACKUP_ADDRESS;
        this.type = DPSRequestUriType.REQUEST_URI_UDP;
    }

    public DPSRequestScene getScene() {
        return this.scene;
    }

    public DPSRequestUriType getType() {
        return this.type;
    }

    public String getHost() {
        return this.host;
    }

    public String getDomain() {
        return this.domain;
    }

    public String toString() {
        return "DPSRequestUriHost{scene=" + this.scene + SymbolExpUtil.SYMBOL_COMMA + "type=" + this.type + SymbolExpUtil.SYMBOL_COMMA + "host=" + this.host + SymbolExpUtil.SYMBOL_COMMA + "domain=" + this.domain + C3781i.f5608d;
    }
}
