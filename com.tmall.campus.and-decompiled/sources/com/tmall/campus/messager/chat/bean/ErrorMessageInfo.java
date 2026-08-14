package com.tmall.campus.messager.chat.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ErrorMessageInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "", "code", "", "text", "", "key", "action", "color", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getCode", "()I", "getColor", "getKey", "getText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ErrorMessageInfo {

    @NotNull
    public static final String KEY = "errorMessage";

    @Nullable
    private final String action;
    private final int code;

    @Nullable
    private final String color;

    @Nullable
    private final String key;

    @NotNull
    private final String text;

    public static /* synthetic */ ErrorMessageInfo copy$default(ErrorMessageInfo errorMessageInfo, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = errorMessageInfo.code;
        }
        if ((i2 & 2) != 0) {
            str = errorMessageInfo.text;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = errorMessageInfo.key;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = errorMessageInfo.action;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = errorMessageInfo.color;
        }
        return errorMessageInfo.copy(i, str5, str6, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final ErrorMessageInfo copy(int code, @NotNull String text, @Nullable String key, @Nullable String action, @Nullable String color) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new ErrorMessageInfo(code, text, key, action, color);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorMessageInfo)) {
            return false;
        }
        ErrorMessageInfo errorMessageInfo = (ErrorMessageInfo) other;
        return this.code == errorMessageInfo.code && Intrinsics.areEqual(this.text, errorMessageInfo.text) && Intrinsics.areEqual(this.key, errorMessageInfo.key) && Intrinsics.areEqual(this.action, errorMessageInfo.action) && Intrinsics.areEqual(this.color, errorMessageInfo.color);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.code) * 31) + this.text.hashCode()) * 31;
        String str = this.key;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.action;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.color;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorMessageInfo(code=" + this.code + ", text=" + this.text + ", key=" + this.key + ", action=" + this.action + ", color=" + this.color + DinamicTokenizer.TokenRPR;
    }

    public ErrorMessageInfo(int i, @NotNull String text, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.code = i;
        this.text = text;
        this.key = str;
        this.action = str2;
        this.color = str3;
    }

    public /* synthetic */ ErrorMessageInfo(int i, String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }
}
