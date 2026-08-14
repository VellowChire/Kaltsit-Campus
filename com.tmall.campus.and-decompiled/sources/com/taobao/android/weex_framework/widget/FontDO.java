package com.taobao.android.weex_framework.widget;

import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSFileUtil;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FontDO {
    private static final String SCHEME_DATA = "data";
    private static final String SCHEME_FILE = "file";
    private static final String SCHEME_HTTP = "http";
    private static final String SCHEME_HTTPS = "https";
    private static final String SCHEME_LOCAL = "local";
    public static final int STATE_FAILED = 3;
    public static final int STATE_INIT = 0;
    public static final int STATE_INVALID = -1;
    public static final int STATE_LOADING = 1;
    public static final int STATE_SUCCESS = 2;
    public static final int TYPE_BASE64 = 5;
    public static final int TYPE_FILE = 2;
    public static final int TYPE_LOCAL = 3;
    public static final int TYPE_NATIVE = 4;
    public static final int TYPE_NETWORK = 1;
    public static final int TYPE_UNKNOWN = 0;
    private String filePath;

    @NonNull
    private final String fontFamilyName;
    private Typeface typeface;
    private String url;
    private int type = 4;
    private int state = 2;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FontState {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FontType {
    }

    public FontDO(@NonNull String str, @Nullable String str2, @NonNull MUSDKInstance mUSDKInstance) throws Throwable {
        this.fontFamilyName = str;
        this.url = str2;
        convertUrl(str2, mUSDKInstance);
    }

    public FontDO(@NonNull String str, @NonNull Typeface typeface) {
        this.fontFamilyName = str;
        this.typeface = typeface;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void convertUrl(@Nullable String str, @NonNull MUSDKInstance mUSDKInstance) throws Throwable {
        String strTrim;
        if (str != null) {
            strTrim = str.trim();
        } else {
            strTrim = "";
        }
        byte b = -1;
        if (strTrim.isEmpty()) {
            this.state = -1;
            MUSLog.m78532w(mUSDKInstance, "font url is empty");
            return;
        }
        if (strTrim.matches("^url\\((('.*')|(\".*\"))\\)$")) {
            Uri uri = Uri.parse(strTrim.substring(5, strTrim.length() - 2));
            if (uri != null) {
                this.url = uri.toString();
                try {
                    String scheme = uri.getScheme();
                    if (scheme == null) {
                        MUSLog.m78522e(mUSDKInstance, "no scheme for font url " + this.url);
                        this.state = -1;
                        this.type = 0;
                        return;
                    }
                    switch (scheme.hashCode()) {
                        case 3076010:
                            if (scheme.equals("data")) {
                                b = 4;
                            }
                            break;
                        case 3143036:
                            if (scheme.equals("file")) {
                                b = 2;
                            }
                            break;
                        case 3213448:
                            if (scheme.equals("http")) {
                                b = 0;
                            }
                            break;
                        case 99617003:
                            if (scheme.equals("https")) {
                                b = 1;
                            }
                            break;
                        case 103145323:
                            if (scheme.equals("local")) {
                                b = 3;
                            }
                            break;
                    }
                    if (b == 0 || b == 1) {
                        this.type = 1;
                    } else if (b == 2) {
                        this.type = 2;
                        this.url = uri.getEncodedSchemeSpecificPart();
                    } else if (b == 3) {
                        this.type = 3;
                    } else if (b == 4) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String[] strArrSplit = strTrim.split(SymbolExpUtil.SYMBOL_COMMA);
                        if (strArrSplit != null && strArrSplit.length == 2) {
                            String str2 = strArrSplit[0];
                            if (!TextUtils.isEmpty(str2) && str2.endsWith("base64")) {
                                String str3 = strArrSplit[1];
                                if (!TextUtils.isEmpty(str3)) {
                                    String strMd5 = MUSFileUtil.md5(str3);
                                    File file = new File(MUSEnvironment.getApplication().getCacheDir(), AtomString.ATOM_EXT_UDL_font_family);
                                    if (!file.exists()) {
                                        file.mkdirs();
                                    }
                                    File file2 = new File(file, strMd5);
                                    if (!file2.exists()) {
                                        file2.createNewFile();
                                        MUSFileUtil.saveFile(file2.getPath(), Base64.decode(str3, 0), MUSEnvironment.getApplication());
                                    }
                                    this.url = file2.getPath();
                                    this.type = 5;
                                    MUSLog.m78530i("Parse base64 font cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                                }
                            }
                        }
                    } else {
                        MUSLog.m78522e(mUSDKInstance, "unknown scheme for font url " + this.url);
                        this.type = 0;
                    }
                    this.state = 0;
                } catch (Exception e) {
                    MUSLog.m78527e("convertUrl failed url is " + this.url, e);
                }
            }
        } else {
            this.url = strTrim;
            this.state = -1;
        }
        if (MUSLog.isOpen()) {
            MUSLog.m78520d("load font src: " + strTrim + " parsed url " + this.url + ", type:" + this.type);
        }
    }

    public String getUrl() {
        return this.url;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getType() {
        return this.type;
    }

    public Typeface getTypeface() {
        return this.typeface;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public void setTypeface(Typeface typeface) {
        this.typeface = typeface;
    }

    public void setState(int i) {
        this.state = i;
    }

    public int getState() {
        return this.state;
    }

    @NonNull
    public String getFontFamilyName() {
        return this.fontFamilyName;
    }
}
