package defpackage;

import net.metaquotes.metatrader4.types.TradeRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cr2 {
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
        return ir2.d(d * ir2.a(tradeRecord.b), 0);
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
        return ir2.d(d * ir2.a(tradeRecord.b), 0);
    }
}
