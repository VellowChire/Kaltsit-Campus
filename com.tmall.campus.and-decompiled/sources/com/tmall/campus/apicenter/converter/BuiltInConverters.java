package com.tmall.campus.apicenter.converter;

import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.Converter;
import com.tmall.campus.apicenter.ResponseException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import mtopsdk.mtop.domain.MtopResponse;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class BuiltInConverters extends Converter.Factory {

    public static final class VoidResponseBodyConverter implements Converter<MtopResponse, Void> {
        public static final VoidResponseBodyConverter INSTANCE = new VoidResponseBodyConverter();

        @Override // com.tmall.campus.apicenter.Converter
        public Void convert(MtopResponse mtopResponse) {
            return null;
        }
    }

    @Override // com.tmall.campus.apicenter.Converter.Factory
    public Converter<MtopResponse, ?> responseBodyConverter(Type type, Annotation[] annotationArr, APICenter aPICenter) {
        if (type == JSONObject.class) {
            return JSONObjectResponseBodyConverter.INSTANCE;
        }
        if (type == Void.class) {
            return VoidResponseBodyConverter.INSTANCE;
        }
        return null;
    }

    public static final class JSONObjectResponseBodyConverter implements Converter<MtopResponse, JSONObject> {
        public static final JSONObjectResponseBodyConverter INSTANCE = new JSONObjectResponseBodyConverter();

        @Override // com.tmall.campus.apicenter.Converter
        public JSONObject convert(MtopResponse mtopResponse) throws ResponseException {
            JSONObject dataJsonObject = mtopResponse.getDataJsonObject();
            if (dataJsonObject != null) {
                return dataJsonObject;
            }
            throw new ResponseException(mtopResponse);
        }
    }
}
