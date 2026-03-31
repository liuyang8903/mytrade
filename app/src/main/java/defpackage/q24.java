package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class q24 extends e74 implements q84 {
    private static final q24 zza;
    private int zze;
    private String zzf = "";
    private k74 zzg = e74.q();

    static {
        q24 q24Var = new q24();
        zza = q24Var;
        e74.u(q24.class, q24Var);
    }

    private q24() {
    }

    public final String A() {
        return this.zzf;
    }

    public final List B() {
        return this.zzg;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", b34.class});
        }
        if (i2 == 3) {
            return new q24();
        }
        m24 m24Var = null;
        if (i2 == 4) {
            return new p24(m24Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
