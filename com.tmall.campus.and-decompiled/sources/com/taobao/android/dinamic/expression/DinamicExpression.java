package com.taobao.android.dinamic.expression;

import android.text.TextUtils;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.expression.parser.DinamicDataParser;
import com.taobao.android.dinamic.expression.parser.DinamicDataParserFactory;
import com.taobao.android.dinamic.expressionv2.ExpressionProcessor;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.view.DinamicError;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicExpression {
    public static final String currentVersion = "2.0";

    public static Object getValue(String str, String str2, DinamicParams dinamicParams) {
        Object rVar = null;
        if (dinamicParams != null && dinamicParams.getOriginalData() != null && str != null) {
            if (str.startsWith(DinamicConstant.DINAMIC_PREFIX_AT)) {
                return ExpressionProcessor.process(str, str2, dinamicParams);
            }
            char[] charArray = str.toCharArray();
            StringBuffer stringBuffer = new StringBuffer();
            StringBuffer stringBuffer2 = new StringBuffer();
            boolean z = false;
            boolean z2 = false;
            StringBuffer stringBuffer3 = stringBuffer;
            String string = null;
            for (char c : charArray) {
                if ('$' == c) {
                    stringBuffer3 = new StringBuffer();
                    stringBuffer2 = new StringBuffer();
                    z2 = false;
                    z = true;
                } else if ('{' == c && z) {
                    string = stringBuffer3.toString();
                    if (DinamicDataParserFactory.containsKey(string)) {
                        z = false;
                        z2 = true;
                    } else {
                        z = false;
                    }
                } else if ('}' == c && z2) {
                    String string2 = stringBuffer2.toString();
                    if (TextUtils.isEmpty(string2)) {
                        rVar = dinamicParams.getOriginalData();
                    } else {
                        DinamicDataParser parser = DinamicDataParserFactory.getParser(string);
                        if (parser != null) {
                            try {
                                rVar = parser.parser(string2, dinamicParams);
                            } catch (Throwable th) {
                                if (Dinamic.isDebugable()) {
                                    DinamicLog.m78468w("DinamicExpresstion", th, "parse express failed, parser=", parser.getClass().getName());
                                }
                                dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_TEMPLATE_PARSER_EXCEPTION, str2);
                            }
                        } else {
                            dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_TEMPLATE_PARSER_NOT_FOUND, str2);
                        }
                    }
                    if (rVar != null && (!(rVar instanceof String) || !TextUtils.isEmpty(rVar.toString()))) {
                        return rVar;
                    }
                    z = false;
                    z2 = false;
                } else if (z) {
                    stringBuffer3.append(c);
                } else if (z2) {
                    stringBuffer2.append(c);
                }
            }
        }
        return rVar;
    }

    public static boolean checkParserVersion(DinamicParams dinamicParams) {
        return dinamicParams != null && dinamicParams.getViewResult().getDinamicTemplate().getCompilerVersion().equals("2.0");
    }
}
