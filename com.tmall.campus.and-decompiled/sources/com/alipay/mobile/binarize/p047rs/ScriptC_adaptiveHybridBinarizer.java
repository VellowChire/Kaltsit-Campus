package com.alipay.mobile.binarize.p047rs;

import android.annotation.TargetApi;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.FieldPacker;
import android.renderscript.RSRuntimeException;
import android.renderscript.RenderScript;
import android.renderscript.Script;
import android.renderscript.ScriptC;
import android.renderscript.Type;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(24)
public class ScriptC_adaptiveHybridBinarizer extends ScriptC {
    private static final String __rs_resource_name = "adaptivehybridbinarizer";
    private static final int mExportForEachIdx_calAverage = 3;
    private static final int mExportForEachIdx_calThreshold = 4;
    private static final int mExportForEachIdx_deNoiseByAverage = 1;
    private static final int mExportForEachIdx_setBlack = 2;
    private static final int mExportFuncIdx_initSize = 0;
    private static final int mExportVarIdx_gAverageFrame = 2;
    private static final int mExportVarIdx_gBlockSize = 6;
    private static final int mExportVarIdx_gCount = 9;
    private static final int mExportVarIdx_gCurrentFrame = 0;
    private static final int mExportVarIdx_gHeight = 5;
    private static final int mExportVarIdx_gMinDynamicRange = 3;
    private static final int mExportVarIdx_gSubHeight = 8;
    private static final int mExportVarIdx_gSubWidth = 7;
    private static final int mExportVarIdx_gTempAverageFrame = 1;
    private static final int mExportVarIdx_gWidth = 4;
    private Element __ALLOCATION;
    private Element __I32;
    private Element __I32_3;
    private Element __U8;
    private FieldPacker __rs_fp_ALLOCATION;
    private FieldPacker __rs_fp_I32;
    private Allocation mExportVar_gAverageFrame;
    private int mExportVar_gBlockSize;
    private int mExportVar_gCount;
    private Allocation mExportVar_gCurrentFrame;
    private int mExportVar_gHeight;
    private int mExportVar_gMinDynamicRange;
    private int mExportVar_gSubHeight;
    private int mExportVar_gSubWidth;
    private Allocation mExportVar_gTempAverageFrame;
    private int mExportVar_gWidth;

    public ScriptC_adaptiveHybridBinarizer(RenderScript renderScript) {
        super(renderScript, __rs_resource_name, adaptiveHybridBinarizerBitCode.getBitCode32(), adaptiveHybridBinarizerBitCode.getBitCode64());
        this.__ALLOCATION = Element.ALLOCATION(renderScript);
        this.__I32 = Element.I32(renderScript);
        this.__U8 = Element.U8(renderScript);
        this.__I32_3 = Element.I32_3(renderScript);
    }

    public synchronized void set_gCurrentFrame(Allocation allocation) {
        setVar(0, allocation);
        this.mExportVar_gCurrentFrame = allocation;
    }

    public Allocation get_gCurrentFrame() {
        return this.mExportVar_gCurrentFrame;
    }

    public Script.FieldID getFieldID_gCurrentFrame() {
        return createFieldID(0, null);
    }

    public synchronized void set_gTempAverageFrame(Allocation allocation) {
        setVar(1, allocation);
        this.mExportVar_gTempAverageFrame = allocation;
    }

    public Allocation get_gTempAverageFrame() {
        return this.mExportVar_gTempAverageFrame;
    }

    public Script.FieldID getFieldID_gTempAverageFrame() {
        return createFieldID(1, null);
    }

    public synchronized void set_gAverageFrame(Allocation allocation) {
        setVar(2, allocation);
        this.mExportVar_gAverageFrame = allocation;
    }

    public Allocation get_gAverageFrame() {
        return this.mExportVar_gAverageFrame;
    }

    public Script.FieldID getFieldID_gAverageFrame() {
        return createFieldID(2, null);
    }

    public synchronized void set_gMinDynamicRange(int i) {
        setVar(3, i);
        this.mExportVar_gMinDynamicRange = i;
    }

    public int get_gMinDynamicRange() {
        return this.mExportVar_gMinDynamicRange;
    }

    public Script.FieldID getFieldID_gMinDynamicRange() {
        return createFieldID(3, null);
    }

    public synchronized void set_gWidth(int i) {
        setVar(4, i);
        this.mExportVar_gWidth = i;
    }

    public int get_gWidth() {
        return this.mExportVar_gWidth;
    }

    public Script.FieldID getFieldID_gWidth() {
        return createFieldID(4, null);
    }

    public synchronized void set_gHeight(int i) {
        setVar(5, i);
        this.mExportVar_gHeight = i;
    }

    public int get_gHeight() {
        return this.mExportVar_gHeight;
    }

    public Script.FieldID getFieldID_gHeight() {
        return createFieldID(5, null);
    }

    public synchronized void set_gBlockSize(int i) {
        setVar(6, i);
        this.mExportVar_gBlockSize = i;
    }

