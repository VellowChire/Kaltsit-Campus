package com.taobao.themis.web.navigation;

import android.content.Context;
import com.taobao.themis.kernel.utils.ExperimentGroupDetail;
import com.taobao.themis.kernel.utils.TMSABTestUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ALabelHookJS.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class ALabelHookJS {

    @NotNull
    public static final ALabelHookJS INSTANCE = new ALabelHookJS();

    @Nullable
    public static ExperimentGroupDetail hookALabelABInstance;

    @JvmStatic
    @NotNull
    public static final String getALabelHookJS() {
        return "\n// Build Time: 12/9/2024, 3:59:23 PM\n!function(){\"use strict\";!function(){var e=window.open;function t(e){e&&__megability_bridge__.asyncCall(\"navigator\",\"openURL\",{url:e})}addEventListener(\"click\",(function(e){var n,r=function(e,t){for(t=String(t).toLowerCase();e&&e.tagName.toLowerCase()!==t;)e=e.parentElement;return e}(e.target,\"a\");if(!r||\"_blank\"!==r.getAttribute(\"target\")||!r.getAttribute(\"href\"))return!1;e.preventDefault(),Object.defineProperty(e,\"preventDefault\",{get:function(){return o}}),Object.defineProperty(e,\"defaultPrevented\",{get:function(){return!!n}});var i=r.getAttribute(\"href\");function o(){n=1}setTimeout((function(){n||t(i)}),16)}),!0),Object.defineProperty(window,\"open\",{enumerable:!0,get:function(){return function(n,r){r&&\"_blank\"!==r?e.call(window,n):t(n)}}})}()}();\n    ";
    }

    @JvmStatic
    @NotNull
    public static final ExperimentGroupDetail getHookALabelAB(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ExperimentGroupDetail experimentGroupDetail = hookALabelABInstance;
        if (experimentGroupDetail != null) {
            return experimentGroupDetail;
        }
        ExperimentGroupDetail experimentGroupDetailV3$default = TMSABTestUtils.getExperimentGroupDetailV3$default(context, "getHookALabelABV1", "[-1,-1]", "[-1,-1]", null, null, null, 112, null);
        hookALabelABInstance = experimentGroupDetailV3$default;
        return experimentGroupDetailV3$default;
    }
}
