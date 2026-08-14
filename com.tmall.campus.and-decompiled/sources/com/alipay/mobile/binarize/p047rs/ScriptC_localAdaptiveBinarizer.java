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
public class ScriptC_localAdaptiveBinarizer extends ScriptC {
    private static final String __rs_resource_name = "localadaptivebinarizer";
    private static final int mExportForEachIdx_calculateBlock = 1;
    private static final int mExportForEachIdx_calculateThresholdForBlock = 2;
    private static final int mExportForEachIdx_setBlack = 3;
    private static final int mExportFuncIdx_initLocalBinarizer = 0;
    private static final int mExportVarIdx_blockHeight = 2;
    private static final int mExportVarIdx_blockMatrixHeight = 4;
    private static final int mExportVarIdx_blockMatrixWidth = 3;
    private static final int mExportVarIdx_blockWidth = 1;
    private static final int mExportVarIdx_gBlockAllocation = 8;
    private static final int mExportVarIdx_gCurrentFrame = 7;
    private static final int mExportVarIdx_gThresholdAllocation = 9;
    private static final int mExportVarIdx_height = 6;
    private static final int mExportVarIdx_width = 5;
    private static final int mExportVarIdx_windowSize = 0;
    private Element __ALLOCATION;
    private Element __I32;
    private Element __U8;
    private FieldPacker __rs_fp_ALLOCATION;
    private FieldPacker __rs_fp_I32;
    private int mExportVar_blockHeight;
    private int mExportVar_blockMatrixHeight;
    private int mExportVar_blockMatrixWidth;
    private int mExportVar_blockWidth;
    private Allocation mExportVar_gBlockAllocation;
    private Allocation mExportVar_gCurrentFrame;
    private Allocation mExportVar_gThresholdAllocation;
    private int mExportVar_height;
    private int mExportVar_width;
    private int mExportVar_windowSize;

    public ScriptC_localAdaptiveBinarizer(RenderScript renderScript) {
        super(renderScript, __rs_resource_name, localAdaptiveBinarizerBitCode.getBitCode32(), localAdaptiveBinarizerBitCode.getBitCode64());
        this.__I32 = Element.I32(renderScript);
        this.__ALLOCATION = Element.ALLOCATION(renderScript);
        this.__U8 = Element.U8(renderScript);
    }

    public synchronized void set_windowSize(int i) {
        setVar(0, i);
        this.mExportVar_windowSize = i;
    }

    public int get_windowSize() {
        return this.mExportVar_windowSize;
    }

    public Script.FieldID getFieldID_windowSize() {
        return createFieldID(0, null);
    }

    public synchronized void set_blockWidth(int i) {
        setVar(1, i);
        this.mExportVar_blockWidth = i;
    }

    public int get_blockWidth() {
        return this.mExportVar_blockWidth;
    }

    public Script.FieldID getFieldID_blockWidth() {
        return createFieldID(1, null);
    }

    public synchronized void set_blockHeight(int i) {
        setVar(2, i);
        this.mExportVar_blockHeight = i;
    }

    public int get_blockHeight() {
        return this.mExportVar_blockHeight;
    }

    public Script.FieldID getFieldID_blockHeight() {
        return createFieldID(2, null);
    }

    public synchronized void set_blockMatrixWidth(int i) {
        setVar(3, i);
        this.mExportVar_blockMatrixWidth = i;
    }

    public int get_blockMatrixWidth() {
        return this.mExportVar_blockMatrixWidth;
    }

    public Script.FieldID getFieldID_blockMatrixWidth() {
        return createFieldID(3, null);
    }

    public synchronized void set_blockMatrixHeight(int i) {
        setVar(4, i);
        this.mExportVar_blockMatrixHeight = i;
    }

    public int get_blockMatrixHeight() {
        return this.mExportVar_blockMatrixHeight;
    }

    public Script.FieldID getFieldID_blockMatrixHeight() {
        return createFieldID(4, null);
    }

    public synchronized void set_width(int i) {
        setVar(5, i);
        this.mExportVar_width = i;
    }

    public int get_width() {
        return this.mExportVar_width;
    }

    public Script.FieldID getFieldID_width() {
        return createFieldID(5, null);
    }

    public synchronized void set_height(int i) {
        setVar(6, i);
        this.mExportVar_height = i;
    }

    public int get_height() {
        return this.mExportVar_height;
    }

    public Script.FieldID getFieldID_height() {
        return createFieldID(6, null);
    }

    public synchronized void set_gCurrentFrame(Allocation allocation) {
        setVar(7, allocation);
        this.mExportVar_gCurrentFrame = allocation;
    }

    public Allocation get_gCurrentFrame() {
        return this.mExportVar_gCurrentFrame;
    }

    public Script.FieldID getFieldID_gCurrentFrame() {
        return createFieldID(7, null);
    }

    public synchronized void set_gBlockAllocation(Allocation allocation) {
        setVar(8, allocation);
        this.mExportVar_gBlockAllocation = allocation;
    }

    public Allocation get_gBlockAllocation() {
        return this.mExportVar_gBlockAllocation;
    }

    public Script.FieldID getFieldID_gBlockAllocation() {
        return createFieldID(8, null);
    }

    public synchronized void set_gThresholdAllocation(Allocation allocation) {
        setVar(9, allocation);
        this.mExportVar_gThresholdAllocation = allocation;
    }

    public Allocation get_gThresholdAllocation() {
        return this.mExportVar_gThresholdAllocation;
    }

    public Script.FieldID getFieldID_gThresholdAllocation() {
        return createFieldID(9, null);
    }

    public Script.KernelID getKernelID_calculateBlock() {
        return createKernelID(1, 41, null, null);
    }

    public void forEach_calculateBlock(Allocation allocation) {
        forEach_calculateBlock(allocation, null);
    }

    public void forEach_calculateBlock(Allocation allocation, Script.LaunchOptions launchOptions) {
        if (!allocation.getType().getElement().isCompatible(this.__U8)) {
            throw new RSRuntimeException("Type mismatch with U8!");
        }
        forEach(1, allocation, (Allocation) null, (FieldPacker) null, launchOptions);
    }

    public Script.KernelID getKernelID_calculateThresholdForBlock() {
        return createKernelID(2, 43, null, null);
    }

    public void forEach_calculateThresholdForBlock(Allocation allocation, Allocation allocation2) {
        forEach_calculateThresholdForBlock(allocation, allocation2, null);
    }

    public void forEach_calculateThresholdForBlock(Allocation allocation, Allocation allocation2, Script.LaunchOptions launchOptions) {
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

    public Script.KernelID getKernelID_setBlack() {
        return createKernelID(3, 59, null, null);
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
        forEach(3, allocation, allocation2, (FieldPacker) null, launchOptions);
    }

    public Script.InvokeID getInvokeID_initLocalBinarizer() {
        return createInvokeID(0);
    }

    public void invoke_initLocalBinarizer(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        FieldPacker fieldPacker = new FieldPacker(28);
        fieldPacker.addI32(i);
        fieldPacker.addI32(i2);
        fieldPacker.addI32(i3);
        fieldPacker.addI32(i4);
        fieldPacker.addI32(i5);
        fieldPacker.addI32(i6);
        fieldPacker.addI32(i7);
        invoke(0, fieldPacker);
    }
}
