package anet.channel.monitor;

/* JADX INFO: loaded from: classes.dex */
public class NetWorkKalmanFilter {
    public double Kalman_ek;
    public double Kalman_z;
    public double kalman_Kk;
    public double kalman_Pk;
    public double kalman_Q;
    public double kalman_R;
    public double kalman_Xk;
    public long Kalman_Count = 0;
    public double Kalman_C1 = 0.0d;
    public double Kalman_C2 = 0.0d;
    public double mcurrentNetWorkSpeed = 0.0d;

    public double addMeasurement(double d, double d2) {
        char c;
        double d3 = d / d2;
        if (d3 < 8.0d) {
            if (this.Kalman_Count != 0) {
                return this.mcurrentNetWorkSpeed;
            }
            this.mcurrentNetWorkSpeed = d3;
            return d3;
        }
        long j = this.Kalman_Count;
        if (j == 0) {
            this.Kalman_C1 = d3;
            this.kalman_Xk = d3;
            this.kalman_R = d3 * 0.1d;
            this.kalman_Q = 0.02d * d3;
            this.kalman_Pk = 0.1d * d3 * d3;
        } else if (j == 1) {
            this.Kalman_C2 = d3;
            this.kalman_Xk = d3;
        } else {
            double d4 = this.Kalman_C2;
            double d5 = d3 - d4;
            this.Kalman_C1 = d4;
            this.Kalman_C2 = d3;
            double d6 = d3 / 0.95d;
            this.Kalman_z = d6;
            this.Kalman_ek = d6 - (this.kalman_Xk * 0.95d);
            double dSqrt = Math.sqrt(this.kalman_R);
            double d7 = this.Kalman_ek;
            if (d7 >= 4.0d * dSqrt) {
                this.Kalman_ek = (d7 * 0.75d) + (dSqrt * 2.0d);
                c = 1;
            } else if (d7 <= (-4.0d) * dSqrt) {
                this.Kalman_ek = (dSqrt * (-1.0d)) + (d7 * 0.75d);
                c = 2;
            } else {
                c = 0;
            }
            double d8 = this.kalman_R * 1.05d;
            double d9 = this.Kalman_ek;
            double dMin = Math.min(Math.max(Math.abs(d8 - ((0.0025d * d9) * d9)), this.kalman_R * 0.8d), this.kalman_R * 1.25d);
            this.kalman_R = dMin;
            double d10 = this.kalman_Pk;
            double d11 = d10 / ((0.9025d * d10) + dMin);
            this.kalman_Kk = d11;
            double d12 = this.kalman_Xk + (1.0526315789473684d * d5) + (d11 * this.Kalman_ek);
            this.kalman_Xk = d12;
            if (c == 1) {
                this.kalman_Xk = Math.min(d12, this.Kalman_z);
            } else if (c == 2) {
                this.kalman_Xk = Math.max(d12, this.Kalman_z);
            }
            this.kalman_Pk = (1.0d - (0.95d * this.kalman_Kk)) * (this.kalman_Pk + this.kalman_Q);
        }
        double d13 = this.kalman_Xk;
        if (d13 < 0.0d) {
            double d14 = this.Kalman_C2 * 0.7d;
            this.mcurrentNetWorkSpeed = d14;
            this.kalman_Xk = d14;
        } else {
            this.mcurrentNetWorkSpeed = d13;
        }
        return this.mcurrentNetWorkSpeed;
    }

    public void ResetKalmanParams() {
        this.Kalman_Count = 0L;
        this.mcurrentNetWorkSpeed = 0.0d;
    }
}
