package android.taobao.windvane.jsbridge.utils;

import android.content.Context;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.kwad.library.solder.lib.ext.PluginError;
import com.luck.picture.lib.config.FileSizeUnit;
import java.util.ArrayList;
import java.util.Collections;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: loaded from: classes.dex */
public class YearClass {
    public static volatile Integer mYearCategory;

    public static int get(Context context) {
        if (mYearCategory == null) {
            synchronized (YearClass.class) {
                try {
                    if (mYearCategory == null) {
                        mYearCategory = Integer.valueOf(categorizeByYear(context));
                    }
                } finally {
                }
            }
        }
        return mYearCategory.intValue();
    }

    public static void conditionallyAdd(ArrayList<Integer> arrayList, int i) {
        if (i != -1) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    public static int categorizeByYear(Context context) {
        ArrayList arrayList = new ArrayList();
        conditionallyAdd(arrayList, getNumCoresYear());
        conditionallyAdd(arrayList, getClockSpeedYear());
        conditionallyAdd(arrayList, getRamYear(context));
        if (arrayList.isEmpty()) {
            return -1;
        }
        Collections.sort(arrayList);
        if ((arrayList.size() & 1) == 1) {
            return ((Integer) arrayList.get(arrayList.size() / 2)).intValue();
        }
        int size = arrayList.size() / 2;
        int i = size - 1;
        return ((Integer) arrayList.get(i)).intValue() + ((((Integer) arrayList.get(size)).intValue() - ((Integer) arrayList.get(i)).intValue()) / 2);
    }

    public static int getNumCoresYear() {
        int numberOfCPUCores = DeviceInfo.getNumberOfCPUCores();
        if (numberOfCPUCores < 1) {
            return -1;
        }
        if (numberOfCPUCores == 1) {
            return 2008;
        }
        return numberOfCPUCores <= 3 ? GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE : GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP;
    }

    public static int getClockSpeedYear() {
        long cPUMaxFreqKHz = DeviceInfo.getCPUMaxFreqKHz();
        if (cPUMaxFreqKHz == -1) {
            return -1;
        }
        if (cPUMaxFreqKHz <= 528000) {
            return 2008;
        }
        if (cPUMaxFreqKHz <= 620000) {
            return PluginError.ERROR_UPD_FILE_NOT_FOUND;
        }
        if (cPUMaxFreqKHz <= 1020000) {
            return 2010;
        }
        if (cPUMaxFreqKHz <= 1220000) {
            return GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE;
        }
        if (cPUMaxFreqKHz <= 1520000) {
            return GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP;
        }
        if (cPUMaxFreqKHz <= 2020000) {
            return GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE;
        }
        return 2014;
    }

    public static int getRamYear(Context context) {
        long totalMemory = DeviceInfo.getTotalMemory(context);
        if (totalMemory <= 0) {
            return -1;
        }
        if (totalMemory <= 201326592) {
            return 2008;
        }
        if (totalMemory <= 304087040) {
            return PluginError.ERROR_UPD_FILE_NOT_FOUND;
        }
        if (totalMemory <= HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE) {
            return 2010;
        }
        if (totalMemory <= FileSizeUnit.f59738GB) {
            return GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE;
        }
        if (totalMemory <= 1610612736) {
            return GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP;
        }
        if (totalMemory <= 2147483648L) {
            return GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE;
        }
        return 2014;
    }
}
