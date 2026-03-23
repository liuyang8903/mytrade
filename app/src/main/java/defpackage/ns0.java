package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface ns0 extends vn0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static /* synthetic */ vn0 a(ns0 ns0Var, z70 z70Var, int i, jh jhVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i2 & 1) != 0) {
                z70Var = sh0.m;
            }
            if ((i2 & 2) != 0) {
                i = -3;
            }
            if ((i2 & 4) != 0) {
                jhVar = jh.SUSPEND;
            }
            return ns0Var.c(z70Var, i, jhVar);
        }
    }

    vn0 c(z70 z70Var, int i, jh jhVar);
}
