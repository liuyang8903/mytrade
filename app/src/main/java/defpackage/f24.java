package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class f24 extends e74 implements q84 {
    private static final f24 zza;
    private int zze;
    private int zzf = 1;
    private k74 zzg = e74.q();

    static {
        f24 f24Var = new f24();
        zza = f24Var;
        e74.u(f24.class, f24Var);
    }

    private f24() {
    }

    static /* synthetic */ void B(f24 f24Var, n14 n14Var) {
        n14Var.getClass();
        k74 k74Var = f24Var.zzg;
        if (!k74Var.c()) {
            f24Var.zzg = e74.r(k74Var);
        }
        f24Var.zzg.add(n14Var);
    }

    public static d24 z() {
        return (d24) zza.v();
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", e24.a, "zzg", n14.class});
        }
        if (i2 == 3) {
            return new f24();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new d24(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
