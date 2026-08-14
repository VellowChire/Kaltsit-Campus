package mtopsdk.mtop.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.streamjson.JSONStreamReader$$ExternalSyntheticLambda0;
import com.alibaba.streamjson.JSONStreamReader$$ExternalSyntheticLambda1;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.global.SwitchConfig;

/* JADX INFO: loaded from: classes8.dex */
public class JsonUtil {
    private static final String TAG = "mtopsdk.JsonUtil";

    public static JSONObject parse(byte[] bArr) {
        JSONObject withJson2 = null;
        if (bArr != null && bArr.length != 0) {
            try {
                if (SwitchConfig.getInstance().isFastJson2Enable()) {
                    withJson2 = parseWithJson2(bArr);
                } else if (SwitchConfig.getInstance().isFastJson1Enable()) {
                    withJson2 = (JSONObject) JSON.parse(bArr, new Feature[0]);
                }
            } catch (Exception e) {
                TBSdkLog.m86613e(TAG, "[JsonUtil]parse error", e);
            }
        }
        return withJson2;
    }

    public static JSONObject parseWithJson2(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader.Context contextCreateReadContext = JSONFactory.createReadContext();
                contextCreateReadContext.setObjectSupplier(new JSONStreamReader$$ExternalSyntheticLambda0());
                contextCreateReadContext.setArraySupplier(new JSONStreamReader$$ExternalSyntheticLambda1());
                return (JSONObject) com.alibaba.fastjson2.JSON.parse(bArr, contextCreateReadContext);
            } catch (Exception e) {
                TBSdkLog.m86613e(TAG, "[JsonUtil]parseWithJson2 error", e);
            }
        }
        return null;
    }

    public static BaseOutDo parseObject(byte[] bArr, Class<?> cls) {
        BaseOutDo baseOutDo;
        if (cls == null || bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            if (SwitchConfig.getInstance().isFastJson2Enable()) {
                JSONReader.Context contextCreateReadContext = JSONFactory.createReadContext();
                contextCreateReadContext.setObjectSupplier(new JSONStreamReader$$ExternalSyntheticLambda0());
                contextCreateReadContext.setArraySupplier(new JSONStreamReader$$ExternalSyntheticLambda1());
                baseOutDo = (BaseOutDo) com.alibaba.fastjson2.JSON.parseObject(bArr, cls, contextCreateReadContext);
            } else {
                if (!SwitchConfig.getInstance().isFastJson1Enable()) {
                    return null;
                }
                baseOutDo = (BaseOutDo) JSON.parseObject(bArr, cls, new Feature[0]);
            }
            return baseOutDo;
        } catch (Exception e) {
            TBSdkLog.m86613e(TAG, "[JsonUtil]parseObject error", e);
            return null;
        }
    }
}
