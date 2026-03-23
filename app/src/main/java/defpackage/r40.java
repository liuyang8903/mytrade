package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class r40 {
    private static final qk2 a = new qk2("CLOSED");

    public static final s40 b(s40 s40Var) {
        while (true) {
            Object f = s40Var.f();
            if (f == a) {
                return s40Var;
            }
            s40 s40Var2 = (s40) f;
            if (s40Var2 != null) {
                s40Var = s40Var2;
            } else if (s40Var.j()) {
                return s40Var;
            }
        }
    }

    public static final Object c(ua2 ua2Var, long j, zr0 zr0Var) {
        while (true) {
            if (ua2Var.o >= j && !ua2Var.h()) {
                return va2.a(ua2Var);
            }
            Object f = ua2Var.f();
            if (f == a) {
                return va2.a(a);
            }
            ua2 ua2Var2 = (ua2) ((s40) f);
            if (ua2Var2 == null) {
                ua2Var2 = (ua2) zr0Var.r(Long.valueOf(ua2Var.o + 1), ua2Var);
                if (ua2Var.l(ua2Var2)) {
                    if (ua2Var.h()) {
                        ua2Var.k();
                    }
                }
            }
            ua2Var = ua2Var2;
        }
    }
}
