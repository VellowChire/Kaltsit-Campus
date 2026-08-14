package com.byazt.p611qp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qp.h */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1059, 417})
public class C9637h implements InterfaceC9639ju, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9639ju f43277a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f43278vf;

    public C9637h(InterfaceC9639ju interfaceC9639ju) {
        this.f43277a = interfaceC9639ju;
    }

    public C9637h(Function function) {
        this.f43278vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return this.f43277a.getPassThroughJson();
            case 2:
                return Integer.valueOf(this.f43277a.getPitayaCacheSize());
            case 3:
                return Integer.valueOf(this.f43277a.getPitayaCode());
            case 4:
                return this.f43277a.getPitayaErrorMsg();
            case 5:
                return this.f43277a.getCacheParentDir();
            case 6:
                this.f43277a.setCacheParentDir((String) sparseArray.get(1));
                return null;
            case 7:
                this.f43277a.setVideoSkipResult(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 8:
                return Integer.valueOf(this.f43277a.getVideoSkipResult());
            case 9:
                return Integer.valueOf(this.f43277a.getPreloadSize());
            case 10:
                return Boolean.valueOf(this.f43277a.isAudio());
            case 11:
                this.f43277a.setAudio(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 12:
                return this.f43277a.getCid();
            case 13:
                this.f43277a.setCid((String) sparseArray.get(1));
                return null;
            case 14:
                return Integer.valueOf(this.f43277a.getWidth());
            case 15:
                this.f43277a.setWidth(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 16:
                return Integer.valueOf(this.f43277a.getHeight());
            case 17:
                this.f43277a.setHeight(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 18:
                return this.f43277a.getPlayTrackUrls();
            case 19:
                this.f43277a.setPlayTrackUrls((List) sparseArray.get(1));
                return null;
            case 20:
                return this.f43277a.getLogExtra();
            case 21:
                this.f43277a.setLogExtra((String) sparseArray.get(1));
                return null;
            case 22:
                return Long.valueOf(this.f43277a.getCurrent());
            case 23:
                this.f43277a.setCurrent(((Long) sparseArray.get(1)).longValue());
                return null;
            case 24:
                return Boolean.valueOf(this.f43277a.isQuiet());
            case 25:
                this.f43277a.setQuiet(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 26:
                return Long.valueOf(this.f43277a.getVideoSize());
            case 27:
                return Boolean.valueOf(this.f43277a.isPreloadAll());
            case 28:
                return this.f43277a.getCodeId();
            case 29:
                this.f43277a.setCodeId((String) sparseArray.get(1));
                return null;
            case 30:
                return Integer.valueOf(this.f43277a.getScene());
            case 31:
                this.f43277a.setScene(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 32:
                return Boolean.valueOf(this.f43277a.isH265());
            case 33:
                return Float.valueOf(this.f43277a.getPlaySpeedRatio());
            case 34:
                return this.f43277a.getUrl();
            case 35:
                return this.f43277a.getFileNameKey();
            case 36:
                return Integer.valueOf(this.f43277a.getPlayerType());
            case 37:
                this.f43277a.setPlayerType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 38:
                this.f43277a.putExtra((String) sparseArray.get(1), sparseArray.get(2));
                return null;
            case 39:
                return this.f43277a.getExtra((String) sparseArray.get(1));
            case 40:
                return this.f43277a.removeExtra((String) sparseArray.get(1));
            case 41:
                return Integer.valueOf(this.f43277a.getConnectTimeOutMills());
            case 42:
                this.f43277a.setConnectTimeOutMills(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 43:
                return Integer.valueOf(this.f43277a.getReadTimeOutMills());
            case 44:
                this.f43277a.setReadTimeOutMills(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 45:
                return Integer.valueOf(this.f43277a.getWriteTimeOutMills());
            case 46:
                this.f43277a.setWriteTimeOutMills(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 47:
                return Integer.valueOf(this.f43277a.getSourceType());
            case 48:
                this.f43277a.setSourceType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 49:
                return Integer.valueOf(this.f43277a.getVideoEncodeType());
            case 50:
                this.f43277a.setVideoEncodeType(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 51:
                InterfaceC9638i videoH264 = this.f43277a.getVideoH264();
                return videoH264 != null ? new C9644w(videoH264) : videoH264;
            case 52:
                Object c9644w = sparseArray.get(1);
                if (c9644w != null) {
                    c9644w = new C9644w((Function) c9644w);
                }
                this.f43277a.setVideoH264((InterfaceC9638i) c9644w);
                return null;
            case 53:
                InterfaceC9638i videoH265 = this.f43277a.getVideoH265();
                return videoH265 != null ? new C9644w(videoH265) : videoH265;
            case 54:
                InterfaceC9638i currentVideoInfo = this.f43277a.getCurrentVideoInfo();
                return currentVideoInfo != null ? new C9644w(currentVideoInfo) : currentVideoInfo;
            case 55:
                Object c9644w2 = sparseArray.get(1);
                if (c9644w2 != null) {
                    c9644w2 = new C9644w((Function) c9644w2);
                }
                this.f43277a.setVideoH265((InterfaceC9638i) c9644w2);
                return null;
            default:
                return null;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getCacheParentDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getCid() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (String) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getCodeId() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 28);
        return (String) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getConnectTimeOutMills() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 41);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public long getCurrent() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return ((Long) this.f43278vf.apply(sparseArray)).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // com.byazt.p611qp.InterfaceC9639ju
    public InterfaceC9638i getCurrentVideoInfo() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 54);
        ?? Apply = this.f43278vf.apply(sparseArray);
        ?? c9644w = Apply;
        if (Apply != 0) {
            c9644w = new C9644w((Function) Apply);
        }
        return (InterfaceC9638i) c9644w;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public Object getExtra(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 39);
        sparseArray.put(1, str);
        return this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getFileNameKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        return (String) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getLogExtra() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        return (String) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public JSONObject getPassThroughJson() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (JSONObject) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getPitayaCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getPitayaCode() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getPitayaErrorMsg() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public float getPlaySpeedRatio() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        return ((Float) this.f43278vf.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public List getPlayTrackUrls() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        return (List) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getPlayerType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getPreloadSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getReadTimeOutMills() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 43);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getScene() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getSourceType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 47);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getUrl() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        return (String) this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getVideoEncodeType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 49);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // com.byazt.p611qp.InterfaceC9639ju
    public InterfaceC9638i getVideoH264() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 51);
        ?? Apply = this.f43278vf.apply(sparseArray);
        ?? c9644w = Apply;
        if (Apply != 0) {
            c9644w = new C9644w((Function) Apply);
        }
        return (InterfaceC9638i) c9644w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // com.byazt.p611qp.InterfaceC9639ju
    public InterfaceC9638i getVideoH265() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 53);
        ?? Apply = this.f43278vf.apply(sparseArray);
        ?? c9644w = Apply;
        if (Apply != 0) {
            c9644w = new C9644w((Function) Apply);
        }
        return (InterfaceC9638i) c9644w;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public long getVideoSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return ((Long) this.f43278vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getVideoSkipResult() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getWidth() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getWriteTimeOutMills() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 45);
        return ((Integer) this.f43278vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public boolean isAudio() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return ((Boolean) this.f43278vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public boolean isH265() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        return ((Boolean) this.f43278vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public boolean isPreloadAll() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        return ((Boolean) this.f43278vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public boolean isQuiet() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        return ((Boolean) this.f43278vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void putExtra(String str, Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 38);
        sparseArray.put(1, str);
        sparseArray.put(2, obj);
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public Object removeExtra(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 40);
        sparseArray.put(1, str);
        return this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setAudio(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setCacheParentDir(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setCid(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        sparseArray.put(1, str);
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setCodeId(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        sparseArray.put(1, str);
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setConnectTimeOutMills(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 42);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setCurrent(long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        sparseArray.put(1, Long.valueOf(j));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setHeight(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setLogExtra(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        sparseArray.put(1, str);
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setPlayTrackUrls(List list) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        sparseArray.put(1, list);
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setPlayerType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setQuiet(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setReadTimeOutMills(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 44);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setScene(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setSourceType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 48);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setVideoEncodeType(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 50);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setVideoH264(InterfaceC9638i interfaceC9638i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 52);
        if (interfaceC9638i != null) {
            interfaceC9638i = new C9644w(interfaceC9638i);
        }
        sparseArray.put(1, interfaceC9638i);
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setVideoH265(InterfaceC9638i interfaceC9638i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 55);
        if (interfaceC9638i != null) {
            interfaceC9638i = new C9644w(interfaceC9638i);
        }
        sparseArray.put(1, interfaceC9638i);
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setVideoSkipResult(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setWidth(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setWriteTimeOutMills(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 46);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43278vf.apply(sparseArray);
    }
}
