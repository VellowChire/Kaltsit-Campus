package com.tmall.campus.course.beautify;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseColor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/course/beautify/CourseColor;", "", AtomString.ATOM_EXT_background, "", "text", "border", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackground", "()Ljava/lang/String;", "getBorder", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CourseColor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final CourseColor DEFAULT_GRAY = new CourseColor("#F5F5F5", "#666666", "#CCCCCC");

    @NotNull
    private static final CourseColor[] PRESET_COLORS = {new CourseColor("#E1E1FD", "#6A66D4", "#BFBDF4"), new CourseColor("#FDF6D1", "#F89707", "#F9E1A9"), new CourseColor("#FDE9EB", "#FD6D94", "#F8C1C8"), new CourseColor("#D6FBF6", "#07B3CD", "#9CE2DA"), new CourseColor("#E7FCE3", "#47C754", "#9EE09F"), new CourseColor("#FCE3D2", "#F88A6A", "#FAD0B5")};

    @NotNull
    private static final Map<String, CourseColor> colorMap = new LinkedHashMap();

    @NotNull
    private final String background;

    @NotNull
    private final String border;

    @NotNull
    private final String text;

    public static /* synthetic */ CourseColor copy$default(CourseColor courseColor, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = courseColor.background;
        }
        if ((i & 2) != 0) {
            str2 = courseColor.text;
        }
        if ((i & 4) != 0) {
            str3 = courseColor.border;
        }
        return courseColor.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBorder() {
        return this.border;
    }

    @NotNull
    public final CourseColor copy(@NotNull String background, @NotNull String text, @NotNull String border) {
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(border, "border");
        return new CourseColor(background, text, border);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseColor)) {
            return false;
        }
        CourseColor courseColor = (CourseColor) other;
        return Intrinsics.areEqual(this.background, courseColor.background) && Intrinsics.areEqual(this.text, courseColor.text) && Intrinsics.areEqual(this.border, courseColor.border);
    }

    public int hashCode() {
        return (((this.background.hashCode() * 31) + this.text.hashCode()) * 31) + this.border.hashCode();
    }

    @NotNull
    public String toString() {
        return "CourseColor(background=" + this.background + ", text=" + this.text + ", border=" + this.border + DinamicTokenizer.TokenRPR;
    }

    public CourseColor(@NotNull String background, @NotNull String text, @NotNull String border) {
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(border, "border");
        this.background = background;
        this.text = text;
        this.border = border;
    }

    @NotNull
    public final String getBackground() {
        return this.background;
    }

    @NotNull
    public final String getBorder() {
        return this.border;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: compiled from: CourseColor.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/course/beautify/CourseColor$Companion;", "", "()V", "DEFAULT_GRAY", "Lcom/tmall/campus/course/beautify/CourseColor;", "getDEFAULT_GRAY", "()Lcom/tmall/campus/course/beautify/CourseColor;", "PRESET_COLORS", "", "[Lcom/tmall/campus/course/beautify/CourseColor;", "colorMap", "", "", "getColor", "id", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CourseColor getDEFAULT_GRAY() {
            return CourseColor.DEFAULT_GRAY;
        }

        @NotNull
        public final CourseColor getColor(int id) {
            String str = "course_colors_" + id;
            CourseColor courseColor = (CourseColor) CourseColor.colorMap.get(str);
            if (courseColor != null) {
                return courseColor;
            }
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            String str2 = (String) kVPreferences.get(str, "");
            if (str2.length() > 0) {
                CourseColor courseColor2 = (CourseColor) JSON.parseObject(str2, CourseColor.class);
                Map map = CourseColor.colorMap;
                Intrinsics.checkNotNull(courseColor2);
                map.put(str, courseColor2);
                return courseColor2;
            }
            int iIntValue = ((Number) kVPreferences.get("lastRtnColor", -1)).intValue() + 1;
            CourseColor courseColor3 = CourseColor.PRESET_COLORS[iIntValue % CourseColor.PRESET_COLORS.length];
            CourseColor.colorMap.put(str, courseColor3);
            kVPreferences.put(str, JSON.toJSONString(courseColor3));
            kVPreferences.put("lastRtnColor", Integer.valueOf(iIntValue));
            return courseColor3;
        }
    }
}
