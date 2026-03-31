package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j14 extends e74 implements q84 {
    private static final j14 zza;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        j14 j14Var = new j14();
        zza = j14Var;
        e74.u(j14.class, j14Var);
    }

    private j14() {
    }

    public static h14 B() {
        return (h14) zza.v();
    }

    static /* synthetic */ void D(j14 j14Var, int i) {
        j14Var.zze |= 1;
        j14Var.zzf = i;
    }

    static /* synthetic */ void E(j14 j14Var, long j) {
        j14Var.zze |= 2;
        j14Var.zzg = j;
    }

    public final long A() {
        return this.zzg;
    }

    public final boolean F() {
        return (this.zze & 2) != 0;
    }

    public final boolean G() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new j14();
        }
        a14 a14Var = null;
        if (i2 == 4) {
            return new h14(a14Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzf;
    }
}
