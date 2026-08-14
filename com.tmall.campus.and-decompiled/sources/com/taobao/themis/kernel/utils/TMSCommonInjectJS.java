package com.taobao.themis.kernel.utils;

import android.app.Application;
import com.alibaba.fastjson.JSON;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.utils.TMSScreenUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSCommonInjectJS.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSCommonInjectJS;", "", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "", "getTitleBarPosInjectJS", "(Lcom/taobao/themis/kernel/page/ITMSPage;)Ljava/lang/String;", "event", "Lcom/alibaba/fastjson/JSON;", "params", "generateFireEventJsOld", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSON;)Ljava/lang/String;", "", "getSafeAreaTop", "(Lcom/taobao/themis/kernel/page/ITMSPage;)I", "<init>", "()V", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSCommonInjectJS {

    @NotNull
    public static final TMSCommonInjectJS INSTANCE = new TMSCommonInjectJS();

    public final int getSafeAreaTop(ITMSPage page) {
        Application application = page.getInstance().getApplication();
        if (!TMSConfigUtils.enableSafeAreaTop()) {
            return TMSScreenUtils.px2dip(application, TMSScreenUtils.getStatusBarHeight(application));
        }
        if (page.getPageParams().getStatusBarImmersiveEnable()) {
            return TMSScreenUtils.px2dip(application, TMSScreenUtils.getStatusBarHeight(application));
        }
        return 0;
    }

    @JvmStatic
    @NotNull
    public static final String getTitleBarPosInjectJS(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return "\n!(function(sbh,ims){var t=class{constructor(){this.height=0,this.width=0,this.left=0,this.top=0,this.items=[]}};var e=class extends EventTarget{constructor(){super(),this._titleBarHeight=44,this._safeAreaInsets=[sbh,0,0,0],this._immersive=ims,this._leftPanel=new t,this._centerPanel=new t,this._rightPanel=new t,this.addEventListener(\"updateNavbarPosition\",this._updateValues)}get titleBarHeight(){return this._titleBarHeight}get safeAreaInsetTop(){return this._safeAreaInsets[0]}get immersive(){return this._immersive}get leftPanel(){return this._leftPanel}get centerPanel(){return this._centerPanel}get rightPanel(){return this._rightPanel}_updateValues(_){let{titleBarHeight:i,safeAreaInsets:s,immersive:n,leftPanel:h,centerPanel:r,rightPanel:a}=_.detail;i&&(this._titleBarHeight=i),s&&(this._safeAreaInsets=s),n&&(this._immersive=n),h&&(this._leftPanel=h),r&&(this._centerPanel=r),a&&(this._rightPanel=a)}};navigator.navBarPosition=new e;})(" + INSTANCE.getSafeAreaTop(page) + DinamicTokenizer.TokenCMA + PageExtKt.getNavBarImmersive(page) + ");\n    ";
    }

    @Deprecated(message = "仅存量轻应用事件使用", replaceWith = @ReplaceWith(expression = "generateFireEventJs(event, params)", imports = {}))
    @JvmStatic
    @NotNull
    public static final String generateFireEventJsOld(@NotNull String event, @NotNull JSON params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        return "\n                (function() {\n                   var customEvent = new CustomEvent('message', { detail: " + ((Object) params.toJSONString()) + " });\n                   customEvent.origin = 'Triver';\n                   customEvent.data = {\"event\": \"" + event + "\"};\n                   dispatchEvent(customEvent);\n                })()\n            ";
    }
}
