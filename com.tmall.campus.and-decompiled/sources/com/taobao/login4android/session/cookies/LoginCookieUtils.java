package com.taobao.login4android.session.cookies;

import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.fragment.app.FragmentTransaction;
import com.taobao.login4android.log.LoginTLogAdapter;
import com.taobao.login4android.utils.LoginSwitch;

/* JADX INFO: loaded from: classes6.dex */
public class LoginCookieUtils {
    private static final char COMMA = ',';
    private static final String DOMAIN = "domain";
    private static final char EQUAL = '=';
    private static final String EXPIRES = "expires";
    private static final String HTTPS = "https";
    private static final String HTTP_ONLY = "httponly";
    private static final int HTTP_ONLY_LENGTH = 8;
    private static final String MAX_AGE = "max-age";
    private static final int MAX_COOKIE_LENGTH = 4096;
    private static final String PATH = "path";
    private static final char PERIOD = '.';
    private static final char QUOTATION = '\"';
    private static final String SECURE = "secure";
    private static final int SECURE_LENGTH = 6;
    private static final char SEMICOLON = ';';
    private static final String TAG = "login.LoginCookieUtils";
    private static final char WHITE_SPACE = ' ';
    private static Class<?> mCookieManagerProxyClass;

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c9 A[PHI: r7
  0x00c9: PHI (r7v22 int) = (r7v20 int), (r7v24 int) binds: [B:67:0x00eb, B:56:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LoginCookie parseCookie(String str) {
        int iIndexOf;
        int iIndexOf2;
        int length = str.length();
        int iIndexOf3 = 0;
        while (true) {
            if (iIndexOf3 < 0 || iIndexOf3 >= length) {
                break;
            }
            char cCharAt = str.charAt(iIndexOf3);
            char c = WHITE_SPACE;
            if (cCharAt != ' ') {
                int iIndexOf4 = str.indexOf(59, iIndexOf3);
                char c2 = '=';
                int iIndexOf5 = str.indexOf(61, iIndexOf3);
                LoginCookie loginCookie = new LoginCookie();
                if ((iIndexOf4 != -1 && iIndexOf4 < iIndexOf5) || iIndexOf5 == -1) {
                    if (iIndexOf4 == -1) {
                        iIndexOf4 = length;
                    }
                    loginCookie.name = str.substring(iIndexOf3, iIndexOf4);
                    loginCookie.value = null;
                } else {
                    loginCookie.name = str.substring(iIndexOf3, iIndexOf5);
                    if (iIndexOf5 >= length - 1 || str.charAt(iIndexOf5 + 1) != '\"' || (iIndexOf3 = str.indexOf(34, iIndexOf5 + 2)) != -1) {
                        int iIndexOf6 = str.indexOf(59, iIndexOf3);
                        iIndexOf4 = iIndexOf6 == -1 ? length : iIndexOf6;
                        if (iIndexOf4 - iIndexOf5 > 4096) {
                            loginCookie.value = str.substring(iIndexOf5 + 1, iIndexOf5 + FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
                        } else {
                            int i = iIndexOf5 + 1;
                            if (i == iIndexOf4 || iIndexOf4 < iIndexOf5) {
                                loginCookie.value = "";
                            } else {
                                loginCookie.value = str.substring(i, iIndexOf4);
                            }
                        }
                    }
                }
                while (iIndexOf4 >= 0 && iIndexOf4 < length) {
                    if (str.charAt(iIndexOf4) != c && str.charAt(iIndexOf4) != ';') {
                        if (str.charAt(iIndexOf4) == ',') {
                            break;
                        }
                        int i2 = length - iIndexOf4;
                        int i3 = SECURE_LENGTH;
                        if (i2 >= i3 && str.substring(iIndexOf4, iIndexOf4 + i3).equalsIgnoreCase(SECURE)) {
                            iIndexOf4 += i3;
                            loginCookie.secure = true;
                            if (iIndexOf4 == length) {
                                break;
                            }
                            if (str.charAt(iIndexOf4) == c2) {
                            }
                            c = WHITE_SPACE;
                        } else {
                            int i4 = HTTP_ONLY_LENGTH;
                            if (i2 >= i4 && str.substring(iIndexOf4, iIndexOf4 + i4).equalsIgnoreCase(HTTP_ONLY)) {
                                iIndexOf4 += i4;
                                loginCookie.httpOnly = true;
                                if (iIndexOf4 == length) {
                                    break;
                                }
                                if (str.charAt(iIndexOf4) == c2) {
                                    iIndexOf4++;
                                }
                            } else {
                                int iIndexOf7 = str.indexOf(c2, iIndexOf4);
                                if (iIndexOf7 > 0) {
                                    String lowerCase = str.substring(iIndexOf4, iIndexOf7).toLowerCase();
                                    if (lowerCase.equals(EXPIRES) && (iIndexOf2 = str.indexOf(44, iIndexOf7)) != -1 && iIndexOf2 - iIndexOf7 <= 10) {
                                        iIndexOf4 = iIndexOf2 + 1;
                                    }
                                    int iIndexOf8 = str.indexOf(59, iIndexOf4);
                                    iIndexOf4 = str.indexOf(44, iIndexOf4);
                                    if (iIndexOf8 == -1 && iIndexOf4 == -1) {
                                        iIndexOf4 = length;
                                    } else if (iIndexOf8 != -1) {
                                        if (iIndexOf4 != -1) {
                                            iIndexOf8 = Math.min(iIndexOf8, iIndexOf4);
                                        }
                                        iIndexOf4 = iIndexOf8;
                                    }
                                    try {
                                        String strSubstring = str.substring(iIndexOf7 + 1, iIndexOf4);
                                        if (strSubstring.length() > 2 && strSubstring.charAt(0) == '\"' && (iIndexOf = strSubstring.indexOf(34, 1)) > 0) {
                                            strSubstring = strSubstring.substring(1, iIndexOf);
                                        }
                                        String str2 = strSubstring;
                                        if (lowerCase.equals(EXPIRES)) {
                                            try {
                                                loginCookie.expires = HttpDateTime.parse(str2);
                                            } catch (IllegalArgumentException e) {
                                                LoginTLogAdapter.m78553e(TAG, "illegal format for expires: " + str2, e);
                                            }
                                        } else if (lowerCase.equals(MAX_AGE)) {
                                            try {
                                                loginCookie.expires = System.currentTimeMillis() + (Long.parseLong(str2) * 1000);
                                            } catch (NumberFormatException e2) {
                                                LoginTLogAdapter.m78553e(TAG, "illegal format for max-age: " + str2, e2);
                                            }
                                        } else if (lowerCase.equals("path")) {
                                            if (str2.length() > 0) {
                                                loginCookie.path = str2;
                                            }
                                        } else if (lowerCase.equals("domain")) {
                                            int iLastIndexOf = str2.lastIndexOf(46);
                                            if (iLastIndexOf == 0) {
                                                loginCookie.domain = null;
                                            } else {
                                                try {
                                                    Integer.parseInt(str2.substring(iLastIndexOf + 1));
                                                } catch (NumberFormatException unused) {
                                                    String lowerCase2 = str2.toLowerCase();
                                                    if (lowerCase2.charAt(0) != '.') {
                                                        lowerCase2 = PERIOD + lowerCase2;
                                                    }
                                                    loginCookie.domain = lowerCase2;
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                    }
                                    c = WHITE_SPACE;
                                    c2 = '=';
                                } else {
                                    iIndexOf4 = length;
                                }
                            }
                            c = WHITE_SPACE;
                        }
                    } else {
                        iIndexOf4++;
                        c = WHITE_SPACE;
                        c2 = '=';
                    }
                }
                return loginCookie;
            }
            iIndexOf3++;
        }
        return null;
    }

    public static void expiresCookies(LoginCookie loginCookie) {
        loginCookie.expires = 1000L;
    }

    public static String getHttpDomin(LoginCookie loginCookie) {
        String strSubstring = loginCookie.domain;
        if (!TextUtils.isEmpty(strSubstring) && strSubstring.startsWith(".")) {
            strSubstring = strSubstring.substring(1);
        }
        if (LoginSwitch.getSwitch("useHttpsDomain", "true")) {
            return "https://" + strSubstring;
        }
        return "http://" + strSubstring;
    }

    public static String getValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            String cookie = cookieManager.getCookie(".taobao.com");
            if (!TextUtils.isEmpty(cookie)) {
                for (String str2 : cookie.split(";")) {
                    String[] strArrSplit = str2.split("=");
                    if (strArrSplit.length >= 2 && str.equals(strArrSplit[0].trim())) {
                        int iIndexOf = str2.indexOf("=");
                        if (strArrSplit.length == 2) {
                            return strArrSplit[1].trim();
                        }
                        return str2.substring(iIndexOf + 1);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void setCustomCookieManagerClass(Class<?> cls) {
        mCookieManagerProxyClass = cls;
    }

    public static Class<?> getCustomWebViewClass() {
        return mCookieManagerProxyClass;
    }
}
