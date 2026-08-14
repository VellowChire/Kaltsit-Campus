package com.alipay.mobile.binarize;

import android.content.Context;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.Type;
import com.alipay.mobile.binarize.p047rs.ScriptC_adaptiveHybridBinarizer;

/* JADX INFO: loaded from: classes2.dex */
public class AdaptiveHybridBinarizer extends Binarizer {
    private static final int BLOCK_SIZE = 8;
    private static final int MIN_DYNAMIC_RANGE = 24;
    private Allocation averageAllocation;
    private int[] averageData;
    private byte[] bitMatrixData;
    private Allocation bitMatrixInAllocation;
    private Allocation bitMatrixOutAllocation;
    private Allocation denoisedAllocation;
    private int height;
    private byte[] intermediateData;
    private Allocation intermediateInAllocation;

    /* JADX INFO: renamed from: rs */
    private RenderScript f4832rs;
    private ScriptC_adaptiveHybridBinarizer script;
    private Allocation tempAverageAllocation;
    private int width;
    private int xSubNum;
    private int ySubNum;
    private boolean preferWhite = true;
    private boolean deNoiseByAvg = false;

    public AdaptiveHybridBinarizer(Context context) {
        this.f4832rs = RenderScript.create(context);
        this.script = new ScriptC_adaptiveHybridBinarizer(this.f4832rs);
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
        RenderScript renderScript = this.f4832rs;
        Type.Builder y = new Type.Builder(renderScript, Element.U8(renderScript)).setX(iCeil * 4).setY(i2);
        this.bitMatrixInAllocation = Allocation.createTyped(this.f4832rs, y.create(), 129);
        this.bitMatrixOutAllocation = Allocation.createTyped(this.f4832rs, y.create(), 129);
        this.intermediateData = new byte[i * i2];
        RenderScript renderScript2 = this.f4832rs;
        Type.Builder y2 = new Type.Builder(renderScript2, Element.U8(renderScript2)).setX(i).setY(i2);
        this.intermediateInAllocation = Allocation.createTyped(this.f4832rs, y2.create(), 129);
        this.denoisedAllocation = Allocation.createTyped(this.f4832rs, y2.create(), 129);
        this.xSubNum = (i + 7) / 8;
        this.ySubNum = (i2 + 7) / 8;
        RenderScript renderScript3 = this.f4832rs;
        this.tempAverageAllocation = Allocation.createTyped(this.f4832rs, new Type.Builder(renderScript3, Element.I32_3(renderScript3)).setX(this.xSubNum).setY(this.ySubNum).create());
        RenderScript renderScript4 = this.f4832rs;
        this.averageAllocation = Allocation.createTyped(this.f4832rs, new Type.Builder(renderScript4, Element.U8(renderScript4)).setX(this.xSubNum).setY(this.ySubNum).create());
        this.script.invoke_initSize(i, i2, 8, 24);
        this.script.set_gCurrentFrame(this.intermediateInAllocation);
        this.script.set_gTempAverageFrame(this.tempAverageAllocation);
        this.script.set_gAverageFrame(this.averageAllocation);
        this.averageData = new int[this.xSubNum * this.ySubNum * 4];
    }

    private void destroyAllocations() {
        Allocation allocation = this.bitMatrixInAllocation;
        if (allocation != null) {
            allocation.destroy();
            this.bitMatrixInAllocation.getType().destroy();
        }
        Allocation allocation2 = this.bitMatrixOutAllocation;
        if (allocation2 != null) {
            allocation2.destroy();
            this.bitMatrixOutAllocation.getType().destroy();
        }
        Allocation allocation3 = this.averageAllocation;
        if (allocation3 != null) {
            allocation3.destroy();
            this.averageAllocation.getType().destroy();
        }
        Allocation allocation4 = this.denoisedAllocation;
        if (allocation4 != null) {
            allocation4.destroy();
            this.denoisedAllocation.getType().destroy();
        }
        Allocation allocation5 = this.intermediateInAllocation;
        if (allocation5 != null) {
            allocation5.destroy();
            this.intermediateInAllocation.getType().destroy();
        }
        Allocation allocation6 = this.tempAverageAllocation;
        if (allocation6 != null) {
            allocation6.destroy();
            this.tempAverageAllocation.getType().destroy();
        }
    }

    @Override // com.alipay.mobile.binarize.Binarizer
    public void destroy() {
        destroyAllocations();
        ScriptC_adaptiveHybridBinarizer scriptC_adaptiveHybridBinarizer = this.script;
        if (scriptC_adaptiveHybridBinarizer != null) {
            scriptC_adaptiveHybridBinarizer.destroy();
        }
        RenderScript renderScript = this.f4832rs;
        if (renderScript != null) {
            renderScript.destroy();
        }
    }

    public void setDeNoiseByAvg(boolean z) {
        this.deNoiseByAvg = z;
    }

    public void setPreferWhite(boolean z) {
        this.preferWhite = z;
    }

    @Override // com.alipay.mobile.binarize.Binarizer
    public BinarizeResult getBinarizedData(byte[] bArr) {
        this.intermediateInAllocation.copyFrom(bArr);
        if (this.deNoiseByAvg) {
            this.script.forEach_deNoiseByAverage(this.intermediateInAllocation, this.denoisedAllocation);
            this.denoisedAllocation.copyTo(this.intermediateData);
            this.intermediateInAllocation.copyFrom(this.intermediateData);
            this.f4832rs.finish();
            this.script.forEach_calAverage(this.averageAllocation);
        } else {
            this.script.set_gCurrentFrame(this.intermediateInAllocation);
            this.script.forEach_calAverage(this.averageAllocation);
        }
        this.f4832rs.finish();
        this.tempAverageAllocation.copyTo(this.averageData);
        this.f4832rs.finish();
        for (int i = 0; i < this.ySubNum; i++) {
            int i2 = 0;
            while (true) {
                int i3 = this.xSubNum;
                if (i2 < i3) {
                    int i4 = ((i * i3) + i2) * 4;
                    int[] iArr = this.averageData;
                    int i5 = iArr[i4 + 1];
                    int i6 = iArr[i4 + 2] - i5;
                    if (i6 <= 24) {
                        int i7 = this.preferWhite ? i5 >> 1 : (i6 >> 1) + i5;
                        if (i > 0 && i2 > 0) {
                            int i8 = ((i - 1) * i3) + i2;
                            int i9 = i8 - 1;
                            int i10 = ((iArr[i8 * 4] + (iArr[(i3 + i9) * 4] << 1)) + iArr[i9 * 4]) >> 2;
                            if (i5 < i10) {
                                i7 = i10;
                            }
                        }
                        iArr[i4] = i7;
                    }
                    i2++;
                }
            }
        }
        this.tempAverageAllocation.copyFrom(this.averageData);
        this.script.forEach_calThreshold(this.tempAverageAllocation);
        this.f4832rs.finish();
        this.script.forEach_setBlack(this.bitMatrixInAllocation, this.bitMatrixOutAllocation);
        this.bitMatrixOutAllocation.copyTo(this.bitMatrixData);
        this.f4832rs.finish();
        BinarizeResult binarizeResult = new BinarizeResult();
        binarizeResult.bitMatrixData = this.bitMatrixData;
        binarizeResult.width = this.width;
        binarizeResult.height = this.height;
        return binarizeResult;
    }
}
