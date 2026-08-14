package com.bykv.p828vk.component.ttvideo;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.bykv.p828vk.component.ttvideo.log.VideoEventEngineUploader;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderListener;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLStartCompleteListener;
import com.bykv.p828vk.component.ttvideo.utils.Error;
import com.bykv.p828vk.component.ttvideo.utils.TTVideoEngineLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
public class DataLoaderHelper implements AVMDLDataLoaderListener, AVMDLStartCompleteListener {
    public static final int DATALOADER_KEY_ENABLE_ALOG = 512;
    public static final int DATALOADER_KEY_INT_MAXCACHESIZE = 1;
    public static final int DATALOADER_KEY_INT_OPENTIMEOUT = 3;
    public static final int DATALOADER_KEY_INT_PARALLEL_NUM = 11;
    public static final int DATALOADER_KEY_INT_RWTIMEOUT = 2;
    public static final int DATALOADER_KEY_INT_TRYCOUNT = 4;
    public static final int DATALOADER_KEY_SET_MDL_PROTOCOL_ENABLE = 1005;
    public static final int DATALOADER_KEY_STRING_CACHEDIR = 0;
    public static final int IsClose = 1;
    public static final int IsPlayTask = 1;
    public static final int IsPreloadTask = 2;
    public static final int IsStart = 0;
    public static final int IsUnknown = 0;
    public static final String MDL_PREFIX = "mdl://";

    /* JADX INFO: renamed from: p */
    private static final DataLoaderHelper f51706p = new DataLoaderHelper();

    /* JADX INFO: renamed from: q */
    private static int f51707q = 0;

    /* JADX INFO: renamed from: r */
    private static int f51708r = 0;

    /* JADX INFO: renamed from: s */
    private static int f51709s = 0;

    /* JADX INFO: renamed from: b */
    private final C11326d f51711b;

    /* JADX INFO: renamed from: c */
    private final C11326d f51712c;

    /* JADX INFO: renamed from: d */
    private final C11326d f51713d;

    /* JADX INFO: renamed from: e */
    private final C11326d f51714e;

    /* JADX INFO: renamed from: i */
    private AVMDLDataLoader f51718i;

    /* JADX INFO: renamed from: k */
    private VideoEventEngineUploader f51720k;

    /* JADX INFO: renamed from: m */
    private boolean f51722m;

    /* JADX INFO: renamed from: f */
    private final ConcurrentHashMap<String, C11325c> f51715f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g */
    private final HashMap<String, ArrayList<TTVideoEngine>> f51716g = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private final ReentrantLock f51717h = new ReentrantLock();

    /* JADX INFO: renamed from: l */
    private boolean f51721l = true;

    /* JADX INFO: renamed from: n */
    private int f51723n = 0;

    /* JADX INFO: renamed from: o */
    private final ReentrantLock f51724o = new ReentrantLock();

    /* JADX INFO: renamed from: a */
    private volatile int f51710a = 1;

    /* JADX INFO: renamed from: j */
    private AVMDLDataLoaderConfigure f51719j = AVMDLDataLoaderConfigure.getDefaultonfigure();

    public class DataLoaderCacheInfo {
        public long mMediaSize = 0;
        public long mCacheSizeFromZero = 0;
        public String mLocalFilePath = null;

        public DataLoaderCacheInfo(DataLoaderHelper dataLoaderHelper) {
        }
    }

    public static class DataLoaderTaskProgressInfo {
        public String mKey = null;
        public String mVideoId = null;
        public String mLocalFilePath = null;
        public long mMediaSize = 0;
        public long mCacheSizeFromZero = 0;
        public int mTaskType = 0;
    }

    /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.DataLoaderHelper$b */
    public class C11324b {

        /* JADX INFO: renamed from: a */
        public String f51725a = null;

        /* JADX INFO: renamed from: b */
        public long f51726b = 0;

        /* JADX INFO: renamed from: c */
        public PreloaderURLItem f51727c = null;

        /* JADX INFO: renamed from: d */
        public boolean f51728d = false;

        /* JADX INFO: renamed from: e */
        public List<a> f51729e = new CopyOnWriteArrayList();

        /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.DataLoaderHelper$b$a */
        public class a {

            /* JADX INFO: renamed from: a */
            public String f51730a = null;

            /* JADX INFO: renamed from: b */
            public String f51731b = null;

            /* JADX INFO: renamed from: c */
            public String[] f51732c = null;

            /* JADX INFO: renamed from: d */
            public String f51733d = null;

            /* JADX INFO: renamed from: e */
            public long f51734e = 0;

            /* JADX INFO: renamed from: f */
            public long f51735f = 0;

            /* JADX INFO: renamed from: g */
            public long f51736g = 0;

            /* JADX INFO: renamed from: h */
            public long f51737h = 0;

            /* JADX INFO: renamed from: i */
            public long f51738i = 0;

            public a(C11324b c11324b) {
            }
        }

        public C11324b(DataLoaderHelper dataLoaderHelper) {
        }

        /* JADX INFO: renamed from: a */
        public a m55178a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            a aVarM55182b = m55182b(str);
            if (aVarM55182b != null) {
                return aVarM55182b;
            }
            a aVar = new a(this);
            aVar.f51730a = str;
            this.f51729e.add(aVar);
            return aVar;
        }

        /* JADX INFO: renamed from: a */
        public IPreLoaderItemCallBackListener m55179a() {
            PreloaderURLItem preloaderURLItem = this.f51727c;
            if (preloaderURLItem == null || preloaderURLItem.getCallBackListener() == null) {
                return null;
            }
            return this.f51727c.getCallBackListener();
        }

