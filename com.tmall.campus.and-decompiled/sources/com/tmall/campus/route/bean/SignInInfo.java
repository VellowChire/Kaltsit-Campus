package com.tmall.campus.route.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SignInInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0007J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J3\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/route/bean/SignInInfo;", "", "schoolIds", "", "", "dynamicURL", "schoolTestURL", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getDynamicURL", "()Ljava/lang/String;", "getSchoolIds", "()Ljava/util/List;", "getSchoolTestURL", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SignInInfo {

    @Nullable
    private final String dynamicURL;

    @Nullable
    private final List<String> schoolIds;

    @Nullable
    private final String schoolTestURL;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SignInInfo copy$default(SignInInfo signInInfo, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = signInInfo.schoolIds;
        }
        if ((i & 2) != 0) {
            str = signInInfo.dynamicURL;
        }
        if ((i & 4) != 0) {
            str2 = signInInfo.schoolTestURL;
        }
        return signInInfo.copy(list, str, str2);
    }

    @Nullable
    public final List<String> component1() {
        return this.schoolIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicURL() {
        return this.dynamicURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSchoolTestURL() {
        return this.schoolTestURL;
    }

    @NotNull
    public final SignInInfo copy(@Nullable List<String> schoolIds, @Nullable String dynamicURL, @Nullable String schoolTestURL) {
        return new SignInInfo(schoolIds, dynamicURL, schoolTestURL);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInInfo)) {
            return false;
        }
        SignInInfo signInInfo = (SignInInfo) other;
        return Intrinsics.areEqual(this.schoolIds, signInInfo.schoolIds) && Intrinsics.areEqual(this.dynamicURL, signInInfo.dynamicURL) && Intrinsics.areEqual(this.schoolTestURL, signInInfo.schoolTestURL);
    }

    public int hashCode() {
        List<String> list = this.schoolIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.dynamicURL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.schoolTestURL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SignInInfo(schoolIds=" + this.schoolIds + ", dynamicURL=" + this.dynamicURL + ", schoolTestURL=" + this.schoolTestURL + DinamicTokenizer.TokenRPR;
    }

    public SignInInfo(@Nullable List<String> list, @Nullable String str, @Nullable String str2) {
        this.schoolIds = list;
        this.dynamicURL = str;
        this.schoolTestURL = str2;
    }

    @Nullable
    public final List<String> getSchoolIds() {
        return this.schoolIds;
    }

    @Nullable
    public final String getDynamicURL() {
        return this.dynamicURL;
    }

    @Nullable
    public final String getSchoolTestURL() {
        return this.schoolTestURL;
    }
}
