package com.tmall.campus.webview.mtop;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaJsbInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/webview/mtop/MegaJsbInfo;", "", MUSMonitor.MODULE_DIM_ABILITY, "", "action", WeexContainerFragment.KEY_OPTIONS, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAbility", "()Ljava/lang/String;", "setAbility", "(Ljava/lang/String;)V", "getAction", "setAction", "getOptions", "setOptions", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MegaJsbInfo {

    @Nullable
    private String ability;

    @Nullable
    private String action;

    @Nullable
    private String options;

    public static /* synthetic */ MegaJsbInfo copy$default(MegaJsbInfo megaJsbInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = megaJsbInfo.ability;
        }
        if ((i & 2) != 0) {
            str2 = megaJsbInfo.action;
        }
        if ((i & 4) != 0) {
            str3 = megaJsbInfo.options;
        }
        return megaJsbInfo.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAbility() {
        return this.ability;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOptions() {
        return this.options;
    }

    @NotNull
    public final MegaJsbInfo copy(@Nullable String ability, @Nullable String action, @Nullable String options) {
        return new MegaJsbInfo(ability, action, options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MegaJsbInfo)) {
            return false;
        }
        MegaJsbInfo megaJsbInfo = (MegaJsbInfo) other;
        return Intrinsics.areEqual(this.ability, megaJsbInfo.ability) && Intrinsics.areEqual(this.action, megaJsbInfo.action) && Intrinsics.areEqual(this.options, megaJsbInfo.options);
    }

    public int hashCode() {
        String str = this.ability;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.options;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MegaJsbInfo(ability=" + this.ability + ", action=" + this.action + ", options=" + this.options + DinamicTokenizer.TokenRPR;
    }

    public MegaJsbInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.ability = str;
        this.action = str2;
        this.options = str3;
    }

    @Nullable
    public final String getAbility() {
        return this.ability;
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final String getOptions() {
        return this.options;
    }

    public final void setAbility(@Nullable String str) {
        this.ability = str;
    }

    public final void setAction(@Nullable String str) {
        this.action = str;
    }

    public final void setOptions(@Nullable String str) {
        this.options = str;
    }
}
