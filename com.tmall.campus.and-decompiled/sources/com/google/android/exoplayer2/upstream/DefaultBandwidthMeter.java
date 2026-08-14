package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.anythink.core.api.ATCountryCode;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mxchip.nordicscanner.ScanResult;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.p1590io.encoding.Base64;
import org.spongy.jce.provider.BouncyCastleProvider;

/* JADX INFO: loaded from: classes4.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_3G;
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_4G;
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA;
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA;

    @Nullable
    public static DefaultBandwidthMeter singletonInstance;
    public long bitrateEstimate;
    public final Clock clock;
    public final BandwidthMeter.EventListener.EventDispatcher eventDispatcher;
    public final ImmutableMap<Integer, Long> initialBitrateEstimates;
    public long lastReportedBitrateEstimate;
    public int networkType;
    public int networkTypeOverride;
    public boolean networkTypeOverrideSet;
    public final boolean resetOnNetworkTypeChange;
    public long sampleBytesTransferred;
    public long sampleStartTimeMs;
    public final SlidingPercentile slidingPercentile;
    public int streamCount;
    public long totalBytesTransferred;
    public long totalElapsedTimeMs;
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = ImmutableList.m55790of(5400000L, 3300000L, 2000000L, 1300000L, 760000L);
    public static final ImmutableList<Long> DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = ImmutableList.m55790of(1700000L, 820000L, 450000L, 180000L, 130000L);

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public TransferListener getTransferListener() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public void onTransferInitializing(DataSource dataSource, DataSpec dataSpec, boolean z) {
    }

    static {
        Long lValueOf = Long.valueOf(C11367C.MICROS_PER_SECOND);
        DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = ImmutableList.m55790of(2300000L, 1300000L, (long) lValueOf, 820000L, 570000L);
        DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = ImmutableList.m55790of(3400000L, 2000000L, 1400000L, (long) lValueOf, 620000L);
        DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA = ImmutableList.m55790of(7500000L, 5200000L, 3700000L, (long) Long.valueOf(C4598c.f12292a), 1100000L);
        DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA = ImmutableList.m55790of(3300000L, 1900000L, 1700000L, 1500000L, 1200000L);
    }

    public static final class Builder {
        public Clock clock;

        @Nullable
        public final Context context;
        public Map<Integer, Long> initialBitrateEstimates;
        public boolean resetOnNetworkTypeChange;
        public int slidingWindowMaxWeight;

        public Builder(Context context) {
            this.context = context == null ? null : context.getApplicationContext();
            this.initialBitrateEstimates = getInitialBitrateEstimatesForCountry(Util.getCountryCode(context));
            this.slidingWindowMaxWeight = 2000;
            this.clock = Clock.DEFAULT;
            this.resetOnNetworkTypeChange = true;
        }

        public DefaultBandwidthMeter build() {
            return new DefaultBandwidthMeter(this.context, this.initialBitrateEstimates, this.slidingWindowMaxWeight, this.clock, this.resetOnNetworkTypeChange);
        }

        public static Map<Integer, Long> getInitialBitrateEstimatesForCountry(String str) {
            int[] initialBitrateCountryGroupAssignment = DefaultBandwidthMeter.getInitialBitrateCountryGroupAssignment(str);
            HashMap map = new HashMap(8);
            map.put(0, Long.valueOf(C11367C.MICROS_PER_SECOND));
            ImmutableList<Long> immutableList = DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI;
            map.put(2, immutableList.get(initialBitrateCountryGroupAssignment[0]));
            map.put(3, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G.get(initialBitrateCountryGroupAssignment[1]));
            map.put(4, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G.get(initialBitrateCountryGroupAssignment[2]));
            map.put(5, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G.get(initialBitrateCountryGroupAssignment[3]));
            map.put(10, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_NSA.get(initialBitrateCountryGroupAssignment[4]));
            map.put(9, DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_5G_SA.get(initialBitrateCountryGroupAssignment[5]));
            map.put(7, immutableList.get(initialBitrateCountryGroupAssignment[0]));
            return map;
        }
    }

    public static synchronized DefaultBandwidthMeter getSingletonInstance(Context context) {
        try {
            if (singletonInstance == null) {
                singletonInstance = new Builder(context).build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return singletonInstance;
    }

    public DefaultBandwidthMeter(@Nullable Context context, Map<Integer, Long> map, int i, Clock clock, boolean z) {
        this.initialBitrateEstimates = ImmutableMap.copyOf((Map) map);
        this.eventDispatcher = new BandwidthMeter.EventListener.EventDispatcher();
        this.slidingPercentile = new SlidingPercentile(i);
        this.clock = clock;
        this.resetOnNetworkTypeChange = z;
        if (context != null) {
            NetworkTypeObserver networkTypeObserver = NetworkTypeObserver.getInstance(context);
            int networkType = networkTypeObserver.getNetworkType();
            this.networkType = networkType;
            this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(networkType);
            networkTypeObserver.register(new NetworkTypeObserver.Listener() { // from class: com.google.android.exoplayer2.upstream.DefaultBandwidthMeter$$ExternalSyntheticLambda0
                @Override // com.google.android.exoplayer2.util.NetworkTypeObserver.Listener
                public final void onNetworkTypeChanged(int i2) {
                    this.f$0.onNetworkTypeChanged(i2);
                }
            });
            return;
        }
        this.networkType = 0;
        this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(0);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void addEventListener(Handler handler, BandwidthMeter.EventListener eventListener) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(eventListener);
        this.eventDispatcher.addListener(handler, eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public void removeEventListener(BandwidthMeter.EventListener eventListener) {
        this.eventDispatcher.removeListener(eventListener);
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferStart(DataSource dataSource, DataSpec dataSpec, boolean z) {
        try {
            if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
                if (this.streamCount == 0) {
                    this.sampleStartTimeMs = this.clock.elapsedRealtime();
                }
                this.streamCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onBytesTransferred(DataSource dataSource, DataSpec dataSpec, boolean z, int i) {
        if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
            this.sampleBytesTransferred += (long) i;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    public synchronized void onTransferEnd(DataSource dataSource, DataSpec dataSpec, boolean z) {
        try {
            if (isTransferAtFullNetworkSpeed(dataSpec, z)) {
                Assertions.checkState(this.streamCount > 0);
                long jElapsedRealtime = this.clock.elapsedRealtime();
                int i = (int) (jElapsedRealtime - this.sampleStartTimeMs);
                this.totalElapsedTimeMs += (long) i;
                long j = this.totalBytesTransferred;
                long j2 = this.sampleBytesTransferred;
                this.totalBytesTransferred = j + j2;
                if (i > 0) {
                    this.slidingPercentile.addSample((int) Math.sqrt(j2), (j2 * 8000.0f) / i);
                    if (this.totalElapsedTimeMs >= 2000 || this.totalBytesTransferred >= 524288) {
                        this.bitrateEstimate = (long) this.slidingPercentile.getPercentile(0.5f);
                    }
                    maybeNotifyBandwidthSample(i, this.sampleBytesTransferred, this.bitrateEstimate);
                    this.sampleStartTimeMs = jElapsedRealtime;
                    this.sampleBytesTransferred = 0L;
                }
                this.streamCount--;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void onNetworkTypeChanged(int i) {
        int i2 = this.networkType;
        if (i2 == 0 || this.resetOnNetworkTypeChange) {
            if (this.networkTypeOverrideSet) {
                i = this.networkTypeOverride;
            }
            if (i2 == i) {
                return;
            }
            this.networkType = i;
            if (i != 1 && i != 0 && i != 8) {
                this.bitrateEstimate = getInitialBitrateEstimateForNetworkType(i);
                long jElapsedRealtime = this.clock.elapsedRealtime();
                maybeNotifyBandwidthSample(this.streamCount > 0 ? (int) (jElapsedRealtime - this.sampleStartTimeMs) : 0, this.sampleBytesTransferred, this.bitrateEstimate);
                this.sampleStartTimeMs = jElapsedRealtime;
                this.sampleBytesTransferred = 0L;
                this.totalBytesTransferred = 0L;
                this.totalElapsedTimeMs = 0L;
                this.slidingPercentile.reset();
            }
        }
    }

    public final void maybeNotifyBandwidthSample(int i, long j, long j2) {
        if (i == 0 && j == 0 && j2 == this.lastReportedBitrateEstimate) {
            return;
        }
        this.lastReportedBitrateEstimate = j2;
        this.eventDispatcher.bandwidthSample(i, j, j2);
    }

    public final long getInitialBitrateEstimateForNetworkType(int i) {
        Long lValueOf = this.initialBitrateEstimates.get(Integer.valueOf(i));
        if (lValueOf == null) {
            lValueOf = this.initialBitrateEstimates.get(0);
        }
        if (lValueOf == null) {
            lValueOf = Long.valueOf(C11367C.MICROS_PER_SECOND);
        }
        return lValueOf.longValue();
    }

    public static boolean isTransferAtFullNetworkSpeed(DataSpec dataSpec, boolean z) {
        return z && !dataSpec.isFlagSet(8);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int[] getInitialBitrateCountryGroupAssignment(String str) {
        byte b = 0;
        str.hashCode();
        switch (str.hashCode()) {
            case 2083:
                if (!str.equals("AD")) {
                    b = -1;
                }
                break;
            case 2084:
                b = !str.equals("AE") ? (byte) -1 : (byte) 1;
                break;
            case 2085:
                b = !str.equals("AF") ? (byte) -1 : (byte) 2;
                break;
            case 2086:
                b = !str.equals("AG") ? (byte) -1 : (byte) 3;
                break;
            case 2088:
                b = !str.equals("AI") ? (byte) -1 : (byte) 4;
                break;
            case 2091:
                b = !str.equals("AL") ? (byte) -1 : (byte) 5;
                break;
            case 2092:
                b = !str.equals("AM") ? (byte) -1 : (byte) 6;
                break;
            case 2094:
                b = !str.equals("AO") ? (byte) -1 : (byte) 7;
                break;
            case 2096:
                b = !str.equals("AQ") ? (byte) -1 : (byte) 8;
                break;
            case 2097:
                b = !str.equals("AR") ? (byte) -1 : (byte) 9;
                break;
            case 2098:
                b = !str.equals("AS") ? (byte) -1 : (byte) 10;
                break;
            case 2099:
                b = !str.equals("AT") ? (byte) -1 : (byte) 11;
                break;
            case 2100:
                b = !str.equals("AU") ? (byte) -1 : (byte) 12;
                break;
            case 2102:
                b = !str.equals("AW") ? (byte) -1 : (byte) 13;
                break;
            case 2103:
                b = !str.equals("AX") ? (byte) -1 : (byte) 14;
                break;
            case 2105:
                b = !str.equals("AZ") ? (byte) -1 : (byte) 15;
                break;
            case 2111:
                b = !str.equals("BA") ? (byte) -1 : (byte) 16;
                break;
            case 2112:
                b = !str.equals("BB") ? (byte) -1 : (byte) 17;
                break;
            case 2114:
                b = !str.equals(GlobalSetting.BD_SDK_WRAPPER) ? (byte) -1 : (byte) 18;
                break;
            case 2115:
                b = !str.equals("BE") ? (byte) -1 : (byte) 19;
                break;
            case 2116:
                b = !str.equals("BF") ? (byte) -1 : (byte) 20;
                break;
            case 2117:
                b = !str.equals("BG") ? (byte) -1 : (byte) 21;
                break;
            case 2118:
                b = !str.equals("BH") ? (byte) -1 : (byte) 22;
                break;
            case 2119:
                b = !str.equals("BI") ? (byte) -1 : (byte) 23;
                break;
            case 2120:
                b = !str.equals("BJ") ? (byte) -1 : (byte) 24;
                break;
            case 2122:
                b = !str.equals("BL") ? (byte) -1 : (byte) 25;
                break;
            case 2123:
                b = !str.equals("BM") ? (byte) -1 : (byte) 26;
                break;
            case 2124:
                b = !str.equals("BN") ? (byte) -1 : (byte) 27;
                break;
            case 2125:
                b = !str.equals("BO") ? (byte) -1 : (byte) 28;
                break;
            case 2127:
                b = !str.equals("BQ") ? (byte) -1 : (byte) 29;
                break;
            case 2128:
                b = !str.equals("BR") ? (byte) -1 : (byte) 30;
                break;
            case 2129:
                b = !str.equals("BS") ? (byte) -1 : (byte) 31;
                break;
            case 2130:
                b = !str.equals("BT") ? (byte) -1 : (byte) 32;
                break;
            case 2133:
                b = !str.equals("BW") ? (byte) -1 : (byte) 33;
                break;
            case 2135:
                b = !str.equals("BY") ? (byte) -1 : (byte) 34;
                break;
            case 2136:
                b = !str.equals("BZ") ? (byte) -1 : (byte) 35;
                break;
            case 2142:
                b = !str.equals("CA") ? (byte) -1 : (byte) 36;
                break;
            case 2145:
                b = !str.equals("CD") ? (byte) -1 : (byte) 37;
                break;
            case 2147:
                b = !str.equals("CF") ? (byte) -1 : (byte) 38;
                break;
            case 2148:
                b = !str.equals("CG") ? (byte) -1 : (byte) 39;
                break;
            case 2149:
                b = !str.equals("CH") ? (byte) -1 : (byte) 40;
                break;
            case 2150:
                b = !str.equals("CI") ? (byte) -1 : (byte) 41;
                break;
            case 2152:
                b = !str.equals("CK") ? (byte) -1 : (byte) 42;
                break;
            case 2153:
                b = !str.equals("CL") ? (byte) -1 : (byte) 43;
                break;
            case 2154:
                b = !str.equals("CM") ? (byte) -1 : (byte) 44;
                break;
            case 2155:
                b = !str.equals("CN") ? (byte) -1 : (byte) 45;
                break;
            case 2156:
                b = !str.equals("CO") ? (byte) -1 : (byte) 46;
                break;
            case 2159:
                b = !str.equals("CR") ? (byte) -1 : (byte) 47;
                break;
            case 2162:
                b = !str.equals("CU") ? (byte) -1 : (byte) 48;
                break;
            case 2163:
                b = !str.equals("CV") ? (byte) -1 : DXNanoExpressionOPCode.OP_LOAD;
                break;
            case 2164:
                b = !str.equals("CW") ? (byte) -1 : DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK;
                break;
            case 2165:
                b = !str.equals("CX") ? (byte) -1 : DXNanoExpressionOPCode.MAX_COUNT;
                break;
            case 2166:
                b = !str.equals("CY") ? (byte) -1 : (byte) 52;
                break;
            case 2167:
                b = !str.equals("CZ") ? (byte) -1 : (byte) 53;
                break;
            case 2177:
                b = !str.equals("DE") ? (byte) -1 : (byte) 54;
                break;
            case 2182:
                b = !str.equals("DJ") ? (byte) -1 : (byte) 55;
                break;
            case 2183:
                b = !str.equals("DK") ? (byte) -1 : (byte) 56;
                break;
            case 2185:
                b = !str.equals("DM") ? (byte) -1 : (byte) 57;
                break;
            case 2187:
                b = !str.equals("DO") ? (byte) -1 : (byte) 58;
                break;
            case 2198:
                b = !str.equals("DZ") ? (byte) -1 : (byte) 59;
                break;
            case SecExceptionCode.SEC_ERROR_LBSRISK_INIT_JNI_FAILED /* 2206 */:
                b = !str.equals("EC") ? (byte) -1 : (byte) 60;
                break;
            case SecExceptionCode.SEC_ERROR_LBSRISK_GET_WUA_FAILED /* 2208 */:
                b = !str.equals("EE") ? (byte) -1 : Base64.padSymbol;
                break;
            case 2210:
                b = !str.equals("EG") ? (byte) -1 : (byte) 62;
                break;
            case 2221:
                b = !str.equals("ER") ? (byte) -1 : InterfaceC5106c.f17082c;
                break;
            case SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_BINARY_FORMAT /* 2222 */:
                b = !str.equals("ES") ? (byte) -1 : InterfaceC5106c.f17081b;
                break;
            case 2223:
                b = !str.equals("ET") ? (byte) -1 : (byte) 65;
                break;
            case 2243:
                b = !str.equals("FI") ? (byte) -1 : (byte) 66;
                break;
            case 2244:
                b = !str.equals("FJ") ? (byte) -1 : (byte) 67;
                break;
            case 2245:
                b = !str.equals("FK") ? (byte) -1 : (byte) 68;
                break;
            case 2247:
                b = !str.equals("FM") ? (byte) -1 : (byte) 69;
                break;
            case 2249:
                b = !str.equals("FO") ? (byte) -1 : (byte) 70;
                break;
            case 2252:
                b = !str.equals("FR") ? (byte) -1 : (byte) 71;
                break;
            case 2266:
                b = !str.equals("GA") ? (byte) -1 : (byte) 72;
                break;
            case 2267:
                b = !str.equals("GB") ? (byte) -1 : (byte) 73;
                break;
            case 2269:
                b = !str.equals("GD") ? (byte) -1 : (byte) 74;
                break;
            case 2270:
                b = !str.equals("GE") ? (byte) -1 : (byte) 75;
                break;
            case 2271:
                b = !str.equals("GF") ? (byte) -1 : (byte) 76;
                break;
            case 2272:
                b = !str.equals("GG") ? (byte) -1 : (byte) 77;
                break;
            case 2273:
                b = !str.equals("GH") ? (byte) -1 : (byte) 78;
                break;
            case 2274:
                b = !str.equals("GI") ? (byte) -1 : (byte) 79;
                break;
            case 2277:
                b = !str.equals("GL") ? (byte) -1 : (byte) 80;
                break;
            case 2278:
                b = !str.equals("GM") ? (byte) -1 : (byte) 81;
                break;
            case 2279:
                b = !str.equals("GN") ? (byte) -1 : (byte) 82;
                break;
            case 2281:
                b = !str.equals("GP") ? (byte) -1 : (byte) 83;
                break;
            case 2282:
                b = !str.equals("GQ") ? (byte) -1 : (byte) 84;
                break;
            case 2283:
                b = !str.equals("GR") ? (byte) -1 : (byte) 85;
                break;
            case 2285:
                b = !str.equals("GT") ? (byte) -1 : (byte) 86;
                break;
            case 2286:
                b = !str.equals("GU") ? (byte) -1 : (byte) 87;
                break;
            case 2288:
                b = !str.equals("GW") ? (byte) -1 : (byte) 88;
                break;
            case 2290:
                b = !str.equals("GY") ? (byte) -1 : (byte) 89;
                break;
            case 2307:
                b = !str.equals("HK") ? (byte) -1 : (byte) 90;
                break;
            case 2310:
                b = !str.equals("HN") ? (byte) -1 : (byte) 91;
                break;
            case 2314:
                b = !str.equals("HR") ? (byte) -1 : (byte) 92;
                break;
            case 2316:
                b = !str.equals("HT") ? (byte) -1 : (byte) 93;
                break;
            case 2317:
                b = !str.equals("HU") ? (byte) -1 : (byte) 94;
                break;
            case 2331:
                b = !str.equals("ID") ? (byte) -1 : (byte) 95;
                break;
            case 2332:
                b = !str.equals("IE") ? (byte) -1 : (byte) 96;
                break;
            case 2339:
                b = !str.equals("IL") ? (byte) -1 : (byte) 97;
                break;
            case 2340:
                b = !str.equals("IM") ? (byte) -1 : (byte) 98;
                break;
            case 2341:
                b = !str.equals(ATCountryCode.INDIA) ? (byte) -1 : (byte) 99;
                break;
            case 2342:
                b = !str.equals("IO") ? (byte) -1 : (byte) 100;
                break;
            case 2344:
                b = !str.equals("IQ") ? (byte) -1 : (byte) 101;
                break;
            case 2345:
                b = !str.equals("IR") ? (byte) -1 : (byte) 102;
                break;
            case 2346:
                b = !str.equals("IS") ? (byte) -1 : (byte) 103;
                break;
            case 2347:
                b = !str.equals("IT") ? (byte) -1 : (byte) 104;
                break;
            case 2363:
                b = !str.equals("JE") ? (byte) -1 : (byte) 105;
                break;
            case 2371:
                b = !str.equals("JM") ? (byte) -1 : (byte) 106;
                break;
            case 2373:
                b = !str.equals("JO") ? (byte) -1 : (byte) 107;
                break;
            case 2374:
                b = !str.equals("JP") ? (byte) -1 : (byte) 108;
                break;
            case 2394:
                b = !str.equals("KE") ? (byte) -1 : (byte) 109;
                break;
            case 2396:
                b = !str.equals("KG") ? (byte) -1 : (byte) 110;
                break;
            case 2397:
                b = !str.equals("KH") ? (byte) -1 : (byte) 111;
                break;
            case SecExceptionCode.SEC_ERROR_MIDDLE_TIER_UNKONWN_ENCODING_ERROR /* 2398 */:
                b = !str.equals("KI") ? (byte) -1 : (byte) 112;
                break;
            case SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_NO_APPKEY /* 2402 */:
                b = !str.equals("KM") ? (byte) -1 : (byte) 113;
                break;
            case SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_GET_SIGN_FAILED /* 2405 */:
                b = !str.equals("KP") ? (byte) -1 : (byte) 114;
                break;
            case SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_GET_WUA_FAILED /* 2407 */:
                b = !str.equals("KR") ? (byte) -1 : (byte) 115;
                break;
            case 2412:
                b = !str.equals("KW") ? (byte) -1 : (byte) 116;
                break;
            case 2414:
                b = !str.equals("KY") ? (byte) -1 : (byte) 117;
                break;
            case 2415:
                b = !str.equals("KZ") ? (byte) -1 : (byte) 118;
                break;
            case 2421:
                b = !str.equals("LA") ? (byte) -1 : (byte) 119;
                break;
            case 2422:
                b = !str.equals("LB") ? (byte) -1 : (byte) 120;
                break;
            case 2423:
                b = !str.equals("LC") ? (byte) -1 : (byte) 121;
                break;
            case 2429:
                b = !str.equals("LI") ? (byte) -1 : (byte) 122;
                break;
            case 2431:
                b = !str.equals("LK") ? (byte) -1 : (byte) 123;
                break;
            case 2438:
                b = !str.equals("LR") ? (byte) -1 : (byte) 124;
                break;
            case 2439:
                b = !str.equals("LS") ? (byte) -1 : (byte) 125;
                break;
            case 2440:
                b = !str.equals("LT") ? (byte) -1 : (byte) 126;
                break;
            case 2441:
                b = !str.equals("LU") ? (byte) -1 : ByteCompanionObject.MAX_VALUE;
                break;
            case 2442:
                b = !str.equals("LV") ? (byte) -1 : (byte) 128;
                break;
            case 2445:
                b = !str.equals("LY") ? (byte) -1 : (byte) 129;
                break;
            case 2452:
                b = !str.equals("MA") ? (byte) -1 : (byte) 130;
                break;
            case 2454:
                b = !str.equals("MC") ? (byte) -1 : (byte) 131;
                break;
            case 2455:
                b = !str.equals("MD") ? (byte) -1 : (byte) 132;
                break;
            case 2456:
                b = !str.equals("ME") ? (byte) -1 : (byte) 133;
                break;
            case 2457:
                b = !str.equals("MF") ? (byte) -1 : (byte) 134;
                break;
            case 2458:
                b = !str.equals("MG") ? (byte) -1 : (byte) 135;
                break;
            case 2459:
                b = !str.equals("MH") ? (byte) -1 : (byte) 136;
                break;
            case 2462:
                b = !str.equals("MK") ? (byte) -1 : (byte) 137;
                break;
            case 2463:
                b = !str.equals("ML") ? (byte) -1 : (byte) 138;
                break;
            case 2464:
                b = !str.equals("MM") ? (byte) -1 : (byte) 139;
                break;
            case 2465:
                b = !str.equals("MN") ? (byte) -1 : (byte) 140;
                break;
            case 2466:
                b = !str.equals("MO") ? (byte) -1 : (byte) 141;
                break;
            case 2467:
                b = !str.equals("MP") ? (byte) -1 : (byte) 142;
                break;
            case 2468:
                b = !str.equals("MQ") ? (byte) -1 : (byte) 143;
                break;
            case 2469:
                b = !str.equals("MR") ? (byte) -1 : (byte) 144;
                break;
            case 2470:
                b = !str.equals("MS") ? (byte) -1 : (byte) 145;
                break;
            case 2471:
                b = !str.equals("MT") ? (byte) -1 : (byte) 146;
                break;
            case 2472:
                b = !str.equals("MU") ? (byte) -1 : (byte) 147;
                break;
            case 2473:
                b = !str.equals("MV") ? (byte) -1 : (byte) 148;
                break;
            case 2474:
                b = !str.equals("MW") ? (byte) -1 : (byte) 149;
                break;
            case 2475:
                b = !str.equals("MX") ? (byte) -1 : (byte) 150;
                break;
            case 2476:
                b = !str.equals("MY") ? (byte) -1 : (byte) 151;
                break;
            case 2477:
                b = !str.equals("MZ") ? (byte) -1 : (byte) 152;
                break;
            case 2483:
                b = !str.equals("NA") ? (byte) -1 : (byte) 153;
                break;
            case 2485:
                b = !str.equals("NC") ? (byte) -1 : (byte) 154;
                break;
            case 2487:
                b = !str.equals("NE") ? (byte) -1 : (byte) 155;
                break;
            case 2489:
                b = !str.equals("NG") ? (byte) -1 : (byte) 156;
                break;
            case 2491:
                b = !str.equals("NI") ? (byte) -1 : (byte) 157;
                break;
            case 2494:
                b = !str.equals("NL") ? (byte) -1 : (byte) 158;
                break;
            case 2497:
                b = !str.equals("NO") ? (byte) -1 : (byte) 159;
                break;
            case SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_UNKONWN_ENCODING_ERROR /* 2498 */:
                b = !str.equals("NP") ? (byte) -1 : (byte) 160;
                break;
            case 2500:
                b = !str.equals("NR") ? (byte) -1 : (byte) 161;
                break;
            case 2503:
                b = !str.equals("NU") ? (byte) -1 : (byte) 162;
                break;
            case AVMDLDataLoader.KeyIsEnablePreconnect /* 2508 */:
                b = !str.equals("NZ") ? (byte) -1 : (byte) 163;
                break;
            case 2526:
                b = !str.equals("OM") ? (byte) -1 : (byte) 164;
                break;
            case 2545:
                b = !str.equals(C4605ad.f12424A) ? (byte) -1 : (byte) 165;
                break;
            case 2549:
                b = !str.equals("PE") ? (byte) -1 : (byte) 166;
                break;
            case 2550:
                b = !str.equals("PF") ? (byte) -1 : (byte) 167;
                break;
            case 2551:
                b = !str.equals("PG") ? (byte) -1 : (byte) 168;
                break;
            case 2552:
                b = !str.equals("PH") ? (byte) -1 : (byte) 169;
                break;
            case 2555:
                b = !str.equals("PK") ? (byte) -1 : (byte) 170;
                break;
            case 2556:
                b = !str.equals("PL") ? (byte) -1 : (byte) 171;
                break;
            case 2557:
                b = !str.equals("PM") ? (byte) -1 : (byte) 172;
                break;
            case 2562:
                b = !str.equals("PR") ? (byte) -1 : (byte) 173;
                break;
            case 2563:
                b = !str.equals("PS") ? (byte) -1 : (byte) 174;
                break;
            case 2564:
                b = !str.equals("PT") ? (byte) -1 : (byte) 175;
                break;
            case 2567:
                b = !str.equals("PW") ? (byte) -1 : (byte) 176;
                break;
            case 2569:
                b = !str.equals("PY") ? (byte) -1 : (byte) 177;
                break;
            case 2576:
                b = !str.equals("QA") ? (byte) -1 : (byte) 178;
                break;
            case 2611:
                b = !str.equals("RE") ? (byte) -1 : (byte) 179;
                break;
            case 2621:
                b = !str.equals("RO") ? (byte) -1 : (byte) 180;
                break;
            case 2625:
                b = !str.equals("RS") ? (byte) -1 : (byte) 181;
                break;
            case 2627:
                b = !str.equals("RU") ? (byte) -1 : (byte) 182;
                break;
            case 2629:
                b = !str.equals("RW") ? (byte) -1 : (byte) 183;
                break;
            case 2638:
                b = !str.equals("SA") ? (byte) -1 : (byte) 184;
                break;
            case 2639:
                b = !str.equals("SB") ? (byte) -1 : (byte) 185;
                break;
            case 2640:
                b = !str.equals(BouncyCastleProvider.PROVIDER_NAME) ? (byte) -1 : (byte) 186;
                break;
            case 2641:
                b = !str.equals("SD") ? (byte) -1 : (byte) 187;
                break;
            case 2642:
                b = !str.equals("SE") ? (byte) -1 : (byte) 188;
                break;
            case 2644:
                b = !str.equals("SG") ? (byte) -1 : (byte) 189;
                break;
            case 2645:
                b = !str.equals("SH") ? (byte) -1 : (byte) 190;
                break;
            case 2646:
                b = !str.equals("SI") ? (byte) -1 : (byte) 191;
                break;
            case 2647:
                b = !str.equals("SJ") ? (byte) -1 : (byte) 192;
                break;
            case 2648:
                b = !str.equals("SK") ? (byte) -1 : (byte) 193;
                break;
            case 2649:
                b = !str.equals("SL") ? (byte) -1 : (byte) 194;
                break;
            case 2650:
                b = !str.equals("SM") ? (byte) -1 : (byte) 195;
                break;
            case 2651:
                b = !str.equals("SN") ? (byte) -1 : (byte) 196;
                break;
            case 2652:
                b = !str.equals("SO") ? (byte) -1 : (byte) 197;
                break;
            case 2655:
                b = !str.equals("SR") ? (byte) -1 : (byte) 198;
                break;
            case 2656:
                b = !str.equals("SS") ? (byte) -1 : (byte) 199;
                break;
            case 2657:
                b = !str.equals("ST") ? (byte) -1 : (byte) 200;
                break;
            case 2659:
                b = !str.equals("SV") ? (byte) -1 : (byte) 201;
                break;
            case 2661:
                b = !str.equals("SX") ? (byte) -1 : (byte) 202;
                break;
            case 2662:
                b = !str.equals("SY") ? (byte) -1 : (byte) 203;
                break;
            case 2663:
                b = !str.equals("SZ") ? (byte) -1 : (byte) 204;
                break;
            case 2671:
                b = !str.equals("TC") ? (byte) -1 : (byte) 205;
                break;
            case 2672:
                b = !str.equals("TD") ? (byte) -1 : (byte) 206;
                break;
            case 2675:
                b = !str.equals("TG") ? (byte) -1 : (byte) 207;
                break;
            case 2676:
                b = !str.equals("TH") ? (byte) -1 : (byte) 208;
                break;
            case 2678:
                b = !str.equals("TJ") ? (byte) -1 : (byte) 209;
                break;
            case 2680:
                b = !str.equals("TL") ? (byte) -1 : (byte) 210;
                break;
            case 2681:
                b = !str.equals("TM") ? (byte) -1 : (byte) 211;
                break;
            case 2682:
                b = !str.equals("TN") ? (byte) -1 : (byte) 212;
                break;
            case 2683:
                b = !str.equals("TO") ? (byte) -1 : (byte) 213;
                break;
            case 2686:
                b = !str.equals("TR") ? (byte) -1 : (byte) 214;
                break;
            case 2688:
                b = !str.equals(GlobalSetting.TT_SDK_WRAPPER) ? (byte) -1 : (byte) 215;
                break;
            case 2690:
                b = !str.equals("TV") ? (byte) -1 : (byte) 216;
                break;
            case 2691:
                b = !str.equals("TW") ? (byte) -1 : (byte) 217;
                break;
            case 2694:
                b = !str.equals("TZ") ? (byte) -1 : (byte) 218;
                break;
            case 2700:
                b = !str.equals("UA") ? (byte) -1 : (byte) 219;
                break;
            case 2706:
                b = !str.equals("UG") ? (byte) -1 : (byte) 220;
                break;
            case 2718:
                b = !str.equals("US") ? (byte) -1 : (byte) 221;
                break;
            case 2724:
                b = !str.equals("UY") ? (byte) -1 : (byte) 222;
                break;
            case 2725:
                b = !str.equals("UZ") ? (byte) -1 : (byte) 223;
                break;
            case 2733:
                b = !str.equals("VC") ? (byte) -1 : (byte) 224;
                break;
            case 2735:
                b = !str.equals("VE") ? (byte) -1 : (byte) 225;
                break;
            case 2737:
                b = !str.equals("VG") ? (byte) -1 : (byte) 226;
                break;
            case 2739:
                b = !str.equals("VI") ? (byte) -1 : (byte) 227;
                break;
            case 2744:
                b = !str.equals("VN") ? (byte) -1 : (byte) 228;
                break;
            case 2751:
                b = !str.equals("VU") ? (byte) -1 : (byte) 229;
                break;
            case 2767:
                b = !str.equals("WF") ? (byte) -1 : (byte) 230;
                break;
            case 2780:
                b = !str.equals(MonitorItemConstants.MONITOR_SUB_TYPE) ? (byte) -1 : (byte) 231;
                break;
            case 2803:
                b = !str.equals("XK") ? (byte) -1 : (byte) 232;
                break;
            case 2828:
                b = !str.equals("YE") ? (byte) -1 : (byte) 233;
                break;
            case 2843:
                b = !str.equals("YT") ? (byte) -1 : (byte) 234;
                break;
            case 2855:
                b = !str.equals("ZA") ? (byte) -1 : (byte) 235;
                break;
            case 2867:
                b = !str.equals("ZM") ? (byte) -1 : (byte) 236;
                break;
            case 2877:
                b = !str.equals("ZW") ? (byte) -1 : (byte) 237;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 26:
            case 80:
            case SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH /* 121 */:
                return new int[]{1, 2, 0, 0, 2, 2};
            case 1:
                return new int[]{1, 4, 4, 4, 3, 2};
            case 2:
            case 93:
            case 155:
            case 187:
            case MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE /* 196 */:
            case 206:
            case 225:
            case 233:
                return new int[]{4, 4, 4, 4, 2, 2};
            case 3:
                return new int[]{2, 3, 1, 2, 2, 2};
            case 4:
            case 25:
            case 51:
            case 57:
            case 74:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES /* 145 */:
            case 224:
                return new int[]{1, 2, 2, 2, 2, 2};
            case 5:
            case 16:
            case SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET /* 117 */:
                return new int[]{1, 2, 0, 1, 2, 2};
            case 6:
                return new int[]{2, 3, 2, 4, 2, 2};
            case 7:
            case 44:
                return new int[]{3, 4, 3, 2, 2, 2};
            case 8:
            case 63:
            case 100:
            case 162:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME /* 190 */:
            case 199:
            case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIACODEC_DROP_NONREF /* 216 */:
                return new int[]{4, 2, 2, 2, 2, 2};
            case 9:
                return new int[]{2, 4, 1, 1, 2, 2};
            case 10:
                return new int[]{2, 2, 2, 3, 2, 2};
            case 11:
            case 40:
            case 103:
            case 188:
            case 193:
                return new int[]{0, 0, 0, 0, 0, 2};
            case 12:
                return new int[]{0, 1, 0, 1, 2, 2};
            case 13:
            case 87:
                return new int[]{1, 2, 4, 4, 2, 2};
            case 14:
            case 79:
            case 122:
            case MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO /* 142 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR /* 172 */:
            case 192:
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO /* 195 */:
                return new int[]{0, 2, 2, 2, 2, 2};
            case 15:
            case 154:
                return new int[]{3, 2, 4, 4, 2, 2};
            case 17:
            case 70:
            case 77:
                return new int[]{0, 2, 0, 0, 2, 2};
            case 18:
            case 151:
                return new int[]{2, 1, 3, 3, 2, 2};
            case 19:
                return new int[]{0, 0, 3, 3, 2, 2};
            case 20:
                return new int[]{4, 3, 4, 3, 2, 2};
            case 21:
            case 53:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED /* 191 */:
                return new int[]{0, 0, 0, 0, 1, 2};
            case 22:
                return new int[]{1, 2, 2, 4, 4, 2};
            case 23:
            case 59:
            case 203:
            case 210:
                return new int[]{4, 3, 4, 4, 2, 2};
            case 24:
                return new int[]{4, 4, 3, 4, 2, 2};
            case 27:
                return new int[]{3, 2, 1, 1, 2, 2};
            case 28:
                return new int[]{1, 3, 3, 2, 2, 2};
            case 29:
                return new int[]{1, 2, 2, 0, 2, 2};
            case 30:
            case 198:
                return new int[]{2, 3, 2, 2, 2, 2};
            case 31:
                return new int[]{4, 2, 2, 3, 2, 2};
            case 32:
                return new int[]{3, 1, 3, 2, 2, 2};
            case 33:
            case 89:
                return new int[]{3, 4, 1, 0, 2, 2};
            case 34:
                return new int[]{0, 1, 1, 3, 2, 2};
            case 35:
                return new int[]{2, 4, 2, 2, 2, 2};
            case 36:
                return new int[]{0, 2, 1, 2, 4, 1};
            case 37:
                return new int[]{4, 2, 3, 1, 2, 2};
            case 38:
                return new int[]{4, 2, 3, 2, 2, 2};
            case 39:
            case 150:
                return new int[]{2, 4, 3, 4, 2, 2};
            case 41:
                return new int[]{3, 3, 3, 4, 2, 2};
            case 42:
                return new int[]{2, 2, 2, 1, 2, 2};
            case 43:
            case MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE /* 171 */:
            case 221:
                return new int[]{1, 1, 2, 2, 3, 2};
            case 45:
                return new int[]{2, 0, 2, 2, 3, 1};
            case 46:
                return new int[]{2, 2, 4, 2, 2, 2};
            case 47:
                return new int[]{2, 2, 4, 4, 2, 2};
            case 48:
            case 168:
                return new int[]{4, 4, 3, 2, 2, 2};
            case 49:
                return new int[]{2, 3, 1, 0, 2, 2};
            case 50:
                return new int[]{2, 2, 0, 0, 2, 2};
            case 52:
                return new int[]{1, 0, 0, 0, 1, 2};
            case 54:
                return new int[]{0, 0, 2, 2, 1, 2};
            case 55:
                return new int[]{4, 1, 4, 4, 2, 2};
            case 56:
                return new int[]{0, 0, 1, 0, 0, 2};
            case 58:
            case 106:
                return new int[]{3, 4, 4, 4, 2, 2};
            case 60:
                return new int[]{2, 4, 2, 1, 2, 2};
            case 61:
            case Opcodes.IAND /* 126 */:
            case 128:
            case MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK /* 146 */:
                return new int[]{0, 0, 0, 0, 2, 2};
            case 62:
                return new int[]{3, 4, 2, 3, 2, 2};
            case 64:
            case 96:
                return new int[]{0, 1, 1, 1, 2, 2};
            case 65:
                return new int[]{4, 4, 3, 1, 2, 2};
            case 66:
                return new int[]{0, 0, 0, 1, 0, 2};
            case 67:
                return new int[]{3, 1, 3, 3, 2, 2};
            case 68:
            case 114:
            case 130:
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF /* 152 */:
            case 200:
                return new int[]{3, 2, 2, 2, 2, 2};
            case 69:
                return new int[]{3, 2, 4, 2, 2, 2};
            case 71:
                return new int[]{1, 1, 2, 1, 1, 1};
            case 72:
                return new int[]{2, 3, 1, 1, 2, 2};
            case 73:
                return new int[]{0, 0, 1, 1, 2, 3};
            case 75:
                return new int[]{1, 1, 1, 3, 2, 2};
            case 76:
            case 83:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE /* 143 */:
                return new int[]{2, 1, 2, 3, 2, 2};
            case 78:
                return new int[]{3, 2, 3, 2, 2, 2};
            case 81:
            case MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT /* 230 */:
                return new int[]{4, 2, 2, 4, 2, 2};
            case 82:
                return new int[]{4, 3, 4, 2, 2, 2};
            case 84:
                return new int[]{4, 2, 3, 4, 2, 2};
            case 85:
            case 92:
            case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA /* 132 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
            case 181:
                return new int[]{1, 0, 0, 0, 2, 2};
            case 86:
                return new int[]{2, 3, 2, 1, 2, 2};
            case 88:
            case 218:
                return new int[]{3, 4, 3, 3, 2, 2};
            case 90:
                return new int[]{0, 1, 2, 3, 2, 0};
            case 91:
            case 170:
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY /* 197 */:
                return new int[]{3, 2, 3, 3, 2, 2};
            case 94:
                return new int[]{0, 0, 0, 1, 3, 2};
            case 95:
                return new int[]{3, 2, 3, 3, 3, 2};
            case 97:
                return new int[]{1, 1, 2, 3, 4, 2};
            case 98:
                return new int[]{0, 2, 0, 1, 2, 2};
            case 99:
                return new int[]{1, 1, 3, 2, 4, 3};
            case 101:
            case MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM /* 220 */:
                return new int[]{3, 3, 3, 3, 2, 2};
            case 102:
                return new int[]{3, 0, 1, 1, 3, 0};
            case 104:
                return new int[]{0, 1, 0, 1, 1, 2};
            case 105:
                return new int[]{3, 2, 1, 2, 2, 2};
            case 107:
            case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                return new int[]{1, 0, 0, 1, 2, 2};
            case 108:
                return new int[]{0, 1, 0, 1, 1, 1};
            case 109:
                return new int[]{3, 3, 2, 2, 2, 2};
            case 110:
                return new int[]{2, 1, 1, 1, 2, 2};
            case 111:
                return new int[]{1, 1, 4, 2, 2, 2};
            case 112:
            case 113:
            case 129:
            case 185:
                return new int[]{4, 2, 4, 3, 2, 2};
            case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                return new int[]{0, 0, 1, 3, 4, 4};
            case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                return new int[]{1, 1, 0, 0, 0, 2};
            case 118:
                return new int[]{1, 1, 2, 2, 2, 2};
            case SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA /* 119 */:
            case 222:
                return new int[]{2, 2, 1, 2, 2, 2};
            case 120:
                return new int[]{3, 2, 1, 4, 2, 2};
            case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                return new int[]{3, 1, 3, 4, 4, 2};
            case SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA /* 124 */:
                return new int[]{3, 4, 4, 3, 2, 2};
            case 125:
                return new int[]{3, 3, 4, 3, 2, 2};
            case ScanResult.TX_POWER_NOT_PRESENT /* 127 */:
                return new int[]{1, 0, 2, 2, 2, 2};
            case 131:
                return new int[]{0, 2, 2, 0, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
                return new int[]{1, 2, 1, 0, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                return new int[]{3, 4, 2, 2, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                return new int[]{3, 2, 2, 4, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                return new int[]{4, 3, 3, 1, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                return new int[]{2, 4, 3, 3, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID /* 140 */:
                return new int[]{2, 0, 1, 2, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID /* 141 */:
                return new int[]{0, 2, 4, 4, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                return new int[]{4, 1, 3, 4, 2, 2};
            case 147:
                return new int[]{3, 1, 1, 2, 2, 2};
            case 148:
                return new int[]{3, 4, 1, 4, 2, 2};
            case Opcodes.FCMPL /* 149 */:
                return new int[]{4, 2, 1, 0, 2, 2};
            case 153:
                return new int[]{4, 3, 2, 2, 2, 2};
            case 156:
                return new int[]{3, 4, 1, 1, 2, 2};
            case 157:
                return new int[]{2, 3, 4, 3, 2, 2};
            case 158:
                return new int[]{0, 0, 3, 2, 0, 4};
            case 159:
                return new int[]{0, 0, 2, 0, 0, 2};
            case 160:
                return new int[]{2, 1, 4, 3, 2, 2};
            case 161:
                return new int[]{3, 2, 2, 0, 2, 2};
            case 163:
                return new int[]{1, 0, 1, 2, 4, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME /* 164 */:
                return new int[]{2, 3, 1, 3, 4, 2};
            case 165:
                return new int[]{1, 3, 3, 3, 2, 2};
            case 166:
                return new int[]{2, 3, 4, 4, 4, 2};
            case 167:
                return new int[]{2, 3, 3, 1, 2, 2};
            case Opcodes.RET /* 169 */:
                return new int[]{2, 2, 3, 3, 3, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT /* 173 */:
                return new int[]{2, 3, 2, 2, 3, 3};
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE /* 174 */:
                return new int[]{3, 4, 1, 2, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED /* 175 */:
                return new int[]{0, 1, 0, 0, 2, 2};
            case 176:
                return new int[]{2, 2, 4, 1, 2, 2};
            case 177:
                return new int[]{2, 2, 3, 2, 2, 2};
            case 178:
                return new int[]{2, 4, 2, 4, 4, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT /* 179 */:
                return new int[]{1, 1, 1, 2, 2, 2};
            case 180:
                return new int[]{0, 0, 1, 1, 1, 2};
            case 182:
                return new int[]{0, 0, 0, 1, 2, 2};
            case 183:
                return new int[]{3, 4, 3, 0, 2, 2};
            case 184:
            case 212:
            case 226:
                return new int[]{2, 2, 1, 1, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS /* 186 */:
                return new int[]{4, 3, 0, 2, 2, 2};
            case 189:
                return new int[]{1, 1, 2, 3, 1, 4};
            case MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY /* 194 */:
                return new int[]{4, 3, 4, 1, 2, 2};
            case 201:
                return new int[]{2, 2, 3, 3, 2, 2};
            case 202:
            case 205:
                return new int[]{2, 2, 1, 0, 2, 2};
            case 204:
                return new int[]{4, 3, 2, 4, 2, 2};
            case 207:
                return new int[]{3, 3, 2, 0, 2, 2};
            case 208:
                return new int[]{0, 3, 2, 3, 3, 0};
            case 209:
                return new int[]{4, 2, 4, 4, 2, 2};
            case 211:
                return new int[]{4, 2, 4, 2, 2, 2};
            case 213:
                return new int[]{4, 2, 3, 3, 2, 2};
            case 214:
                return new int[]{1, 1, 0, 1, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY /* 215 */:
                return new int[]{1, 4, 1, 1, 2, 2};
            case 217:
                return new int[]{0, 0, 0, 0, 0, 0};
            case 219:
                return new int[]{0, 3, 1, 1, 2, 2};
            case 223:
                return new int[]{2, 2, 3, 4, 2, 2};
            case 227:
                return new int[]{1, 2, 1, 3, 2, 2};
            case 228:
                return new int[]{0, 3, 3, 4, 2, 2};
            case 229:
                return new int[]{4, 2, 2, 1, 2, 2};
            case MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR /* 231 */:
                return new int[]{3, 1, 2, 1, 2, 2};
            case 232:
                return new int[]{1, 1, 1, 1, 2, 2};
            case 234:
                return new int[]{4, 1, 1, 1, 2, 2};
            case 235:
                return new int[]{3, 3, 1, 1, 1, 2};
            case 236:
                return new int[]{3, 3, 4, 2, 2, 2};
            case 237:
                return new int[]{3, 2, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }
}
