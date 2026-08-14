package com.tmall.campus.apicenter;

import android.text.TextUtils;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Encode;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.apicenter.http.Session;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class RequestFactory {
    public final APICenter apiCenter;
    public String apiName;
    public final Method method;
    public final Annotation[] methodAnnotations;
    public MethodEnum methodEnum;
    public boolean needEncode;
    public boolean needSession;
    public final Annotation[][] parameterAnnotationsArray;
    public final Type[] parameterTypes;
    public ArrayList<String> paramsKeys = new ArrayList<>();
    public String version;

    public RequestFactory(APICenter aPICenter, Method method) {
        this.apiCenter = aPICenter;
        this.method = method;
        this.methodAnnotations = method.getAnnotations();
        this.parameterTypes = method.getGenericParameterTypes();
        this.parameterAnnotationsArray = method.getParameterAnnotations();
    }

    public static RequestFactory parseAnnotations(APICenter aPICenter, Method method) {
        RequestFactory requestFactory = new RequestFactory(aPICenter, method);
        API api = (API) method.getAnnotation(API.class);
        if (api == null) {
            throw new IllegalArgumentException("NOT FOUND @API");
        }
        requestFactory.apiName = api.value();
        requestFactory.version = api.version();
        if ("POST".equals(api.method())) {
            requestFactory.methodEnum = MethodEnum.POST;
        } else {
            requestFactory.methodEnum = MethodEnum.GET;
        }
        requestFactory.needEncode = method.isAnnotationPresent(Encode.class);
        requestFactory.needSession = method.isAnnotationPresent(Session.class);
        for (Annotation[] annotationArr : method.getParameterAnnotations()) {
            for (Annotation annotation : annotationArr) {
                if (annotation instanceof Field) {
                    String strValue = ((Field) annotation).value();
                    if (TextUtils.isEmpty(strValue)) {
                        throw new IllegalArgumentException("invalid @Field: " + strValue);
                    }
                    requestFactory.paramsKeys.add(strValue);
                }
            }
        }
        return requestFactory;
    }

    public MtopRequest create(Object[] objArr) throws IllegalArgumentException {
        MtopRequest mtopRequest = new MtopRequest();
        mtopRequest.setApiName(this.apiName);
        mtopRequest.setVersion(this.version);
        mtopRequest.setNeedSession(this.needSession);
        mtopRequest.setNeedEcode(this.needEncode);
        try {
            HashMap map = new HashMap();
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] != null) {
                    map.put(this.paramsKeys.get(i), String.valueOf(objArr[i]));
                }
            }
            mtopRequest.setData(ReflectUtil.convertMapToDataStr(map));
            return mtopRequest;
        } catch (Throwable th) {
            throw new IllegalArgumentException("create call failed", th);
        }
    }
}
