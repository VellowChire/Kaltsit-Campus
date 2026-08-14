package com.taobao.slide.request;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.slide.core.SlideException;
import com.taobao.slide.util.MD5Util;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseRequest<T> {
    public static boolean existNetworkSdk = false;
    public Context context;
    public String md5;
    public String url;

    public abstract String get() throws Throwable;

    public abstract T parse(String str);

    public BaseRequest(Context context, String str, String str2) {
        this.context = context;
        this.url = str;
        this.md5 = str2;
    }

    public T sync() throws SlideException {
        try {
            String str = get();
            if (TextUtils.isEmpty(str)) {
                throw new SlideException(1011, "result is empty");
            }
            if (!TextUtils.isEmpty(this.md5) && !this.md5.equals(MD5Util.md5(str))) {
                throw new SlideException(1012, "md5 is not matched");
            }
            return parse(str);
        } catch (Throwable th) {
            throw new SlideException(1010, th);
        }
    }
}
