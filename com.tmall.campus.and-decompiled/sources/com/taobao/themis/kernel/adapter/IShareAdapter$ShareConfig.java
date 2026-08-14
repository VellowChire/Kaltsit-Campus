package com.taobao.themis.kernel.adapter;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IShareAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class IShareAdapter$ShareConfig {

    @NotNull
    public final String businessId;

    @Nullable
    public String desc;

    @Nullable
    public Map<String, ? extends Object> extendParams;

    @Nullable
    public String imageUrl;

    @Nullable
    public ArrayList<String> targets;

    @Nullable
    public Map<String, ? extends Object> templateParams;

    @Nullable
    public String title;

    @NotNull
    public final String url;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IShareAdapter$ShareConfig)) {
            return false;
        }
        IShareAdapter$ShareConfig iShareAdapter$ShareConfig = (IShareAdapter$ShareConfig) obj;
        return Intrinsics.areEqual(this.businessId, iShareAdapter$ShareConfig.businessId) && Intrinsics.areEqual(this.url, iShareAdapter$ShareConfig.url) && Intrinsics.areEqual(this.title, iShareAdapter$ShareConfig.title) && Intrinsics.areEqual(this.desc, iShareAdapter$ShareConfig.desc) && Intrinsics.areEqual(this.imageUrl, iShareAdapter$ShareConfig.imageUrl) && Intrinsics.areEqual(this.templateParams, iShareAdapter$ShareConfig.templateParams) && Intrinsics.areEqual(this.extendParams, iShareAdapter$ShareConfig.extendParams) && Intrinsics.areEqual(this.targets, iShareAdapter$ShareConfig.targets);
    }

    public int hashCode() {
        int iHashCode = ((this.businessId.hashCode() * 31) + this.url.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.desc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, ? extends Object> map = this.templateParams;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.extendParams;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        ArrayList<String> arrayList = this.targets;
        return iHashCode6 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShareConfig(businessId=" + this.businessId + ", url=" + this.url + ", title=" + ((Object) this.title) + ", desc=" + ((Object) this.desc) + ", imageUrl=" + ((Object) this.imageUrl) + ", templateParams=" + this.templateParams + ", extendParams=" + this.extendParams + ", targets=" + this.targets + DinamicTokenizer.TokenRPR;
    }

    public IShareAdapter$ShareConfig(@NotNull String businessId, @NotNull String url, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, ? extends Object> map, @Nullable Map<String, ? extends Object> map2, @Nullable ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(url, "url");
        this.businessId = businessId;
        this.url = url;
        this.title = str;
        this.desc = str2;
        this.imageUrl = str3;
        this.templateParams = map;
        this.extendParams = map2;
        this.targets = arrayList;
    }

    public /* synthetic */ IShareAdapter$ShareConfig(String str, String str2, String str3, String str4, String str5, Map map, Map map2, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : map2, (i & 128) != 0 ? null : arrayList);
    }
}
