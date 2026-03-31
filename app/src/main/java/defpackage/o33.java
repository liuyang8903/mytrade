package defpackage;

import net.metaquotes.metatrader4.types.TradeRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class o33 {
    public static double a(TradeRecord tradeRecord) {
        double d;
        int i = tradeRecord.e;
        if (i != 0) {
            if (i == 1) {
                double d2 = tradeRecord.g;
                if (d2 > 0.0d) {
                    d = d2 - tradeRecord.n;
                }
            }
            d = 1000.0d;
        } else {
            double d3 = tradeRecord.g;
            if (d3 > 0.0d) {
                d = tradeRecord.n - d3;
            }
            d = 1000.0d;
        }
        return u33.d(d * u33.a(tradeRecord.b), 0);
    }

    public static double b(TradeRecord tradeRecord) {
        double d;
        int i = tradeRecord.e;
        if (i != 0) {
            if (i == 1) {
                double d2 = tradeRecord.h;
                if (d2 > 0.0d) {
                    d = tradeRecord.n - d2;
                }
            }
            d = 1000.0d;
        } else {
            double d3 = tradeRecord.h;
            if (d3 > 0.0d) {
                d = d3 - tradeRecord.n;
            }
            d = 1000.0d;
        }
        return u33.d(d * u33.a(tradeRecord.b), 0);
    }
}
