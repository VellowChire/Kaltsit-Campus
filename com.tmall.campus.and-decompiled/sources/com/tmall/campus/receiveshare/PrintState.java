package com.tmall.campus.receiveshare;

import com.taobao.login4android.qrcode.result.Result;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PrintState.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/PrintState;", "", "text", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "PreCheck", "PreCheckRetry", "Upload", "UploadRetry", "Encode", "EncodeRetry", "AddToList", "AddToListRetry", Result.MSG_SUCCESS, "FailFileError", "FailFileInvalid", "FailFileOversize", "FailSpaceNotEnough", "FailNotSelectCampus", "Fail", "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PrintState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrintState[] $VALUES;
    public static final PrintState Fail;
    public static final PrintState Success;

    @NotNull
    private String text;
    public static final PrintState PreCheck = new PrintState("PreCheck", 0, Resource.getString(R$string.pre_check));
    public static final PrintState PreCheckRetry = new PrintState("PreCheckRetry", 1, Resource.getString(R$string.pre_check_fail_retry));
    public static final PrintState Upload = new PrintState("Upload", 2, Resource.getString(R$string.uploading));
    public static final PrintState UploadRetry = new PrintState("UploadRetry", 3, Resource.getString(R$string.upload_fail_retry));
    public static final PrintState Encode = new PrintState("Encode", 4, Resource.getString(R$string.encoding));
    public static final PrintState EncodeRetry = new PrintState("EncodeRetry", 5, Resource.getString(R$string.encode_fail_retry));
    public static final PrintState AddToList = new PrintState("AddToList", 6, Resource.getString(R$string.adding_to_list));
    public static final PrintState AddToListRetry = new PrintState("AddToListRetry", 7, Resource.getString(R$string.add_to_list_fail_retry));
    public static final PrintState FailFileError = new PrintState("FailFileError", 9, Resource.getString(R$string.share_content_error));
    public static final PrintState FailFileInvalid = new PrintState("FailFileInvalid", 10, Resource.getString(R$string.share_content_invalid));
    public static final PrintState FailFileOversize = new PrintState("FailFileOversize", 11, Resource.getString(R$string.share_content_oversize));
    public static final PrintState FailSpaceNotEnough = new PrintState("FailSpaceNotEnough", 12, Resource.getString(R$string.space_not_enough));
    public static final PrintState FailNotSelectCampus = new PrintState("FailNotSelectCampus", 13, Resource.getString(R$string.not_select_campus));

    private static final /* synthetic */ PrintState[] $values() {
        return new PrintState[]{PreCheck, PreCheckRetry, Upload, UploadRetry, Encode, EncodeRetry, AddToList, AddToListRetry, Success, FailFileError, FailFileInvalid, FailFileOversize, FailSpaceNotEnough, FailNotSelectCampus, Fail};
    }

    @NotNull
    public static EnumEntries<PrintState> getEntries() {
        return $ENTRIES;
    }

    public static PrintState valueOf(String str) {
        return (PrintState) Enum.valueOf(PrintState.class, str);
    }

    public static PrintState[] values() {
        return (PrintState[]) $VALUES.clone();
    }

    private PrintState(String str, int i, String str2) {
        this.text = str2;
    }

    public /* synthetic */ PrintState(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 1) != 0 ? "" : str2);
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final void setText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    static {
        int i = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        Success = new PrintState(Result.MSG_SUCCESS, 8, str, i, defaultConstructorMarker);
        Fail = new PrintState("Fail", 14, str, i, defaultConstructorMarker);
        PrintState[] printStateArr$values = $values();
        $VALUES = printStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(printStateArr$values);
    }
}
