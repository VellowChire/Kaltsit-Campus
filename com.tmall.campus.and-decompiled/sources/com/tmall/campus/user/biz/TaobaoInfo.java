package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TaobaoInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/user/biz/TaobaoInfo;", "", "taoBaoNickName", "", "(Ljava/lang/String;)V", "getTaoBaoNickName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TaobaoInfo {

    @Nullable
    private final String taoBaoNickName;

    public static /* synthetic */ TaobaoInfo copy$default(TaobaoInfo taobaoInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = taobaoInfo.taoBaoNickName;
        }
        return taobaoInfo.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaoBaoNickName() {
        return this.taoBaoNickName;
    }

    @NotNull
    public final TaobaoInfo copy(@Nullable String taoBaoNickName) {
        return new TaobaoInfo(taoBaoNickName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TaobaoInfo) && Intrinsics.areEqual(this.taoBaoNickName, ((TaobaoInfo) other).taoBaoNickName);
    }

    public int hashCode() {
        String str = this.taoBaoNickName;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "TaobaoInfo(taoBaoNickName=" + this.taoBaoNickName + DinamicTokenizer.TokenRPR;
    }

    public TaobaoInfo(@Nullable String str) {
        this.taoBaoNickName = str;
    }

    @Nullable
    public final String getTaoBaoNickName() {
        return this.taoBaoNickName;
    }
}
