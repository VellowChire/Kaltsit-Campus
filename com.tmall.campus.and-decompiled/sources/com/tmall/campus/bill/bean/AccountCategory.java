package com.tmall.campus.bill.bean;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AccountCategory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/bill/bean/AccountCategory;", "Ljava/io/Serializable;", "result", "", "Lcom/tmall/campus/bill/bean/AccountCategory$CategoryItem;", "(Ljava/util/List;)V", "getResult", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "", "CategoryItem", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AccountCategory implements Serializable {

    @NotNull
    private final List<CategoryItem> result;

    /* JADX WARN: Multi-variable type inference failed */
    public AccountCategory() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccountCategory copy$default(AccountCategory accountCategory, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = accountCategory.result;
        }
        return accountCategory.copy(list);
    }

    @NotNull
    public final List<CategoryItem> component1() {
        return this.result;
    }

    @NotNull
    public final AccountCategory copy(@NotNull List<CategoryItem> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new AccountCategory(result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AccountCategory) && Intrinsics.areEqual(this.result, ((AccountCategory) other).result);
    }

    public int hashCode() {
        return this.result.hashCode();
    }

    @NotNull
    public String toString() {
        return "AccountCategory(result=" + this.result + DinamicTokenizer.TokenRPR;
    }

    public AccountCategory(@NotNull List<CategoryItem> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }

    public /* synthetic */ AccountCategory(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    @NotNull
    public final List<CategoryItem> getResult() {
        return this.result;
    }

    /* JADX INFO: compiled from: AccountCategory.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/bill/bean/AccountCategory$CategoryItem;", "Ljava/io/Serializable;", "billType", "", "categoryCode", "categoryName", RemoteMessageConst.Notification.ICON, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBillType", "()Ljava/lang/String;", "getCategoryCode", "getCategoryName", "getIcon", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CategoryItem implements Serializable {

        @NotNull
        private final String billType;

        @NotNull
        private final String categoryCode;

        @NotNull
        private final String categoryName;

        @NotNull
        private final String icon;

        public CategoryItem() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ CategoryItem copy$default(CategoryItem categoryItem, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = categoryItem.billType;
            }
            if ((i & 2) != 0) {
                str2 = categoryItem.categoryCode;
            }
            if ((i & 4) != 0) {
                str3 = categoryItem.categoryName;
            }
            if ((i & 8) != 0) {
                str4 = categoryItem.icon;
            }
            return categoryItem.copy(str, str2, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBillType() {
            return this.billType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCategoryCode() {
            return this.categoryCode;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCategoryName() {
            return this.categoryName;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final CategoryItem copy(@NotNull String billType, @NotNull String categoryCode, @NotNull String categoryName, @NotNull String icon) {
            Intrinsics.checkNotNullParameter(billType, "billType");
            Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new CategoryItem(billType, categoryCode, categoryName, icon);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CategoryItem)) {
                return false;
            }
            CategoryItem categoryItem = (CategoryItem) other;
            return Intrinsics.areEqual(this.billType, categoryItem.billType) && Intrinsics.areEqual(this.categoryCode, categoryItem.categoryCode) && Intrinsics.areEqual(this.categoryName, categoryItem.categoryName) && Intrinsics.areEqual(this.icon, categoryItem.icon);
        }

        public int hashCode() {
            return (((((this.billType.hashCode() * 31) + this.categoryCode.hashCode()) * 31) + this.categoryName.hashCode()) * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CategoryItem(billType=" + this.billType + ", categoryCode=" + this.categoryCode + ", categoryName=" + this.categoryName + ", icon=" + this.icon + DinamicTokenizer.TokenRPR;
        }

        public CategoryItem(@NotNull String billType, @NotNull String categoryCode, @NotNull String categoryName, @NotNull String icon) {
            Intrinsics.checkNotNullParameter(billType, "billType");
            Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.billType = billType;
            this.categoryCode = categoryCode;
            this.categoryName = categoryName;
            this.icon = icon;
        }

        public /* synthetic */ CategoryItem(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
        }

        @NotNull
        public final String getBillType() {
            return this.billType;
        }

        @NotNull
        public final String getCategoryCode() {
            return this.categoryCode;
        }

        @NotNull
        public final String getCategoryName() {
            return this.categoryName;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }
    }
}
