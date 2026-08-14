package com.taobao.android.dinamic.parser;

import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import com.taobao.android.dinamic.view.ViewResult;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
public class SDCardFileParser extends AbstractParser {
    private static final String ROOT_DIR = "/sdcard/com.taobao.taobao/home";
    private static final String TAG = "Home.FileParser";
    private Constructor<?> xmlBlockConstructor;

    public SDCardFileParser() {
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

    public boolean isFileExist(DinamicTemplate dinamicTemplate) {
        return new File(ROOT_DIR, dinamicTemplate.name).exists();
    }

    @Override // com.taobao.android.dinamic.parser.AbstractParser, com.taobao.android.dinamic.parser.Parser
    public XmlPullParser openXmlResourceParser(String str, DinamicTemplate dinamicTemplate, ViewResult viewResult) {
        File file;
        if (this.xmlBlockConstructor == null || TextUtils.isEmpty(dinamicTemplate.name)) {
            return null;
        }
        try {
            file = new File(ROOT_DIR, dinamicTemplate.name);
        } catch (Exception e) {
            Log.e(TAG, "Fail to read sdcard layout: " + dinamicTemplate.name, e);
        }
        byte[] bArr = file.exists() ? IOUtils.read(new FileInputStream(file)) : null;
        byte[] bArrBeforeProcess = beforeProcess(bArr, viewResult);
        if (bArrBeforeProcess != null && bArrBeforeProcess.length != 0) {
            Log.d(TAG, "File parser is applied: " + dinamicTemplate.name);
            try {
                Object objInvoke = ReflectUtils.invoke(this.xmlBlockConstructor.newInstance(bArrBeforeProcess), "newParser", new Object[0]);
                if (objInvoke instanceof XmlResourceParser) {
                    return (XmlResourceParser) objInvoke;
                }
            } catch (Exception e2) {
                Log.e(TAG, "New sdcard parser exception: " + dinamicTemplate.name, e2);
            }
        }
        return null;
    }
}
