package anet.channel.statist;

/* JADX INFO: loaded from: classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "single_flow_stat")
public class SingleFlowStatistic extends StatObject {

    @Measure
    public double bg_cell_down_flowSize;

    @Measure
    public double bg_cell_up_flowSize;

    @Measure
    public double bg_time;

    @Measure
    public double bg_wifi_down_flowSize;

    @Measure
    public double bg_wifi_up_flowSize;

    @Measure
    public double cell_time;

    @Dimension
    public String date;

    @Measure
    public double fg_cell_down_flowSize;

    @Measure
    public double fg_cell_up_flowSize;

    @Measure
    public double fg_time;

    @Measure
    public double fg_wifi_down_flowSize;

    @Measure
    public double fg_wifi_up_flowSize;

    @Dimension
    public String host;

    @Dimension
    public String launchTime;

    @Dimension
    public String url;

    @Measure
    public double wifi_time;

    public SingleFlowStatistic(String str, String str2, String str3, String str4) {
        this.date = str;
        this.launchTime = str2;
        this.host = str3;
        this.url = str4;
    }

    public void setFlowSize(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        this.fg_wifi_up_flowSize = d;
        this.bg_wifi_up_flowSize = d2;
        this.fg_wifi_down_flowSize = d3;
        this.bg_wifi_down_flowSize = d4;
        this.fg_cell_up_flowSize = d5;
        this.bg_cell_up_flowSize = d6;
        this.fg_cell_down_flowSize = d7;
        this.bg_cell_down_flowSize = d8;
    }

    public void setFlowTime(double d, double d2, double d3, double d4) {
        this.fg_time = d;
        this.bg_time = d2;
        this.cell_time = d3;
        this.wifi_time = d4;
    }
}
