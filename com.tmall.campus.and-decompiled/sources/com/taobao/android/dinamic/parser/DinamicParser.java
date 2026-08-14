package com.taobao.android.dinamic.parser;

import com.taobao.android.dinamic.DRegisterCenter;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.log.DinamicLogThread;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import com.taobao.android.dinamic.view.ViewResult;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicParser {
    private static ResParser resParser = new ResParser();
    private static FileParser fileParser = new FileParser();
    private static SDCardFileParser sdCardFileParser = new SDCardFileParser();
    private static AssetParser assetParser = new AssetParser();

    public static XmlPullParser getParser(String str, DinamicTemplate dinamicTemplate, ViewResult viewResult) {
        XmlPullParser xmlPullParserOpenXmlResourceParser = (Dinamic.isDebugable() && sdCardFileParser.isFileExist(dinamicTemplate)) ? sdCardFileParser.openXmlResourceParser(str, dinamicTemplate, viewResult) : null;
        long jNanoTime = System.nanoTime();
        if (!dinamicTemplate.isPreset()) {
            XmlPullParser xmlPullParserOpenXmlResourceParser2 = fileParser.openXmlResourceParser(str, dinamicTemplate, viewResult);
            logReadFile(str, dinamicTemplate, xmlPullParserOpenXmlResourceParser2 != null, System.nanoTime() - jNanoTime);
            return xmlPullParserOpenXmlResourceParser2;
        }
        if (xmlPullParserOpenXmlResourceParser == null) {
            xmlPullParserOpenXmlResourceParser = resParser.openXmlResourceParser(str, dinamicTemplate, viewResult);
        }
        if (xmlPullParserOpenXmlResourceParser == null) {
            xmlPullParserOpenXmlResourceParser = assetParser.openXmlResourceParser(str, dinamicTemplate, viewResult);
        }
        logReadFile(str, dinamicTemplate, xmlPullParserOpenXmlResourceParser != null, System.nanoTime() - jNanoTime);
        return xmlPullParserOpenXmlResourceParser;
    }

    private static void logReadFile(final String str, final DinamicTemplate dinamicTemplate, final boolean z, final long j) {
        if (DRegisterCenter.shareCenter().getPerformMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DinamicLogThread.threadHandler.postTask(new Runnable() { // from class: com.taobao.android.dinamic.parser.DinamicParser.1
            @Override // java.lang.Runnable
            public void run() {
                if (Dinamic.isDebugable()) {
                    DinamicLog.m78462d(Dinamic.TAG, "module=" + str + "read File=" + dinamicTemplate + (j / 1000000.0d));
                }
                DRegisterCenter.shareCenter().getPerformMonitor().trackReadTemplate(str, dinamicTemplate, z, null, j / 1000000.0d);
            }
        });
    }
}
