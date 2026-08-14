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
public class AssetParser extends AbstractParser {
    private static final String TAG = "Home.AssetParser";
    private Constructor<?> xmlBlockConstructor;

    public AssetParser() {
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
        if (this.xmlBlockConstructor != null && dinamicTemplate != null) {
            byte[] bArrBeforeProcess = beforeProcess(DTemplateManager.templateManagerWithModule(str).readAssert(dinamicTemplate), viewResult);
            if (bArrBeforeProcess == null || bArrBeforeProcess.length == 0) {
                viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_TEMPLATE_FILE_EMPTY, "assert error");
            } else {
                Log.d(TAG, "File parser is applied: " + dinamicTemplate.name);
                try {
                    Object objInvoke = ReflectUtils.invoke(this.xmlBlockConstructor.newInstance(bArrBeforeProcess), "newParser", new Object[0]);
                    if (objInvoke instanceof XmlResourceParser) {
                        return (XmlResourceParser) objInvoke;
                    }
                } catch (Exception e) {
                    viewResult.getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_BYTE_TO_PARSER_ERROR, e.getMessage());
                }
                return null;
            }
        }
        return null;
    }
}
