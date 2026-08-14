package com.tmall.campus.p1499ui.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WidgetType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005HÖ\u0001j\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/WidgetType;", "", "Landroid/os/Parcelable;", "(Ljava/lang/String;I)V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AI_ASSISTANT_SMALL", "AI_ASSISTANT_MEDIUM", "AI_FORTUNE_TELLING", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WidgetType implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WidgetType[] $VALUES;

    @NotNull
    public static final Parcelable.Creator<WidgetType> CREATOR;
    public static final WidgetType AI_ASSISTANT_SMALL = new WidgetType("AI_ASSISTANT_SMALL", 0);
    public static final WidgetType AI_ASSISTANT_MEDIUM = new WidgetType("AI_ASSISTANT_MEDIUM", 1);
    public static final WidgetType AI_FORTUNE_TELLING = new WidgetType("AI_FORTUNE_TELLING", 2);

    private static final /* synthetic */ WidgetType[] $values() {
        return new WidgetType[]{AI_ASSISTANT_SMALL, AI_ASSISTANT_MEDIUM, AI_FORTUNE_TELLING};
    }

    @NotNull
    public static EnumEntries<WidgetType> getEntries() {
        return $ENTRIES;
    }

    public static WidgetType valueOf(String str) {
        return (WidgetType) Enum.valueOf(WidgetType.class, str);
    }

    public static WidgetType[] values() {
        return (WidgetType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(name());
    }

    private WidgetType(String str, int i) {
    }

    static {
        WidgetType[] widgetTypeArr$values = $values();
        $VALUES = widgetTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(widgetTypeArr$values);
        CREATOR = new Parcelable.Creator<WidgetType>() { // from class: com.tmall.campus.ui.bean.WidgetType.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final WidgetType createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return WidgetType.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final WidgetType[] newArray(int i) {
                return new WidgetType[i];
            }
        };
    }
}
