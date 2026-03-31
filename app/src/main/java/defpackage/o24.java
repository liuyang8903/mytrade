package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class o24 extends e74 implements q84 {
    private static final o24 zza;
    private k74 zze = e74.q();

    static {
        o24 o24Var = new o24();
        zza = o24Var;
        e74.u(o24.class, o24Var);
    }

    private o24() {
    }

    public static o24 B() {
        return zza;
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
            return e74.t(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", q24.class});
        }
        if (i2 == 3) {
            return new o24();
        }
        m24 m24Var = null;
        if (i2 == 4) {
            return new n24(m24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zze.size();
    }
}
