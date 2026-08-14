package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupCreateGroupConvParam implements Serializable {
    private static final long serialVersionUID = -7940541324313466734L;
    public String bizType;
    public HashMap<String, String> ctx;
    public HashMap<String, String> ext;
    public String icon;
    public HashMap<String, String> operatorExtension;
    public String operatorNick;
    public String parentId;
    public String title;
    public ArrayList<AIMGroupUserInfo> userInfos;

    public AIMGroupCreateGroupConvParam(ArrayList<AIMGroupUserInfo> arrayList, String str, String str2, String str3, HashMap<String, String> map, HashMap<String, String> map2, String str4, HashMap<String, String> map3, String str5) {
        this.userInfos = arrayList;
        this.title = str;
        this.icon = str2;
        this.bizType = str3;
        this.ext = map;
        this.ctx = map2;
        this.operatorNick = str4;
        this.operatorExtension = map3;
        this.parentId = str5;
    }

    public AIMGroupCreateGroupConvParam() {
    }

    public ArrayList<AIMGroupUserInfo> getUserInfos() {
        return this.userInfos;
    }

    public String getTitle() {
        return this.title;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getBizType() {
        return this.bizType;
    }

    public HashMap<String, String> getExt() {
        return this.ext;
    }

    public HashMap<String, String> getCtx() {
        return this.ctx;
    }

    public String getOperatorNick() {
        return this.operatorNick;
    }

    public HashMap<String, String> getOperatorExtension() {
        return this.operatorExtension;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String toString() {
        return "AIMGroupCreateGroupConvParam{userInfos=" + this.userInfos + SymbolExpUtil.SYMBOL_COMMA + "title=" + this.title + SymbolExpUtil.SYMBOL_COMMA + "icon=" + this.icon + SymbolExpUtil.SYMBOL_COMMA + "bizType=" + this.bizType + SymbolExpUtil.SYMBOL_COMMA + "ext=" + this.ext + SymbolExpUtil.SYMBOL_COMMA + "ctx=" + this.ctx + SymbolExpUtil.SYMBOL_COMMA + "operatorNick=" + this.operatorNick + SymbolExpUtil.SYMBOL_COMMA + "operatorExtension=" + this.operatorExtension + SymbolExpUtil.SYMBOL_COMMA + "parentId=" + this.parentId + C3781i.f5608d;
    }
}
