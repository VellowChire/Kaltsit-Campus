package com.taobao.android.dxv4common.v4protocol;

/* JADX INFO: loaded from: classes6.dex */
public class IDXV4Protocol {
    Class<? extends IDXLogicEngine> dxLogicEngineClass;
    IDXBinaryLoader idxBinaryLoader;
    IDXExpressionEngine idxExpressionEngine;
    IDXNodeParser idxNodeParser;
    IDXVariableProvider idxVariableProvider;

    public IDXBinaryLoader<IDXBinaryLoader> getIdxBinaryLoader() {
        return this.idxBinaryLoader;
    }

    public void setIdxBinaryLoader(IDXBinaryLoader<IDXBinaryLoader> iDXBinaryLoader) {
        this.idxBinaryLoader = iDXBinaryLoader;
    }

    public IDXExpressionEngine getIdxExpressionEngine() {
        return this.idxExpressionEngine;
    }

    public void setIdxExpressionEngine(IDXExpressionEngine iDXExpressionEngine) {
        this.idxExpressionEngine = iDXExpressionEngine;
    }

    public IDXNodeParser getIdxNodeParser() {
        return this.idxNodeParser;
    }

    public void setIdxNodeParser(IDXNodeParser iDXNodeParser) {
        this.idxNodeParser = iDXNodeParser;
    }

    public IDXVariableProvider getIdxVariableProvider() {
        return this.idxVariableProvider;
    }

    public void setIdxVariableProvider(IDXVariableProvider iDXVariableProvider) {
        this.idxVariableProvider = iDXVariableProvider;
    }

    public Class<? extends IDXLogicEngine> getDxLogicEngineClass() {
        return this.dxLogicEngineClass;
    }

    public void setDxLogicEngineClass(Class<? extends IDXLogicEngine> cls) {
        this.dxLogicEngineClass = cls;
    }
}