    public int get_gBlockSize() {
        return this.mExportVar_gBlockSize;
    }

    public Script.FieldID getFieldID_gBlockSize() {
        return createFieldID(6, null);
    }

    public synchronized void set_gSubWidth(int i) {
        setVar(7, i);
        this.mExportVar_gSubWidth = i;
    }

    public int get_gSubWidth() {
        return this.mExportVar_gSubWidth;
    }

    public Script.FieldID getFieldID_gSubWidth() {
        return createFieldID(7, null);
    }

    public synchronized void set_gSubHeight(int i) {
        setVar(8, i);
        this.mExportVar_gSubHeight = i;
    }

    public int get_gSubHeight() {
        return this.mExportVar_gSubHeight;
    }

    public Script.FieldID getFieldID_gSubHeight() {
        return createFieldID(8, null);
    }

    public synchronized void set_gCount(int i) {
        setVar(9, i);
        this.mExportVar_gCount = i;
    }

    public int get_gCount() {
        return this.mExportVar_gCount;
    }

    public Script.FieldID getFieldID_gCount() {
        return createFieldID(9, null);
    }

    public Script.KernelID getKernelID_deNoiseByAverage() {
        return createKernelID(1, 59, null, null);
    }

    public void forEach_deNoiseByAverage(Allocation allocation, Allocation allocation2) {
        forEach_deNoiseByAverage(allocation, allocation2, null);
    }

    public void forEach_deNoiseByAverage(Allocation allocation, Allocation allocation2, Script.LaunchOptions launchOptions) {
        if (!allocation.getType().getElement().isCompatible(this.__U8)) {
            throw new RSRuntimeException("Type mismatch with U8!");
        }
        if (!allocation2.getType().getElement().isCompatible(this.__U8)) {
            throw new RSRuntimeException("Type mismatch with U8!");
        }
        Type type = allocation.getType();
        Type type2 = allocation2.getType();
        if (type.getCount() != type2.getCount() || type.getX() != type2.getX() || type.getY() != type2.getY() || type.getZ() != type2.getZ() || type.hasFaces() != type2.hasFaces() || type.hasMipmaps() != type2.hasMipmaps()) {
            throw new RSRuntimeException("Dimension mismatch between parameters ain and aout!");
        }
        forEach(1, allocation, allocation2, (FieldPacker) null, launchOptions);
    }

    public Script.KernelID getKernelID_setBlack() {
        return createKernelID(2, 59, null, null);
    }

    public void forEach_setBlack(Allocation allocation, Allocation allocation2) {
        forEach_setBlack(allocation, allocation2, null);
    }

    public void forEach_setBlack(Allocation allocation, Allocation allocation2, Script.LaunchOptions launchOptions) {
        if (!allocation.getType().getElement().isCompatible(this.__U8)) {
            throw new RSRuntimeException("Type mismatch with U8!");
        }
        if (!allocation2.getType().getElement().isCompatible(this.__U8)) {
            throw new RSRuntimeException("Type mismatch with U8!");
        }
        Type type = allocation.getType();
        Type type2 = allocation2.getType();
        if (type.getCount() != type2.getCount() || type.getX() != type2.getX() || type.getY() != type2.getY() || type.getZ() != type2.getZ() || type.hasFaces() != type2.hasFaces() || type.hasMipmaps() != type2.hasMipmaps()) {
            throw new RSRuntimeException("Dimension mismatch between parameters ain and aout!");
        }
        forEach(2, allocation, allocation2, (FieldPacker) null, launchOptions);
    }

    public Script.KernelID getKernelID_calAverage() {
        return createKernelID(3, 57, null, null);
    }

    public void forEach_calAverage(Allocation allocation) {
        forEach_calAverage(allocation, null);
    }

    public void forEach_calAverage(Allocation allocation, Script.LaunchOptions launchOptions) {
        if (!allocation.getType().getElement().isCompatible(this.__U8)) {
            throw new RSRuntimeException("Type mismatch with U8!");
        }
        forEach(3, allocation, (Allocation) null, (FieldPacker) null, launchOptions);
    }

    public Script.KernelID getKernelID_calThreshold() {
        return createKernelID(4, 57, null, null);
    }

    public void forEach_calThreshold(Allocation allocation) {
        forEach_calThreshold(allocation, null);
    }

    public void forEach_calThreshold(Allocation allocation, Script.LaunchOptions launchOptions) {
        if (!allocation.getType().getElement().isCompatible(this.__I32_3)) {
            throw new RSRuntimeException("Type mismatch with I32_3!");
        }
        forEach(4, allocation, (Allocation) null, (FieldPacker) null, launchOptions);
    }

    public Script.InvokeID getInvokeID_initSize() {
        return createInvokeID(0);
    }

    public void invoke_initSize(int i, int i2, int i3, int i4) {
        FieldPacker fieldPacker = new FieldPacker(16);
        fieldPacker.addI32(i);
        fieldPacker.addI32(i2);
        fieldPacker.addI32(i3);
        fieldPacker.addI32(i4);
        invoke(0, fieldPacker);
    }
}
