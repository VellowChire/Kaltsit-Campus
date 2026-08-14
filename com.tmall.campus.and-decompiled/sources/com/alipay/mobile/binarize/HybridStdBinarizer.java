package com.alipay.mobile.binarize;

import android.content.Context;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.Type;
import com.alipay.mobile.binarize.p047rs.ScriptC_hybridStdBinarizer;
import com.alipay.p046ma.MaLogger;

/* JADX INFO: loaded from: classes2.dex */
public class HybridStdBinarizer extends Binarizer {
    private static final int LOG_BLOCK_SIZE = 3;
    private static final String TAG = "HybridStdBinarizer";
    private static final int VAR_TH = 25;
    private Allocation averageAllocation;
    private byte[] averageData;
    private Allocation bitMatrixAllocation;
    private byte[] bitMatrixData;
    private int height;
    private Allocation inAllocation;

    /* JADX INFO: renamed from: rs */
    private RenderScript f4833rs;
    private ScriptC_hybridStdBinarizer scriptCHybridStdBinarizer;
    private Allocation typeAllocation;
    private int width;

    public HybridStdBinarizer(Context context) {
        this.f4833rs = RenderScript.create(context);
        this.scriptCHybridStdBinarizer = new ScriptC_hybridStdBinarizer(this.f4833rs);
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
        int i3 = iCeil * i2 * 4;
        MaLogger.m2324d(TAG, "bitMatrixLength is " + i3);
        this.bitMatrixData = new byte[i3];
        RenderScript renderScript = this.f4833rs;
        int i4 = iCeil * 4;
        this.bitMatrixAllocation = Allocation.createTyped(this.f4833rs, new Type.Builder(renderScript, Element.U8(renderScript)).setX(i4).setY(i2).create(), 129);
        int i5 = (i >> 3) * (i2 >> 3);
        this.averageData = new byte[i5];
        RenderScript renderScript2 = this.f4833rs;
        Type.Builder x = new Type.Builder(renderScript2, Element.U8(renderScript2)).setX(i5);
        this.averageAllocation = Allocation.createTyped(this.f4833rs, x.create());
        this.typeAllocation = Allocation.createTyped(this.f4833rs, x.create());
        RenderScript renderScript3 = this.f4833rs;
        Allocation allocationCreateTyped = Allocation.createTyped(this.f4833rs, new Type.Builder(renderScript3, Element.U8(renderScript3)).setX(i * i2).create(), 129);
        this.inAllocation = allocationCreateTyped;
        this.scriptCHybridStdBinarizer.set_gCurrentFrame(allocationCreateTyped);
        this.scriptCHybridStdBinarizer.set_gAverageBlockAllocation(this.averageAllocation);
        this.scriptCHybridStdBinarizer.set_gTypeAllocation(this.typeAllocation);
        this.scriptCHybridStdBinarizer.set_gBitMatrixAllocation(this.bitMatrixAllocation);
        this.scriptCHybridStdBinarizer.invoke_initBinarizer(i, i2, 25, 3, i4);
    }

    private void destroyAllocations() {
        Allocation allocation = this.bitMatrixAllocation;
        if (allocation != null) {
            allocation.destroy();
            this.bitMatrixAllocation.getType().destroy();
        }
        Allocation allocation2 = this.averageAllocation;
        if (allocation2 != null) {
            allocation2.destroy();
            this.averageAllocation.getType().destroy();
        }
        Allocation allocation3 = this.typeAllocation;
        if (allocation3 != null) {
            allocation3.destroy();
            this.typeAllocation.getType().destroy();
        }
        Allocation allocation4 = this.inAllocation;
        if (allocation4 != null) {
            allocation4.destroy();
            this.inAllocation.getType().destroy();
        }
    }

    @Override // com.alipay.mobile.binarize.Binarizer
    public void destroy() {
        destroyAllocations();
        ScriptC_hybridStdBinarizer scriptC_hybridStdBinarizer = this.scriptCHybridStdBinarizer;
        if (scriptC_hybridStdBinarizer != null) {
            scriptC_hybridStdBinarizer.destroy();
        }
        RenderScript renderScript = this.f4833rs;
        if (renderScript != null) {
            renderScript.destroy();
        }
    }

    @Override // com.alipay.mobile.binarize.Binarizer
    public BinarizeResult getBinarizedData(byte[] bArr) {
        this.inAllocation.copyFrom(bArr);
        this.scriptCHybridStdBinarizer.forEach_calAverage(this.averageAllocation);
        this.f4833rs.finish();
        this.averageAllocation.copyTo(this.averageData);
        this.scriptCHybridStdBinarizer.set_avgSum(this.scriptCHybridStdBinarizer.reduce_produceAverage(this.averageData).get());
        this.f4833rs.finish();
        this.scriptCHybridStdBinarizer.forEach_setBlack(this.averageAllocation);
        this.bitMatrixAllocation.copyTo(this.bitMatrixData);
        this.f4833rs.finish();
        BinarizeResult binarizeResult = new BinarizeResult();
        binarizeResult.bitMatrixData = this.bitMatrixData;
        binarizeResult.width = this.width;
        binarizeResult.height = this.height;
        return binarizeResult;
    }
}
