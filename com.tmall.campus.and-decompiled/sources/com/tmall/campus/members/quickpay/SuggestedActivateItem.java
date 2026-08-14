package com.tmall.campus.members.quickpay;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PayAbilityInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/members/quickpay/SuggestedActivateItem;", "", "text", "", "actionText", RemoteMessageConst.Notification.ICON, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionText", "()Ljava/lang/String;", "getIcon", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SuggestedActivateItem {

    @Nullable
    private final String actionText;

    @Nullable
    private final String icon;

    @Nullable
    private final String text;

    public static /* synthetic */ SuggestedActivateItem copy$default(SuggestedActivateItem suggestedActivateItem, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = suggestedActivateItem.text;
        }
        if ((i & 2) != 0) {
            str2 = suggestedActivateItem.actionText;
        }
        if ((i & 4) != 0) {
            str3 = suggestedActivateItem.icon;
        }
        return suggestedActivateItem.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionText() {
        return this.actionText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final SuggestedActivateItem copy(@Nullable String text, @Nullable String actionText, @Nullable String icon) {
        return new SuggestedActivateItem(text, actionText, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestedActivateItem)) {
            return false;
        }
        SuggestedActivateItem suggestedActivateItem = (SuggestedActivateItem) other;
        return Intrinsics.areEqual(this.text, suggestedActivateItem.text) && Intrinsics.areEqual(this.actionText, suggestedActivateItem.actionText) && Intrinsics.areEqual(this.icon, suggestedActivateItem.icon);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SuggestedActivateItem(text=" + this.text + ", actionText=" + this.actionText + ", icon=" + this.icon + DinamicTokenizer.TokenRPR;
    }

    public SuggestedActivateItem(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.text = str;
        this.actionText = str2;
        this.icon = str3;
    }

    @Nullable
    public final String getActionText() {
        return this.actionText;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }
}
