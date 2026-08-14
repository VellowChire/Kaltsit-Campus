package com.taobao.phenix.manager;

import android.content.Context;
import com.taobao.phenix.cache.memory.LimitedConcurrentHashMap;
import com.taobao.phenix.intf.Phenix;
import com.taobao.tcommon.log.FLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class HomeUrlCacheManager implements Serializable {
    private static final String FILE_NAME = "phenix_home_url_cache";
    private static volatile boolean sInited = false;
    private static final long serialVersionUID = 1325468790;
    private LimitedConcurrentHashMap<String, String> data;
    private AtomicBoolean needSave;

    private HomeUrlCacheManager() {
        this.data = new LimitedConcurrentHashMap<>(100);
        this.needSave = new AtomicBoolean(false);
    }

    public static class SingletonHolder {
        public static final HomeUrlCacheManager INSTANCE = new HomeUrlCacheManager();
    }

    public static HomeUrlCacheManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void init(Context context) {
        if (sInited) {
            return;
        }
        try {
            loadFromDisk(context);
            sInited = true;
        } catch (Throwable unused) {
        }
    }

    public synchronized void saveToDisk() {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(Phenix.instance().applicationContext().getFilesDir(), FILE_NAME);
                file.setReadable(true);
                file.setWritable(true);
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    objectOutputStream = new ObjectOutputStream(fileOutputStream2);
                    try {
                        objectOutputStream.writeObject(this.data);
                        this.needSave.set(false);
                        FLog.m78598e(6, "HomeUrlCacheManager", "saveToDisk success " + this.data.size());
                        try {
                            objectOutputStream.close();
                        } catch (Throwable unused) {
                        }
                        fileOutputStream2.close();
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        try {
                            FLog.m78598e(6, "HomeUrlCacheManager", "saveToDisk error" + th.getMessage());
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                } catch (Throwable unused2) {
                                }
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th3) {
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable unused4) {
                                }
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    objectOutputStream = null;
                    fileOutputStream = fileOutputStream2;
                    th = th4;
                }
            } catch (Throwable unused5) {
            }
        } catch (Throwable th5) {
            th = th5;
            objectOutputStream = null;
        }
    }

    private synchronized void loadFromDisk(Context context) {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream = null;
        try {
            try {
                File file = new File(context.getFilesDir(), FILE_NAME);
                if (!file.exists()) {
                    file.createNewFile();
                }
                file.setReadable(true);
                file.setWritable(true);
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    objectInputStream = new ObjectInputStream(fileInputStream2);
                    try {
                        this.data = (LimitedConcurrentHashMap) objectInputStream.readObject();
                        FLog.m78598e(6, "HomeUrlCacheManager", "loadFromDisk size:" + this.data.size());
                        try {
                            objectInputStream.close();
                        } catch (Throwable unused) {
                        }
                        fileInputStream2.close();
                    } catch (Throwable th) {
                        fileInputStream = fileInputStream2;
                        th = th;
                        try {
                            FLog.m78598e(6, "HomeUrlCacheManager", "loadFromDisk error" + th.getMessage());
                            if (objectInputStream != null) {
                                try {
                                    objectInputStream.close();
                                } catch (Throwable unused2) {
                                }
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                        } catch (Throwable th2) {
                            if (objectInputStream != null) {
                                try {
                                    objectInputStream.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable unused4) {
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    fileInputStream = fileInputStream2;
                    th = th3;
                    objectInputStream = null;
                }
            } catch (Throwable unused5) {
            }
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
        }
    }

    public void put(String str, String str2) {
        this.data.put(str, str2);
        if (this.needSave.get()) {
            return;
        }
        FLog.m78598e(6, "HomeUrlCacheManager", "saveToDisk start: " + this.data.size());
        this.needSave.set(true);
        CustomCacheThreadFactory.schedule(new Runnable() { // from class: com.taobao.phenix.manager.HomeUrlCacheManager.1
            @Override // java.lang.Runnable
            public void run() {
                HomeUrlCacheManager.this.saveToDisk();
            }
        }, 3L, TimeUnit.SECONDS);
    }

    public String get(String str) {
        return this.data.get(str);
    }
}
