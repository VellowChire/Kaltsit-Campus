package com.tmall.campus.ainote.detail;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.bean.MindMapNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MindMapView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001QB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020\nH\u0002J\u0018\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0016H\u0002J\u0018\u0010A\u001a\u00020\u00162\u0006\u0010@\u001a\u00020)2\u0006\u0010B\u001a\u00020\u0007H\u0002J\u0010\u0010C\u001a\u00020;2\u0006\u0010>\u001a\u00020?H\u0014J(\u0010D\u001a\u00020;2\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u0007H\u0014J\u0010\u0010I\u001a\u0002042\u0006\u0010J\u001a\u00020KH\u0016J(\u0010L\u001a\u00020;2\u0006\u0010@\u001a\u00020\u00162\u0006\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\n2\u0006\u0010O\u001a\u00020\nH\u0002J\u000e\u0010P\u001a\u00020;2\u0006\u0010@\u001a\u00020)R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0013\u001a\u0004\b-\u0010.R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R$\u00105\u001a\u0002042\u0006\u00103\u001a\u000204@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006R"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/MindMapView;", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "borderWidth", "", "childTextPaint", "Landroid/graphics/Paint;", "density", "gestureDetector", "Landroid/view/GestureDetector;", "getGestureDetector", "()Landroid/view/GestureDetector;", "gestureDetector$delegate", "Lkotlin/Lazy;", "horizontalGap", "layoutRoot", "Lcom/tmall/campus/ainote/detail/MindMapView$LayoutNode;", "level1BgPaint", "level2BgPaint", "level2BorderPaint", "linePaint", "linePath", "Landroid/graphics/Path;", "matrixValues", "", "maxScale", "minScale", "nodeCornerRadius", "nodePaddingH", "nodePaddingV", "nodeRect", "Landroid/graphics/RectF;", "nodeTextSize", "rootBgPaint", "rootNode", "Lcom/tmall/campus/ainote/bean/MindMapNode;", "rootTextPaint", "scaleDetector", "Landroid/view/ScaleGestureDetector;", "getScaleDetector", "()Landroid/view/ScaleGestureDetector;", "scaleDetector$delegate", "transformMatrix", "Landroid/graphics/Matrix;", "verticalGap", "value", "", "zoomEnabled", "getZoomEnabled", "()Z", "setZoomEnabled", "(Z)V", "buildLayout", "", "currentScale", "drawNode", "canvas", "Landroid/graphics/Canvas;", "node", "measureNode", "depth", "onDraw", "onSizeChanged", "w", IAdInterListener.AdReqParam.HEIGHT, "oldw", "oldh", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "positionNode", "x", "yStart", "scale", "setData", "LayoutNode", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMindMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MindMapView.kt\ncom/tmall/campus/ainote/detail/MindMapView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1549#2:283\n1620#2,3:284\n1#3:287\n*S KotlinDebug\n*F\n+ 1 MindMapView.kt\ncom/tmall/campus/ainote/detail/MindMapView\n*L\n169#1:283\n169#1:284,3\n*E\n"})
public final class MindMapView extends View {
    public final float borderWidth;

    @NotNull
    public final Paint childTextPaint;
    public final float density;

    /* JADX INFO: renamed from: gestureDetector$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy gestureDetector;
    public final float horizontalGap;

    @Nullable
    public LayoutNode layoutRoot;

    @NotNull
    public final Paint level1BgPaint;

    @NotNull
    public final Paint level2BgPaint;

    @NotNull
    public final Paint level2BorderPaint;

    @NotNull
    public final Paint linePaint;

    @NotNull
    public final Path linePath;

    @NotNull
    public final float[] matrixValues;
    public final float maxScale;
    public final float minScale;
    public final float nodeCornerRadius;
    public final float nodePaddingH;
    public final float nodePaddingV;

    @NotNull
    public final RectF nodeRect;
    public final float nodeTextSize;

    @NotNull
    public final Paint rootBgPaint;

    @Nullable
    public MindMapNode rootNode;

    @NotNull
    public final Paint rootTextPaint;

    /* JADX INFO: renamed from: scaleDetector$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy scaleDetector;

    @NotNull
    public final Matrix transformMatrix;
    public final float verticalGap;
    public boolean zoomEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MindMapView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MindMapView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MindMapView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.transformMatrix = new Matrix();
        this.minScale = 0.5f;
        this.maxScale = 3.0f;
        this.matrixValues = new float[9];
        this.scaleDetector = LazyKt__LazyJVMKt.lazy(new Function0<ScaleGestureDetector>() { // from class: com.tmall.campus.ainote.detail.MindMapView$scaleDetector$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ScaleGestureDetector invoke() {
                Context context2 = context;
                final MindMapView mindMapView = this;
                return new ScaleGestureDetector(context2, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.tmall.campus.ainote.detail.MindMapView$scaleDetector$2.1
                    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
                    public boolean onScale(@NotNull ScaleGestureDetector detector) {
                        Intrinsics.checkNotNullParameter(detector, "detector");
                        float fCurrentScale = mindMapView.currentScale();
                        float fCoerceIn = RangesKt___RangesKt.coerceIn(detector.getScaleFactor() * fCurrentScale, mindMapView.minScale, mindMapView.maxScale) / fCurrentScale;
                        mindMapView.transformMatrix.postScale(fCoerceIn, fCoerceIn, detector.getFocusX(), detector.getFocusY());
                        mindMapView.invalidate();
                        return true;
                    }
                });
            }
        });
        this.gestureDetector = LazyKt__LazyJVMKt.lazy(new Function0<GestureDetector>() { // from class: com.tmall.campus.ainote.detail.MindMapView$gestureDetector$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GestureDetector invoke() {
                Context context2 = context;
                final MindMapView mindMapView = this;
                return new GestureDetector(context2, new GestureDetector.SimpleOnGestureListener() { // from class: com.tmall.campus.ainote.detail.MindMapView$gestureDetector$2.1
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public boolean onScroll(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float distanceX, float distanceY) {
                        Intrinsics.checkNotNullParameter(e2, "e2");
                        mindMapView.transformMatrix.postTranslate(-distanceX, -distanceY);
                        mindMapView.invalidate();
                        return true;
                    }

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                    public boolean onDoubleTap(@NotNull MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        mindMapView.transformMatrix.reset();
                        mindMapView.invalidate();
                        return true;
                    }
                });
            }
        });
        float f = getResources().getDisplayMetrics().density;
        this.density = f;
        this.nodeCornerRadius = f * 8.0f;
        this.nodePaddingH = 8.0f * f;
        this.nodePaddingV = f * 6.0f;
        this.verticalGap = 6.0f * f;
        this.horizontalGap = 24.0f * f;
        float f2 = 10.0f * f;
        this.nodeTextSize = f2;
        float f3 = f * 1.0f;
        this.borderWidth = f3;
        Paint paint = new Paint(1);
        paint.setColor(-8096513);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.rootBgPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-658177);
        paint2.setStyle(style);
        this.level1BgPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        paint3.setStyle(style);
        this.level2BgPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-2105621);
        Paint.Style style2 = Paint.Style.STROKE;
        paint4.setStyle(style2);
        paint4.setStrokeWidth(f3);
        this.level2BorderPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(-1);
        paint5.setTextSize(f2);
        this.rootTextPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setColor(-13224643);
        paint6.setTextSize(f2);
        this.childTextPaint = paint6;
        Paint paint7 = new Paint(1);
        paint7.setColor(-3883009);
        paint7.setStyle(style2);
        paint7.setStrokeWidth(f * 1.0f);
        this.linePaint = paint7;
        this.linePath = new Path();
        this.nodeRect = new RectF();
    }

    public /* synthetic */ MindMapView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final boolean getZoomEnabled() {
        return this.zoomEnabled;
    }

    public final void setZoomEnabled(boolean z) {
        this.zoomEnabled = z;
        if (z) {
            this.transformMatrix.reset();
            invalidate();
        }
    }

    public final float currentScale() {
        this.transformMatrix.getValues(this.matrixValues);
        return this.matrixValues[0];
    }

    private final ScaleGestureDetector getScaleDetector() {
        return (ScaleGestureDetector) this.scaleDetector.getValue();
    }

    private final GestureDetector getGestureDetector() {
        return (GestureDetector) this.gestureDetector.getValue();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.zoomEnabled) {
            return super.onTouchEvent(event);
        }
        getScaleDetector().onTouchEvent(event);
        getGestureDetector().onTouchEvent(event);
        return true;
    }

    public final void setData(@NotNull MindMapNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.rootNode = node;
        if (getWidth() > 0 && getHeight() > 0) {
            buildLayout();
        }
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (this.rootNode != null) {
            buildLayout();
            invalidate();
        }
    }

    public final void buildLayout() {
        MindMapNode mindMapNode = this.rootNode;
        if (mindMapNode == null) {
            return;
        }
        LayoutNode layoutNodeMeasureNode = measureNode(mindMapNode, 0);
        float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        float fMin = Math.min(width / RangesKt___RangesKt.coerceAtLeast(layoutNodeMeasureNode.getSubtreeWidth(), 1.0f), Math.min(height / RangesKt___RangesKt.coerceAtLeast(layoutNodeMeasureNode.getSubtreeHeight(), 1.0f), 1.0f));
        positionNode(layoutNodeMeasureNode, getPaddingLeft() + ((width - (layoutNodeMeasureNode.getSubtreeWidth() * fMin)) / 2.0f), getPaddingTop() + ((height - (layoutNodeMeasureNode.getSubtreeHeight() * fMin)) / 2.0f), fMin);
        this.layoutRoot = layoutNodeMeasureNode;
    }

    public final LayoutNode measureNode(MindMapNode node, int depth) {
        List listEmptyList;
        float size;
        Float fValueOf;
        String title = node.getTitle();
        if (title == null) {
            title = "";
        }
        String str = title;
        this.childTextPaint.setTextSize(this.nodeTextSize);
        float f = 2;
        float fMeasureText = this.childTextPaint.measureText(str) + (this.nodePaddingH * f);
        Paint.FontMetrics fontMetrics = this.childTextPaint.getFontMetrics();
        float f2 = (fontMetrics.descent - fontMetrics.ascent) + (this.nodePaddingV * f);
        List<MindMapNode> topic = node.getTopic();
        if (topic == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            List<MindMapNode> list = topic;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(measureNode((MindMapNode) it.next(), depth + 1));
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList.isEmpty()) {
            size = 0.0f;
        } else {
            Iterator it2 = listEmptyList.iterator();
            double subtreeHeight = 0.0d;
            while (it2.hasNext()) {
                subtreeHeight += (double) ((LayoutNode) it2.next()).getSubtreeHeight();
            }
            size = ((float) subtreeHeight) + ((listEmptyList.size() - 1) * this.verticalGap);
        }
        float fMax = Math.max(f2, size);
        Iterator it3 = listEmptyList.iterator();
        if (it3.hasNext()) {
            float subtreeWidth = ((LayoutNode) it3.next()).getSubtreeWidth();
            while (it3.hasNext()) {
                subtreeWidth = Math.max(subtreeWidth, ((LayoutNode) it3.next()).getSubtreeWidth());
            }
            fValueOf = Float.valueOf(subtreeWidth);
        } else {
            fValueOf = null;
        }
        return new LayoutNode(str, depth, fMeasureText, f2, fMeasureText + (listEmptyList.isEmpty() ? 0.0f : this.horizontalGap + (fValueOf != null ? fValueOf.floatValue() : 0.0f)), fMax, listEmptyList, 0.0f, 0.0f, 0.0f, 896, null);
    }

    public final void positionNode(LayoutNode node, float x, float yStart, float scale) {
        float nodeHeight = node.getNodeHeight() * scale;
        float subtreeHeight = node.getSubtreeHeight() * scale;
        node.setX(x);
        node.setY(((subtreeHeight - nodeHeight) / 2.0f) + yStart);
        node.setScale(scale);
        if (node.getChildren().isEmpty()) {
            return;
        }
        Iterator<T> it = node.getChildren().iterator();
        double subtreeHeight2 = 0.0d;
        while (it.hasNext()) {
            subtreeHeight2 += (double) (((LayoutNode) it.next()).getSubtreeHeight() * scale);
        }
        float size = yStart + ((subtreeHeight - (((float) subtreeHeight2) + (((node.getChildren().size() - 1) * this.verticalGap) * scale))) / 2.0f);
        float nodeWidth = x + (node.getNodeWidth() * scale) + (this.horizontalGap * scale);
        for (LayoutNode layoutNode : node.getChildren()) {
            float subtreeHeight3 = layoutNode.getSubtreeHeight() * scale;
            positionNode(layoutNode, nodeWidth, size, scale);
            size += subtreeHeight3 + (this.verticalGap * scale);
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.zoomEnabled) {
            canvas.save();
            canvas.concat(this.transformMatrix);
        }
        LayoutNode layoutNode = this.layoutRoot;
        if (layoutNode != null) {
            drawNode(canvas, layoutNode);
        }
        if (this.zoomEnabled) {
            canvas.restore();
        }
    }

    public final void drawNode(Canvas canvas, LayoutNode node) {
        Paint paint;
        float scale = node.getScale();
        float nodeWidth = node.getNodeWidth() * scale;
        float nodeHeight = node.getNodeHeight() * scale;
        float f = this.nodeCornerRadius * scale;
        this.nodeRect.set(node.getX(), node.getY(), node.getX() + nodeWidth, node.getY() + nodeHeight);
        int depth = node.getDepth();
        if (depth == 0) {
            paint = this.rootBgPaint;
        } else if (depth == 1) {
            paint = this.level1BgPaint;
        } else {
            paint = this.level2BgPaint;
        }
        canvas.drawRoundRect(this.nodeRect, f, f, paint);
        if (node.getDepth() >= 2) {
            canvas.drawRoundRect(this.nodeRect, f, f, this.level2BorderPaint);
        }
        Paint paint2 = node.getDepth() == 0 ? this.rootTextPaint : this.childTextPaint;
        paint2.setTextSize(this.nodeTextSize * scale);
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        float f2 = nodeHeight / 2.0f;
        canvas.drawText(node.getTitle(), node.getX() + (this.nodePaddingH * scale), (node.getY() + f2) - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paint2);
        float y = node.getY() + f2;
        float x = node.getX() + nodeWidth;
        for (LayoutNode layoutNode : node.getChildren()) {
            layoutNode.getNodeWidth();
            float y2 = layoutNode.getY() + ((layoutNode.getNodeHeight() * scale) / 2.0f);
            float x2 = layoutNode.getX();
            this.linePath.reset();
            this.linePath.moveTo(x, y);
            float f3 = (x + x2) / 2.0f;
            this.linePath.cubicTo(f3, y, f3, y2, x2, y2);
            canvas.drawPath(this.linePath, this.linePaint);
            drawNode(canvas, layoutNode);
        }
    }

    /* JADX INFO: compiled from: MindMapView.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0002\u0010\u0010R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u001a¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/MindMapView$LayoutNode;", "", "title", "", "depth", "", "nodeWidth", "", "nodeHeight", "subtreeWidth", "subtreeHeight", "children", "", "x", "y", "scale", "(Ljava/lang/String;IFFFFLjava/util/List;FFF)V", "getChildren", "()Ljava/util/List;", "getDepth", "()I", "getNodeHeight", "()F", "getNodeWidth", "getScale", "setScale", "(F)V", "getSubtreeHeight", "getSubtreeWidth", "getTitle", "()Ljava/lang/String;", "getX", "setX", "getY", "setY", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class LayoutNode {

        @NotNull
        public final List<LayoutNode> children;
        public final int depth;
        public final float nodeHeight;
        public final float nodeWidth;
        public float scale;
        public final float subtreeHeight;
        public final float subtreeWidth;

        @NotNull
        public final String title;
        public float x;
        public float y;

        public LayoutNode(@NotNull String title, int i, float f, float f2, float f3, float f4, @NotNull List<LayoutNode> children, float f5, float f6, float f7) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(children, "children");
            this.title = title;
            this.depth = i;
            this.nodeWidth = f;
            this.nodeHeight = f2;
            this.subtreeWidth = f3;
            this.subtreeHeight = f4;
            this.children = children;
            this.x = f5;
            this.y = f6;
            this.scale = f7;
        }

        public /* synthetic */ LayoutNode(String str, int i, float f, float f2, float f3, float f4, List list, float f5, float f6, float f7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, f, f2, f3, f4, list, (i2 & 128) != 0 ? 0.0f : f5, (i2 & 256) != 0 ? 0.0f : f6, (i2 & 512) != 0 ? 1.0f : f7);
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final int getDepth() {
            return this.depth;
        }

        public final float getNodeWidth() {
            return this.nodeWidth;
        }

        public final float getNodeHeight() {
            return this.nodeHeight;
        }

        public final float getSubtreeWidth() {
            return this.subtreeWidth;
        }

        public final float getSubtreeHeight() {
            return this.subtreeHeight;
        }

        @NotNull
        public final List<LayoutNode> getChildren() {
            return this.children;
        }

        public final float getX() {
            return this.x;
        }

        public final void setX(float f) {
            this.x = f;
        }

        public final float getY() {
            return this.y;
        }

        public final void setY(float f) {
            this.y = f;
        }

        public final float getScale() {
            return this.scale;
        }

        public final void setScale(float f) {
            this.scale = f;
        }
    }
}
