package com.taobao.monitor.impl.data.calculator;

import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.processor.custom.Page;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class ShadowCalculator implements ICalculator {
    public View container;
    public final Page page;
    public final String pageName;
    public View rootView;
    public final List<Line> validXAxis = new ArrayList();
    public final List<Line> validYAxis = new ArrayList();
    public final List<Line> invalidXAxis = new ArrayList();
    public final List<Line> invalidYAxis = new ArrayList();

    public ShadowCalculator(Page page) {
        this.page = page;
        if (page.isActivityPage() || page.isFragmentPage()) {
            this.pageName = page.getFullPageName();
        } else {
            this.pageName = page.getPageName();
        }
    }

    @Override // com.taobao.monitor.impl.data.calculator.ICalculator
    public void updateView(View view, View view2) {
        this.container = view;
        this.rootView = view2;
    }

    @Override // com.taobao.monitor.impl.data.calculator.ICalculator
    public CalculateResult calculate() {
        ViewInfoCollector viewInfoCollector = new ViewInfoCollector(this.container, this.rootView);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        viewInfoCollector.collectAssorted(arrayList, arrayList2);
        View rootView = viewInfoCollector.getRootView();
        doShadow(arrayList, this.validXAxis, this.validYAxis);
        doShadow(arrayList2, this.invalidXAxis, this.invalidYAxis);
        List<Line> listMergeLine = mergeLine(this.invalidXAxis);
        List<Line> listMergeLine2 = mergeLine(this.invalidYAxis);
        float fCalculateCover = calculateCover(this.validXAxis, listMergeLine) / this.page.getWidth();
        float fCalculateCover2 = calculateCover(this.validYAxis, listMergeLine2) / this.page.getHeight();
        float f = fCalculateCover > 0.6f ? 0.4f : fCalculateCover * 0.5f;
        float f2 = fCalculateCover2 <= 0.8f ? fCalculateCover2 * 0.5f : 0.4f;
        if (DynamicConstants.outputDebugInfo) {
            outputDebugInfo(arrayList, arrayList2, f, f2, viewInfoCollector.isEditFocus());
        }
        recycle(arrayList, this.validXAxis, this.validYAxis);
        recycle(arrayList2, this.invalidXAxis, this.invalidYAxis);
        recycle(listMergeLine);
        recycle(listMergeLine2);
        viewInfoCollector.releaseRes();
        float f3 = f + f2;
        boolean zIsEditFocus = viewInfoCollector.isEditFocus();
        if (rootView == this.rootView) {
            rootView = null;
        }
        return new CalculateResult(ShadowCalculator.class, f3, zIsEditFocus, rootView);
    }

    public final void doShadow(List<ViewInfo> list, List<Line> list2, List<Line> list3) {
        if (list == null) {
            return;
        }
        for (ViewInfo viewInfo : list) {
            Line lineObtain = Line.obtain(viewInfo.left, viewInfo.right);
            Line lineObtain2 = Line.obtain(viewInfo.f79126top, viewInfo.bottom);
            list2.add(lineObtain);
            list3.add(lineObtain2);
        }
        Collections.sort(list2);
        Collections.sort(list3);
    }

    public final List<Line> mergeLine(List<Line> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Line line = list.get(i3);
            if (i2 <= line.start) {
                arrayList.add(Line.obtain(i, i2));
                i = line.start;
                i2 = line.end;
            } else {
                int i4 = line.end;
                if (i2 < i4) {
                    i2 = i4;
                }
            }
        }
        if (i != i2) {
            arrayList.add(Line.obtain(i, i2));
        }
        return arrayList;
    }

    public final int calculateCover(List<Line> list, List<Line> list2) {
        int iCalculateNeedMinusLen = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            Line line = list.get(i4);
            if (i3 <= line.start) {
                iCalculateNeedMinusLen = (iCalculateNeedMinusLen + i) - calculateNeedMinusLen(i2, i3, list2);
                int i5 = line.start;
                int i6 = line.end;
                int i7 = i6 - i5;
                i2 = i5;
                i = i7;
                i3 = i6;
            } else {
                int i8 = line.end;
                if (i3 < i8) {
                    i = i8 - i2;
                    i3 = i8;
                }
            }
        }
        return (iCalculateNeedMinusLen + i) - calculateNeedMinusLen(i2, i3, list2);
    }

    public final int calculateNeedMinusLen(int i, int i2, List<Line> list) {
        int iMin = 0;
        if (list != null) {
            for (Line line : list) {
                if (line.end >= i) {
                    int i3 = line.start;
                    if (i2 < i3) {
                        break;
                    }
                    iMin += Math.min(line.end, i2) - Math.max(i3, i);
                }
            }
        }
        return iMin;
    }

    public final void recycle(List<ViewInfo> list, List<Line> list2, List<Line> list3) {
        if (list != null) {
            Iterator<ViewInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
            list.clear();
        }
        recycle(list2);
        recycle(list3);
    }

    public final void recycle(List<Line> list) {
        if (list != null) {
            Iterator<Line> it = list.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
            list.clear();
        }
    }

    public final void outputDebugInfo(List<ViewInfo> list, List<ViewInfo> list2, float f, float f2, boolean z) {
        StringBuilder sb = new StringBuilder(this.pageName);
        sb.append("\nwidthCoverRate：");
        sb.append(f);
        sb.append(" heightCoverRate：");
        sb.append(f2);
        sb.append("\neditFocus：" + z);
        sb.append("\n");
        if (list2.size() > 0) {
            sb.append("invalidViewList：");
            for (int i = 0; i < list2.size(); i++) {
                sb.append(list2.get(i));
                sb.append("\n");
            }
        }
        if (list.size() > 0) {
            sb.append("validViewList：");
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(list.get(i2));
                sb.append("\n");
            }
        }
        Log.i("ShadowCalculator", sb.toString());
    }

    public static class Line implements Comparable<Line> {
        public static Queue<Line> queue = new LinkedList();
        public int end;
        public int start;

        public static Line obtain(int i, int i2) {
            Line linePoll = queue.poll();
            if (linePoll == null) {
                linePoll = new Line();
            }
            linePoll.start = i;
            linePoll.end = i2;
            return linePoll;
        }

        public void recycle() {
            if (queue.size() < 100) {
                queue.add(this);
            }
            this.start = 0;
            this.end = 0;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NonNull Line line) {
            int i = this.start;
            int i2 = line.start;
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 0 : -1;
        }
    }
}
