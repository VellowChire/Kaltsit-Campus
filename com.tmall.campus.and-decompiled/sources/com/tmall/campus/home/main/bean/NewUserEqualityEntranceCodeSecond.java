package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewUserEqualityEntranceCodeSecond.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond;", "", "moduleName", "", "newUserEquityEntrance", "Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond$NewUserEquityEntrance;", "(Ljava/lang/String;Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond$NewUserEquityEntrance;)V", "getModuleName", "()Ljava/lang/String;", "getNewUserEquityEntrance", "()Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond$NewUserEquityEntrance;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "Data", "NewUserEquityEntrance", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class NewUserEqualityEntranceCodeSecond {

    @Nullable
    private final String moduleName;

    @Nullable
    private final NewUserEquityEntrance newUserEquityEntrance;

    public static /* synthetic */ NewUserEqualityEntranceCodeSecond copy$default(NewUserEqualityEntranceCodeSecond newUserEqualityEntranceCodeSecond, String str, NewUserEquityEntrance newUserEquityEntrance, int i, Object obj) {
        if ((i & 1) != 0) {
            str = newUserEqualityEntranceCodeSecond.moduleName;
        }
        if ((i & 2) != 0) {
            newUserEquityEntrance = newUserEqualityEntranceCodeSecond.newUserEquityEntrance;
        }
        return newUserEqualityEntranceCodeSecond.copy(str, newUserEquityEntrance);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NewUserEquityEntrance getNewUserEquityEntrance() {
        return this.newUserEquityEntrance;
    }

    @NotNull
    public final NewUserEqualityEntranceCodeSecond copy(@Nullable String moduleName, @JSONField(name = "new-user-equity-entrance") @Nullable NewUserEquityEntrance newUserEquityEntrance) {
        return new NewUserEqualityEntranceCodeSecond(moduleName, newUserEquityEntrance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewUserEqualityEntranceCodeSecond)) {
            return false;
        }
        NewUserEqualityEntranceCodeSecond newUserEqualityEntranceCodeSecond = (NewUserEqualityEntranceCodeSecond) other;
        return Intrinsics.areEqual(this.moduleName, newUserEqualityEntranceCodeSecond.moduleName) && Intrinsics.areEqual(this.newUserEquityEntrance, newUserEqualityEntranceCodeSecond.newUserEquityEntrance);
    }

    public int hashCode() {
        String str = this.moduleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        NewUserEquityEntrance newUserEquityEntrance = this.newUserEquityEntrance;
        return iHashCode + (newUserEquityEntrance != null ? newUserEquityEntrance.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NewUserEqualityEntranceCodeSecond(moduleName=" + this.moduleName + ", newUserEquityEntrance=" + this.newUserEquityEntrance + DinamicTokenizer.TokenRPR;
    }

    public NewUserEqualityEntranceCodeSecond(@Nullable String str, @JSONField(name = "new-user-equity-entrance") @Nullable NewUserEquityEntrance newUserEquityEntrance) {
        this.moduleName = str;
        this.newUserEquityEntrance = newUserEquityEntrance;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final NewUserEquityEntrance getNewUserEquityEntrance() {
        return this.newUserEquityEntrance;
    }

    /* JADX INFO: compiled from: NewUserEqualityEntranceCodeSecond.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond$NewUserEquityEntrance;", "", "data", "Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond$Data;", "(Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond$Data;)V", "getData", "()Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond$Data;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class NewUserEquityEntrance {

        @Nullable
        private final Data data;

        public static /* synthetic */ NewUserEquityEntrance copy$default(NewUserEquityEntrance newUserEquityEntrance, Data data, int i, Object obj) {
            if ((i & 1) != 0) {
                data = newUserEquityEntrance.data;
            }
            return newUserEquityEntrance.copy(data);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Data getData() {
            return this.data;
        }

        @NotNull
        public final NewUserEquityEntrance copy(@Nullable Data data) {
            return new NewUserEquityEntrance(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewUserEquityEntrance) && Intrinsics.areEqual(this.data, ((NewUserEquityEntrance) other).data);
        }

        public int hashCode() {
            Data data = this.data;
            if (data == null) {
                return 0;
            }
            return data.hashCode();
        }

        @NotNull
        public String toString() {
            return "NewUserEquityEntrance(data=" + this.data + DinamicTokenizer.TokenRPR;
        }

        public NewUserEquityEntrance(@Nullable Data data) {
            this.data = data;
        }

        @Nullable
        public final Data getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: NewUserEqualityEntranceCodeSecond.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond$Data;", "", "imgUrl", "", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getImgUrl", "()Ljava/lang/String;", "getJumpUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Data {

        @Nullable
        private final String imgUrl;

        @Nullable
        private final String jumpUrl;

        public static /* synthetic */ Data copy$default(Data data, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = data.imgUrl;
            }
            if ((i & 2) != 0) {
                str2 = data.jumpUrl;
            }
            return data.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImgUrl() {
            return this.imgUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final Data copy(@Nullable String imgUrl, @Nullable String jumpUrl) {
            return new Data(imgUrl, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.areEqual(this.imgUrl, data.imgUrl) && Intrinsics.areEqual(this.jumpUrl, data.jumpUrl);
        }

        public int hashCode() {
            String str = this.imgUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Data(imgUrl=" + this.imgUrl + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public Data(@Nullable String str, @Nullable String str2) {
            this.imgUrl = str;
            this.jumpUrl = str2;
        }

        @Nullable
        public final String getImgUrl() {
            return this.imgUrl;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }
}
