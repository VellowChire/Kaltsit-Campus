package com.tmall.campus.p1490dx.base;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.tmall.campus.apicenter.bean.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DxResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/dx/base/DxResponse;", "", "template", "Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "data", "Lcom/alibaba/fastjson/JSONObject;", TLogEventConst.PARAM_ERR_CODE, "Lcom/tmall/campus/apicenter/bean/ErrorCode;", "(Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;Lcom/alibaba/fastjson/JSONObject;Lcom/tmall/campus/apicenter/bean/ErrorCode;)V", "getData", "()Lcom/alibaba/fastjson/JSONObject;", "getErrCode", "()Lcom/tmall/campus/apicenter/bean/ErrorCode;", "getTemplate", "()Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class DxResponse {

    @Nullable
    private final JSONObject data;

    @Nullable
    private final ErrorCode errCode;

    @Nullable
    private final DXTemplateItem template;

    public static /* synthetic */ DxResponse copy$default(DxResponse dxResponse, DXTemplateItem dXTemplateItem, JSONObject jSONObject, ErrorCode errorCode, int i, Object obj) {
        if ((i & 1) != 0) {
            dXTemplateItem = dxResponse.template;
        }
        if ((i & 2) != 0) {
            jSONObject = dxResponse.data;
        }
        if ((i & 4) != 0) {
            errorCode = dxResponse.errCode;
        }
        return dxResponse.copy(dXTemplateItem, jSONObject, errorCode);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DXTemplateItem getTemplate() {
        return this.template;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JSONObject getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ErrorCode getErrCode() {
        return this.errCode;
    }

    @NotNull
    public final DxResponse copy(@Nullable DXTemplateItem template, @Nullable JSONObject data, @Nullable ErrorCode errCode) {
        return new DxResponse(template, data, errCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DxResponse)) {
            return false;
        }
        DxResponse dxResponse = (DxResponse) other;
        return Intrinsics.areEqual(this.template, dxResponse.template) && Intrinsics.areEqual(this.data, dxResponse.data) && this.errCode == dxResponse.errCode;
    }

    public int hashCode() {
        DXTemplateItem dXTemplateItem = this.template;
        int iHashCode = (dXTemplateItem == null ? 0 : dXTemplateItem.hashCode()) * 31;
        JSONObject jSONObject = this.data;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        ErrorCode errorCode = this.errCode;
        return iHashCode2 + (errorCode != null ? errorCode.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DxResponse(template=" + this.template + ", data=" + this.data + ", errCode=" + this.errCode + DinamicTokenizer.TokenRPR;
    }

    public DxResponse(@Nullable DXTemplateItem dXTemplateItem, @Nullable JSONObject jSONObject, @Nullable ErrorCode errorCode) {
        this.template = dXTemplateItem;
        this.data = jSONObject;
        this.errCode = errorCode;
    }

    public /* synthetic */ DxResponse(DXTemplateItem dXTemplateItem, JSONObject jSONObject, ErrorCode errorCode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dXTemplateItem, jSONObject, (i & 4) != 0 ? null : errorCode);
    }

    @Nullable
    public final DXTemplateItem getTemplate() {
        return this.template;
    }

    @Nullable
    public final JSONObject getData() {
        return this.data;
    }

    @Nullable
    public final ErrorCode getErrCode() {
        return this.errCode;
    }
}
