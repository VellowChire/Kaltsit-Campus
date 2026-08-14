package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.ali.user.mobile.app.constant.UTConstant;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: ScratchCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 [2\u00020\u0001:\u0001[B'\b\u0007\u0012\u0006\u0010U\u001a\u00020T\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010V\u0012\b\b\u0002\u0010X\u001a\u00020\u0002¢\u0006\u0004\bY\u0010ZJ/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0019\u0010\u0014J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0014R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u0010/\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00107R\u0016\u0010<\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010=R\u0016\u0010?\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R*\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR?\u0010K\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020\u0007\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010B\u001a\u0004\bR\u0010D\"\u0004\bS\u0010F¨\u0006\\"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/ScratchCardView;", "Landroid/view/View;", "", "w", IAdInterListener.AdReqParam.HEIGHT, "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", DXBindingXConstant.RESET, "()V", "", "threshold", "setThreshold", "(F)V", "onDetachedFromWindow", "loadMaskImage", "updateShaderMatrix", "setupMask", "calculateProgress", "Landroid/graphics/Paint;", "maskPaint", "Landroid/graphics/Paint;", "clearPaint", "Landroid/graphics/Bitmap;", "maskBitmap", "Landroid/graphics/Bitmap;", "maskCanvas", "Landroid/graphics/Canvas;", "maskImageBitmap", "Landroid/graphics/BitmapShader;", "maskShader", "Landroid/graphics/BitmapShader;", "cornerRadius$delegate", "Lkotlin/Lazy;", "getCornerRadius", "()F", "cornerRadius", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/RectF;", "Landroid/graphics/Path;", FileProvider.ATTR_PATH, "Landroid/graphics/Path;", "lastX", UTConstant.Args.UT_SUCCESS_F, "lastY", "totalPixels", "I", "clearedPixels", "isCompleted", "Z", "isEnabled", "hasStartedScratching", "Lkotlin/Function0;", "onScratchCompleteListener", "Lkotlin/jvm/functions/Function0;", "getOnScratchCompleteListener", "()Lkotlin/jvm/functions/Function0;", "setOnScratchCompleteListener", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "progress", "onScratchProgressListener", "Lkotlin/jvm/functions/Function1;", "getOnScratchProgressListener", "()Lkotlin/jvm/functions/Function1;", "setOnScratchProgressListener", "(Lkotlin/jvm/functions/Function1;)V", "onScratchStartListener", "getOnScratchStartListener", "setOnScratchStartListener", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ScratchCardView extends View {

    @NotNull
    public final Paint clearPaint;
    public int clearedPixels;

    /* JADX INFO: renamed from: cornerRadius$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy cornerRadius;
    public boolean hasStartedScratching;
    public boolean isCompleted;
    public boolean isEnabled;
    public float lastX;
    public float lastY;

    @Nullable
    public Bitmap maskBitmap;

    @Nullable
    public Canvas maskCanvas;

    @Nullable
    public Bitmap maskImageBitmap;

    @NotNull
    public final Paint maskPaint;

    @Nullable
    public BitmapShader maskShader;

    @Nullable
    public Function0<Unit> onScratchCompleteListener;

    @Nullable
    public Function1<? super Float, Unit> onScratchProgressListener;

    @Nullable
    public Function0<Unit> onScratchStartListener;

    @NotNull
    public final Path path;

    @NotNull
    public final RectF rectF;
    public float threshold;
    public int totalPixels;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScratchCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScratchCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setThreshold(float threshold) {
    }

    public /* synthetic */ ScratchCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScratchCardView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.maskPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeWidth(60.0f);
        this.clearPaint = paint2;
        this.cornerRadius = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.tmall.campus.ui.widget.ScratchCardView$cornerRadius$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(context.getResources().getDimension(R$dimen.dp_8));
            }
        });
        this.rectF = new RectF();
        this.path = new Path();
        this.threshold = 0.2f;
        this.isEnabled = true;
        loadMaskImage();
        this.threshold = ConfigUtils.readFloatConfig("scratch_card_area_threshold", 0.2f);
    }

    private final float getCornerRadius() {
        return ((Number) this.cornerRadius.getValue()).floatValue();
    }

    @Nullable
    public final Function0<Unit> getOnScratchCompleteListener() {
        return this.onScratchCompleteListener;
    }

    public final void setOnScratchCompleteListener(@Nullable Function0<Unit> function0) {
        this.onScratchCompleteListener = function0;
    }

    @Nullable
    public final Function1<Float, Unit> getOnScratchProgressListener() {
        return this.onScratchProgressListener;
    }

    public final void setOnScratchProgressListener(@Nullable Function1<? super Float, Unit> function1) {
        this.onScratchProgressListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnScratchStartListener() {
        return this.onScratchStartListener;
    }

    public final void setOnScratchStartListener(@Nullable Function0<Unit> function0) {
        this.onScratchStartListener = function0;
    }

    public final void loadMaskImage() {
        Unit unit;
        try {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), R$drawable.ic_campus_card_mark);
            this.maskImageBitmap = bitmapDecodeResource;
            if (bitmapDecodeResource != null) {
                if (!bitmapDecodeResource.isRecycled()) {
                    updateShaderMatrix();
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.maskPaint.setColor(Color.parseColor("#ffEAEAEA"));
                this.maskPaint.setShader(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.maskPaint.setColor(Color.parseColor("#ffEAEAEA"));
            this.maskPaint.setShader(null);
        }
    }

    public final void updateShaderMatrix() {
        Bitmap bitmap = this.maskImageBitmap;
        if (bitmap != null) {
            try {
                if (getWidth() <= 0 || getHeight() <= 0 || bitmap.isRecycled()) {
                    return;
                }
                Matrix matrix = new Matrix();
                float width = bitmap.getWidth();
                float height = bitmap.getHeight();
                float width2 = getWidth();
                float height2 = getHeight();
                float fMin = Math.min(width2 / width, height2 / height);
                matrix.setScale(fMin, fMin);
                matrix.postTranslate((width2 - (width * fMin)) * 0.5f, (height2 - (height * fMin)) * 0.5f);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.maskShader = bitmapShader;
                bitmapShader.setLocalMatrix(matrix);
                this.maskPaint.setShader(this.maskShader);
            } catch (Exception e) {
                e.printStackTrace();
                this.maskPaint.setColor(Color.parseColor("#ffEAEAEA"));
                this.maskPaint.setShader(null);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        updateShaderMatrix();
        setupMask();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setupMask() {
        Unit unit;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        Bitmap bitmap = this.maskBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.maskBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Bitmap bitmap2 = this.maskBitmap;
        Intrinsics.checkNotNull(bitmap2);
        this.maskCanvas = new Canvas(bitmap2);
        BitmapShader bitmapShader = this.maskShader;
        if (bitmapShader != null) {
            Paint paint = new Paint(1);
            paint.setShader(bitmapShader);
            paint.setStyle(Paint.Style.FILL);
            Canvas canvas = this.maskCanvas;
            if (canvas != null) {
                canvas.drawRoundRect(this.rectF, getCornerRadius(), getCornerRadius(), paint);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                Paint paint2 = new Paint(1);
                paint2.setColor(Color.parseColor("#ffEAEAEA"));
                paint2.setStyle(Paint.Style.FILL);
                Canvas canvas2 = this.maskCanvas;
                if (canvas2 != null) {
                    canvas2.drawRoundRect(this.rectF, getCornerRadius(), getCornerRadius(), paint2);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
        this.totalPixels = getWidth() * getHeight();
        this.clearedPixels = 0;
        this.isCompleted = false;
        this.hasStartedScratching = false;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.maskBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.isEnabled || this.isCompleted) {
            return false;
        }
        float x = event.getX();
        float y = event.getY();
        int action = event.getAction();
        if (action == 0) {
            if (!this.hasStartedScratching) {
                this.hasStartedScratching = true;
                Function0<Unit> function0 = this.onScratchStartListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.path.moveTo(x, y);
            this.lastX = x;
            this.lastY = y;
            return true;
        }
        if (action == 1) {
            this.path.reset();
            calculateProgress();
        } else if (action == 2) {
            float fAbs = Math.abs(x - this.lastX);
            float fAbs2 = Math.abs(y - this.lastY);
            if (fAbs >= 4.0f || fAbs2 >= 4.0f) {
                Path path = this.path;
                float f = this.lastX;
                float f2 = this.lastY;
                float f3 = 2;
                path.quadTo(f, f2, (x + f) / f3, (y + f2) / f3);
                Canvas canvas = this.maskCanvas;
                if (canvas != null) {
                    canvas.drawPath(this.path, this.clearPaint);
                }
                invalidate();
                this.lastX = x;
                this.lastY = y;
                if (fAbs >= 8.0f || fAbs2 >= 8.0f) {
                    calculateProgress();
                }
            }
        }
        return true;
    }

    public final void calculateProgress() {
        int i;
        Bitmap bitmap = this.maskBitmap;
        if (bitmap != null) {
            int i2 = 0;
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, getHeight()), 4);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                i = 0;
            } else {
                int i3 = 0;
                i = 0;
                while (true) {
                    IntProgression intProgressionStep2 = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, getWidth()), 4);
                    int first2 = intProgressionStep2.getFirst();
                    int last2 = intProgressionStep2.getLast();
                    int step2 = intProgressionStep2.getStep();
                    if ((step2 > 0 && first2 <= last2) || (step2 < 0 && last2 <= first2)) {
                        while (true) {
                            i3++;
                            if (Color.alpha(bitmap.getPixel(first2, first)) == 0) {
                                i++;
                            }
                            if (first2 == last2) {
                                break;
                            } else {
                                first2 += step2;
                            }
                        }
                    }
                    if (first == last) {
                        break;
                    } else {
                        first += step;
                    }
                }
                i2 = i3;
            }
            float f = i2 > 0 ? i / i2 : 0.0f;
            Function1<? super Float, Unit> function1 = this.onScratchProgressListener;
            if (function1 != null) {
                function1.invoke(Float.valueOf(f));
            }
            if (f < this.threshold || this.isCompleted) {
                return;
            }
            this.isCompleted = true;
            Bitmap bitmap2 = this.maskBitmap;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.maskBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap3 = this.maskBitmap;
            Intrinsics.checkNotNull(bitmap3);
            this.maskCanvas = new Canvas(bitmap3);
            invalidate();
            Function0<Unit> function0 = this.onScratchCompleteListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void reset() {
        this.isCompleted = false;
        this.isEnabled = true;
        this.hasStartedScratching = false;
        setupMask();
        invalidate();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.maskBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.maskBitmap = null;
        this.maskCanvas = null;
        Bitmap bitmap2 = this.maskImageBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.maskImageBitmap = null;
        this.maskShader = null;
    }
}
