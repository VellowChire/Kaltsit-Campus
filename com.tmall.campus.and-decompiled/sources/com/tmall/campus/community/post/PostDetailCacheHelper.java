package com.tmall.campus.community.post;

import android.util.Log;
import com.jakewharton.disklrucache.DiskLruCache;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.utils.AppInfo;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostDetailCacheHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010\u0007J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u0004R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/community/post/PostDetailCacheHelper;", "", "", "isDiskCacheOpen", "()Z", "", "init", "()V", "", "key", "value", "put", "(Ljava/lang/String;Ljava/lang/String;)V", "T", "obj", "(Ljava/lang/String;Ljava/lang/Object;)V", EngineStorageAbility.API_REMOVE, "(Ljava/lang/String;)V", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "getObject", "(Ljava/lang/String;)Ljava/lang/Object;", "hasCacheForKey", "(Ljava/lang/String;)Z", "Ljava/io/InputStream;", "getInputStream", "(Ljava/lang/String;)Ljava/io/InputStream;", "isCacheExists", "isCreated", "Z", "Lcom/jakewharton/disklrucache/DiskLruCache;", "diskLruCache", "Lcom/jakewharton/disklrucache/DiskLruCache;", "", "capacity", "J", "<init>", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPostDetailCacheHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostDetailCacheHelper.kt\ncom/tmall/campus/community/post/PostDetailCacheHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
public final class PostDetailCacheHelper {

    @NotNull
    public static final PostDetailCacheHelper INSTANCE = new PostDetailCacheHelper();
    public static final long capacity = ConfigUtils.readLongConfig("post_disk_lru_cache_capacity", 0);

    @Nullable
    public static DiskLruCache diskLruCache;
    public static boolean isCreated;

    public final boolean isDiskCacheOpen() {
        return ConfigUtils.readBoolConfig("post_disk_lru_cache_switch", true);
    }

