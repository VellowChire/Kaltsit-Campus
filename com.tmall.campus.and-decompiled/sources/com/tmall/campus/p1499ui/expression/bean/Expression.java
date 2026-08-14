package com.tmall.campus.p1499ui.expression.bean;

import androidx.annotation.Keep;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.expression.ExpressionManager;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\u0006\u0010\u0017\u001a\u00020\u0003J\u0006\u0010\u0018\u001a\u00020\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/ui/expression/bean/Expression;", "Ljava/io/Serializable;", AtomString.ATOM_EXT_cover, "", "name", LiveConfigKey.ORIGIN, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCover", "()Ljava/lang/String;", "getName", "getOrigin", "packageCode", "getPackageCode", "setPackageCode", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "getCoverPath", "getOriginPath", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class Expression implements Serializable {

    @Nullable
    private final String cover;

    @Nullable
    private final String name;

    @Nullable
    private final String origin;

    @Nullable
    private String packageCode;

    public static /* synthetic */ Expression copy$default(Expression expression, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = expression.cover;
        }
        if ((i & 2) != 0) {
            str2 = expression.name;
        }
        if ((i & 4) != 0) {
            str3 = expression.origin;
        }
        return expression.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    public final Expression copy(@Nullable String cover, @Nullable String name, @Nullable String origin) {
        return new Expression(cover, name, origin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Expression)) {
            return false;
        }
        Expression expression = (Expression) other;
        return Intrinsics.areEqual(this.cover, expression.cover) && Intrinsics.areEqual(this.name, expression.name) && Intrinsics.areEqual(this.origin, expression.origin);
    }

    public int hashCode() {
        String str = this.cover;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.origin;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Expression(cover=" + this.cover + ", name=" + this.name + ", origin=" + this.origin + DinamicTokenizer.TokenRPR;
    }

    public Expression(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.cover = str;
        this.name = str2;
        this.origin = str3;
    }

    @Nullable
    public final String getCover() {
        return this.cover;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getOrigin() {
        return this.origin;
    }

    @Nullable
    public final String getPackageCode() {
        return this.packageCode;
    }

    public final void setPackageCode(@Nullable String str) {
        this.packageCode = str;
    }

    @NotNull
    public final String getCoverPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(ExpressionManager.INSTANCE.getExpressionPath());
        sb.append(DXTemplateNamePathUtil.DIR);
        String str = this.packageCode;
        if (str == null) {
            str = "default";
        }
        sb.append(str);
        sb.append(DXTemplateNamePathUtil.DIR);
        sb.append(this.cover);
        return sb.toString();
    }

    @NotNull
    public final String getOriginPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(ExpressionManager.INSTANCE.getExpressionPath());
        sb.append(DXTemplateNamePathUtil.DIR);
        String str = this.packageCode;
        if (str == null) {
            str = "default";
        }
        sb.append(str);
        sb.append(DXTemplateNamePathUtil.DIR);
        sb.append(this.origin);
        return sb.toString();
    }
}
