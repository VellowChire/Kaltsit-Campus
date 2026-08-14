package com.taobao.android.dinamic.expression.parser;

import android.os.AsyncTask;
import com.taobao.android.dinamic.expression.parser.resolver.ValueResolverFactory;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.view.DinamicError;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class AppStyleParser extends AbsDinamicDataParser {
    private static final String DELIMITER = " .[]";

    public AppStyleParser() {
        new AsyncTask<Void, Void, Void>() { // from class: com.taobao.android.dinamic.expression.parser.AppStyleParser.1
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                AppStyleParserManager.getInstance().loadJsonObj();
                return null;
            }
        }.execute(new Void[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        Object objLoadJsonObj;
        if (list != null) {
            try {
                if (list.size() != 0) {
                    Object obj = list.get(0);
                    if (obj != null) {
                        StringTokenizer stringTokenizer = new StringTokenizer(obj.toString(), " .[]", false);
                        if (stringTokenizer.hasMoreTokens()) {
                            objLoadJsonObj = AppStyleParserManager.getInstance().loadJsonObj();
                            while (stringTokenizer.hasMoreTokens()) {
                                objLoadJsonObj = ValueResolverFactory.getValue(objLoadJsonObj, stringTokenizer.nextToken());
                            }
                        } else {
                            objLoadJsonObj = null;
                        }
                    }
                    return (objLoadJsonObj == null && list.size() > 1) ? list.get(1) : objLoadJsonObj;
                }
            } catch (Exception e) {
                e.printStackTrace();
                dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_TEMPLATE_PARSER_EXCEPTION, "AppStyleParser parse error");
            }
        }
        return null;
    }
}
