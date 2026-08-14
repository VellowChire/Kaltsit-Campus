package com.tmall.campus.community.portrait.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MyAITaskList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B+\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ:\u0010\u0012\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0019\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "Landroid/os/Parcelable;", "failStyleCountList", "", "Lcom/tmall/campus/community/portrait/bean/MyAITaskList$FailStyle;", "failTaskCount", "", "successTaskCount", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getFailStyleCountList", "()Ljava/util/List;", "getFailTaskCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSuccessTaskCount", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "FailStyle", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MyAITaskList implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MyAITaskList> CREATOR = new Creator();

    @Nullable
    private final List<FailStyle> failStyleCountList;

    @Nullable
    private final Integer failTaskCount;

    @Nullable
    private final Integer successTaskCount;

    /* JADX INFO: compiled from: MyAITaskList.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<MyAITaskList> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final MyAITaskList createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readInt() == 0 ? null : FailStyle.CREATOR.createFromParcel(parcel));
                }
            }
            return new MyAITaskList(arrayList, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final MyAITaskList[] newArray(int i) {
            return new MyAITaskList[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyAITaskList copy$default(MyAITaskList myAITaskList, List list, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = myAITaskList.failStyleCountList;
        }
        if ((i & 2) != 0) {
            num = myAITaskList.failTaskCount;
        }
        if ((i & 4) != 0) {
            num2 = myAITaskList.successTaskCount;
        }
        return myAITaskList.copy(list, num, num2);
    }

    @Nullable
    public final List<FailStyle> component1() {
        return this.failStyleCountList;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getFailTaskCount() {
        return this.failTaskCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSuccessTaskCount() {
        return this.successTaskCount;
    }

    @NotNull
    public final MyAITaskList copy(@Nullable List<FailStyle> failStyleCountList, @Nullable Integer failTaskCount, @Nullable Integer successTaskCount) {
        return new MyAITaskList(failStyleCountList, failTaskCount, successTaskCount);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyAITaskList)) {
            return false;
        }
        MyAITaskList myAITaskList = (MyAITaskList) other;
        return Intrinsics.areEqual(this.failStyleCountList, myAITaskList.failStyleCountList) && Intrinsics.areEqual(this.failTaskCount, myAITaskList.failTaskCount) && Intrinsics.areEqual(this.successTaskCount, myAITaskList.successTaskCount);
    }

    public int hashCode() {
        List<FailStyle> list = this.failStyleCountList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.failTaskCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.successTaskCount;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MyAITaskList(failStyleCountList=" + this.failStyleCountList + ", failTaskCount=" + this.failTaskCount + ", successTaskCount=" + this.successTaskCount + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        List<FailStyle> list = this.failStyleCountList;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (FailStyle failStyle : list) {
                if (failStyle == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    failStyle.writeToParcel(parcel, flags);
                }
            }
        }
        Integer num = this.failTaskCount;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.successTaskCount;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
    }

    public MyAITaskList(@Nullable List<FailStyle> list, @Nullable Integer num, @Nullable Integer num2) {
        this.failStyleCountList = list;
        this.failTaskCount = num;
        this.successTaskCount = num2;
    }

    @Nullable
    public final List<FailStyle> getFailStyleCountList() {
        return this.failStyleCountList;
    }

    @Nullable
    public final Integer getFailTaskCount() {
        return this.failTaskCount;
    }

    @Nullable
    public final Integer getSuccessTaskCount() {
        return this.successTaskCount;
    }

    /* JADX INFO: compiled from: MyAITaskList.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/MyAITaskList$FailStyle;", "Landroid/os/Parcelable;", "styleId", "", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStyleId", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tmall/campus/community/portrait/bean/MyAITaskList$FailStyle;", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class FailStyle implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<FailStyle> CREATOR = new Creator();

        @Nullable
        private final Integer count;

        @Nullable
        private final Integer styleId;

        /* JADX INFO: compiled from: MyAITaskList.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<FailStyle> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final FailStyle createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new FailStyle(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final FailStyle[] newArray(int i) {
                return new FailStyle[i];
            }
        }

        public static /* synthetic */ FailStyle copy$default(FailStyle failStyle, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = failStyle.styleId;
            }
            if ((i & 2) != 0) {
                num2 = failStyle.count;
            }
            return failStyle.copy(num, num2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getStyleId() {
            return this.styleId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCount() {
            return this.count;
        }

        @NotNull
        public final FailStyle copy(@Nullable Integer styleId, @Nullable Integer count) {
            return new FailStyle(styleId, count);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailStyle)) {
                return false;
            }
            FailStyle failStyle = (FailStyle) other;
            return Intrinsics.areEqual(this.styleId, failStyle.styleId) && Intrinsics.areEqual(this.count, failStyle.count);
        }

        public int hashCode() {
            Integer num = this.styleId;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.count;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FailStyle(styleId=" + this.styleId + ", count=" + this.count + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            Integer num = this.styleId;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            Integer num2 = this.count;
            if (num2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num2.intValue());
            }
        }

        public FailStyle(@Nullable Integer num, @Nullable Integer num2) {
            this.styleId = num;
            this.count = num2;
        }

        @Nullable
        public final Integer getStyleId() {
            return this.styleId;
        }

        @Nullable
        public final Integer getCount() {
            return this.count;
        }
    }
}
