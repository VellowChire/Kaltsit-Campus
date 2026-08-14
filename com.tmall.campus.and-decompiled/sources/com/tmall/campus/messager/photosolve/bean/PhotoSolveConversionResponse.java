package com.tmall.campus.messager.photosolve.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.DXTemplateStorageManager;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveConversion.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fJ!\u0010\u0016\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J`\u0010\u001b\u001a\u00020\u00002 \b\u0002\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R)\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveConversionResponse;", "", "data", "Ljava/util/ArrayList;", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveConversion;", "Lkotlin/collections/ArrayList;", "totalNum", "", "templateUrl", "templateVersion", "", DXTemplateStorageManager.CONFIG_KEY_TEMPLATE_NAME, "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getData", "()Ljava/util/ArrayList;", "getTemplateName", "()Ljava/lang/String;", "getTemplateUrl", "getTemplateVersion", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTotalNum", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveConversionResponse;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PhotoSolveConversionResponse {

    @Nullable
    private final ArrayList<PhotoSolveConversion> data;

    @Nullable
    private final String templateName;

    @Nullable
    private final String templateUrl;

    @Nullable
    private final Long templateVersion;

    @Nullable
    private final String totalNum;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PhotoSolveConversionResponse copy$default(PhotoSolveConversionResponse photoSolveConversionResponse, ArrayList arrayList, String str, String str2, Long l, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = photoSolveConversionResponse.data;
        }
        if ((i & 2) != 0) {
            str = photoSolveConversionResponse.totalNum;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = photoSolveConversionResponse.templateUrl;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            l = photoSolveConversionResponse.templateVersion;
        }
        Long l2 = l;
        if ((i & 16) != 0) {
            str3 = photoSolveConversionResponse.templateName;
        }
        return photoSolveConversionResponse.copy(arrayList, str4, str5, l2, str3);
    }

    @Nullable
    public final ArrayList<PhotoSolveConversion> component1() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTotalNum() {
        return this.totalNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTemplateVersion() {
        return this.templateVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTemplateName() {
        return this.templateName;
    }

    @NotNull
    public final PhotoSolveConversionResponse copy(@Nullable ArrayList<PhotoSolveConversion> data, @Nullable String totalNum, @Nullable String templateUrl, @Nullable Long templateVersion, @Nullable String templateName) {
        return new PhotoSolveConversionResponse(data, totalNum, templateUrl, templateVersion, templateName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoSolveConversionResponse)) {
            return false;
        }
        PhotoSolveConversionResponse photoSolveConversionResponse = (PhotoSolveConversionResponse) other;
        return Intrinsics.areEqual(this.data, photoSolveConversionResponse.data) && Intrinsics.areEqual(this.totalNum, photoSolveConversionResponse.totalNum) && Intrinsics.areEqual(this.templateUrl, photoSolveConversionResponse.templateUrl) && Intrinsics.areEqual(this.templateVersion, photoSolveConversionResponse.templateVersion) && Intrinsics.areEqual(this.templateName, photoSolveConversionResponse.templateName);
    }

    public int hashCode() {
        ArrayList<PhotoSolveConversion> arrayList = this.data;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        String str = this.totalNum;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.templateUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.templateVersion;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.templateName;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotoSolveConversionResponse(data=" + this.data + ", totalNum=" + this.totalNum + ", templateUrl=" + this.templateUrl + ", templateVersion=" + this.templateVersion + ", templateName=" + this.templateName + DinamicTokenizer.TokenRPR;
    }

    public PhotoSolveConversionResponse(@Nullable ArrayList<PhotoSolveConversion> arrayList, @Nullable String str, @Nullable String str2, @Nullable Long l, @Nullable String str3) {
        this.data = arrayList;
        this.totalNum = str;
        this.templateUrl = str2;
        this.templateVersion = l;
        this.templateName = str3;
    }

    @Nullable
    public final ArrayList<PhotoSolveConversion> getData() {
        return this.data;
    }

    @Nullable
    public final String getTotalNum() {
        return this.totalNum;
    }

    @Nullable
    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    @Nullable
    public final Long getTemplateVersion() {
        return this.templateVersion;
    }

    @Nullable
    public final String getTemplateName() {
        return this.templateName;
    }
}
