package com.taobao.android.megadesign.p1456dx.view;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.megadesign.C20053R;
import com.taobao.android.megadesign.anim.lottie.LottieConfig;
import com.taobao.android.megadesign.anim.lottie.MALottieView;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.TLog;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXMALottieViewWidgetNode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u0000 -2\u00020\u0001:\u0002,-B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0011\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u0016H\u0014J\u0018\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u0018\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0014J\u0018\u0010'\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001cH\u0014J\u0018\u0010)\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u000fH\u0014J\u0018\u0010+\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u0004H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, m86443d2 = {"Lcom/taobao/android/megadesign/dx/view/DXMALottieViewWidgetNode;", "Lcom/taobao/android/dinamicx/widget/DXWidgetNode;", "()V", "TAG", "", AtomString.ATOM_EXT_font, "isBold", "jsonString", "jsonUrl", "loopCount", "playControl", "renderMode", "replacementImages", "tapAreaDebuggable", "tapAreas", "Lcom/alibaba/fastjson/JSONArray;", "textDelegate", "build", AtomString.ATOM_object, "", "getDefaultValueForStringAttr", "key", "", "onBindEvent", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "weakView", "Landroid/view/View;", "eventId", "onClone", "widgetNode", "deepClone", "", "onCreateView", "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "onRenderView", "animationView", "onSetListAttribute", AtomString.ATOM_EXT_attr, "onSetStringAttribute", "Builder", "Companion", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public class DXMALottieViewWidgetNode extends DXWidgetNode {
    public static final long DXMALOTTIEVIEW_FONT = 34149272427L;
    public static final long DXMALOTTIEVIEW_ISBOLD = 9423384817756195L;
    public static final long DXMALOTTIEVIEW_JSONSTRING = 9091485043305760827L;
    public static final long DXMALOTTIEVIEW_JSONURL = 4991369220069624564L;
    public static final long DXMALOTTIEVIEW_LOOPCOUNT = 2086518323790794956L;
    public static final long DXMALOTTIEVIEW_MALOTTIEVIEW = -7827222248633552986L;
    public static final long DXMALOTTIEVIEW_ONAREATAPED = -2582590095492756913L;
    public static final long DXMALOTTIEVIEW_ONCANCEL = 5288679758315475755L;
    public static final long DXMALOTTIEVIEW_ONCOMPLETED = 2873651788935849093L;
    public static final long DXMALOTTIEVIEW_ONREPEAT = 5288746714156027718L;
    public static final long DXMALOTTIEVIEW_ONSTART = 5176478572008687858L;
    public static final long DXMALOTTIEVIEW_PLAYCONTROL = 681874255820305570L;
    public static final long DXMALOTTIEVIEW_RENDERMODE = 8819004586453307919L;
    public static final long DXMALOTTIEVIEW_REPLACEMENTIMAGES = -686869780255228937L;
    public static final long DXMALOTTIEVIEW_TAPAREADEBUGGABLE = 6421984658367506097L;
    public static final long DXMALOTTIEVIEW_TAPAREAS = 6746385450873234233L;
    public static final long DXMALOTTIEVIEW_TEXTDELEGATE = -3611250641858826260L;
    private String font;
    private String jsonString;
    private String jsonUrl;
    private String playControl;
    private String renderMode;
    private String replacementImages;
    private String tapAreaDebuggable;
    private JSONArray tapAreas;
    private String textDelegate;
    private String loopCount = "1";
    private String isBold = "false";
    private final String TAG = "MALottie";

    /* JADX INFO: compiled from: DXMALottieViewWidgetNode.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/android/megadesign/dx/view/DXMALottieViewWidgetNode$Builder;", "Lcom/taobao/android/dinamicx/widget/IDXBuilderWidgetNode;", "()V", "build", "Lcom/taobao/android/dinamicx/widget/DXWidgetNode;", AtomString.ATOM_object, "", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        @NotNull
        public DXWidgetNode build(@Nullable Object object) {
            return new DXMALottieViewWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    @NotNull
    public DXWidgetNode build(@Nullable Object object) {
        return new DXMALottieViewWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(@NotNull DXWidgetNode widgetNode, boolean deepClone) {
        Intrinsics.checkNotNullParameter(widgetNode, "widgetNode");
        if (widgetNode instanceof DXMALottieViewWidgetNode) {
            super.onClone(widgetNode, deepClone);
            DXMALottieViewWidgetNode dXMALottieViewWidgetNode = (DXMALottieViewWidgetNode) widgetNode;
            this.font = dXMALottieViewWidgetNode.font;
            this.isBold = dXMALottieViewWidgetNode.isBold;
            this.jsonString = dXMALottieViewWidgetNode.jsonString;
            this.jsonUrl = dXMALottieViewWidgetNode.jsonUrl;
            this.loopCount = dXMALottieViewWidgetNode.loopCount;
            this.playControl = dXMALottieViewWidgetNode.playControl;
            this.renderMode = dXMALottieViewWidgetNode.renderMode;
            this.textDelegate = dXMALottieViewWidgetNode.textDelegate;
            this.replacementImages = dXMALottieViewWidgetNode.replacementImages;
            this.tapAreaDebuggable = dXMALottieViewWidgetNode.tapAreaDebuggable;
            this.tapAreas = dXMALottieViewWidgetNode.tapAreas;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    @NotNull
    public View onCreateView(@NotNull Context context) {
        DXRuntimeContext dXRuntimeContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Utils.INSTANCE.utExposure("DXMALottieViewWidgetNode", MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("ctxName", context.getClass().getName())));
        MALottieView mALottieView = new MALottieView(context);
        try {
            LottieConfig.Companion companionFont = LottieConfig.INSTANCE.font(this.font);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(this.loopCount);
            boolean z = false;
            LottieConfig.Companion companionLottieUrl = companionFont.loopCount(intOrNull != null ? intOrNull.intValue() : 0).lottieUrl(this.jsonUrl);
            String str = this.playControl;
            String bizType = null;
            LottieConfig.Companion companionRenderMode = companionLottieUrl.playControl(str != null ? JSON.parseArray(str) : null).renderMode(this.renderMode);
            String str2 = this.textDelegate;
            LottieConfig.Companion companionTextBold = companionRenderMode.replaceTexts(str2 != null ? JSON.parseArray(str2) : null).textBold(Boolean.parseBoolean(this.isBold));
            String str3 = this.replacementImages;
            LottieConfig.Companion companionReplaceImages = companionTextBold.replaceImages(str3 != null ? JSON.parseArray(str3) : null);
            DXWidgetNode sourceWidget = getSourceWidget();
            if (sourceWidget != null && (dXRuntimeContext = sourceWidget.getDXRuntimeContext()) != null) {
                bizType = dXRuntimeContext.getBizType();
            }
            LottieConfig.Companion companionTapArea = companionReplaceImages.bizId(bizType).tapArea(this.tapAreas);
            String str4 = this.tapAreaDebuggable;
            if (str4 != null && Boolean.parseBoolean(str4)) {
                z = true;
            }
            mALottieView.setUpWithConfig(companionTapArea.tapAreaDebuggable(z).create());
        } catch (Throwable th) {
            TLog.loge(ConstantKt.MODULE_NAME, this.TAG, "DXMALottieViewWidgetNode render error " + th);
        }
        return (View) mALottieView;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(@NotNull Context context, @NotNull View animationView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        super.onRenderView(context, animationView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(@NotNull Context context, @Nullable final View weakView, long eventId) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (weakView == 0 || !(weakView instanceof MALottieView)) {
            return;
        }
        if (eventId == DXMALOTTIEVIEW_ONCOMPLETED) {
            MALottieView mALottieView = (MALottieView) weakView;
            mALottieView.removeAllAnimatorListeners();
            mALottieView.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.taobao.android.megadesign.dx.view.DXMALottieViewWidgetNode.onBindEvent.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@Nullable Animator animation) {
                    DXMALottieViewWidgetNode.this.postEvent(new DXEvent(DXMALottieViewWidgetNode.DXMALOTTIEVIEW_ONSTART));
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@Nullable Animator animation) {
                    Object tag = weakView.getTag(C20053R.string.tag_lottie_play_control);
                    if (!(tag instanceof JSONArray)) {
                        tag = null;
                    }
                    JSONArray jSONArray = (JSONArray) tag;
                    if (jSONArray == null || jSONArray.isEmpty()) {
                        DXMALottieViewWidgetNode.this.postEvent(new DXEvent(DXMALottieViewWidgetNode.DXMALOTTIEVIEW_ONCOMPLETED));
                        return;
                    }
                    JSONObject jSONObject = jSONArray.getJSONObject(0);
                    if (jSONObject != null) {
                        try {
                            MALottieView mALottieView2 = (MALottieView) weakView;
                            String string = jSONObject.getString("start");
                            Intrinsics.checkNotNullExpressionValue(string, "config.getString(\"start\")");
                            int i = Integer.parseInt(string);
                            String string2 = jSONObject.getString("end");
                            Intrinsics.checkNotNullExpressionValue(string2, "config.getString(\"end\")");
                            mALottieView2.setMinAndMaxFrame(i, Integer.parseInt(string2));
                            MALottieView mALottieView3 = (MALottieView) weakView;
                            String string3 = jSONObject.getString("loopCount");
                            Intrinsics.checkNotNullExpressionValue(string3, "config.getString(\"loopCount\")");
                            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string3);
                            mALottieView3.setRepeatCount(intOrNull != null ? intOrNull.intValue() : 0);
                        } catch (NumberFormatException unused) {
                        }
                        jSONArray.remove(jSONObject);
                        ((MALottieView) weakView).playAnimation();
                        weakView.setTag(C20053R.string.tag_lottie_play_control, jSONArray);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@Nullable Animator animation) {
                    DXMALottieViewWidgetNode.this.postEvent(new DXEvent(DXMALottieViewWidgetNode.DXMALOTTIEVIEW_ONCANCEL));
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@Nullable Animator animation) {
                    DXMALottieViewWidgetNode.this.postEvent(new DXEvent(DXMALottieViewWidgetNode.DXMALOTTIEVIEW_ONREPEAT));
                }
            });
        } else if (eventId == DXMALOTTIEVIEW_ONAREATAPED) {
            ((MALottieView) weakView).setOnAreaClickEventListener(new MALottieView.OnAreaClickEventListener() { // from class: com.taobao.android.megadesign.dx.view.DXMALottieViewWidgetNode.onBindEvent.2
                @Override // com.taobao.android.megadesign.anim.lottie.MALottieView.OnAreaClickEventListener
                public void onAreaClick(int index) {
                    DXEvent dXEvent = new DXEvent(DXMALottieViewWidgetNode.DXMALOTTIEVIEW_ONAREATAPED);
                    HashMap map = new HashMap();
                    DXExprVar dXExprVarOfString = DXExprVar.ofString(String.valueOf(index));
                    Intrinsics.checkNotNullExpressionValue(dXExprVarOfString, "DXExprVar.ofString(index.toString())");
                    map.put("tapIndex", dXExprVarOfString);
                    dXEvent.setArgs(map);
                    DXMALottieViewWidgetNode.this.postEvent(dXEvent);
                }
            });
        }
        super.onBindEvent(context, weakView, eventId);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long key, @NotNull JSONArray attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        if (key == DXMALOTTIEVIEW_TAPAREAS) {
            this.tapAreas = attr;
        } else {
            super.onSetListAttribute(key, attr);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long key, @NotNull String attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        if (key == DXMALOTTIEVIEW_JSONSTRING) {
            this.jsonString = attr;
            return;
        }
        if (key == DXMALOTTIEVIEW_JSONURL) {
            this.jsonUrl = attr;
            return;
        }
        if (key == DXMALOTTIEVIEW_LOOPCOUNT) {
            this.loopCount = attr;
            return;
        }
        if (key == DXMALOTTIEVIEW_PLAYCONTROL) {
            this.playControl = attr;
            return;
        }
        if (key == DXMALOTTIEVIEW_RENDERMODE) {
            this.renderMode = attr;
            return;
        }
        if (key == DXMALOTTIEVIEW_REPLACEMENTIMAGES) {
            this.replacementImages = attr;
            return;
        }
        if (key == DXMALOTTIEVIEW_TEXTDELEGATE) {
            this.textDelegate = attr;
            return;
        }
        if (key == 34149272427L) {
            this.font = attr;
            return;
        }
        if (key == DXMALOTTIEVIEW_TAPAREADEBUGGABLE) {
            this.tapAreaDebuggable = attr;
        } else if (key == 9423384817756195L) {
            this.isBold = attr;
        } else {
            super.onSetStringAttribute(key, attr);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    @Nullable
    public String getDefaultValueForStringAttr(long key) {
        if (key == 9423384817756195L) {
            return "false";
        }
        if (key == DXMALOTTIEVIEW_LOOPCOUNT) {
            return "0";
        }
        return super.getDefaultValueForStringAttr(key);
    }
}
