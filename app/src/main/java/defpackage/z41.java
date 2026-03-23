package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class z41 implements ks0, Serializable {
    private final int m;

    public z41(int i) {
        this.m = i;
    }

    @Override // defpackage.ks0
    public int c() {
        return this.m;
    }

    public String toString() {
        String g = s32.g(this);
        v11.d(g, "renderLambdaToString(...)");
        return g;
    }
}
