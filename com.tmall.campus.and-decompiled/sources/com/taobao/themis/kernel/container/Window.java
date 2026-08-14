package com.taobao.themis.kernel.container;

import android.text.TextUtils;
import androidx.annotation.ColorInt;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.membercenter.security.AccountSecurityJSbridge;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.utils.JSONExt;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSJsonExtKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ContainerModel.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class Window {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    public final Boolean hideHomeIndicator;

    @Nullable
    public final Boolean hideHomeTitleArea;

    @Nullable
    public final Boolean inheritDocumentTitle;

    @Nullable
    public final Menu menu;

    @Nullable
    public Integer navBarBgColor;

    @Nullable
    public Boolean navBarHide;

    @Nullable
    public Boolean navBarImmersive;

    @Nullable
    public Theme navBarTheme;

    @Nullable
    public Orientation orientation;

    @Nullable
    public final Integer pageBgColor;

    @Nullable
    public Boolean showBackButton;

    @Nullable
    public Boolean statusBarHide;

    @Nullable
    public Boolean tabBarSafeArea;

    @Nullable
    public String title;

    @Nullable
    public Integer titleColor;

    @Nullable
    public String titleImage;

    @Nullable
    public final WindowRatioConfig windowRatioConfig;

    public Window() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    @NotNull
    public final Window copy(@Nullable String str, @Nullable String str2, @ColorInt @Nullable Integer num, @Nullable Boolean bool, @ColorInt @Nullable Integer num2, @Nullable Boolean bool2, @Nullable Theme theme, @Nullable Boolean bool3, @Nullable Boolean bool4, @ColorInt @Nullable Integer num3, @Nullable Orientation orientation, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable WindowRatioConfig windowRatioConfig, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Menu menu) {
        return new Window(str, str2, num, bool, num2, bool2, theme, bool3, bool4, num3, orientation, bool5, bool6, windowRatioConfig, bool7, bool8, menu);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Window)) {
            return false;
        }
        Window window = (Window) obj;
        return Intrinsics.areEqual(this.title, window.title) && Intrinsics.areEqual(this.titleImage, window.titleImage) && Intrinsics.areEqual(this.titleColor, window.titleColor) && Intrinsics.areEqual(this.inheritDocumentTitle, window.inheritDocumentTitle) && Intrinsics.areEqual(this.navBarBgColor, window.navBarBgColor) && Intrinsics.areEqual(this.navBarImmersive, window.navBarImmersive) && this.navBarTheme == window.navBarTheme && Intrinsics.areEqual(this.navBarHide, window.navBarHide) && Intrinsics.areEqual(this.statusBarHide, window.statusBarHide) && Intrinsics.areEqual(this.pageBgColor, window.pageBgColor) && this.orientation == window.orientation && Intrinsics.areEqual(this.hideHomeIndicator, window.hideHomeIndicator) && Intrinsics.areEqual(this.hideHomeTitleArea, window.hideHomeTitleArea) && this.windowRatioConfig == window.windowRatioConfig && Intrinsics.areEqual(this.showBackButton, window.showBackButton) && Intrinsics.areEqual(this.tabBarSafeArea, window.tabBarSafeArea) && Intrinsics.areEqual(this.menu, window.menu);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleImage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.titleColor;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.inheritDocumentTitle;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.navBarBgColor;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.navBarImmersive;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Theme theme = this.navBarTheme;
        int iHashCode7 = (iHashCode6 + (theme == null ? 0 : theme.hashCode())) * 31;
        Boolean bool3 = this.navBarHide;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.statusBarHide;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num3 = this.pageBgColor;
        int iHashCode10 = (iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Orientation orientation = this.orientation;
        int iHashCode11 = (iHashCode10 + (orientation == null ? 0 : orientation.hashCode())) * 31;
        Boolean bool5 = this.hideHomeIndicator;
        int iHashCode12 = (iHashCode11 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.hideHomeTitleArea;
        int iHashCode13 = (iHashCode12 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        WindowRatioConfig windowRatioConfig = this.windowRatioConfig;
        int iHashCode14 = (iHashCode13 + (windowRatioConfig == null ? 0 : windowRatioConfig.hashCode())) * 31;
        Boolean bool7 = this.showBackButton;
        int iHashCode15 = (iHashCode14 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.tabBarSafeArea;
        int iHashCode16 = (iHashCode15 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Menu menu = this.menu;
        return iHashCode16 + (menu != null ? menu.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Window(title=" + ((Object) this.title) + ", titleImage=" + ((Object) this.titleImage) + ", titleColor=" + this.titleColor + ", inheritDocumentTitle=" + this.inheritDocumentTitle + ", navBarBgColor=" + this.navBarBgColor + ", navBarImmersive=" + this.navBarImmersive + ", navBarTheme=" + this.navBarTheme + ", navBarHide=" + this.navBarHide + ", statusBarHide=" + this.statusBarHide + ", pageBgColor=" + this.pageBgColor + ", orientation=" + this.orientation + ", hideHomeIndicator=" + this.hideHomeIndicator + ", hideHomeTitleArea=" + this.hideHomeTitleArea + ", windowRatioConfig=" + this.windowRatioConfig + ", showBackButton=" + this.showBackButton + ", tabBarSafeArea=" + this.tabBarSafeArea + ", menu=" + this.menu + DinamicTokenizer.TokenRPR;
    }

    public Window(@Nullable String str, @Nullable String str2, @ColorInt @Nullable Integer num, @Nullable Boolean bool, @ColorInt @Nullable Integer num2, @Nullable Boolean bool2, @Nullable Theme theme, @Nullable Boolean bool3, @Nullable Boolean bool4, @ColorInt @Nullable Integer num3, @Nullable Orientation orientation, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable WindowRatioConfig windowRatioConfig, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Menu menu) {
        this.title = str;
        this.titleImage = str2;
        this.titleColor = num;
        this.inheritDocumentTitle = bool;
        this.navBarBgColor = num2;
        this.navBarImmersive = bool2;
        this.navBarTheme = theme;
        this.navBarHide = bool3;
        this.statusBarHide = bool4;
        this.pageBgColor = num3;
        this.orientation = orientation;
        this.hideHomeIndicator = bool5;
        this.hideHomeTitleArea = bool6;
        this.windowRatioConfig = windowRatioConfig;
        this.showBackButton = bool7;
        this.tabBarSafeArea = bool8;
        this.menu = menu;
    }

    public /* synthetic */ Window(String str, String str2, Integer num, Boolean bool, Integer num2, Boolean bool2, Theme theme, Boolean bool3, Boolean bool4, Integer num3, Orientation orientation, Boolean bool5, Boolean bool6, WindowRatioConfig windowRatioConfig, Boolean bool7, Boolean bool8, Menu menu, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : theme, (i & 128) != 0 ? null : bool3, (i & 256) != 0 ? null : bool4, (i & 512) != 0 ? null : num3, (i & 1024) != 0 ? null : orientation, (i & 2048) != 0 ? null : bool5, (i & 4096) != 0 ? null : bool6, (i & 8192) != 0 ? null : windowRatioConfig, (i & 16384) != 0 ? null : bool7, (i & 32768) != 0 ? null : bool8, (i & 65536) != 0 ? null : menu);
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTitleImage() {
        return this.titleImage;
    }

    @Nullable
    public final Integer getTitleColor() {
        return this.titleColor;
    }

    @Nullable
    public final Boolean getInheritDocumentTitle() {
        return this.inheritDocumentTitle;
    }

    @Nullable
    public final Integer getNavBarBgColor() {
        return this.navBarBgColor;
    }

    @Nullable
    public final Boolean getNavBarImmersive() {
        return this.navBarImmersive;
    }

    public final void setNavBarImmersive(@Nullable Boolean bool) {
        this.navBarImmersive = bool;
    }

    @Nullable
    public final Theme getNavBarTheme() {
        return this.navBarTheme;
    }

    public final void setNavBarTheme(@Nullable Theme theme) {
        this.navBarTheme = theme;
    }

    @Nullable
    public final Boolean getNavBarHide() {
        return this.navBarHide;
    }

    @Nullable
    public final Boolean getStatusBarHide() {
        return this.statusBarHide;
    }

    public final void setStatusBarHide(@Nullable Boolean bool) {
        this.statusBarHide = bool;
    }

    @Nullable
    public final Integer getPageBgColor() {
        return this.pageBgColor;
    }

    @Nullable
    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final void setOrientation(@Nullable Orientation orientation) {
        this.orientation = orientation;
    }

    @Nullable
    public final Boolean getHideHomeIndicator() {
        return this.hideHomeIndicator;
    }

    @Nullable
    public final Boolean getHideHomeTitleArea() {
        return this.hideHomeTitleArea;
    }

    @Nullable
    public final WindowRatioConfig getWindowRatioConfig() {
        return this.windowRatioConfig;
    }

    @Nullable
    public final Boolean getShowBackButton() {
        return this.showBackButton;
    }

    @Nullable
    public final Boolean getTabBarSafeArea() {
        return this.tabBarSafeArea;
    }

    @Nullable
    public final Menu getMenu() {
        return this.menu;
    }

    /* JADX INFO: compiled from: ContainerModel.kt */
    public static final class Builder {

        @Nullable
        public Boolean hideHomeIndicator;

        @Nullable
        public Boolean hideHomeTitleArea;

        @Nullable
        public Boolean inheritDocumentTitle;

        @Nullable
        public String navBarBgColor;

        @Nullable
        public Boolean navBarHide;

        @Nullable
        public Boolean navBarImmersive;

        @Nullable
        public Theme navBarTheme;

        @Nullable
        public Orientation orientation;

        @Nullable
        public String pageBgColor;

        @Nullable
        public Boolean statusBarHide;

        @Nullable
        public String title;

        @Nullable
        public String titleColor;

        @Nullable
        public String titleImage;

        @Nullable
        public WindowRatioConfig windowRatioConfig;

        /* JADX INFO: compiled from: ContainerModel.kt */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TMSMetaInfoWrapper.Type.values().length];
                iArr[TMSMetaInfoWrapper.Type.AppInfo.ordinal()] = 1;
                iArr[TMSMetaInfoWrapper.Type.Manifest.ordinal()] = 2;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final void setInheritDocumentTitle(@Nullable Boolean bool) {
            this.inheritDocumentTitle = bool;
        }

        public final void setNavBarTheme(@Nullable Theme theme) {
            this.navBarTheme = theme;
        }

        public final void setNavBarHide(@Nullable Boolean bool) {
            this.navBarHide = bool;
        }

        public final void setPageBgColor(@Nullable String str) {
            this.pageBgColor = str;
        }

        @NotNull
        public final Window build() {
            return new Window(this.title, this.titleImage, TMSCommonUtils.parseColor(this.titleColor), this.inheritDocumentTitle, TMSCommonUtils.parseColor(this.navBarBgColor), this.navBarImmersive, this.navBarTheme, this.navBarHide, this.statusBarHide, TMSCommonUtils.parseColor(this.pageBgColor), this.orientation, this.hideHomeIndicator, this.hideHomeTitleArea, this.windowRatioConfig, null, null, null, 114688, null);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:136:0x0290  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x0293  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x02a1  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x02d7  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0149  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0161  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Window buildFromJson(@NotNull JSONObject json, @NotNull TMSMetaInfoWrapper.Type type) {
            String lowerCase;
            Theme theme;
            String lowerCase2;
            Orientation orientation;
            Orientation orientation2;
            String string;
            String lowerCase3;
            WindowRatioConfig windowRatioConfig;
            Theme theme2;
            String lowerCase4;
            Theme theme3;
            String lowerCase5;
            Orientation orientation3;
            Orientation orientation4;
            String string2;
            String lowerCase6;
            WindowRatioConfig windowRatioConfig2;
            JSONObject jSONObjectSafely;
            Menu menu;
            Theme theme4;
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(type, "type");
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                String string3 = json.getString("title");
                String string4 = json.getString("titleImage");
                Integer color = TMSCommonUtils.parseColor(json.getString("titleColor"));
                Boolean booleanSafely = TMSJsonExtKt.getBooleanSafely(json, "inheritDocumentTitle");
                Integer color2 = TMSCommonUtils.parseColor(json.getString("navBarBgColor"));
                Boolean booleanSafely2 = TMSJsonExtKt.getBooleanSafely(json, "navBarImmersive");
                String string5 = json.getString("navBarTheme");
                if (string5 == null) {
                    lowerCase4 = null;
                } else {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    lowerCase4 = string5.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                }
                if (lowerCase4 == null) {
                    theme3 = null;
                } else {
                    int iHashCode = lowerCase4.hashCode();
                    if (iHashCode == 3005871) {
                        if (lowerCase4.equals("auto")) {
                            theme4 = Theme.AUTO;
                            theme3 = theme4;
                        }
                        theme3 = null;
                    } else if (iHashCode != 3075958) {
                        if (iHashCode == 102970646 && lowerCase4.equals(AtomString.ATOM_EXT_light)) {
                            theme4 = Theme.LIGHT;
                            theme3 = theme4;
                        }
                        theme3 = null;
                    } else {
                        if (lowerCase4.equals("dark")) {
                            theme4 = Theme.DARK;
                            theme3 = theme4;
                        }
                        theme3 = null;
                    }
                }
                Boolean booleanSafely3 = TMSJsonExtKt.getBooleanSafely(json, "navBarHide");
                Boolean booleanSafely4 = TMSJsonExtKt.getBooleanSafely(json, "statusBarHide");
                Integer color3 = TMSCommonUtils.parseColor(json.getString("pageBgColor"));
                String string6 = json.getString(Constant.PROTOCOL_WEB_VIEW_ORIENTATION);
                if (string6 == null) {
                    lowerCase5 = null;
                } else {
                    Locale ROOT2 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                    lowerCase5 = string6.toLowerCase(ROOT2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "this as java.lang.String).toLowerCase(locale)");
                }
                if (Intrinsics.areEqual(lowerCase5, "portrait")) {
                    orientation4 = Orientation.PORTRAIT;
                } else {
                    if (!Intrinsics.areEqual(lowerCase5, "landscape")) {
                        orientation3 = null;
                        string2 = json.getString("aspectFitOrientation");
                        if (string2 != null) {
                            lowerCase6 = null;
                        } else {
                            Locale ROOT3 = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT3, "ROOT");
                            lowerCase6 = string2.toLowerCase(ROOT3);
                            Intrinsics.checkNotNullExpressionValue(lowerCase6, "this as java.lang.String).toLowerCase(locale)");
                        }
                        if (lowerCase6 == null) {
                            windowRatioConfig2 = WindowRatioConfig.NONE;
                        } else {
                            int iHashCode2 = lowerCase6.hashCode();
                            if (iHashCode2 != 96673) {
                                if (iHashCode2 != 729267099) {
                                    if (iHashCode2 == 1430647483 && lowerCase6.equals("landscape")) {
                                        windowRatioConfig2 = WindowRatioConfig.LANDSCAPE;
                                    }
                                } else if (lowerCase6.equals("portrait")) {
                                    windowRatioConfig2 = WindowRatioConfig.PORTRAIT;
                                }
                            } else if (lowerCase6.equals("all")) {
                                windowRatioConfig2 = WindowRatioConfig.ALL;
                            }
                        }
                        WindowRatioConfig windowRatioConfig3 = windowRatioConfig2;
                        Boolean booleanSafely5 = TMSJsonExtKt.getBooleanSafely(json, "hideHomeIndicator");
                        Boolean booleanSafely6 = TMSJsonExtKt.getBooleanSafely(json, "tabBarSafeArea");
                        JSONExt jSONExt = JSONExt.INSTANCE;
                        jSONObjectSafely = jSONExt.getJSONObjectSafely(json, AccountSecurityJSbridge.MENU_MENU);
                        if (jSONObjectSafely != null) {
                            menu = null;
                        } else {
                            Boolean booleanSafely7 = TMSJsonExtKt.getBooleanSafely(jSONObjectSafely, "hideMoreBtn");
                            boolean zBooleanValue = booleanSafely7 == null ? false : booleanSafely7.booleanValue();
                            JSONArray jSONArraySafely = jSONExt.getJSONArraySafely(jSONObjectSafely, "hideItems");
                            menu = new Menu(zBooleanValue, jSONArraySafely != null ? (String[]) jSONArraySafely.toArray(new String[0]) : null);
                        }
                        return new Window(string3, string4, color, booleanSafely, color2, booleanSafely2, theme3, booleanSafely3, booleanSafely4, color3, orientation3, booleanSafely5, null, windowRatioConfig3, null, booleanSafely6, menu, 20480, null);
                    }
                    orientation4 = Orientation.LANDSCAPE;
                }
                orientation3 = orientation4;
                string2 = json.getString("aspectFitOrientation");
                if (string2 != null) {
                }
                if (lowerCase6 == null) {
                }
                WindowRatioConfig windowRatioConfig32 = windowRatioConfig2;
                Boolean booleanSafely52 = TMSJsonExtKt.getBooleanSafely(json, "hideHomeIndicator");
                Boolean booleanSafely62 = TMSJsonExtKt.getBooleanSafely(json, "tabBarSafeArea");
                JSONExt jSONExt2 = JSONExt.INSTANCE;
                jSONObjectSafely = jSONExt2.getJSONObjectSafely(json, AccountSecurityJSbridge.MENU_MENU);
                if (jSONObjectSafely != null) {
                }
                return new Window(string3, string4, color, booleanSafely, color2, booleanSafely2, theme3, booleanSafely3, booleanSafely4, color3, orientation3, booleanSafely52, null, windowRatioConfig32, null, booleanSafely62, menu, 20480, null);
            }
            boolean z = false;
            String string7 = json.getString("defaultTitle");
            String string8 = json.getString("titleImage");
            Integer color4 = TMSCommonUtils.parseColor(json.getString("titleColor"));
            Boolean booleanSafely8 = TMSJsonExtKt.getBooleanSafely(json, "inheritDocumentTitle");
            Integer color5 = TMSCommonUtils.parseColor(json.getString("titleBarColor"));
            String string9 = json.getString("transparentTitle");
            if (!TextUtils.isEmpty(string9) && !Intrinsics.areEqual("none", string9)) {
                z = true;
            }
            String string10 = json.getString("navigationBarTextStyle");
            if (string10 == null) {
                lowerCase = null;
            } else {
                Locale ROOT4 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT4, "ROOT");
                lowerCase = string10.toLowerCase(ROOT4);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            }
            if (lowerCase != null) {
                switch (lowerCase.hashCode()) {
                    case 3005871:
                        if (!lowerCase.equals("auto")) {
                            theme = null;
                        } else {
                            theme2 = Theme.AUTO;
                            theme = theme2;
                        }
                        break;
                    case 3075958:
                        if (!lowerCase.equals("dark")) {
                            theme = null;
                        }
                        theme2 = Theme.DARK;
                        theme = theme2;
                        break;
                    case 93818879:
                        if (!lowerCase.equals(AtomString.ATOM_EXT_black)) {
                            theme = null;
                        }
                        theme2 = Theme.DARK;
                        theme = theme2;
                        break;
                    case 102970646:
                        if (!lowerCase.equals(AtomString.ATOM_EXT_light)) {
                            theme = null;
                        }
                        theme2 = Theme.LIGHT;
                        theme = theme2;
                        break;
                    case 113101865:
                        if (!lowerCase.equals(AtomString.ATOM_EXT_white)) {
                            theme = null;
                        }
                        theme2 = Theme.LIGHT;
                        theme = theme2;
                        break;
                    default:
                        theme = null;
                        break;
                }
            } else {
                theme = null;
            }
            Boolean boolValueOf = json.getBoolean("showNavigationBar") == null ? null : Boolean.valueOf(!r1.booleanValue());
            Boolean booleanSafely9 = TMSJsonExtKt.getBooleanSafely(json, "statusBarHide");
            Integer color6 = TMSCommonUtils.parseColor(json.getString("pageBgColor"));
            String string11 = json.getString("deviceOrientation");
            if (string11 == null) {
                lowerCase2 = null;
            } else {
                Locale ROOT5 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT5, "ROOT");
                lowerCase2 = string11.toLowerCase(ROOT5);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            }
            if (Intrinsics.areEqual(lowerCase2, "portrait")) {
                orientation2 = Orientation.PORTRAIT;
            } else {
                if (!Intrinsics.areEqual(lowerCase2, "landscape")) {
                    orientation = null;
                    string = json.getString("aspectFitOrientation");
                    if (string != null) {
                        lowerCase3 = null;
                    } else {
                        Locale ROOT6 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT6, "ROOT");
                        lowerCase3 = string.toLowerCase(ROOT6);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                    }
                    if (lowerCase3 == null) {
                        windowRatioConfig = WindowRatioConfig.NONE;
                    } else {
                        int iHashCode3 = lowerCase3.hashCode();
                        if (iHashCode3 != 96673) {
                            if (iHashCode3 != 729267099) {
                                if (iHashCode3 == 1430647483 && lowerCase3.equals("landscape")) {
                                    windowRatioConfig = WindowRatioConfig.LANDSCAPE;
                                }
                            } else if (lowerCase3.equals("portrait")) {
                                windowRatioConfig = WindowRatioConfig.PORTRAIT;
                            }
                        } else if (lowerCase3.equals("all")) {
                            windowRatioConfig = WindowRatioConfig.ALL;
                        }
                    }
                    return new Window(string7, string8, color4, booleanSafely8, color5, Boolean.valueOf(z), theme, boolValueOf, booleanSafely9, color6, orientation, TMSJsonExtKt.getBooleanSafely(json, "hideHomeIndicator"), TMSJsonExtKt.getBooleanSafely(json, "hideHomeTitleArea"), windowRatioConfig, null, null, null, 114688, null);
                }
                orientation2 = Orientation.LANDSCAPE;
            }
            orientation = orientation2;
            string = json.getString("aspectFitOrientation");
            if (string != null) {
            }
            if (lowerCase3 == null) {
            }
            return new Window(string7, string8, color4, booleanSafely8, color5, Boolean.valueOf(z), theme, boolValueOf, booleanSafely9, color6, orientation, TMSJsonExtKt.getBooleanSafely(json, "hideHomeIndicator"), TMSJsonExtKt.getBooleanSafely(json, "hideHomeTitleArea"), windowRatioConfig, null, null, null, 114688, null);
        }
    }

    /* JADX INFO: compiled from: ContainerModel.kt */
    public enum Orientation {
        PORTRAIT("portrait"),
        LANDSCAPE("landscape"),
        UNSPECIFIED("unspecified");


        @NotNull
        private final String orientation;

        Orientation(String str) {
            this.orientation = str;
        }

        @NotNull
        public final String getOrientation() {
            return this.orientation;
        }
    }

    /* JADX INFO: compiled from: ContainerModel.kt */
    public enum Theme {
        AUTO("auto"),
        LIGHT(AtomString.ATOM_EXT_light),
        DARK("dark");


        @NotNull
        private final String theme;

        Theme(String str) {
            this.theme = str;
        }

        @NotNull
        public final String getTheme() {
            return this.theme;
        }
    }

    /* JADX INFO: compiled from: ContainerModel.kt */
    public enum WindowRatioConfig {
        ALL("all"),
        PORTRAIT("portrait"),
        LANDSCAPE("landscape"),
        NONE("none");


        @NotNull
        private final String config;

        WindowRatioConfig(String str) {
            this.config = str;
        }

        @NotNull
        public final String getConfig() {
            return this.config;
        }
    }

    /* JADX INFO: compiled from: ContainerModel.kt */
    public static final class Menu {

        @Nullable
        public final String[] hideItems;
        public final boolean hideMoreBtn;

        @NotNull
        public String toString() {
            return "Menu(hideMoreBtn=" + this.hideMoreBtn + ", hideItems=" + Arrays.toString(this.hideItems) + DinamicTokenizer.TokenRPR;
        }

        public Menu(boolean z, @Nullable String[] strArr) {
            this.hideMoreBtn = z;
            this.hideItems = strArr;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(Menu.class, obj == null ? null : obj.getClass())) {
                return false;
            }
            if (obj != null) {
                Menu menu = (Menu) obj;
                return this.hideMoreBtn == menu.hideMoreBtn && Arrays.equals(this.hideItems, menu.hideItems);
            }
            throw new NullPointerException("null cannot be cast to non-null type com.taobao.themis.kernel.container.Window.Menu");
        }

        public int hashCode() {
            return (Boolean.valueOf(this.hideMoreBtn).hashCode() * 31) + Arrays.hashCode(this.hideItems);
        }
    }

    /* JADX INFO: compiled from: ContainerModel.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final Window merge(@NotNull Window original, @NotNull Window updates) {
            Intrinsics.checkNotNullParameter(original, "original");
            Intrinsics.checkNotNullParameter(updates, "updates");
            String title = updates.getTitle();
            if (title == null) {
                title = original.getTitle();
            }
            String titleImage = updates.getTitleImage();
            if (titleImage == null) {
                titleImage = original.getTitleImage();
            }
            Integer titleColor = updates.getTitleColor();
            if (titleColor == null) {
                titleColor = original.getTitleColor();
            }
            Boolean inheritDocumentTitle = updates.getInheritDocumentTitle();
            if (inheritDocumentTitle == null) {
                inheritDocumentTitle = original.getInheritDocumentTitle();
            }
            Integer navBarBgColor = updates.getNavBarBgColor();
            if (navBarBgColor == null) {
                navBarBgColor = original.getNavBarBgColor();
            }
            Boolean navBarImmersive = updates.getNavBarImmersive();
            if (navBarImmersive == null) {
                navBarImmersive = original.getNavBarImmersive();
            }
            Theme navBarTheme = updates.getNavBarTheme();
            if (navBarTheme == null) {
                navBarTheme = original.getNavBarTheme();
            }
            Boolean navBarHide = updates.getNavBarHide();
            if (navBarHide == null) {
                navBarHide = original.getNavBarHide();
            }
            Boolean statusBarHide = updates.getStatusBarHide();
            if (statusBarHide == null) {
                statusBarHide = original.getStatusBarHide();
            }
            Integer pageBgColor = updates.getPageBgColor();
            if (pageBgColor == null) {
                pageBgColor = original.getPageBgColor();
            }
            Orientation orientation = updates.getOrientation();
            if (orientation == null) {
                orientation = original.getOrientation();
            }
            Boolean hideHomeIndicator = updates.getHideHomeIndicator();
            if (hideHomeIndicator == null) {
                hideHomeIndicator = original.getHideHomeIndicator();
            }
            Boolean hideHomeTitleArea = updates.getHideHomeTitleArea();
            if (hideHomeTitleArea == null) {
                hideHomeTitleArea = original.getHideHomeTitleArea();
            }
            WindowRatioConfig windowRatioConfig = updates.getWindowRatioConfig();
            if (windowRatioConfig == null) {
                windowRatioConfig = original.getWindowRatioConfig();
            }
            Boolean showBackButton = updates.getShowBackButton();
            if (showBackButton == null) {
                showBackButton = original.getShowBackButton();
            }
            Boolean tabBarSafeArea = updates.getTabBarSafeArea();
            if (tabBarSafeArea == null) {
                tabBarSafeArea = original.getTabBarSafeArea();
            }
            Menu menu = updates.getMenu();
            if (menu == null) {
                menu = original.getMenu();
            }
            return original.copy(title, titleImage, titleColor, inheritDocumentTitle, navBarBgColor, navBarImmersive, navBarTheme, navBarHide, statusBarHide, pageBgColor, orientation, hideHomeIndicator, hideHomeTitleArea, windowRatioConfig, showBackButton, tabBarSafeArea, menu);
        }
    }
}
