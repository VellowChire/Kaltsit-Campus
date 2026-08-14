package com.tmall.campus.course.menu;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseMenuBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0007HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/course/menu/CourseMenuBean;", "", "src", "", "title", "", "isHasNew", "", "(ILjava/lang/String;Z)V", "()Z", "setHasNew", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CourseMenuBean {
    private boolean isHasNew;

    @JvmField
    public final int src;

    @JvmField
    @NotNull
    public final String title;

    public static /* synthetic */ CourseMenuBean copy$default(CourseMenuBean courseMenuBean, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = courseMenuBean.src;
        }
        if ((i2 & 2) != 0) {
            str = courseMenuBean.title;
        }
        if ((i2 & 4) != 0) {
            z = courseMenuBean.isHasNew;
        }
        return courseMenuBean.copy(i, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSrc() {
        return this.src;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsHasNew() {
        return this.isHasNew;
    }

    @NotNull
    public final CourseMenuBean copy(int src, @NotNull String title, boolean isHasNew) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new CourseMenuBean(src, title, isHasNew);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseMenuBean)) {
            return false;
        }
        CourseMenuBean courseMenuBean = (CourseMenuBean) other;
        return this.src == courseMenuBean.src && Intrinsics.areEqual(this.title, courseMenuBean.title) && this.isHasNew == courseMenuBean.isHasNew;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.src) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.isHasNew);
    }

    @NotNull
    public String toString() {
        return "CourseMenuBean(src=" + this.src + ", title=" + this.title + ", isHasNew=" + this.isHasNew + DinamicTokenizer.TokenRPR;
    }

    public CourseMenuBean(int i, @NotNull String title, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.src = i;
        this.title = title;
        this.isHasNew = z;
    }

    public final boolean isHasNew() {
        return this.isHasNew;
    }

    public final void setHasNew(boolean z) {
        this.isHasNew = z;
    }
}
