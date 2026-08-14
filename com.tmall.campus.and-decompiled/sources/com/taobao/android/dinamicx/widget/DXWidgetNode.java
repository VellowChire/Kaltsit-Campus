package com.taobao.android.dinamicx.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.collection.LongSparseArray;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.property.ScreenTool;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXDarkModeCenter;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXPipelineCacheManager;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRenderPipeline;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.bindingx.DXBindingXSpec;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.eventchain.DXEventChains;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.DXEventNode;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.DXScriptNode;
import com.taobao.android.dinamicx.expression.DXSerialBlockNode;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXGeneralMsgCenterEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.model.DXLayoutParamAttribute;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.loader.DXLanguageLoader;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dinamicx.widget.css.DXAnimationHolder;
import com.taobao.android.dinamicx.widget.css.DXTransformUtils;
import com.taobao.android.dinamicx.widget.css.DXTransitionUtils;
import com.taobao.android.dinamicx.widget.event.DXControlEventCenter;
import com.taobao.android.dinamicx.widget.event.DXPipelineScheduleEvent;
import com.taobao.android.dinamicx.widget.richtext.DXImageSpanWidgetNode;
import com.taobao.android.dinamicx.widget.richtext.DXTextSpanWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXA11yUtils;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import com.taobao.android.dinamicx_smooth_butter.DXConstAttribute;
import com.taobao.android.dinamicx_smooth_butter.IButterNode;
import com.taobao.android.dinamicx_smooth_butter.INativeLayout;
import com.taobao.android.dxv4common.model.node.DXV4Properties;
import com.taobao.android.dxv4common.model.node.IDXEventProperty;
import com.taobao.android.dxv4common.model.variable.DXVariableInfo;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXWidgetNode implements IDXBuilderWidgetNode, IDXFlattenNode, IButterNode {
    public static final int ACCESSIBILITY_AUTO = 3;
    public static final int ACCESSIBILITY_DEF = -1;
    public static final int ACCESSIBILITY_OFF = 0;
    public static final int ACCESSIBILITY_OFF_CHILD = 2;
    public static final int ACCESSIBILITY_ON = 1;
    public static final int BORDER_TYPE_DASH = 1;
    public static final int BORDER_TYPE_NORMAL = 0;
    public static final int DIRECTION_NOT_SET = -1;
    public static final int DXGRAVITY_RLT_DELTA = 6;
    public static final int DXGravityCenter = 4;
    public static final int DXGravityCenterBottom = 5;
    public static final int DXGravityCenterTop = 3;
    public static final int DXGravityLeftBottom = 2;
    public static final int DXGravityLeftCenter = 1;
    public static final int DXGravityLeftTop = 0;
    public static final int DXGravityRightBottom = 8;
    public static final int DXGravityRightCenter = 7;
    public static final int DXGravityRightTop = 6;
    public static final long DXVIEW_ISRELAYOUTBOUNDARY = 350727206366142343L;
    public static final long DXVIEW_NEEDPOSTPREPAREBINDEVENT = -4260932846646087288L;
    public static final long DXVIEW_ONCREATEVIEW = 188822591186414296L;
    public static final long DXVIEW_ROTATIONX = 4617826730867065809L;
    public static final long DXVIEW_ROTATIONY = 4617826730867066322L;
    public static final long DXVIEW_ROTATIONZ = 4617826730867066835L;
    public static final long DXVIEW_SCALEX = 10147632719833830L;
    public static final long DXVIEW_SCALEY = 10147632719833895L;
    private static final long DXVIEW_TBORDERJSON = -1688385493169466985L;
    public static final long DXVIEW_TRANSLATIONX = -5563329329641359597L;
    public static final long DXVIEW_TRANSLATIONY = -5563329329641355500L;
    public static final int DX_BUTTER_FLAGS_NEED_UPDATE_LAYOUT_PARAMS = 1;
    public static final int DX_PROPERTY_MASK_NODE_ACCESSIBILITY = 32;
    public static final int DX_PROPERTY_MASK_NODE_ANIMATION = 256;
    public static final int DX_PROPERTY_MASK_NODE_BORDER = 16;
    public static final int DX_PROPERTY_MASK_NODE_COMMON = 64;
    public static final int DX_PROPERTY_MASK_NODE_CORNER = 8;
    public static final int DX_PROPERTY_MASK_NODE_FRAME = 128;
    public static final int DX_PROPERTY_MASK_NODE_LOW_FREQUENCY_PROPERTY = 4;
    public static final int DX_PROPERTY_MASK_NODE_MARGIN = 2;
    public static final int DX_PROPERTY_MASK_NODE_PADDING = 1;
    public static final int DX_VIEW_EVENTRESPONSEMODE_DISABLE_ALL = 3;
    public static final int DX_VIEW_EVENTRESPONSEMODE_DISABLE_CHILD = 2;
    public static final int DX_VIEW_EVENTRESPONSEMODE_DISABLE_SELF = 1;
    public static final int DX_VIEW_EVENTRESPONSEMODE_NORMAL = 0;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_ALPHA = 1;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_HEIGHT = 4;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_ROTATION_X = 256;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_ROTATION_Y = 512;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_ROTATION_Z = 1024;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_SCALE_X = 8;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_SCALE_Y = 16;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_TRANSLATION_X = 32;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_TRANSLATION_Y = 64;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_TRANSLATION_Z = 128;
    public static final int DX_WIDGET_NODE_ANIMATING_PROPERTY_WIDTH = 2;
    public static final int DX_WIDGET_NODE_ATTR_PARSED = 2;
    public static final int DX_WIDGET_NODE_BIND_CHILD_CALLED = 4096;
    public static final int DX_WIDGET_NODE_BIND_CHILD_CALLED_NEED_CHECK = 524288;
    public static final int DX_WIDGET_NODE_EFFECT_EXECUTED = 1048576;
    public static final int DX_WIDGET_NODE_FLATTEND = 128;
    public static final int DX_WIDGET_NODE_FORCE_LAYOUT = 16384;
    public static final int DX_WIDGET_NODE_IS_PRE_RENDERED = 8192;
    public static final int DX_WIDGET_NODE_LAID_OUT = 32;
    public static final int DX_WIDGET_NODE_MEASURED = 8;
    public static final int DX_WIDGET_NODE_NEED_AP_PARSED = 2097152;
    public static final int DX_WIDGET_NODE_NEED_FLATTEN = 64;
    public static final int DX_WIDGET_NODE_NEED_LAYOUT = 16;
    public static final int DX_WIDGET_NODE_NEED_MEASURE = 4;
    public static final int DX_WIDGET_NODE_NEED_MEASURE_BEFORE_LAYOUT = 4194304;
    public static final int DX_WIDGET_NODE_NEED_PARSE = 1;
    public static final int DX_WIDGET_NODE_NEED_RENDER = 256;
    public static final int DX_WIDGET_NODE_PARSED = 32768;
    public static final int DX_WIDGET_NODE_PARSE_IN_MEASURE = 1024;
    public static final int DX_WIDGET_NODE_RENDERED = 512;
    public static final int DX_WIDGET_NODE_STATUS_DEFAULT = -1;
    public static final int DX_WIDGET_NODE_STATUS_EXPAND = 1;
    public static final int DX_WIDGET_NODE_STATUS_FLATTEN = 2;
    public static final int DX_WIDGET_NODE_STATUS_SKIP = 3;
    public static final int DX_WIDGET_NODE_VARIABLE_PARSED = 131072;
    public static final int DX_WIDGET_NODE_VIEW_FROM_CACHE = 65536;
    public static final int DX_WIDGET_NODE_VISIBILITY_PARSED = 2048;
    public static final int GONE = 2;
    public static final int INVISIBLE = 1;
    public static final int IS_ACCESSIBILITY_FALSE = 0;
    public static final int IS_ACCESSIBILITY_TRUE = 1;
    public static final int LAYOUT_DIRECTION_LTR = 0;
    public static final int LAYOUT_DIRECTION_RTL = 1;
    public static final int LAYOUT_GRAVITY_INIT_MASK = 1;
    public static final int LISTDATA_INIT_MASK = 2;
    public static final int MATCH_CONTENT = -2;
    public static final int MATCH_PARENT = -1;
    public static final int MEASURED_HEIGHT_STATE_SHIFT = 16;
    public static final int MEASURED_SIZE_MASK = 16777215;
    public static final int MEASURED_STATE_MASK = -16777216;
    public static final int MEASURED_STATE_TOO_SMALL = 16777216;

    /* JADX INFO: renamed from: NO */
    public static final int f71236NO = 0;
    static final int POOL_SIZE_MAX = 10;
    static final int POOL_SIZE_MID = 6;
    static final int POOL_SIZE_MIN = 3;
    public static final int VISIBLE = 0;
    public static final int YES = 1;
    int animationFlags;
    private DXAnimationHolder animationHolder;
    JSONObject animationObj;
    private int autoId;
    Map<String, DXBindingXSpec> bindingXExecutingMap;
    Map<String, DXBindingXSpec> bindingXSpecMap;
    int butterFlags;
    List<DXWidgetNode> children;
    private int childrenCount;
    DXRuntimeContext dXRuntimeContext;
    private DXEventChains dxEventChains;
    private byte[] dxExprBytes;
    DXNodeAccessibility dxNodeAccessibility;
    DXNodeAnimation dxNodeAnimation;
    DXNodeBorder dxNodeBorder;
    DXNodeCommon dxNodeCommon;
    DXNodeConstantProperty dxNodeConstantProperty;
    DXNodeCorner dxNodeCorner;
    DXNodeFrame dxNodeFrame;
    DXNodeLowFrequencyProperty dxNodeLowFrequencyProperty;
    DXNodeMargin dxNodeMargin;
    DXNodePadding dxNodePadding;
    DXOriginTreeProperty dxOriginTreeProperty;
    private DXWidgetNode dxRootWidgetCache;
    DXV3VariableInfo dxv3VariableInfo;
    DXV4Properties dxv4Properties;
    private JSONArray exportMethods;
    DXFlattenNode flattenNode;
    private boolean hasHandleDark;
    protected boolean isEnableButter;
    boolean isFlatten;
    protected boolean isViewStub;
    private int lastAutoId;
    int layoutHeight;
    int layoutWidth;
    DXLongSparseArray<Long> mMeasureCache;
    private View nativeView;
    boolean needSetBackground;
    DXOriginInfo originInfo;
    DXWidgetNode parentWidget;
    int privateFlags;
    private int propertyDeepCloneFlag;
    int propertyInitFlag;
    private DXLayoutParamAttribute realLayoutAttribute;
    private WeakReference<DXWidgetNode> referenceNode;
    DXLongSparseArray<Double> screenAttrNode;
    private WeakReference<DXWidgetNode> sourceWidgetWR;
    private IDXWidgetNodeStrategy strategy;
    String userId;
    private ViewGroup viewContainer;
    private DXExprNode viewStubExprNode;
    private WeakReference<View> weakView;
    public static final int TAG_WIDGET_NODE = C19660R.id.dinamicXWidgetNodeTag;
    private static boolean sAlwaysRemeasureExactly = false;
    private static ThreadLocal<DXLayoutParamAttribute> attributeThreadLocal = new ThreadLocal<>();
    private int status = -1;
    private boolean isAlreadyExpand = false;
    private int sourceAutoId = -1;
    private boolean measureCacheInvalidation = false;
    private boolean viewMatrixChanged = false;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXAnimatingPropertyFlag {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXGravity {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXNodePropertyInitMask {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXWidgetNodeStatFlag {
    }

    public static int combineMeasuredStates(int i, int i2) {
        return i | i2;
    }

    public static int getAbsoluteGravity(int i, int i2) {
        return (i2 != 0 && i2 == 1) ? (i == 0 || i == 1 || i == 2) ? i + 6 : (i == 6 || i == 7 || i == 8) ? i - 6 : i : i;
    }

    public void bindRenderOptions(DXRenderOptions dXRenderOptions) {
    }

    public boolean extraHandleDark() {
        return false;
    }

    public Object getDefaultValueForAttr(long j) {
        return null;
    }

    public double getDefaultValueForDoubleAttr(long j) {
        return 0.0d;
    }

    public int getDefaultValueForIntAttr(long j) {
        if (DXHashConstant.DX_VIEW_WIDTH == j || DXHashConstant.DX_VIEW_HEIGHT == j || DXHashConstant.DX_VIEW_MARGINLEFT == j || DXHashConstant.DX_VIEW_MARGINRIGHT == j || DXHashConstant.DX_VIEW_MARGINTOP == j || DXHashConstant.DX_VIEW_MARGINBOTTOM == j || DXHashConstant.DX_VIEW_PADDINGLEFT == j || DXHashConstant.DX_VIEW_PADDINGRIGHT == j || DXHashConstant.DX_VIEW_PADDINGTOP == j || DXHashConstant.DX_VIEW_PADDINGBOTTOM == j || DXHashConstant.DX_VIEW_GRAVITY == j || DXHashConstant.DX_VIEW_CHILDGRAVITY == j || DXHashConstant.DX_VIEW_DIRECTION == j || DXHashConstant.DX_VIEW_VISIBILITY == j || DXHashConstant.DX_VIEW_BORDERWIDTH == j || DXHashConstant.DX_VIEW_BORDERCOLOR == j || DXHashConstant.DX_VIEW_BORDERTYPE == j || DXHashConstant.DX_VIEW_DISABLEDARKMODE == j || DXHashConstant.DX_VIEW_EVENTRESPONSEMODE == j || DXHashConstant.DX_VIEW_SOFTWARE_RENDER == j) {
            return 0;
        }
        return (DXHashConstant.DX_VIEW_ALPHA == j || DXHashConstant.DX_VIEW_ENABLED == j || j == DXHashConstant.DXVIEW_SHOULDUPDATE) ? 1 : 0;
    }

    public JSONArray getDefaultValueForListAttr(long j) {
        return null;
    }

    public long getDefaultValueForLongAttr(long j) {
        return 0L;
    }

    public JSONObject getDefaultValueForMapAttr(long j) {
        return null;
    }

    public Object getDefaultValueForObjectAttr(long j) {
        return null;
    }

    public Map<String, WeakReference<DXWidgetNode>> getDxUserIdMap() {
        return null;
    }

    public int getNextLocationOffset(DXWidgetNode dXWidgetNode) {
        return 0;
    }

    public void onBeforeBindChildData() {
    }

    public void onBeforeBindChildDataWithButter() {
    }

    public void onBeginParser() {
    }

    public void onBeginParser(boolean z) {
    }

    public void onDiff(DXWidgetNode dXWidgetNode) {
    }

    public void onEndParser() {
    }

    public void onEndParser(boolean z) {
    }

    public void onEndSetConstAttribute(Context context) {
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public void onRenderView(Context context, View view) {
    }

    public void onSetDoubleAttribute(long j, double d) {
    }

    public void onSetIntAttribute(long j, int i) {
    }

    public void onSetListAttribute(long j, JSONArray jSONArray) {
    }

    public void onSetLongAttribute(long j, long j2) {
    }

    public void onSetMapAttribute(long j, JSONObject jSONObject) {
    }

    public void onSetObjAttribute(long j, Object obj) {
    }

    public void onSetStringAttribute(long j, String str) {
    }

    public void onSetUserDefinedListAttribute(long j, List<Object> list) {
    }

    public int reusePoolMaxSize() {
        return 20;
    }

    public void setAlreadyExpand(boolean z) {
    }

    public void setClipChildren(boolean z) {
    }

    public boolean supportReuse() {
        return false;
    }

    public void setEnableButter(boolean z) {
        this.isEnableButter = z;
    }

    public boolean isEnableButter() {
        return this.isEnableButter;
    }

    public DXExprNode getViewStubExprNode() {
        return this.viewStubExprNode;
    }

    public boolean isViewStub() {
        return this.isViewStub;
    }

    public void updateStatus(int i) {
        this.status = i;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isAlreadyExpand() {
        return this.isAlreadyExpand;
    }

    public void setStrategy(IDXWidgetNodeStrategy iDXWidgetNodeStrategy) {
        this.strategy = iDXWidgetNodeStrategy;
    }

    public ViewGroup getViewContainer() {
        return this.viewContainer;
    }

    public void setViewContainer(View view) {
        this.viewContainer = (ViewGroup) view;
    }

    public void handleViewStub() {
        this.isViewStub = true;
    }

    public void setViewStubExprNode(DXExprNode dXExprNode) {
        this.viewStubExprNode = dXExprNode;
    }

    public DXEventChains getDxEventChains() {
        return this.dxEventChains;
    }

    public void setDxEventChains(DXEventChains dXEventChains) {
        this.dxEventChains = dXEventChains;
    }

    public int getVisibility() {
        DXNodeCommon dXNodeCommon = this.dxNodeCommon;
        if (dXNodeCommon == null) {
            return 0;
        }
        return dXNodeCommon.visibility;
    }

    public int getVirtualChildCount() {
        return this.childrenCount;
    }

    public DXWidgetNode getChildAt(int i) {
        List<DXWidgetNode> list;
        if (i < 0 || i >= this.childrenCount || (list = this.children) == null) {
            return null;
        }
        return list.get(i);
    }

    public int getSuggestedMinimumHeight() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return 0;
        }
        return dXNodeLowFrequencyProperty.minHeight;
    }

    public void layoutWithButter(int i, int i2, int i3, int i4) {
        onLayout(setFrame(i, i2, i3, i4), i, i2, i3, i4);
    }

    public final void layout(int i, int i2, int i3, int i4) {
        IDXWidgetNodeStrategy iDXWidgetNodeStrategy = this.strategy;
        if (iDXWidgetNodeStrategy != null) {
            iDXWidgetNodeStrategy.layout(this, i, i2, i3, i4);
        } else {
            defaultLayout(i, i2, i3, i4);
        }
    }

    public void defaultLayout(int i, int i2, int i3, int i4) {
        try {
            int i5 = this.privateFlags;
            if ((i5 & 4) != 0 || (i5 & 4194304) != 0) {
                onMeasure(getOldWidthMeasureSpec(), getOldHeightMeasureSpec());
                this.privateFlags = (this.privateFlags & (-4194309)) | 8;
                if (DXConfigCenter.isFixMeasureOnLayout()) {
                    this.privateFlags |= 16;
                }
            }
            boolean frame = setFrame(i, i2, i3, i4);
            if (frame || (this.privateFlags & 16) == 16) {
                onLayout(frame, i, i2, i3, i4);
                this.privateFlags &= -17;
                DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
                if (dXRuntimeContext != null && dXRuntimeContext.isRefreshPart()) {
                    this.privateFlags |= 256;
                }
            }
            this.privateFlags = (this.privateFlags & (-16385)) | 32;
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            DXRuntimeContext dXRuntimeContext2 = getDXRuntimeContext();
            if (dXRuntimeContext2 == null || dXRuntimeContext2.getDxError() == null) {
                return;
            }
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_LAYOUT, DXError.DXERROR_DETAIL_ON_LAYOUT_ERROR);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(e);
            dXRuntimeContext2.getDxError().dxErrorInfoList.add(dXErrorInfo);
        }
    }

    public boolean setFrame(int i, int i2, int i3, int i4) {
        if (getLeft() == i && getRight() == i3 && getTop() == i2 && getBottom() == i4) {
            return false;
        }
        setLeft(i);
        setTop(i2);
        setRight(i3);
        setBottom(i4);
        return true;
    }

    public List<DXWidgetNode> getChildren() {
        return this.children;
    }

    public int getChildrenCount() {
        return this.childrenCount;
    }

    public final void addChild(DXWidgetNode dXWidgetNode) {
        addChild(dXWidgetNode, true);
    }

    public final void addChild(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || dXWidgetNode == this) {
            return;
        }
        if (this.children == null) {
            this.children = new ArrayList();
            this.childrenCount = 0;
        }
        this.children.add(dXWidgetNode);
        this.childrenCount++;
        dXWidgetNode.parentWidget = this;
        DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
        if (dXRuntimeContext == null || !z) {
            return;
        }
        dXWidgetNode.dXRuntimeContext = dXRuntimeContext.cloneWithWidgetNode(dXWidgetNode);
    }

    public final DXWidgetNode removeChildAt(int i) {
        List<DXWidgetNode> list = this.children;
        if (list == null) {
            return null;
        }
        if (i >= list.size() || i < 0) {
            throw new IndexOutOfBoundsException("index: " + i + "  size: " + this.children.size());
        }
        this.childrenCount--;
        return this.children.remove(i);
    }

    public void insertChild(DXWidgetNode dXWidgetNode, int i) {
        insertChild(dXWidgetNode, i, true);
    }

    public void insertChild(DXWidgetNode dXWidgetNode, int i, boolean z) {
        if (dXWidgetNode == null || dXWidgetNode == this || i > this.childrenCount) {
            return;
        }
        if (this.children == null) {
            this.children = new ArrayList();
            this.childrenCount = 0;
        }
        this.children.add(i, dXWidgetNode);
        this.childrenCount++;
        dXWidgetNode.parentWidget = this;
        DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
        if (dXRuntimeContext == null || !z) {
            return;
        }
        dXWidgetNode.dXRuntimeContext = dXRuntimeContext.cloneWithWidgetNode(dXWidgetNode);
    }

    public void removeAllChild() {
        List<DXWidgetNode> list = this.children;
        if (list == null) {
            this.childrenCount = 0;
        } else {
            list.clear();
            this.childrenCount = 0;
        }
    }

    public void addLanguageConfig(String str, JSONObject jSONObject) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
        if (dXNodeConstantProperty.languageMap == null) {
            dXNodeConstantProperty.languageMap = new ConcurrentHashMap();
        }
        this.dxNodeConstantProperty.languageMap.put(str, jSONObject);
    }

    public synchronized void addLanguageConfigSync(String str, JSONObject jSONObject) {
        try {
            if (this.dxNodeConstantProperty == null) {
                this.dxNodeConstantProperty = new DXNodeConstantProperty();
            }
            DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
            if (dXNodeConstantProperty.languageMap == null) {
                dXNodeConstantProperty.languageMap = new ConcurrentHashMap();
            }
            this.dxNodeConstantProperty.languageMap.put(str, jSONObject);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public String getLanguageString(String str, String str2) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        if (this.dxNodeConstantProperty.languageMap == null) {
            DXLanguageLoader.syncLoadData(this);
        }
        Map<String, JSONObject> map = this.dxNodeConstantProperty.languageMap;
        if (map == null) {
            return "";
        }
        JSONObject jSONObject = map.get(str);
        String str3 = jSONObject == null ? "" : (String) jSONObject.get(str2);
        if (!TextUtils.isEmpty(str3) || str.equals("zh_CN")) {
            return str3;
        }
        JSONObject jSONObject2 = this.dxNodeConstantProperty.languageMap.get("zh_CN");
        return jSONObject2 == null ? "" : (String) jSONObject2.get(str2);
    }

    public void removeChildWithAutoId(int i) {
        if (this.children == null || this.childrenCount == 0) {
            return;
        }
        for (int i2 = 0; i2 < this.childrenCount; i2++) {
            if (this.children.get(i2).autoId == i) {
                this.children.remove(i2);
                this.childrenCount--;
                return;
            }
        }
    }

    public int replaceChild(DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2) {
        if (!(this instanceof DXLayout) || dXWidgetNode2 == null) {
            return -1;
        }
        int i = 0;
        while (true) {
            if (i >= getChildrenCount()) {
                i = -1;
                break;
            }
            if (getChildAt(i).getAutoId() == dXWidgetNode2.getAutoId()) {
                break;
            }
            i++;
        }
        if (i != -1) {
            removeChildWithAutoId(dXWidgetNode2.getAutoId());
            insertChild(dXWidgetNode, i);
        }
        return i;
    }

    public void newEventHandlersExprNode(int i) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.eventHandlersExprNode = new DXLongSparseArray<>(i);
    }

    public void newVariableInfo() {
        this.dxv3VariableInfo = new DXV3VariableInfo();
    }

    public DXV3VariableInfo getDxv3VariableInfo() {
        return this.dxv3VariableInfo;
    }

    public LongSparseArray<DXExprNode> getEventHandlersExprNode() {
        DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
        if (dXNodeConstantProperty == null) {
            return null;
        }
        return dXNodeConstantProperty.eventHandlersExprNode;
    }

    public void newConstAttributeMap(int i) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.constAttribute = new DXLongSparseArray<>(i);
    }

    public LongSparseArray<DXConstAttribute> getConstAttributeMap() {
        DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
        if (dXNodeConstantProperty == null) {
            return null;
        }
        return dXNodeConstantProperty.constAttribute;
    }

    public void newDataParsersExprNode(int i) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.dataParsersExprNode = new DXLongSparseArray<>(i);
    }

    public LongSparseArray<DXExprNode> getDataParsersExprNode() {
        DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
        if (dXNodeConstantProperty == null) {
            return null;
        }
        return dXNodeConstantProperty.dataParsersExprNode;
    }

    @Nullable
    public DXLongSparseArray<Double> getScreenAttrNodeArray() {
        return this.screenAttrNode;
    }

    public boolean validScreenAttrNodeArray() {
        DXLongSparseArray<Double> dXLongSparseArray;
        return (DXScreenConfig.isPhone() || (dXLongSparseArray = this.screenAttrNode) == null || dXLongSparseArray.size() == 0 || !getStatInPrivateFlags(2097152)) ? false : true;
    }

    public void initScreenAttrNodeArray(int i) {
        if (DXScreenConfig.isPhone() || this.screenAttrNode != null) {
            return;
        }
        if (i <= 0) {
            i = 10;
        }
        this.screenAttrNode = new DXLongSparseArray<>(i);
    }

    public boolean needParseAP() {
        return validScreenAttrNodeArray() && getStatInPrivateFlags(2097152) && this.dXRuntimeContext.isRefreshPart();
    }

    public void parseAp() {
        if (getScreenAttrNodeArray() != null) {
            for (int i = 0; i < getScreenAttrNodeArray().size(); i++) {
                long jKeyAt = getScreenAttrNodeArray().keyAt(i);
                setIntAttribute(jKeyAt, DXScreenTool.getPx(getEngine(), getDXRuntimeContext().getContext(), String.valueOf(getScreenAttrNodeArray().get(jKeyAt)), 0));
            }
            setStatFlag(4);
        }
        unsetStatFlag(2097152);
    }

    public void newEnumMap() {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.enumMap = new DXLongSparseArray<>();
    }

    public DXLongSparseArray<Map<String, Integer>> getEnumMap() {
        DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
        if (dXNodeConstantProperty == null) {
            return null;
        }
        return dXNodeConstantProperty.enumMap;
    }

    public int getAutoId() {
        return this.autoId;
    }

    public void setAutoId(int i) {
        this.autoId = i;
    }

    public DXRuntimeContext getDXRuntimeContext() {
        return this.dXRuntimeContext;
    }

    public void setDXRuntimeContext(DXRuntimeContext dXRuntimeContext) {
        this.dXRuntimeContext = dXRuntimeContext;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public WeakReference<View> getWRView() {
        if (this.isEnableButter) {
            return this.weakView;
        }
        if (DXABGlobalManager.isOpenFlattenOpt() && getFlattenNode() != null) {
            return getFlattenNode().getWRView();
        }
        return this.weakView;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public View getNativeView() {
        if (this.isEnableButter) {
            return this.nativeView;
        }
        if (DXABGlobalManager.isOpenFlattenOpt() && getFlattenNode() != null) {
            return getFlattenNode().getView();
        }
        WeakReference<View> weakReference = this.weakView;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setWRView(WeakReference<View> weakReference) {
        this.weakView = weakReference;
    }

    public final void measure(int i, int i2) {
        IDXWidgetNodeStrategy iDXWidgetNodeStrategy = this.strategy;
        if (iDXWidgetNodeStrategy != null) {
            iDXWidgetNodeStrategy.measure(this, i, i2);
        } else {
            defaultMeasure(i, i2);
        }
    }

    public void measureWithButter(int i, int i2) {
        onMeasure(i, i2);
    }

    public void defaultMeasure(int i, int i2) {
        try {
            boolean z = true;
            boolean z2 = (this.privateFlags & 16384) == 16384;
            boolean z3 = (i == getOldWidthMeasureSpec() && i2 == getOldHeightMeasureSpec()) ? false : true;
            boolean z4 = DXMeasureSpec.getMode(i) == 1073741824 && DXMeasureSpec.getMode(i2) == 1073741824;
            boolean z5 = getMeasuredWidth() == DXMeasureSpec.getSize(i) && getMeasuredHeight() == DXMeasureSpec.getSize(i2);
            DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
            boolean statInPrivateFlags = (dXRuntimeContext == null || !dXRuntimeContext.isRefreshPart()) ? false : getStatInPrivateFlags(4);
            setOldWidthMeasureSpec(i);
            setOldHeightMeasureSpec(i2);
            setViewMatrixChanged(z3);
            if (z4 && getStatInPrivateFlags(1024)) {
                setMeasuredDimension(DXMeasureSpec.getSize(i), DXMeasureSpec.getSize(i2));
                return;
            }
            if (!z3 || (!sAlwaysRemeasureExactly && z4 && z5)) {
                z = false;
            }
            if (z2 || z || statInPrivateFlags) {
                if (DXABGlobalManager.isOpenMeasureCache()) {
                    long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
                    if (this.mMeasureCache == null) {
                        this.mMeasureCache = new DXLongSparseArray<>(2);
                    }
                    Long l = this.mMeasureCache.get(j);
                    if (!this.measureCacheInvalidation && l != null) {
                        long jLongValue = l.longValue();
                        setMeasuredDimension((int) (jLongValue >> 32), (int) jLongValue);
                        this.privateFlags |= 4194304;
                    } else {
                        onMeasure(i, i2);
                        this.privateFlags &= -4194305;
                    }
                    DXLongSparseArray<Long> dXLongSparseArray = this.mMeasureCache;
                    DXNodeFrame dXNodeFrame = this.dxNodeFrame;
                    dXLongSparseArray.put(j, Long.valueOf((((long) dXNodeFrame.measuredWidth) << 32) | (4294967295L & ((long) dXNodeFrame.measuredHeight))));
                    this.measureCacheInvalidation = false;
                } else {
                    onMeasure(i, i2);
                }
                this.privateFlags = (this.privateFlags & (-5)) | 24;
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            DXRuntimeContext dXRuntimeContext2 = getDXRuntimeContext();
            if (dXRuntimeContext2 == null || dXRuntimeContext2.getDxError() == null) {
                return;
            }
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_MEASURE, 80006);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            dXRuntimeContext2.getDxError().dxErrorInfoList.add(dXErrorInfo);
        }
    }

    public static int resolveSize(int i, int i2) {
        return resolveSizeAndState(i, i2, 0) & 16777215;
    }

    public static int resolveSizeAndState(int i, int i2, int i3) {
        int mode = DXMeasureSpec.getMode(i2);
        int size = DXMeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                i = size;
            }
        } else if (size < i) {
            i = 16777216 | size;
        }
        return i | ((-16777216) & i3);
    }

    public static int getDefaultSize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    public final int getMeasuredState() {
        return (getMeasuredWidthAndState() & (-16777216)) | ((getMeasuredHeightAndState() >> 16) & InputDeviceCompat.SOURCE_ANY);
    }

    public final DXWidgetNode getVirtualChildAt(int i) {
        return getChildAt(i);
    }

    @Override // com.taobao.android.dinamicx.widget.IDXFlattenNode
    public final int getMeasuredHeight() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.measuredHeight & 16777215;
    }

    @Override // com.taobao.android.dinamicx.widget.IDXFlattenNode
    public final int getMeasuredWidth() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.measuredWidth & 16777215;
    }

    public final int getMeasuredWidthAndState() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.measuredWidth;
    }

    public final int getMeasuredHeightAndState() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.measuredHeight;
    }

    public int getWidth() {
        return getRight() - getLeft();
    }

    public int getHeight() {
        return getBottom() - getTop();
    }

    public final int getSuggestedMinimumWidth() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return 0;
        }
        return dXNodeLowFrequencyProperty.minWidth;
    }

    public final void setMeasuredDimension(int i, int i2) {
        setNodeFrameBeforeCheck();
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        dXNodeFrame.measuredWidth = i;
        dXNodeFrame.measuredHeight = i2;
    }

    public void setViewMatrixChanged(boolean z) {
        this.viewMatrixChanged = z;
    }

    public boolean isViewMatrixChanged() {
        return (this.viewMatrixChanged || getStatInAnimationFlag(2097152)) && !DXScreenConfig.isPhone();
    }

    private View getRealView() {
        if (DXABGlobalManager.isOpenFlattenOpt()) {
            if (getFlattenNode() == null) {
                return null;
            }
            return getFlattenNode().getView();
        }
        WeakReference<View> weakReference = this.weakView;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void createNativeView(Context context) {
        if (getNativeView() == null) {
            View viewOnCreateView = onCreateView(context);
            this.weakView = new WeakReference<>(viewOnCreateView);
            this.nativeView = viewOnCreateView;
            viewOnCreateView.setTag(TAG_WIDGET_NODE, this);
            postEvent(new DXEvent(DXVIEW_ONCREATEVIEW));
        }
    }

    public final View createView(Context context) {
        View view;
        View realView = getRealView();
        if (realView == null) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread() && getDXRuntimeContext() != null && getDXRuntimeContext().getEngineContext() != null && getDXRuntimeContext().getEngineContext().getEngine() != null && getDXRuntimeContext().getEngineContext().getEngine().getViewDiffCacheManager() != null && getDXRuntimeContext().getEngineContext().isSupportViewReuse() && (view = getDXRuntimeContext().getEngineContext().getEngine().getViewDiffCacheManager().getView(getDXRuntimeContext(), getClass())) != null) {
                getReferenceNode();
                this.privateFlags |= 256;
                if (DXABGlobalManager.isOpenFlattenOpt()) {
                    DXUtils.setFlattenNodeOnView(getFlattenNode(), view);
                } else {
                    DXUtils.setTagWidgetNodeOnView(view, this);
                }
                this.weakView = new WeakReference<>(view);
                if (isSoftwareRender()) {
                    view.setLayerType(1, null);
                }
                postEvent(new DXEvent(DXVIEW_ONCREATEVIEW));
                setStatFlag(65536);
                DinamicXEngine.isDebug();
                return view;
            }
            realView = (isFlatten() ? getReferenceNode() : this).onCreateView(context);
            this.privateFlags |= 256;
            if (realView == null && DXConfigCenter.isEnableWidgetViewCreateNull(this)) {
                return null;
            }
            if (DXABGlobalManager.isOpenFlattenOpt()) {
                DXUtils.setFlattenNodeOnView(getFlattenNode(), realView);
            } else {
                DXUtils.setTagWidgetNodeOnView(realView, this);
            }
            this.weakView = new WeakReference<>(realView);
            if (isSoftwareRender()) {
                realView.setLayerType(1, null);
            }
            postEvent(new DXEvent(DXVIEW_ONCREATEVIEW));
        }
        return realView;
    }

    public final View _createViewOnlyForCache(Context context) {
        return onCreateView(context);
    }

    public final void renderView(Context context) {
        try {
            View realView = getRealView();
            if (realView == null) {
                return;
            }
            if ((this.privateFlags & 256) != 0) {
                DXTraceUtil.beginSection(" onRenderView Before ");
                setRealViewVisibility(realView, getVisibility());
                renderAnimationSupportProperty(realView);
                boolean z = getEnabled() == 1;
                if (realView.isEnabled() != z) {
                    realView.setEnabled(z);
                }
                renderTransformedProperty(realView);
                bindAccessibilityToView(realView, getAccessibility());
                DXWidgetNode referenceNode = isFlatten() ? getReferenceNode() : this;
                referenceNode.setBackground(realView);
                DXTraceUtil.endSection();
                referenceNode.onRenderView(context, realView);
                DXTraceUtil.beginSection(" onRenderView End ");
                if ((realView instanceof ViewGroup) && (!DXABGlobalManager.isDxScrollHitchRateDinamicX() || realView.getLayoutDirection() != getDirection())) {
                    realView.setLayoutDirection(getDirection());
                }
                referenceNode.setForceDark(realView);
                DXTraceUtil.endSection();
            }
            this.privateFlags = (this.privateFlags & (-257)) | 512;
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
            if (dXRuntimeContext == null || dXRuntimeContext.getDxError() == null) {
                return;
            }
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_RENDER_DETAIL, DXError.DXERROR_DETAIL_ON_RENDER_ERROR);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(e);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
        }
    }

    public final void renderViewWithButter(Context context) {
        try {
            View nativeView = getNativeView();
            if (nativeView == null) {
                return;
            }
            if (nativeView.getAlpha() != getAlpha() && !getStatInAnimationFlag(1)) {
                nativeView.setAlpha(getAlpha());
            }
            renderTransformedProperty(nativeView);
            bindAccessibilityToView(nativeView, getAccessibility());
            setBackground(nativeView);
            onRenderView(context, nativeView);
            if ((nativeView instanceof ViewGroup) && (!DXABGlobalManager.isDxScrollHitchRateDinamicX() || nativeView.getLayoutDirection() != getDirection())) {
                nativeView.setLayoutDirection(getDirection());
            }
            setForceDark(nativeView);
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
            if (dXRuntimeContext == null || dXRuntimeContext.getDxError() == null) {
                return;
            }
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_RENDER_DETAIL, DXError.DXERROR_DETAIL_ON_RENDER_ERROR);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(e);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
        }
    }

    public void renderTransformedProperty(View view) {
        if (isV4Node()) {
            return;
        }
        if (getTranslateX() != view.getTranslationX()) {
            view.setTranslationX(getTranslateX());
        }
        if (getTranslateY() != view.getTranslationY()) {
            view.setTranslationY(getTranslateY());
        }
        if (getRotationX() != view.getRotationX()) {
            view.setRotationX(getRotationX());
        }
        if (getRotationY() != view.getRotationY()) {
            view.setRotationY(getRotationY());
        }
        if (getRotationZ() != view.getRotation()) {
            view.setRotation(getRotationZ());
        }
        if (getScaleX() != view.getScaleX()) {
            view.setScaleX(getScaleX());
        }
        if (getScaleY() != view.getScaleY()) {
            view.setScaleY(getScaleY());
        }
    }

    public void renderAnimationSupportProperty(@NonNull View view) {
        if (view.getAlpha() != getAlpha() && !getStatInAnimationFlag(1)) {
            view.setAlpha(getAlpha());
        }
        if (isV4Node()) {
            if (view.getScaleX() != this.dxv4Properties.getScaleXAttr() && !getStatInAnimationFlag(8)) {
                view.setScaleX(this.dxv4Properties.getScaleXAttr());
            }
            if (view.getScaleY() != this.dxv4Properties.getScaleYAttr() && !getStatInAnimationFlag(16)) {
                view.setScaleY(this.dxv4Properties.getScaleYAttr());
            }
            if (view.getTranslationX() != this.dxv4Properties.getTranslationXAttr() && !getStatInAnimationFlag(32)) {
                view.setTranslationX(this.dxv4Properties.getTranslationXAttr());
            }
            if (view.getTranslationY() != this.dxv4Properties.getTranslationYAttr() && !getStatInAnimationFlag(64)) {
                view.setTranslationY(this.dxv4Properties.getTranslationYAttr());
            }
            if (view.getRotationX() != this.dxv4Properties.getRotationXAttr() && !getStatInAnimationFlag(256)) {
                view.setRotationX(this.dxv4Properties.getRotationXAttr());
            }
            if (view.getRotationY() != this.dxv4Properties.getRotationYAttr() && !getStatInAnimationFlag(512)) {
                view.setRotationY(this.dxv4Properties.getRotationYAttr());
            }
            if (view.getRotation() == this.dxv4Properties.getRotationZAttr() || getStatInAnimationFlag(1024)) {
                return;
            }
            view.setRotation(this.dxv4Properties.getRotationZAttr());
        }
    }

    public void setBackground(View view) {
        int i;
        if (this.needSetBackground || getStatInPrivateFlags(65536)) {
            int iTryFetchDarkModeColor = tryFetchDarkModeColor("backgroundColor", 1, getBackGroundColor());
            int iTryFetchDarkModeColor2 = tryFetchDarkModeColor("borderColor", 2, getBorderColor());
            Drawable background = view.getBackground();
            int dashWidth = getDashWidth();
            int dashGap = getDashGap();
            int cornerRadius = getCornerRadius();
            int cornerRadiusLeftTop = getCornerRadiusLeftTop();
            int cornerRadiusRightBottom = getCornerRadiusRightBottom();
            int cornerRadiusLeftBottom = getCornerRadiusLeftBottom();
            int cornerRadiusRightTop = getCornerRadiusRightTop();
            int borderWidth = getBorderWidth();
            if (getBorderType() == 1) {
                if (dashWidth <= -1 && DinamicXEngine.getApplicationContext() != null) {
                    dashWidth = DXScreenTool.ap2px(getEngine(), DinamicXEngine.getApplicationContext(), 6.0f);
                }
                if (dashGap <= -1 && DinamicXEngine.getApplicationContext() != null) {
                    dashGap = DXScreenTool.ap2px(getEngine(), DinamicXEngine.getApplicationContext(), 4.0f);
                }
            } else {
                dashWidth = 0;
                dashGap = 0;
            }
            GradientInfo backgroundGradient = getBackgroundGradient();
            if (background != null && (background instanceof GradientDrawable)) {
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                gradientDrawable.setColor(iTryFetchDarkModeColor);
                if (cornerRadius > 0) {
                    gradientDrawable.setCornerRadius(cornerRadius);
                } else {
                    float f = cornerRadiusLeftTop;
                    float f2 = cornerRadiusRightTop;
                    float f3 = cornerRadiusRightBottom;
                    float f4 = cornerRadiusLeftBottom;
                    gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
                }
                if (borderWidth >= 0 && iTryFetchDarkModeColor2 != 0) {
                    gradientDrawable.setStroke(borderWidth, iTryFetchDarkModeColor2, dashWidth, dashGap);
                } else if (borderWidth >= 0 && iTryFetchDarkModeColor2 == 0) {
                    gradientDrawable.setStroke(0, 0, 0.0f, 0.0f);
                }
                if (backgroundGradient == null || backgroundGradient.getGradientType() != 0) {
                    return;
                }
                gradientDrawable.setGradientType(backgroundGradient.getGradientType());
                gradientDrawable.setOrientation(backgroundGradient.getLinearGradientDirection());
                gradientDrawable.setColors(backgroundGradient.getLinearGradientColors());
                return;
            }
            if (hasCornerRadius() || iTryFetchDarkModeColor2 != 0 || borderWidth >= 0 || backgroundGradient != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                if (cornerRadius > 0) {
                    gradientDrawable2.setCornerRadius(cornerRadius);
                    i = 0;
                } else {
                    float f5 = cornerRadiusLeftTop;
                    float f6 = cornerRadiusRightTop;
                    float f7 = cornerRadiusRightBottom;
                    float f8 = cornerRadiusLeftBottom;
                    i = 0;
                    gradientDrawable2.setCornerRadii(new float[]{f5, f5, f6, f6, f7, f7, f8, f8});
                }
                gradientDrawable2.setShape(i);
                gradientDrawable2.setColor(iTryFetchDarkModeColor);
                if (borderWidth >= 0 && iTryFetchDarkModeColor2 != 0) {
                    gradientDrawable2.setStroke(borderWidth, iTryFetchDarkModeColor2, dashWidth, dashGap);
                } else if (borderWidth >= 0 && iTryFetchDarkModeColor2 == 0) {
                    gradientDrawable2.setStroke(0, 0, 0.0f, 0.0f);
                }
                if (backgroundGradient != null && backgroundGradient.getGradientType() == 0) {
                    gradientDrawable2.setGradientType(backgroundGradient.getGradientType());
                    gradientDrawable2.setOrientation(backgroundGradient.getLinearGradientDirection());
                    gradientDrawable2.setColors(backgroundGradient.getLinearGradientColors());
                }
                view.setBackground(gradientDrawable2);
                return;
            }
            view.setBackgroundColor(iTryFetchDarkModeColor);
        }
    }

    public void bindAccessibilityToView(View view, int i) {
        String accessibilityText = getAccessibilityText();
        final String accessibilityRole = getAccessibilityRole();
        if (i == -1 || i == 3) {
            return;
        }
        if (accessibilityText != null) {
            view.setContentDescription(accessibilityText);
        }
        if (i == 1) {
            view.setImportantForAccessibility(1);
            view.setFocusable(true);
        } else if (i == 2) {
            view.setImportantForAccessibility(4);
        } else {
            view.setImportantForAccessibility(2);
        }
        if (TextUtils.isEmpty(accessibilityRole)) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.taobao.android.dinamicx.widget.DXWidgetNode.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                String accessibilityRoleDescription = DXA11yUtils.getAccessibilityRoleDescription(accessibilityRole);
                if (TextUtils.isEmpty(accessibilityRoleDescription)) {
                    return;
                }
                accessibilityNodeInfoCompat.setRoleDescription(accessibilityRoleDescription);
            }
        });
    }

    public void setRealViewVisibility(View view, int i) {
        if (view == null) {
            return;
        }
        int i2 = 0;
        if (i != 0) {
            if (i == 1) {
                i2 = 4;
            } else if (i == 2) {
                i2 = 8;
            }
        }
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRealViewLayoutParamWithButter(ViewGroup viewGroup) {
        View view = this.nativeView;
        if (view == null) {
            return;
        }
        if (viewGroup instanceof INativeLayout) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            INativeLayout iNativeLayout = (INativeLayout) viewGroup;
            if (layoutParams == null) {
                this.nativeView.setLayoutParams(iNativeLayout.generateLayoutParams(this));
                return;
            }
            iNativeLayout.updateLayoutParams(layoutParams, this);
            if (DXABGlobalManager.isOpenForceLayout()) {
                this.nativeView.setLayoutParams(layoutParams);
                return;
            } else {
                if ((this.butterFlags & 1) != 0) {
                    this.nativeView.setLayoutParams(layoutParams);
                    this.butterFlags &= -2;
                    return;
                }
                return;
            }
        }
        Object tag = viewGroup.getTag(TAG_WIDGET_NODE);
        if (tag instanceof DXV3WrapperLayout) {
            ViewGroup.LayoutParams layoutParams2 = this.nativeView.getLayoutParams();
            DXV3WrapperLayout dXV3WrapperLayout = (DXV3WrapperLayout) tag;
            if (layoutParams2 == null) {
                this.nativeView.setLayoutParams(dXV3WrapperLayout.generateLayoutParams(this));
                return;
            }
            boolean zUpdateLayoutParams = dXV3WrapperLayout.updateLayoutParams(layoutParams2, this);
            if (DXABGlobalManager.isOpenForceLayout()) {
                this.nativeView.setLayoutParams(layoutParams2);
                return;
            } else {
                if (zUpdateLayoutParams) {
                    this.nativeView.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            }
        }
        throw new RuntimeException("ViewGroup is incompatible");
    }

    public void setRealViewLayoutParam(View view) {
        ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
        if (view == null) {
            return;
        }
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXLayout)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(getMeasuredWidth(), getMeasuredHeight());
            } else {
                layoutParams.width = getMeasuredWidth();
                layoutParams.height = getMeasuredHeight();
            }
            view.setLayoutParams(layoutParams);
            return;
        }
        DXLayoutParamAttribute dXLayoutParamAttribute = attributeThreadLocal.get();
        this.realLayoutAttribute = dXLayoutParamAttribute;
        if (dXLayoutParamAttribute == null) {
            DXLayoutParamAttribute dXLayoutParamAttribute2 = new DXLayoutParamAttribute();
            this.realLayoutAttribute = dXLayoutParamAttribute2;
            attributeThreadLocal.set(dXLayoutParamAttribute2);
        }
        this.realLayoutAttribute.widthAttr = getMeasuredWidth();
        this.realLayoutAttribute.heightAttr = getMeasuredHeight();
        DXLayout dXLayout = (DXLayout) this.parentWidget;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParamsGenerateLayoutParams = dXLayout.generateLayoutParams(this.realLayoutAttribute);
        } else {
            layoutParamsGenerateLayoutParams = dXLayout.generateLayoutParams(this.realLayoutAttribute, layoutParams2);
        }
        view.setLayoutParams(layoutParamsGenerateLayoutParams);
    }

    public Object shallowClone(@NonNull DXRuntimeContext dXRuntimeContext, boolean z) {
        DXWidgetNode dXWidgetNodeBuild = build(null);
        if (dXWidgetNodeBuild == null) {
            return null;
        }
        if (dXRuntimeContext != null) {
            dXWidgetNodeBuild.dXRuntimeContext = dXRuntimeContext.cloneWithWidgetNode(dXWidgetNodeBuild);
        }
        dXWidgetNodeBuild.onClone(this, z);
        return dXWidgetNodeBuild;
    }

    public DXWidgetNode deepClone(DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode dXWidgetNode = (DXWidgetNode) shallowClone(dXRuntimeContext, true);
        if (this.children != null) {
            dXWidgetNode.children = new ArrayList();
            for (int i = 0; i < this.children.size(); i++) {
                dXWidgetNode.addChild(this.children.get(i).deepClone(dXRuntimeContext));
            }
        }
        return dXWidgetNode;
    }

    public DXWidgetNode butterClone(DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode dXWidgetNodeShallowButterClone = shallowButterClone(dXRuntimeContext);
        if (this.children != null) {
            dXWidgetNodeShallowButterClone.children = new ArrayList();
            for (int i = 0; i < this.children.size(); i++) {
                dXWidgetNodeShallowButterClone.addChild(this.children.get(i).butterClone(dXRuntimeContext), false);
            }
        }
        return dXWidgetNodeShallowButterClone;
    }

    public DXWidgetNode deepCloneForEmbed(DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode dXWidgetNode = (DXWidgetNode) shallowClone(dXRuntimeContext, true);
        dXWidgetNode.initOriginInfo(dXWidgetNode);
        dXWidgetNode.setDxOriginTreeProperty(getDxOriginTreeProperty());
        if (this.children != null) {
            dXWidgetNode.children = new ArrayList();
            for (int i = 0; i < this.children.size(); i++) {
                DXWidgetNode dXWidgetNodeDeepCloneForEmbed = this.children.get(i).deepCloneForEmbed(dXRuntimeContext);
                dXWidgetNodeDeepCloneForEmbed.initOriginInfo(dXWidgetNodeDeepCloneForEmbed);
                dXWidgetNode.addChild(dXWidgetNodeDeepCloneForEmbed);
            }
        }
        return dXWidgetNode;
    }

    public DXWidgetNode shallowButterClone(@NonNull DXRuntimeContext dXRuntimeContext) {
        DXWidgetNode dXWidgetNodeBuild = build(null);
        if (dXWidgetNodeBuild == null) {
            return null;
        }
        if (dXRuntimeContext != null) {
            dXWidgetNodeBuild.dXRuntimeContext = dXRuntimeContext.cloneWithWidgetNode(dXWidgetNodeBuild);
        }
        dXWidgetNodeBuild.onButterClone(this);
        return dXWidgetNodeBuild;
    }

    public void onButterClone(DXWidgetNode dXWidgetNode) {
        this.autoId = dXWidgetNode.autoId;
        this.isEnableButter = dXWidgetNode.isEnableButter;
        this.isViewStub = dXWidgetNode.isViewStub;
        this.isAlreadyExpand = dXWidgetNode.isAlreadyExpand;
        this.viewStubExprNode = dXWidgetNode.viewStubExprNode;
        this.strategy = dXWidgetNode.strategy;
        this.dxNodeConstantProperty = dXWidgetNode.dxNodeConstantProperty;
        this.privateFlags = dXWidgetNode.privateFlags;
        this.lastAutoId = dXWidgetNode.lastAutoId;
        this.dxEventChains = dXWidgetNode.dxEventChains;
        byte[] bArr = dXWidgetNode.dxExprBytes;
        if (bArr != null) {
            this.dxExprBytes = bArr;
        }
        this.dxv3VariableInfo = dXWidgetNode.dxv3VariableInfo;
        this.originInfo = dXWidgetNode.originInfo;
    }

    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        this.userId = dXWidgetNode.userId;
        this.autoId = dXWidgetNode.autoId;
        this.privateFlags = dXWidgetNode.privateFlags;
        this.isFlatten = dXWidgetNode.isFlatten;
        this.needSetBackground = dXWidgetNode.needSetBackground;
        this.animationObj = dXWidgetNode.animationObj;
        this.propertyInitFlag = dXWidgetNode.propertyInitFlag;
        this.layoutWidth = dXWidgetNode.layoutWidth;
        setLayoutHeight(dXWidgetNode.layoutHeight);
        this.dxNodePadding = dXWidgetNode.dxNodePadding;
        this.dxNodeMargin = dXWidgetNode.dxNodeMargin;
        this.dxNodeLowFrequencyProperty = dXWidgetNode.dxNodeLowFrequencyProperty;
        this.dxNodeCorner = dXWidgetNode.dxNodeCorner;
        this.dxNodeBorder = dXWidgetNode.dxNodeBorder;
        this.dxNodeAccessibility = dXWidgetNode.dxNodeAccessibility;
        this.dxNodeCommon = dXWidgetNode.dxNodeCommon;
        this.dxNodeFrame = dXWidgetNode.dxNodeFrame;
        this.dxNodeConstantProperty = dXWidgetNode.dxNodeConstantProperty;
        this.dxNodeAnimation = dXWidgetNode.dxNodeAnimation;
        this.bindingXSpecMap = dXWidgetNode.bindingXSpecMap;
        this.bindingXExecutingMap = dXWidgetNode.bindingXExecutingMap;
        this.lastAutoId = dXWidgetNode.lastAutoId;
        this.sourceWidgetWR = dXWidgetNode.sourceWidgetWR;
        this.sourceAutoId = dXWidgetNode.sourceAutoId;
        this.dxEventChains = dXWidgetNode.dxEventChains;
        byte[] bArr = dXWidgetNode.dxExprBytes;
        if (bArr != null) {
            this.dxExprBytes = bArr;
        }
        DXV4Properties dXV4Properties = dXWidgetNode.dxv4Properties;
        if (dXV4Properties != null) {
            this.dxv4Properties = dXV4Properties.deepClone(z);
        }
        this.animationFlags = dXWidgetNode.animationFlags;
        this.screenAttrNode = dXWidgetNode.screenAttrNode;
        this.isEnableButter = dXWidgetNode.isEnableButter;
        this.strategy = dXWidgetNode.strategy;
        this.dxv3VariableInfo = dXWidgetNode.dxv3VariableInfo;
        this.originInfo = dXWidgetNode.originInfo;
    }

    public final void invalidateParseCache() {
        this.privateFlags = (this.privateFlags & (-3)) | 1;
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode != null) {
            dXWidgetNode.invalidateParseCache();
        }
    }

    private final void invalidateSelf() {
        getDXRuntimeContext().getDxButterV35RenderPipeline().startRender(this, this.viewContainer);
    }

    public final void setNeedParse() {
        if (this.isEnableButter) {
            getDXRuntimeContext().getDxButterV35RenderPipeline().startRender(this, this.viewContainer);
            return;
        }
        this.privateFlags = (this.privateFlags & (-3)) | 1;
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode instanceof DXRecyclerLayout) {
            ((DXRecyclerLayout) dXWidgetNode).updateCurrent(this);
        }
        DXWidgetNode dXWidgetNode2 = this.parentWidget;
        if (dXWidgetNode2 != null) {
            dXWidgetNode2.setNeedParse();
            return;
        }
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext == null) {
            return;
        }
        DXRenderPipeline dxRenderPipeline = dXRuntimeContext.getDxRenderPipeline();
        DXControlEventCenter dxControlEventCenter = dXRuntimeContext.getDxControlEventCenter();
        if (dxRenderPipeline == null || dxControlEventCenter == null) {
            return;
        }
        DXPipelineCacheManager pipelineCacheManager = dxRenderPipeline.getPipelineCacheManager();
        if (pipelineCacheManager != null) {
            pipelineCacheManager.removeCache(dXRuntimeContext.getCacheIdentify());
        }
        DXPipelineScheduleEvent dXPipelineScheduleEvent = new DXPipelineScheduleEvent();
        dXPipelineScheduleEvent.stage = 2;
        dXPipelineScheduleEvent.sender = this;
        dxControlEventCenter.postEventDelay(dXPipelineScheduleEvent);
    }

    public void setNeedParse(DXWidgetRefreshOption dXWidgetRefreshOption) {
        if (this.isEnableButter) {
            getDXRuntimeContext().getDxButterV35RenderPipeline().startRender(this, this.viewContainer);
            return;
        }
        if (dXWidgetRefreshOption == null) {
            dXWidgetRefreshOption = new DXWidgetRefreshOption();
        }
        boolean zIsWindowChanged = dXWidgetRefreshOption.isWindowChanged();
        if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() == 3) {
            if (isShouldUpdate()) {
                this.privateFlags = (this.privateFlags & (-3)) | 5;
                unsetStatFlag(2048);
                unsetStatFlag(4096);
                setStatFlag(524288);
            }
        } else {
            this.privateFlags = (this.privateFlags & (-3)) | 5;
            unsetStatFlag(2048);
            if (!isMarkContainerLayout()) {
                unsetStatFlag(4096);
            }
        }
        if (zIsWindowChanged) {
            setStatFlag(2097152);
        }
        if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() == 3) {
            if (dXWidgetRefreshOption.isNeedRefreshChildren() && isShouldUpdate()) {
                bindChildrenParseFlag(dXWidgetRefreshOption);
            }
        } else if (dXWidgetRefreshOption.isNeedRefreshChildren()) {
            bindChildrenParseFlag(dXWidgetRefreshOption);
        }
        if (this.parentWidget != null) {
            if (DinamicXEngine.isDebug() && zIsWindowChanged) {
                throw new IllegalArgumentException(Log.getStackTraceString(new IllegalArgumentException("窗口变化局部刷新必须从根节点调用(getDXRuntimeContext().getRealRootExpandWidget())：")));
            }
            if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() == 3) {
                this.parentWidget.bindParentMeasureFlagWithOption(true, dXWidgetRefreshOption);
                return;
            } else {
                this.parentWidget.bindParentMeasureFlag(this, true, dXWidgetRefreshOption);
                return;
            }
        }
        sendPartParserEvent(dXWidgetRefreshOption);
    }

    private boolean isMarkContainerLayout() {
        if ((this instanceof DXAbsContainerBaseLayout) || (this instanceof DXScrollLayoutBase)) {
            return ((DXLayout) this).isMarkContainer();
        }
        return false;
    }

    private void bindChildrenParseFlag(DXWidgetRefreshOption dXWidgetRefreshOption) {
        List<DXWidgetNode> children;
        if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() == 3) {
            if (!isShouldUpdate()) {
                return;
            } else {
                children = getPartRefreshChildren();
            }
        } else if (isMarkContainerLayout()) {
            if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() == 0) {
                return;
            }
            if (1 == dXWidgetRefreshOption.getDxRefreshChildrenStrategy()) {
                children = this instanceof DXScrollLayoutBase ? ((DXScrollLayoutBase) this).itemWidgetNodes : null;
                if (this instanceof DXAbsContainerBaseLayout) {
                    children = ((DXAbsContainerBaseLayout) this).getItemWidgetNodes();
                }
            } else {
                if (2 == dXWidgetRefreshOption.getDxRefreshChildrenStrategy()) {
                    unsetStatFlag(4096);
                    return;
                }
                children = null;
            }
        } else if (this instanceof DXScrollLayoutBase) {
            children = ((DXScrollLayoutBase) this).itemWidgetNodes;
        } else if (this instanceof DXAbsContainerBaseLayout) {
            children = ((DXAbsContainerBaseLayout) this).getItemWidgetNodes();
        } else {
            children = getChildren();
        }
        if (children == null) {
            return;
        }
        int size = children.size();
        for (int i = 0; i < size; i++) {
            DXWidgetNode dXWidgetNode = children.get(i);
            if ((dXWidgetRefreshOption.getDxRefreshChildrenStrategy() != 0 || !dXWidgetNode.isMarkContainerLayout()) && (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() != 3 || dXWidgetNode.isShouldUpdate())) {
                dXWidgetNode.setStatFlag(1);
                dXWidgetNode.unsetStatFlag(2);
                dXWidgetNode.setStatFlag(16384);
                dXWidgetNode.setStatFlag(4);
                dXWidgetNode.unsetStatFlag(8);
                dXWidgetNode.unsetStatFlag(32);
                dXWidgetNode.setStatFlag(256);
                dXWidgetNode.unsetStatFlag(2048);
                if (dXWidgetRefreshOption.isWindowChanged()) {
                    dXWidgetNode.setStatFlag(2097152);
                }
                if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() == 3) {
                    if (!dXWidgetNode.isShouldUpdate()) {
                        return;
                    }
                    unsetStatFlag(4096);
                    setStatFlag(524288);
                } else if (!dXWidgetNode.isMarkContainerLayout()) {
                    dXWidgetNode.unsetStatFlag(4096);
                }
                dXWidgetNode.bindChildrenParseFlag(dXWidgetRefreshOption);
            }
        }
    }

    public void setNeedLayout(DXWidgetRefreshOption dXWidgetRefreshOption) {
        if (this.isEnableButter) {
            getDXRuntimeContext().getDxButterV35RenderPipeline().startRender(this, this.viewContainer);
            return;
        }
        if (dXWidgetRefreshOption == null) {
            dXWidgetRefreshOption = new DXWidgetRefreshOption();
        }
        setStatFlag(16384);
        setStatFlag(4);
        unsetStatFlag(8);
        unsetStatFlag(32);
        if (dXWidgetRefreshOption.isNeedRefreshChildren()) {
            bindChildrenMeasureFlag(dXWidgetRefreshOption);
        }
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode != null) {
            dXWidgetNode.bindParentMeasureFlag(this, false, dXWidgetRefreshOption);
        } else {
            sendPartMeasureLayoutEvent(dXWidgetRefreshOption);
        }
    }

    public List<DXWidgetNode> getPartRefreshChildren() {
        if (this instanceof DXScrollLayoutBase) {
            return ((DXScrollLayoutBase) this).itemWidgetNodes;
        }
        if (this instanceof DXAbsContainerBaseLayout) {
            return ((DXAbsContainerBaseLayout) this).getItemWidgetNodes();
        }
        if (this instanceof DXTabHeaderLayoutWidgetNode) {
            return ((DXTabHeaderLayoutWidgetNode) this).getItemNodes();
        }
        return getChildren();
    }

    private void bindChildrenMeasureFlag(DXWidgetRefreshOption dXWidgetRefreshOption) {
        List<DXWidgetNode> children;
        if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() == 3) {
            if (!isShouldUpdate()) {
                return;
            } else {
                children = getPartRefreshChildren();
            }
        } else if (isMarkContainerLayout()) {
            if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() == 0) {
                return;
            }
            if (1 == dXWidgetRefreshOption.getDxRefreshChildrenStrategy()) {
                children = this instanceof DXScrollLayoutBase ? ((DXScrollLayoutBase) this).itemWidgetNodes : null;
                if (this instanceof DXAbsContainerBaseLayout) {
                    children = ((DXAbsContainerBaseLayout) this).getItemWidgetNodes();
                }
            } else if (2 == dXWidgetRefreshOption.getDxRefreshChildrenStrategy()) {
                return;
            } else {
                children = null;
            }
        } else {
            children = getChildren();
        }
        if (children == null) {
            return;
        }
        int size = children.size();
        for (int i = 0; i < size; i++) {
            DXWidgetNode dXWidgetNode = children.get(i);
            if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() != 3 || dXWidgetNode.isShouldUpdate()) {
                dXWidgetNode.setStatFlag(16384);
                dXWidgetNode.setStatFlag(4);
                dXWidgetNode.unsetStatFlag(8);
                dXWidgetNode.unsetStatFlag(32);
                dXWidgetNode.unsetStatFlag(2048);
                dXWidgetNode.bindChildrenMeasureFlag(dXWidgetRefreshOption);
            }
        }
    }

    private void refreshRecyclerLayout() {
        if (this instanceof DXRecyclerLayout) {
            DXRecyclerLayout dXRecyclerLayout = (DXRecyclerLayout) this;
            DXGeneralMsgCenterEvent dXGeneralMsgCenterEvent = new DXGeneralMsgCenterEvent();
            dXGeneralMsgCenterEvent.setMethod(DXRecyclerLayout.MSG_METHOD_REFRESH_DATA);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", (Object) dXRecyclerLayout.getDataSource());
            dXGeneralMsgCenterEvent.setParams(jSONObject);
            dXRecyclerLayout.postEvent(dXGeneralMsgCenterEvent);
        }
    }

    public final void setNeedParse(boolean z) {
        if (!z) {
            setNeedParse();
            return;
        }
        this.privateFlags = (this.privateFlags & (-3)) | 5;
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode != null) {
            dXWidgetNode.bindParentMeasureFlag(this, true, null);
        } else {
            sendPartParserEvent(null);
        }
    }

    private void bindParentMeasureFlag(DXWidgetNode dXWidgetNode, boolean z, DXWidgetRefreshOption dXWidgetRefreshOption) {
        this.privateFlags = (this.privateFlags | 16384) & (-41);
        if ((this.parentWidget instanceof DXRecyclerLayout) || ((DXConfigCenter.supportOtherContainerParser() && (this.parentWidget instanceof DXScrollLayoutBase)) || (DXConfigCenter.getFixVPRefreshBug() && (this.parentWidget instanceof DXAbsContainerBaseLayout)))) {
            if (dXWidgetRefreshOption != null && dXWidgetRefreshOption.isWindowChanged()) {
                updateRefreshType(2);
            } else {
                updateRefreshType(1);
            }
            if (z) {
                setStatFlag(1);
            } else {
                setStatFlag(4);
            }
            DXWidgetNode dXWidgetNode2 = this.parentWidget;
            if (dXWidgetNode2 instanceof DXRecyclerLayout) {
                ((DXRecyclerLayout) dXWidgetNode2).refreshCurrentNode(this);
                return;
            }
        } else {
            boolean z2 = this instanceof DXRecyclerLayout;
            if (z2 || (this instanceof DXScrollLayoutBase) || (DXConfigCenter.getFixVPRefreshBug() && (this instanceof DXAbsContainerBaseLayout))) {
                if (dXWidgetRefreshOption != null && dXWidgetRefreshOption.isWindowChanged()) {
                    dXWidgetNode.updateRefreshType(2);
                } else {
                    dXWidgetNode.updateRefreshType(1);
                }
                if (z) {
                    dXWidgetNode.setStatFlag(1);
                } else {
                    dXWidgetNode.setStatFlag(4);
                }
                if (z2) {
                    ((DXRecyclerLayout) this).refreshCurrentNode(dXWidgetNode);
                    return;
                }
            }
        }
        DXWidgetNode dXWidgetNode3 = this.parentWidget;
        if (dXWidgetNode3 != null) {
            dXWidgetNode3.bindParentMeasureFlag(this, z, dXWidgetRefreshOption);
        } else if (z) {
            sendPartParserEvent(dXWidgetRefreshOption);
        } else {
            sendPartMeasureLayoutEvent(dXWidgetRefreshOption);
        }
    }

    private void bindParentMeasureFlagWithOption(boolean z, DXWidgetRefreshOption dXWidgetRefreshOption) {
        DXWidgetNode dXWidgetNode;
        if (dXWidgetRefreshOption == null || (dXWidgetNode = this.parentWidget) == null) {
            return;
        }
        if (dXWidgetRefreshOption.getDxRefreshChildrenStrategy() != 3 || dXWidgetNode.isShouldUpdate()) {
            dXWidgetNode.privateFlags = (dXWidgetNode.privateFlags | 16384) & (-41);
        }
        if ((dXWidgetNode instanceof DXRecyclerLayout) || (dXWidgetNode instanceof DXScrollLayoutBase) || (DXConfigCenter.getFixVPRefreshBug() && (dXWidgetNode instanceof DXAbsContainerBaseLayout))) {
            if (dXWidgetRefreshOption.isWindowChanged()) {
                updateRefreshType(2);
            } else {
                updateRefreshType(1);
            }
            if (z) {
                setStatFlag(1);
            } else {
                setStatFlag(4);
            }
            DXWidgetNode dXWidgetNode2 = this.parentWidget;
            if (dXWidgetNode2 instanceof DXRecyclerLayout) {
                ((DXRecyclerLayout) dXWidgetNode2).refreshCurrentNode(this);
                return;
            }
        }
        if (dXWidgetNode.parentWidget != null) {
            dXWidgetNode.bindParentMeasureFlagWithOption(z, dXWidgetRefreshOption);
        } else if (z) {
            dXWidgetNode.sendPartParserEvent(dXWidgetRefreshOption);
        } else {
            dXWidgetNode.sendPartMeasureLayoutEvent(dXWidgetRefreshOption);
        }
    }

    private void sendPartParserEvent(DXWidgetRefreshOption dXWidgetRefreshOption) {
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext == null) {
            return;
        }
        DXRenderPipeline dxRenderPipeline = dXRuntimeContext.getDxRenderPipeline();
        DXControlEventCenter dxControlEventCenter = dXRuntimeContext.getDxControlEventCenter();
        if (dxRenderPipeline == null || dxControlEventCenter == null) {
            return;
        }
        DXPipelineCacheManager pipelineCacheManager = dxRenderPipeline.getPipelineCacheManager();
        if (pipelineCacheManager != null) {
            pipelineCacheManager.removeCache(dXRuntimeContext.getCacheIdentify());
        }
        DXPipelineScheduleEvent dXPipelineScheduleEvent = new DXPipelineScheduleEvent();
        dXPipelineScheduleEvent.stage = 2;
        dXPipelineScheduleEvent.refreshType = 1;
        dXPipelineScheduleEvent.sender = this;
        if (dXWidgetRefreshOption == null) {
            dXPipelineScheduleEvent.refreshImmediately = false;
        } else {
            if (dXWidgetRefreshOption.isWindowChanged()) {
                dXPipelineScheduleEvent.refreshType = 2;
            }
            dXPipelineScheduleEvent.refreshImmediately = dXWidgetRefreshOption.isRefreshImmediately();
            dXPipelineScheduleEvent.args.put("width", Integer.valueOf(dXWidgetRefreshOption.getRefreshViewWidth()));
            dXPipelineScheduleEvent.args.put("height", Integer.valueOf(dXWidgetRefreshOption.getRefreshViewHeight()));
        }
        if (dXPipelineScheduleEvent.refreshImmediately) {
            dxControlEventCenter.postEvent(dXPipelineScheduleEvent);
        } else {
            dxControlEventCenter.postEventDelay(dXPipelineScheduleEvent);
        }
    }

    private void sendPartMeasureLayoutEvent(DXWidgetRefreshOption dXWidgetRefreshOption) {
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext == null) {
            return;
        }
        DXRenderPipeline dxRenderPipeline = dXRuntimeContext.getDxRenderPipeline();
        DXControlEventCenter dxControlEventCenter = dXRuntimeContext.getDxControlEventCenter();
        if (dxRenderPipeline == null || dxControlEventCenter == null) {
            return;
        }
        DXPipelineCacheManager pipelineCacheManager = dxRenderPipeline.getPipelineCacheManager();
        if (pipelineCacheManager != null) {
            pipelineCacheManager.removeCache(dXRuntimeContext.getCacheIdentify());
        }
        DXPipelineScheduleEvent dXPipelineScheduleEvent = new DXPipelineScheduleEvent();
        dXPipelineScheduleEvent.stage = 3;
        dXPipelineScheduleEvent.sender = this;
        dXPipelineScheduleEvent.refreshType = 1;
        if (dXWidgetRefreshOption == null) {
            dXPipelineScheduleEvent.refreshImmediately = false;
        } else {
            if (dXWidgetRefreshOption.isWindowChanged()) {
                dXPipelineScheduleEvent.refreshType = 2;
            }
            dXPipelineScheduleEvent.refreshImmediately = dXWidgetRefreshOption.isRefreshImmediately();
            dXPipelineScheduleEvent.args.put("width", Integer.valueOf(dXWidgetRefreshOption.getRefreshViewWidth()));
            dXPipelineScheduleEvent.args.put("height", Integer.valueOf(dXWidgetRefreshOption.getRefreshViewHeight()));
        }
        if (dXPipelineScheduleEvent.refreshImmediately) {
            dxControlEventCenter.postEvent(dXPipelineScheduleEvent);
        } else {
            dxControlEventCenter.postEventDelay(dXPipelineScheduleEvent);
        }
    }

    public final void invalidateLayoutCache() {
        this.privateFlags = (this.privateFlags | 16384) & (-41);
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode != null) {
            dXWidgetNode.invalidateLayoutCache();
        }
    }

    public final void setNeedLayout() {
        setNeedLayout(false);
    }

    public final void setNeedLayout(boolean z) {
        if (this.isEnableButter) {
            getDXRuntimeContext().getDxButterV35RenderPipeline().startRender(this, this.viewContainer);
            return;
        }
        this.privateFlags = (this.privateFlags | 16384) & (-41);
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode instanceof DXRecyclerLayout) {
            if (z) {
                updateRefreshType(1);
                ((DXRecyclerLayout) this.parentWidget).refreshCurrentNode(this);
                return;
            } else {
                ((DXRecyclerLayout) dXWidgetNode).updateCurrent(this);
                return;
            }
        }
        if (dXWidgetNode != null) {
            dXWidgetNode.setNeedLayout(z);
            return;
        }
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext == null) {
            return;
        }
        DXRenderPipeline dxRenderPipeline = dXRuntimeContext.getDxRenderPipeline();
        DXControlEventCenter dxControlEventCenter = dXRuntimeContext.getDxControlEventCenter();
        if (dxRenderPipeline == null || dxControlEventCenter == null) {
            return;
        }
        DXPipelineCacheManager pipelineCacheManager = dxRenderPipeline.getPipelineCacheManager();
        if (pipelineCacheManager != null) {
            pipelineCacheManager.removeCache(dXRuntimeContext.getCacheIdentify());
        }
        DXPipelineScheduleEvent dXPipelineScheduleEvent = new DXPipelineScheduleEvent();
        dXPipelineScheduleEvent.stage = 3;
        dXPipelineScheduleEvent.sender = this;
        if (z) {
            dXPipelineScheduleEvent.refreshType = 1;
        } else {
            dXPipelineScheduleEvent.refreshType = 0;
        }
        dxControlEventCenter.postEventDelay(dXPipelineScheduleEvent);
    }

    public final void requestLayout() {
        requestLayout(false);
    }

    public final void requestLayout(boolean z) {
        if (this.isEnableButter) {
            getDXRuntimeContext().getDxButterV35RenderPipeline().startRender(this, this.viewContainer);
            return;
        }
        this.privateFlags = (this.privateFlags | 16384) & (-41);
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode != null) {
            dXWidgetNode.requestLayout(z);
            return;
        }
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext == null) {
            return;
        }
        DXRenderPipeline dxRenderPipeline = dXRuntimeContext.getDxRenderPipeline();
        DXControlEventCenter dxControlEventCenter = dXRuntimeContext.getDxControlEventCenter();
        if (dxRenderPipeline == null || dxControlEventCenter == null) {
            return;
        }
        DXPipelineCacheManager pipelineCacheManager = dxRenderPipeline.getPipelineCacheManager();
        if (pipelineCacheManager != null) {
            pipelineCacheManager.removeCache(dXRuntimeContext.getCacheIdentify());
        }
        DXPipelineScheduleEvent dXPipelineScheduleEvent = new DXPipelineScheduleEvent();
        dXPipelineScheduleEvent.stage = 3;
        dXPipelineScheduleEvent.sender = this;
        if (z) {
            dXPipelineScheduleEvent.refreshType = 1;
        } else {
            dXPipelineScheduleEvent.refreshType = 0;
        }
        dxControlEventCenter.postEvent(dXPipelineScheduleEvent);
    }

    public final void setNeedRender(Context context) {
        this.privateFlags |= 256;
        renderView(context);
    }

    public boolean hasCornerRadius() {
        return this.dxNodeCorner != null;
    }

    public final void setIntAttribute(long j, int i) {
        if (DXHashConstant.DX_VIEW_WIDTH == j) {
            this.layoutWidth = i;
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_HEIGHT == j) {
            setLayoutHeight(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_MARGINLEFT == j) {
            setMarginLeft(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_MARGINRIGHT == j) {
            setMarginRight(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_MARGINTOP == j) {
            setMarginTop(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_MARGINBOTTOM == j) {
            setMarginBottom(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_PADDINGLEFT == j) {
            setPaddingLeft(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_PADDINGRIGHT == j) {
            setPaddingRight(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_PADDINGTOP == j) {
            setPaddingTop(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_PADDINGBOTTOM == j) {
            setPaddingBottom(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_GRAVITY == j && i >= 0 && i <= 8) {
            setLayoutGravity(i);
            this.propertyInitFlag |= 1;
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_CHILDGRAVITY == j && i >= 0 && i <= 8) {
            setChildGravity(i);
            this.butterFlags |= 1;
            return;
        }
        if (DXHashConstant.DX_VIEW_DIRECTION == j && (i == 0 || i == 1)) {
            setDirection(i);
            return;
        }
        if (DXHashConstant.DX_VIEW_VISIBILITY == j && (i == 0 || i == 1 || i == 2)) {
            if (this.isEnableButter) {
                setRealVisibility(i);
                return;
            } else {
                setVisibility(i);
                return;
            }
        }
        if (6313115730157071869L == j) {
            setCornerRadius(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_CORNERRADIUSLEFTTOP == j) {
            setCornerRadiusLeftTop(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_CORNERRADIUSRIGHTTOP == j) {
            setCornerRadiusRightTop(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_CORNERRADIUSLEFTBOTTOM == j) {
            setCornerRadiusLeftBottom(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_CORNERRADIUSRIGHTBOTTOM == j) {
            setCornerRadiusRightBottom(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_BORDERWIDTH == j) {
            setBorderWidth(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_BORDERCOLOR == j) {
            setBorderColor(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_BORDERTYPE == j) {
            setBorderType(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_BORDERDASHWIDTH == j) {
            setDashWidth(i);
            return;
        }
        if (DXHashConstant.DX_VIEW_BORDERDASHGAP == j) {
            setDashGap(i);
            return;
        }
        if (DXHashConstant.DX_VIEW_ACCESSIBLILLITY == j) {
            setAccessibility(i);
            return;
        }
        if (DXHashConstant.DX_VIEW_BACKGROUNDCOLOR == j) {
            setBackGroundColor(i);
            this.needSetBackground = true;
            return;
        }
        if (DXHashConstant.DX_VIEW_ENABLED == j) {
            setEnabled(i);
            return;
        }
        if (DXHashConstant.DX_VIEW_MINHEIHT == j) {
            setMinHeight(i);
            return;
        }
        if (j == DXHashConstant.DX_VIEW_SOFTWARE_RENDER) {
            setSoftwareRender(i != 0);
            return;
        }
        if (DXHashConstant.DX_VIEW_MINWIDTH == j) {
            setMinWidth(i);
            return;
        }
        if (j == DXHashConstant.DX_VIEW_CLIPSTOBOUNDS) {
            setClipChildren(i == 1);
            return;
        }
        if (j == DXHashConstant.DX_VIEW_DISABLEDARKMODE) {
            setDisableDarkMode(i != 0);
            return;
        }
        if (j == DXHashConstant.DX_VIEW_EVENTRESPONSEMODE) {
            setEventResponseMode(i);
            return;
        }
        if (j == DXHashConstant.DXVIEW_OPENNEWFASTRETURNLOGIC) {
            setOpenNewFastReturnLogic(i == 1);
            return;
        }
        if (j == DXHashConstant.DXVIEW_SHOULDUPDATE) {
            setShouldUpdate(i == 1);
            return;
        }
        if (j == DXVIEW_ISRELAYOUTBOUNDARY) {
            setRelayoutBoundary(i == 1);
            return;
        }
        if (j == DXVIEW_NEEDPOSTPREPAREBINDEVENT) {
            setNeedPostPrepareBindEvent(i == 1);
            return;
        }
        if (isV4Node()) {
            if (j == DXVIEW_TRANSLATIONX) {
                this.dxv4Properties.setTranslationXAttr(i);
            } else if (j == DXVIEW_TRANSLATIONY) {
                this.dxv4Properties.setTranslationYAttr(i);
            }
        }
        onSetIntAttribute(j, i);
    }

    public void setNeedPostPrepareBindEvent(boolean z) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.needPostPrePareBindEvent = z;
    }

    public boolean getNeedPostPrepareBindEvent() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return false;
        }
        return dXNodeLowFrequencyProperty.needPostPrePareBindEvent;
    }

    public void setShouldUpdate(boolean z) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.shouldUpdate = z;
    }

    public void setRelayoutBoundary(boolean z) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.isRelayoutBoundary = z;
    }

    public final void setObjAttribute(long j, Object obj) {
        if (obj == null) {
            return;
        }
        if (j == DXHashConstant.DX_VIEW_BACKGROUND_GRADIENT) {
            setBackgroundGradient((GradientInfo) obj);
            this.needSetBackground = true;
        } else if (j == DXHashConstant.DX_VIEW_DARKMODECOLORMAP) {
            setDarkModeColorMap((HashMap) obj);
        } else {
            onSetObjAttribute(j, obj);
        }
    }

    public void setSoftwareRender(boolean z) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.softwareRender = z;
    }

    public boolean isSoftwareRender() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return false;
        }
        return dXNodeLowFrequencyProperty.softwareRender;
    }

    public void setDoubleAttribute(long j, double d) {
        if (DXHashConstant.DX_VIEW_WEIGHT == j) {
            setWeight(d);
            return;
        }
        if (DXHashConstant.DX_VIEW_ALPHA == j) {
            setAlpha((float) d);
            return;
        }
        if (isV4Node()) {
            if (j == DXVIEW_SCALEX) {
                this.dxv4Properties.setScaleXAttr((float) d);
            } else if (j == DXVIEW_SCALEY) {
                this.dxv4Properties.setScaleYAttr((float) d);
            } else if (j == DXVIEW_ROTATIONX) {
                this.dxv4Properties.setRotationXAttr((float) d);
            } else if (j == DXVIEW_ROTATIONY) {
                this.dxv4Properties.setRotationYAttr((float) d);
            } else if (j == DXVIEW_ROTATIONZ) {
                this.dxv4Properties.setRotationZAttr((float) d);
            }
        }
        onSetDoubleAttribute(j, d);
    }

    public void setStringAttribute(long j, String str) {
        if (DXHashConstant.DX_VIEW_USERID == j) {
            this.userId = str;
            return;
        }
        if (DXHashConstant.DX_VIEW_ACCESSIBILITYTEXT == j) {
            setAccessibilityText(str);
            return;
        }
        if (DXHashConstant.DX_VIEW_ACCESSIBILITYROLE == j) {
            setAccessibilityRole(str);
            return;
        }
        if (j == DXHashConstant.DX_VIEW_ANIMATION || j == DXHashConstant.DX_VIEW_BIGANIMATION) {
            setAnimation(str);
            return;
        }
        if (j != DXVIEW_TBORDERJSON) {
            if (j == DXHashConstant.DX_VIEW_REF) {
                setRef(str);
                return;
            } else {
                onSetStringAttribute(j, str);
                return;
            }
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (this.dxNodeConstantProperty == null) {
                this.dxNodeConstantProperty = new DXNodeConstantProperty();
            }
            this.dxNodeConstantProperty.tborderJson = JSON.parseObject(str);
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
    }

    public void setRef(String str) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.ref = str;
    }

    public String getRef() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return null;
        }
        return dXNodeLowFrequencyProperty.ref;
    }

    public JSONArray exportMethods() {
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.taobao.android.dinamicx.widget.DXWidgetNode.2
                {
                    add("render");
                    add("refresh");
                    add(AtomString.ATOM_EXT_getBoundingClientRect);
                    add("commit");
                }
            };
        }
        return this.exportMethods;
    }

    @UiThread
    @Deprecated
    public JSONObject invokeRefMethod(String str, JSONArray jSONArray) {
        View nativeView;
        if (AtomString.ATOM_EXT_getBoundingClientRect.equals(str)) {
            if (getDXRuntimeContext() == null || (nativeView = getDXRuntimeContext().getNativeView()) == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            int measuredWidth = nativeView.getMeasuredWidth();
            int measuredHeight = nativeView.getMeasuredHeight();
            nativeView.getLocationOnScreen(new int[2]);
            float screenWidth = ScreenTool.getScreenWidth(getDXRuntimeContext().getContext()) / 375.0f;
            jSONObject.put("x", (Object) Float.valueOf(r3[0] / screenWidth));
            jSONObject.put("y", (Object) Float.valueOf(r3[1] / screenWidth));
            jSONObject.put("left", (Object) Float.valueOf(r3[0] / screenWidth));
            jSONObject.put("top", (Object) Float.valueOf(r3[1] / screenWidth));
            jSONObject.put("width", (Object) Float.valueOf(measuredWidth / screenWidth));
            jSONObject.put("height", (Object) Float.valueOf(measuredHeight / screenWidth));
            jSONObject.put("right", (Object) Float.valueOf((r3[0] + measuredWidth) / screenWidth));
            jSONObject.put("bottom", (Object) Float.valueOf((r3[1] + measuredHeight) / screenWidth));
            return jSONObject;
        }
        if (!"commit".equals(str) || getDXRuntimeContext() == null || getDXRuntimeContext().getNativeView() == null) {
            return null;
        }
        try {
            applyTransform(getDXRuntimeContext().getNativeView(), jSONArray.get(0));
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void applyTransform(View view, Object obj) {
        List<Animator> transitionAnimation;
        float f;
        float f2;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String string = jSONObject.getString("transform");
            String string2 = jSONObject.getString("transition");
            try {
                List<DXTransformUtils.TransformProp> props = DXTransformUtils.parseProps(string);
                float f3 = 1.0f;
                if (props != null) {
                    f = 1.0f;
                    for (DXTransformUtils.TransformProp transformProp : props) {
                        int i = transformProp.method;
                        if (i == 6) {
                            float[] fArr = transformProp.args;
                            f3 *= fArr[0];
                            f2 = fArr[1];
                        } else if (i == 7) {
                            f3 *= transformProp.args[0];
                        } else if (i == 8) {
                            f2 = transformProp.args[0];
                        } else {
                            throw new IllegalArgumentException("Invalid Transform method: " + transformProp.method);
                        }
                        f *= f2;
                    }
                } else {
                    f = 1.0f;
                }
                view.setScaleX(f3);
                view.setScaleY(f);
                List<DXTransitionUtils.TransitionProp> props2 = DXTransitionUtils.parseProps(string2, null, null, null, null);
                float floatValue = jSONObject.getFloatValue("opacity");
                String string3 = jSONObject.getString("backgroundColor");
                transitionAnimation = DXTransitionUtils.parseTransitionAnimation(props2, view, floatValue, TextUtils.isEmpty(string3) ? 0 : Color.parseColor(string3));
            } catch (Throwable unused) {
                transitionAnimation = null;
            }
            if (transitionAnimation == null || transitionAnimation.isEmpty()) {
                DXAnimationHolder dXAnimationHolder = this.animationHolder;
                if (dXAnimationHolder != null) {
                    dXAnimationHolder.stop();
                    this.animationHolder = null;
                    return;
                }
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setStartDelay(0L);
            animatorSet.playTogether(transitionAnimation);
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorSet);
            DXAnimationHolder dXAnimationHolder2 = new DXAnimationHolder(arrayList);
            this.animationHolder = dXAnimationHolder2;
            dXAnimationHolder2.start();
        }
    }

    public void setLongAttribute(long j, long j2) {
        onSetLongAttribute(j, j2);
    }

    public void setListAttribute(long j, JSONArray jSONArray) {
        onSetListAttribute(j, jSONArray);
    }

    public final void setUserDefinedListAttribute(long j, List<Object> list) {
        onSetUserDefinedListAttribute(j, list);
    }

    public void setMapAttribute(long j, JSONObject jSONObject) {
        onSetMapAttribute(j, jSONObject);
    }

    public String getDefaultValueForStringAttr(long j) {
        return "";
    }

    public void beforeBindChildData() {
        IDXWidgetNodeStrategy iDXWidgetNodeStrategy = this.strategy;
        if (iDXWidgetNodeStrategy != null) {
            iDXWidgetNodeStrategy.beforeBindChildData(this);
        } else {
            onBeforeBindChildData();
        }
    }

    public void beforeBindChildDataWithButter() {
        onBeforeBindChildDataWithButter();
    }

    public void onMeasure(int i, int i2) {
        setMeasuredDimension(getDefaultSize(getSuggestedMinimumWidth(), i), getDefaultSize(getSuggestedMinimumHeight(), i2));
    }

    public void invalidate() {
        ViewGroup viewGroup = this.viewContainer;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    public View onCreateView(Context context) {
        return new View(context);
    }

    public final void bindEvent(Context context) {
        int i = 0;
        if (isV4Node()) {
            if (getDxv4Properties() == null || getDxv4Properties().getEventPropertyMap() == null) {
                return;
            }
            View realView = getRealView();
            while (i < getDxv4Properties().getEventPropertyMap().size()) {
                getReferenceNode().onBindEvent(context, realView, getDxv4Properties().getEventPropertyMap().keyAt(i));
                i++;
            }
            return;
        }
        if (getEventHandlersExprNode() == null) {
            return;
        }
        View realView2 = getRealView();
        while (i < getEventHandlersExprNode().size()) {
            getReferenceNode().onBindEvent(context, realView2, getEventHandlersExprNode().keyAt(i));
            i++;
        }
    }

    public final void bindEventWithButter(Context context) {
        View nativeView;
        if (getEventHandlersExprNode() == null || (nativeView = getNativeView()) == null) {
            return;
        }
        for (int i = 0; i < getEventHandlersExprNode().size(); i++) {
            onBindEvent(context, nativeView, getEventHandlersExprNode().keyAt(i));
        }
    }

    public void onBindEvent(Context context, View view, long j) {
        if (getEnabled() == 1) {
            if (j == DXHashConstant.DX_VIEWEVENT_ONTAP) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.DXWidgetNode.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        DXWidgetNode.this.onTapEvent();
                    }
                });
            } else if (j == DXHashConstant.DX_VIEWEVENT_ONLONGTAP) {
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.taobao.android.dinamicx.widget.DXWidgetNode.4
                    @Override // android.view.View.OnLongClickListener
                    public boolean onLongClick(View view2) {
                        DXWidgetNode.this.onLongTap();
                        return true;
                    }
                });
            }
        }
        if (j == DXHashConstant.DX_VIEWEVENT_ON_BIND_DATA) {
            bindDataEvent();
        }
        if (isV4Node()) {
            return;
        }
        if (!DXABGlobalManager.isDxScrollHitchRateDinamicX() || getNeedPostPrepareBindEvent()) {
            prePareBindEvent(j);
        }
    }

    private void prePareBindEvent(long j) {
        DXEvent dXEvent = new DXEvent(j);
        dXEvent.setPrepareBind(true);
        postEvent(dXEvent);
    }

    public final void onTapEvent() {
        postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONTAP));
    }

    public void onLongTap() {
        postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ONLONGTAP));
    }

    public void bindDataEvent() {
        postEvent(new DXEvent(DXHashConstant.DX_VIEWEVENT_ON_BIND_DATA));
    }

    public void sendBroadcastEvent(DXEvent dXEvent) {
        if (this.isEnableButter) {
            if (getVisibility() != 0) {
                return;
            }
            if (getNativeView() != null && isSelfResponseEvent()) {
                postEvent(dXEvent);
            }
            if (getChildrenCount() > 0) {
                for (DXWidgetNode dXWidgetNode : getChildren()) {
                    if (isChildResponseEvent()) {
                        dXWidgetNode.sendBroadcastEvent(dXEvent);
                    }
                }
                return;
            }
            return;
        }
        if (dXEvent == null) {
            return;
        }
        try {
            if (DXABGlobalManager.isOpenFlattenOpt()) {
                if (getFlattenNode() != null && isSelfResponseEvent()) {
                    postEvent(dXEvent);
                }
            } else if (getReferenceNode() != null && isSelfResponseEvent()) {
                postEvent(dXEvent);
            }
            if (getChildrenCount() > 0) {
                for (DXWidgetNode dXWidgetNode2 : getChildren()) {
                    if (isChildResponseEvent()) {
                        dXWidgetNode2.sendBroadcastEvent(dXEvent);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean postEvent(DXEvent dXEvent) {
        if (!isSelfResponseEvent()) {
            return false;
        }
        if (!this.isFlatten) {
            return onEvent(dXEvent);
        }
        return getReferenceNode().onEvent(dXEvent);
    }

    public boolean onEvent(DXEvent dXEvent) {
        String bizType;
        DXTemplateItem dxTemplateItem;
        DXExprNode dXExprNode;
        DXExprNode dXExprNode2;
        if (isV4Node()) {
            return onEventV4(dXEvent);
        }
        try {
            if (getEventHandlersExprNode() == null || dXEvent == null || (dXExprNode2 = getEventHandlersExprNode().get(dXEvent.getEventId())) == null) {
                return false;
            }
            if ((getDXRuntimeContext() == null || !getDXRuntimeContext().isOpenNewFastReturnLogic()) && !(dXExprNode2 instanceof DXEventNode) && !(dXExprNode2 instanceof DXSerialBlockNode) && !(dXExprNode2 instanceof DXScriptNode)) {
                DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
                if (dXRuntimeContext != null && dXRuntimeContext.getDxError() != null) {
                    new DXError.DXErrorInfo("Event", DXMonitorConstant.DX_MONITOR_EVENT_EXCETION_CAST_EXCEPTION, DXError.EVENT_DXEXPRNODE_CAST_ERROR, "eventid" + dXEvent.getEventId() + " exprNode id " + dXExprNode2.exprId + " exprNode name " + dXExprNode2.name);
                }
                return false;
            }
            dXExprNode2.evaluate(dXEvent, getDXRuntimeContext());
            return true;
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            if (getDXRuntimeContext() == null) {
                bizType = "dinamicx";
                dxTemplateItem = null;
            } else {
                bizType = getDXRuntimeContext().getBizType();
                dxTemplateItem = getDXRuntimeContext().getDxTemplateItem();
            }
            String str = bizType;
            DXTemplateItem dXTemplateItem = dxTemplateItem;
            String str2 = "";
            if (dXEvent != null) {
                str2 = "eventId : " + dXEvent.getEventId();
                if (getEventHandlersExprNode() != null && (dXExprNode = getEventHandlersExprNode().get(dXEvent.getEventId())) != null) {
                    str2 = str2 + " exprNode id " + dXExprNode.exprId + " exprNode name " + dXExprNode.name;
                }
            }
            DXAppMonitor.trackerError(str, dXTemplateItem, DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_ONEVENT, DXError.ONEVENT_CRASH, str2 + " crash stack: " + DXExceptionUtil.getStackTrace(e));
            return false;
        }
    }

    private boolean onEventV4(DXEvent dXEvent) {
        IDXEventProperty iDXEventProperty;
        DXV4Properties dXV4Properties = this.dxv4Properties;
        if (dXV4Properties == null || dXV4Properties.getEventPropertyMap() == null || (iDXEventProperty = this.dxv4Properties.getEventPropertyMap().get(dXEvent.getEventId())) == null) {
            return false;
        }
        return iDXEventProperty.executeEvent(dXEvent, getDXRuntimeContext());
    }

    public DXWidgetNode queryWidgetNodeByAutoId(int i) {
        return queryRootWidgetNode().queryWTByAutoId(i);
    }

    public DXWidgetNode queryWidgetNodeByUserId(String str) {
        if (DXConfigCenter.useNewQueryNodeByIdBiztype(getDXRuntimeContext())) {
            DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserIdFromMap = queryWidgetNodeByUserIdFromMap(str, true);
            if (dXWidgetNodeQueryWidgetNodeByUserIdFromMap == null && DinamicXEngine.isDebug()) {
                DXLog.m78473e(str + " queryWidgetNodeByUserId 没有找到");
            }
            return dXWidgetNodeQueryWidgetNodeByUserIdFromMap;
        }
        return queryRootWidgetNode().queryWTByUserId(str);
    }

    private DXWidgetNode queryWidgetNodeByUserIdFromMap(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals(getUserId())) {
            return this;
        }
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if (!(dXWidgetNodeQueryRootWidgetNode instanceof DXLayout) && !(dXWidgetNodeQueryRootWidgetNode instanceof DXV3WrapperLayout)) {
            return null;
        }
        Map<String, WeakReference<DXWidgetNode>> dxUserIdMap = dXWidgetNodeQueryRootWidgetNode.getDxUserIdMap();
        if (dxUserIdMap == null) {
            return queryWTByUserId(str);
        }
        WeakReference<DXWidgetNode> weakReference = dxUserIdMap.get(str);
        if (weakReference == null) {
            return queryWTByUserId(str);
        }
        DXWidgetNode dXWidgetNode = weakReference.get();
        return dXWidgetNode == null ? queryWTByUserId(str) : dXWidgetNode;
    }

    public DXWidgetNode queryWTByUserId(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.isEnableButter) {
            if (getVisibility() != 0) {
                return null;
            }
            if (str.equals(this.userId)) {
                return this;
            }
            if (getChildrenCount() > 0) {
                Iterator<DXWidgetNode> it = getChildren().iterator();
                while (it.hasNext()) {
                    DXWidgetNode dXWidgetNodeQueryWTByUserId = it.next().queryWTByUserId(str);
                    if (dXWidgetNodeQueryWTByUserId != null) {
                        return dXWidgetNodeQueryWTByUserId;
                    }
                }
            }
            return null;
        }
        if (str.equals(this.userId)) {
            return this;
        }
        if (getChildrenCount() > 0) {
            if (DXConfigCenter.useNewQueryNodeByIdBiztype(getDXRuntimeContext()) && (this instanceof DXTemplateWidgetNode)) {
                Iterator<DXWidgetNode> it2 = getChildren().iterator();
                while (it2.hasNext()) {
                    DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserIdFromMap = it2.next().queryWidgetNodeByUserIdFromMap(str, false);
                    if (dXWidgetNodeQueryWidgetNodeByUserIdFromMap != null) {
                        return dXWidgetNodeQueryWidgetNodeByUserIdFromMap;
                    }
                }
            } else {
                Iterator<DXWidgetNode> it3 = getChildren().iterator();
                while (it3.hasNext()) {
                    DXWidgetNode dXWidgetNodeQueryWTByUserId2 = it3.next().queryWTByUserId(str);
                    if (dXWidgetNodeQueryWTByUserId2 != null) {
                        return dXWidgetNodeQueryWTByUserId2;
                    }
                }
            }
        }
        return null;
    }

    public DXWidgetNode queryWTByAutoId(int i) {
        if (this.autoId == i) {
            return this;
        }
        if (getChildrenCount() <= 0) {
            return null;
        }
        Iterator<DXWidgetNode> it = getChildren().iterator();
        while (it.hasNext()) {
            DXWidgetNode dXWidgetNodeQueryWTByAutoId = it.next().queryWTByAutoId(i);
            if (dXWidgetNodeQueryWTByAutoId != null) {
                return dXWidgetNodeQueryWTByAutoId;
            }
        }
        return null;
    }

    public DXWidgetNode queryRootWidgetNode() {
        if (this.dxRootWidgetCache != null && DXConfigCenter.useNewQueryNodeByIdBiztype(getDXRuntimeContext())) {
            return this.dxRootWidgetCache;
        }
        DXWidgetNode dXWidgetNode = this;
        while (dXWidgetNode.getParentWidget() != null) {
            DXWidgetNode parentWidget = dXWidgetNode.getParentWidget();
            if (parentWidget instanceof DXTemplateWidgetNode) {
                return dXWidgetNode;
            }
            dXWidgetNode = parentWidget;
        }
        this.dxRootWidgetCache = dXWidgetNode;
        return dXWidgetNode;
    }

    public void bindRuntimeContext(DXRuntimeContext dXRuntimeContext) {
        bindRuntimeContext(dXRuntimeContext, false);
    }

    public void bindRuntimeContext(DXRuntimeContext dXRuntimeContext, boolean z) {
        Object subData;
        int subdataIndex;
        if (dXRuntimeContext == null) {
            return;
        }
        if (z) {
            subData = this.dXRuntimeContext.getSubData();
            subdataIndex = this.dXRuntimeContext.getSubdataIndex();
        } else {
            subData = null;
            subdataIndex = 0;
        }
        if (this.dXRuntimeContext != dXRuntimeContext) {
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXRuntimeContext.cloneWithWidgetNode(this);
            this.dXRuntimeContext = dXRuntimeContextCloneWithWidgetNode;
            if (z) {
                dXRuntimeContextCloneWithWidgetNode.setSubData(subData);
                this.dXRuntimeContext.setSubdataIndex(subdataIndex);
            }
        }
        if (this.childrenCount > 0) {
            Iterator<DXWidgetNode> it = this.children.iterator();
            while (it.hasNext()) {
                it.next().bindRuntimeContext(dXRuntimeContext, z);
            }
        }
    }

    public int indexOf(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return -1;
        }
        for (int i = 0; i < getChildrenCount(); i++) {
            if (getChildAt(i).getAutoId() == dXWidgetNode.getAutoId()) {
                return i;
            }
        }
        return -1;
    }

    public int getLayoutDirection() {
        return getDirection();
    }

    public int getLeftMarginWithDirection() {
        if (getDirection() == 1) {
            return getMarginRight();
        }
        return getMarginLeft();
    }

    public int getRightMarginWithDirection() {
        if (getDirection() == 1) {
            return getMarginLeft();
        }
        return getMarginRight();
    }

    public int getPaddingLeftWithDirection() {
        if (getDirection() == 1) {
            return getPaddingRight();
        }
        return getPaddingLeft();
    }

    public int getPaddingRightWithDirection() {
        if (getDirection() == 1) {
            return getPaddingLeft();
        }
        return getPaddingRight();
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXWidgetNode();
    }

    public static class DXMeasureSpec {
        public static final int AT_MOST = Integer.MIN_VALUE;
        public static final int EXACTLY = 1073741824;
        private static final int MODE_MASK = -1073741824;
        private static final int MODE_SHIFT = 30;
        public static final int UNSPECIFIED = 0;

        @Retention(RetentionPolicy.SOURCE)
        public @interface MeasureSpecMode {
        }

        @SuppressLint({"WrongConstant"})
        public static int getMode(int i) {
            return i & MODE_MASK;
        }

        public static int getSize(int i) {
            return i & 1073741823;
        }

        public static int makeMeasureSpec(@IntRange(from = 0, m29to = 1073741823) int i, int i2) {
            return (i & 1073741823) | (i2 & MODE_MASK);
        }

        public static int makeSafeMeasureSpec(int i, int i2) {
            return makeMeasureSpec(i, i2);
        }

        public static int adjust(int i, int i2) {
            int mode = getMode(i);
            int size = getSize(i);
            if (mode == 0) {
                return makeMeasureSpec(size, 0);
            }
            int i3 = size + i2;
            return makeMeasureSpec(i3 >= 0 ? i3 : 0, mode);
        }

        public static String toString(int i) {
            int mode = getMode(i);
            int size = getSize(i);
            StringBuilder sb = new StringBuilder("MeasureSpec: ");
            if (mode == 0) {
                sb.append("UNSPECIFIED ");
            } else if (mode == 1073741824) {
                sb.append("EXACTLY ");
            } else if (mode == Integer.MIN_VALUE) {
                sb.append("AT_MOST ");
            } else {
                sb.append(mode);
                sb.append(TextNode.PADDING_TEXT);
            }
            sb.append(size);
            return sb.toString();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.IDXFlattenNode
    public int getLeft() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.left;
    }

    public int getRight() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.right;
    }

    @Override // com.taobao.android.dinamicx.widget.IDXFlattenNode
    public int getTop() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.f79122top;
    }

    public int getBottom() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.bottom;
    }

    public void setLeft(int i) {
        setNodeFrameBeforeCheck();
        this.dxNodeFrame.left = i;
    }

    public void setRight(int i) {
        setNodeFrameBeforeCheck();
        this.dxNodeFrame.right = i;
    }

    public void setTop(int i) {
        setNodeFrameBeforeCheck();
        this.dxNodeFrame.f79122top = i;
    }

    public void setBottom(int i) {
        setNodeFrameBeforeCheck();
        this.dxNodeFrame.bottom = i;
    }

    public float getAlpha() {
        DXNodeCommon dXNodeCommon = this.dxNodeCommon;
        if (dXNodeCommon == null) {
            return 1.0f;
        }
        return dXNodeCommon.alpha;
    }

    public void setAlpha(float f) {
        setNodeCommonBeforeCheck();
        this.dxNodeCommon.alpha = f;
    }

    public int getBorderWidth() {
        DXNodeBorder dXNodeBorder = this.dxNodeBorder;
        if (dXNodeBorder == null) {
            return -1;
        }
        return dXNodeBorder.borderWidth;
    }

    public void setBorderWidth(int i) {
        setNodeBorderBeforeCheck();
        DXNodeBorder dXNodeBorder = this.dxNodeBorder;
        if (dXNodeBorder.borderWidth != i) {
            dXNodeBorder.borderWidth = i;
            this.needSetBackground = true;
        }
    }

    public int getBorderColor() {
        DXNodeBorder dXNodeBorder = this.dxNodeBorder;
        if (dXNodeBorder == null) {
            return 0;
        }
        return dXNodeBorder.borderColor;
    }

    public void setBorderColor(int i) {
        setNodeBorderBeforeCheck();
        DXNodeBorder dXNodeBorder = this.dxNodeBorder;
        if (i != dXNodeBorder.borderColor) {
            dXNodeBorder.borderColor = i;
            this.needSetBackground = true;
        }
    }

    public int getBorderType() {
        DXNodeBorder dXNodeBorder = this.dxNodeBorder;
        if (dXNodeBorder == null) {
            return 0;
        }
        return dXNodeBorder.borderType;
    }

    public void setBorderType(int i) {
        setNodeBorderBeforeCheck();
        DXNodeBorder dXNodeBorder = this.dxNodeBorder;
        if (dXNodeBorder.borderType != i) {
            dXNodeBorder.borderType = i;
            this.needSetBackground = true;
        }
    }

    public int getDashWidth() {
        DXNodeBorder dXNodeBorder = this.dxNodeBorder;
        if (dXNodeBorder == null) {
            return -1;
        }
        return dXNodeBorder.dashWidth;
    }

    public int getDashGap() {
        DXNodeBorder dXNodeBorder = this.dxNodeBorder;
        if (dXNodeBorder == null) {
            return -1;
        }
        return dXNodeBorder.dashGap;
    }

    public void setDashWidth(int i) {
        setNodeBorderBeforeCheck();
        this.dxNodeBorder.dashWidth = i;
    }

    public void setDashGap(int i) {
        setNodeBorderBeforeCheck();
        this.dxNodeBorder.dashGap = i;
    }

    public int getBackGroundColor() {
        DXNodeCommon dXNodeCommon = this.dxNodeCommon;
        if (dXNodeCommon == null) {
            return 0;
        }
        return dXNodeCommon.backGroundColor;
    }

    public void setBackGroundColor(int i) {
        setNodeCommonBeforeCheck();
        DXNodeCommon dXNodeCommon = this.dxNodeCommon;
        if (i != dXNodeCommon.backGroundColor) {
            dXNodeCommon.backGroundColor = i;
            this.needSetBackground = true;
        }
    }

    public String getAccessibilityText() {
        DXNodeAccessibility dXNodeAccessibility = this.dxNodeAccessibility;
        if (dXNodeAccessibility == null) {
            return null;
        }
        return dXNodeAccessibility.accessibilityText;
    }

    public void setAccessibilityText(String str) {
        setNodeAccessibilityBeforeCheck();
        this.dxNodeAccessibility.accessibilityText = str;
    }

    public int getAccessibility() {
        if (DXABGlobalManager.isOpenFlattenOpt() && getFlattenNode() != null) {
            return getFlattenNode().getAccessibility();
        }
        DXNodeAccessibility dXNodeAccessibility = this.dxNodeAccessibility;
        if (dXNodeAccessibility == null) {
            return -1;
        }
        return dXNodeAccessibility.accessibility;
    }

    public void setAccessibility(int i) {
        setNodeAccessibilityBeforeCheck();
        this.dxNodeAccessibility.accessibility = i;
    }

    public String getAccessibilityRole() {
        DXNodeAccessibility dXNodeAccessibility = this.dxNodeAccessibility;
        if (dXNodeAccessibility == null) {
            return null;
        }
        return dXNodeAccessibility.accessibilityRole;
    }

    public void setAccessibilityRole(String str) {
        setNodeAccessibilityBeforeCheck();
        this.dxNodeAccessibility.accessibilityRole = str;
    }

    public boolean hasAccessibilityOn() {
        DXNodeAccessibility dXNodeAccessibility = this.dxNodeAccessibility;
        return dXNodeAccessibility != null && dXNodeAccessibility.accessibility == 1;
    }

    public boolean hasAccessibilityAuto() {
        DXNodeAccessibility dXNodeAccessibility = this.dxNodeAccessibility;
        return dXNodeAccessibility != null && dXNodeAccessibility.accessibility == 3;
    }

    public int getCornerRadius() {
        DXNodeCorner dXNodeCorner = this.dxNodeCorner;
        if (dXNodeCorner == null) {
            return 0;
        }
        return dXNodeCorner.cornerRadius;
    }

    public void setCornerRadius(int i) {
        setNodeCornerBeforeCheck();
        DXNodeCorner dXNodeCorner = this.dxNodeCorner;
        if (dXNodeCorner.cornerRadius != i) {
            dXNodeCorner.cornerRadius = i;
            this.needSetBackground = true;
        }
    }

    public void setCornerRadius(int i, int i2, int i3, int i4) {
        setNodeCornerBeforeCheck();
        DXNodeCorner dXNodeCorner = this.dxNodeCorner;
        dXNodeCorner.cornerRadiusLeftTop = i;
        dXNodeCorner.cornerRadiusRightTop = i2;
        dXNodeCorner.cornerRadiusLeftBottom = i3;
        dXNodeCorner.cornerRadiusRightBottom = i4;
        this.needSetBackground = true;
    }

    public int getCornerRadiusLeftTop() {
        DXNodeCorner dXNodeCorner = this.dxNodeCorner;
        if (dXNodeCorner == null) {
            return 0;
        }
        return dXNodeCorner.cornerRadiusLeftTop;
    }

    public int getCornerRadiusRightTop() {
        DXNodeCorner dXNodeCorner = this.dxNodeCorner;
        if (dXNodeCorner == null) {
            return 0;
        }
        return dXNodeCorner.cornerRadiusRightTop;
    }

    public int getCornerRadiusLeftBottom() {
        DXNodeCorner dXNodeCorner = this.dxNodeCorner;
        if (dXNodeCorner == null) {
            return 0;
        }
        return dXNodeCorner.cornerRadiusLeftBottom;
    }

    public int getCornerRadiusRightBottom() {
        DXNodeCorner dXNodeCorner = this.dxNodeCorner;
        if (dXNodeCorner == null) {
            return 0;
        }
        return dXNodeCorner.cornerRadiusRightBottom;
    }

    public void setEventHandlersExprNode(DXLongSparseArray<DXExprNode> dXLongSparseArray) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.eventHandlersExprNode = dXLongSparseArray;
    }

    public void setDataParsersExprNode(DXLongSparseArray<DXExprNode> dXLongSparseArray) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.dataParsersExprNode = dXLongSparseArray;
    }

    public void setEnumMap(DXLongSparseArray<Map<String, Integer>> dXLongSparseArray) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.enumMap = dXLongSparseArray;
    }

    public DXWidgetNode getParentWidget() {
        return this.parentWidget;
    }

    public void setParentWidget(DXWidgetNode dXWidgetNode) {
        this.parentWidget = dXWidgetNode;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public int getLayoutWidth() {
        return this.layoutWidth;
    }

    public void setLayoutWidth(int i) {
        this.layoutWidth = i;
    }

    public int getLayoutHeight() {
        return this.layoutHeight;
    }

    public void setLayoutHeight(int i) {
        this.layoutHeight = i;
    }

    public double getWeight() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return 0.0d;
        }
        return dXNodeLowFrequencyProperty.weight;
    }

    public void setWeight(double d) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.weight = d;
    }

    public void setMarginBottom(int i) {
        setNodeMarginBeforeCheck();
        this.dxNodeMargin.marginBottom = i;
    }

    public int getPaddingLeft() {
        DXNodePadding dXNodePadding = this.dxNodePadding;
        if (dXNodePadding == null) {
            return 0;
        }
        return dXNodePadding.paddingLeft;
    }

    public void setPaddingLeft(int i) {
        setPaddingBeforeCheck();
        this.dxNodePadding.paddingLeft = i;
    }

    public void setPaddingBeforeCheck() {
        if (this.dxNodePadding == null) {
            this.dxNodePadding = new DXNodePadding();
            setStatInPropertyDeepCloneFlag(1);
        } else {
            if (getStatInPropertyDeepCloneFlag(1)) {
                return;
            }
            this.dxNodePadding = this.dxNodePadding.deepClone(true);
            setStatInPropertyDeepCloneFlag(1);
        }
    }

    public int getPaddingRight() {
        DXNodePadding dXNodePadding = this.dxNodePadding;
        if (dXNodePadding == null) {
            return 0;
        }
        return dXNodePadding.paddingRight;
    }

    public void setPaddingRight(int i) {
        setPaddingBeforeCheck();
        this.dxNodePadding.paddingRight = i;
    }

    public int getPaddingBottom() {
        DXNodePadding dXNodePadding = this.dxNodePadding;
        if (dXNodePadding == null) {
            return 0;
        }
        return dXNodePadding.paddingBottom;
    }

    public void setPaddingBottom(int i) {
        setPaddingBeforeCheck();
        this.dxNodePadding.paddingBottom = i;
    }

    public int getPaddingTop() {
        DXNodePadding dXNodePadding = this.dxNodePadding;
        if (dXNodePadding == null) {
            return 0;
        }
        return dXNodePadding.paddingTop;
    }

    public void setPaddingTop(int i) {
        setPaddingBeforeCheck();
        this.dxNodePadding.paddingTop = i;
    }

    public void setVisibility(int i) {
        setNodeCommonBeforeCheck();
        this.dxNodeCommon.visibility = i;
        if (!this.isEnableButter || this.status == -1) {
            return;
        }
        changeVisibility();
    }

    public void setRealVisibility(int i) {
        setNodeCommonBeforeCheck();
        this.dxNodeCommon.visibility = i;
        setRealViewVisibility(this.nativeView, i);
    }

    public void changeVisibility() {
        int iCheckRealVisibility = checkRealVisibility();
        View nativeView = getNativeView();
        if (nativeView != null) {
            setRealViewVisibility(nativeView, iCheckRealVisibility);
        }
    }

    public int checkRealVisibility() {
        DXWidgetNode dXWidgetNode = this.parentWidget;
        if (dXWidgetNode == null) {
            return getVisibility();
        }
        int iCheckRealVisibility = dXWidgetNode.checkRealVisibility();
        if (iCheckRealVisibility == 0) {
            return getVisibility();
        }
        return iCheckRealVisibility == 1 ? 1 : 2;
    }

    public int getLayoutGravity() {
        DXNodeCommon dXNodeCommon = this.dxNodeCommon;
        if (dXNodeCommon == null) {
            return 0;
        }
        return dXNodeCommon.layoutGravity;
    }

    public void setLayoutGravity(int i) {
        setNodeCommonBeforeCheck();
        this.dxNodeCommon.layoutGravity = i;
        this.propertyInitFlag |= 1;
    }

    public int getChildGravity() {
        DXNodeCommon dXNodeCommon = this.dxNodeCommon;
        if (dXNodeCommon == null) {
            return 0;
        }
        return dXNodeCommon.childGravity;
    }

    public void setChildGravity(int i) {
        setNodeCommonBeforeCheck();
        this.dxNodeCommon.childGravity = i;
    }

    public int getDirection() {
        int i;
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty != null && (i = dXNodeLowFrequencyProperty.direction) != -1) {
            return i;
        }
        DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
        if (dXRuntimeContext != null) {
            return dXRuntimeContext.getParentDirectionSpec();
        }
        return 0;
    }

    public void setDirection(int i) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.direction = i;
    }

    public int getEnabled() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return 1;
        }
        return dXNodeLowFrequencyProperty.enabled;
    }

    public void setEnabled(int i) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.enabled = i;
        if (this.isEnableButter) {
            boolean z = getEnabled() == 1;
            View nativeView = getNativeView();
            if (nativeView == null || nativeView.isEnabled() == z) {
                return;
            }
            nativeView.setEnabled(z);
        }
    }

    public int getMinHeight() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return 0;
        }
        return dXNodeLowFrequencyProperty.minHeight;
    }

    public void setMinHeight(int i) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.minHeight = i;
    }

    public int getMinWidth() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return 0;
        }
        return dXNodeLowFrequencyProperty.minWidth;
    }

    public void setMinWidth(int i) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.minWidth = i;
    }

    public boolean isFlatten() {
        return this.isFlatten;
    }

    public void setFlatten(boolean z) {
        this.isFlatten = z;
    }

    public boolean isNeedSetBackground() {
        return this.needSetBackground;
    }

    public void setNeedSetBackground(boolean z) {
        this.needSetBackground = z;
    }

    public void setCornerRadiusLeftTop(int i) {
        setNodeCornerBeforeCheck();
        this.dxNodeCorner.cornerRadiusLeftTop = i;
    }

    public void setCornerRadiusRightTop(int i) {
        setNodeCornerBeforeCheck();
        this.dxNodeCorner.cornerRadiusRightTop = i;
    }

    public void setCornerRadiusLeftBottom(int i) {
        setNodeCornerBeforeCheck();
        this.dxNodeCorner.cornerRadiusLeftBottom = i;
    }

    public void setCornerRadiusRightBottom(int i) {
        setNodeCornerBeforeCheck();
        this.dxNodeCorner.cornerRadiusRightBottom = i;
    }

    public int getMarginLeft() {
        DXNodeMargin dXNodeMargin = this.dxNodeMargin;
        if (dXNodeMargin == null) {
            return 0;
        }
        return dXNodeMargin.marginLeft;
    }

    public void setMarginLeft(int i) {
        setNodeMarginBeforeCheck();
        this.dxNodeMargin.marginLeft = i;
    }

    public int getMarginTop() {
        DXNodeMargin dXNodeMargin = this.dxNodeMargin;
        if (dXNodeMargin == null) {
            return 0;
        }
        return dXNodeMargin.marginTop;
    }

    public void setMarginTop(int i) {
        setNodeMarginBeforeCheck();
        this.dxNodeMargin.marginTop = i;
    }

    public int getMarginRight() {
        DXNodeMargin dXNodeMargin = this.dxNodeMargin;
        if (dXNodeMargin == null) {
            return 0;
        }
        return dXNodeMargin.marginRight;
    }

    public void setMarginRight(int i) {
        setNodeMarginBeforeCheck();
        this.dxNodeMargin.marginRight = i;
    }

    public int getMarginBottom() {
        DXNodeMargin dXNodeMargin = this.dxNodeMargin;
        if (dXNodeMargin == null) {
            return 0;
        }
        return dXNodeMargin.marginBottom;
    }

    public String getAnimation() {
        DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
        if (dXNodeConstantProperty == null) {
            return null;
        }
        return dXNodeConstantProperty.animation;
    }

    public JSONObject getAnimationObj() {
        if (TextUtils.isEmpty(getAnimation())) {
            return null;
        }
        JSONObject jSONObject = this.animationObj;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            this.animationObj = JSON.parseObject(getAnimation());
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
        return this.animationObj;
    }

    public void setAnimation(String str) {
        if (DXABGlobalManager.isOpenCommonOpt()) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (this.dxNodeConstantProperty == null) {
                this.dxNodeConstantProperty = new DXNodeConstantProperty();
            }
            this.dxNodeConstantProperty.animation = str;
            try {
                this.animationObj = JSON.parseObject(getAnimation());
                return;
            } catch (Throwable th) {
                DXExceptionUtil.printStack(th);
                return;
            }
        }
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.animation = str;
    }

    public float getTranslateX() {
        DXNodeAnimation dXNodeAnimation = this.dxNodeAnimation;
        if (dXNodeAnimation == null) {
            return 0.0f;
        }
        return dXNodeAnimation.translateX;
    }

    public void setTranslateX(float f) {
        setNodeAnimationBeforeCheck();
        this.dxNodeAnimation.translateX = f;
    }

    public float getTranslateY() {
        DXNodeAnimation dXNodeAnimation = this.dxNodeAnimation;
        if (dXNodeAnimation == null) {
            return 0.0f;
        }
        return dXNodeAnimation.translateY;
    }

    public void setTranslateY(float f) {
        setNodeAnimationBeforeCheck();
        this.dxNodeAnimation.translateY = f;
    }

    public float getScaleX() {
        DXNodeAnimation dXNodeAnimation = this.dxNodeAnimation;
        if (dXNodeAnimation == null) {
            return 1.0f;
        }
        return dXNodeAnimation.scaleX;
    }

    public void setScaleX(float f) {
        setNodeAnimationBeforeCheck();
        this.dxNodeAnimation.scaleX = f;
    }

    public float getScaleY() {
        DXNodeAnimation dXNodeAnimation = this.dxNodeAnimation;
        if (dXNodeAnimation == null) {
            return 1.0f;
        }
        return dXNodeAnimation.scaleY;
    }

    public void setScaleY(float f) {
        setNodeAnimationBeforeCheck();
        this.dxNodeAnimation.scaleY = f;
    }

    public float getRotationX() {
        DXNodeAnimation dXNodeAnimation = this.dxNodeAnimation;
        if (dXNodeAnimation == null) {
            return 0.0f;
        }
        return dXNodeAnimation.rotationX;
    }

    public void setRotationX(float f) {
        setNodeAnimationBeforeCheck();
        this.dxNodeAnimation.rotationX = f;
    }

    public float getRotationY() {
        DXNodeAnimation dXNodeAnimation = this.dxNodeAnimation;
        if (dXNodeAnimation == null) {
            return 0.0f;
        }
        return dXNodeAnimation.rotationY;
    }

    public void setRotationY(float f) {
        setNodeAnimationBeforeCheck();
        this.dxNodeAnimation.rotationY = f;
    }

    public float getRotationZ() {
        DXNodeAnimation dXNodeAnimation = this.dxNodeAnimation;
        if (dXNodeAnimation == null) {
            return 0.0f;
        }
        return dXNodeAnimation.rotationZ;
    }

    public void setRotationZ(float f) {
        setNodeAnimationBeforeCheck();
        this.dxNodeAnimation.rotationZ = f;
    }

    public DXNodeAnimation getDxNodeAnimation() {
        return this.dxNodeAnimation;
    }

    public boolean isDisableDarkMode() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return false;
        }
        return dXNodeLowFrequencyProperty.disableDarkMode;
    }

    public void setDisableDarkMode(boolean z) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.disableDarkMode = z;
    }

    public int getEventResponseMode() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return 0;
        }
        return dXNodeLowFrequencyProperty.eventResponseMode;
    }

    public void setEventResponseMode(int i) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.eventResponseMode = i;
    }

    public void setOpenNewFastReturnLogic(boolean z) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.openNewFastReturnLogic = z;
    }

    public boolean isSelfResponseEvent() {
        int i;
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        return dXNodeLowFrequencyProperty == null || (i = dXNodeLowFrequencyProperty.eventResponseMode) == 0 || i == 2;
    }

    public boolean isChildResponseEvent() {
        int i;
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        return dXNodeLowFrequencyProperty == null || (i = dXNodeLowFrequencyProperty.eventResponseMode) == 0 || i == 1;
    }

    public Map<String, DXBindingXSpec> getBindingXSpecMap() {
        return this.bindingXSpecMap;
    }

    public void setBindingXSpecMap(Map<String, DXBindingXSpec> map) {
        this.bindingXSpecMap = map;
    }

    public void setStatFlag(int i) {
        this.privateFlags = i | this.privateFlags;
    }

    public void unsetStatFlag(int i) {
        this.privateFlags = (~i) & this.privateFlags;
    }

    public boolean getStatInPrivateFlags(int i) {
        return (this.privateFlags & i) == i;
    }

    public int getLastAutoId() {
        return this.lastAutoId;
    }

    public void setLastAutoId(int i) {
        this.lastAutoId = i;
    }

    public DXWidgetNode getSourceWidget() {
        WeakReference<DXWidgetNode> weakReference = this.sourceWidgetWR;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int getSourceAutoId() {
        return this.sourceAutoId;
    }

    public void setSourceWidget(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return;
        }
        this.sourceWidgetWR = new WeakReference<>(dXWidgetNode);
        this.sourceAutoId = dXWidgetNode.getAutoId();
    }

    public GradientInfo getBackgroundGradient() {
        DXNodeCommon dXNodeCommon = this.dxNodeCommon;
        if (dXNodeCommon == null) {
            return null;
        }
        return dXNodeCommon.backgroundGradient;
    }

    public void setBackgroundGradient(GradientInfo gradientInfo) {
        setNodeCommonBeforeCheck();
        this.needSetBackground = true;
        this.dxNodeCommon.backgroundGradient = gradientInfo;
    }

    public DXWidgetNode getReferenceNode() {
        if (this.isEnableButter) {
            return this;
        }
        if (DXABGlobalManager.isOpenFlattenOpt()) {
            WeakReference<DXWidgetNode> weakReference = this.referenceNode;
            return (weakReference == null || weakReference.get() == null) ? this : this.referenceNode.get();
        }
        WeakReference<DXWidgetNode> weakReference2 = this.referenceNode;
        if (weakReference2 == null) {
            return null;
        }
        return weakReference2.get();
    }

    public void setReferenceNode(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            this.referenceNode = null;
        } else {
            this.referenceNode = new WeakReference<>(dXWidgetNode);
        }
    }

    public boolean isClipChildren() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return true;
        }
        return dXNodeLowFrequencyProperty.clipChildren;
    }

    public void removeBindingXSpec(DXBindingXSpec dXBindingXSpec) {
        if (this.bindingXExecutingMap == null || dXBindingXSpec == null || TextUtils.isEmpty(dXBindingXSpec.name)) {
            return;
        }
        this.bindingXExecutingMap.remove(dXBindingXSpec.name);
    }

    public void putBindingXExecutingSpec(DXBindingXSpec dXBindingXSpec) {
        if (dXBindingXSpec == null || TextUtils.isEmpty(dXBindingXSpec.name)) {
            return;
        }
        if (this.bindingXExecutingMap == null) {
            this.bindingXExecutingMap = new HashMap();
        }
        this.bindingXExecutingMap.put(dXBindingXSpec.name, dXBindingXSpec);
    }

    public boolean hasExecutingAnimationSpec() {
        Map<String, DXBindingXSpec> map = this.bindingXExecutingMap;
        return map != null && map.size() > 0;
    }

    public void setBindingXExecutingMap(Map<String, DXBindingXSpec> map) {
        this.bindingXExecutingMap = map;
    }

    public Map<String, DXBindingXSpec> getBindingXExecutingMap() {
        return this.bindingXExecutingMap;
    }

    public boolean containsExecutingAnimationSpec(String str) {
        Map<String, DXBindingXSpec> map = this.bindingXExecutingMap;
        if (map == null || map.size() == 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.bindingXExecutingMap.containsKey(str);
    }

    public static class GradientInfo {
        private int gradientType = -1;
        private int[] linearGradientColors;
        private GradientDrawable.Orientation linearGradientDirection;

        public GradientDrawable.Orientation getLinearGradientDirection() {
            return this.linearGradientDirection;
        }

        public void setLinearGradientDirection(GradientDrawable.Orientation orientation) {
            this.linearGradientDirection = orientation;
        }

        public int[] getLinearGradientColors() {
            return this.linearGradientColors;
        }

        public void setLinearGradientColors(int[] iArr) {
            this.linearGradientColors = iArr;
        }

        public int getGradientType() {
            return this.gradientType;
        }

        public void setGradientType(int i) {
            this.gradientType = i;
        }
    }

    public int tryFetchDarkModeColor(String str, int i, @ColorInt int i2) {
        Integer num;
        if (!needHandleDark(getDXRuntimeContext())) {
            return i2;
        }
        if (getDarkModeColorMap() != null && ((getDXRuntimeContext() == null || getDXRuntimeContext().getEngine() == null || getDXRuntimeContext().getEngine().getIdxDarkModeInterface() == null || !getDXRuntimeContext().getEngine().getIdxDarkModeInterface().disableDarkModeColorMap()) && (num = getDarkModeColorMap().get(str)) != null)) {
            this.hasHandleDark = true;
            return num.intValue();
        }
        if (getDXRuntimeContext() != null && getDXRuntimeContext().getEngine() != null && getDXRuntimeContext().getEngine().getIdxDarkModeInterface() != null) {
            this.hasHandleDark = true;
            return getDXRuntimeContext().getEngine().getIdxDarkModeInterface().switchDarkModeColor(i, i2);
        }
        if (!DXDarkModeCenter.hasSwitchInterface()) {
            return i2;
        }
        this.hasHandleDark = true;
        return DXDarkModeCenter.switchDarkModeColor(i, i2);
    }

    public boolean needHandleDark(DXRuntimeContext dXRuntimeContext) {
        return DXDarkModeCenter.isSupportDarkMode() && DXDarkModeCenter.isDark(dXRuntimeContext) && !isDisableDarkMode();
    }

    public void setForceDark(View view) {
        if (DXDarkModeCenter.isSupportDarkMode() && DXDarkModeCenter.isDark(getDXRuntimeContext())) {
            if (isDisableDarkMode()) {
                DXDarkModeCenter.disableForceDark(getDXRuntimeContext(), view);
            } else if (extraHandleDark() || this.hasHandleDark) {
                DXDarkModeCenter.disableForceDark(getDXRuntimeContext(), view);
            }
        }
    }

    public byte[] getDxExprBytes() {
        return this.dxExprBytes;
    }

    public void setDxExprBytes(byte[] bArr) {
        this.dxExprBytes = bArr;
    }

    public JSONObject getTborderJson() {
        DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
        if (dXNodeConstantProperty == null) {
            return null;
        }
        return dXNodeConstantProperty.tborderJson;
    }

    public boolean isChildWidgetNode() {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        return dXWidgetNodeQueryRootWidgetNode != null && (dXWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof DXTemplateWidgetNode);
    }

    public void updateRefreshType(int i) {
        DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
        if (dXRuntimeContext == null) {
            return;
        }
        dXRuntimeContext.setRefreshType(i);
        if (this.childrenCount > 0) {
            Iterator<DXWidgetNode> it = this.children.iterator();
            while (it.hasNext()) {
                it.next().updateRefreshType(i);
            }
        }
    }

    public boolean isOpenNewFastReturnLogic() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return false;
        }
        return dXNodeLowFrequencyProperty.openNewFastReturnLogic;
    }

    public final void beginParser(boolean z) {
        IDXWidgetNodeStrategy iDXWidgetNodeStrategy = this.strategy;
        if (iDXWidgetNodeStrategy != null) {
            iDXWidgetNodeStrategy.beginParser(this, z);
        } else {
            onBeginParser();
            onBeginParser(z);
        }
    }

    public void beginParserWithButter(boolean z) {
        onBeginParser();
        onBeginParser(z);
    }

    public final void endParser(boolean z) {
        IDXWidgetNodeStrategy iDXWidgetNodeStrategy = this.strategy;
        if (iDXWidgetNodeStrategy != null) {
            iDXWidgetNodeStrategy.endParser(this, z);
            this.measureCacheInvalidation = true;
            return;
        }
        if (DXConfigCenter.useNewQueryNodeByIdBiztype(getDXRuntimeContext())) {
            processUserId();
        }
        onEndParser();
        onEndParser(z);
        this.measureCacheInvalidation = true;
    }

    public void endParserWithButter(boolean z) {
        if (DXConfigCenter.useNewQueryNodeByIdBiztype(getDXRuntimeContext())) {
            processUserId();
        }
        onEndParser();
        onEndParser(z);
    }

    public final void endSetConstAttribute(Context context) {
        View nativeView;
        onEndSetConstAttribute(context);
        if (!isSoftwareRender() || (nativeView = getNativeView()) == null) {
            return;
        }
        nativeView.setLayerType(1, null);
    }

    public final void beginSetConstAttribute(Context context) {
        onBeginSetConstAttribute(context);
    }

    public void onBeginSetConstAttribute(Context context) {
        createNativeView(context);
    }

    public void processUserId() {
        if (TextUtils.isEmpty(this.userId)) {
            return;
        }
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if ((dXWidgetNodeQueryRootWidgetNode instanceof DXLayout) || (dXWidgetNodeQueryRootWidgetNode instanceof DXV3WrapperLayout)) {
            dXWidgetNodeQueryRootWidgetNode.getDxUserIdMap().put(this.userId, new WeakReference<>(this));
        }
    }

    public DXLongSparseArray<DXExprNode> getCodeMap() {
        DXNodeConstantProperty dXNodeConstantProperty = this.dxNodeConstantProperty;
        if (dXNodeConstantProperty == null) {
            return null;
        }
        return dXNodeConstantProperty.mCodeMap;
    }

    public void setCodeMap(DXLongSparseArray<DXExprNode> dXLongSparseArray) {
        if (this.dxNodeConstantProperty == null) {
            this.dxNodeConstantProperty = new DXNodeConstantProperty();
        }
        this.dxNodeConstantProperty.mCodeMap = dXLongSparseArray;
    }

    public String toTreeInfo() {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = queryRootWidgetNode();
        if (dXWidgetNodeQueryRootWidgetNode != this) {
            return dXWidgetNodeQueryRootWidgetNode.toTreeInfo();
        }
        JSONObject jSONObject = new JSONObject(true);
        parseTreeInfo(jSONObject);
        return jSONObject.toJSONString();
    }

    private void parseTreeInfo(JSONObject jSONObject) {
        ArrayList<DXWidgetNode> arrayList;
        JSONObject jSONObject2 = new JSONObject();
        if (this instanceof DXAbsContainerBaseLayout) {
            DXAbsContainerBaseLayout dXAbsContainerBaseLayout = (DXAbsContainerBaseLayout) this;
            if (dXAbsContainerBaseLayout.getItemWidgetNodes() != null) {
                Iterator<DXWidgetNode> it = dXAbsContainerBaseLayout.getItemWidgetNodes().iterator();
                while (it.hasNext()) {
                    it.next().parseTreeInfo(jSONObject2);
                }
            }
        }
        if ((this instanceof DXScrollLayoutBase) && (arrayList = ((DXScrollLayoutBase) this).itemWidgetNodes) != null) {
            Iterator<DXWidgetNode> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().parseTreeInfo(jSONObject2);
            }
        }
        List<DXWidgetNode> list = this.children;
        if (list != null) {
            Iterator<DXWidgetNode> it3 = list.iterator();
            while (it3.hasNext()) {
                it3.next().parseTreeInfo(jSONObject2);
            }
        }
        jSONObject.put(toSelfWidgetNodeInfo(), (Object) jSONObject2);
    }

    public String toSelfWidgetNodeInfo() {
        if ((this instanceof DXTextSpanWidgetNode) || (this instanceof DXImageSpanWidgetNode)) {
            return "";
        }
        return getClass().getName() + DinamicConstant.DINAMIC_PREFIX_AT + hashCode();
    }

    public DXV4Properties getDxv4Properties() {
        return this.dxv4Properties;
    }

    public void setDxv4Properties(DXV4Properties dXV4Properties) {
        this.dxv4Properties = dXV4Properties;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean isV4Node() {
        return this.dxv4Properties != null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean isRootNode() {
        DXWidgetNode dXWidgetNode = this.parentWidget;
        return dXWidgetNode == null || (dXWidgetNode instanceof DXTemplateWidgetNode);
    }

    public DinamicXEngine getEngine() {
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext == null) {
            return null;
        }
        return dXRuntimeContext.getEngine();
    }

    public Map<String, DXVariableInfo> getVariableNameMap() {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode;
        if (isV4Node() && (dXWidgetNodeQueryRootWidgetNode = queryRootWidgetNode()) != null && dXWidgetNodeQueryRootWidgetNode.isV4Node()) {
            return dXWidgetNodeQueryRootWidgetNode.getDxv4Properties().getVariableNameMap();
        }
        return null;
    }

    public boolean isShouldUpdate() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return true;
        }
        return dXNodeLowFrequencyProperty.shouldUpdate;
    }

    public boolean isRelayoutBoundary() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return false;
        }
        return dXNodeLowFrequencyProperty.isRelayoutBoundary;
    }

    public void setStatAnimationFlag(int i) {
        this.animationFlags = i | this.animationFlags;
    }

    public void unsetStatAnimationFlag(int i) {
        this.animationFlags = (~i) & this.animationFlags;
    }

    public boolean getStatInAnimationFlag(int i) {
        return (this.animationFlags & i) == i;
    }

    public Map<String, Integer> getDarkModeColorMap() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return null;
        }
        return dXNodeLowFrequencyProperty.darkModeColorMap;
    }

    public void setDarkModeColorMap(HashMap<String, Integer> map) {
        setNodeLowFrequencyPropertyBeforeCheck();
        this.dxNodeLowFrequencyProperty.darkModeColorMap = map;
    }

    public int getOldWidthMeasureSpec() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.oldWidthMeasureSpec;
    }

    public int getOldHeightMeasureSpec() {
        DXNodeFrame dXNodeFrame = this.dxNodeFrame;
        if (dXNodeFrame == null) {
            return 0;
        }
        return dXNodeFrame.oldHeightMeasureSpec;
    }

    public void setOldWidthMeasureSpec(int i) {
        setNodeFrameBeforeCheck();
        this.dxNodeFrame.oldWidthMeasureSpec = i;
    }

    public void setOldHeightMeasureSpec(int i) {
        setNodeFrameBeforeCheck();
        this.dxNodeFrame.oldHeightMeasureSpec = i;
    }

    public void setNodeMarginBeforeCheck() {
        if (this.dxNodeMargin == null) {
            this.dxNodeMargin = new DXNodeMargin();
            setStatInPropertyDeepCloneFlag(2);
        } else {
            if (getStatInPropertyDeepCloneFlag(2)) {
                return;
            }
            this.dxNodeMargin = this.dxNodeMargin.deepClone(true);
            setStatInPropertyDeepCloneFlag(2);
        }
    }

    public void setNodeCornerBeforeCheck() {
        if (this.dxNodeCorner == null) {
            this.dxNodeCorner = new DXNodeCorner();
            setStatInPropertyDeepCloneFlag(8);
        } else {
            if (getStatInPropertyDeepCloneFlag(8)) {
                return;
            }
            this.dxNodeCorner = this.dxNodeCorner.deepClone(true);
            setStatInPropertyDeepCloneFlag(8);
        }
    }

    public void setNodeAccessibilityBeforeCheck() {
        if (this.dxNodeAccessibility == null) {
            this.dxNodeAccessibility = new DXNodeAccessibility();
            setStatInPropertyDeepCloneFlag(32);
        } else {
            if (getStatInPropertyDeepCloneFlag(32)) {
                return;
            }
            this.dxNodeAccessibility = this.dxNodeAccessibility.deepClone();
            setStatInPropertyDeepCloneFlag(32);
        }
    }

    public void setNodeBorderBeforeCheck() {
        if (this.dxNodeBorder == null) {
            this.dxNodeBorder = new DXNodeBorder();
            setStatInPropertyDeepCloneFlag(16);
        } else {
            if (getStatInPropertyDeepCloneFlag(16)) {
                return;
            }
            this.dxNodeBorder = this.dxNodeBorder.deepClone(true);
            setStatInPropertyDeepCloneFlag(16);
        }
    }

    public void setNodeCommonBeforeCheck() {
        if (this.dxNodeCommon == null) {
            this.dxNodeCommon = new DXNodeCommon();
            setStatInPropertyDeepCloneFlag(64);
        } else {
            if (getStatInPropertyDeepCloneFlag(64)) {
                return;
            }
            this.dxNodeCommon = this.dxNodeCommon.deepClone();
            setStatInPropertyDeepCloneFlag(64);
        }
    }

    public void setNodeFrameBeforeCheck() {
        if (this.dxNodeFrame == null) {
            this.dxNodeFrame = new DXNodeFrame();
            setStatInPropertyDeepCloneFlag(128);
        } else {
            if (getStatInPropertyDeepCloneFlag(128)) {
                return;
            }
            this.dxNodeFrame = this.dxNodeFrame.deepClone();
            setStatInPropertyDeepCloneFlag(128);
        }
    }

    public void setNodeAnimationBeforeCheck() {
        if (this.dxNodeAnimation == null) {
            this.dxNodeAnimation = new DXNodeAnimation();
            setStatInPropertyDeepCloneFlag(256);
        } else {
            if (getStatInPropertyDeepCloneFlag(256)) {
                return;
            }
            this.dxNodeAnimation = this.dxNodeAnimation.deepClone();
            setStatInPropertyDeepCloneFlag(256);
        }
    }

    public void setNodeLowFrequencyPropertyBeforeCheck() {
        if (this.dxNodeLowFrequencyProperty == null) {
            this.dxNodeLowFrequencyProperty = new DXNodeLowFrequencyProperty();
            setStatInPropertyDeepCloneFlag(4);
        } else {
            if (getStatInPropertyDeepCloneFlag(4)) {
                return;
            }
            this.dxNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty.deepClone(true);
            setStatInPropertyDeepCloneFlag(4);
        }
    }

    public boolean getStatInPropertyDeepCloneFlag(int i) {
        return (this.propertyDeepCloneFlag & i) == i;
    }

    public void setStatInPropertyDeepCloneFlag(int i) {
        this.propertyDeepCloneFlag = i | this.propertyDeepCloneFlag;
    }

    public void unsetStatFlagInPropertyDeepCloneFlag(int i) {
        this.propertyDeepCloneFlag = (~i) & this.propertyDeepCloneFlag;
    }

    public void initOriginInfo(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return;
        }
        DXOriginInfo dXOriginInfo = new DXOriginInfo();
        dXOriginInfo.originNode = dXWidgetNode;
        this.originInfo = dXOriginInfo;
        setSourceWidget(dXWidgetNode);
    }

    public DXOriginInfo getOriginInfo() {
        return this.originInfo;
    }

    public DXWidgetNode getOriginNode() {
        DXOriginInfo dXOriginInfo = this.originInfo;
        if (dXOriginInfo == null) {
            return null;
        }
        return dXOriginInfo.originNode;
    }

    public DXFlattenNode getFlattenNode() {
        return this.flattenNode;
    }

    public void setFlattenNode(DXFlattenNode dXFlattenNode) {
        this.flattenNode = dXFlattenNode;
    }

    public DXOriginTreeProperty getDxOriginTreeProperty() {
        if (getOriginNode() == null) {
            return null;
        }
        return getOriginNode().dxOriginTreeProperty;
    }

    public void setDxOriginTreeProperty(DXOriginTreeProperty dXOriginTreeProperty) {
        this.dxOriginTreeProperty = dXOriginTreeProperty;
    }
}
