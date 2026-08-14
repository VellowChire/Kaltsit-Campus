package com.taobao.android.dxv4common.logic.dex.bridge;

import android.os.Build;
import androidx.annotation.Keep;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import dalvik.system.DexClassLoader;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXNativeLogicLoader extends DexClassLoader {
    private static final String TAG = "DXNativeLogicLoader";
    private String childName;
    private String childVersion;
    private List<DXNativeLogicLoader> dependenciesLoaderList;
    private String dexPath;
    private String name;
    private boolean needFind;
    private String parentLoaderName;
    private String parentLoaderVersion;
    private boolean reversedLoad;
    private String version;

    public DXNativeLogicLoader(String str, boolean z) {
        this(str, z, null, null, DXNativeLogicEngine.class.getClassLoader(), "baseMain", "1", "null", "null", "default", "default");
    }

    public DXNativeLogicLoader(String str, boolean z, String str2, String str3, ClassLoader classLoader, String str4, String str5, String str6, String str7, String str8, String str9) {
        super(str, Build.VERSION.SDK_INT <= 26 ? str : null, str3, classLoader);
        this.needFind = false;
        this.dexPath = str;
        this.reversedLoad = z;
        this.parentLoaderName = str4;
        this.parentLoaderVersion = str5;
        this.childName = str6;
        this.childVersion = str7;
        this.name = str8;
        this.version = str9;
        if (DXABGlobalManager.isOpenReleaseLog()) {
            DXLog.releaseLog("shandian", " load  " + str + " thread " + Thread.currentThread().getName() + "  this " + hashCode());
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        Class<?> clsFindDependenciesClass = findDependenciesClass(str);
        return clsFindDependenciesClass == null ? super.findClass(str) : clsFindDependenciesClass;
    }

    private Class findDependenciesClass(String str) {
        Class<?> clsFindClass;
        List<DXNativeLogicLoader> list = this.dependenciesLoaderList;
        if (list != null && list.size() != 0) {
            Iterator<DXNativeLogicLoader> it = this.dependenciesLoaderList.iterator();
            while (it.hasNext()) {
                try {
                    clsFindClass = it.next().findClass(str);
                } catch (ClassNotFoundException e) {
                    DXExceptionUtil.printStack(e);
                }
                if (clsFindClass != null) {
                    return clsFindClass;
                }
            }
        }
        return null;
    }

    private Class loadDependenciesClass(String str) {
        Class<?> clsLoadClass;
        List<DXNativeLogicLoader> list = this.dependenciesLoaderList;
        if (list != null && list.size() != 0) {
            Iterator<DXNativeLogicLoader> it = this.dependenciesLoaderList.iterator();
            while (it.hasNext()) {
                try {
                    clsLoadClass = it.next().loadClass(str);
                } catch (ClassNotFoundException e) {
                    DXExceptionUtil.printStack(e);
                }
                if (clsLoadClass != null) {
                    return clsLoadClass;
                }
            }
        }
        return null;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str) throws ClassNotFoundException {
        Class<?> clsLoadDependenciesClass = loadDependenciesClass(str);
        return clsLoadDependenciesClass == null ? super.loadClass(str) : clsLoadDependenciesClass;
    }

    public void setDependenciesLoaderList(List<DXNativeLogicLoader> list) {
        this.dependenciesLoaderList = list;
    }

    public String getParentLoaderName() {
        return this.parentLoaderName;
    }

    public String getParentLoaderVersion() {
        return this.parentLoaderVersion;
    }

    public void setNeedFind(boolean z) {
        this.needFind = z;
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }

    public String getChildName() {
        return this.childName;
    }

    public String getChildVersion() {
        return this.childVersion;
    }
}
