package com.p1274qq.p1275e.comm;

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
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class GDTFileProvider extends ContentProvider {

    /* JADX INFO: renamed from: b */
    public static final String[] f64774b = {"_display_name", "_size"};

    /* JADX INFO: renamed from: c */
    public static final File f64775c = new File(File.separator);

    /* JADX INFO: renamed from: d */
    public static HashMap<String, InterfaceC17395a> f64776d = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public InterfaceC17395a f64777a;

    /* JADX INFO: renamed from: com.qq.e.comm.GDTFileProvider$a */
    public interface InterfaceC17395a {
        /* JADX INFO: renamed from: a */
        Uri mo76202a(File file);

        /* JADX INFO: renamed from: a */
        File mo76203a(Uri uri);
    }

    /* JADX INFO: renamed from: com.qq.e.comm.GDTFileProvider$b */
    public static class C17396b implements InterfaceC17395a {

        /* JADX INFO: renamed from: a */
        public final String f64778a;

        /* JADX INFO: renamed from: b */
        public final HashMap<String, File> f64779b = new HashMap<>();

        public C17396b(String str) {
            this.f64778a = str;
        }

        /* JADX INFO: renamed from: a */
        public void m76204a(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.f64779b.put(str, file.getCanonicalFile());
            } catch (IOException e) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e);
            }
        }

        @Override // com.p1274qq.p1275e.comm.GDTFileProvider.InterfaceC17395a
        /* JADX INFO: renamed from: a */
        public File mo76203a(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.f64779b.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        @Override // com.p1274qq.p1275e.comm.GDTFileProvider.InterfaceC17395a
        /* JADX INFO: renamed from: a */
        public Uri mo76202a(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.f64779b.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = entry.getValue().getPath();
                boolean zEndsWith = path2.endsWith("/");
                int length = path2.length();
                if (!zEndsWith) {
                    length++;
                }
                return new Uri.Builder().scheme("content").authority(this.f64778a).encodedPath(Uri.encode(entry.getKey()) + DXTemplateNamePathUtil.DIR + Uri.encode(canonicalPath.substring(length), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m76196a(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC17395a m76200b(Context context, String str) {
        InterfaceC17395a interfaceC17395aM76201c;
        synchronized (f64776d) {
            try {
                interfaceC17395aM76201c = f64776d.get(str);
                if (interfaceC17395aM76201c == null) {
                    try {
                        interfaceC17395aM76201c = m76201c(context, str);
                        f64776d.put(str, interfaceC17395aM76201c);
                    } catch (IOException e) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC17395aM76201c;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC17395a m76201c(Context context, String str) throws XmlPullParserException, IOException {
        C17396b c17396b = new C17396b(str);
        XmlResourceParser xmlResourceParserLoadXmlMetaData = context.getPackageManager().resolveContentProvider(str, 128).loadXmlMetaData(context.getPackageManager(), FileProvider.META_DATA_FILE_PROVIDER_PATHS);
        if (xmlResourceParserLoadXmlMetaData == null) {
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        while (true) {
            int next = xmlResourceParserLoadXmlMetaData.next();
            if (next == 1) {
                xmlResourceParserLoadXmlMetaData.close();
                return c17396b;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                File cacheDir = null;
                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, FileProvider.ATTR_PATH);
                if (FileProvider.TAG_ROOT_PATH.equals(name)) {
                    cacheDir = f64775c;
                } else if (FileProvider.TAG_FILES_PATH.equals(name)) {
                    cacheDir = context.getFilesDir();
                } else if (FileProvider.TAG_CACHE_PATH.equals(name)) {
                    cacheDir = context.getCacheDir();
                } else if (FileProvider.TAG_EXTERNAL_FILES.equals(name)) {
                    File[] fileArrM76197a = m76197a(context, (String) null);
                    if (fileArrM76197a.length > 0) {
                        cacheDir = fileArrM76197a[0];
                    }
                } else if (FileProvider.TAG_EXTERNAL_CACHE.equals(name)) {
                    File[] externalCacheDirs = getExternalCacheDirs(context);
                    if (externalCacheDirs.length > 0) {
                        cacheDir = externalCacheDirs[0];
                    }
                } else if ("external-media-path".equals(name)) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    if (externalMediaDirs.length > 0) {
                        cacheDir = externalMediaDirs[0];
                    }
                }
                if (cacheDir != null) {
                    c17396b.m76204a(attributeValue, m76196a(cacheDir, attributeValue2));
                }
            }
        }
    }

    public static File[] getExternalCacheDirs(Context context) {
        return context.getExternalCacheDirs();
    }

    public static Uri getUriForFile(Context context, String str, File file) {
        Uri uri = Uri.EMPTY;
        try {
            return m76200b(context, str).mo76202a(file);
        } catch (Throwable unused) {
            return uri;
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        this.f64777a = m76200b(context, providerInfo.authority);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return this.f64777a.mo76203a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileMo76203a = this.f64777a.mo76203a(uri);
        int iLastIndexOf = fileMo76203a.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo76203a.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        return ParcelFileDescriptor.open(this.f64777a.mo76203a(uri), m76195a(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        File fileMo76203a = this.f64777a.mo76203a(uri);
        if (strArr == null) {
            strArr = f64774b;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = fileMo76203a.getName();
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(fileMo76203a.length());
            }
            i2 = i;
        }
        String[] strArrM76199a = m76199a(strArr3, i2);
        Object[] objArrM76198a = m76198a(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArrM76199a, 1);
        matrixCursor.addRow(objArrM76198a);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    /* JADX INFO: renamed from: a */
    public static Object[] m76198a(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m76199a(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    /* JADX INFO: renamed from: a */
    public static File[] m76197a(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    /* JADX INFO: renamed from: a */
    public static int m76195a(String str) {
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
        throw new IllegalArgumentException("Invalid mode: " + str);
    }
}
