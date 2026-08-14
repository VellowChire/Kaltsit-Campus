package com.tmall.campus.p1499ui.widget.community;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AICategoryInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JP\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/AICategoryInfo;", "", "id", "", "name", "", "bubbleTextList", "", "floatingText", RemoteMessageConst.Notification.ICON, "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getBubbleTextList", "()Ljava/util/List;", "getFloatingText", "()Ljava/lang/String;", "getIcon", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/ui/widget/community/AICategoryInfo;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AICategoryInfo {

    @Nullable
    private final List<String> bubbleTextList;

    @Nullable
    private final String floatingText;

    @Nullable
    private final String icon;

    @Nullable
    private final Long id;

    @Nullable
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AICategoryInfo copy$default(AICategoryInfo aICategoryInfo, Long l, String str, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = aICategoryInfo.id;
        }
        if ((i & 2) != 0) {
            str = aICategoryInfo.name;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            list = aICategoryInfo.bubbleTextList;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            str2 = aICategoryInfo.floatingText;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = aICategoryInfo.icon;
        }
        return aICategoryInfo.copy(l, str4, list2, str5, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<String> component3() {
        return this.bubbleTextList;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFloatingText() {
        return this.floatingText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final AICategoryInfo copy(@Nullable Long id, @Nullable String name, @Nullable List<String> bubbleTextList, @Nullable String floatingText, @Nullable String icon) {
        return new AICategoryInfo(id, name, bubbleTextList, floatingText, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AICategoryInfo)) {
            return false;
        }
        AICategoryInfo aICategoryInfo = (AICategoryInfo) other;
        return Intrinsics.areEqual(this.id, aICategoryInfo.id) && Intrinsics.areEqual(this.name, aICategoryInfo.name) && Intrinsics.areEqual(this.bubbleTextList, aICategoryInfo.bubbleTextList) && Intrinsics.areEqual(this.floatingText, aICategoryInfo.floatingText) && Intrinsics.areEqual(this.icon, aICategoryInfo.icon);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.bubbleTextList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.floatingText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AICategoryInfo(id=" + this.id + ", name=" + this.name + ", bubbleTextList=" + this.bubbleTextList + ", floatingText=" + this.floatingText + ", icon=" + this.icon + DinamicTokenizer.TokenRPR;
    }

    public AICategoryInfo(@Nullable Long l, @Nullable String str, @Nullable List<String> list, @Nullable String str2, @Nullable String str3) {
        this.id = l;
        this.name = str;
        this.bubbleTextList = list;
        this.floatingText = str2;
        this.icon = str3;
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<String> getBubbleTextList() {
        return this.bubbleTextList;
    }

    @Nullable
    public final String getFloatingText() {
        return this.floatingText;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }
}
