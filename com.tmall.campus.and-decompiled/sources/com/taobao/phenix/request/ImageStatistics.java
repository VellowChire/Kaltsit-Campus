package com.taobao.phenix.request;

import com.taobao.pexode.mimetype.MimeType;
import com.taobao.phenix.entity.EncodedImage;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ImageStatistics {
    public boolean mAlivfsTimeout;
    public int mBitmapByteCount;
    public int mBitmapPoolHitCount;
    public int mBitmapPoolMissCount;
    public String mBizId;
    public long mDecideUrlTime;
    public String mDecoder;
    public Map<String, Integer> mDetailCost;
    public boolean mDetectAlivfs;
    public int mDiskCacheHitCount;
    public int mDiskCacheMissCount;
    public int mDiskCachePriority;
    public Map<String, String> mExtras;
    public MimeType mFormat;
    public FromType mFromType;
    public String mFullTraceId;
    public boolean mFuzzyMatchCacheHit;
    public boolean mHasIcc;
    public boolean mHeightScale;
    public boolean mHighQuality;
    public boolean mIsDuplicated;
    public boolean mIsOnlyFullTrack;
    public boolean mIsPreRequest;
    public final boolean mIsRetrying;
    public int mMemCacheHitCount;
    public int mMemCacheMissCount;
    public boolean mOnlyFullTraceId;
    public Map<String, String> mOpenTraceContext;
    public long mRecDataEnd;
    public long mRecDataStart;
    public boolean mRecoverAlivfs;
    public long mReqProcessStart;
    public long mRequestStartTime;
    public long mRspCbDispatch;
    public long mRspCbEnd;
    public long mRspCbStart;
    public long mRspDeflateSize;
    public long mRspProcessStart;
    public int mSize;
    public boolean mSkipAlivfs;
    public boolean mSkipAutoSize;
    public boolean mSkipStrategyConfig;
    public final ImageUriInfo mUriInfo;

    public enum FromType {
        FROM_UNKNOWN(-1),
        FROM_NETWORK(0),
        FROM_MEMORY_CACHE(1),
        FROM_DISK_CACHE(2),
        FROM_LARGE_SCALE(3),
        FROM_LOCAL_FILE(4),
        FROM_FAST_DISK_CACHE(5);

        public final int value;

        FromType(int i) {
            this.value = i;
        }
    }

    public ImageStatistics(ImageUriInfo imageUriInfo, boolean z) {
        this.mFromType = FromType.FROM_UNKNOWN;
        this.mIsOnlyFullTrack = false;
        this.mHasIcc = false;
        this.mSkipAlivfs = false;
        this.mAlivfsTimeout = false;
        this.mDetectAlivfs = false;
        this.mRecoverAlivfs = false;
        this.mSkipAutoSize = false;
        this.mSkipStrategyConfig = false;
        this.mOnlyFullTraceId = false;
        this.mHighQuality = false;
        this.mHeightScale = false;
        this.mIsPreRequest = false;
        this.mUriInfo = imageUriInfo;
        this.mIsRetrying = z;
    }

    public ImageStatistics(ImageUriInfo imageUriInfo) {
        this(imageUriInfo, false);
    }

    public void setRequestStartTime(long j) {
        this.mRequestStartTime = j;
    }

    public FromType getFromType() {
        return this.mFromType;
    }

    public int getSize() {
        return this.mSize;
    }

    public void setBitmapByteCount(int i) {
        this.mBitmapByteCount = i;
    }

    public void fromType(FromType fromType) {
        this.mFromType = fromType;
    }

    public void setDiskCachePriority(int i) {
        this.mDiskCachePriority = i;
    }

    public void onDiskCacheLookedUp(boolean z) {
        if (z) {
            this.mDiskCacheHitCount++;
        } else {
            this.mDiskCacheMissCount++;
        }
    }

    public void onBitmapPoolLookedUp(boolean z) {
        if (z) {
            this.mBitmapPoolHitCount++;
        } else {
            this.mBitmapPoolMissCount++;
        }
    }

    public void onMemCacheLookedUp(boolean z) {
        if (z) {
            this.mMemCacheHitCount++;
        } else {
            this.mMemCacheMissCount++;
        }
    }

    public void onFuzzyMatchCacheHit(boolean z) {
        this.mFuzzyMatchCacheHit = z;
    }

    public void setSize(int i) {
        this.mSize = i;
    }

    public Map<String, String> getExtras() {
        return this.mExtras;
    }

    public void setExtras(Map<String, String> map) {
        this.mExtras = map;
    }

    public void setOpenTraceContext(Map<String, String> map) {
        this.mOpenTraceContext = map;
    }

    public Map<String, String> getOpenTraceContext() {
        return this.mOpenTraceContext;
    }

    public MimeType getFormat() {
        if (this.mFormat == null) {
            this.mFormat = EncodedImage.getMimeTypeByExtension(this.mUriInfo.getImageExtension());
        }
        return this.mFormat;
    }

    public void setCompressFormat(MimeType mimeType) {
        this.mFormat = mimeType;
    }

    public ImageUriInfo getUriInfo() {
        return this.mUriInfo;
    }

    public void duplicate(boolean z) {
        this.mIsDuplicated = z;
    }

    public String toString() {
        return "ImageStatistics(FromType=" + this.mFromType + ",BizId=" + this.mBizId + ", isPreRequest=" + this.mIsPreRequest + ", HighQuality=" + this.mHighQuality + ", HeightScale=" + this.mHeightScale + ", Duplicated=" + this.mIsDuplicated + ", Retrying=" + this.mIsRetrying + ", Size=" + this.mSize + ", Format=" + this.mFormat + ", DetailCost=" + this.mDetailCost + ", decideUrlTime=" + this.mDecideUrlTime + ")";
    }
}
