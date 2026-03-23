package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yd3 implements nd3 {
    @Override // defpackage.nd3
    public final nd3 d() {
        return nd3.e;
    }

    @Override // defpackage.nd3
    public final Double e() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof yd3;
    }

    @Override // defpackage.nd3
    public final String f() {
        return "undefined";
    }

    @Override // defpackage.nd3
    public final Boolean h() {
        return Boolean.FALSE;
    }

    @Override // defpackage.nd3
    public final Iterator i() {
        return null;
    }

    @Override // defpackage.nd3
    public final nd3 k(String str, rl3 rl3Var, List list) {
        throw new IllegalStateException(String.format("Undefined has no function %s", str));
    }
}
