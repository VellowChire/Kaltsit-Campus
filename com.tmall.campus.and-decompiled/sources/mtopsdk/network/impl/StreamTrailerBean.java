package mtopsdk.network.impl;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes8.dex */
public class StreamTrailerBean {
    private String retCode = "";
    private String dataLength = "";

    public static StreamTrailerBean create(String str) {
        StreamTrailerBean streamTrailerBean = new StreamTrailerBean();
        if (TextUtils.isEmpty(str)) {
            return streamTrailerBean;
        }
        try {
            JSONObject object = JSON.parseObject(str);
            streamTrailerBean.retCode = object.getString(HttpHeaderConstant.X_RETCODE);
            streamTrailerBean.dataLength = object.getString(HttpHeaderConstant.X_BIN_LENGTH);
        } catch (Throwable unused) {
        }
        return streamTrailerBean;
    }

    public String getRetCode() {
        return this.retCode;
    }

    public String getDataLength() {
        return this.dataLength;
    }
}
