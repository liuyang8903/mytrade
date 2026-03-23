package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class sj {
    public static final Object b(z70 z70Var, Object obj, Object obj2, zr0 zr0Var, n70 n70Var) {
        Object c = ap2.c(z70Var, obj2);
        try {
            Object r = ((zr0) qs2.d(zr0Var, 2)).r(obj, new ch2(n70Var, z70Var));
            ap2.a(z70Var, c);
            if (r == w11.c()) {
                la0.c(n70Var);
            }
            return r;
        } catch (Throwable th) {
            ap2.a(z70Var, c);
            throw th;
        }
    }

    public static /* synthetic */ Object c(z70 z70Var, Object obj, Object obj2, zr0 zr0Var, n70 n70Var, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = ap2.b(z70Var);
        }
        return b(z70Var, obj, obj2, zr0Var, n70Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wn0 d(wn0 wn0Var, z70 z70Var) {
        return wn0Var instanceof tb2 ? true : wn0Var instanceof go1 ? wn0Var : new gu2(wn0Var, z70Var);
    }
}
