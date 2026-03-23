package defpackage;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class rt1 {
    public static pt1 a(c52 c52Var, ut0 ut0Var) {
        kw1.m(c52Var, "Result must not be null");
        kw1.b(!c52Var.W().i0(), "Status code must not be SUCCESS");
        z73 z73Var = new z73(ut0Var, c52Var);
        z73Var.f(c52Var);
        return z73Var;
    }

    public static pt1 b(Status status, ut0 ut0Var) {
        kw1.m(status, "Result must not be null");
        gi2 gi2Var = new gi2(ut0Var);
        gi2Var.f(status);
        return gi2Var;
    }
}
