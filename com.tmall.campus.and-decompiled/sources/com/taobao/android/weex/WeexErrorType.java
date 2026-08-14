package com.taobao.android.weex;

import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;

/* JADX INFO: loaded from: classes6.dex */
public enum WeexErrorType {
    ERR_BIN_DECODE(0),
    ERR_RENDER(1),
    FATAL_RENDER(2),
    ERR_REFRESH(3),
    FATAL_REFRESH(4),
    ERR_INVOKE_CALLBACK(5),
    FATAL_INVOKE_CALLBACK(6),
    ERR_FIRE_EVENT(7),
    FATAL_FIRE_EVENT(8),
    ERR_WINDOW_MSG(9),
    FATAL_WINDOW_MSG(10),
    JS_ERR(11),
    FATAL_ERR(12),
    ERR_DESTROY(13),
    HTTP_ERROR(14),
    ERR_EXECUTE(15),
    FATAL_EXECUTE(16),
    ERR_DISPATCH_EVENT(17),
    FATAL_DISPATCH_EVENT(18),
    UNKNOWN(100),
    WHITE_SCREEN(10018),
    JS_RUNTIME_ERROR(10019),
    IMAGE_ERROR(WXExceptionConfig.EXCEPTION_IMAGE_ERROR),
    VIDEO_ERROR(WXExceptionConfig.EXCEPTION_VIDEO_ERROR),
    RESERVE0(10022),
    FATAL(WXExceptionConfig.EXCEPTION_FATAL),
    SO_LOAD_FAIL(WXExceptionConfig.EXCEPTION_SO_LOAD_FAIL),
    JS_ERROR(WXExceptionConfig.EXCEPTION_JS_RUNTIME_ERROR),
    JS_ENGINE_ERROR(10026),
    MTOP_ERROR(10027),
    WEEX_FRAMEWORK(WXExceptionConfig.EXCEPTION_WEEX_FRAMEWORK),
    UNICORN(WXExceptionConfig.EXCEPTION_UNICORN),
    AREA_COVERAGE(WXExceptionConfig.EXCEPTION_AREA_COVERAGE),
    WHITE_SCREEN_PLATFORM_VIEW(WXExceptionConfig.EXCEPTION_WHITE_SCREEN_PLATFORM_VIEW),
    WIDGET(WXExceptionConfig.EXCEPTION_WIDGET),
    BUSINESS(WXExceptionConfig.EXCEPTION_BUSINESS),
    WHITE_SCREEN_GE_5S(WXExceptionConfig.EXCEPTION_WHITE_SCREEN_GE_5s),
    BIZ_CUSTOM_REPORT(10035),
    COMPONENT_COUNT(10036);

    public final int errCode;

    WeexErrorType(int i) {
        this.errCode = i;
    }

    public static WeexErrorType transformErrorType(int i) {
        WeexErrorType[] weexErrorTypeArrValues = values();
        if (i < 100) {
            if (i < 0 || i >= UNKNOWN.ordinal()) {
                return UNKNOWN;
            }
            return weexErrorTypeArrValues[i];
        }
        int iOrdinal = (i - 10018) + WHITE_SCREEN.ordinal();
        WeexErrorType weexErrorType = UNKNOWN;
        return (iOrdinal <= weexErrorType.ordinal() || iOrdinal >= weexErrorTypeArrValues.length) ? weexErrorType : weexErrorTypeArrValues[iOrdinal];
    }
}
