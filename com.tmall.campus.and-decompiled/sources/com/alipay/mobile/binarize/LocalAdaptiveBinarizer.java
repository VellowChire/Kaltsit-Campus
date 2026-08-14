package com.alipay.mobile.binarize;

import android.content.Context;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.Type;
import com.alipay.mobile.binarize.p047rs.ScriptC_localAdaptiveBinarizer;
import com.alipay.p046ma.MaLogger;

/* JADX INFO: loaded from: classes2.dex */
public class LocalAdaptiveBinarizer extends Binarizer {
    private static final String TAG = "LocalAdaptiveBinarizer";
    private byte[] bitMatrixData;
    private Allocation bitMatrixInAllocation;
    private Allocation bitMatrixOutAllocation;
    private Allocation blockAllocation;
    private int height;
    private Allocation inAllocation;

    /* JADX INFO: renamed from: rs */
    private RenderScript f4834rs;
    private ScriptC_localAdaptiveBinarizer scriptC_localAdaptiveBinarizer;
    private Allocation thresholdAllocation;
    private int width;

    public LocalAdaptiveBinarizer(Context context) {
        this.f4834rs = RenderScript.create(context);
        this.scriptC_localAdaptiveBinarizer = new ScriptC_localAdaptiveBinarizer(this.f4834rs);
    }

    @Override // com.alipay.mobile.binarize.Binarizer
    public void initialize(int i, int i2) {
        if (this.width == i && this.height == i2) {
            return;
        }
        destroyAllocations();
        this.width = i;
        this.height = i2;
        int iCeil = (int) Math.ceil(i / 32.0f);
        this.bitMatrixData = new byte[iCeil * i2 * 4];
        RenderScript renderScript = this.f4834rs;
        Type.Builder y = new Type.Builder(renderScript, Element.U8(renderScript)).setX(iCeil * 4).setY(i2);
        this.bitMatrixInAllocation = Allocation.createTyped(this.f4834rs, y.create(), 129);
        this.bitMatrixOutAllocation = Allocation.createTyped(this.f4834rs, y.create(), 129);
        int i3 = ((i + 7) >> 3) / 8;
        int i4 = ((i2 + 7) >> 3) / 8;
        int i5 = 1;
        while (i5 < 5 && (1 << i5) < i3) {
            i5++;
        }
        int i6 = 1;
        while (i6 < 5 && (1 << i6) < i4) {
            i6++;
        }
        int i7 = 1 << i5;
        int i8 = 1 << i6;
        int iCeil2 = (int) Math.ceil(((double) i) / ((double) i7));
        int iCeil3 = (int) Math.ceil(((double) i2) / ((double) i8));
        MaLogger.m2324d(TAG, "blockWidth:" + i7 + ",blockHeight:" + i8);
        RenderScript renderScript2 = this.f4834rs;
        this.inAllocation = Allocation.createTyped(this.f4834rs, new Type.Builder(renderScript2, Element.U8(renderScript2)).setX(i * i2).create(), 129);
        RenderScript renderScript3 = this.f4834rs;
        Type.Builder x = new Type.Builder(renderScript3, Element.U8(renderScript3)).setX(iCeil2 * iCeil3);
        this.blockAllocation = Allocation.createTyped(this.f4834rs, x.create());
        this.thresholdAllocation = Allocation.createTyped(this.f4834rs, x.create());
        this.scriptC_localAdaptiveBinarizer.set_gCurrentFrame(this.inAllocation);
        this.scriptC_localAdaptiveBinarizer.set_gBlockAllocation(this.blockAllocation);
        this.scriptC_localAdaptiveBinarizer.set_gThresholdAllocation(this.thresholdAllocation);
        this.scriptC_localAdaptiveBinarizer.invoke_initLocalBinarizer(i, i2, iCeil2, iCeil3, i7, i8, 8);
    }

    private void destroyAllocations() {
        Allocation allocation = this.inAllocation;
        if (allocation != null) {
            allocation.destroy();
            this.inAllocation.getType().destroy();
        }
        Allocation allocation2 = this.thresholdAllocation;
        if (allocation2 != null) {
            allocation2.destroy();
            this.thresholdAllocation.getType().destroy();
        }
        Allocation allocation3 = this.blockAllocation;
        if (allocation3 != null) {
            allocation3.destroy();
            this.blockAllocation.getType().destroy();
        }
        Allocation allocation4 = this.bitMatrixInAllocation;
        if (allocation4 != null) {
            allocation4.destroy();
            this.bitMatrixInAllocation.getType().destroy();
        }
        Allocation allocation5 = this.bitMatrixOutAllocation;
        if (allocation5 != null) {
            allocation5.destroy();
            this.bitMatrixOutAllocation.getType().destroy();
        }
    }

    @Override // com.alipay.mobile.binarize.Binarizer
    public void destroy() {
        destroyAllocations();
        ScriptC_localAdaptiveBinarizer scriptC_localAdaptiveBinarizer = this.scriptC_localAdaptiveBinarizer;
        if (scriptC_localAdaptiveBinarizer != null) {
            scriptC_localAdaptiveBinarizer.destroy();
        }
        RenderScript renderScript = this.f4834rs;
        if (renderScript != null) {
            renderScript.destroy();
        }
    }

    @Override // com.alipay.mobile.binarize.Binarizer
    public BinarizeResult getBinarizedData(byte[] bArr) {
        this.inAllocation.copyFrom(bArr);
        this.scriptC_localAdaptiveBinarizer.forEach_calculateBlock(this.blockAllocation);
        this.f4834rs.finish();
        this.scriptC_localAdaptiveBinarizer.forEach_calculateThresholdForBlock(this.blockAllocation, this.thresholdAllocation);
        this.f4834rs.finish();
        this.scriptC_localAdaptiveBinarizer.forEach_setBlack(this.bitMatrixInAllocation, this.bitMatrixOutAllocation);
        this.bitMatrixOutAllocation.copyTo(this.bitMatrixData);
        this.f4834rs.finish();
        BinarizeResult binarizeResult = new BinarizeResult();
        binarizeResult.bitMatrixData = this.bitMatrixData;
        binarizeResult.width = this.width;
        binarizeResult.height = this.height;
        return binarizeResult;
    }
}
