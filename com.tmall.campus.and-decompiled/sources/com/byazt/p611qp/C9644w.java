package com.byazt.p611qp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qp.w */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1059, 80})
public class C9644w implements InterfaceC9638i, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9638i f43281a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f43282vf;

    public C9644w(InterfaceC9638i interfaceC9638i) {
        this.f43281a = interfaceC9638i;
    }

    public C9644w(Function function) {
        this.f43282vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return Integer.valueOf(this.f43281a.getFallbackEndCardJudge());
            case 2:
                this.f43281a.setFallbackEndCardJudge(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 3:
                return Integer.valueOf(this.f43281a.getCover_height());
            case 4:
                this.f43281a.setCover_height(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 5:
                return Integer.valueOf(this.f43281a.getCover_width());
            case 6:
                this.f43281a.setCover_width(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 7:
                return Integer.valueOf(this.f43281a.getEndcardRender());
            case 8:
                this.f43281a.setEndcardRender(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 9:
                return Long.valueOf(this.f43281a.getSize());
            case 10:
                this.f43281a.setSize(((Long) sparseArray.get(1)).longValue());
                return null;
            case 11:
                return Double.valueOf(this.f43281a.getVideo_duration());
            case 12:
                this.f43281a.setVideo_duration(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 13:
                return Double.valueOf(this.f43281a.getStart());
            case 14:
                this.f43281a.setStart(((Double) sparseArray.get(1)).doubleValue());
                return null;
            case 15:
                return Float.valueOf(this.f43281a.getPlay_speed_ratio());
            case 16:
                this.f43281a.setPlay_speed_ratio(((Float) sparseArray.get(1)).floatValue());
                return null;
            case 17:
                return this.f43281a.getResolution();
            case 18:
                this.f43281a.setResolution((String) sparseArray.get(1));
                return null;
            case 19:
                return this.f43281a.getWidthAndHeight();
            case 20:
                return this.f43281a.getCover_url();
            case 21:
                this.f43281a.setCover_url((String) sparseArray.get(1));
                return null;
            case 22:
                return this.f43281a.getVideo_url();
            case 23:
                this.f43281a.setVideo_url((String) sparseArray.get(1));
                return null;
            case 24:
                return this.f43281a.getEndcard();
            case 25:
                this.f43281a.setEndcard((String) sparseArray.get(1));
                return null;
            case 26:
                return this.f43281a.getPlayableZipUrl();
            case 27:
                this.f43281a.setPlayableZipUrl((String) sparseArray.get(1));
                return null;
            case 28:
                return this.f43281a.getFileHash();
            case 29:
                this.f43281a.setFileHash((String) sparseArray.get(1));
                return null;
            case 30:
                return Integer.valueOf(this.f43281a.getVideoPreloadSize());
            case 31:
                this.f43281a.setVideoPreloadSize(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 32:
                return Integer.valueOf(this.f43281a.getRewardVideoCachedType());
            case 33:
                this.f43281a.setRewardVideoCachedType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 34:
                return Integer.valueOf(this.f43281a.getExecuteCachedType());
            case 35:
                this.f43281a.setExecuteCachedType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 36:
                return this.f43281a.toJsonObj();
            case 37:
                return Integer.valueOf(this.f43281a.getPlayableLoadingShow());
            case 38:
                this.f43281a.setPlayableLoadingShow(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 39:
                return Integer.valueOf(this.f43281a.getPlayableLoadingHide());
            case 40:
                this.f43281a.setPlayableLoadingHide(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 41:
                return Boolean.valueOf(this.f43281a.isExecCallbackWhenFail());
            case 42:
                return Boolean.valueOf(this.f43281a.isCacheAllVideo());
            case 43:
                this.f43281a.setReplayTime(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 44:
                return Integer.valueOf(this.f43281a.getReplayTime());
            default:
                return null;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getCover_height() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getCover_url() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        return (String) this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getCover_width() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getEndcard() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        return (String) this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getEndcardRender() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getExecuteCachedType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getFallbackEndCardJudge() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getFileHash() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 28);
        return (String) this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public float getPlay_speed_ratio() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return ((Float) this.f43282vf.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getPlayableLoadingHide() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 39);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getPlayableLoadingShow() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getPlayableZipUrl() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return (String) this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getReplayTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 44);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getResolution() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return (String) this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getRewardVideoCachedType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public long getSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Long) this.f43282vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public double getStart() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return ((Double) this.f43282vf.apply(sparseArray)).doubleValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int getVideoPreloadSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        return ((Integer) this.f43282vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public double getVideo_duration() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        return ((Double) this.f43282vf.apply(sparseArray)).doubleValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public String getVideo_url() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return (String) this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public int[] getWidthAndHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        return (int[]) this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public boolean isCacheAllVideo() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 42);
        return ((Boolean) this.f43282vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public boolean isExecCallbackWhenFail() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 41);
        return ((Boolean) this.f43282vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setCover_height(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setCover_url(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        sparseArray.put(1, str);
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setCover_width(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setEndcard(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        sparseArray.put(1, str);
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setEndcardRender(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setExecuteCachedType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setFallbackEndCardJudge(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setFileHash(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        sparseArray.put(1, str);
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setPlay_speed_ratio(float f) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, Float.valueOf(f));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setPlayableLoadingHide(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 40);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setPlayableLoadingShow(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 38);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setPlayableZipUrl(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        sparseArray.put(1, str);
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setReplayTime(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 43);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setResolution(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        sparseArray.put(1, str);
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setRewardVideoCachedType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setSize(long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        sparseArray.put(1, Long.valueOf(j));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setStart(double d) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        sparseArray.put(1, Double.valueOf(d));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setVideoPreloadSize(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setVideo_duration(double d) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        sparseArray.put(1, Double.valueOf(d));
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public void setVideo_url(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        sparseArray.put(1, str);
        this.f43282vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9638i
    public JSONObject toJsonObj() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        return (JSONObject) this.f43282vf.apply(sparseArray);
    }
}
