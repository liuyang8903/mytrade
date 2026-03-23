package defpackage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class oc3 implements nd3 {
    private final Double m;

    public oc3(Double d) {
        if (d == null) {
            this.m = Double.valueOf(Double.NaN);
        } else {
            this.m = d;
        }
    }

    @Override // defpackage.nd3
    public final nd3 d() {
        return new oc3(this.m);
    }

    @Override // defpackage.nd3
    public final Double e() {
        return this.m;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oc3) {
            return this.m.equals(((oc3) obj).m);
        }
        return false;
    }

    @Override // defpackage.nd3
    public final String f() {
        if (Double.isNaN(this.m.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(this.m.doubleValue())) {
            return this.m.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal a = lc3.a(BigDecimal.valueOf(this.m.doubleValue()));
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((a.scale() > 0 ? a.precision() : a.scale()) - 1);
        String format = decimalFormat.format(a);
        int indexOf = format.indexOf("E");
        if (indexOf <= 0) {
            return format;
        }
        int parseInt = Integer.parseInt(format.substring(indexOf + 1));
        return ((parseInt >= 0 || parseInt <= -7) && (parseInt < 0 || parseInt >= 21)) ? format.replace("E-", "e-").replace("E", "e+") : a.toPlainString();
    }

    @Override // defpackage.nd3
    public final Boolean h() {
        boolean z = false;
        if (!Double.isNaN(this.m.doubleValue()) && this.m.doubleValue() != 0.0d) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // defpackage.nd3
    public final Iterator i() {
        return null;
    }

    @Override // defpackage.nd3
    public final nd3 k(String str, rl3 rl3Var, List list) {
        if ("toString".equals(str)) {
            return new wd3(f());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", f(), str));
    }

    public final String toString() {
        return f();
    }
}
