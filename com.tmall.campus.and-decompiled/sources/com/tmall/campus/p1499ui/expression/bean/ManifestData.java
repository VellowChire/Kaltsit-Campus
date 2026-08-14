package com.tmall.campus.p1499ui.expression.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001e\u0010\u0004\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0010\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u0007HÆ\u0003J7\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032 \b\u0002\u0010\u0004\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR)\u0010\u0004\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005j\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ui/expression/bean/ManifestData;", "Ljava/io/Serializable;", "appVersion", "", "stickers", "Ljava/util/ArrayList;", "Lcom/tmall/campus/ui/expression/bean/ExpressionManifest;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getAppVersion", "()Ljava/lang/String;", "setAppVersion", "(Ljava/lang/String;)V", "getStickers", "()Ljava/util/ArrayList;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ManifestData implements Serializable {

    @Nullable
    private String appVersion;

    @Nullable
    private final ArrayList<ExpressionManifest> stickers;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManifestData copy$default(ManifestData manifestData, String str, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = manifestData.appVersion;
        }
        if ((i & 2) != 0) {
            arrayList = manifestData.stickers;
        }
        return manifestData.copy(str, arrayList);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Nullable
    public final ArrayList<ExpressionManifest> component2() {
        return this.stickers;
    }

    @NotNull
    public final ManifestData copy(@Nullable String appVersion, @Nullable ArrayList<ExpressionManifest> stickers) {
        return new ManifestData(appVersion, stickers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestData)) {
            return false;
        }
        ManifestData manifestData = (ManifestData) other;
        return Intrinsics.areEqual(this.appVersion, manifestData.appVersion) && Intrinsics.areEqual(this.stickers, manifestData.stickers);
    }

    public int hashCode() {
        String str = this.appVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<ExpressionManifest> arrayList = this.stickers;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ManifestData(appVersion=" + this.appVersion + ", stickers=" + this.stickers + DinamicTokenizer.TokenRPR;
    }

    public ManifestData(@Nullable String str, @Nullable ArrayList<ExpressionManifest> arrayList) {
        this.appVersion = str;
        this.stickers = arrayList;
    }

    @Nullable
    public final String getAppVersion() {
        return this.appVersion;
    }

    public final void setAppVersion(@Nullable String str) {
        this.appVersion = str;
    }

    @Nullable
    public final ArrayList<ExpressionManifest> getStickers() {
        return this.stickers;
    }
}
