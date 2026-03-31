package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r04 extends e74 implements q84 {
    private static final r04 zza;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        r04 r04Var = new r04();
        zza = r04Var;
        e74.u(r04.class, r04Var);
    }

    private r04() {
    }

    static /* synthetic */ void C(r04 r04Var, String str) {
        str.getClass();
        r04Var.zze |= 1;
        r04Var.zzf = str;
    }

    public final String B() {
        return this.zzf;
    }

    public final boolean D() {
        return this.zzg;
    }

    public final boolean E() {
        return this.zzh;
    }

    public final boolean F() {
        return (this.zze & 2) != 0;
    }

    public final boolean G() {
        return (this.zze & 4) != 0;
    }

    public final boolean H() {
        return (this.zze & 8) != 0;
    }

    @Override // defpackage.e74
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return e74.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new r04();
        }
        g04 g04Var = null;
        if (i2 == 4) {
            return new q04(g04Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzi;
    }
}
