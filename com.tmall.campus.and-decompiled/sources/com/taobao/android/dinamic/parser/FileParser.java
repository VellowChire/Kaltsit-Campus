package com.taobao.android.dinamic.parser;

import android.content.res.XmlResourceParser;
import android.util.Log;
import com.taobao.android.dinamic.tempate.DTemplateManager;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import com.taobao.android.dinamic.view.DinamicError;
import com.taobao.android.dinamic.view.ViewResult;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
public class FileParser extends AbstractParser {
    private static final String TAG = "Home.FileParser";
    private Constructor<?> xmlBlockConstructor;

    public FileParser() {
        init();
    }

    private void init() {
        try {
            Constructor<?> constructor = Class.forName("android.content.res.XmlBlock").getConstructor(byte[].class);
            this.xmlBlockConstructor = constructor;
            constructor.setAccessible(true);
        } catch (Exception e) {
            Log.e(TAG, "Fail to get XmlBlock", e);
        }
    }

    @Override // com.taobao.android.dinamic.parser.AbstractParser, com.taobao.android.dinamic.parser.Parser
    public XmlPullParser openXmlResourceParser(String str, DinamicTemplate dinamicTemplate, ViewResult viewResult) {
        if (this.xmlBlockConstructor == null || dinamicTemplate == null) {
            viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_XML_BLOCK_CONSTRUCTOR_REFLECT_ERROR, DinamicError.ERROR_CODE_XML_BLOCK_CONSTRUCTOR_REFLECT_ERROR);
            return null;
        }
        DTemplateManager dTemplateManagerTemplateManagerWithModule = DTemplateManager.templateManagerWithModule(str);
        if (!dTemplateManagerTemplateManagerWithModule.getLayoutFileManager().isLocalLayoutFileExists(dTemplateManagerTemplateManagerWithModule.getTemplateKey(dinamicTemplate))) {
            viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_TEMPLATE_FILE_LOST, "downloaded file lost");
            return null;
        }
        try {
            byte[] localTemplate = dTemplateManagerTemplateManagerWithModule.readLocalTemplate(dinamicTemplate);
            if (localTemplate != null && localTemplate.length != 0) {
                try {
                    Object objInvoke = ReflectUtils.invoke(this.xmlBlockConstructor.newInstance(beforeProcess(localTemplate, viewResult)), "newParser", new Object[0]);
                    if (!(objInvoke instanceof XmlResourceParser)) {
                        viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_XML_RES_PARSER_ERROR, DinamicError.ERROR_CODE_XML_RES_PARSER_ERROR);
                        return null;
                    }
                    return (XmlResourceParser) objInvoke;
                } catch (Exception e) {
                    viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_BYTE_TO_PARSER_ERROR, e.getMessage());
                    return null;
                }
            }
            viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_TEMPLATE_FILE_EMPTY, "downloaded file empty");
            return null;
        } catch (Exception e2) {
            viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_BYTE_READ_ERROR, e2.getMessage());
            return null;
        }
    }
}
