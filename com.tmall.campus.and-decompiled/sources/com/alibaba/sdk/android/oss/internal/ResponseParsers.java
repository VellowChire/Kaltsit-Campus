package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import android.util.Xml;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import mtopsdk.common.util.SymbolExpUtil;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public final class ResponseParsers {
    public static String trimQuotes(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("\"")) {
            strTrim = strTrim.substring(1);
        }
        return strTrim.endsWith("\"") ? strTrim.substring(0, strTrim.length() - 1) : strTrim;
    }

    public static ServiceException parseResponseErrorXML(ResponseMessage responseMessage, boolean z) throws ClientException {
        String strNextText;
        String strNextText2;
        String str;
        String str2;
        String str3;
        String str4;
        int statusCode = responseMessage.getStatusCode();
        String strHeader = responseMessage.getResponse().header("x-oss-request-id");
        String strNextText3 = null;
        if (z) {
            str2 = strHeader;
            str4 = null;
            str = null;
            strNextText = null;
            str3 = null;
            strNextText2 = null;
        } else {
            try {
                String strString = responseMessage.getResponse().body().string();
                OSSLog.logDebug("errorMessage  ：  \n " + strString);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(strString.getBytes());
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(byteArrayInputStream, SymbolExpUtil.CHARSET_UTF8);
                int eventType = xmlPullParserNewPullParser.getEventType();
                String strNextText4 = null;
                strNextText = null;
                String strNextText5 = null;
                strNextText2 = null;
                while (eventType != 1) {
                    if (eventType == 2) {
                        if ("Code".equals(xmlPullParserNewPullParser.getName())) {
                            strNextText3 = xmlPullParserNewPullParser.nextText();
                        } else if ("Message".equals(xmlPullParserNewPullParser.getName())) {
                            strNextText4 = xmlPullParserNewPullParser.nextText();
                        } else if ("RequestId".equals(xmlPullParserNewPullParser.getName())) {
                            strHeader = xmlPullParserNewPullParser.nextText();
                        } else if ("HostId".equals(xmlPullParserNewPullParser.getName())) {
                            strNextText = xmlPullParserNewPullParser.nextText();
                        } else if ("PartNumber".equals(xmlPullParserNewPullParser.getName())) {
                            strNextText5 = xmlPullParserNewPullParser.nextText();
                        } else if ("PartEtag".equals(xmlPullParserNewPullParser.getName())) {
                            strNextText2 = xmlPullParserNewPullParser.nextText();
                        }
                    }
                    eventType = xmlPullParserNewPullParser.next();
                    if (eventType == 4) {
                        eventType = xmlPullParserNewPullParser.next();
                    }
                }
                str = strNextText3;
                strNextText3 = strNextText4;
                str2 = strHeader;
                String str5 = strNextText5;
                str3 = strString;
                str4 = str5;
            } catch (IOException e) {
                throw new ClientException(e);
            } catch (XmlPullParserException e2) {
                throw new ClientException(e2);
            }
        }
        ServiceException serviceException = new ServiceException(statusCode, strNextText3, str, str2, strNextText, str3);
        if (!TextUtils.isEmpty(strNextText2)) {
            serviceException.setPartEtag(strNextText2);
        }
        if (!TextUtils.isEmpty(str4)) {
            serviceException.setPartNumber(str4);
        }
        return serviceException;
    }

    public static final class PutObjectResponseParser extends AbstractResponseParser<PutObjectResult> {
        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public PutObjectResult parseData(ResponseMessage responseMessage, PutObjectResult putObjectResult) throws IOException {
            putObjectResult.setETag(ResponseParsers.trimQuotes((String) responseMessage.getHeaders().get("ETag")));
            String strString = responseMessage.getResponse().body().string();
            if (!TextUtils.isEmpty(strString)) {
                putObjectResult.setServerCallbackReturnBody(strString);
            }
            return putObjectResult;
        }
    }
}
