package mtopsdk.mtop.util;

import com.alibaba.fastjson.JSON;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.IMTOPDataObject;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes8.dex */
public class MtopConvert {
    private static final String TAG = "mtopsdk.MtopConvert";

    @Deprecated
    public static BaseOutDo jsonToOutputDO(byte[] bArr, Class<?> cls) {
        if (cls == null || bArr == null || bArr.length == 0) {
            TBSdkLog.m86610e(TAG, "[jsonToOutputDO]outClass is null or jsonData is blank");
            return null;
        }
        try {
            return (BaseOutDo) JSON.parseObject(new String(bArr, "UTF-8"), cls);
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, "[jsonToOutputDO]invoke JSON.parseObject error ---Class=" + cls.getName(), th);
            return null;
        }
    }

    @Deprecated
    public static BaseOutDo mtopResponseToOutputDO(MtopResponse mtopResponse, Class<?> cls) {
        if (cls == null || mtopResponse == null) {
            TBSdkLog.m86610e(TAG, "outClass is null or response is null");
            return null;
        }
        return jsonToOutputDO(mtopResponse.getBytedata(), cls);
    }

    public static <T> T convertJsonToOutputDO(byte[] bArr, Class<T> cls) {
        if (cls == null || bArr == null || bArr.length == 0) {
            TBSdkLog.m86610e(TAG, "[jsonToOutputDO]outputClass is null or jsonData is blank");
            return null;
        }
        try {
            return (T) JSON.parseObject(new String(bArr, "UTF-8"), cls);
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, "[jsonToOutputDO]invoke JSON.parseObject error ---Class=" + cls.getName(), th);
            return null;
        }
    }

    public static <T> T convertMtopResponseToOutputDO(MtopResponse mtopResponse, Class<T> cls) {
        if (cls == null || mtopResponse == null) {
            TBSdkLog.m86610e(TAG, "outputClass is null or mtopResponse is null");
            return null;
        }
        return (T) convertJsonToOutputDO(mtopResponse.getBytedata(), cls);
    }

    public static MtopRequest inputDoToMtopRequest(IMTOPDataObject iMTOPDataObject) {
        if (iMTOPDataObject == null) {
            return null;
        }
        return ReflectUtil.convertToMtopRequest(iMTOPDataObject);
    }

    public static MtopRequest inputDoToMtopRequest(Object obj) {
        if (obj == null) {
            return null;
        }
        return ReflectUtil.convertToMtopRequest(obj);
    }
}
