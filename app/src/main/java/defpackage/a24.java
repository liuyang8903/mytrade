package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a24 extends e74 implements q84 {
    private static final a24 zza;
    private k74 zze = e74.q();

    static {
        a24 a24Var = new a24();
        zza = a24Var;
        e74.u(a24.class, a24Var);
    }

    private a24() {
    }

    static /* synthetic */ void D(a24 a24Var, c24 c24Var) {
        c24Var.getClass();
        k74 k74Var = a24Var.zze;
        if (!k74Var.c()) {
            a24Var.zze = e74.r(k74Var);
        }
        a24Var.zze.add(c24Var);
    }

    public static t14 z() {
        return (t14) zza.v();
    }

    public final c24 B(int i) {
        return (c24) this.zze.get(0);
    }

    public final List C() {
        return this.zze;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", c24.class});
        }
        if (i2 == 3) {
            return new a24();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new t14(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
