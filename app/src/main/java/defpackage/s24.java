package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class s24 extends e74 implements q84 {
    private static final s24 zza;
    private int zze;
    private k74 zzf = e74.q();
    private o24 zzg;

    static {
        s24 s24Var = new s24();
        zza = s24Var;
        e74.u(s24.class, s24Var);
    }

    private s24() {
    }

    public final List B() {
        return this.zzf;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", b34.class, "zzg"});
        }
        if (i2 == 3) {
            return new s24();
        }
        m24 m24Var = null;
        if (i2 == 4) {
            return new r24(m24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final o24 z() {
        o24 o24Var = this.zzg;
        return o24Var == null ? o24.B() : o24Var;
    }
}
