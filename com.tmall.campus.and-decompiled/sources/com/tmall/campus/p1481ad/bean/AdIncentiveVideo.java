package com.tmall.campus.p1481ad.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdIncentiveVideo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0006\u0010\u0011\u001a\u00020\rJ\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdIncentiveVideo;", "", "type", "", "source", "(Ljava/lang/String;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isValid", AtomString.ATOM_toString, "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AdIncentiveVideo {

    @Nullable
    private final String source;

    @Nullable
    private final String type;

    public static /* synthetic */ AdIncentiveVideo copy$default(AdIncentiveVideo adIncentiveVideo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adIncentiveVideo.type;
        }
        if ((i & 2) != 0) {
            str2 = adIncentiveVideo.source;
        }
        return adIncentiveVideo.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final AdIncentiveVideo copy(@Nullable String type, @Nullable String source) {
        return new AdIncentiveVideo(type, source);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdIncentiveVideo)) {
            return false;
        }
        AdIncentiveVideo adIncentiveVideo = (AdIncentiveVideo) other;
        return Intrinsics.areEqual(this.type, adIncentiveVideo.type) && Intrinsics.areEqual(this.source, adIncentiveVideo.source);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.source;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdIncentiveVideo(type=" + this.type + ", source=" + this.source + DinamicTokenizer.TokenRPR;
    }

    public AdIncentiveVideo(@Nullable String str, @Nullable String str2) {
        this.type = str;
        this.source = str2;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getSource() {
        return this.source;
    }

    public final boolean isValid() {
        String str;
        String str2 = this.type;
        return (str2 == null || str2.length() == 0 || (str = this.source) == null || str.length() == 0) ? false : true;
    }
}
