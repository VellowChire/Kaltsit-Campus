package com.byazt.p797yu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Shader;
import android.view.View;
import com.amap.api.services.core.AMapException;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, AMapException.CODE_AMAP_CLIENT_OVER_PASSAREA_MAX_COUNT_EXCEPTION})
public class BookPageView extends View {

    /* JADX INFO: renamed from: a */
    public Paint f50109a;

    /* JADX INFO: renamed from: dt */
    public Point f50110dt;

    /* JADX INFO: renamed from: i */
    public Point f50111i;

    /* JADX INFO: renamed from: mj */
    public Point f50112mj;

    /* JADX INFO: renamed from: t */
    public Point f50113t;

    /* JADX INFO: renamed from: vf */
    public Paint f50114vf;

    /* JADX INFO: renamed from: w */
    public Point f50115w;

    public BookPageView(Context context) {
        super(context);
        this.f50114vf = new Paint();
        this.f50109a = new Paint();
        this.f50113t = new Point();
        this.f50110dt = new Point();
        this.f50111i = new Point();
        this.f50115w = new Point();
        this.f50112mj = new Point();
        this.f50114vf.setColor(-16711936);
        this.f50114vf.setTextSize(25.0f);
        post(new Runnable() { // from class: com.byazt.yu.BookPageView.1
            @Override // java.lang.Runnable
            public void run() {
                BookPageView.this.f50113t.x = r0.getWidth() - 10;
                BookPageView.this.f50113t.y = r0.getHeight() - 10;
                BookPageView.this.f50109a.setShader(new LinearGradient(0.0f, 0.0f, BookPageView.this.getWidth(), BookPageView.this.getHeight(), -7829368, -12303292, Shader.TileMode.MIRROR));
                BookPageView.this.f50109a.setStyle(Paint.Style.FILL_AND_STROKE);
                BookPageView.this.f50109a.setStrokeWidth(6.0f);
                BookPageView.this.f50109a.setShadowLayer(10.0f, 5.0f, 5.0f, -1);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m53578vf(Point point) {
        Point point2 = this.f50113t;
        point2.x = point.x;
        point2.y = point.y;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m53577vf();
        Path path = new Path();
        Point point = this.f50115w;
        path.moveTo(point.x, point.y);
        Point point2 = this.f50113t;
        path.lineTo(point2.x, point2.y);
        Point point3 = this.f50112mj;
        path.lineTo(point3.x, point3.y);
        path.close();
        canvas.drawPath(path, this.f50109a);
    }

    /* JADX INFO: renamed from: vf */
    private void m53577vf() {
        this.f50110dt.x = getWidth();
        this.f50110dt.y = getHeight();
        Point point = this.f50111i;
        Point point2 = this.f50113t;
        int i = point2.x;
        Point point3 = this.f50110dt;
        int i2 = (i + point3.x) / 2;
        point.x = i2;
        int i3 = (point2.y + point3.y) / 2;
        point.y = i3;
        Point point4 = this.f50115w;
        int i4 = point3.y;
        point4.x = i2 - (((i4 - i3) * (i4 - i3)) / (point3.x - i2));
        point4.y = i4;
        Point point5 = this.f50112mj;
        point5.x = point3.x;
        int i5 = point.y;
        int i6 = point3.x;
        int i7 = point.x;
        point5.y = i5 - (((i6 - i7) * (i6 - i7)) / (point3.y - i5));
    }

    public Path getFilterAreaPath() {
        Path path = new Path();
        Point point = this.f50110dt;
        path.moveTo(point.x, point.y);
        Point point2 = this.f50115w;
        path.lineTo(point2.x, point2.y);
        Point point3 = this.f50112mj;
        path.lineTo(point3.x, point3.y);
        path.close();
        return path;
    }
}
