package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.ImageBannerInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewUserEqualityEntranceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode;", "", "moduleName", "", "newUserEqualityResourceCode", "Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEqualityResourceCode;", "(Ljava/lang/String;Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEqualityResourceCode;)V", "getModuleName", "()Ljava/lang/String;", "getNewUserEqualityResourceCode", "()Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEqualityResourceCode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "NewUserEqualityEntrance", "NewUserEqualityResourceCode", "NewUserEquityEntranceCode", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class NewUserEqualityEntranceCode {

    @Nullable
    private final String moduleName;

    @Nullable
    private final NewUserEqualityResourceCode newUserEqualityResourceCode;

    public static /* synthetic */ NewUserEqualityEntranceCode copy$default(NewUserEqualityEntranceCode newUserEqualityEntranceCode, String str, NewUserEqualityResourceCode newUserEqualityResourceCode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newUserEqualityEntranceCode.moduleName;
        }
        if ((i & 2) != 0) {
            newUserEqualityResourceCode = newUserEqualityEntranceCode.newUserEqualityResourceCode;
        }
        return newUserEqualityEntranceCode.copy(str, newUserEqualityResourceCode);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NewUserEqualityResourceCode getNewUserEqualityResourceCode() {
        return this.newUserEqualityResourceCode;
    }

    @NotNull
    public final NewUserEqualityEntranceCode copy(@Nullable String moduleName, @JSONField(name = "new-user-equity-entrance") @Nullable NewUserEqualityResourceCode newUserEqualityResourceCode) {
        return new NewUserEqualityEntranceCode(moduleName, newUserEqualityResourceCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewUserEqualityEntranceCode)) {
            return false;
        }
        NewUserEqualityEntranceCode newUserEqualityEntranceCode = (NewUserEqualityEntranceCode) other;
        return Intrinsics.areEqual(this.moduleName, newUserEqualityEntranceCode.moduleName) && Intrinsics.areEqual(this.newUserEqualityResourceCode, newUserEqualityEntranceCode.newUserEqualityResourceCode);
    }

    public int hashCode() {
        String str = this.moduleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        NewUserEqualityResourceCode newUserEqualityResourceCode = this.newUserEqualityResourceCode;
        return iHashCode + (newUserEqualityResourceCode != null ? newUserEqualityResourceCode.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NewUserEqualityEntranceCode(moduleName=" + this.moduleName + ", newUserEqualityResourceCode=" + this.newUserEqualityResourceCode + DinamicTokenizer.TokenRPR;
    }

    public NewUserEqualityEntranceCode(@Nullable String str, @JSONField(name = "new-user-equity-entrance") @Nullable NewUserEqualityResourceCode newUserEqualityResourceCode) {
        this.moduleName = str;
        this.newUserEqualityResourceCode = newUserEqualityResourceCode;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final NewUserEqualityResourceCode getNewUserEqualityResourceCode() {
        return this.newUserEqualityResourceCode;
    }

    /* JADX INFO: compiled from: NewUserEqualityEntranceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEqualityResourceCode;", "", "data", "", "Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEquityEntranceCode;", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class NewUserEqualityResourceCode {

        @Nullable
        private final List<NewUserEquityEntranceCode> data;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NewUserEqualityResourceCode copy$default(NewUserEqualityResourceCode newUserEqualityResourceCode, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = newUserEqualityResourceCode.data;
            }
            return newUserEqualityResourceCode.copy(list);
        }

        @Nullable
        public final List<NewUserEquityEntranceCode> component1() {
            return this.data;
        }

        @NotNull
        public final NewUserEqualityResourceCode copy(@Nullable List<NewUserEquityEntranceCode> data) {
            return new NewUserEqualityResourceCode(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewUserEqualityResourceCode) && Intrinsics.areEqual(this.data, ((NewUserEqualityResourceCode) other).data);
        }

        public int hashCode() {
            List<NewUserEquityEntranceCode> list = this.data;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "NewUserEqualityResourceCode(data=" + this.data + DinamicTokenizer.TokenRPR;
        }

        public NewUserEqualityResourceCode(@Nullable List<NewUserEquityEntranceCode> list) {
            this.data = list;
        }

        @Nullable
        public final List<NewUserEquityEntranceCode> getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: NewUserEqualityEntranceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEquityEntranceCode;", "", "newUserEquityEntrance", "Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEqualityEntrance;", "(Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEqualityEntrance;)V", "getNewUserEquityEntrance", "()Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEqualityEntrance;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class NewUserEquityEntranceCode {

        @Nullable
        private final NewUserEqualityEntrance newUserEquityEntrance;

        public static /* synthetic */ NewUserEquityEntranceCode copy$default(NewUserEquityEntranceCode newUserEquityEntranceCode, NewUserEqualityEntrance newUserEqualityEntrance, int i, Object obj) {
            if ((i & 1) != 0) {
                newUserEqualityEntrance = newUserEquityEntranceCode.newUserEquityEntrance;
            }
            return newUserEquityEntranceCode.copy(newUserEqualityEntrance);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NewUserEqualityEntrance getNewUserEquityEntrance() {
            return this.newUserEquityEntrance;
        }

        @NotNull
        public final NewUserEquityEntranceCode copy(@Nullable NewUserEqualityEntrance newUserEquityEntrance) {
            return new NewUserEquityEntranceCode(newUserEquityEntrance);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewUserEquityEntranceCode) && Intrinsics.areEqual(this.newUserEquityEntrance, ((NewUserEquityEntranceCode) other).newUserEquityEntrance);
        }

        public int hashCode() {
            NewUserEqualityEntrance newUserEqualityEntrance = this.newUserEquityEntrance;
            if (newUserEqualityEntrance == null) {
                return 0;
            }
            return newUserEqualityEntrance.hashCode();
        }

        @NotNull
        public String toString() {
            return "NewUserEquityEntranceCode(newUserEquityEntrance=" + this.newUserEquityEntrance + DinamicTokenizer.TokenRPR;
        }

        public NewUserEquityEntranceCode(@Nullable NewUserEqualityEntrance newUserEqualityEntrance) {
            this.newUserEquityEntrance = newUserEqualityEntrance;
        }

        @Nullable
        public final NewUserEqualityEntrance getNewUserEquityEntrance() {
            return this.newUserEquityEntrance;
        }
    }

    /* JADX INFO: compiled from: NewUserEqualityEntranceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode$NewUserEqualityEntrance;", "", "data", "", "Lcom/tmall/campus/ui/bean/ImageBannerInfo;", "carouselTime", "", "carousel", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getCarousel", "()Ljava/lang/String;", "getCarouselTime", "getData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class NewUserEqualityEntrance {

        @Nullable
        private final String carousel;

        @Nullable
        private final String carouselTime;

        @Nullable
        private final List<ImageBannerInfo> data;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NewUserEqualityEntrance copy$default(NewUserEqualityEntrance newUserEqualityEntrance, List list, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = newUserEqualityEntrance.data;
            }
            if ((i & 2) != 0) {
                str = newUserEqualityEntrance.carouselTime;
            }
            if ((i & 4) != 0) {
                str2 = newUserEqualityEntrance.carousel;
            }
            return newUserEqualityEntrance.copy(list, str, str2);
        }

        @Nullable
        public final List<ImageBannerInfo> component1() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCarouselTime() {
            return this.carouselTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCarousel() {
            return this.carousel;
        }

        @NotNull
        public final NewUserEqualityEntrance copy(@Nullable List<ImageBannerInfo> data, @Nullable String carouselTime, @Nullable String carousel) {
            return new NewUserEqualityEntrance(data, carouselTime, carousel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewUserEqualityEntrance)) {
                return false;
            }
            NewUserEqualityEntrance newUserEqualityEntrance = (NewUserEqualityEntrance) other;
            return Intrinsics.areEqual(this.data, newUserEqualityEntrance.data) && Intrinsics.areEqual(this.carouselTime, newUserEqualityEntrance.carouselTime) && Intrinsics.areEqual(this.carousel, newUserEqualityEntrance.carousel);
        }

        public int hashCode() {
            List<ImageBannerInfo> list = this.data;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.carouselTime;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.carousel;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NewUserEqualityEntrance(data=" + this.data + ", carouselTime=" + this.carouselTime + ", carousel=" + this.carousel + DinamicTokenizer.TokenRPR;
        }

        public NewUserEqualityEntrance(@Nullable List<ImageBannerInfo> list, @Nullable String str, @Nullable String str2) {
            this.data = list;
            this.carouselTime = str;
            this.carousel = str2;
        }

        @Nullable
        public final List<ImageBannerInfo> getData() {
            return this.data;
        }

        @Nullable
        public final String getCarouselTime() {
            return this.carouselTime;
        }

        @Nullable
        public final String getCarousel() {
            return this.carousel;
        }
    }
}
