package com.tmall.campus.asr.nui;

import androidx.annotation.Keep;
import com.alibaba.idst.nui.AsrResult;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.asr.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusASRResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/asr/nui/CampusASRResult;", "", "isSuccess", "", "text", "", "(ZLjava/lang/String;)V", "()Z", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "Companion", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CampusASRResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isSuccess;

    @Nullable
    private final String text;

    public /* synthetic */ CampusASRResult(boolean z, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str);
    }

    public static /* synthetic */ CampusASRResult copy$default(CampusASRResult campusASRResult, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = campusASRResult.isSuccess;
        }
        if ((i & 2) != 0) {
            str = campusASRResult.text;
        }
        return campusASRResult.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final CampusASRResult copy(boolean isSuccess, @Nullable String text) {
        return new CampusASRResult(isSuccess, text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CampusASRResult)) {
            return false;
        }
        CampusASRResult campusASRResult = (CampusASRResult) other;
        return this.isSuccess == campusASRResult.isSuccess && Intrinsics.areEqual(this.text, campusASRResult.text);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSuccess) * 31;
        String str = this.text;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "CampusASRResult(isSuccess=" + this.isSuccess + ", text=" + this.text + DinamicTokenizer.TokenRPR;
    }

    private CampusASRResult(boolean z, String str) {
        this.isSuccess = z;
        this.text = str;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    /* JADX INFO: compiled from: CampusASRResult.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/asr/nui/CampusASRResult$Companion;", "", "()V", "createFail", "Lcom/tmall/campus/asr/nui/CampusASRResult;", "createSuccess", "asrResult", "Lcom/alibaba/idst/nui/AsrResult;", "campus_asr_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CampusASRResult createSuccess(@NotNull AsrResult asrResult) {
            Intrinsics.checkNotNullParameter(asrResult, "asrResult");
            return new CampusASRResult(true, Utils.INSTANCE.getFullText(asrResult), null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final CampusASRResult createFail() {
            return new CampusASRResult(false, null, 0 == true ? 1 : 0);
        }
    }
}
