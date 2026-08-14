package com.tmall.campus.profile.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileRecyclerItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "", "type", "", "data", "(ILjava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "getType", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ProfileRecyclerItem {

    @Nullable
    private final Object data;
    private final int type;

    public static /* synthetic */ ProfileRecyclerItem copy$default(ProfileRecyclerItem profileRecyclerItem, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = profileRecyclerItem.type;
        }
        if ((i2 & 2) != 0) {
            obj = profileRecyclerItem.data;
        }
        return profileRecyclerItem.copy(i, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    @NotNull
    public final ProfileRecyclerItem copy(int type, @Nullable Object data) {
        return new ProfileRecyclerItem(type, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileRecyclerItem)) {
            return false;
        }
        ProfileRecyclerItem profileRecyclerItem = (ProfileRecyclerItem) other;
        return this.type == profileRecyclerItem.type && Intrinsics.areEqual(this.data, profileRecyclerItem.data);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        Object obj = this.data;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProfileRecyclerItem(type=" + this.type + ", data=" + this.data + DinamicTokenizer.TokenRPR;
    }

    public ProfileRecyclerItem(int i, @Nullable Object obj) {
        this.type = i;
        this.data = obj;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final Object getData() {
        return this.data;
    }
}
