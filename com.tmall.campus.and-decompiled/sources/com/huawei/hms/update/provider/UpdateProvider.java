package com.huawei.hms.update.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.huawei.hms.availableupdate.C12515l;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes5.dex */
public class UpdateProvider extends ContentProvider {
    public static final String AUTHORITIES_SUFFIX = ".hms.update.provider";

    /* JADX INFO: renamed from: a */
    public static final String[] f53670a = {"_display_name", "_size"};

    /* JADX INFO: renamed from: b */
    public static C12515l f53671b = new C12515l();

    /* JADX INFO: renamed from: a */
    public static int m57352a(String str) {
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

    public static File getLocalFile(Context context, String str) {
        f53671b.m56351a(context.getApplicationContext());
        return f53671b.m56349a(str);
    }

    public static Uri getUriForFile(Context context, String str, File file) {
        f53671b.m56351a(context.getApplicationContext());
        return f53671b.m56347a(file, str);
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
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        f53671b.m56351a(getContext().getApplicationContext());
        return f53671b.m56348a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        if (getContext() == null) {
            return "application/octet-stream";
        }
        f53671b.m56351a(getContext().getApplicationContext());
        String name = f53671b.m56348a(uri).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(iLastIndexOf + 1));
            if (!TextUtils.isEmpty(mimeTypeFromExtension)) {
                return mimeTypeFromExtension;
            }
        }
        return "application/octet-stream";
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
        f53671b.m56351a(getContext().getApplicationContext());
        return ParcelFileDescriptor.open(f53671b.m56348a(uri), m57352a(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        f53671b.m56351a(getContext().getApplicationContext());
        File fileM56348a = f53671b.m56348a(uri);
        if (strArr == null) {
            strArr = f53670a;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = fileM56348a.getName();
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(fileM56348a.length());
            }
            i2 = i;
        }
        String[] strArrM57354a = m57354a(strArr3, i2);
        Object[] objArrM57353a = m57353a(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArrM57354a, 1);
        matrixCursor.addRow(objArrM57353a);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    /* JADX INFO: renamed from: a */
    public static String[] m57354a(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    /* JADX INFO: renamed from: a */
    public static Object[] m57353a(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }
}