    public final void init() {
        try {
            File cacheDir = AppInfo.getAppContext().getCacheDir();
            if (!cacheDir.exists()) {
                cacheDir.mkdir();
            }
            diskLruCache = DiskLruCache.open(cacheDir, 1, 1, capacity);
            if (isCacheExists()) {
                isCreated = true;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005a A[Catch: all -> 0x003f, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x003f, blocks: (B:19:0x0033, B:21:0x003b, B:36:0x005a), top: B:52:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void put(@NotNull String key, @NotNull String value) throws Throwable {
        OutputStream outputStreamNewOutputStream;
        BufferedWriter bufferedWriter;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (isCreated) {
            DiskLruCache.Editor editor = null;
            OutputStream outputStream = null;
            OutputStream outputStream2 = null;
            try {
                try {
                    DiskLruCache diskLruCache2 = diskLruCache;
                    if (diskLruCache2 != null) {
                        DiskLruCache.Editor editorEdit = diskLruCache2.edit(key);
                        if (editorEdit != null) {
                            try {
                                outputStreamNewOutputStream = editorEdit.newOutputStream(0);
                            } catch (Exception unused) {
                                outputStreamNewOutputStream = null;
                                bufferedWriter = null;
                                editor = editorEdit;
                                if (editor != null) {
                                }
                                if (outputStreamNewOutputStream != null) {
                                }
                                if (bufferedWriter == null) {
                                }
                                bufferedWriter.close();
                            }
                        } else {
                            outputStreamNewOutputStream = null;
                        }
                        try {
                            bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStreamNewOutputStream));
                            try {
                                try {
                                    bufferedWriter.write(value);
                                    bufferedWriter.flush();
                                    if (editorEdit != null) {
                                        editorEdit.commit();
                                    }
                                    outputStream = outputStreamNewOutputStream;
                                } catch (Exception unused2) {
                                    editor = editorEdit;
                                    if (editor != null) {
                                        editor.abort();
                                    }
                                    if (outputStreamNewOutputStream != null) {
                                        outputStreamNewOutputStream.close();
                                    }
                                    if (bufferedWriter == null) {
                                        return;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                outputStream2 = outputStreamNewOutputStream;
                                if (outputStream2 != null) {
                                }
                                if (bufferedWriter != null) {
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            bufferedWriter = null;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedWriter = null;
                            outputStream2 = outputStreamNewOutputStream;
                            if (outputStream2 != null) {
                            }
                            if (bufferedWriter != null) {
                            }
                            throw th;
                        }
                    } else {
                        bufferedWriter = null;
                    }
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (bufferedWriter == null) {
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedWriter = null;
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                    if (bufferedWriter != null) {
                        bufferedWriter.close();
                    }
                    throw th;
                }
            } catch (Exception unused4) {
                outputStreamNewOutputStream = null;
                bufferedWriter = null;
            }
            bufferedWriter.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x004f A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0034, blocks: (B:19:0x0028, B:21:0x0030, B:36:0x004f), top: B:49:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> void put(@NotNull String key, T obj) {
        ObjectOutputStream objectOutputStream;
        OutputStream outputStreamNewOutputStream;
        Intrinsics.checkNotNullParameter(key, "key");
        if (isCreated) {
            OutputStream outputStream = null;
            OutputStream outputStream2 = null;
            DiskLruCache.Editor editor = null;
            try {
                try {
                    DiskLruCache diskLruCache2 = diskLruCache;
                    if (diskLruCache2 != null) {
                        DiskLruCache.Editor editorEdit = diskLruCache2.edit(key);
                        if (editorEdit != null) {
                            try {
                                outputStreamNewOutputStream = editorEdit.newOutputStream(0);
                            } catch (Exception unused) {
                                outputStreamNewOutputStream = null;
                                objectOutputStream = null;
                                editor = editorEdit;
                                if (editor != null) {
                                }
                                if (outputStreamNewOutputStream != null) {
                                }
                                if (objectOutputStream == null) {
                                }
                                objectOutputStream.close();
                            }
                        } else {
                            outputStreamNewOutputStream = null;
                        }
                        try {
                            objectOutputStream = new ObjectOutputStream(outputStreamNewOutputStream);
                            try {
                                try {
                                    objectOutputStream.writeObject(obj);
                                    objectOutputStream.flush();
                                    if (editorEdit != null) {
                                        editorEdit.commit();
                                    }
                                    outputStream2 = outputStreamNewOutputStream;
                                } catch (Exception unused2) {
                                    editor = editorEdit;
                                    if (editor != null) {
                                        editor.abort();
                                    }
                                    if (outputStreamNewOutputStream != null) {
                                        outputStreamNewOutputStream.close();
                                    }
                                    if (objectOutputStream == null) {
                                        return;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                outputStream = outputStreamNewOutputStream;
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (objectOutputStream != null) {
                                    objectOutputStream.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            objectOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            objectOutputStream = null;
                            outputStream = outputStreamNewOutputStream;
                            if (outputStream != null) {
                            }
                            if (objectOutputStream != null) {
                            }
                            throw th;
                        }
                    } else {
                        objectOutputStream = null;
                    }
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                    if (objectOutputStream == null) {
                        return;
                    }
                } catch (Exception unused4) {
                    outputStreamNewOutputStream = null;
                    objectOutputStream = null;
                }
                objectOutputStream.close();
            } catch (Throwable th3) {
                th = th3;
                objectOutputStream = null;
                if (outputStream != null) {
                }
                if (objectOutputStream != null) {
                }
                throw th;
            }
        }
    }

    public final void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (isCreated) {
            try {
                DiskLruCache diskLruCache2 = diskLruCache;
                if (diskLruCache2 != null) {
                    diskLruCache2.remove(key);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, java.lang.String] */
    @Nullable
    public final String getString(@NotNull String key) throws Throwable {
        InputStream inputStream;
        BufferedReader bufferedReader;
        Throwable th;
        InputStreamReader inputStreamReader;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!isCreated || (inputStream = getInputStream(key)) == null) {
            return null;
        }
        try {
            inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    try {
                        StringBuilder sb = new StringBuilder();
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        while (true) {
                            try {
                                ?? line = bufferedReader.readLine();
                                objectRef.element = line;
                                if (line == 0) {
                                    break;
                                }
                                sb.append((String) line);
                            } catch (Exception unused) {
                            }
                        }
                        String string = sb.toString();
                        inputStream.close();
                        inputStreamReader.close();
                        bufferedReader.close();
                        return string;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream.close();
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                    inputStream.close();
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return null;
                }
            } catch (Exception unused3) {
                bufferedReader = null;
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (Exception unused4) {
            inputStreamReader = null;
            bufferedReader = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            inputStreamReader = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Nullable
    public final <T> T getObject(@NotNull String key) throws Throwable {
        ObjectInputStream objectInputStream;
        Intrinsics.checkNotNullParameter(key, "key");
        ?? r0 = isCreated;
        T t = null;
        if (r0 == 0) {
            return null;
        }
        InputStream inputStream = getInputStream(key);
        try {
            if (inputStream == null) {
                return null;
            }
            try {
                objectInputStream = new ObjectInputStream(inputStream);
                try {
                    Object object = objectInputStream.readObject();
                    if (object != null) {
                        t = (T) object;
                    }
                    inputStream.close();
                    objectInputStream.close();
                    return t;
                } catch (Exception e) {
                    e = e;
                    Log.d("getObject", "getObject: " + e.getMessage());
                    inputStream.close();
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                objectInputStream = null;
            } catch (Throwable th) {
                th = th;
                r0 = 0;
                inputStream.close();
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean hasCacheForKey(@Nullable String key) {
        if (!isCreated) {
            return false;
        }
        try {
            DiskLruCache diskLruCache2 = diskLruCache;
            DiskLruCache.Snapshot snapshot = diskLruCache2 != null ? diskLruCache2.get(key) : null;
            boolean z = snapshot != null;
            if (z) {
                Intrinsics.checkNotNull(snapshot);
                snapshot.close();
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    public final InputStream getInputStream(String key) {
        if (!isCreated) {
            return null;
        }
        try {
            DiskLruCache diskLruCache2 = diskLruCache;
            DiskLruCache.Snapshot snapshot = diskLruCache2 != null ? diskLruCache2.get(key) : null;
            if (snapshot != null) {
                return snapshot.getInputStream(0);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean isCacheExists() {
        StringBuilder sb = new StringBuilder();
        sb.append(AppInfo.getAppContext().getCacheDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("journal");
        File file = new File(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AppInfo.getAppContext().getCacheDir().getAbsolutePath());
        sb2.append(str);
        sb2.append("journal.bkp");
        return file.exists() || new File(sb2.toString()).exists();
    }
}