        /* JADX INFO: renamed from: a */
        public void m55180a(int i) {
            if (m55179a() != null) {
                DataLoaderHelper.m55174c();
                int unused = DataLoaderHelper.f51709s;
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
                preLoaderItemCallBackInfo.preloadError = new Error(Error.DataLoaderPreload, i);
                m55179a().preloadItemInfo(preLoaderItemCallBackInfo);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m55181a(String str, long j) {
            if (this.f51729e.size() == 0) {
                a aVar = new a(this);
                aVar.f51730a = str;
                aVar.f51736g = j;
                this.f51729e.add(aVar);
            } else {
                TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] DataLoaderTaskItem setup fail");
            }
            this.f51726b = j;
        }

        /* JADX INFO: renamed from: b */
        public a m55182b(String str) {
            if (this.f51729e.size() > 0) {
                for (int i = 0; i < this.f51729e.size(); i++) {
                    a aVar = this.f51729e.get(i);
                    if (aVar.f51730a.equals(str)) {
                        return aVar;
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.DataLoaderHelper$c */
    public class C11325c {

        /* JADX INFO: renamed from: a */
        public String f51739a;

        /* JADX INFO: renamed from: b */
        public int f51740b = 0;

        /* JADX INFO: renamed from: c */
        public List<a> f51741c = null;

        /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.DataLoaderHelper$c$a */
        public class a {

            /* JADX INFO: renamed from: e */
            public String f51746e;

            /* JADX INFO: renamed from: a */
            public String f51742a = null;

            /* JADX INFO: renamed from: b */
            public long f51743b = 0;

            /* JADX INFO: renamed from: c */
            public long f51744c = 0;

            /* JADX INFO: renamed from: d */
            public List<C26076a> f51745d = null;

            /* JADX INFO: renamed from: f */
            public Error f51747f = null;

            /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.DataLoaderHelper$c$a$a, reason: collision with other inner class name */
            public class C26076a {

                /* JADX INFO: renamed from: a */
                public long f51748a = 0;

                /* JADX INFO: renamed from: b */
                public long f51749b = 0;

                public C26076a(a aVar) {
                }
            }

            public a(C11325c c11325c) {
            }

            /* JADX INFO: renamed from: a */
            public void m55189a(long j) {
                if (this.f51745d == null) {
                    this.f51745d = new ArrayList();
                }
                if (this.f51745d.size() == 0) {
                    this.f51745d.add(new C26076a(this));
                }
                this.f51745d.get(0).f51748a = 0L;
                this.f51745d.get(0).f51749b = j;
            }

            /* JADX INFO: renamed from: a */
            public boolean m55190a() {
                long j = this.f51744c;
                long jMin = j > 0 ? Math.min(j, this.f51743b) : this.f51743b;
                List<C26076a> list = this.f51745d;
                C26076a c26076a = list != null ? list.get(list.size() - 1) : null;
                if (this.f51747f == null) {
                    return c26076a != null && this.f51743b > 0 && c26076a.f51748a + c26076a.f51749b >= jMin;
                }
                return true;
            }

            /* JADX INFO: renamed from: b */
            public long m55191b() {
                List<C26076a> list = this.f51745d;
                if (list == null || list.size() <= 0) {
                    return 0L;
                }
                return this.f51745d.get(r0.size() - 1).f51749b;
            }
        }

        public C11325c(DataLoaderHelper dataLoaderHelper) {
        }

        /* JADX INFO: renamed from: a */
        private a m55183a(String str) {
            List<a> list;
            if (!TextUtils.isEmpty(str) && (list = this.f51741c) != null) {
                for (a aVar : list) {
                    if (aVar.f51742a.equals(str)) {
                        return aVar;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public long m55184a() {
            long jM55191b = 0;
            if (this.f51741c != null) {
                for (int i = 0; i < this.f51741c.size(); i++) {
                    jM55191b += this.f51741c.get(i).m55191b();
                }
            }
            return jM55191b;
        }

        /* JADX INFO: renamed from: a */
        public void m55185a(C11324b c11324b) {
            boolean z;
            if (this.f51741c == null) {
                this.f51741c = new ArrayList();
            }
            for (C11324b.a aVar : c11324b.f51729e) {
                a aVarM55183a = m55183a(aVar.f51730a);
                if (aVarM55183a == null) {
                    aVarM55183a = new a(this);
                    z = false;
                } else {
                    z = true;
                }
                aVarM55183a.f51742a = aVar.f51730a;
                aVarM55183a.f51743b = aVar.f51737h;
                aVarM55183a.m55189a(aVar.f51738i);
                aVarM55183a.f51744c = aVar.f51736g;
                aVarM55183a.f51746e = aVar.f51733d;
                if (!z) {
                    this.f51741c.add(aVarM55183a);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m55186a(String str, Error error) {
            a aVarM55183a = m55183a(str);
            if (aVarM55183a != null) {
                aVarM55183a.f51747f = error;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m55187b() {
            int i;
            boolean z = true;
            if (this.f51741c != null) {
                i = 0;
                for (int i2 = 0; i2 < this.f51741c.size(); i2++) {
                    a aVar = this.f51741c.get(i2);
                    if (aVar == null || aVar.m55190a()) {
                        i++;
                    } else {
                        z = false;
                    }
                }
            } else {
                i = 0;
            }
            return z || (i >= 2 && this.f51740b == 1);
        }

        /* JADX INFO: renamed from: c */
        public boolean m55188c() {
            if (this.f51740b != 2) {
                return false;
            }
            if (this.f51741c != null) {
                for (int i = 0; i < this.f51741c.size(); i++) {
                    a aVar = this.f51741c.get(i);
                    if (aVar != null && !aVar.m55190a()) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.DataLoaderHelper$d */
    public class C11326d {

        /* JADX INFO: renamed from: a */
        private final ReentrantLock f51750a;

        /* JADX INFO: renamed from: b */
        private final ArrayList<C11324b> f51751b;

        /* JADX INFO: renamed from: c */
        private long f51752c;

        private C11326d(DataLoaderHelper dataLoaderHelper) {
            this.f51750a = new ReentrantLock();
            this.f51751b = new ArrayList<>();
            this.f51752c = 0L;
        }

        /* JADX INFO: renamed from: e */
        private Boolean m55192e() {
            if (this.f51752c >= 1) {
                return Boolean.valueOf(((long) this.f51751b.size()) >= this.f51752c);
            }
            return Boolean.FALSE;
        }

        /* JADX INFO: renamed from: a */
        public C11324b m55193a() {
            this.f51750a.lock();
            if (this.f51751b.size() == 0) {
                this.f51750a.unlock();
                return null;
            }
            C11324b c11324b = this.f51751b.get(r0.size() - 1);
            this.f51750a.unlock();
            return c11324b;
        }

        /* JADX INFO: renamed from: a */
        public void m55194a(long j) {
            this.f51752c = j;
        }

        /* JADX INFO: renamed from: a */
        public boolean m55195a(C11324b c11324b) {
            Boolean bool;
            if (c11324b == null || c11324b.f51729e.size() == 0) {
                return false;
            }
            this.f51750a.lock();
            if (m55192e().booleanValue()) {
                bool = Boolean.FALSE;
            } else {
                this.f51751b.add(c11324b);
                bool = Boolean.TRUE;
            }
            this.f51750a.unlock();
            return bool.booleanValue();
        }

        /* JADX INFO: renamed from: a */
        public boolean m55196a(String str) {
            int i = 0;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Boolean bool = Boolean.FALSE;
            this.f51750a.lock();
            while (true) {
                if (i >= this.f51751b.size()) {
                    break;
                }
                if (this.f51751b.get(i).m55182b(str) != null) {
                    bool = Boolean.TRUE;
                    break;
                }
                i++;
            }
            this.f51750a.unlock();
            return bool.booleanValue();
        }

        /* JADX INFO: renamed from: b */
        public long m55197b() {
            this.f51750a.lock();
            long size = this.f51751b.size();
            this.f51750a.unlock();
            return size;
        }

        /* JADX INFO: renamed from: b */
        public C11324b m55198b(C11324b c11324b) {
            C11324b c11324bM55201c;
            if (TextUtils.isEmpty(c11324b.f51725a)) {
                c11324bM55201c = null;
            } else {
                c11324bM55201c = m55202d(c11324b.f51725a);
                if (c11324bM55201c != null) {
                    return c11324bM55201c;
                }
            }
            Iterator<C11324b.a> it = c11324b.f51729e.iterator();
            while (it.hasNext() && (c11324bM55201c = m55201c(it.next().f51730a)) == null) {
            }
            return c11324bM55201c;
        }

        /* JADX INFO: renamed from: b */
        public C11324b m55199b(String str) {
            C11324b c11324b = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            this.f51750a.lock();
            int i = 0;
            while (true) {
                if (i >= this.f51751b.size()) {
                    break;
                }
                C11324b c11324b2 = this.f51751b.get(i);
                if (c11324b2.m55182b(str) != null) {
                    c11324b = c11324b2;
                    break;
                }
                i++;
            }
            this.f51750a.unlock();
            return c11324b;
        }

        /* JADX INFO: renamed from: c */
        public C11324b m55200c() {
            this.f51750a.lock();
            if (this.f51751b.size() == 0) {
                this.f51750a.unlock();
                return null;
            }
            C11324b c11324b = this.f51751b.get(r0.size() - 1);
            this.f51751b.remove(c11324b);
            this.f51750a.unlock();
            return c11324b;
        }

        /* JADX INFO: renamed from: c */
        public C11324b m55201c(String str) {
            C11324b c11324b = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            this.f51750a.lock();
            int i = 0;
            while (true) {
                if (i >= this.f51751b.size()) {
                    break;
                }
                C11324b c11324b2 = this.f51751b.get(i);
                if (c11324b2.m55182b(str) != null) {
                    c11324b = c11324b2;
                    break;
                }
                i++;
            }
            if (c11324b != null) {
                this.f51751b.remove(c11324b);
            }
            this.f51750a.unlock();
            return c11324b;
        }

        /* JADX INFO: renamed from: d */
        public C11324b m55202d(String str) {
            C11324b c11324b = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            this.f51750a.lock();
            int i = 0;
            while (true) {
                if (i >= this.f51751b.size()) {
                    break;
                }
                C11324b c11324b2 = this.f51751b.get(i);
                if (!TextUtils.isEmpty(c11324b2.f51725a) && c11324b2.f51725a.equals(str)) {
                    c11324b = c11324b2;
                    break;
                }
                i++;
            }
            if (c11324b != null) {
                this.f51751b.remove(c11324b);
            }
            this.f51750a.unlock();
            return c11324b;
        }

        /* JADX INFO: renamed from: d */
        public ArrayList<C11324b> m55203d() {
            try {
                this.f51750a.lock();
                return new ArrayList<>(this.f51751b);
            } finally {
                this.f51750a.unlock();
            }
        }
    }

    private DataLoaderHelper() {
        this.f51711b = new C11326d();
        this.f51712c = new C11326d();
        this.f51713d = new C11326d();
        this.f51714e = new C11326d();
    }

    /* JADX INFO: renamed from: a */
    private String m55162a(String str, String str2, long j, long j2, String[] strArr, String str3) {
        String strEncode;
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        if (j2 <= 0) {
            j2 = 0;
        }
        for (String str4 : strArr2) {
            if (!m55176c(str4)) {
                return null;
            }
        }
        String[] strArrM55170a = m55170a(strArr2);
        String strEncodeUrl = encodeUrl(str);
        if (TextUtils.isEmpty(strEncodeUrl)) {
            return null;
        }
        TTVideoEngineLog.m55290i("DataLoaderHelper", "preloadProxyQuery: key = " + str + ", rawKey = " + str2);
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        String strEncodeUrl2 = encodeUrl(str);
        if (TextUtils.isEmpty(strEncodeUrl2)) {
            strEncodeUrl2 = "videoId";
        }
        StringBuffer stringBuffer = new StringBuffer("?rk=");
        stringBuffer.append(strEncodeUrl2);
        stringBuffer.append("&k=");
        stringBuffer.append(strEncodeUrl);
        if (j2 > 0) {
            stringBuffer.append("&s=");
            stringBuffer.append(j + j2);
        }
        if (!TextUtils.isEmpty(str3)) {
            try {
                strEncode = URLEncoder.encode(str3, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                C8826qa.m41139vf(e);
                strEncode = null;
            }
            if (!TextUtils.isEmpty(strEncode)) {
                stringBuffer.append("&p=");
                stringBuffer.append(strEncode);
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i = 0; i < strArrM55170a.length; i++) {
            String strEncodeUrlByQuery = encodeUrlByQuery(strArrM55170a[i]);
            StringBuffer stringBuffer3 = new StringBuffer();
            if (!TextUtils.isEmpty(strEncodeUrlByQuery)) {
                stringBuffer3.append("&u");
                stringBuffer3.append(i);
                stringBuffer3.append("=");
                stringBuffer3.append(strEncodeUrlByQuery);
            }
            if (stringBuffer.length() + stringBuffer2.length() + stringBuffer3.length() + 32 > 3096) {
                break;
            }
            stringBuffer2.append(stringBuffer3);
        }
        if (stringBuffer2.length() <= 0) {
            return null;
        }
        stringBuffer.append(stringBuffer2);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<TTVideoEngine> m55163a(String str) {
        ArrayList<TTVideoEngine> arrayList = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            this.f51717h.lock();
            ArrayList<TTVideoEngine> arrayList2 = this.f51716g.get(str);
            if (arrayList2 != null) {
                arrayList = new ArrayList<>(arrayList2);
                TTVideoEngineLog.m55290i("DataLoaderHelper", "get engine ref,rawKey = " + str + " engine ref count: " + arrayList.size());
            }
            return arrayList;
        } finally {
            this.f51717h.unlock();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55164a() {
        if (this.f51718i == null) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] need load mdl first.");
            return;
        }
        C11324b c11324bM55193a = this.f51711b.m55193a();
        if (c11324bM55193a != null && this.f51712c.m55195a(c11324bM55193a)) {
            this.f51711b.m55200c();
            if (c11324bM55193a.f51727c != null) {
                m55173b(c11324bM55193a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55165a(C11324b c11324b) {
        ArrayList<C11324b> arrayListM55203d = this.f51714e.m55203d();
        for (int i = 0; i < arrayListM55203d.size(); i++) {
            C11324b c11324b2 = arrayListM55203d.get(i);
            if (!TextUtils.isEmpty(c11324b2.f51725a) && !TextUtils.isEmpty(c11324b.f51725a) && c11324b2.f51725a.equals(c11324b.f51725a)) {
                return;
            }
        }
        ArrayList<TTVideoEngine> arrayListM55163a = m55163a(c11324b.f51725a);
        if (arrayListM55163a == null || arrayListM55163a.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < arrayListM55163a.size(); i2++) {
            arrayListM55163a.get(i2).m55234a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55166a(C11324b c11324b, C11324b.a aVar) {
        if (c11324b == null) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] start mdl preload task fail. item is null");
            return;
        }
        if (aVar == null) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] start mdl preload task fail. track is null");
            notifyPreloadError(c11324b.f51727c, -100004);
            return;
        }
        TTVideoEngineLog.m55290i("DataLoaderHelper", "[preload] start mdl preload task.  key = " + aVar.f51730a);
        String str = aVar.f51730a;
        String[] strArr = aVar.f51732c;
        if (strArr != null) {
            String strM55162a = m55162a(str, c11324b.f51725a, aVar.f51735f, 0L, strArr, aVar.f51733d);
            aVar.f51731b = strM55162a;
            if (!TextUtils.isEmpty(strM55162a)) {
                this.f51713d.m55195a(c11324b);
                if (aVar.f51735f > 0) {
                    long j = aVar.f51734e;
                    if (j > 0) {
                        this.f51718i.preloadResource(aVar.f51731b, (int) j);
                    }
                    this.f51718i.preloadResource(aVar.f51731b, (int) aVar.f51735f, (int) aVar.f51736g);
                } else {
                    this.f51718i.preloadResource(aVar.f51731b, (int) aVar.f51736g);
                }
                TTVideoEngineLog.m55290i("DataLoaderHelper", String.format("[preload] exect preload task ,key is %s; videoId = %s", aVar.f51730a, c11324b.f51725a));
                return;
            }
        }
        c11324b.m55180a(-100001);
    }

    /* JADX INFO: renamed from: a */
    private void m55167a(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo, boolean z, boolean z2) {
        C11324b c11324bM55199b;
        C11326d c11326d;
        if (aVMDLDataLoaderNotifyInfo == null || TextUtils.isEmpty(aVMDLDataLoaderNotifyInfo.logInfo)) {
            return;
        }
        String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit.length < 4) {
            return;
        }
        boolean z3 = false;
        try {
            long jLongValue = Long.valueOf(strArrSplit[0]).longValue();
            long jLongValue2 = Long.valueOf(strArrSplit[1]).longValue();
            if (jLongValue2 <= 0 && !z2) {
                TTVideoEngineLog.m55290i("DataLoaderHelper", "[preload] mediaSize <= 0 return " + aVMDLDataLoaderNotifyInfo.logInfo);
                return;
            }
            String str = strArrSplit[2];
            String str2 = strArrSplit[3];
            if (z || z2) {
                c11324bM55199b = this.f51713d.m55199b(str);
                if (c11324bM55199b == null) {
                    TTVideoEngineLog.m55290i("DataLoaderHelper", "[preload] preload temItem == null return " + aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                c11326d = this.f51713d;
                z3 = true;
            } else {
                c11324bM55199b = this.f51714e.m55199b(str);
                if (c11324bM55199b == null) {
                    TTVideoEngineLog.m55290i("DataLoaderHelper", "[preload] play temItem == null return " + aVMDLDataLoaderNotifyInfo.logInfo);
                    return;
                }
                c11326d = this.f51714e;
            }
            C11324b.a aVarM55182b = c11324bM55199b.m55182b(str);
            if (aVarM55182b != null) {
                aVarM55182b.f51737h = jLongValue2;
                aVarM55182b.f51738i = jLongValue;
                aVarM55182b.f51733d = str2;
            }
            String str3 = TextUtils.isEmpty(c11324bM55199b.f51725a) ? str : c11324bM55199b.f51725a;
            C11325c loadProgressByRawKey = getLoadProgressByRawKey(str3);
            if (loadProgressByRawKey == null) {
                loadProgressByRawKey = new C11325c(this);
            }
            loadProgressByRawKey.f51739a = c11324bM55199b.f51725a;
            loadProgressByRawKey.f51740b = z ? 2 : 1;
            loadProgressByRawKey.m55185a(c11324bM55199b);
            putByRawKey(str3, loadProgressByRawKey);
            if (loadProgressByRawKey.m55187b() || z2) {
                if (!z3) {
                    c11326d.m55201c(str);
                }
                removeLoadProgressByRawKey(str3);
                if (!z) {
                    m55165a(c11324bM55199b);
                }
                if (c11324bM55199b.m55179a() == null || !z2) {
                    return;
                }
                f51709s++;
                c11326d.m55201c(str);
                DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = new DataLoaderTaskProgressInfo();
                dataLoaderTaskProgressInfo.mCacheSizeFromZero = jLongValue;
                dataLoaderTaskProgressInfo.mMediaSize = jLongValue2;
                dataLoaderTaskProgressInfo.mKey = str;
                dataLoaderTaskProgressInfo.mLocalFilePath = str2;
                dataLoaderTaskProgressInfo.mVideoId = c11324bM55199b.f51725a;
                dataLoaderTaskProgressInfo.mTaskType = loadProgressByRawKey.f51740b;
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(2);
                preLoaderItemCallBackInfo.preloadDataInfo = dataLoaderTaskProgressInfo;
                preLoaderItemCallBackInfo.loadProgress = loadProgressByRawKey;
                c11324bM55199b.m55179a().preloadItemInfo(preLoaderItemCallBackInfo);
                TTVideoEngineLog.m55290i("DataLoaderHelper", "[preload] notify end cache size = " + loadProgressByRawKey.m55184a());
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m55168a(String str, String str2, long j, PreloaderURLItem preloaderURLItem) {
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] key invalid.");
            notifyPreloadError(preloaderURLItem, -100001);
            return;
        }
        if (this.f51718i == null || this.f51710a != 0) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] need load mdl first.");
            notifyPreloadError(preloaderURLItem, -100002);
        } else {
            if (this.f51712c.m55196a(str) || this.f51711b.m55196a(str)) {
                notifyPreloadError(preloaderURLItem, -100003);
                return;
            }
            C11324b c11324b = new C11324b(this);
            c11324b.m55181a(str, j);
            c11324b.f51725a = str2;
            c11324b.f51727c = preloaderURLItem;
            this.f51711b.m55195a(c11324b);
            m55164a();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m55169a(C11326d c11326d) {
        boolean z = false;
        if (c11326d.m55197b() > 0) {
            while (true) {
                C11324b c11324bM55200c = c11326d.m55200c();
                if (c11324bM55200c == null) {
                    break;
                }
                m55175c(c11324bM55200c);
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    private String[] m55170a(String[] strArr) {
        if (strArr == null || strArr.length <= 1) {
            return strArr;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(strArr[0]);
        for (int i = 1; i < strArr.length; i++) {
            String str = strArr[i];
            Boolean bool = Boolean.TRUE;
            int size = arrayList.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (((String) arrayList.get(size)).equals(str)) {
                    bool = Boolean.FALSE;
                    break;
                }
                size--;
            }
            if (bool.booleanValue()) {
                arrayList.add(str);
            }
        }
        String[] strArr2 = new String[arrayList.size()];
        arrayList.toArray(strArr2);
        return strArr2;
    }

    /* JADX INFO: renamed from: b */
    private DataLoaderCacheInfo m55172b(String str) {
        DataLoaderCacheInfo dataLoaderCacheInfo = null;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit.length >= 4) {
            dataLoaderCacheInfo = new DataLoaderCacheInfo(this);
            dataLoaderCacheInfo.mLocalFilePath = strArrSplit[3];
            if (!TextUtils.isEmpty(strArrSplit[0])) {
                dataLoaderCacheInfo.mCacheSizeFromZero = Long.parseLong(strArrSplit[0]);
            }
            if (!TextUtils.isEmpty(strArrSplit[1])) {
                dataLoaderCacheInfo.mMediaSize = Long.parseLong(strArrSplit[1]);
            }
        }
        return dataLoaderCacheInfo;
    }

    /* JADX INFO: renamed from: b */
    private void m55173b(C11324b c11324b) {
        if (c11324b == null) {
            m55164a();
            return;
        }
        if (this.f51718i == null) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] need load mdl first.");
            return;
        }
        this.f51712c.m55198b(c11324b);
        long j = c11324b.f51726b;
        PreloaderURLItem preloaderURLItem = c11324b.f51727c;
        if (preloaderURLItem != null && preloaderURLItem.getUrls() != null && c11324b.f51727c.getUrls().length > 0) {
            C11324b.a aVar = c11324b.f51729e.get(0);
            aVar.f51732c = c11324b.f51727c.getUrls();
            aVar.f51736g = c11324b.f51726b;
            aVar.f51733d = c11324b.f51727c.getFilePath();
            m55166a(c11324b, aVar);
        }
        if (c11324b.m55179a() != null) {
            PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(6);
            preLoaderItemCallBackInfo.preloadType = 0;
            preLoaderItemCallBackInfo.videoPreloadSize = j;
            preLoaderItemCallBackInfo.audioPreloadSize = 0L;
            c11324b.m55179a().preloadItemInfo(preLoaderItemCallBackInfo);
            TTVideoEngineLog.m55290i("DataLoaderHelper", "[preload] notify info. type = 0");
        }
        m55164a();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m55174c() {
        int i = f51709s;
        f51709s = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: c */
    private void m55175c(C11324b c11324b) {
        if (c11324b == null || c11324b.f51728d) {
            return;
        }
        c11324b.f51728d = true;
        if (c11324b.m55179a() != null) {
            f51709s++;
            c11324b.m55179a().preloadItemInfo(new PreLoaderItemCallBackInfo(5));
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m55176c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return (lowerCase.startsWith("http://127.0.0.1") || lowerCase.startsWith("http://localhost") || lowerCase.startsWith(MDL_PREFIX) || lowerCase.startsWith("file://") || lowerCase.startsWith("/") || lowerCase.endsWith(".mpd") || lowerCase.contains(".mpd?")) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m55177d() {
        if (this.f51718i != null) {
            return true;
        }
        if (AVMDLDataLoader.init(false, false) != 0) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "library has not been loaded");
            return false;
        }
        try {
            AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
            this.f51718i = aVMDLDataLoader;
            aVMDLDataLoader.setConfigure(this.f51719j);
            this.f51718i.setListener(this);
            this.f51718i.setStartCompleteListener(this);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String encodeUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String encodeUrlByQuery(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            String strQueryComponentEncode = AVMDLDataLoader.queryComponentEncode(str);
            return TextUtils.isEmpty(strQueryComponentEncode) ? URLEncoder.encode(str, "UTF-8") : strQueryComponentEncode;
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static DataLoaderHelper getDataLoader() {
        return f51706p;
    }

    public void _addEngine(TTVideoEngine tTVideoEngine, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f51717h.lock();
            ArrayList<TTVideoEngine> arrayList = this.f51716g.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f51716g.put(str, arrayList);
            }
            if (!arrayList.contains(tTVideoEngine)) {
                arrayList.add(tTVideoEngine);
                TTVideoEngineLog.m55290i("DataLoaderHelper", "add engine ref,rawKey = " + str + " engine ref count: " + arrayList.size());
            }
            this.f51717h.unlock();
        } catch (Throwable th) {
            this.f51717h.unlock();
            throw th;
        }
    }

    public String _proxyUrl(String str, String str2, long j, String[] strArr, String str3) {
        if (this.f51710a != 0 || TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (String str4 : strArr2) {
            if (!m55176c(str4)) {
                return str4;
            }
        }
        if (this.f51718i == null) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "start mdl first");
            return null;
        }
        this.f51724o.lock();
        try {
            String localAddr = this.f51718i.getLocalAddr();
            if (TextUtils.isEmpty(localAddr)) {
                TTVideoEngineLog.m55289e("DataLoaderHelper", "local host error");
                return null;
            }
            String strM55162a = m55162a(str, str2, 0L, j, strArr2, str3);
            if (TextUtils.isEmpty(strM55162a)) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            int i = this.f51723n;
            this.f51723n = i + 1;
            StringBuffer stringBuffer2 = new StringBuffer();
            TTVideoEngineLog.m55290i("DataLoaderHelper", "proxy url, mInvalidMdlProcotol: " + this.f51721l);
            if (this.f51721l || !this.f51722m) {
                stringBuffer.append("http://");
                stringBuffer.append(localAddr);
                stringBuffer.append("/");
                stringBuffer.append(i);
            } else {
                stringBuffer.append("mdl://id");
                stringBuffer.append(i);
                stringBuffer.append("/");
            }
            stringBuffer.append(strM55162a);
            stringBuffer2.append(strM55162a);
            String auth = this.f51718i.getAuth(strM55162a);
            if (!TextUtils.isEmpty(auth)) {
                stringBuffer.append("&ah=");
                stringBuffer.append(auth);
                stringBuffer.append("&ah=");
                stringBuffer.append(auth);
            }
            String string = stringBuffer.toString();
            TTVideoEngineLog.m55290i("DataLoaderHelper", "_proxyUrl: ".concat(String.valueOf(string)));
            this.f51724o.unlock();
            C11324b c11324bM55202d = this.f51714e.m55202d(str2);
            if (c11324bM55202d == null) {
                c11324bM55202d = new C11324b(this);
            }
            C11324b.a aVarM55178a = c11324bM55202d.m55178a(str);
            if (aVarM55178a != null) {
                aVarM55178a.f51730a = str;
                c11324bM55202d.f51725a = str2;
                aVarM55178a.f51731b = string;
                aVarM55178a.f51732c = strArr2;
                aVarM55178a.f51733d = str3;
                this.f51714e.m55195a(c11324bM55202d);
            }
            return string;
        } finally {
            this.f51724o.unlock();
        }
    }

    public void _removeEngine(TTVideoEngine tTVideoEngine, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f51717h.lock();
            ArrayList<TTVideoEngine> arrayList = this.f51716g.get(str);
            if (arrayList != null) {
                arrayList.remove(tTVideoEngine);
                TTVideoEngineLog.m55290i("DataLoaderHelper", "remove engine ref,rawKey = " + str + " engine ref count: " + arrayList.size());
                if (arrayList.size() == 0) {
                    this.f51716g.remove(str);
                }
            }
        } finally {
            this.f51717h.unlock();
        }
    }

    public void _removePlayTask(String str) {
        this.f51714e.m55201c(str);
    }

    public void addTask(PreloaderURLItem preloaderURLItem) {
        f51707q++;
        if (preloaderURLItem == null) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] url item invalid");
            return;
        }
        this.f51724o.lock();
        try {
            m55168a(preloaderURLItem.getKey(), preloaderURLItem.getVideoId(), preloaderURLItem.getPreloadSize(), preloaderURLItem);
        } finally {
            this.f51724o.unlock();
        }
    }

    public void cancelAllTasks() {
        if (this.f51718i == null || this.f51710a != 0) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "need start mdl first");
            return;
        }
        this.f51724o.lock();
        try {
            cancelAllTasksInternal();
            this.f51724o.unlock();
        } catch (Throwable unused) {
            this.f51724o.unlock();
        }
    }

    public void cancelAllTasksInternal() {
        m55169a(this.f51712c);
        m55169a(this.f51711b);
        if (m55169a(this.f51713d)) {
            this.f51718i.cancelAll();
        }
    }

    public void cancelTask(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f51718i == null || this.f51710a != 0) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "need start mdl first");
            return;
        }
        this.f51724o.lock();
        try {
            C11324b c11324bM55201c = this.f51711b.m55201c(str);
            if (c11324bM55201c == null && (c11324bM55201c = this.f51712c.m55201c(str)) == null) {
                c11324bM55201c = this.f51713d.m55201c(str);
                if (c11324bM55201c != null) {
                    this.f51718i.cancel(str);
                    m55175c(c11324bM55201c);
                }
            } else {
                m55175c(c11324bM55201c);
            }
            TTVideoEngineLog.m55290i("DataLoaderHelper", "[preload] cancel preload task. key = ".concat(String.valueOf(str)));
            this.f51724o.unlock();
        } catch (Throwable unused) {
            this.f51724o.unlock();
        }
    }

    public void clearAllCaches() {
        if (this.f51710a != 0) {
            return;
        }
        this.f51724o.lock();
        try {
            AVMDLDataLoader aVMDLDataLoader = this.f51718i;
            if (aVMDLDataLoader == null) {
                TTVideoEngineLog.m55289e("DataLoaderHelper", "mInnerDataLoader == null");
            } else {
                aVMDLDataLoader.clearAllCaches();
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public void close() {
        this.f51724o.lock();
        try {
            if (this.f51710a == 1) {
                TTVideoEngineLog.m55289e("DataLoaderHelper", "DataLoader not started, not need close");
            } else {
                this.f51718i.close();
                cancelAllTasksInternal();
                this.f51710a = 1;
            }
        } finally {
            this.f51724o.unlock();
        }
    }

    public DataLoaderCacheInfo getCacheInfoByFilePath(String str, String str2) {
        this.f51724o.lock();
        try {
            AVMDLDataLoader aVMDLDataLoader = this.f51718i;
            if (aVMDLDataLoader != null) {
                DataLoaderCacheInfo dataLoaderCacheInfoM55172b = m55172b(aVMDLDataLoader.getStringCacheInfo(str, str2));
                this.f51724o.unlock();
                return dataLoaderCacheInfoM55172b;
            }
        } catch (Throwable unused) {
        }
        this.f51724o.unlock();
        return null;
    }

    public long getCacheSize(String str) {
        long j = 0;
        if (this.f51710a != 0) {
            return 0L;
        }
        this.f51724o.lock();
        try {
            AVMDLDataLoader aVMDLDataLoader = this.f51718i;
            if (aVMDLDataLoader != null) {
                long cacheSize = aVMDLDataLoader.getCacheSize(str);
                if (cacheSize > 0) {
                    j = cacheSize;
                }
            }
        } finally {
            try {
            } finally {
            }
        }
        return j;
    }

    public long getCacheSizeByFilePath(String str, String str2) {
        this.f51724o.lock();
        long j = 0;
        try {
            DataLoaderCacheInfo cacheInfoByFilePath = getCacheInfoByFilePath(str, str2);
            if (cacheInfoByFilePath != null) {
                j = cacheInfoByFilePath.mCacheSizeFromZero;
            }
        } catch (Throwable unused) {
        }
        this.f51724o.unlock();
        return j;
    }

    @Override // com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderListener
    public String getCheckSumInfo(String str) {
        return null;
    }

    @Override // com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderListener
    public long getInt64Value(int i, long j) {
        return 0L;
    }

    public C11325c getLoadProgressByRawKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.f51715f.get(str);
        }
        TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] get, param is invalid key is null");
        return null;
    }

    @Override // com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderListener
    public String getStringValue(int i, long j, String str) {
        return null;
    }

    public void notifyPreloadError(PreloaderURLItem preloaderURLItem, int i) {
        IPreLoaderItemCallBackListener callBackListener = preloaderURLItem.getCallBackListener();
        if (callBackListener != null) {
            f51709s++;
            PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
            preLoaderItemCallBackInfo.preloadError = new Error(Error.DataLoaderPreload, i);
            callBackListener.preloadItemInfo(preLoaderItemCallBackInfo);
        }
    }

    @Override // com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoaderListener
    public void onNotify(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) {
        String str;
        C11324b c11324bM55199b;
        if (aVMDLDataLoaderNotifyInfo == null) {
            return;
        }
        int i = aVMDLDataLoaderNotifyInfo.what;
        if (i != 0 && i != 15) {
            if (i != 20) {
                if (i == 3 || i == 4) {
                    if (i == 4) {
                        f51708r++;
                    }
                    if (aVMDLDataLoaderNotifyInfo.logInfo != null) {
                        long j = aVMDLDataLoaderNotifyInfo.parameter;
                        if (j != 3) {
                            m55167a(aVMDLDataLoaderNotifyInfo, j == 2, i == 4);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == 7) {
                    f51708r++;
                    if (TextUtils.isEmpty(aVMDLDataLoaderNotifyInfo.logInfo)) {
                        return;
                    }
                    String[] strArrSplit = aVMDLDataLoaderNotifyInfo.logInfo.split(SymbolExpUtil.SYMBOL_COMMA);
                    if (strArrSplit.length < 4) {
                        return;
                    }
                    String str2 = strArrSplit[2];
                    C11324b c11324bM55199b2 = this.f51713d.m55199b(str2);
                    this.f51713d.m55201c(str2);
                    m55175c(c11324bM55199b2);
                    return;
                }
                if (i != 8) {
                    if (i != 10 && i != 11) {
                        return;
                    }
                }
            }
            if (i == 8) {
                f51708r++;
            }
            String str3 = aVMDLDataLoaderNotifyInfo.logInfo;
            if ((str3 == null || aVMDLDataLoaderNotifyInfo.parameter != 3) && str3 != null) {
                TTVideoEngineLog.m55290i("DataLoaderHelper", " task fail log = " + aVMDLDataLoaderNotifyInfo.logInfo + ", code = " + aVMDLDataLoaderNotifyInfo.code + ", task type = " + aVMDLDataLoaderNotifyInfo.parameter);
                String[] strArrSplit2 = aVMDLDataLoaderNotifyInfo.logInfo.split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit2.length > 0 && (c11324bM55199b = this.f51713d.m55199b((str = strArrSplit2[0]))) != null) {
                    C11326d c11326d = this.f51713d;
                    Error error = new Error(Error.DataLoaderPreload, (int) aVMDLDataLoaderNotifyInfo.code, aVMDLDataLoaderNotifyInfo.logInfo);
                    String str4 = TextUtils.isEmpty(c11324bM55199b.f51725a) ? str : c11324bM55199b.f51725a;
                    C11325c loadProgressByRawKey = getLoadProgressByRawKey(str4);
                    if (loadProgressByRawKey == null) {
                        loadProgressByRawKey = new C11325c(this);
                    }
                    loadProgressByRawKey.f51739a = c11324bM55199b.f51725a;
                    loadProgressByRawKey.f51740b = (int) aVMDLDataLoaderNotifyInfo.parameter;
                    loadProgressByRawKey.m55185a(c11324bM55199b);
                    loadProgressByRawKey.m55186a(str, error);
                    putByRawKey(str4, loadProgressByRawKey);
                    if (!loadProgressByRawKey.m55187b() && !loadProgressByRawKey.m55188c()) {
                        loadProgressByRawKey.m55187b();
                        loadProgressByRawKey.m55188c();
                        return;
                    }
                    c11326d.m55201c(str);
                    TTVideoEngineLog.m55290i("DataLoaderHelper", "pop all task item. videoId = " + c11324bM55199b.f51725a + " key = " + str);
                    removeLoadProgressByRawKey(str4);
                    if (c11324bM55199b.m55179a() == null || aVMDLDataLoaderNotifyInfo.parameter != 2) {
                        return;
                    }
                    PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
                    preLoaderItemCallBackInfo.preloadError = error;
                    preLoaderItemCallBackInfo.loadProgress = loadProgressByRawKey;
                    preLoaderItemCallBackInfo.preloadDataInfo = null;
                    f51709s++;
                    c11324bM55199b.m55179a().preloadItemInfo(preLoaderItemCallBackInfo);
                    return;
                }
                return;
            }
            return;
        }
        VideoEventEngineUploader videoEventEngineUploader = this.f51720k;
        if (videoEventEngineUploader != null) {
            videoEventEngineUploader.onEvent(aVMDLDataLoaderNotifyInfo.logType, aVMDLDataLoaderNotifyInfo.jsonLog);
        }
    }

    @Override // com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLStartCompleteListener
    public void onStartComplete() {
    }

    public void putByRawKey(String str, C11325c c11325c) {
        if (TextUtils.isEmpty(str) || c11325c == null) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] param is invalid");
        } else {
            this.f51715f.put(str, c11325c);
        }
    }

    public void removeCacheFile(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f51724o.lock();
        try {
            if (this.f51718i == null) {
                TTVideoEngineLog.m55289e("DataLoaderHelper", "mInnerDataLoader == null");
            } else {
                TTVideoEngineLog.m55290i("DataLoaderHelper", "remove mdl file. key ".concat(String.valueOf(str)));
                if (z) {
                    this.f51718i.forceRemoveFileCache(str);
                } else {
                    this.f51718i.removeFileCache(str);
                }
            }
        } catch (Throwable unused) {
        }
        this.f51724o.unlock();
    }

    public void removeLoadProgressByRawKey(String str) {
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.m55289e("DataLoaderHelper", "[preload] remove, param is invalid key is null");
        } else {
            this.f51715f.remove(str);
        }
    }

    public void setCacheInfoLists(String[] strArr, long[] jArr) {
        Arrays.toString(strArr);
        Arrays.toString(jArr);
        this.f51724o.lock();
        try {
            this.f51719j.setCacheInfoList(strArr, jArr);
        } finally {
            this.f51724o.unlock();
        }
    }

    public void setContext(Context context) {
        this.f51724o.lock();
        this.f51724o.unlock();
    }

    public synchronized void setEngineUploader(VideoEventEngineUploader videoEventEngineUploader) {
        this.f51720k = videoEventEngineUploader;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x006e -> B:42:0x0071). Please report as a decompilation issue!!! */
    public void setIntValue(int i, int i2) {
        this.f51724o.lock();
        try {
            try {
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
            if (i == 11) {
                this.f51719j.mPreloadParallelNum = i2;
                AVMDLDataLoader aVMDLDataLoader = this.f51718i;
                if (aVMDLDataLoader != null) {
                    aVMDLDataLoader.setIntValue(102, i2);
                }
            } else if (i != 512) {
                boolean z = true;
                if (i == 1005) {
                    if (i2 != 1) {
                        z = false;
                    }
                    this.f51722m = z;
                    TTVideoEngineLog.m55290i("DataLoaderHelper", "config DATALOADER_KEY_SET_MDL_PROTOCOL_ENABLE: " + this.f51722m);
                } else if (i == 1) {
                    this.f51719j.mMaxCacheSize = i2;
                } else if (i == 2) {
                    this.f51719j.mRWTimeOut = i2;
                } else {
                    if (i != 3) {
                        if (i == 4) {
                            this.f51719j.mTryCount = i2;
                        }
                        this.f51724o.unlock();
                    }
                    this.f51719j.mOpenTimeOut = i2;
                }
            } else {
                this.f51719j.mAlogEnable = i2;
                AVMDLDataLoader aVMDLDataLoader2 = this.f51718i;
                if (aVMDLDataLoader2 != null) {
                    aVMDLDataLoader2.setIntValue(AVMDLDataLoader.KeyIsAlogEnable, i2);
                }
            }
            this.f51724o.unlock();
        } catch (Throwable th) {
            this.f51724o.unlock();
            throw th;
        }
    }

    public void setStringValue(int i, String str) {
        this.f51724o.lock();
        if (i == 0) {
            try {
                this.f51719j.mCacheDir = str;
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f51724o.unlock();
                throw th;
            }
        }
        this.f51724o.unlock();
    }

    public void start() {
        this.f51724o.lock();
        try {
            if (this.f51710a == 0) {
                TTVideoEngineLog.m55289e("DataLoaderHelper", "DataLoader has started not need start");
            } else {
                if (!m55177d()) {
                    throw new Exception("init data loader fail");
                }
                this.f51712c.m55194a(4L);
                if (this.f51719j == null) {
                    this.f51719j = AVMDLDataLoaderConfigure.getDefaultonfigure();
                }
                if (this.f51720k != null) {
                    this.f51719j.mEnableReportTaskLog = 1;
                }
                this.f51718i.setConfigure(this.f51719j);
                if (this.f51718i.start() < 0) {
                    throw new Exception("start data loader fail");
                }
                if (this.f51718i.getLongValue(AVMDLDataLoader.KeyIsGetMdlProtocolHandle) == -1) {
                    this.f51721l = true;
                }
                this.f51710a = 0;
            }
        } finally {
            this.f51724o.unlock();
        }
    }
}
