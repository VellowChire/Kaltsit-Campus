package com.taobao.android.stdpop.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.ability.utils.LoggingUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.PopConfiguration;
import com.taobao.android.abilitykit.ability.pop.model.AKNativeParams;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.presenter.AKPopViewPresenter;
import com.taobao.android.abilitykit.ability.pop.render.FragmentContainer;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.abilitykit.utils.Utils;
import com.taobao.android.nav.Nav;
import com.taobao.android.tbabilitykit.nativeview.render.AkNativeViewRender;
import com.taobao.android.tbabilitykit.themis.render.TAKThemisRender;
import com.taobao.android.tbabilitykit.utils.BizUtils;
import com.taobao.android.tbabilitykit.weex.pop.render.TAKWeex2Render;
import com.taobao.android.tbabilitykit.weex.pop.render.WeexFragmentProxy;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex_ability.page.WeexFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StdPopPanel.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class StdPopPanel {

    @Nullable
    private String backgroundColor;
    private int cornerRadius;
    private Integer enterAnimDuration;

    @Nullable
    private String fragmentTag;

    @Nullable
    private PopGravity gravity;

    @Nullable
    private PopMargins margins;
    private float maxHeight;
    private boolean panEnable;

    @Nullable
    private Integer popContainerId;
    private String popId;

    @Nullable
    private String renderMode;

    @Nullable
    private String title;

    /* JADX WARN: Multi-variable type inference failed */
    public StdPopPanel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public final void show(@NotNull Context context, @NotNull String str, @Nullable StdPopCallBack stdPopCallBack) {
        show$default(this, context, str, stdPopCallBack, null, 8, null);
    }

    public StdPopPanel(@Nullable JSONObject jSONObject) {
        PopGravity popGravityValueOf;
        this.maxHeight = 0.75f;
        this.popId = String.valueOf(System.currentTimeMillis());
        this.cornerRadius = PopConfiguration.getCornerRadius();
        if (jSONObject != null) {
            String string = jSONObject.getString("title");
            this.title = string == null ? "" : string;
            Float f = jSONObject.getFloat("height");
            this.maxHeight = f != null ? f.floatValue() : 0.75f;
            JSONObject jSONObject2 = jSONObject.getJSONObject("margins");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "it.getJSONObject(\"margins\")");
            Float f2 = jSONObject2.getFloat("left");
            float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = jSONObject2.getFloat("top");
            float fFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = jSONObject2.getFloat("right");
            float fFloatValue3 = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = jSONObject2.getFloat("bottom");
            this.margins = new PopMargins(fFloatValue, fFloatValue2, fFloatValue3, f5 != null ? f5.floatValue() : 0.0f);
            this.backgroundColor = jSONObject.getString("contentColor");
            String string2 = jSONObject.getString("gravity");
            this.gravity = (string2 == null || (popGravityValueOf = PopGravity.valueOf(string2)) == null) ? PopGravity.BOTTOM : popGravityValueOf;
        }
    }

    public /* synthetic */ StdPopPanel(JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : jSONObject);
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final float getMaxHeight() {
        return this.maxHeight;
    }

    public final void setMaxHeight(float f) {
        this.maxHeight = f;
    }

    public final boolean getPanEnable() {
        return this.panEnable;
    }

    public final void setPanEnable(boolean z) {
        this.panEnable = z;
    }

    @Nullable
    public final PopMargins getMargins() {
        return this.margins;
    }

    public final void setMargins(@Nullable PopMargins popMargins) {
        this.margins = popMargins;
    }

    @Nullable
    public final String getFragmentTag() {
        return this.fragmentTag;
    }

    public final void setFragmentTag(@Nullable String str) {
        this.fragmentTag = str;
    }

    @Nullable
    public final PopGravity getGravity() {
        return this.gravity;
    }

    public final void setGravity(@Nullable PopGravity popGravity) {
        this.gravity = popGravity;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final void setBackgroundColor(@Nullable String str) {
        this.backgroundColor = str;
    }

    @Nullable
    public final Integer getPopContainerId() {
        return this.popContainerId;
    }

    public final void setPopContainerId(@Nullable Integer num) {
        this.popContainerId = num;
    }

    @Nullable
    public final String getRenderMode() {
        return this.renderMode;
    }

    public final void setRenderMode(@Nullable String str) {
        this.renderMode = str;
    }

    public final void setEnterAnimDuration(int i) {
        this.enterAnimDuration = Integer.valueOf(i);
    }

    @NotNull
    public final String getPopId() {
        return this.popId;
    }

    @JvmOverloads
    @NotNull
    public final Result show(@NotNull Context context, @NotNull View contentView, @Nullable StdPopCallBack stdPopCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        JSONObject jSONObjectInitPopConfig = initPopConfig(context);
        jSONObjectInitPopConfig.put("title", this.title);
        JSONObject jSONObject = new JSONObject(2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(AKPopParams.KEY_POP_CONFIG, jSONObjectInitPopConfig);
        jSONObject2.put(AKPopParams.KEY_POP_ID, this.popId);
        Unit unit = Unit.INSTANCE;
        jSONObject.put("params", (Object) jSONObject2);
        AKBaseAbilityData aKBaseAbilityData = new AKBaseAbilityData(jSONObject);
        AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = new AKUIAbilityRuntimeContext();
        aKUIAbilityRuntimeContext.setContext(context);
        AKPopViewPresenter aKPopViewPresenter = new AKPopViewPresenter();
        aKPopViewPresenter.setRender(new AkNativeViewRender(contentView));
        AKAbilityExecuteResult aKAbilityExecuteResultShowPop = BizUtils.showPop(aKPopViewPresenter, new AKNativeParams(aKBaseAbilityData.getParams()), aKBaseAbilityData, aKUIAbilityRuntimeContext, generateAbilityCallBack(stdPopCallBack));
        Result result = new Result();
        if (aKAbilityExecuteResultShowPop instanceof AKAbilityErrorResult) {
            AKAbilityErrorResult aKAbilityErrorResult = (AKAbilityErrorResult) aKAbilityExecuteResultShowPop;
            AKAbilityError result2 = aKAbilityErrorResult.getResult();
            result.errorCode = result2 != null ? String.valueOf(result2.getErrorId()) : null;
            AKAbilityError result3 = aKAbilityErrorResult.getResult();
            result.errorMsg = result3 != null ? result3.getErrorMsg() : null;
            result.success = false;
        } else {
            result.success = true;
        }
        return result;
    }

    private final AKIAbilityCallback generateAbilityCallBack(final StdPopCallBack stdPopCallBack) {
        return new AKIAbilityCallback() { // from class: com.taobao.android.stdpop.api.StdPopPanel.generateAbilityCallBack.1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public final void callback(String str, AKAbilityExecuteResult<Object> aKAbilityExecuteResult) {
                StdPopCallBack stdPopCallBack2;
                if (Intrinsics.areEqual(str, "onClose")) {
                    StdPopCallBack stdPopCallBack3 = stdPopCallBack;
                    if (stdPopCallBack3 != null) {
                        Object result = aKAbilityExecuteResult != null ? aKAbilityExecuteResult.getResult() : null;
                        stdPopCallBack3.onClose((JSONObject) (result instanceof JSONObject ? result : null));
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(str, "onBlockBackDismissed")) {
                    StdPopCallBack stdPopCallBack4 = stdPopCallBack;
                    if (stdPopCallBack4 != null) {
                        Object result2 = aKAbilityExecuteResult != null ? aKAbilityExecuteResult.getResult() : null;
                        stdPopCallBack4.onBlockBackDismissed((JSONObject) (result2 instanceof JSONObject ? result2 : null));
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(str, "onPopAppear") || (stdPopCallBack2 = stdPopCallBack) == null) {
                    return;
                }
                Object result3 = aKAbilityExecuteResult != null ? aKAbilityExecuteResult.getResult() : null;
                stdPopCallBack2.onAppear((JSONObject) (result3 instanceof JSONObject ? result3 : null));
            }
        };
    }

    public static /* synthetic */ void show$default(StdPopPanel stdPopPanel, Context context, String str, StdPopCallBack stdPopCallBack, JSONObject jSONObject, int i, Object obj) {
        if ((i & 8) != 0) {
            jSONObject = null;
        }
        stdPopPanel.show(context, str, stdPopCallBack, jSONObject);
    }

    @JvmOverloads
    public final void show(@NotNull Context context, @NotNull String url, @Nullable StdPopCallBack stdPopCallBack, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        boolean zIsValidWeexV2URL = WeexFactory.engine().isValidWeexV2URL(url);
        if (!zIsValidWeexV2URL) {
            Intent intentIntentForUri = Nav.from(context).intentForUri(url);
            Intrinsics.checkNotNullExpressionValue(intentIntentForUri, "Nav.from(context).intentForUri(url)");
            ComponentName component = intentIntentForUri.getComponent();
            if (!Intrinsics.areEqual(component != null ? component.getClassName() : null, "com.taobao.browser.BrowserActivity")) {
                LoggingUtils.INSTANCE.logE(AKConst.STD_POP_TAG, "showSinglePanel url error: " + url);
                return;
            }
        }
        JSONObject jSONObjectInitPopConfig = initPopConfig(context);
        jSONObjectInitPopConfig.put("title", this.title);
        JSONObject jSONObject2 = new JSONObject(2);
        jSONObject2.put("type", (Object) (zIsValidWeexV2URL ? "showWeex2Pop" : "showH5"));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(AKPopParams.KEY_POP_CONFIG, jSONObjectInitPopConfig);
        jSONObject3.put(AKPopParams.KEY_POP_ID, this.popId);
        jSONObject3.put("url", url);
        jSONObject3.put("content", jSONObject);
        Unit unit = Unit.INSTANCE;
        jSONObject2.put("params", (Object) jSONObject3);
        AKBaseAbilityData aKBaseAbilityData = new AKBaseAbilityData(jSONObject2);
        AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext = new AKUIAbilityRuntimeContext();
        aKUIAbilityRuntimeContext.setContext(context);
        if (zIsValidWeexV2URL) {
            String strSingleWeexPanelFragmentList = OrangeUtil.singleWeexPanelFragmentList();
            if (!TextUtils.isEmpty(url) && StringsKt__StringsKt.contains$default((CharSequence) strSingleWeexPanelFragmentList, (CharSequence) StringsKt__StringsKt.split$default((CharSequence) url, new String[]{"?"}, false, 0, 6, (Object) null).get(0), false, 2, (Object) null)) {
                Pair[] pairArr = new Pair[1];
                pairArr[0] = TuplesKt.m86450to("renderMode", Intrinsics.areEqual("surface", this.renderMode) ? "surface" : "texture");
                WeexFragment fragment = WeexFragment.newInstance(url, url, MapsKt__MapsKt.mutableMapOf(pairArr), jSONObject, null);
                AKPopViewPresenter aKPopViewPresenter = new AKPopViewPresenter();
                Intrinsics.checkNotNullExpressionValue(fragment, "fragment");
                aKPopViewPresenter.setRender(new TAKWeex2Render(new WeexFragmentProxy(fragment)));
                BizUtils.showPop(aKPopViewPresenter, new AKNativeParams(aKBaseAbilityData.getParams()), aKBaseAbilityData, aKUIAbilityRuntimeContext, generateAbilityCallBack(stdPopCallBack));
                return;
            }
        }
        AKPopViewPresenter aKPopViewPresenter2 = new AKPopViewPresenter();
        aKPopViewPresenter2.setRender(new TAKThemisRender());
        BizUtils.showPop(aKPopViewPresenter2, new AKPopParams(aKBaseAbilityData.getParams()), aKBaseAbilityData, aKUIAbilityRuntimeContext, generateAbilityCallBack(stdPopCallBack));
    }

    @NotNull
    public final Result show(@NotNull final Activity act, @NotNull Fragment fragment, @Nullable StdPopCallBack stdPopCallBack) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentContainer fragmentContainer = new FragmentContainer();
        fragmentContainer.setChildFragment(fragment);
        if (!TextUtils.isEmpty(this.title)) {
            fragmentContainer.setTitle(this.title);
        }
        JSONObject jSONObjectInitPopConfig = initPopConfig(act);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("droidFragmentTag", this.fragmentTag);
        fragmentContainer.setDismissClickListener(new View.OnClickListener() { // from class: com.taobao.android.stdpop.api.StdPopPanel.show.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StdPopFacade.disMissPop(act, StdPopPanel.this.popId);
            }
        });
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(AKPopParams.KEY_POP_CONFIG, jSONObjectInitPopConfig);
        jSONObject2.put(AKPopParams.KEY_EXT_CONFIG, jSONObject);
        jSONObject2.put(AKPopParams.KEY_POP_ID, this.popId);
        Unit unit = Unit.INSTANCE;
        return StdPopFacade.showFragmentPop(act, fragmentContainer, jSONObject2, stdPopCallBack);
    }

    private final JSONObject initPopConfig(Context context) {
        String value;
        if (this.maxHeight == 1.0f) {
            this.cornerRadius = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("maxHeight", Float.valueOf(this.maxHeight));
        jSONObject.put("maxWidth", 1);
        jSONObject.put("panEnable", Boolean.valueOf(this.panEnable));
        jSONObject.put("autoRotate", Boolean.valueOf(Utils.isLargeScreen(context)));
        jSONObject.put("cornerRadius", Integer.valueOf(this.cornerRadius));
        jSONObject.put("enterAnimDuration", this.enterAnimDuration);
        PopMargins popMargins = this.margins;
        if (popMargins != null) {
            jSONObject.put("leftMargin", Float.valueOf(popMargins.getLeftMargin()));
            jSONObject.put("rightMargin", Float.valueOf(popMargins.getRightMargin()));
            jSONObject.put("topMargin", Float.valueOf(popMargins.getTopMargin()));
            jSONObject.put("bottomMargin", Float.valueOf(popMargins.getBottomMargin()));
        }
        PopGravity popGravity = this.gravity;
        if (popGravity != null && (value = popGravity.getValue()) != null) {
            jSONObject.put("gravity", value);
        }
        String str = this.backgroundColor;
        if (str != null) {
            jSONObject.put("backgroundMode", "color");
            jSONObject.put("backgroundStyle", str);
        }
        Integer num = this.popContainerId;
        if (num != null) {
            jSONObject.put("popContainerId", Integer.valueOf(num.intValue()));
        }
        if (!(context instanceof Activity)) {
            jSONObject.put("attachMode", "activity");
        }
        return jSONObject;
    }

    public final void hide(@NotNull Context ctx, boolean z) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        StdPopFacade.disMissPop(ctx, this.popId, z);
    }
}
