package com.taobao.android.dinamicx_v4.loader;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;

/* JADX INFO: loaded from: classes6.dex */
public class DXIndexSectionLoader implements ISectionLoader {
    private int childLen;
    private int childStart;
    private int commandLen;
    private int commandStart;
    private int constantLen;
    private int constantStart;
    private int exprLen;
    private int exprStart;
    private int extensionLen;
    private int extensionStart;
    private int sectionLen;
    private int sectionStart;
    private int uiLen;
    private int uiStart;
    private int varLen;
    private int varStart;

    public void setSectionStart(int i) {
        this.sectionStart = i;
    }

    public void setSectionLen(int i) {
        this.sectionLen = i - this.sectionStart;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        dXCodeReader.seek(this.sectionStart);
        this.uiStart = dXCodeReader.readInt();
        this.uiLen = dXCodeReader.readInt();
        this.constantStart = dXCodeReader.readInt();
        this.constantLen = dXCodeReader.readInt();
        this.exprStart = dXCodeReader.readInt();
        this.exprLen = dXCodeReader.readInt();
        this.varStart = dXCodeReader.readInt();
        this.varLen = dXCodeReader.readInt();
        this.commandStart = dXCodeReader.readInt();
        this.commandLen = dXCodeReader.readInt();
        this.extensionStart = dXCodeReader.readInt();
        this.extensionLen = dXCodeReader.readInt();
        this.childStart = dXCodeReader.readInt();
        this.childLen = dXCodeReader.readInt();
        return true;
    }

    public int getUiStart() {
        return this.uiStart;
    }

    public int getUiLen() {
        return this.uiLen;
    }

    public int getConstantStart() {
        return this.constantStart;
    }

    public int getConstantLen() {
        return this.constantLen;
    }

    public int getExprStart() {
        return this.exprStart;
    }

    public int getExprLen() {
        return this.exprLen;
    }

    public int getVarStart() {
        return this.varStart;
    }

    public int getVarLen() {
        return this.varLen;
    }

    public int getCommandStart() {
        return this.commandStart;
    }

    public int getCommandLen() {
        return this.commandLen;
    }

    public int getExtensionStart() {
        return this.extensionStart;
    }

    public int getExtensionLen() {
        return this.extensionLen;
    }

    public int getChildStart() {
        return this.childStart;
    }

    public int getChildLen() {
        return this.childLen;
    }
}
