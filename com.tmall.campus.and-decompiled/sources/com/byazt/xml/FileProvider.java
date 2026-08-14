package com.byazt.xml;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.transform.ZeusTransformUtils;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1066, 1304})
public class FileProvider extends ContentProvider {

    /* JADX INFO: renamed from: t */
    public static InterfaceC10762vf f49230t;

    /* JADX INFO: renamed from: vf */
    public static final String[] f49231vf = {"_display_name", "_size"};

    /* JADX INFO: renamed from: a */
    public static final File f49229a = new File("/");

    /* JADX INFO: renamed from: com.byazt.xml.FileProvider$vf */
    public interface InterfaceC10762vf {
        /* JADX INFO: renamed from: vf */
        Uri mo52820vf(File file);

        /* JADX INFO: renamed from: vf */
        File mo52821vf(Uri uri);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(@NonNull Context context, @NonNull ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        if (f49230t != null) {
            throw new SecurityException("仅允许定义一个FileProvider");
        }
        f49230t = new C10761a(providerInfo.authority);
    }

    @Keep
    public static Uri getUriForFile(@NonNull File file) {
        return f49230t.mo52820vf(file);
    }

    /* JADX INFO: renamed from: vf */
    public static void m52814vf(Plugin plugin, XmlResourceParser xmlResourceParser) {
        try {
            m52815vf(plugin.mPkgName, ZeusTransformUtils.wrapperContext(Zeus.getAppApplication(), plugin.mPkgName), (C10761a) f49230t, xmlResourceParser);
        } catch (IOException | XmlPullParserException e) {
            C7565w.m32366vf(e);
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        int i;
        File fileMo52821vf = f49230t.mo52821vf(uri);
        if (strArr == null) {
            strArr = f49231vf;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = fileMo52821vf.getName();
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(fileMo52821vf.length());
            }
            i2 = i;
        }
        String[] strArrM52819vf = m52819vf(strArr3, i2);
        Object[] objArrM52818vf = m52818vf(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArrM52819vf, 1);
        matrixCursor.addRow(objArrM52818vf);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public String getType(@NonNull Uri uri) {
        File fileMo52821vf = f49230t.mo52821vf(uri);
        int iLastIndexOf = fileMo52821vf.getName().lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo52821vf.getName().substring(iLastIndexOf + 1));
            return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
        }
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(@NonNull Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return f49230t.mo52821vf(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(@NonNull Uri uri, @NonNull String str) throws FileNotFoundException {
        return ParcelFileDescriptor.open(f49230t.mo52821vf(uri), m52812vf(str));
    }

    /* JADX INFO: renamed from: vf */
    private static void m52815vf(String str, Context context, C10761a c10761a, XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            if (next == 2) {
                String name = xmlResourceParser.getName();
                File cacheDir = null;
                String attributeValue = xmlResourceParser.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParser.getAttributeValue(null, p007cj.mobile.p015wm.permission.androidsupport.FileProvider.ATTR_PATH);
                if (p007cj.mobile.p015wm.permission.androidsupport.FileProvider.TAG_ROOT_PATH.equals(name)) {
                    cacheDir = f49229a;
                } else if (p007cj.mobile.p015wm.permission.androidsupport.FileProvider.TAG_FILES_PATH.equals(name)) {
                    cacheDir = context.getFilesDir();
                } else if (p007cj.mobile.p015wm.permission.androidsupport.FileProvider.TAG_CACHE_PATH.equals(name)) {
                    cacheDir = context.getCacheDir();
                } else if (p007cj.mobile.p015wm.permission.androidsupport.FileProvider.TAG_EXTERNAL_FILES.equals(name)) {
                    File[] fileArrM52817vf = m52817vf(context, (String) null);
                    if (fileArrM52817vf.length > 0) {
                        cacheDir = fileArrM52817vf[0];
                    }
                } else if (p007cj.mobile.p015wm.permission.androidsupport.FileProvider.TAG_EXTERNAL_CACHE.equals(name)) {
                    File[] fileArrM52816vf = m52816vf(context);
                    if (fileArrM52816vf.length > 0) {
                        cacheDir = fileArrM52816vf[0];
                    }
                } else if ("external-media-path".equals(name)) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    if (externalMediaDirs.length > 0) {
                        cacheDir = externalMediaDirs[0];
                    }
                }
                if (cacheDir != null) {
                    c10761a.m52822vf(str + "_" + attributeValue, m52813vf(cacheDir, attributeValue2));
                }
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static File[] m52817vf(@NonNull Context context, @Nullable String str) {
        return context.getExternalFilesDirs(str);
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static File[] m52816vf(@NonNull Context context) {
        return context.getExternalCacheDirs();
    }

    /* JADX INFO: renamed from: com.byazt.xml.FileProvider$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1066, 2188})
    public static class C10761a implements InterfaceC10762vf {

        /* JADX INFO: renamed from: a */
        public final HashMap<String, File> f49232a = new HashMap<>();

        /* JADX INFO: renamed from: vf */
        public final String f49233vf;

        public C10761a(String str) {
            this.f49233vf = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m52822vf(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.f49232a.put(str, file.getCanonicalFile());
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to resolve canonical path for ".concat(String.valueOf(file)), e);
            }
        }

        @Override // com.byazt.xml.FileProvider.InterfaceC10762vf
        /* JADX INFO: renamed from: vf */
        public Uri mo52820vf(File file) {
            String strSubstring;
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.f49232a.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains ".concat(String.valueOf(canonicalPath)));
                }
                String path2 = entry.getValue().getPath();
                if (path2.endsWith("/")) {
                    strSubstring = canonicalPath.substring(path2.length());
                } else {
                    strSubstring = canonicalPath.substring(path2.length() + 1);
                }
                return new Uri.Builder().scheme("content").authority(this.f49233vf).encodedPath(Uri.encode(entry.getKey()) + DXTemplateNamePathUtil.DIR + Uri.encode(strSubstring, "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for ".concat(String.valueOf(file)));
            }
        }

        @Override // com.byazt.xml.FileProvider.InterfaceC10762vf
        /* JADX INFO: renamed from: vf */
        public File mo52821vf(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.f49232a.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for ".concat(String.valueOf(uri)));
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for ".concat(String.valueOf(file2)));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m52812vf(String str) {
        if (C13009t.f54750k.equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: ".concat(String.valueOf(str)));
    }

    /* JADX INFO: renamed from: vf */
    private static File m52813vf(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: vf */
    private static String[] m52819vf(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    /* JADX INFO: renamed from: vf */
    private static Object[] m52818vf(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }
}
