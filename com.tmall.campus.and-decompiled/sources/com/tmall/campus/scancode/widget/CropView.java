package com.tmall.campus.scancode.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout.LayoutModel;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.scancode.R$drawable;
import com.tmall.campus.utils.DeviceUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CropView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 F2\u00020\u0001:\u0002FGB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010(\u001a\u00020\u0012J\u001a\u0010)\u001a\u0004\u0018\u00010 2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\fH\u0002J\b\u0010,\u001a\u00020-H\u0002J0\u0010.\u001a\u00020/2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\fH\u0002J\u0018\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\fH\u0002J\u0010\u00106\u001a\u00020-2\u0006\u00107\u001a\u000208H\u0014J\u0010\u00109\u001a\u00020/2\u0006\u0010:\u001a\u00020;H\u0017J\u0010\u0010<\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\tH\u0002J\u000e\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020\u0012J\u000e\u0010@\u001a\u00020-2\u0006\u0010?\u001a\u00020\u0012J(\u0010A\u001a\u00020-2\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\fH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b#\u0010\u0018R\u001b\u0010%\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b&\u0010\u0018¨\u0006H"}, m86443d2 = {"Lcom/tmall/campus/scancode/widget/CropView;", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cornerExpandSize", "", "cornerRadius", "cornerSize", "cropPaint", "Landroid/graphics/Paint;", "cropRect", "Landroid/graphics/RectF;", "lastTouch", "Landroid/graphics/PointF;", "lbBitmap", "Landroid/graphics/Bitmap;", "getLbBitmap", "()Landroid/graphics/Bitmap;", "lbBitmap$delegate", "Lkotlin/Lazy;", "limitRect", "ltBitmap", "getLtBitmap", "ltBitmap$delegate", "movingCorner", "Lcom/tmall/campus/scancode/widget/CropView$Corner;", "overlayPaint", "rbBitmap", "getRbBitmap", "rbBitmap$delegate", "rtBitmap", "getRtBitmap", "rtBitmap$delegate", "getCropRect", "getTouchedCorner", "x", "y", "innerLimit", "", "isInArea", "", LayoutModel.MODEL_KEY_CENTER_X, LayoutModel.MODEL_KEY_CENTER_Y, BQCCameraParam.FOCUS_AREA_RADIUS, "moveRect", "dx", "dy", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "scaleBitmap", "resId", "setCropRect", "rectF", "setLimitRect", "updateRect", "left", "top", "right", "bottom", "Companion", "Corner", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CropView extends View {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int CropViewHeight;
    public static final int CropViewWidth;
    public final float cornerExpandSize;
    public final float cornerRadius;
    public final float cornerSize;

    @NotNull
    public final Paint cropPaint;

    @NotNull
    public RectF cropRect;

    @NotNull
    public PointF lastTouch;

    /* JADX INFO: renamed from: lbBitmap$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy lbBitmap;

    @NotNull
    public RectF limitRect;

    /* JADX INFO: renamed from: ltBitmap$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ltBitmap;

    @Nullable
    public Corner movingCorner;

    @NotNull
    public final Paint overlayPaint;

    /* JADX INFO: renamed from: rbBitmap$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rbBitmap;

    /* JADX INFO: renamed from: rtBitmap$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rtBitmap;

    /* JADX INFO: compiled from: CropView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Corner.values().length];
            try {
                iArr[Corner.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Corner.RIGHT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Corner.LEFT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Corner.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Corner.MOVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean isInArea(float x, float y, float centerX, float centerY, float radius) {
        float f = centerX - radius;
        if (x <= centerX + radius && f <= x) {
            float f2 = centerY - radius;
            if (y <= centerY + radius && f2 <= y) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: CropView.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/scancode/widget/CropView$Companion;", "", "()V", "CropViewHeight", "", "getCropViewHeight", "()I", "CropViewWidth", "getCropViewWidth", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int getCropViewWidth() {
            return CropView.CropViewWidth;
        }

        public final int getCropViewHeight() {
            return CropView.CropViewHeight;
        }
    }

    static {
        DeviceUtils deviceUtils = DeviceUtils.INSTANCE;
        CropViewWidth = deviceUtils.getScreenWidth();
        CropViewHeight = (deviceUtils.getScreenWidth() * 4) / 3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Resource.getDimens(R$dimen.dp_1));
        this.cropPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.argb(128, 0, 0, 0));
        paint2.setStyle(Paint.Style.FILL);
        this.overlayPaint = paint2;
        this.cornerSize = Resource.getDimens(R$dimen.dp_21);
        this.cornerExpandSize = Resource.getDimens(R$dimen.dp_2);
        this.cornerRadius = Resource.getDimens(R$dimen.dp_8);
        this.cropRect = new RectF();
        this.lastTouch = new PointF();
        this.ltBitmap = LazyKt__LazyJVMKt.lazy(new Function0<Bitmap>() { // from class: com.tmall.campus.scancode.widget.CropView$ltBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bitmap invoke() {
                return this.this$0.scaleBitmap(R$drawable.rec_left_top);
            }
        });
        this.rtBitmap = LazyKt__LazyJVMKt.lazy(new Function0<Bitmap>() { // from class: com.tmall.campus.scancode.widget.CropView$rtBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bitmap invoke() {
                return this.this$0.scaleBitmap(R$drawable.rec_right_top);
            }
        });
        this.lbBitmap = LazyKt__LazyJVMKt.lazy(new Function0<Bitmap>() { // from class: com.tmall.campus.scancode.widget.CropView$lbBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bitmap invoke() {
                return this.this$0.scaleBitmap(R$drawable.rec_left_bottom);
            }
        });
        this.rbBitmap = LazyKt__LazyJVMKt.lazy(new Function0<Bitmap>() { // from class: com.tmall.campus.scancode.widget.CropView$rbBitmap$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bitmap invoke() {
                return this.this$0.scaleBitmap(R$drawable.rec_right_bottom);
            }
        });
        this.limitRect = new RectF(0.0f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE);
    }

    private final Bitmap getLtBitmap() {
        return (Bitmap) this.ltBitmap.getValue();
    }

    private final Bitmap getRtBitmap() {
        return (Bitmap) this.rtBitmap.getValue();
    }

    private final Bitmap getLbBitmap() {
        return (Bitmap) this.lbBitmap.getValue();
    }

    private final Bitmap getRbBitmap() {
        return (Bitmap) this.rbBitmap.getValue();
    }

    public final Bitmap scaleBitmap(int resId) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), resId);
        float f = this.cornerSize;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, (int) f, (int) f, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = new Path();
        float width = getWidth();
        float height = getHeight();
        Path.Direction direction = Path.Direction.CW;
        path.addRect(0.0f, 0.0f, width, height, direction);
        Path path2 = new Path();
        RectF rectF = this.cropRect;
        float f = this.cornerRadius;
        path2.addRoundRect(rectF, f, f, direction);
        path.op(path2, Path.Op.DIFFERENCE);
        canvas.drawPath(path, this.overlayPaint);
        RectF rectF2 = this.cropRect;
        float f2 = this.cornerRadius;
        canvas.drawRoundRect(rectF2, f2, f2, this.cropPaint);
        Bitmap ltBitmap = getLtBitmap();
        RectF rectF3 = this.cropRect;
        float f3 = rectF3.left;
        float f4 = this.cornerExpandSize;
        canvas.drawBitmap(ltBitmap, f3 - f4, rectF3.top - f4, (Paint) null);
        Bitmap rtBitmap = getRtBitmap();
        RectF rectF4 = this.cropRect;
        float f5 = rectF4.right - this.cornerSize;
        float f6 = this.cornerExpandSize;
        canvas.drawBitmap(rtBitmap, f5 + f6, rectF4.top - f6, (Paint) null);
        Bitmap lbBitmap = getLbBitmap();
        RectF rectF5 = this.cropRect;
        float f7 = rectF5.left;
        float f8 = this.cornerExpandSize;
        canvas.drawBitmap(lbBitmap, f7 - f8, (rectF5.bottom - this.cornerSize) + f8, (Paint) null);
        Bitmap rbBitmap = getRbBitmap();
        RectF rectF6 = this.cropRect;
        float f9 = rectF6.right;
        float f10 = this.cornerSize;
        float f11 = this.cornerExpandSize;
        canvas.drawBitmap(rbBitmap, (f9 - f10) + f11, (rectF6.bottom - f10) + f11, (Paint) null);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            this.lastTouch.set(event.getX(), event.getY());
            this.movingCorner = getTouchedCorner(event.getX(), event.getY());
            return true;
        }
        if (action == 2) {
            float x = event.getX() - this.lastTouch.x;
            float y = event.getY() - this.lastTouch.y;
            Corner corner = this.movingCorner;
            int i = corner == null ? -1 : WhenMappings.$EnumSwitchMapping$0[corner.ordinal()];
            if (i == 1) {
                RectF rectF = this.cropRect;
                updateRect(rectF.left + x, rectF.top + y, rectF.right, rectF.bottom);
            } else if (i == 2) {
                RectF rectF2 = this.cropRect;
                updateRect(rectF2.left, rectF2.top + y, rectF2.right + x, rectF2.bottom);
            } else if (i == 3) {
                RectF rectF3 = this.cropRect;
                updateRect(rectF3.left + x, rectF3.top, rectF3.right, rectF3.bottom + y);
            } else if (i == 4) {
                RectF rectF4 = this.cropRect;
                updateRect(rectF4.left, rectF4.top, rectF4.right + x, rectF4.bottom + y);
            } else {
                if (i != 5) {
                    return false;
                }
                moveRect(x, y);
            }
            this.lastTouch.set(event.getX(), event.getY());
            invalidate();
        }
        return super.onTouchEvent(event);
    }

    public final Corner getTouchedCorner(float x, float y) {
        float f = this.cornerSize;
        RectF rectF = this.cropRect;
        if (isInArea(x, y, rectF.left, rectF.top, f)) {
            return Corner.LEFT_TOP;
        }
        RectF rectF2 = this.cropRect;
        if (isInArea(x, y, rectF2.right, rectF2.top, f)) {
            return Corner.RIGHT_TOP;
        }
        RectF rectF3 = this.cropRect;
        if (isInArea(x, y, rectF3.left, rectF3.bottom, f)) {
            return Corner.LEFT_BOTTOM;
        }
        RectF rectF4 = this.cropRect;
        if (isInArea(x, y, rectF4.right, rectF4.bottom, f)) {
            return Corner.RIGHT_BOTTOM;
        }
        if (this.cropRect.contains(x, y)) {
            return Corner.MOVE;
        }
        return null;
    }

    public final void updateRect(float left, float top2, float right, float bottom) {
        innerLimit();
        RectF rectF = this.cropRect;
        float f = 2;
        rectF.set(Math.max(0.0f, Math.min(left, rectF.right - (this.cornerSize * f))), Math.max(0.0f, Math.min(top2, this.cropRect.bottom - (this.cornerSize * f))), Math.min(CropViewWidth, Math.max(right, this.cropRect.left + (this.cornerSize * f))), Math.min(CropViewHeight, Math.max(bottom, this.cropRect.top + (this.cornerSize * f))));
        innerLimit();
    }

    public final void innerLimit() {
        RectF rectF = this.limitRect;
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        RectF rectF2 = this.cropRect;
        rectF2.set(Math.min(Math.max(f, rectF2.left), f3), Math.min(Math.max(f2, this.cropRect.top), f4), Math.max(Math.min(f3, this.cropRect.right), f), Math.max(Math.min(f4, this.cropRect.bottom), f2));
    }

    public final void setCropRect(@NotNull RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        this.cropRect.set(rectF);
        RectF rectF2 = this.cropRect;
        updateRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
        invalidate();
    }

    public final void moveRect(float dx, float dy) {
        RectF rectF = this.cropRect;
        float f = rectF.left + dx;
        float f2 = rectF.top + dy;
        float f3 = rectF.right + dx;
        float f4 = rectF.bottom + dy;
        RectF rectF2 = this.limitRect;
        if (f >= rectF2.left && f3 <= rectF2.right) {
            rectF.offset(dx, 0.0f);
        }
        RectF rectF3 = this.limitRect;
        if (f2 < rectF3.top || f4 > rectF3.bottom) {
            return;
        }
        this.cropRect.offset(0.0f, dy);
    }

    public final void setLimitRect(@NotNull RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        this.limitRect.set(rectF);
        RectF rectF2 = this.cropRect;
        updateRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
        invalidate();
    }

    @NotNull
    public final RectF getCropRect() {
        return this.cropRect;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CropView.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/scancode/widget/CropView$Corner;", "", "(Ljava/lang/String;I)V", "LEFT_TOP", "RIGHT_TOP", "LEFT_BOTTOM", "RIGHT_BOTTOM", "MOVE", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Corner {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Corner[] $VALUES;
        public static final Corner LEFT_TOP = new Corner("LEFT_TOP", 0);
        public static final Corner RIGHT_TOP = new Corner("RIGHT_TOP", 1);
        public static final Corner LEFT_BOTTOM = new Corner("LEFT_BOTTOM", 2);
        public static final Corner RIGHT_BOTTOM = new Corner("RIGHT_BOTTOM", 3);
        public static final Corner MOVE = new Corner("MOVE", 4);

        private static final /* synthetic */ Corner[] $values() {
            return new Corner[]{LEFT_TOP, RIGHT_TOP, LEFT_BOTTOM, RIGHT_BOTTOM, MOVE};
        }

        @NotNull
        public static EnumEntries<Corner> getEntries() {
            return $ENTRIES;
        }

        public static Corner valueOf(String str) {
            return (Corner) Enum.valueOf(Corner.class, str);
        }

        public static Corner[] values() {
            return (Corner[]) $VALUES.clone();
        }

        private Corner(String str, int i) {
        }

        static {
            Corner[] cornerArr$values = $values();
            $VALUES = cornerArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(cornerArr$values);
        }
    }
}
