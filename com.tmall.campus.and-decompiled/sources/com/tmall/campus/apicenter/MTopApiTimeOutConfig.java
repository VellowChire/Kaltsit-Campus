package com.tmall.campus.apicenter;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MTopApiTimeOutConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/apicenter/MTopApiTimeOutConfig;", "", "", "apiName", "", "connectTimeOut", "socketTimeOut", "", AtomString.ATOM_add, "(Ljava/lang/String;II)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/tmall/campus/apicenter/MTopApiTimeOutConfig$Config;", "configMap", "Ljava/util/concurrent/ConcurrentHashMap;", "getConfigMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "<init>", "()V", "Config", "campus_apicenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MTopApiTimeOutConfig {

    @NotNull
    public static final MTopApiTimeOutConfig INSTANCE = new MTopApiTimeOutConfig();

    @NotNull
    public static final ConcurrentHashMap<String, Config> configMap = new ConcurrentHashMap<>();

    @NotNull
    public final ConcurrentHashMap<String, Config> getConfigMap() {
        return configMap;
    }

    public final void add(@NotNull String apiName, int connectTimeOut, int socketTimeOut) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        configMap.put(apiName, new Config(connectTimeOut, socketTimeOut));
    }

    /* JADX INFO: compiled from: MTopApiTimeOutConfig.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/apicenter/MTopApiTimeOutConfig$Config;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "connectTimeOut", "I", "getConnectTimeOut", "socketTimeOut", "getSocketTimeOut", "<init>", "(II)V", "campus_apicenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class Config {
        public final int connectTimeOut;
        public final int socketTimeOut;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.connectTimeOut == config.connectTimeOut && this.socketTimeOut == config.socketTimeOut;
        }

        public int hashCode() {
            return (Integer.hashCode(this.connectTimeOut) * 31) + Integer.hashCode(this.socketTimeOut);
        }

        @NotNull
        public String toString() {
            return "Config(connectTimeOut=" + this.connectTimeOut + ", socketTimeOut=" + this.socketTimeOut + DinamicTokenizer.TokenRPR;
        }

        public Config(int i, int i2) {
            this.connectTimeOut = i;
            this.socketTimeOut = i2;
        }

        public final int getConnectTimeOut() {
            return this.connectTimeOut;
        }

        public final int getSocketTimeOut() {
            return this.socketTimeOut;
        }
    }
}
